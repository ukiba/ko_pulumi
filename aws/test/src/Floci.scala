package org.ukiba.ko_pulumi.aws

import org.ukiba.ko_pulumi.testkit.FlociContainer

import java.net.URI

/** The AWS emulator, in the version that `flociAwsVersion` in build.mill names */
object Floci:
  private val image = s"docker.io/floci/floci:${sys.env("KO_PULUMI_EMULATOR_VERSION")}"

  def use[A](body: URI => A): A = FlociContainer.use(image, containerPort = 4566)(body)

  /** The variables that make pulumi-aws send every service's requests to `endpoint` */
  def environment(endpoint: URI): Map[String, String] = Map(
    "AWS_ENDPOINT_URL"      -> endpoint.toString,
    "AWS_ENDPOINT_URL_S3"   -> endpoint.toString,  // a value in the developer's shell would override AWS_ENDPOINT_URL
    "AWS_REGION"            -> "us-east-1",
    "AWS_ACCESS_KEY_ID"     -> "test",  // Floci accepts any non-empty credentials
    "AWS_SECRET_ACCESS_KEY" -> "test",
  )

  /**
   * The stack configuration that keeps pulumi-aws from learning the account ID.
   * With either setting alone, creating an `s3.Bucket` fails on S3 Control's `ListTagsForResource`:
   * the AWS SDK sends S3 Control requests to `<account ID>.<endpoint host>`,
   * which names no host when the endpoint host is an IP address.
   */
  val config: Map[String, String] = Map(
    "aws:skipCredentialsValidation" -> "true",
    "aws:skipRequestingAccountId"   -> "true",
  )
