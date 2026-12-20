package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object orbital:
  /**
   * Customer creates a contact resource for a spacecraft resource.
   * 
   * Uses Azure REST API version 2022-11-01. In version 2.x of the Azure Native provider, it used API version 2022-11-01.
   */
  inline def Contact(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.orbital.ContactArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.orbital.ContactArgs.builder
    com.pulumi.azurenative.orbital.Contact(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Customer creates a Contact Profile Resource, which will contain all of the configurations required for scheduling a contact.
   * 
   * Uses Azure REST API version 2022-11-01. In version 2.x of the Azure Native provider, it used API version 2022-11-01.
   */
  inline def ContactProfile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.orbital.ContactProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.orbital.ContactProfileArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.orbital.ContactProfile(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A customer&#39;s reference to a global communications site site.
   * 
   * Uses Azure REST API version 2024-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-03-01-preview.
   * 
   * Other available API versions: 2024-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EdgeSite(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.orbital.EdgeSiteArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.orbital.EdgeSiteArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.orbital.EdgeSite(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft Planetary Computer Pro GeoCatalog resource
   * 
   * Uses Azure REST API version 2025-02-11-preview.
   * 
   * Other available API versions: 2024-01-31-preview, 2026-04-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:orbital:GeoCatalog MyCatalog /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Orbital/geoCatalogs/{catalogName}
   * ```
   */
  inline def GeoCatalog(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.orbital.GeoCatalogArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.orbital.GeoCatalogArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.orbital.GeoCatalog(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Ground Station contains one or more antennas.
   * 
   * Uses Azure REST API version 2024-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-03-01-preview.
   * 
   * Other available API versions: 2024-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GroundStation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.orbital.GroundStationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.orbital.GroundStationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.orbital.GroundStation(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Connects an edge site to an orbital gateway and describes what layer 2 traffic to forward between them.
   * 
   * Uses Azure REST API version 2024-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-03-01-preview.
   * 
   * Other available API versions: 2024-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def L2Connection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.orbital.L2ConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.orbital.L2ConnectionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.orbital.L2Connection(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object OrbitalFunctions:
    /**
     * Gets the specified contact in a specified resource group.
     * 
     * Uses Azure REST API version 2022-11-01.
     */
    inline def getContact(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GetContactArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.orbital.outputs.GetContactResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GetContactArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.getContact(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified contact in a specified resource group.
     * 
     * Uses Azure REST API version 2022-11-01.
     */
    inline def getContactPlain(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GetContactPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.orbital.outputs.GetContactResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GetContactPlainArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.getContactPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified contact Profile in a specified resource group.
     * 
     * Uses Azure REST API version 2022-11-01.
     */
    inline def getContactProfile(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GetContactProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.orbital.outputs.GetContactProfileResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GetContactProfileArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.getContactProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified contact Profile in a specified resource group.
     * 
     * Uses Azure REST API version 2022-11-01.
     */
    inline def getContactProfilePlain(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GetContactProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.orbital.outputs.GetContactProfileResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GetContactProfilePlainArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.getContactProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified edge site in a specified resource group.
     * 
     * Uses Azure REST API version 2024-03-01-preview.
     * 
     * Other available API versions: 2024-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEdgeSite(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GetEdgeSiteArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.orbital.outputs.GetEdgeSiteResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GetEdgeSiteArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.getEdgeSite(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified edge site in a specified resource group.
     * 
     * Uses Azure REST API version 2024-03-01-preview.
     * 
     * Other available API versions: 2024-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEdgeSitePlain(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GetEdgeSitePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.orbital.outputs.GetEdgeSiteResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GetEdgeSitePlainArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.getEdgeSitePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a GeoCatalog
     * 
     * Uses Azure REST API version 2025-02-11-preview.
     * 
     * Other available API versions: 2024-01-31-preview, 2026-04-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGeoCatalog(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GetGeoCatalogArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.orbital.outputs.GetGeoCatalogResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GetGeoCatalogArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.getGeoCatalog(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a GeoCatalog
     * 
     * Uses Azure REST API version 2025-02-11-preview.
     * 
     * Other available API versions: 2024-01-31-preview, 2026-04-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGeoCatalogPlain(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GetGeoCatalogPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.orbital.outputs.GetGeoCatalogResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GetGeoCatalogPlainArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.getGeoCatalogPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified ground station in a specified resource group.
     * 
     * Uses Azure REST API version 2024-03-01-preview.
     * 
     * Other available API versions: 2024-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGroundStation(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GetGroundStationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.orbital.outputs.GetGroundStationResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GetGroundStationArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.getGroundStation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified ground station in a specified resource group.
     * 
     * Uses Azure REST API version 2024-03-01-preview.
     * 
     * Other available API versions: 2024-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGroundStationPlain(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GetGroundStationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.orbital.outputs.GetGroundStationResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GetGroundStationPlainArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.getGroundStationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified L2 connection in a specified resource group.
     * 
     * Uses Azure REST API version 2024-03-01-preview.
     * 
     * Other available API versions: 2024-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getL2Connection(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GetL2ConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.orbital.outputs.GetL2ConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GetL2ConnectionArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.getL2Connection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified L2 connection in a specified resource group.
     * 
     * Uses Azure REST API version 2024-03-01-preview.
     * 
     * Other available API versions: 2024-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getL2ConnectionPlain(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GetL2ConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.orbital.outputs.GetL2ConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GetL2ConnectionPlainArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.getL2ConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified spacecraft in a specified resource group.
     * 
     * Uses Azure REST API version 2022-11-01.
     */
    inline def getSpacecraft(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GetSpacecraftArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.orbital.outputs.GetSpacecraftResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GetSpacecraftArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.getSpacecraft(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified spacecraft in a specified resource group.
     * 
     * Uses Azure REST API version 2022-11-01.
     */
    inline def getSpacecraftPlain(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GetSpacecraftPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.orbital.outputs.GetSpacecraftResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GetSpacecraftPlainArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.getSpacecraftPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a list of L2 Connections attached to an edge site.
     * 
     * Uses Azure REST API version 2024-03-01-preview.
     * 
     * Other available API versions: 2024-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listEdgeSiteL2Connections(args: Endofunction[com.pulumi.azurenative.orbital.inputs.ListEdgeSiteL2ConnectionsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.orbital.outputs.ListEdgeSiteL2ConnectionsResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.ListEdgeSiteL2ConnectionsArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.listEdgeSiteL2Connections(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a list of L2 Connections attached to an edge site.
     * 
     * Uses Azure REST API version 2024-03-01-preview.
     * 
     * Other available API versions: 2024-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listEdgeSiteL2ConnectionsPlain(args: Endofunction[com.pulumi.azurenative.orbital.inputs.ListEdgeSiteL2ConnectionsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.orbital.outputs.ListEdgeSiteL2ConnectionsResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.ListEdgeSiteL2ConnectionsPlainArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.listEdgeSiteL2ConnectionsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a list of L2 Connections attached to an ground station.
     * 
     * Uses Azure REST API version 2024-03-01-preview.
     * 
     * Other available API versions: 2024-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGroundStationL2Connections(args: Endofunction[com.pulumi.azurenative.orbital.inputs.ListGroundStationL2ConnectionsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.orbital.outputs.ListGroundStationL2ConnectionsResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.ListGroundStationL2ConnectionsArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.listGroundStationL2Connections(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a list of L2 Connections attached to an ground station.
     * 
     * Uses Azure REST API version 2024-03-01-preview.
     * 
     * Other available API versions: 2024-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native orbital [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGroundStationL2ConnectionsPlain(args: Endofunction[com.pulumi.azurenative.orbital.inputs.ListGroundStationL2ConnectionsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.orbital.outputs.ListGroundStationL2ConnectionsResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.ListGroundStationL2ConnectionsPlainArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.listGroundStationL2ConnectionsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns list of available contacts. A contact is available if the spacecraft is visible from the ground station for more than the minimum viable contact duration provided in the contact profile.
     * 
     * Uses Azure REST API version 2022-11-01.
     */
    inline def listSpacecraftAvailableContacts(args: Endofunction[com.pulumi.azurenative.orbital.inputs.ListSpacecraftAvailableContactsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.orbital.outputs.ListSpacecraftAvailableContactsResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.ListSpacecraftAvailableContactsArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.listSpacecraftAvailableContacts(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns list of available contacts. A contact is available if the spacecraft is visible from the ground station for more than the minimum viable contact duration provided in the contact profile.
     * 
     * Uses Azure REST API version 2022-11-01.
     */
    inline def listSpacecraftAvailableContactsPlain(args: Endofunction[com.pulumi.azurenative.orbital.inputs.ListSpacecraftAvailableContactsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.orbital.outputs.ListSpacecraftAvailableContactsResult] =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.ListSpacecraftAvailableContactsPlainArgs.builder
      com.pulumi.azurenative.orbital.OrbitalFunctions.listSpacecraftAvailableContactsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Customer creates a spacecraft resource to schedule a contact.
   * 
   * Uses Azure REST API version 2022-11-01. In version 2.x of the Azure Native provider, it used API version 2022-11-01.
   */
  inline def Spacecraft(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.orbital.SpacecraftArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.orbital.SpacecraftArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.orbital.Spacecraft(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
