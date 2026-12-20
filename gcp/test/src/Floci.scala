package org.ukiba.ko_pulumi.gcp

import org.ukiba.ko_pulumi.testkit.{FlociContainer, Http}

import java.net.URI

/** The GCP emulator, in the version that `flociGcpVersion` in build.mill names */
object Floci:
  private val image = s"docker.io/floci/floci-gcp:${sys.env("KO_PULUMI_EMULATOR_VERSION")}"

  val project = "test-project"

  def use[A](body: URI => A): A =
    FlociContainer.use(image, containerPort = 4588, environment = Map(
      "FLOCI_GCP_SERVICES_IAM_AUTHORIZATION_MODE" -> "enforce",  // by default Floci ignores IAM policies
    ))(body)

  def environment(endpoint: URI): Map[String, String] = Map(
    "GOOGLE_OAUTH_ACCESS_TOKEN"          -> accessToken(endpoint),
    // a value in the developer's shell would make pulumi-gcp exchange the token at Google
    "GOOGLE_IMPERSONATE_SERVICE_ACCOUNT" -> "",
  )

  /**
   * A token of a service account that this method creates in Floci.
   * Floci treats the bearer of a token it did not issue as anonymous, who cannot manage the bucket it creates.
   */
  private def accessToken(endpoint: URI): String =
    val _ = Http.postJson(endpoint.resolve(s"/v1/projects/$project/serviceAccounts"), """{"accountId":"deployer"}""")
    val response = Http.postJson(
        endpoint.resolve(
            s"/v1/projects/-/serviceAccounts/deployer@$project.iam.gserviceaccount.com:generateAccessToken"),
        """{"scope":["https://www.googleapis.com/auth/cloud-platform"]}""")
    """"accessToken":"([^"]+)"""".r.findFirstMatchIn(response).map(_.group(1).nn).getOrElse:
      throw IllegalStateException(s"No accessToken in $response")

  /** The stack configuration that makes pulumi-gcp send Cloud Storage requests to `endpoint` */
  def config(endpoint: URI): Map[String, String] = Map(
    "gcp:project"               -> project,
    "gcp:storageCustomEndpoint" -> s"$endpoint/storage/v1/",
  )
