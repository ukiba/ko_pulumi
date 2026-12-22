# Comparisons with alternatives

The [example in README.md](../README.md#aws-example) is written below with pulumi-java and besom.
Every resource is protected, and its logical name is also used as its `name` property
and `Name` tag, where the resource type has them.

## pulumi-java

The program written directly against the pulumi-java API

```java
import com.pulumi.aws.cloudfront.Distribution;
import com.pulumi.aws.cloudfront.DistributionArgs;
import com.pulumi.aws.cloudfront.OriginAccessControl;
import com.pulumi.aws.cloudfront.OriginAccessControlArgs;
import com.pulumi.aws.cloudfront.inputs.DistributionDefaultCacheBehaviorArgs;
import com.pulumi.aws.cloudfront.inputs.DistributionOriginArgs;
import com.pulumi.aws.cloudfront.inputs.DistributionRestrictionsArgs;
import com.pulumi.aws.cloudfront.inputs.DistributionRestrictionsGeoRestrictionArgs;
import com.pulumi.aws.cloudfront.inputs.DistributionViewerCertificateArgs;
import com.pulumi.aws.s3.Bucket;
import com.pulumi.aws.s3.BucketArgs;
import com.pulumi.aws.s3.BucketPolicy;
import com.pulumi.aws.s3.BucketPolicyArgs;
import com.pulumi.aws.s3.inputs.PolicyDocumentArgs;
import com.pulumi.aws.iam.IamFunctions;
import com.pulumi.aws.iam.inputs.GetPolicyDocumentArgs;
import com.pulumi.aws.iam.inputs.GetPolicyDocumentStatementArgs;
import com.pulumi.aws.iam.inputs.GetPolicyDocumentStatementConditionArgs;
import com.pulumi.aws.iam.inputs.GetPolicyDocumentStatementPrincipalArgs;
import com.pulumi.core.Either;
import com.pulumi.resources.CustomResourceOptions;
import java.util.List;
import java.util.Map;

// inside a method

var protectedOpts = CustomResourceOptions.builder().protect(true).build();

var bucket = new Bucket("website", BucketArgs.builder()
    .tags(Map.of("Name", "website"))
    .build(), protectedOpts);

var oac = new OriginAccessControl("website", OriginAccessControlArgs.builder()
    .name("website")
    .originAccessControlOriginType("s3")
    .signingBehavior("always")
    .signingProtocol("sigv4")
    .build(), protectedOpts);

var cdn = new Distribution("website", DistributionArgs.builder()
    .enabled(true)
    .defaultRootObject("index.html")
    .origins(DistributionOriginArgs.builder()
        .originId("s3")
        .domainName(bucket.bucketRegionalDomainName())
        .originAccessControlId(oac.id())
        .build())
    .defaultCacheBehavior(DistributionDefaultCacheBehaviorArgs.builder()
        .targetOriginId("s3")
        .viewerProtocolPolicy("redirect-to-https")
        .allowedMethods("GET", "HEAD")
        .cachedMethods ("GET", "HEAD")
        .cachePolicyId("658327ea-f89d-4fab-a63d-7e88639e58f6")  // Managed-CachingOptimized
        .build())
    .restrictions(DistributionRestrictionsArgs.builder()
        .geoRestriction(DistributionRestrictionsGeoRestrictionArgs.builder()
            .restrictionType("none")
            .build())
        .build())
    .viewerCertificate(DistributionViewerCertificateArgs.builder()
        .cloudfrontDefaultCertificate(true)
        .build())
    .tags(Map.of("Name", "website"))
    .build(), protectedOpts);

// let only this distribution read the bucket
var policyDoc = IamFunctions.getPolicyDocument(GetPolicyDocumentArgs.builder()
    .statements(GetPolicyDocumentStatementArgs.builder()
        .actions("s3:GetObject")
        .resources(bucket.arn().applyValue(arn -> List.of(arn + "/*")))
        .principals(GetPolicyDocumentStatementPrincipalArgs.builder()
            .type("Service").identifiers("cloudfront.amazonaws.com")
            .build())
        .conditions(GetPolicyDocumentStatementConditionArgs.builder()
            .test("StringEquals").variable("AWS:SourceArn").values(cdn.arn().applyValue(List::of))
            .build())
        .build())
    .build());

var bucketPolicy = new BucketPolicy("website", BucketPolicyArgs.builder()
    .bucket(bucket.id())
    .policy(policyDoc.applyValue(doc -> Either.<String, PolicyDocumentArgs>ofLeft(doc.json())))
    .build(), protectedOpts);
```

## besom

The same program with [besom](https://github.com/VirtusLab/besom)

```scala
import besom.*
import besom.api.aws.{cloudfront, s3, iam}

// inside Pulumi.run

val bucket = s3.Bucket("website",
  s3.BucketArgs(
    tags = Map("Name" -> "website")
  ),
  opts(protect = true)
)

val oac = cloudfront.OriginAccessControl("website",
  cloudfront.OriginAccessControlArgs(
    name = "website",
    originAccessControlOriginType = "s3",
    signingBehavior = "always",
    signingProtocol = "sigv4"
  ),
  opts(protect = true)
)

val cdn = cloudfront.Distribution("website",
  cloudfront.DistributionArgs(
    enabled = true,
    defaultRootObject = "index.html",
    origins = List(cloudfront.inputs.DistributionOriginArgs(
      originId = "s3",
      domainName = bucket.bucketRegionalDomainName,
      originAccessControlId = oac.id
    )),
    defaultCacheBehavior = cloudfront.inputs.DistributionDefaultCacheBehaviorArgs(
      targetOriginId = "s3",
      viewerProtocolPolicy = "redirect-to-https",
      allowedMethods = List("GET", "HEAD"),
      cachedMethods  = List("GET", "HEAD"),
      cachePolicyId = "658327ea-f89d-4fab-a63d-7e88639e58f6"  // Managed-CachingOptimized
    ),
    restrictions = cloudfront.inputs.DistributionRestrictionsArgs(
      geoRestriction = cloudfront.inputs.DistributionRestrictionsGeoRestrictionArgs(
        restrictionType = "none"
      )
    ),
    viewerCertificate = cloudfront.inputs.DistributionViewerCertificateArgs(
      cloudfrontDefaultCertificate = true
    ),
    tags = Map("Name" -> "website")
  ),
  opts(protect = true)
)

// let only this distribution read the bucket
val policyDoc = iam.getPolicyDocument(iam.GetPolicyDocumentArgs(
  statements = List(iam.inputs.GetPolicyDocumentStatementArgs(
    actions = List("s3:GetObject"),
    resources = List(p"${bucket.arn}/*"),
    principals = List(iam.inputs.GetPolicyDocumentStatementPrincipalArgs(
      `type` = "Service", identifiers = List("cloudfront.amazonaws.com")
    )),
    conditions = List(iam.inputs.GetPolicyDocumentStatementConditionArgs(
      test = "StringEquals", variable = "AWS:SourceArn", values = List(cdn.arn)
    ))
  ))
))

val bucketPolicy = s3.BucketPolicy("website",
  s3.BucketPolicyArgs(
    bucket = bucket.id,
    policy = policyDoc.json  // this is nice
  ),
  opts(protect = true)
)

Stack(bucketPolicy)
```

1. The repeated `opts(protect = true)` can be factored into a shared value.

## Trade-offs

1. ko_pulumi uses the Pulumi Java types directly, so the provider's Java API doc applies as is.
    1. besom generates its own Scala types.
1. Since `com.pulumi.core.Output` represents an already-running computation,
   converting `cats.effect.IO` into it breaks referential transparency
   (see [Known limitations](../README.md#known-limitations)).
    1. besom evaluates lazily and does not have this problem.
