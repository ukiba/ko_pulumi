Scala wrapper libraries for [pulumi-java](https://github.com/pulumi/pulumi-java).

1. Scala methods and extension methods (syntax) are generated for the following providers:
    1. [pulumi-aws](https://github.com/pulumi/pulumi-aws)
    1. [pulumi-gcp](https://github.com/pulumi/pulumi-gcp) ([example](doc/gcp-example.md))
    1. [pulumi-azure-native](https://github.com/pulumi/pulumi-azure-native)
       ([example](doc/azure-example.md))
    1. [pulumi-cloudflare](https://github.com/pulumi/pulumi-cloudflare)
    1. [pulumi-postgresql](https://github.com/pulumi/pulumi-postgresql)

1. Pulumi Java types are used as is, so existing pulumi-java docs and examples carry over.


# Usage

## AWS example

Serve a static website from a private S3 bucket through CloudFront

```scala
import org.ukiba.ko_pulumi.aws.{cloudfront, s3}
import org.ukiba.ko_pulumi.aws.syntax.all.*  // extension methods and IamFunctions
import org.ukiba.ko_pulumi.KoPulumiConf
import org.ukiba.ko_pulumi.syntax.all.{*, given}

import scala.language.implicitConversions

@main def run() = com.pulumi.Pulumi.run: ctx =>
  // propagate the logical name (`website`) to physical name and Name tag,
  // when the builder has `name` and `tags` setter methods.  Also protects resources by default.
  given KoPulumiConf = KoPulumiConf.PropagateLogicalNameAll.copy(defaultProtect = Some(true))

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
```

1. The site is empty until `index.html` is uploaded to the bucket.
1. [StaticWebsiteSuite](aws/test/src/StaticWebsiteSuite.scala) deploys the example
   to an emulator and reads a page through CloudFront.
1. See [Generated syntax](doc/generated-syntax.md) for settings that take several values or a map.
1. See [Comparisons with alternatives](doc/comparison-with-alternatives.md)
   for the same program written with pulumi-java and besom.


## Known limitations

1. Since [`com.pulumi.core.Output`](https://www.pulumi.com/docs/reference/pkg/java/com/pulumi/core/Output.html)
   represents an already-running computation (backed by `CompletableFuture`),
   converting [`cats.effect.IO`](https://typelevel.org/cats-effect/api/3.x/cats/effect/IO.html) into it
   requires `unsafeRun*` and breaks referential transparency.
    1. besom evaluates lazily and does not have this problem.


## Prerequisites

1. Pulumi (last tested with 3.282.0); mill needs 3.247.0 or later

    1. The recommended installation

        1. Mac: `brew install pulumi/tap/pulumi`
        1. Windows: `winget install --exact --id Pulumi.Pulumi`

    1. To upgrade

        1. Mac: `brew upgrade pulumi`
        1. Windows: `winget upgrade --exact --id Pulumi.Pulumi`

1. Scala 3.9 LTS or later

## mill 1.x

`build.mill`

```scala
def mvnDeps = Seq(mvn"org.ukiba::ko_pulumi-aws:7.58.0.3")
```

`Pulumi.yaml`, next to `build.mill`

```yaml
name: website
runtime:
  name: java
  options:
    mill-module: app  # the module in build.mill that contains the program
```

## sbt 2.x/1.x

`build.sbt`

```scala
libraryDependencies += "org.ukiba" %% "ko_pulumi-aws" % "7.58.0.3"
```

`Pulumi.yaml`, next to `build.sbt`

```yaml
name: website
runtime: java
```

## Run

Pulumi compiles and runs the program with mill or sbt, from `PATH` or from a launcher script
(`mill` or `sbt`) next to `Pulumi.yaml`:

    pulumi stack init dev
    pulumi config set aws:region us-east-1
    pulumi up

1. `pulumi up` needs
   [AWS credentials](https://www.pulumi.com/registry/packages/aws/installation-configuration/#credentials).
1. `pulumi destroy` refuses to delete the example's resources, which are protected.
   To delete them, empty the bucket and run

       pulumi state unprotect --all
       pulumi destroy


# Development

## Build environment

1. Recent Linux / macOS / Windows
    1. On Windows, upgrade PowerShell to version 7 or newer, as [mill](https://mill-build.org/) recommends.

## Generate the Scala wrappers

    ./mill _.generate
    ./mill _.compile

## Test

    ./mill __.test

1. `aws.test`, `gcp.test` and `azure-native.test` deploy to an emulator,
   which they run in a container:
   [Floci](https://github.com/floci-io/floci) for AWS,
   [Floci GCP](https://github.com/floci-io/floci-gcp) for GCP and
   [Floci Azure](https://github.com/floci-io/floci-az) for Azure.
    1. `azure-native.test` skips `StorageSuite`, which deploys, on systems other than Linux:
       [TODO.md](doc/TODO.md) says why.
    1. They need `pulumi` on `PATH`, and podman, nerdctl or docker:
       the first of the three whose `info` command succeeds runs the container.
    1. The first run pulls the emulator's image and downloads the Pulumi plugins it needs
       into `~/.pulumi/plugins`.
    1. Each module's `test/resources/Containerfile` names its emulator's image and settings,
       for example [aws/test/resources/Containerfile](aws/test/resources/Containerfile).

## Show the available dependency updates

    ./mill mill.scalalib.Dependency/showUpdates
