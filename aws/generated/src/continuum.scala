package org.ukiba.ko_pulumi
package aws

import com.pulumi.resources.CustomResourceOptions

object continuum:
  /** Manages the AWS Continuum collector for an account and Region. The collector provisions an AWS Config service-linked recorder, a versioned S3 bucket and a KMS key that Continuum uses to gather infrastructure context. Each account can have one collector per Region. */
  inline def Collector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.continuum.CollectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.aws.continuum.CollectorArgs.builder
    com.pulumi.aws.continuum.Collector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Manages an AWS Continuum integration. An integration connects Continuum to a code source: an Amazon S3 bucket, a GitLab project or group, or a GitHub account or organization.
   * 
   * &gt; **NOTE:** The S3 integration role must use the path `/continuum/integrations/`, trust the `continuum.amazonaws.com` service principal with an `sts:ExternalId` condition, and allow `s3:ListBucket` on the bucket. IAM changes are eventually consistent, so the provider retries creation while Continuum cannot yet assume or use a new role.
   * 
   * &gt; **NOTE:** Continuum does not return external IDs, access tokens or GitHub authorization values. They are kept from configuration and are not populated by import. The first apply after import records them in state without replacing the integration.
   */
  inline def Integration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.continuum.IntegrationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.aws.continuum.IntegrationArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.aws.continuum.Integration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
