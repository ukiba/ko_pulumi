package org.ukiba.ko_pulumi.gcp

import org.ukiba.ko_pulumi.testkit.{Containerfile, FlociContainer, Http}

import java.net.URI

/** The GCP emulator, as resources/Containerfile configures it */
object Floci:
  val project = "test-project"

  def use[A](body: URI => A): A =
    FlociContainer.use(Containerfile.read(), containerPort = 4588)(body)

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
