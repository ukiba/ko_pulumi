package org.ukiba.ko_pulumi.aws

import org.ukiba.ko_pulumi.aws.{cloudfront, s3}
import org.ukiba.ko_pulumi.aws.syntax.all.*
import org.ukiba.ko_pulumi.KoPulumiConf
import org.ukiba.ko_pulumi.syntax.all.{*, given}

import scala.language.implicitConversions

/** The resources of the example in README.md, copied so that StaticWebsiteSuite deploys them: change both together */
class StaticWebsite(using KoPulumiConf):
  val bucket = s3.Bucket("website")()

  val oac = cloudfront.OriginAccessControl("website"):
    _ .originAccessControlOriginType("s3")
      .signingBehavior("always")
      .signingProtocol("sigv4")

  val cdn = cloudfront.Distribution("website"):
    _ .enabled(true)
      .defaultRootObject("index.html")
      .origins:
        _ .originId("s3")
          .domainName(bucket.bucketRegionalDomainName)
          .originAccessControlId(oac.id)
      .defaultCacheBehavior:
        _ .targetOriginId("s3")
          .viewerProtocolPolicy("redirect-to-https")
          .allowedMethods("GET", "HEAD")
          .cachedMethods ("GET", "HEAD")
          .cachePolicyId("658327ea-f89d-4fab-a63d-7e88639e58f6")  // Managed-CachingOptimized
      .restrictions:
        _.geoRestriction:
          _.restrictionType("none")
      .viewerCertificate:
        _.cloudfrontDefaultCertificate(true)

  // let only this distribution read the bucket
  val policyDoc = IamFunctions.getPolicyDocument:
    _.statements:
      _ .actions("s3:GetObject")
        .resources(bucket.arn.map(arn => s"$arn/*"))
        .principals:
          _.`type`("Service").identifiers("cloudfront.amazonaws.com")
        .conditions:
          _.test("StringEquals").variable("AWS:SourceArn").values(cdn.arn)

  val bucketPolicy = s3.BucketPolicy("website"):
    _ .bucket(bucket.id)
      .policy(policyDoc.map(doc => Left(doc.json)))
