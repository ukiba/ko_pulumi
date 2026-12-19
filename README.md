Scala wrapper libraries for [pulumi-java](https://github.com/pulumi/pulumi-java).

1. Scala syntaxes (methods and extensions) are generated for the following providers:
    1. [pulumi-aws](https://github.com/pulumi/pulumi-aws)
    1. [pulumi-gcp](https://github.com/pulumi/pulumi-gcp)
    1. [pulumi-azure](https://github.com/pulumi/pulumi-azure)
    1. [pulumi-cloudflare](https://github.com/pulumi/pulumi-cloudflare)
    1. [pulumi-postgresql](https://github.com/pulumi/pulumi-postgresql)

1. The syntax and implicit conversions are provided to make the code concise.
    1. Pulumi Java types are used as is, so existing pulumi-java docs and examples carry over.


# Usage

## Example

Subscribe an SQS worker queue to an SNS topic

```scala
import org.ukiba.ko_pulumi.*, syntax.all.{*, given}, aws.syntax.all.*
import org.ukiba.ko_pulumi.aws.{sns, sqs}

import scala.language.implicitConversions

// propagate the logical name (e.g. `order-events`) to physical name and Name tag,
// when the builder has `name` and `tags` setter methods.  Also protects resources by default.
given KoPulumiConf = KoPulumiConf.PropagateLogicalNameAll.copy(defaultProtect = Some(true))

val topic = sns.Topic("order-events"):
  _.displayName("Order events")

val queue = sqs.Queue("order-worker"):
  _.visibilityTimeoutSeconds(300)

val policyDoc = IamFunctions.getPolicyDocument:
  _.statements:
    _ .effect("Allow")
      .principals:
        _ .`type`("Service")
          .identifiers("sns.amazonaws.com")
      .actions("sqs:SendMessage")
      .resources(queue.arn)
      .conditions:
        _ .test("ArnEquals")
          .variable("aws:SourceArn")
          .values(topic.arn)

val queuePolicy = sqs.QueuePolicy("order-worker-policy"):
  _ .queueUrl(queue.url)
    .policy(policyDoc.map(doc => Left(doc.json)))

val sub = sns.TopicSubscription("order-worker-sub", _.dependsOn(queuePolicy)):
  _ .topic(topic.arn)
    .protocol("sqs")
    .endpoint(queue.arn)
```

1. All the extension methods are thin wrappers for the Java methods of the same name,
   so the provider's Java API docs apply.

See [Comparisons with alternatives](doc/comparison-with-alternatives.md) for the same program written with
pulumi-java and besom.


## Known limitations

1. Since [`com.pulumi.core.Output`](https://www.pulumi.com/docs/reference/pkg/java/com/pulumi/core/Output.html)
   represents an already-running computation (backed by `CompletableFuture`),
   converting [`cats.effect.IO`](https://typelevel.org/cats-effect/api/3.x/cats/effect/IO.html) into it
   requires `unsafeRun*` and breaks referential transparency.
    1. besom evaluates lazily and does not have this problem.


## Prerequisites

1. Pulumi (last tested with 3.281.0)

    1. The recommended installation

        1. Mac: `brew install pulumi/tap/pulumi`
        1. Windows: `winget install --exact --id Pulumi.Pulumi`

    1. To upgrade

        1. Mac: `brew upgrade pulumi`
        1. Windows: `winget upgrade --exact --id Pulumi.Pulumi`

1. Scala 3.10 or later

## mill 1.x

`build.mill`

```scala
def mvnDeps = Seq(mvn"org.ukiba::ko_pulumi-aws:7.58.0.2")
```

## sbt 2.x/1.x

`build.sbt`

```scala
libraryDependencies += "org.ukiba" %% "ko_pulumi-aws" % "7.58.0.2"
```

## GitHub Packages instead of Maven Central

The modules are also published to GitHub Packages, which requires a token to download even public packages:
either GitHub CLI's token or a PAT ([personal access token](https://github.com/settings/tokens), classic),
with the `read:packages` scope.

1. GitHub CLI's token: If `gh auth status` does not list `read:packages`, add it

   ```sh
   gh auth refresh -h github.com -s read:packages
   ```

### mill 1.x

1. `build.mill`

   ```scala
   def repositories = Seq("https://maven.pkg.github.com/ukiba/ko_pulumi")
   def mvnDeps = Seq(mvn"org.ukiba::ko_pulumi-aws:7.55.0.1")
   ```

1. `mill` reads the GitHub token through coursier in either of the following ways:

    1. GitHub CLI's token

        ```sh
        export COURSIER_CREDENTIALS="maven.pkg.github.com $(gh api user --jq .login):$(gh auth token)"
        ```

    1. PAT in coursier's credentials file
        1. macOS: `~/Library/Application Support/Coursier/credentials.properties`
        1. Windows: `%APPDATA%\Coursier\config\credentials.properties`
        1. Linux: `~/.config/coursier/credentials.properties`

        ```properties
        github.host=maven.pkg.github.com
        github.username=<GitHub user>
        github.password=<token>
        ```

### sbt 2.x/1.x

1. `build.sbt`

   ```scala
   resolvers += "GitHub Package Registry" at "https://maven.pkg.github.com/ukiba/ko_pulumi"
   credentials += Credentials("GitHub Package Registry", "maven.pkg.github.com",
       sys.env("GITHUB_PKG_LOGIN"), sys.env("GITHUB_PKG_TOKEN"))
   libraryDependencies += "org.ukiba" %% "ko_pulumi-aws" % "7.55.0.1"
   ```

1. `sbt` reads the GitHub token through the `credentials` setting,
   not through `COURSIER_CREDENTIALS` or coursier's credentials file

    1. GitHub CLI's token

        ```sh
        export GITHUB_PKG_TOKEN="$(gh auth token)"
        export GITHUB_PKG_LOGIN="$(gh api user --jq .login)"
        ```

    1. PAT: set `GITHUB_PKG_TOKEN` to it and `GITHUB_PKG_LOGIN` to your GitHub user

    1. Naming the variable `GITHUB_TOKEN` makes `gh` use it, which makes `git push` use it


# Build

## Build environment

1. Recent Linux / macOS / Windows
    1. On Windows, upgrade PowerShell to version 7 or newer, as [mill](https://mill-build.org/) recommends.

## Generate the Scala wrappers

    ./mill _.generate
    ./mill _.compile

## Test

    ./mill __.test

1. `aws.test` and `gcp.test` deploy to an emulator, which they run in a container:
   [Floci](https://github.com/floci-io/floci) for AWS and
   [Floci GCP](https://github.com/floci-io/floci-gcp) for GCP.
    1. They need `pulumi` on `PATH`, and podman, nerdctl or docker:
       the first of the three whose `info` command succeeds runs the container.
    1. The first run pulls the emulator's image and downloads the Pulumi plugins it needs
       into `~/.pulumi/plugins`.
    1. `flociAwsVersion` and `flociGcpVersion` in `build.mill` name the emulators' versions.

## Show the available dependency updates

    ./mill mill.scalalib.Dependency/showUpdates
