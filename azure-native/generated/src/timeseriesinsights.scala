package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object timeseriesinsights:
  /**
   * An access policy is used to grant users and applications access to the environment. Roles are assigned to service principals in Azure Active Directory. These roles define the actions the principal can perform through the Time Series Insights data plane APIs.
   * 
   * Uses Azure REST API version 2020-05-15. In version 2.x of the Azure Native provider, it used API version 2020-05-15.
   * 
   * Other available API versions: 2021-03-31-preview, 2021-06-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native timeseriesinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AccessPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.timeseriesinsights.AccessPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.timeseriesinsights.AccessPolicyArgs.builder
    com.pulumi.azurenative.timeseriesinsights.AccessPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An event source that receives its data from an Azure EventHub.
   * 
   * Uses Azure REST API version 2020-05-15. In version 2.x of the Azure Native provider, it used API version 2020-05-15.
   */
  inline def EventHubEventSource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.timeseriesinsights.EventHubEventSourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.timeseriesinsights.EventHubEventSourceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.timeseriesinsights.EventHubEventSource(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An environment is a set of time-series data available for query, and is the top level Azure Time Series Insights resource. Gen1 environments have data retention limits.
   * 
   * Uses Azure REST API version 2020-05-15. In version 2.x of the Azure Native provider, it used API version 2020-05-15.
   */
  inline def Gen1Environment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.timeseriesinsights.Gen1EnvironmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.timeseriesinsights.Gen1EnvironmentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.timeseriesinsights.Gen1Environment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An environment is a set of time-series data available for query, and is the top level Azure Time Series Insights resource. Gen2 environments do not have set data retention limits.
   * 
   * Uses Azure REST API version 2020-05-15. In version 2.x of the Azure Native provider, it used API version 2020-05-15.
   */
  inline def Gen2Environment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.timeseriesinsights.Gen2EnvironmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.timeseriesinsights.Gen2EnvironmentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.timeseriesinsights.Gen2Environment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An event source that receives its data from an Azure IoTHub.
   * 
   * Uses Azure REST API version 2020-05-15. In version 2.x of the Azure Native provider, it used API version 2020-05-15.
   */
  inline def IoTHubEventSource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.timeseriesinsights.IoTHubEventSourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.timeseriesinsights.IoTHubEventSourceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.timeseriesinsights.IoTHubEventSource(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A reference data set provides metadata about the events in an environment. Metadata in the reference data set will be joined with events as they are read from event sources. The metadata that makes up the reference data set is uploaded or modified through the Time Series Insights data plane APIs.
   * 
   * Uses Azure REST API version 2020-05-15. In version 2.x of the Azure Native provider, it used API version 2020-05-15.
   * 
   * Other available API versions: 2021-03-31-preview, 2021-06-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native timeseriesinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ReferenceDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.timeseriesinsights.ReferenceDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.timeseriesinsights.ReferenceDataSetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.timeseriesinsights.ReferenceDataSet(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object TimeseriesinsightsFunctions:
    /**
     * Gets the access policy with the specified name in the specified environment.
     * 
     * Uses Azure REST API version 2020-05-15.
     * 
     * Other available API versions: 2021-03-31-preview, 2021-06-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native timeseriesinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccessPolicy(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.GetAccessPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.timeseriesinsights.outputs.GetAccessPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.GetAccessPolicyArgs.builder
      com.pulumi.azurenative.timeseriesinsights.TimeseriesinsightsFunctions.getAccessPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the access policy with the specified name in the specified environment.
     * 
     * Uses Azure REST API version 2020-05-15.
     * 
     * Other available API versions: 2021-03-31-preview, 2021-06-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native timeseriesinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccessPolicyPlain(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.GetAccessPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.timeseriesinsights.outputs.GetAccessPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.GetAccessPolicyPlainArgs.builder
      com.pulumi.azurenative.timeseriesinsights.TimeseriesinsightsFunctions.getAccessPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the event source with the specified name in the specified environment.
     * 
     * Uses Azure REST API version 2020-05-15.
     */
    inline def getEventHubEventSource(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.GetEventHubEventSourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.timeseriesinsights.outputs.GetEventHubEventSourceResult] =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.GetEventHubEventSourceArgs.builder
      com.pulumi.azurenative.timeseriesinsights.TimeseriesinsightsFunctions.getEventHubEventSource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the event source with the specified name in the specified environment.
     * 
     * Uses Azure REST API version 2020-05-15.
     */
    inline def getEventHubEventSourcePlain(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.GetEventHubEventSourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.timeseriesinsights.outputs.GetEventHubEventSourceResult] =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.GetEventHubEventSourcePlainArgs.builder
      com.pulumi.azurenative.timeseriesinsights.TimeseriesinsightsFunctions.getEventHubEventSourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the environment with the specified name in the specified subscription and resource group.
     * 
     * Uses Azure REST API version 2020-05-15.
     */
    inline def getGen1Environment(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.GetGen1EnvironmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.timeseriesinsights.outputs.GetGen1EnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.GetGen1EnvironmentArgs.builder
      com.pulumi.azurenative.timeseriesinsights.TimeseriesinsightsFunctions.getGen1Environment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the environment with the specified name in the specified subscription and resource group.
     * 
     * Uses Azure REST API version 2020-05-15.
     */
    inline def getGen1EnvironmentPlain(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.GetGen1EnvironmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.timeseriesinsights.outputs.GetGen1EnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.GetGen1EnvironmentPlainArgs.builder
      com.pulumi.azurenative.timeseriesinsights.TimeseriesinsightsFunctions.getGen1EnvironmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the environment with the specified name in the specified subscription and resource group.
     * 
     * Uses Azure REST API version 2020-05-15.
     */
    inline def getGen2Environment(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.GetGen2EnvironmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.timeseriesinsights.outputs.GetGen2EnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.GetGen2EnvironmentArgs.builder
      com.pulumi.azurenative.timeseriesinsights.TimeseriesinsightsFunctions.getGen2Environment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the environment with the specified name in the specified subscription and resource group.
     * 
     * Uses Azure REST API version 2020-05-15.
     */
    inline def getGen2EnvironmentPlain(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.GetGen2EnvironmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.timeseriesinsights.outputs.GetGen2EnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.GetGen2EnvironmentPlainArgs.builder
      com.pulumi.azurenative.timeseriesinsights.TimeseriesinsightsFunctions.getGen2EnvironmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the event source with the specified name in the specified environment.
     * 
     * Uses Azure REST API version 2020-05-15.
     */
    inline def getIoTHubEventSource(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.GetIoTHubEventSourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.timeseriesinsights.outputs.GetIoTHubEventSourceResult] =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.GetIoTHubEventSourceArgs.builder
      com.pulumi.azurenative.timeseriesinsights.TimeseriesinsightsFunctions.getIoTHubEventSource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the event source with the specified name in the specified environment.
     * 
     * Uses Azure REST API version 2020-05-15.
     */
    inline def getIoTHubEventSourcePlain(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.GetIoTHubEventSourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.timeseriesinsights.outputs.GetIoTHubEventSourceResult] =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.GetIoTHubEventSourcePlainArgs.builder
      com.pulumi.azurenative.timeseriesinsights.TimeseriesinsightsFunctions.getIoTHubEventSourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the reference data set with the specified name in the specified environment.
     * 
     * Uses Azure REST API version 2020-05-15.
     * 
     * Other available API versions: 2021-03-31-preview, 2021-06-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native timeseriesinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getReferenceDataSet(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.GetReferenceDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.timeseriesinsights.outputs.GetReferenceDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.GetReferenceDataSetArgs.builder
      com.pulumi.azurenative.timeseriesinsights.TimeseriesinsightsFunctions.getReferenceDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the reference data set with the specified name in the specified environment.
     * 
     * Uses Azure REST API version 2020-05-15.
     * 
     * Other available API versions: 2021-03-31-preview, 2021-06-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native timeseriesinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getReferenceDataSetPlain(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.GetReferenceDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.timeseriesinsights.outputs.GetReferenceDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.GetReferenceDataSetPlainArgs.builder
      com.pulumi.azurenative.timeseriesinsights.TimeseriesinsightsFunctions.getReferenceDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
