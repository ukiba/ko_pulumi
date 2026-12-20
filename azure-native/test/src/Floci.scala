package org.ukiba.ko_pulumi.azurenative

import org.ukiba.ko_pulumi.testkit.{FlociContainer, Http, TemporaryDirectory}

import java.net.URI
import java.nio.file.Files

/** The Azure emulator, in the version that `flociAzureVersion` in build.mill names */
object Floci:
  private val image = s"docker.io/floci/floci-az:${sys.env("KO_PULUMI_EMULATOR_VERSION")}"

  val subscription = "00000000-0000-0000-0000-000000000001"

  /**
   * Passes `body` the endpoint, and the variables that make pulumi-azure-native trust its certificate
   * and log in only as `config` says.
   * The plugin needs HTTPS, since the Azure SDK refuses to send a token over HTTP. The endpoint serves both.
   */
  def use[A](body: (URI, Map[String, String]) => A): A =
    FlociContainer.use(image, containerPort = 4577, environment = Map(
      "FLOCI_AZ_TLS_ENABLED" -> "true",
      // by default Floci answers unsigned storage requests with 200, even for a missing container
      "FLOCI_AZ_PARITY_OVERRIDES_STRICT_STORAGE_ACCESS" -> "true",
    )): endpoint =>
      TemporaryDirectory.use("ko_pulumi-floci-ca-"): caDir =>
        val _ = Files.writeString(caDir.resolve("floci-az.crt"), Http.get(endpoint.resolve("/_floci/tls-cert")).body)
        body(endpoint, Map(
          // Go reads this directory besides the file of public roots, which `pulumi` needs to download the plugin
          "SSL_CERT_DIR" -> caDir.toString,
          // with values from the developer's shell, the plugin would use the developer's credentials or tenants
          "ARM_USE_DEFAULT_AZURE_CREDENTIAL" -> "",
          "ARM_CLIENT_CERTIFICATE_PATH"      -> "",
          "ARM_AUXILIARY_TENANT_IDS"         -> "",
        ))

  /** The stack configuration that makes pulumi-azure-native log in to `endpoint` and send its requests there */
  def config(endpoint: URI): Map[String, String] = Map(
    "azure-native:metadataHost"   -> endpoint.getAuthority,
    "azure-native:subscriptionId" -> subscription,
    "azure-native:tenantId"       -> "00000000-0000-0000-0000-000000000002",
    "azure-native:clientId"       -> "11111111-1111-1111-1111-111111111111",
    "azure-native:clientSecret"   -> "test",  // Floci accepts any by default
    // otherwise the login first asks login.microsoftonline.com about the host
    "azure-native:disableInstanceDiscovery" -> "true",
  )
