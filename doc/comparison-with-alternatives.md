# Comparisons with alternatives

The same program is written three ways below: it subscribes an SQS worker queue to an SNS topic.
Every resource is protected, and each resource's logical name is also used as its physical name and `Name` tag.

## pulumi-java

The program written directly against the pulumi-java API

```java
import com.pulumi.aws.sns.Topic;
import com.pulumi.aws.sns.TopicArgs;
import com.pulumi.aws.sns.TopicSubscription;
import com.pulumi.aws.sns.TopicSubscriptionArgs;
import com.pulumi.aws.sqs.Queue;
import com.pulumi.aws.sqs.QueueArgs;
import com.pulumi.aws.sqs.QueuePolicy;
import com.pulumi.aws.sqs.QueuePolicyArgs;
import com.pulumi.aws.sqs.inputs.PolicyDocumentArgs;
import com.pulumi.aws.iam.IamFunctions;
import com.pulumi.aws.iam.inputs.GetPolicyDocumentArgs;
import com.pulumi.aws.iam.inputs.GetPolicyDocumentStatementArgs;
import com.pulumi.aws.iam.inputs.GetPolicyDocumentStatementConditionArgs;
import com.pulumi.aws.iam.inputs.GetPolicyDocumentStatementPrincipalArgs;
import com.pulumi.resources.CustomResourceOptions;
import com.pulumi.core.Either;
import java.util.List;
import java.util.Map;

...

    var protectedOpts = CustomResourceOptions.builder().protect(true).build();

    var topic = new Topic("order-events", TopicArgs.builder()
        .name("order-events")
        .displayName("Order events")
        .tags(Map.of("Name", "order-events"))
        .build(), protectedOpts);

    var queue = new Queue("order-worker", QueueArgs.builder()
        .name("order-worker")
        .visibilityTimeoutSeconds(300)
        .tags(Map.of("Name", "order-worker"))
        .build(), protectedOpts);

    var policyDoc = IamFunctions.getPolicyDocument(GetPolicyDocumentArgs.builder()
        .statements(GetPolicyDocumentStatementArgs.builder()
            .effect("Allow")
            .principals(GetPolicyDocumentStatementPrincipalArgs.builder()
                .type("Service")
                .identifiers("sns.amazonaws.com")
                .build())
            .actions("sqs:SendMessage")
            .resources(queue.arn().applyValue(List::of))
            .conditions(GetPolicyDocumentStatementConditionArgs.builder()
                .test("ArnEquals")
                .variable("aws:SourceArn")
                .values(topic.arn().applyValue(List::of))
                .build())
            .build())
        .build());

    var queuePolicy = new QueuePolicy("order-worker-policy", QueuePolicyArgs.builder()
        .queueUrl(queue.url())
        .policy(policyDoc.applyValue(r -> Either.<String, PolicyDocumentArgs>ofLeft(r.json())))
        .build(), protectedOpts);

    var sub = new TopicSubscription("order-worker-sub", TopicSubscriptionArgs.builder()
        .topic(topic.arn())
        .protocol("sqs")
        .endpoint(queue.arn())
        .build(), CustomResourceOptions.builder().protect(true).dependsOn(queuePolicy).build());
```

## ko_pulumi

The same program in Scala 3 (optional braces syntax) with this library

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

## besom

The same program with [besom](https://github.com/VirtusLab/besom)

```scala
import besom.*
import besom.api.aws.{iam, sns, sqs}

val topic = sns.Topic("order-events",
  sns.TopicArgs(
    name = "order-events",
    displayName = "Order events",
    tags = Map("Name" -> "order-events")
  ),
  opts(protect = true)
)

val queue = sqs.Queue("order-worker",
  sqs.QueueArgs(
    name = "order-worker",
    visibilityTimeoutSeconds = 300,
    tags = Map("Name" -> "order-worker")
  ),
  opts(protect = true)
)

val policyDoc = iam.getPolicyDocument(iam.GetPolicyDocumentArgs(
  statements = List(iam.inputs.GetPolicyDocumentStatementArgs(
    effect = "Allow",
    principals = List(iam.inputs.GetPolicyDocumentStatementPrincipalArgs(
      `type` = "Service",
      identifiers = List("sns.amazonaws.com")
    )),
    actions = List("sqs:SendMessage"),
    resources = List(queue.arn),
    conditions = List(iam.inputs.GetPolicyDocumentStatementConditionArgs(
      test = "ArnEquals",
      variable = "aws:SourceArn",
      values = List(topic.arn)
    ))
  ))
))

val queuePolicy = sqs.QueuePolicy("order-worker-policy",
  sqs.QueuePolicyArgs(
    queueUrl = queue.url,
    policy = policyDoc.json  // this is nice
  ),
  opts(protect = true)
)

val sub = sns.TopicSubscription("order-worker-sub",
  sns.TopicSubscriptionArgs(
    topic = topic.arn,
    protocol = "sqs",
    endpoint = queue.arn
  ),
  opts(protect = true, dependsOn = List(queuePolicy))
)
```

1. The repeated `opts(protect = true)` can be factored into a shared value.

## Trade-offs

1. ko_pulumi uses the Pulumi Java types directly, so the provider's Java API doc applies as is.
   besom generates its own Scala types.
1. Since `com.pulumi.core.Output` represents an already-running computation,
   converting `cats.effect.IO` into it breaks referential transparency
   (see [Known limitations](../README.md#known-limitations)).
   besom evaluates lazily and does not have this problem.
