package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object dns:
  object DnsFunctions:
    /**
     * Returns the DNS records specified by the referencing targetResourceIds.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2018-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDnsResourceReferenceByTarResources(args: Endofunction[com.pulumi.azurenative.dns.inputs.GetDnsResourceReferenceByTarResourcesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dns.outputs.GetDnsResourceReferenceByTarResourcesResult] =
      val argsBuilder = com.pulumi.azurenative.dns.inputs.GetDnsResourceReferenceByTarResourcesArgs.builder
      com.pulumi.azurenative.dns.DnsFunctions.getDnsResourceReferenceByTarResources(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the DNS records specified by the referencing targetResourceIds.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2018-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDnsResourceReferenceByTarResourcesPlain(args: Endofunction[com.pulumi.azurenative.dns.inputs.GetDnsResourceReferenceByTarResourcesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dns.outputs.GetDnsResourceReferenceByTarResourcesResult] =
      val argsBuilder = com.pulumi.azurenative.dns.inputs.GetDnsResourceReferenceByTarResourcesPlainArgs.builder
      com.pulumi.azurenative.dns.DnsFunctions.getDnsResourceReferenceByTarResourcesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the DNSSEC configuration.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     */
    inline def getDnssecConfig(args: Endofunction[com.pulumi.azurenative.dns.inputs.GetDnssecConfigArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dns.outputs.GetDnssecConfigResult] =
      val argsBuilder = com.pulumi.azurenative.dns.inputs.GetDnssecConfigArgs.builder
      com.pulumi.azurenative.dns.DnsFunctions.getDnssecConfig(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the DNSSEC configuration.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     */
    inline def getDnssecConfigPlain(args: Endofunction[com.pulumi.azurenative.dns.inputs.GetDnssecConfigPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dns.outputs.GetDnssecConfigResult] =
      val argsBuilder = com.pulumi.azurenative.dns.inputs.GetDnssecConfigPlainArgs.builder
      com.pulumi.azurenative.dns.DnsFunctions.getDnssecConfigPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a record set.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2015-05-04-preview, 2016-04-01, 2017-09-01, 2017-10-01, 2018-03-01-preview, 2018-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRecordSet(args: Endofunction[com.pulumi.azurenative.dns.inputs.GetRecordSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dns.outputs.GetRecordSetResult] =
      val argsBuilder = com.pulumi.azurenative.dns.inputs.GetRecordSetArgs.builder
      com.pulumi.azurenative.dns.DnsFunctions.getRecordSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a record set.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2015-05-04-preview, 2016-04-01, 2017-09-01, 2017-10-01, 2018-03-01-preview, 2018-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRecordSetPlain(args: Endofunction[com.pulumi.azurenative.dns.inputs.GetRecordSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dns.outputs.GetRecordSetResult] =
      val argsBuilder = com.pulumi.azurenative.dns.inputs.GetRecordSetPlainArgs.builder
      com.pulumi.azurenative.dns.DnsFunctions.getRecordSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a DNS zone. Retrieves the zone properties, but not the record sets within the zone.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2015-05-04-preview, 2016-04-01, 2017-09-01, 2017-10-01, 2018-03-01-preview, 2018-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getZone(args: Endofunction[com.pulumi.azurenative.dns.inputs.GetZoneArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dns.outputs.GetZoneResult] =
      val argsBuilder = com.pulumi.azurenative.dns.inputs.GetZoneArgs.builder
      com.pulumi.azurenative.dns.DnsFunctions.getZone(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a DNS zone. Retrieves the zone properties, but not the record sets within the zone.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2015-05-04-preview, 2016-04-01, 2017-09-01, 2017-10-01, 2018-03-01-preview, 2018-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getZonePlain(args: Endofunction[com.pulumi.azurenative.dns.inputs.GetZonePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dns.outputs.GetZoneResult] =
      val argsBuilder = com.pulumi.azurenative.dns.inputs.GetZonePlainArgs.builder
      com.pulumi.azurenative.dns.DnsFunctions.getZonePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Represents the DNSSEC configuration.
   * 
   * Uses Azure REST API version 2023-07-01-preview.
   */
  inline def DnssecConfig(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dns.DnssecConfigArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dns.DnssecConfigArgs.builder
    com.pulumi.azurenative.dns.DnssecConfig(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a DNS record set (a collection of DNS records with the same name and type).
   * 
   * Uses Azure REST API version 2023-07-01-preview.
   * 
   * Other available API versions: 2015-05-04-preview, 2016-04-01, 2017-09-01, 2017-10-01, 2018-03-01-preview, 2018-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RecordSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dns.RecordSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dns.RecordSetArgs.builder
    com.pulumi.azurenative.dns.RecordSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a DNS zone.
   * 
   * Uses Azure REST API version 2023-07-01-preview.
   * 
   * Other available API versions: 2015-05-04-preview, 2016-04-01, 2017-09-01, 2017-10-01, 2018-03-01-preview, 2018-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dns [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Zone(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dns.ZoneArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dns.ZoneArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dns.Zone(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
