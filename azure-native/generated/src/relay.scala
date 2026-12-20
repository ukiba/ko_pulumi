package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object relay:
  /**
   * Description of hybrid connection resource.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2021-11-01.
   * 
   * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HybridConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.relay.HybridConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.relay.HybridConnectionArgs.builder
    com.pulumi.azurenative.relay.HybridConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in a List or Get AuthorizationRule operation
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2021-11-01.
   * 
   * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HybridConnectionAuthorizationRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.relay.HybridConnectionAuthorizationRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.relay.HybridConnectionAuthorizationRuleArgs.builder
    com.pulumi.azurenative.relay.HybridConnectionAuthorizationRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Description of a namespace resource.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2021-11-01.
   * 
   * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Namespace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.relay.NamespaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.relay.NamespaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.relay.Namespace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in a List or Get AuthorizationRule operation
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2021-11-01.
   * 
   * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NamespaceAuthorizationRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.relay.NamespaceAuthorizationRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.relay.NamespaceAuthorizationRuleArgs.builder
    com.pulumi.azurenative.relay.NamespaceAuthorizationRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Properties of the PrivateEndpointConnection.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2021-11-01.
   * 
   * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.relay.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.relay.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.relay.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object RelayFunctions:
    /**
     * Returns the description for the specified hybrid connection.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHybridConnection(args: Endofunction[com.pulumi.azurenative.relay.inputs.GetHybridConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.relay.outputs.GetHybridConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.GetHybridConnectionArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.getHybridConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the description for the specified hybrid connection.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHybridConnectionPlain(args: Endofunction[com.pulumi.azurenative.relay.inputs.GetHybridConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.relay.outputs.GetHybridConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.GetHybridConnectionPlainArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.getHybridConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Hybrid connection authorization rule for a hybrid connection by name.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHybridConnectionAuthorizationRule(args: Endofunction[com.pulumi.azurenative.relay.inputs.GetHybridConnectionAuthorizationRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.relay.outputs.GetHybridConnectionAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.GetHybridConnectionAuthorizationRuleArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.getHybridConnectionAuthorizationRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Hybrid connection authorization rule for a hybrid connection by name.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHybridConnectionAuthorizationRulePlain(args: Endofunction[com.pulumi.azurenative.relay.inputs.GetHybridConnectionAuthorizationRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.relay.outputs.GetHybridConnectionAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.GetHybridConnectionAuthorizationRulePlainArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.getHybridConnectionAuthorizationRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the description for the specified namespace.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespace(args: Endofunction[com.pulumi.azurenative.relay.inputs.GetNamespaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.relay.outputs.GetNamespaceResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.GetNamespaceArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.getNamespace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the description for the specified namespace.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespacePlain(args: Endofunction[com.pulumi.azurenative.relay.inputs.GetNamespacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.relay.outputs.GetNamespaceResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.GetNamespacePlainArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.getNamespacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Authorization rule for a namespace by name.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceAuthorizationRule(args: Endofunction[com.pulumi.azurenative.relay.inputs.GetNamespaceAuthorizationRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.relay.outputs.GetNamespaceAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.GetNamespaceAuthorizationRuleArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.getNamespaceAuthorizationRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Authorization rule for a namespace by name.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceAuthorizationRulePlain(args: Endofunction[com.pulumi.azurenative.relay.inputs.GetNamespaceAuthorizationRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.relay.outputs.GetNamespaceAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.GetNamespaceAuthorizationRulePlainArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.getNamespaceAuthorizationRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a description for the specified Private Endpoint Connection name.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.relay.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.relay.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a description for the specified Private Endpoint Connection name.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.relay.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.relay.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the description for the specified WCF relay.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWCFRelay(args: Endofunction[com.pulumi.azurenative.relay.inputs.GetWCFRelayArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.relay.outputs.GetWCFRelayResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.GetWCFRelayArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.getWCFRelay(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the description for the specified WCF relay.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWCFRelayPlain(args: Endofunction[com.pulumi.azurenative.relay.inputs.GetWCFRelayPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.relay.outputs.GetWCFRelayResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.GetWCFRelayPlainArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.getWCFRelayPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get authorizationRule for a WCF relay by name.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWCFRelayAuthorizationRule(args: Endofunction[com.pulumi.azurenative.relay.inputs.GetWCFRelayAuthorizationRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.relay.outputs.GetWCFRelayAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.GetWCFRelayAuthorizationRuleArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.getWCFRelayAuthorizationRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get authorizationRule for a WCF relay by name.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWCFRelayAuthorizationRulePlain(args: Endofunction[com.pulumi.azurenative.relay.inputs.GetWCFRelayAuthorizationRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.relay.outputs.GetWCFRelayAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.GetWCFRelayAuthorizationRulePlainArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.getWCFRelayAuthorizationRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Primary and secondary connection strings to the hybrid connection.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listHybridConnectionKeys(args: Endofunction[com.pulumi.azurenative.relay.inputs.ListHybridConnectionKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.relay.outputs.ListHybridConnectionKeysResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.ListHybridConnectionKeysArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.listHybridConnectionKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Primary and secondary connection strings to the hybrid connection.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listHybridConnectionKeysPlain(args: Endofunction[com.pulumi.azurenative.relay.inputs.ListHybridConnectionKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.relay.outputs.ListHybridConnectionKeysResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.ListHybridConnectionKeysPlainArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.listHybridConnectionKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Primary and secondary connection strings to the namespace.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNamespaceKeys(args: Endofunction[com.pulumi.azurenative.relay.inputs.ListNamespaceKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.relay.outputs.ListNamespaceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.ListNamespaceKeysArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.listNamespaceKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Primary and secondary connection strings to the namespace.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNamespaceKeysPlain(args: Endofunction[com.pulumi.azurenative.relay.inputs.ListNamespaceKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.relay.outputs.ListNamespaceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.ListNamespaceKeysPlainArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.listNamespaceKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Primary and secondary connection strings to the WCF relay.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWCFRelayKeys(args: Endofunction[com.pulumi.azurenative.relay.inputs.ListWCFRelayKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.relay.outputs.ListWCFRelayKeysResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.ListWCFRelayKeysArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.listWCFRelayKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Primary and secondary connection strings to the WCF relay.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWCFRelayKeysPlain(args: Endofunction[com.pulumi.azurenative.relay.inputs.ListWCFRelayKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.relay.outputs.ListWCFRelayKeysResult] =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.ListWCFRelayKeysPlainArgs.builder
      com.pulumi.azurenative.relay.RelayFunctions.listWCFRelayKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Description of the WCF relay resource.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2021-11-01.
   * 
   * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WCFRelay(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.relay.WCFRelayArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.relay.WCFRelayArgs.builder
    com.pulumi.azurenative.relay.WCFRelay(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Single item in a List or Get AuthorizationRule operation
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2021-11-01.
   * 
   * Other available API versions: 2021-11-01, 2026-01-01, 2026-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native relay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WCFRelayAuthorizationRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.relay.WCFRelayAuthorizationRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.relay.WCFRelayAuthorizationRuleArgs.builder
    com.pulumi.azurenative.relay.WCFRelayAuthorizationRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
