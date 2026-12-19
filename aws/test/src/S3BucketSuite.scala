package org.ukiba.ko_pulumi.aws

import org.ukiba.ko_pulumi.KoPulumiConf
import org.ukiba.ko_pulumi.syntax.all.*
import org.ukiba.ko_pulumi.testkit.{Http, TemporaryStack}

import scala.concurrent.duration.*
import java.net.URI

class S3BucketSuite extends munit.FunSuite:
  // the first run pulls the Floci image and downloads the Pulumi plugins it needs
  override val munitTimeout = 10.minutes

  given KoPulumiConf = KoPulumiConf.PropagateLogicalNameAll

  def bucketStatus(endpoint: URI, bucketName: String): Int = Http.getStatus(endpoint.resolve(s"/$bucketName"))

  test("s3.Bucket is created, tagged with its logical name, and destroyed"):
    Floci.use: endpoint =>
      val bucketName = TemporaryStack.use("ko-pulumi-aws-test", Floci.environment(endpoint), Floci.config)(
        program = ctx =>
          val bucket = s3.Bucket("logical-name")()
          val _ = ctx.`export`("bucketName", bucket.bucket).`export`("nameTag", bucket.tags.map(_.get.get("Name")))
      ): outputs =>
        val bucketName = outputs("bucketName")
        assertEquals(outputs("nameTag"), "logical-name")
        assertEquals(bucketStatus(endpoint, bucketName), 200)
        bucketName
      assertEquals(bucketStatus(endpoint, bucketName), 404)
