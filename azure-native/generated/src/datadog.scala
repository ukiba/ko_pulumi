package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object datadog:
  object DatadogFunctions:
    /**
     * Marketplace Subscription and Organization details to which resource gets billed into.
     * 
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBillingInfo(args: Endofunction[com.pulumi.azurenative.datadog.inputs.GetBillingInfoArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datadog.outputs.GetBillingInfoResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.GetBillingInfoArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.getBillingInfo(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Marketplace Subscription and Organization details to which resource gets billed into.
     * 
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBillingInfoPlain(args: Endofunction[com.pulumi.azurenative.datadog.inputs.GetBillingInfoPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datadog.outputs.GetBillingInfoResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.GetBillingInfoPlainArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.getBillingInfoPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2022-06-01, 2022-08-01, 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitor(args: Endofunction[com.pulumi.azurenative.datadog.inputs.GetMonitorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datadog.outputs.GetMonitorResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.GetMonitorArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.getMonitor(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2022-06-01, 2022-08-01, 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitorPlain(args: Endofunction[com.pulumi.azurenative.datadog.inputs.GetMonitorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datadog.outputs.GetMonitorResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.GetMonitorPlainArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.getMonitorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the default application key.
     * 
     * Uses Azure REST API version 2025-11-03-preview.
     * 
     * Other available API versions: 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitorDefaultApplicationKey(args: Endofunction[com.pulumi.azurenative.datadog.inputs.GetMonitorDefaultApplicationKeyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datadog.outputs.GetMonitorDefaultApplicationKeyResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.GetMonitorDefaultApplicationKeyArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.getMonitorDefaultApplicationKey(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the default application key.
     * 
     * Uses Azure REST API version 2025-11-03-preview.
     * 
     * Other available API versions: 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitorDefaultApplicationKeyPlain(args: Endofunction[com.pulumi.azurenative.datadog.inputs.GetMonitorDefaultApplicationKeyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datadog.outputs.GetMonitorDefaultApplicationKeyResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.GetMonitorDefaultApplicationKeyPlainArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.getMonitorDefaultApplicationKeyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2022-06-01, 2022-08-01, 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitorDefaultKey(args: Endofunction[com.pulumi.azurenative.datadog.inputs.GetMonitorDefaultKeyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datadog.outputs.GetMonitorDefaultKeyResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.GetMonitorDefaultKeyArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.getMonitorDefaultKey(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2022-06-01, 2022-08-01, 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitorDefaultKeyPlain(args: Endofunction[com.pulumi.azurenative.datadog.inputs.GetMonitorDefaultKeyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datadog.outputs.GetMonitorDefaultKeyResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.GetMonitorDefaultKeyPlainArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.getMonitorDefaultKeyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The request to update subscriptions needed to be monitored by the Datadog monitor resource.
     * 
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitoredSubscription(args: Endofunction[com.pulumi.azurenative.datadog.inputs.GetMonitoredSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datadog.outputs.GetMonitoredSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.GetMonitoredSubscriptionArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.getMonitoredSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The request to update subscriptions needed to be monitored by the Datadog monitor resource.
     * 
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitoredSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.datadog.inputs.GetMonitoredSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datadog.outputs.GetMonitoredSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.GetMonitoredSubscriptionPlainArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.getMonitoredSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Response of a list operation.
     * 
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2022-06-01, 2022-08-01, 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listMonitorApiKeys(args: Endofunction[com.pulumi.azurenative.datadog.inputs.ListMonitorApiKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datadog.outputs.ListMonitorApiKeysResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.ListMonitorApiKeysArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.listMonitorApiKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Response of a list operation.
     * 
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2022-06-01, 2022-08-01, 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listMonitorApiKeysPlain(args: Endofunction[com.pulumi.azurenative.datadog.inputs.ListMonitorApiKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datadog.outputs.ListMonitorApiKeysResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.ListMonitorApiKeysPlainArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.listMonitorApiKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Response of a list operation.
     * 
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2022-06-01, 2022-08-01, 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listMonitorHosts(args: Endofunction[com.pulumi.azurenative.datadog.inputs.ListMonitorHostsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datadog.outputs.ListMonitorHostsResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.ListMonitorHostsArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.listMonitorHosts(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Response of a list operation.
     * 
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2022-06-01, 2022-08-01, 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listMonitorHostsPlain(args: Endofunction[com.pulumi.azurenative.datadog.inputs.ListMonitorHostsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datadog.outputs.ListMonitorHostsResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.ListMonitorHostsPlainArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.listMonitorHostsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Response of a list operation.
     * 
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2022-06-01, 2022-08-01, 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listMonitorLinkedResources(args: Endofunction[com.pulumi.azurenative.datadog.inputs.ListMonitorLinkedResourcesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datadog.outputs.ListMonitorLinkedResourcesResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.ListMonitorLinkedResourcesArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.listMonitorLinkedResources(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Response of a list operation.
     * 
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2022-06-01, 2022-08-01, 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listMonitorLinkedResourcesPlain(args: Endofunction[com.pulumi.azurenative.datadog.inputs.ListMonitorLinkedResourcesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datadog.outputs.ListMonitorLinkedResourcesResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.ListMonitorLinkedResourcesPlainArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.listMonitorLinkedResourcesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Response of a list operation.
     * 
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2022-06-01, 2022-08-01, 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listMonitorMonitoredResources(args: Endofunction[com.pulumi.azurenative.datadog.inputs.ListMonitorMonitoredResourcesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datadog.outputs.ListMonitorMonitoredResourcesResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.ListMonitorMonitoredResourcesArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.listMonitorMonitoredResources(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Response of a list operation.
     * 
     * Uses Azure REST API version 2023-10-20.
     * 
     * Other available API versions: 2022-06-01, 2022-08-01, 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listMonitorMonitoredResourcesPlain(args: Endofunction[com.pulumi.azurenative.datadog.inputs.ListMonitorMonitoredResourcesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datadog.outputs.ListMonitorMonitoredResourcesResult] =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.ListMonitorMonitoredResourcesPlainArgs.builder
      com.pulumi.azurenative.datadog.DatadogFunctions.listMonitorMonitoredResourcesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Uses Azure REST API version 2023-10-20. In version 2.x of the Azure Native provider, it used API version 2022-06-01.
   * 
   * Other available API versions: 2022-06-01, 2022-08-01, 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Monitor(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datadog.MonitorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.datadog.MonitorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.datadog.Monitor(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The request to update subscriptions needed to be monitored by the Datadog monitor resource.
   * 
   * Uses Azure REST API version 2023-10-20. In version 2.x of the Azure Native provider, it used API version 2023-01-01.
   * 
   * Other available API versions: 2023-01-01, 2023-07-07, 2024-03-01, 2025-01-07, 2025-06-11, 2025-11-03-preview, 2025-12-26-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datadog [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MonitoredSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datadog.MonitoredSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datadog.MonitoredSubscriptionArgs.builder
    com.pulumi.azurenative.datadog.MonitoredSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
