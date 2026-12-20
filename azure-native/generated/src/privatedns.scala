package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object privatedns:
  /**
   * Describes a DNS record set (a collection of DNS records with the same name and type) in a Private DNS zone.
   * 
   * Uses Azure REST API version 2024-06-01.
   * 
   * Other available API versions: 2018-09-01, 2020-01-01, 2020-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native privatedns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateRecordSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.privatedns.PrivateRecordSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.privatedns.PrivateRecordSetArgs.builder
    com.pulumi.azurenative.privatedns.PrivateRecordSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a Private DNS zone.
   * 
   * Uses Azure REST API version 2024-06-01.
   * 
   * Other available API versions: 2018-09-01, 2020-01-01, 2020-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native privatedns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateZone(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.privatedns.PrivateZoneArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.privatedns.PrivateZoneArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.privatedns.PrivateZone(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object PrivatednsFunctions:
    /**
     * Gets a record set.
     * 
     * Uses Azure REST API version 2024-06-01.
     * 
     * Other available API versions: 2018-09-01, 2020-01-01, 2020-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native privatedns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateRecordSet(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.GetPrivateRecordSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.privatedns.outputs.GetPrivateRecordSetResult] =
      val argsBuilder = com.pulumi.azurenative.privatedns.inputs.GetPrivateRecordSetArgs.builder
      com.pulumi.azurenative.privatedns.PrivatednsFunctions.getPrivateRecordSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a record set.
     * 
     * Uses Azure REST API version 2024-06-01.
     * 
     * Other available API versions: 2018-09-01, 2020-01-01, 2020-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native privatedns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateRecordSetPlain(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.GetPrivateRecordSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.privatedns.outputs.GetPrivateRecordSetResult] =
      val argsBuilder = com.pulumi.azurenative.privatedns.inputs.GetPrivateRecordSetPlainArgs.builder
      com.pulumi.azurenative.privatedns.PrivatednsFunctions.getPrivateRecordSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Private DNS zone. Retrieves the zone properties, but not the virtual networks links or the record sets within the zone.
     * 
     * Uses Azure REST API version 2024-06-01.
     * 
     * Other available API versions: 2018-09-01, 2020-01-01, 2020-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native privatedns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateZone(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.GetPrivateZoneArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.privatedns.outputs.GetPrivateZoneResult] =
      val argsBuilder = com.pulumi.azurenative.privatedns.inputs.GetPrivateZoneArgs.builder
      com.pulumi.azurenative.privatedns.PrivatednsFunctions.getPrivateZone(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Private DNS zone. Retrieves the zone properties, but not the virtual networks links or the record sets within the zone.
     * 
     * Uses Azure REST API version 2024-06-01.
     * 
     * Other available API versions: 2018-09-01, 2020-01-01, 2020-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native privatedns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateZonePlain(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.GetPrivateZonePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.privatedns.outputs.GetPrivateZoneResult] =
      val argsBuilder = com.pulumi.azurenative.privatedns.inputs.GetPrivateZonePlainArgs.builder
      com.pulumi.azurenative.privatedns.PrivatednsFunctions.getPrivateZonePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a virtual network link to the specified Private DNS zone.
     * 
     * Uses Azure REST API version 2024-06-01.
     * 
     * Other available API versions: 2018-09-01, 2020-01-01, 2020-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native privatedns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualNetworkLink(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.GetVirtualNetworkLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.privatedns.outputs.GetVirtualNetworkLinkResult] =
      val argsBuilder = com.pulumi.azurenative.privatedns.inputs.GetVirtualNetworkLinkArgs.builder
      com.pulumi.azurenative.privatedns.PrivatednsFunctions.getVirtualNetworkLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a virtual network link to the specified Private DNS zone.
     * 
     * Uses Azure REST API version 2024-06-01.
     * 
     * Other available API versions: 2018-09-01, 2020-01-01, 2020-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native privatedns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualNetworkLinkPlain(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.GetVirtualNetworkLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.privatedns.outputs.GetVirtualNetworkLinkResult] =
      val argsBuilder = com.pulumi.azurenative.privatedns.inputs.GetVirtualNetworkLinkPlainArgs.builder
      com.pulumi.azurenative.privatedns.PrivatednsFunctions.getVirtualNetworkLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Describes a link to virtual network for a Private DNS zone.
   * 
   * Uses Azure REST API version 2024-06-01.
   * 
   * Other available API versions: 2018-09-01, 2020-01-01, 2020-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native privatedns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualNetworkLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.privatedns.VirtualNetworkLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.privatedns.VirtualNetworkLinkArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.privatedns.VirtualNetworkLink(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
