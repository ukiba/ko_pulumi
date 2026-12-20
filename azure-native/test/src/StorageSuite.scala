package org.ukiba.ko_pulumi.azurenative

import com.pulumi.azurenative.storage.enums.{Kind, PublicAccess}
import org.ukiba.ko_pulumi.azurenative.{resources, storage}
import org.ukiba.ko_pulumi.azurenative.syntax.all.*
import org.ukiba.ko_pulumi.KoPulumiConf
import org.ukiba.ko_pulumi.syntax.all.*
import org.ukiba.ko_pulumi.testkit.{Http, TemporaryStack}

import scala.concurrent.duration.*
import scala.util.Properties

class StorageSuite extends munit.FunSuite:
  // the first run pulls the Floci image and downloads the Pulumi plugins it needs
  override val munitTimeout = 10.minutes

  given KoPulumiConf = KoPulumiConf.PropagateLogicalNameAll

  class Storage:
    val group = resources.ResourceGroup("website"):
      _.resourceGroupName("website").location("japaneast")

    val account = storage.StorageAccount("website"):
      _ .resourceGroupName(group.name)
        .accountName("website")
        .kind(Kind.StorageV2)
        .sku(_.name("Standard_LRS"))
        .allowBlobPublicAccess(true)

    val container = storage.BlobContainer("pages"):
      _ .resourceGroupName(group.name)
        .accountName(account.name)
        .containerName("pages")
        .publicAccess(PublicAccess.Container)

  // variables that a developer's shell can hold: each makes the deployment fail unless Floci's environment clears it
  val developerEnvironment = Map(
    "ARM_USE_DEFAULT_AZURE_CREDENTIAL" -> "true",
    "ARM_CLIENT_CERTIFICATE_PATH"      -> "/nonexistent.pfx",
    "ARM_AUXILIARY_TENANT_IDS"         -> "not JSON",
  )

  test("a storage account with a public container is deployed, its keys are read, and it is destroyed"):
    assume(Properties.isLinux, "the plugin ignores SSL_CERT_DIR on macOS and Windows: see doc/TODO.md")
    Floci.use: (endpoint, environment) =>
      val groupUri = endpoint.resolve(
          s"/subscriptions/${Floci.subscription}/resourceGroups/website?api-version=2024-03-01")
      TemporaryStack.use("ko-pulumi-azure-native-test", developerEnvironment ++ environment, Floci.config(endpoint))(
        program = ctx =>
          val deployed = Storage()
          val keys = StorageFunctions.listStorageAccountKeys:
            _.resourceGroupName(deployed.group.name).accountName(deployed.account.name)
          val _ = ctx
            .`export`("groupNameTag", deployed.group.tags.map(_.get.get("Name")))
            .`export`("firstKeyName", keys.map(_.keys.get(0).keyName))
      ): outputs =>
        assertEquals(outputs("groupNameTag"), "website")
        assertEquals(outputs("firstKeyName"), "key1")
        assertEquals(Http.getStatus(groupUri), 200)
        // a private or missing container refuses an unsigned request
        assertEquals(Http.getStatus(endpoint.resolve("/website/pages?restype=container&comp=list")), 200)
      assertEquals(Http.getStatus(groupUri), 404)
