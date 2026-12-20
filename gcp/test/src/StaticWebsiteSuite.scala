package org.ukiba.ko_pulumi.gcp

import org.ukiba.ko_pulumi.gcp.storage
import org.ukiba.ko_pulumi.gcp.syntax.all.*
import org.ukiba.ko_pulumi.KoPulumiConf
import org.ukiba.ko_pulumi.testkit.{Http, TemporaryStack}

import scala.concurrent.duration.*

class StaticWebsiteSuite extends munit.FunSuite:
  // the first run pulls the Floci image and downloads the Pulumi plugins it needs
  override val munitTimeout = 10.minutes

  given KoPulumiConf = KoPulumiConf.PropagateLogicalNameAll

  // TODO Serve the page from a private bucket through Cloud CDN, as the example in README.md does through CloudFront,
  // once Floci GCP routes requests through a load balancer. 0.16.0 only stores the load balancer's configuration:
  // https://github.com/floci-io/floci-gcp/blob/0.16.0/docs/services/compute.md#global-external-application-load-balancer
  class StaticWebsite:
    val bucket = storage.Bucket("website"):
      _ .location("US")
        .uniformBucketLevelAccess(true)
        // TODO Assert that this serves the page at the root: Floci GCP 0.16.0 accepts `website` and drops it
        .website:
          _.mainPageSuffix("index.html")

    val publicRead = storage.BucketIAMMember("website-public-read"):
      _ .bucket(bucket.name)
        .role("roles/storage.objectViewer")
        .member("allUsers")

  test("a public website bucket serves a page to everyone, refuses everyone its metadata, and is destroyed"):
    val page = "<h1>Hello</h1>"
    Floci.use: endpoint =>
      val bucketUri = endpoint.resolve("/storage/v1/b/website")
      TemporaryStack.use("ko-pulumi-gcp-test", Floci.environment(endpoint), Floci.config(endpoint))(
        program = ctx =>
          val website = StaticWebsite()
          val _ = storage.BucketObject("index.html"):
            _.bucket(website.bucket.name).content(page).contentType("text/html")
          val _ = ctx.`export`("bucketName", website.bucket.name)
      ): outputs =>
        assertEquals(outputs("bucketName"), "website")

        val served = Http.get(endpoint.resolve("/website/index.html"))
        assertEquals((served.statusCode, served.body), (200, page))
        assertEquals(Http.getStatus(bucketUri), 403)
      assertEquals(Http.getStatus(bucketUri), 404)
