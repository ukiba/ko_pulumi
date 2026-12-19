package org.ukiba.ko_pulumi.gcp

import org.ukiba.ko_pulumi.testkit.FlociContainer

import java.net.URI

/** The GCP emulator, in the version that `flociGcpVersion` in build.mill names */
object Floci:
  private val image = s"docker.io/floci/floci-gcp:${sys.env("KO_PULUMI_EMULATOR_VERSION")}"

  val project = "test-project"

  def use[A](body: URI => A): A = FlociContainer.use(image, containerPort = 4588)(body)

  val environment: Map[String, String] = Map(
    "GOOGLE_OAUTH_ACCESS_TOKEN"          -> "test",  // Floci accepts any token
    // a value in the developer's shell would make pulumi-gcp exchange the token at Google
    "GOOGLE_IMPERSONATE_SERVICE_ACCOUNT" -> "",
  )

  /** The stack configuration that makes pulumi-gcp send Cloud Storage requests to `endpoint` */
  def config(endpoint: URI): Map[String, String] = Map(
    "gcp:project"               -> project,
    "gcp:storageCustomEndpoint" -> s"$endpoint/storage/v1/",
  )
