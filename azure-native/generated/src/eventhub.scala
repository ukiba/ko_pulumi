package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object eventhub:
  /**
   * The Application Group object
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01-preview.
   * 
   * Other available API versions: 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApplicationGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventhub.ApplicationGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventhub.ApplicationGroupArgs.builder
    com.pulumi.azurenative.eventhub.ApplicationGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single Event Hubs Cluster resource in List or Get operations.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Cluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventhub.ClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.eventhub.ClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.eventhub.Cluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in List or Get Consumer group operation
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConsumerGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventhub.ConsumerGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventhub.ConsumerGroupArgs.builder
    com.pulumi.azurenative.eventhub.ConsumerGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in List or Get Alias(Disaster Recovery configuration) operation
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DisasterRecoveryConfig(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventhub.DisasterRecoveryConfigArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventhub.DisasterRecoveryConfigArgs.builder
    com.pulumi.azurenative.eventhub.DisasterRecoveryConfig(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in List or Get Event Hub operation
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EventHub(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventhub.EventHubArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventhub.EventHubArgs.builder
    com.pulumi.azurenative.eventhub.EventHub(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in a List or Get AuthorizationRule operation
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EventHubAuthorizationRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventhub.EventHubAuthorizationRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventhub.EventHubAuthorizationRuleArgs.builder
    com.pulumi.azurenative.eventhub.EventHubAuthorizationRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object EventhubFunctions:
    /**
     * Gets an ApplicationGroup for a Namespace.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplicationGroup(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetApplicationGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.GetApplicationGroupResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetApplicationGroupArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getApplicationGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an ApplicationGroup for a Namespace.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplicationGroupPlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetApplicationGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.GetApplicationGroupResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetApplicationGroupPlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getApplicationGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the resource description of the specified Event Hubs Cluster.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCluster(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetClusterArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the resource description of the specified Event Hubs Cluster.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterPlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetClusterPlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a description for the specified consumer group.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConsumerGroup(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetConsumerGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.GetConsumerGroupResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetConsumerGroupArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getConsumerGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a description for the specified consumer group.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConsumerGroupPlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetConsumerGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.GetConsumerGroupResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetConsumerGroupPlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getConsumerGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves Alias(Disaster Recovery configuration) for primary or secondary namespace
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDisasterRecoveryConfig(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetDisasterRecoveryConfigArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.GetDisasterRecoveryConfigResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetDisasterRecoveryConfigArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getDisasterRecoveryConfig(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves Alias(Disaster Recovery configuration) for primary or secondary namespace
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDisasterRecoveryConfigPlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetDisasterRecoveryConfigPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.GetDisasterRecoveryConfigResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetDisasterRecoveryConfigPlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getDisasterRecoveryConfigPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an Event Hubs description for the specified Event Hub.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEventHub(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetEventHubArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.GetEventHubResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetEventHubArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getEventHub(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an Event Hubs description for the specified Event Hub.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEventHubPlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetEventHubPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.GetEventHubResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetEventHubPlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getEventHubPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an AuthorizationRule for an Event Hub by rule name.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEventHubAuthorizationRule(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetEventHubAuthorizationRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.GetEventHubAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetEventHubAuthorizationRuleArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getEventHubAuthorizationRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an AuthorizationRule for an Event Hub by rule name.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEventHubAuthorizationRulePlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetEventHubAuthorizationRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.GetEventHubAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetEventHubAuthorizationRulePlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getEventHubAuthorizationRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the description of the specified namespace.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespace(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetNamespaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.GetNamespaceResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetNamespaceArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getNamespace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the description of the specified namespace.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespacePlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetNamespacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.GetNamespaceResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetNamespacePlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getNamespacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an AuthorizationRule for a Namespace by rule name.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceAuthorizationRule(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetNamespaceAuthorizationRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.GetNamespaceAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetNamespaceAuthorizationRuleArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getNamespaceAuthorizationRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an AuthorizationRule for a Namespace by rule name.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceAuthorizationRulePlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetNamespaceAuthorizationRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.GetNamespaceAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetNamespaceAuthorizationRulePlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getNamespaceAuthorizationRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an IpFilterRule for a Namespace by rule name.
     * 
     * Uses Azure REST API version 2018-01-01-preview.
     */
    inline def getNamespaceIpFilterRule(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetNamespaceIpFilterRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.GetNamespaceIpFilterRuleResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetNamespaceIpFilterRuleArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getNamespaceIpFilterRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an IpFilterRule for a Namespace by rule name.
     * 
     * Uses Azure REST API version 2018-01-01-preview.
     */
    inline def getNamespaceIpFilterRulePlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetNamespaceIpFilterRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.GetNamespaceIpFilterRuleResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetNamespaceIpFilterRulePlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getNamespaceIpFilterRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets NetworkRuleSet for a Namespace.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceNetworkRuleSet(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetNamespaceNetworkRuleSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.GetNamespaceNetworkRuleSetResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetNamespaceNetworkRuleSetArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getNamespaceNetworkRuleSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets NetworkRuleSet for a Namespace.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceNetworkRuleSetPlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetNamespaceNetworkRuleSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.GetNamespaceNetworkRuleSetResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetNamespaceNetworkRuleSetPlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getNamespaceNetworkRuleSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an VirtualNetworkRule for a Namespace by rule name.
     * 
     * Uses Azure REST API version 2018-01-01-preview.
     */
    inline def getNamespaceVirtualNetworkRule(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetNamespaceVirtualNetworkRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.GetNamespaceVirtualNetworkRuleResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetNamespaceVirtualNetworkRuleArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getNamespaceVirtualNetworkRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an VirtualNetworkRule for a Namespace by rule name.
     * 
     * Uses Azure REST API version 2018-01-01-preview.
     */
    inline def getNamespaceVirtualNetworkRulePlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetNamespaceVirtualNetworkRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.GetNamespaceVirtualNetworkRuleResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetNamespaceVirtualNetworkRulePlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getNamespaceVirtualNetworkRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a description for the specified Private Endpoint Connection name.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a description for the specified Private Endpoint Connection name.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of an EventHub schema group.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchemaRegistry(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetSchemaRegistryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.GetSchemaRegistryResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetSchemaRegistryArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getSchemaRegistry(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of an EventHub schema group.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchemaRegistryPlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.GetSchemaRegistryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.GetSchemaRegistryResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.GetSchemaRegistryPlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.getSchemaRegistryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the primary and secondary connection strings for the Namespace.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDisasterRecoveryConfigKeys(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.ListDisasterRecoveryConfigKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.ListDisasterRecoveryConfigKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.ListDisasterRecoveryConfigKeysArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.listDisasterRecoveryConfigKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the primary and secondary connection strings for the Namespace.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDisasterRecoveryConfigKeysPlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.ListDisasterRecoveryConfigKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.ListDisasterRecoveryConfigKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.ListDisasterRecoveryConfigKeysPlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.listDisasterRecoveryConfigKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the ACS and SAS connection strings for the Event Hub.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listEventHubKeys(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.ListEventHubKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.ListEventHubKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.ListEventHubKeysArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.listEventHubKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the ACS and SAS connection strings for the Event Hub.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listEventHubKeysPlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.ListEventHubKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.ListEventHubKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.ListEventHubKeysPlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.listEventHubKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the primary and secondary connection strings for the Namespace.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNamespaceKeys(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.ListNamespaceKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventhub.outputs.ListNamespaceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.ListNamespaceKeysArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.listNamespaceKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the primary and secondary connection strings for the Namespace.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNamespaceKeysPlain(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.ListNamespaceKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventhub.outputs.ListNamespaceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.ListNamespaceKeysPlainArgs.builder
      com.pulumi.azurenative.eventhub.EventhubFunctions.listNamespaceKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Single Namespace item in List or Get Operation
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:eventhub:Namespace NamespaceSample /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.EventHub/namespaces/{namespaceName}
   * ```
   */
  inline def Namespace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventhub.NamespaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.eventhub.NamespaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.eventhub.Namespace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in a List or Get AuthorizationRule operation
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NamespaceAuthorizationRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventhub.NamespaceAuthorizationRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventhub.NamespaceAuthorizationRuleArgs.builder
    com.pulumi.azurenative.eventhub.NamespaceAuthorizationRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in a List or Get IpFilterRules operation
   * 
   * Uses Azure REST API version 2018-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-01-01-preview.
   */
  inline def NamespaceIpFilterRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventhub.NamespaceIpFilterRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventhub.NamespaceIpFilterRuleArgs.builder
    com.pulumi.azurenative.eventhub.NamespaceIpFilterRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Description of topic resource.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NamespaceNetworkRuleSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventhub.NamespaceNetworkRuleSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventhub.NamespaceNetworkRuleSetArgs.builder
    com.pulumi.azurenative.eventhub.NamespaceNetworkRuleSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in a List or Get VirtualNetworkRules operation
   * 
   * Uses Azure REST API version 2018-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-01-01-preview.
   */
  inline def NamespaceVirtualNetworkRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventhub.NamespaceVirtualNetworkRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventhub.NamespaceVirtualNetworkRuleArgs.builder
    com.pulumi.azurenative.eventhub.NamespaceVirtualNetworkRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Properties of the PrivateEndpointConnection.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventhub.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventhub.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.eventhub.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in List or Get Schema Group operation
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01-preview.
   * 
   * Other available API versions: 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-05-01-preview, 2025-05-01-preview, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SchemaRegistry(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventhub.SchemaRegistryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventhub.SchemaRegistryArgs.builder
    com.pulumi.azurenative.eventhub.SchemaRegistry(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
