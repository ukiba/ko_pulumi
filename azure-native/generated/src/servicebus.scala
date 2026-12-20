package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object servicebus:
  /**
   * The &#34;\$Default&#34; rule that Azure automatically creates alongside every ServiceBus subscription.
   * 
   * By default this rule has a TrueFilter, which allows all messages through to the subscription. This resource lets
   * you manage that rule directly: update its filter (e.g. to a SqlFilter or CorrelationFilter), or delete this
   * resource to remove the rule entirely.
   * 
   * Unlike `Rule`, this resource has no `ruleName` input since it always refers to the &#34;\$Default&#34; rule that Azure
   * creates for you; there&#39;s no need to construct or import its resource ID by hand.
   * 
   * Note: deleting this resource permanently removes the &#34;\$Default&#34; rule from the subscription. If no other rules
   * exist afterwards, the subscription will not receive any messages from the topic.
   * 
   * See [Issue #4489](https://github.com/pulumi/pulumi-azure-native/issues/4489) for more details on the problem this
   * resource solves.
   * 
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:servicebus:DefaultRule myresource1 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.ServiceBus/namespaces/{namespaceName}/topics/{topicName}/subscriptions/{subscriptionName}/rules/\$Default
   * ```
   */
  inline def DefaultRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.DefaultRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicebus.DefaultRuleArgs.builder
    com.pulumi.azurenative.servicebus.DefaultRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in List or Get Alias(Disaster Recovery configuration) operation
   * 
   * Uses Azure REST API version 2026-01-01. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DisasterRecoveryConfig(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.DisasterRecoveryConfigArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicebus.DisasterRecoveryConfigArgs.builder
    com.pulumi.azurenative.servicebus.DisasterRecoveryConfig(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in List or Get Migration Config operation
   * 
   * Uses Azure REST API version 2026-01-01. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MigrationConfig(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.MigrationConfigArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicebus.MigrationConfigArgs.builder
    com.pulumi.azurenative.servicebus.MigrationConfig(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Description of a namespace resource.
   * 
   * Uses Azure REST API version 2026-01-01. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Namespace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.NamespaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicebus.NamespaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicebus.Namespace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Description of a namespace authorization rule.
   * 
   * Uses Azure REST API version 2026-01-01. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NamespaceAuthorizationRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.NamespaceAuthorizationRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicebus.NamespaceAuthorizationRuleArgs.builder
    com.pulumi.azurenative.servicebus.NamespaceAuthorizationRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in a List or Get IpFilterRules operation
   * 
   * Uses Azure REST API version 2018-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-01-01-preview.
   */
  inline def NamespaceIpFilterRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.NamespaceIpFilterRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicebus.NamespaceIpFilterRuleArgs.builder
    com.pulumi.azurenative.servicebus.NamespaceIpFilterRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Description of NetworkRuleSet resource.
   * 
   * Uses Azure REST API version 2026-01-01. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NamespaceNetworkRuleSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.NamespaceNetworkRuleSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicebus.NamespaceNetworkRuleSetArgs.builder
    com.pulumi.azurenative.servicebus.NamespaceNetworkRuleSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in a List or Get VirtualNetworkRules operation
   * 
   * Uses Azure REST API version 2018-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-01-01-preview.
   */
  inline def NamespaceVirtualNetworkRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.NamespaceVirtualNetworkRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicebus.NamespaceVirtualNetworkRuleArgs.builder
    com.pulumi.azurenative.servicebus.NamespaceVirtualNetworkRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Properties of the PrivateEndpointConnection.
   * 
   * Uses Azure REST API version 2026-01-01. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicebus.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.servicebus.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Description of queue Resource.
   * 
   * Uses Azure REST API version 2026-01-01. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Queue(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.QueueArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicebus.QueueArgs.builder
    com.pulumi.azurenative.servicebus.Queue(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Description of a namespace authorization rule.
   * 
   * Uses Azure REST API version 2026-01-01. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def QueueAuthorizationRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.QueueAuthorizationRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicebus.QueueAuthorizationRuleArgs.builder
    com.pulumi.azurenative.servicebus.QueueAuthorizationRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Description of Rule Resource.
   * 
   * Uses Azure REST API version 2026-01-01. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Rule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.RuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicebus.RuleArgs.builder
    com.pulumi.azurenative.servicebus.Rule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ServicebusFunctions:
    /**
     * Retrieves Alias(Disaster Recovery configuration) for primary or secondary namespace
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDisasterRecoveryConfig(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetDisasterRecoveryConfigArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.GetDisasterRecoveryConfigResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetDisasterRecoveryConfigArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getDisasterRecoveryConfig(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves Alias(Disaster Recovery configuration) for primary or secondary namespace
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDisasterRecoveryConfigPlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetDisasterRecoveryConfigPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.GetDisasterRecoveryConfigResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetDisasterRecoveryConfigPlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getDisasterRecoveryConfigPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves Migration Config
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMigrationConfig(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetMigrationConfigArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.GetMigrationConfigResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetMigrationConfigArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getMigrationConfig(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves Migration Config
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMigrationConfigPlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetMigrationConfigPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.GetMigrationConfigResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetMigrationConfigPlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getMigrationConfigPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a description for the specified namespace.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespace(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetNamespaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.GetNamespaceResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetNamespaceArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getNamespace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a description for the specified namespace.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespacePlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetNamespacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.GetNamespaceResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetNamespacePlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getNamespacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an authorization rule for a namespace by rule name.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceAuthorizationRule(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetNamespaceAuthorizationRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.GetNamespaceAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetNamespaceAuthorizationRuleArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getNamespaceAuthorizationRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an authorization rule for a namespace by rule name.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceAuthorizationRulePlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetNamespaceAuthorizationRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.GetNamespaceAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetNamespaceAuthorizationRulePlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getNamespaceAuthorizationRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an IpFilterRule for a Namespace by rule name.
     * 
     * Uses Azure REST API version 2018-01-01-preview.
     */
    inline def getNamespaceIpFilterRule(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetNamespaceIpFilterRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.GetNamespaceIpFilterRuleResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetNamespaceIpFilterRuleArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getNamespaceIpFilterRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an IpFilterRule for a Namespace by rule name.
     * 
     * Uses Azure REST API version 2018-01-01-preview.
     */
    inline def getNamespaceIpFilterRulePlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetNamespaceIpFilterRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.GetNamespaceIpFilterRuleResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetNamespaceIpFilterRulePlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getNamespaceIpFilterRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets NetworkRuleSet for a Namespace.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceNetworkRuleSet(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetNamespaceNetworkRuleSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.GetNamespaceNetworkRuleSetResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetNamespaceNetworkRuleSetArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getNamespaceNetworkRuleSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets NetworkRuleSet for a Namespace.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceNetworkRuleSetPlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetNamespaceNetworkRuleSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.GetNamespaceNetworkRuleSetResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetNamespaceNetworkRuleSetPlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getNamespaceNetworkRuleSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an VirtualNetworkRule for a Namespace by rule name.
     * 
     * Uses Azure REST API version 2018-01-01-preview.
     */
    inline def getNamespaceVirtualNetworkRule(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetNamespaceVirtualNetworkRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.GetNamespaceVirtualNetworkRuleResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetNamespaceVirtualNetworkRuleArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getNamespaceVirtualNetworkRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an VirtualNetworkRule for a Namespace by rule name.
     * 
     * Uses Azure REST API version 2018-01-01-preview.
     */
    inline def getNamespaceVirtualNetworkRulePlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetNamespaceVirtualNetworkRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.GetNamespaceVirtualNetworkRuleResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetNamespaceVirtualNetworkRulePlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getNamespaceVirtualNetworkRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a description for the specified Private Endpoint Connection.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a description for the specified Private Endpoint Connection.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a description for the specified queue.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getQueue(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetQueueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.GetQueueResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetQueueArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getQueue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a description for the specified queue.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getQueuePlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetQueuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.GetQueueResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetQueuePlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getQueuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an authorization rule for a queue by rule name.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getQueueAuthorizationRule(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetQueueAuthorizationRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.GetQueueAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetQueueAuthorizationRuleArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getQueueAuthorizationRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an authorization rule for a queue by rule name.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getQueueAuthorizationRulePlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetQueueAuthorizationRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.GetQueueAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetQueueAuthorizationRulePlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getQueueAuthorizationRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves the description for the specified rule.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRule(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.GetRuleResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetRuleArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves the description for the specified rule.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRulePlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.GetRuleResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetRulePlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a subscription description for the specified topic.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSubscription(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.GetSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetSubscriptionArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a subscription description for the specified topic.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.GetSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetSubscriptionPlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a description for the specified topic.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopic(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetTopicArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.GetTopicResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetTopicArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getTopic(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a description for the specified topic.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopicPlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetTopicPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.GetTopicResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetTopicPlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getTopicPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the specified authorization rule.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopicAuthorizationRule(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetTopicAuthorizationRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.GetTopicAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetTopicAuthorizationRuleArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getTopicAuthorizationRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the specified authorization rule.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopicAuthorizationRulePlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GetTopicAuthorizationRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.GetTopicAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GetTopicAuthorizationRulePlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.getTopicAuthorizationRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the primary and secondary connection strings for the namespace.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDisasterRecoveryConfigKeys(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.ListDisasterRecoveryConfigKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.ListDisasterRecoveryConfigKeysResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.ListDisasterRecoveryConfigKeysArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.listDisasterRecoveryConfigKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the primary and secondary connection strings for the namespace.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDisasterRecoveryConfigKeysPlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.ListDisasterRecoveryConfigKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.ListDisasterRecoveryConfigKeysResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.ListDisasterRecoveryConfigKeysPlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.listDisasterRecoveryConfigKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the primary and secondary connection strings for the namespace.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNamespaceKeys(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.ListNamespaceKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.ListNamespaceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.ListNamespaceKeysArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.listNamespaceKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the primary and secondary connection strings for the namespace.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNamespaceKeysPlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.ListNamespaceKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.ListNamespaceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.ListNamespaceKeysPlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.listNamespaceKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Primary and secondary connection strings to the queue.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listQueueKeys(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.ListQueueKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.ListQueueKeysResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.ListQueueKeysArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.listQueueKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Primary and secondary connection strings to the queue.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listQueueKeysPlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.ListQueueKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.ListQueueKeysResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.ListQueueKeysPlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.listQueueKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the primary and secondary connection strings for the topic.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listTopicKeys(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.ListTopicKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicebus.outputs.ListTopicKeysResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.ListTopicKeysArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.listTopicKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the primary and secondary connection strings for the topic.
     * 
     * Uses Azure REST API version 2026-01-01.
     * 
     * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listTopicKeysPlain(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.ListTopicKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicebus.outputs.ListTopicKeysResult] =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.ListTopicKeysPlainArgs.builder
      com.pulumi.azurenative.servicebus.ServicebusFunctions.listTopicKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Description of subscription resource.
   * 
   * Uses Azure REST API version 2026-01-01. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Subscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.SubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicebus.SubscriptionArgs.builder
    com.pulumi.azurenative.servicebus.Subscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Description of topic resource.
   * 
   * Uses Azure REST API version 2026-01-01. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Topic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.TopicArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicebus.TopicArgs.builder
    com.pulumi.azurenative.servicebus.Topic(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Description of a namespace authorization rule.
   * 
   * Uses Azure REST API version 2026-01-01. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   * 
   * Other available API versions: 2018-01-01-preview, 2021-01-01-preview, 2021-06-01-preview, 2021-11-01, 2022-01-01-preview, 2022-10-01-preview, 2023-01-01-preview, 2024-01-01, 2025-05-01-preview, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicebus [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TopicAuthorizationRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicebus.TopicAuthorizationRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicebus.TopicAuthorizationRuleArgs.builder
    com.pulumi.azurenative.servicebus.TopicAuthorizationRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
