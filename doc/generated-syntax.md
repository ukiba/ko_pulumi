# Generated syntax

## Nested settings

pulumi-java takes a nested setting as `XxxArgs` values. ko_pulumi adds a method of the same name
that takes functions on the builder of `XxxArgs`.

### One value

```scala
// no need to import com.pulumi.aws.cloudfront.inputs.DistributionRestrictionsArgs
// no need to import com.pulumi.aws.cloudfront.inputs.DistributionRestrictionsGeoRestrictionArgs
.restrictions:
  _.geoRestriction:
    _.restrictionType("none")
```

### Several values

```scala
// no need to import com.pulumi.aws.cloudfront.inputs.DistributionOriginArgs
.origins(
  _.originId("pages") .domainName(pages.bucketRegionalDomainName),
  _.originId("images").domainName(images.bucketRegionalDomainName),
)
```

### One of two types

Where pulumi-java accepts either of two `XxxArgs` types, nothing is added, because Scala could not
infer the type of `_`. Pass the pulumi-java value, whose own settings have the generated syntax:

```scala
import com.pulumi.azurenative.cosmosdb.inputs.PeriodicModeBackupPolicyArgs

.backupPolicy:
  PeriodicModeBackupPolicyArgs.builder
    .periodicModeProperties(_.backupIntervalInMinutes(240))
    .build
```

### A map

Where pulumi-java takes a `Map<String, XxxArgs>`, chain an `entry` call for each key:

```scala
// no need to import com.pulumi.cloudflare.inputs.PagesProjectDeploymentConfigsProductionEnvVarsArgs
.envVars:
  _ .entry("API_URL"):
      _.`type`("plain_text") .value("https://example.com")
    .entry("API_TOKEN"):
      _.`type`("secret_text").value(apiToken)
```

1. Pairs like `"API_URL" -> (_.value("https://example.com"))` do not compile,
   because Scala cannot infer the type of `_`.
1. To add entries from a collection, fold over it:

   ```scala
   .envVars: entries =>
     urls.foldLeft(entries):
       case (entries, (name, url)) =>
         entries.entry(name):
           _.`type`("plain_text").value(url)
   ```
