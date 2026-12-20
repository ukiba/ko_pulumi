package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object peering:
  /**
   * The Connection Monitor Test class.
   * 
   * Uses Azure REST API version 2022-10-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConnectionMonitorTest(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.peering.ConnectionMonitorTestArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.peering.ConnectionMonitorTestArgs.builder
    com.pulumi.azurenative.peering.ConnectionMonitorTest(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The essential information related to the peer&#39;s ASN.
   * 
   * Uses Azure REST API version 2022-10-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PeerAsn(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.peering.PeerAsnArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.peering.PeerAsnArgs.builder
    com.pulumi.azurenative.peering.PeerAsn(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Peering is a logical representation of a set of connections to the Microsoft Cloud Edge at a location.
   * 
   * Uses Azure REST API version 2022-10-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Peering(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.peering.PeeringArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.peering.PeeringArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.peering.Peering(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object PeeringFunctions:
    /**
     * Gets an existing connection monitor test with the specified name under the given subscription, resource group and peering service.
     * 
     * Uses Azure REST API version 2022-10-01.
     * 
     * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectionMonitorTest(args: Endofunction[com.pulumi.azurenative.peering.inputs.GetConnectionMonitorTestArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.peering.outputs.GetConnectionMonitorTestResult] =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.GetConnectionMonitorTestArgs.builder
      com.pulumi.azurenative.peering.PeeringFunctions.getConnectionMonitorTest(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing connection monitor test with the specified name under the given subscription, resource group and peering service.
     * 
     * Uses Azure REST API version 2022-10-01.
     * 
     * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectionMonitorTestPlain(args: Endofunction[com.pulumi.azurenative.peering.inputs.GetConnectionMonitorTestPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.peering.outputs.GetConnectionMonitorTestResult] =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.GetConnectionMonitorTestPlainArgs.builder
      com.pulumi.azurenative.peering.PeeringFunctions.getConnectionMonitorTestPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the peer ASN with the specified name under the given subscription.
     * 
     * Uses Azure REST API version 2022-10-01.
     * 
     * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPeerAsn(args: Endofunction[com.pulumi.azurenative.peering.inputs.GetPeerAsnArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.peering.outputs.GetPeerAsnResult] =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.GetPeerAsnArgs.builder
      com.pulumi.azurenative.peering.PeeringFunctions.getPeerAsn(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the peer ASN with the specified name under the given subscription.
     * 
     * Uses Azure REST API version 2022-10-01.
     * 
     * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPeerAsnPlain(args: Endofunction[com.pulumi.azurenative.peering.inputs.GetPeerAsnPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.peering.outputs.GetPeerAsnResult] =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.GetPeerAsnPlainArgs.builder
      com.pulumi.azurenative.peering.PeeringFunctions.getPeerAsnPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing peering with the specified name under the given subscription and resource group.
     * 
     * Uses Azure REST API version 2022-10-01.
     * 
     * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPeering(args: Endofunction[com.pulumi.azurenative.peering.inputs.GetPeeringArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.peering.outputs.GetPeeringResult] =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.GetPeeringArgs.builder
      com.pulumi.azurenative.peering.PeeringFunctions.getPeering(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing peering with the specified name under the given subscription and resource group.
     * 
     * Uses Azure REST API version 2022-10-01.
     * 
     * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPeeringPlain(args: Endofunction[com.pulumi.azurenative.peering.inputs.GetPeeringPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.peering.outputs.GetPeeringResult] =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.GetPeeringPlainArgs.builder
      com.pulumi.azurenative.peering.PeeringFunctions.getPeeringPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing peering service with the specified name under the given subscription and resource group.
     * 
     * Uses Azure REST API version 2022-10-01.
     * 
     * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPeeringService(args: Endofunction[com.pulumi.azurenative.peering.inputs.GetPeeringServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.peering.outputs.GetPeeringServiceResult] =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.GetPeeringServiceArgs.builder
      com.pulumi.azurenative.peering.PeeringFunctions.getPeeringService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing peering service with the specified name under the given subscription and resource group.
     * 
     * Uses Azure REST API version 2022-10-01.
     * 
     * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPeeringServicePlain(args: Endofunction[com.pulumi.azurenative.peering.inputs.GetPeeringServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.peering.outputs.GetPeeringServiceResult] =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.GetPeeringServicePlainArgs.builder
      com.pulumi.azurenative.peering.PeeringFunctions.getPeeringServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing prefix with the specified name under the given subscription, resource group and peering service.
     * 
     * Uses Azure REST API version 2022-10-01.
     * 
     * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrefix(args: Endofunction[com.pulumi.azurenative.peering.inputs.GetPrefixArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.peering.outputs.GetPrefixResult] =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.GetPrefixArgs.builder
      com.pulumi.azurenative.peering.PeeringFunctions.getPrefix(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing prefix with the specified name under the given subscription, resource group and peering service.
     * 
     * Uses Azure REST API version 2022-10-01.
     * 
     * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrefixPlain(args: Endofunction[com.pulumi.azurenative.peering.inputs.GetPrefixPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.peering.outputs.GetPrefixResult] =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.GetPrefixPlainArgs.builder
      com.pulumi.azurenative.peering.PeeringFunctions.getPrefixPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing registered ASN with the specified name under the given subscription, resource group and peering.
     * 
     * Uses Azure REST API version 2022-10-01.
     * 
     * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRegisteredAsn(args: Endofunction[com.pulumi.azurenative.peering.inputs.GetRegisteredAsnArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.peering.outputs.GetRegisteredAsnResult] =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.GetRegisteredAsnArgs.builder
      com.pulumi.azurenative.peering.PeeringFunctions.getRegisteredAsn(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing registered ASN with the specified name under the given subscription, resource group and peering.
     * 
     * Uses Azure REST API version 2022-10-01.
     * 
     * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRegisteredAsnPlain(args: Endofunction[com.pulumi.azurenative.peering.inputs.GetRegisteredAsnPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.peering.outputs.GetRegisteredAsnResult] =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.GetRegisteredAsnPlainArgs.builder
      com.pulumi.azurenative.peering.PeeringFunctions.getRegisteredAsnPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing registered prefix with the specified name under the given subscription, resource group and peering.
     * 
     * Uses Azure REST API version 2022-10-01.
     * 
     * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRegisteredPrefix(args: Endofunction[com.pulumi.azurenative.peering.inputs.GetRegisteredPrefixArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.peering.outputs.GetRegisteredPrefixResult] =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.GetRegisteredPrefixArgs.builder
      com.pulumi.azurenative.peering.PeeringFunctions.getRegisteredPrefix(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing registered prefix with the specified name under the given subscription, resource group and peering.
     * 
     * Uses Azure REST API version 2022-10-01.
     * 
     * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRegisteredPrefixPlain(args: Endofunction[com.pulumi.azurenative.peering.inputs.GetRegisteredPrefixPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.peering.outputs.GetRegisteredPrefixResult] =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.GetRegisteredPrefixPlainArgs.builder
      com.pulumi.azurenative.peering.PeeringFunctions.getRegisteredPrefixPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Peering Service
   * 
   * Uses Azure REST API version 2022-10-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PeeringService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.peering.PeeringServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.peering.PeeringServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.peering.PeeringService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The peering service prefix class.
   * 
   * Uses Azure REST API version 2022-10-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Prefix(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.peering.PrefixArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.peering.PrefixArgs.builder
    com.pulumi.azurenative.peering.Prefix(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The customer&#39;s ASN that is registered by the peering service provider.
   * 
   * Uses Azure REST API version 2022-10-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RegisteredAsn(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.peering.RegisteredAsnArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.peering.RegisteredAsnArgs.builder
    com.pulumi.azurenative.peering.RegisteredAsn(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The customer&#39;s prefix that is registered by the peering service provider.
   * 
   * Uses Azure REST API version 2022-10-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2025-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native peering [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RegisteredPrefix(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.peering.RegisteredPrefixArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.peering.RegisteredPrefixArgs.builder
    com.pulumi.azurenative.peering.RegisteredPrefix(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
