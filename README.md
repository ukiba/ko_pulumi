Scala wrapper libraries for [pulumi-java](https://github.com/pulumi/pulumi-java).

1. Scala syntaxes (methods and extensions) are generated for the following providers:
    1. [pulumi-aws](https://github.com/pulumi/pulumi-aws)
    1. [pulumi-gcp](https://github.com/pulumi/pulumi-gcp)
    1. [pulumi-azure](https://github.com/pulumi/pulumi-azure)
    1. [pulumi-cloudflare](https://github.com/pulumi/pulumi-cloudflare)
    1. [pulumi-postgresql](https://github.com/pulumi/pulumi-postgresql)

1. The syntax and implicit conversions are provided to make the code concise.
    1. Pulumi Java types are used as is, so existing pulumi-java docs and examples carry over.


## Runtime environment

1. Pulumi 3.279.0 or later

    1. The recommended installation

        1. Mac: `brew install pulumi/tap/pulumi`
        1. Windows: `winget install --exact --id Pulumi.Pulumi`

    1. To upgrade already installed version

        1. Mac: `brew upgrade pulumi`
        1. Windows: `winget upgrade --exact --id Pulumi.Pulumi`


## Example

Scala 3 (optional braces syntax) code to fan out SNS topic messages to an SQS worker queue

```scala
import org.ukiba.ko_pulumi.aws.syntax.all.*
import org.ukiba.ko_pulumi.aws.{sns, sqs}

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


## Build

### Build environment

1. Recent Linux / macOS / Windows
    1. On Windows, upgrade PowerShell to version 7 or newer, as [mill](https://mill-build.org/) recommends.

1. [mill](https://mill-build.org/) bootstrap scripts, which download mill and Java, have been committed

### Generate the Scala wrappers

    ./mill _.generate
    ./mill _.compile


## Development

### Show the available dependency updates

    ./mill mill.scalalib.Dependency/showUpdates
