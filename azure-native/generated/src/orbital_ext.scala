package org.ukiba.ko_pulumi
package azurenative

object orbital_ext:
  extension (builder: com.pulumi.azurenative.orbital.ContactArgs.Builder)
    /**
     * @param contactProfile The reference to the contact profile resource.
     * @return builder
     */
    inline def contactProfile(args: Endofunction[com.pulumi.azurenative.orbital.inputs.ContactsPropertiesContactProfileArgs.Builder]):
        com.pulumi.azurenative.orbital.ContactArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.ContactsPropertiesContactProfileArgs.builder
      builder.contactProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.orbital.ContactProfileArgs.Builder)
    /**
     * @param links Links of the Contact Profile. Describes RF links, modem processing, and IP endpoints.
     * @return builder
     */
    inline def links(args: Endofunction[com.pulumi.azurenative.orbital.inputs.ContactProfileLinkArgs.Builder]*):
        com.pulumi.azurenative.orbital.ContactProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.orbital.inputs.ContactProfileLinkArgs.builder
      builder.links(args.map(_(argsBuilder).build)*)

    /**
     * @param networkConfiguration Network configuration of customer virtual network.
     * @return builder
     */
    inline def networkConfiguration(args: Endofunction[com.pulumi.azurenative.orbital.inputs.ContactProfilesPropertiesNetworkConfigurationArgs.Builder]):
        com.pulumi.azurenative.orbital.ContactProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.ContactProfilesPropertiesNetworkConfigurationArgs.builder
      builder.networkConfiguration(args(argsBuilder).build)

    /**
     * @param thirdPartyConfigurations Third-party mission configuration of the Contact Profile. Describes RF links, modem processing, and IP endpoints.
     * @return builder
     */
    inline def thirdPartyConfigurations(args: Endofunction[com.pulumi.azurenative.orbital.inputs.ContactProfileThirdPartyConfigurationArgs.Builder]*):
        com.pulumi.azurenative.orbital.ContactProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.orbital.inputs.ContactProfileThirdPartyConfigurationArgs.builder
      builder.thirdPartyConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.orbital.EdgeSiteArgs.Builder)
    /**
     * @param globalCommunicationsSite A reference to global communications site.
     * @return builder
     */
    inline def globalCommunicationsSite(args: Endofunction[com.pulumi.azurenative.orbital.inputs.EdgeSitesPropertiesGlobalCommunicationsSiteArgs.Builder]):
        com.pulumi.azurenative.orbital.EdgeSiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.EdgeSitesPropertiesGlobalCommunicationsSiteArgs.builder
      builder.globalCommunicationsSite(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.orbital.GeoCatalogArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.orbital.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.orbital.GeoCatalogArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GeoCatalogPropertiesArgs.Builder]):
        com.pulumi.azurenative.orbital.GeoCatalogArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GeoCatalogPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.orbital.GroundStationArgs.Builder)
    /**
     * @param globalCommunicationsSite A reference to global communications site.
     * @return builder
     */
    inline def globalCommunicationsSite(args: Endofunction[com.pulumi.azurenative.orbital.inputs.GroundStationsPropertiesGlobalCommunicationsSiteArgs.Builder]):
        com.pulumi.azurenative.orbital.GroundStationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.GroundStationsPropertiesGlobalCommunicationsSiteArgs.builder
      builder.globalCommunicationsSite(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.orbital.L2ConnectionArgs.Builder)
    /**
     * @param edgeSite A reference to an Microsoft.Orbital/edgeSites resource to route traffic for.
     * @return builder
     */
    inline def edgeSite(args: Endofunction[com.pulumi.azurenative.orbital.inputs.L2ConnectionsPropertiesEdgeSiteArgs.Builder]):
        com.pulumi.azurenative.orbital.L2ConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.L2ConnectionsPropertiesEdgeSiteArgs.builder
      builder.edgeSite(args(argsBuilder).build)

    /**
     * @param groundStation A reference to an Microsoft.Orbital/groundStations resource to route traffic for.
     * @return builder
     */
    inline def groundStation(args: Endofunction[com.pulumi.azurenative.orbital.inputs.L2ConnectionsPropertiesGroundStationArgs.Builder]):
        com.pulumi.azurenative.orbital.L2ConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.L2ConnectionsPropertiesGroundStationArgs.builder
      builder.groundStation(args(argsBuilder).build)

    /**
     * @param groundStationPartnerRouter The name of the partner router to establish a connection to within the ground station.
     * @return builder
     */
    inline def groundStationPartnerRouter(args: Endofunction[com.pulumi.azurenative.orbital.inputs.L2ConnectionsPropertiesGroundStationPartnerRouterArgs.Builder]):
        com.pulumi.azurenative.orbital.L2ConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.L2ConnectionsPropertiesGroundStationPartnerRouterArgs.builder
      builder.groundStationPartnerRouter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.orbital.SpacecraftArgs.Builder)
    /**
     * @param links Immutable list of Spacecraft links.
     * @return builder
     */
    inline def links(args: Endofunction[com.pulumi.azurenative.orbital.inputs.SpacecraftLinkArgs.Builder]*):
        com.pulumi.azurenative.orbital.SpacecraftArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.orbital.inputs.SpacecraftLinkArgs.builder
      builder.links(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.orbital.inputs.ContactProfileLinkArgs.Builder)
    /**
     * @param channels Contact Profile Link Channel.
     * @return builder
     */
    inline def channels(args: Endofunction[com.pulumi.azurenative.orbital.inputs.ContactProfileLinkChannelArgs.Builder]*):
        com.pulumi.azurenative.orbital.inputs.ContactProfileLinkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.orbital.inputs.ContactProfileLinkChannelArgs.builder
      builder.channels(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.orbital.inputs.ContactProfileLinkChannelArgs.Builder)
    /**
     * @param endPoint Customer end point to store and retrieve data during a contact with the spacecraft.
     * @return builder
     */
    inline def endPoint(args: Endofunction[com.pulumi.azurenative.orbital.inputs.EndPointArgs.Builder]):
        com.pulumi.azurenative.orbital.inputs.ContactProfileLinkChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.EndPointArgs.builder
      builder.endPoint(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.orbital.inputs.ListSpacecraftAvailableContactsArgs.Builder)
    /**
     * @param contactProfile The reference to the contact profile resource.
     * @return builder
     */
    inline def contactProfile(args: Endofunction[com.pulumi.azurenative.orbital.inputs.ContactParametersContactProfileArgs.Builder]):
        com.pulumi.azurenative.orbital.inputs.ListSpacecraftAvailableContactsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.ContactParametersContactProfileArgs.builder
      builder.contactProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.orbital.inputs.ListSpacecraftAvailableContactsPlainArgs.Builder)
    /**
     * @param contactProfile The reference to the contact profile resource.
     * @return builder
     */
    inline def contactProfile(args: Endofunction[com.pulumi.azurenative.orbital.inputs.ContactParametersContactProfile.Builder]):
        com.pulumi.azurenative.orbital.inputs.ListSpacecraftAvailableContactsPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.orbital.inputs.ContactParametersContactProfile.builder
      builder.contactProfile(args(argsBuilder).build)
