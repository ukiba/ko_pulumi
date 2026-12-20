package org.ukiba.ko_pulumi.aws

import org.ukiba.ko_pulumi.aws.s3
import org.ukiba.ko_pulumi.KoPulumiConf
import org.ukiba.ko_pulumi.syntax.all.*
import org.ukiba.ko_pulumi.testkit.{Http, TemporaryStack}

import scala.concurrent.duration.*
import scala.language.implicitConversions
import java.net.URI

class StaticWebsiteSuite extends munit.FunSuite:
  // the first run pulls the Floci image and downloads the Pulumi plugins it needs
  override val munitTimeout = 10.minutes

  // unlike the example, does not protect the resources: `destroy` refuses protected ones
  given KoPulumiConf = KoPulumiConf.PropagateLogicalNameAll

  test("the example in README.md serves a page that the bucket itself refuses, and is destroyed"):
    val page = "<h1>Hello</h1>"
    Floci.use: endpoint =>
      val bucketUri = TemporaryStack.use("ko-pulumi-aws-test", Floci.environment(endpoint), Floci.config)(
        program = ctx =>
          val website = StaticWebsite()
          val _ = s3.BucketObject("index.html"):
            _.bucket(website.bucket.id).content(page).contentType("text/html")
          val _ = ctx
            .`export`("bucketName", website.bucket.bucket)
            .`export`("bucketNameTag", website.bucket.tags.map(_.get.get("Name")))
            .`export`("oacName", website.oac.name)
            .`export`("domainName", website.cdn.domainName)
      ): outputs =>
        assertEquals(outputs("bucketNameTag"), "website")
        assertEquals(outputs("oacName"), "website")

        // Floci serves every distribution at its own endpoint, and selects one by the Host header
        val served = Http.get(endpoint.resolve("/"), host = Some(outputs("domainName")))
        assertEquals((served.statusCode, served.body), (200, page))

        val bucketUri = endpoint.resolve(s"/${outputs("bucketName")}")
        assertEquals(Http.getStatus(URI(s"$bucketUri/index.html")), 403)
        bucketUri
      assertEquals(Http.getStatus(bucketUri), 404)
