package org.ukiba.ko_pulumi.gcp

import org.ukiba.ko_pulumi.KoPulumiConf
import org.ukiba.ko_pulumi.testkit.{Http, TemporaryStack}

import scala.concurrent.duration.*
import java.net.URI

class StorageBucketSuite extends munit.FunSuite:
  // the first run pulls the Floci image and downloads the Pulumi plugins it needs
  override val munitTimeout = 10.minutes

  given KoPulumiConf = KoPulumiConf.PropagateLogicalNameAll

  def bucketStatus(endpoint: URI, bucketName: String): Int =
    Http.getStatus(endpoint.resolve(s"/storage/v1/b/$bucketName"))

  test("storage.Bucket is created with its logical name as its name, and destroyed"):
    Floci.use: endpoint =>
      TemporaryStack.use("ko-pulumi-gcp-test", Floci.environment, Floci.config(endpoint))(
        program = ctx =>
          val bucket = storage.Bucket("logical-name")(_.location("US"))
          val _ = ctx.`export`("bucketName", bucket.name)
      ): outputs =>
        assertEquals(outputs("bucketName"), "logical-name")
        assertEquals(bucketStatus(endpoint, "logical-name"), 200)
      assertEquals(bucketStatus(endpoint, "logical-name"), 404)
