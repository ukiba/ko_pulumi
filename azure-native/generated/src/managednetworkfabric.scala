package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object managednetworkfabric:
  /**
   * The Access Control List resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AccessControlList(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.AccessControlListArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.AccessControlListArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.AccessControlList(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the External Network resource.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ExternalNetwork(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.ExternalNetworkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.managednetworkfabric.ExternalNetworkArgs.builder
    com.pulumi.azurenative.managednetworkfabric.ExternalNetwork(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the Internal Network resource.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def InternalNetwork(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.InternalNetworkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.managednetworkfabric.InternalNetworkArgs.builder
    com.pulumi.azurenative.managednetworkfabric.InternalNetwork(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Internet Gateway resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-06-15.
   * 
   * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def InternetGateway(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.InternetGatewayArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.InternetGatewayArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.InternetGateway(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Internet Gateway Rule resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-06-15.
   * 
   * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def InternetGatewayRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.InternetGatewayRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.InternetGatewayRuleArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.InternetGatewayRule(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The IP Community resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IpCommunity(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.IpCommunityArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.IpCommunityArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.IpCommunity(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The IP Extended Community resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IpExtendedCommunity(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.IpExtendedCommunityArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.IpExtendedCommunityArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.IpExtendedCommunity(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The IP Prefix resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IpPrefix(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.IpPrefixArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.IpPrefixArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.IpPrefix(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The L2 Isolation Domain resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def L2IsolationDomain(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.L2IsolationDomainArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.L2IsolationDomainArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.L2IsolationDomain(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The L3 Isolation Domain resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def L3IsolationDomain(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.L3IsolationDomainArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.L3IsolationDomainArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.L3IsolationDomain(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ManagednetworkfabricFunctions:
    /**
     * Implements Access Control List GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccessControlList(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetAccessControlListArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetAccessControlListResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetAccessControlListArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getAccessControlList(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements Access Control List GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccessControlListPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetAccessControlListPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetAccessControlListResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetAccessControlListPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getAccessControlListPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements ExternalNetworks GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExternalNetwork(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetExternalNetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetExternalNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetExternalNetworkArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getExternalNetwork(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements ExternalNetworks GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExternalNetworkPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetExternalNetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetExternalNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetExternalNetworkPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getExternalNetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a InternalNetworks.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInternalNetwork(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetInternalNetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetInternalNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetInternalNetworkArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getInternalNetwork(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a InternalNetworks.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInternalNetworkPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetInternalNetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetInternalNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetInternalNetworkPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getInternalNetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements Gateway GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInternetGateway(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetInternetGatewayArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetInternetGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetInternetGatewayArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getInternetGateway(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements Gateway GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInternetGatewayPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetInternetGatewayPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetInternetGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetInternetGatewayPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getInternetGatewayPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an Internet Gateway Rule resource.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInternetGatewayRule(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetInternetGatewayRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetInternetGatewayRuleResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetInternetGatewayRuleArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getInternetGatewayRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an Internet Gateway Rule resource.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInternetGatewayRulePlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetInternetGatewayRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetInternetGatewayRuleResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetInternetGatewayRulePlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getInternetGatewayRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements an IP Community GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIpCommunity(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetIpCommunityArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetIpCommunityResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetIpCommunityArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getIpCommunity(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements an IP Community GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIpCommunityPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetIpCommunityPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetIpCommunityResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetIpCommunityPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getIpCommunityPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements IP Extended Community GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIpExtendedCommunity(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetIpExtendedCommunityArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetIpExtendedCommunityResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetIpExtendedCommunityArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getIpExtendedCommunity(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements IP Extended Community GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIpExtendedCommunityPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetIpExtendedCommunityPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetIpExtendedCommunityResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetIpExtendedCommunityPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getIpExtendedCommunityPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements IP Prefix GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIpPrefix(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetIpPrefixArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetIpPrefixResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetIpPrefixArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getIpPrefix(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements IP Prefix GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIpPrefixPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetIpPrefixPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetIpPrefixResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetIpPrefixPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getIpPrefixPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements L2 Isolation Domain GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getL2IsolationDomain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetL2IsolationDomainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetL2IsolationDomainResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetL2IsolationDomainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getL2IsolationDomain(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements L2 Isolation Domain GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getL2IsolationDomainPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetL2IsolationDomainPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetL2IsolationDomainResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetL2IsolationDomainPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getL2IsolationDomainPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves details of this L3 Isolation Domain.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getL3IsolationDomain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetL3IsolationDomainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetL3IsolationDomainResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetL3IsolationDomainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getL3IsolationDomain(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves details of this L3 Isolation Domain.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getL3IsolationDomainPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetL3IsolationDomainPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetL3IsolationDomainResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetL3IsolationDomainPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getL3IsolationDomainPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Neighbor Group.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNeighborGroup(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNeighborGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNeighborGroupResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNeighborGroupArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNeighborGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Neighbor Group.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNeighborGroupPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNeighborGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNeighborGroupResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNeighborGroupPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNeighborGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Network Bootstrap Device resource details.
     * 
     * Uses Azure REST API version 2025-07-15.
     */
    inline def getNetworkBootstrapDevice(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkBootstrapDeviceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkBootstrapDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkBootstrapDeviceArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkBootstrapDevice(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Network Bootstrap Device resource details.
     * 
     * Uses Azure REST API version 2025-07-15.
     */
    inline def getNetworkBootstrapDevicePlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkBootstrapDevicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkBootstrapDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkBootstrapDevicePlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkBootstrapDevicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Network Bootstrap Interface resource details.
     * 
     * Uses Azure REST API version 2025-07-15.
     */
    inline def getNetworkBootstrapInterface(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkBootstrapInterfaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkBootstrapInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkBootstrapInterfaceArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkBootstrapInterface(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Network Bootstrap Interface resource details.
     * 
     * Uses Azure REST API version 2025-07-15.
     */
    inline def getNetworkBootstrapInterfacePlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkBootstrapInterfacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkBootstrapInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkBootstrapInterfacePlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkBootstrapInterfacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Network Device resource details.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkDevice(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkDeviceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkDeviceArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkDevice(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Network Device resource details.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkDevicePlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkDevicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkDevicePlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkDevicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the running status of the Network Device.
     * 
     * Uses Azure REST API version 2023-02-01-preview.
     */
    inline def getNetworkDeviceStatus(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkDeviceStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkDeviceStatusResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkDeviceStatusArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkDeviceStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the running status of the Network Device.
     * 
     * Uses Azure REST API version 2023-02-01-preview.
     */
    inline def getNetworkDeviceStatusPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkDeviceStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkDeviceStatusResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkDeviceStatusPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkDeviceStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Network Fabric resource details.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkFabric(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkFabricArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkFabricResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkFabricArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkFabric(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Network Fabric resource details.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkFabricPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkFabricPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkFabricResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkFabricPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkFabricPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Shows the provisioning status of Network Fabric Controller.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkFabricController(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkFabricControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkFabricControllerResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkFabricControllerArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkFabricController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Shows the provisioning status of Network Fabric Controller.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkFabricControllerPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkFabricControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkFabricControllerResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkFabricControllerPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkFabricControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets Topology of the underlying resources in the given Network Fabric instance.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkFabricTopology(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkFabricTopologyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkFabricTopologyResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkFabricTopologyArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkFabricTopology(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets Topology of the underlying resources in the given Network Fabric instance.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkFabricTopologyPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkFabricTopologyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkFabricTopologyResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkFabricTopologyPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkFabricTopologyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Network Interface resource details.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkInterface(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkInterfaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkInterfaceArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkInterface(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Network Interface resource details.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkInterfacePlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkInterfacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkInterfacePlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkInterfacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the running status of the Network Interface.
     * 
     * Uses Azure REST API version 2023-02-01-preview.
     */
    inline def getNetworkInterfaceStatus(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkInterfaceStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkInterfaceStatusResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkInterfaceStatusArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkInterfaceStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the running status of the Network Interface.
     * 
     * Uses Azure REST API version 2023-02-01-preview.
     */
    inline def getNetworkInterfaceStatusPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkInterfaceStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkInterfaceStatusResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkInterfaceStatusPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkInterfaceStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements NetworkMonitor GET method.
     * 
     * Uses Azure REST API version 2024-06-15-preview.
     * 
     * Other available API versions: 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkMonitor(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkMonitorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkMonitorResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkMonitorArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkMonitor(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements NetworkMonitor GET method.
     * 
     * Uses Azure REST API version 2024-06-15-preview.
     * 
     * Other available API versions: 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkMonitorPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkMonitorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkMonitorResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkMonitorPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkMonitorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves details of this Network Packet Broker.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkPacketBroker(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkPacketBrokerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkPacketBrokerResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkPacketBrokerArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkPacketBroker(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves details of this Network Packet Broker.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkPacketBrokerPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkPacketBrokerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkPacketBrokerResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkPacketBrokerPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkPacketBrokerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Network Rack resource details.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkRack(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkRackArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkRackResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkRackArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkRack(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Network Rack resource details.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkRackPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkRackPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkRackResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkRackPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkRackPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves details of this Network Tap.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkTap(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkTapArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkTapResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkTapArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkTap(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves details of this Network Tap.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkTapPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkTapPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkTapResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkTapPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkTapPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Network Tap Rule resource details.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkTapRule(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkTapRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkTapRuleResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkTapRuleArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkTapRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Network Tap Rule resource details.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkTapRulePlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkTapRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkTapRuleResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkTapRulePlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkTapRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements NetworkToNetworkInterconnects GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkToNetworkInterconnect(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkToNetworkInterconnectArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkToNetworkInterconnectResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkToNetworkInterconnectArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkToNetworkInterconnect(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements NetworkToNetworkInterconnects GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkToNetworkInterconnectPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkToNetworkInterconnectPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetNetworkToNetworkInterconnectResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetNetworkToNetworkInterconnectPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getNetworkToNetworkInterconnectPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements Route Policy GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRoutePolicy(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetRoutePolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetworkfabric.outputs.GetRoutePolicyResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetRoutePolicyArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getRoutePolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements Route Policy GET method.
     * 
     * Uses Azure REST API version 2023-06-15.
     * 
     * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRoutePolicyPlain(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.GetRoutePolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetworkfabric.outputs.GetRoutePolicyResult] =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.GetRoutePolicyPlainArgs.builder
      com.pulumi.azurenative.managednetworkfabric.ManagednetworkfabricFunctions.getRoutePolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Defines the Neighbor Group.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-06-15.
   * 
   * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NeighborGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.NeighborGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.NeighborGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.NeighborGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Network Bootstrap Device resource definition.
   * 
   * Uses Azure REST API version 2025-07-15.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:managednetworkfabric:NetworkBootstrapDevice example-device /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.ManagedNetworkFabric/networkBootstrapDevices/{networkBootstrapDeviceName}
   * ```
   */
  inline def NetworkBootstrapDevice(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.NetworkBootstrapDeviceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.NetworkBootstrapDeviceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.NetworkBootstrapDevice(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the NetworkBootstrapInterface resource.
   * 
   * Uses Azure REST API version 2025-07-15.
   */
  inline def NetworkBootstrapInterface(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.NetworkBootstrapInterfaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.managednetworkfabric.NetworkBootstrapInterfaceArgs.builder
    com.pulumi.azurenative.managednetworkfabric.NetworkBootstrapInterface(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Network Device resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkDevice(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.NetworkDeviceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.NetworkDeviceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.NetworkDevice(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Network Fabric resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkFabric(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.NetworkFabricArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.NetworkFabricArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.NetworkFabric(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Network Fabric Controller resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkFabricController(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.NetworkFabricControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.NetworkFabricControllerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.NetworkFabricController(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the NetworkInterface resource.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkInterface(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.NetworkInterfaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.managednetworkfabric.NetworkInterfaceArgs.builder
    com.pulumi.azurenative.managednetworkfabric.NetworkInterface(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The NetworkMonitor resource definition.
   * 
   * Uses Azure REST API version 2024-06-15-preview.
   * 
   * Other available API versions: 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkMonitor(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.NetworkMonitorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.NetworkMonitorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.NetworkMonitor(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The NetworkPacketBroker resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-06-15.
   * 
   * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkPacketBroker(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.NetworkPacketBrokerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.NetworkPacketBrokerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.NetworkPacketBroker(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Network Rack resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkRack(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.NetworkRackArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.NetworkRackArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.NetworkRack(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Network Tap resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-06-15.
   * 
   * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkTap(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.NetworkTapArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.NetworkTapArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.NetworkTap(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The NetworkTapRule resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-06-15.
   * 
   * Other available API versions: 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkTapRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.NetworkTapRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.NetworkTapRuleArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.NetworkTapRule(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Network To Network Interconnect resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkToNetworkInterconnect(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.NetworkToNetworkInterconnectArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.managednetworkfabric.NetworkToNetworkInterconnectArgs.builder
    com.pulumi.azurenative.managednetworkfabric.NetworkToNetworkInterconnect(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The RoutePolicy resource definition.
   * 
   * Uses Azure REST API version 2023-06-15. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2023-02-01-preview, 2024-02-15-preview, 2024-06-15-preview, 2025-07-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managednetworkfabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RoutePolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetworkfabric.RoutePolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetworkfabric.RoutePolicyArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetworkfabric.RoutePolicy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
