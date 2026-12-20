package org.ukiba.ko_pulumi
package azurenative

object managednetworkfabric_ext:
  extension (builder: com.pulumi.azurenative.managednetworkfabric.AccessControlListArgs.Builder)
    /**
     * @param dynamicMatchConfigurations List of dynamic match configurations.
     * @return builder
     */
    inline def dynamicMatchConfigurations(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.CommonDynamicMatchConfigurationArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.AccessControlListArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.CommonDynamicMatchConfigurationArgs.builder
      builder.dynamicMatchConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param matchConfigurations List of match configurations.
     * @return builder
     */
    inline def matchConfigurations(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListMatchConfigurationArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.AccessControlListArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListMatchConfigurationArgs.builder
      builder.matchConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.ExternalNetworkArgs.Builder)
    /**
     * @param exportRoutePolicy Export Route Policy either IPv4 or IPv6.
     * @return builder
     */
    inline def exportRoutePolicy(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ExportRoutePolicyArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.ExternalNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ExportRoutePolicyArgs.builder
      builder.exportRoutePolicy(args(argsBuilder).build)

    /**
     * @param importRoutePolicy Import Route Policy either IPv4 or IPv6.
     * @return builder
     */
    inline def importRoutePolicy(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ImportRoutePolicyArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.ExternalNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ImportRoutePolicyArgs.builder
      builder.importRoutePolicy(args(argsBuilder).build)

    /**
     * @param optionAProperties option A properties object
     * @return builder
     */
    inline def optionAProperties(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ExternalNetworkPropertiesOptionAPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.ExternalNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ExternalNetworkPropertiesOptionAPropertiesArgs.builder
      builder.optionAProperties(args(argsBuilder).build)

    /**
     * @param optionBProperties option B properties object
     * @return builder
     */
    inline def optionBProperties(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.L3OptionBPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.ExternalNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.L3OptionBPropertiesArgs.builder
      builder.optionBProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.InternalNetworkArgs.Builder)
    /**
     * @param bgpConfiguration BGP configuration properties.
     * @return builder
     */
    inline def bgpConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.InternalNetworkPropertiesBgpConfigurationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.InternalNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.InternalNetworkPropertiesBgpConfigurationArgs.builder
      builder.bgpConfiguration(args(argsBuilder).build)

    /**
     * @param connectedIPv4Subnets List of Connected IPv4 Subnets.
     * @return builder
     */
    inline def connectedIPv4Subnets(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ConnectedSubnetArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.InternalNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ConnectedSubnetArgs.builder
      builder.connectedIPv4Subnets(args.map(_(argsBuilder).build)*)

    /**
     * @param connectedIPv6Subnets List of connected IPv6 Subnets.
     * @return builder
     */
    inline def connectedIPv6Subnets(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ConnectedSubnetArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.InternalNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ConnectedSubnetArgs.builder
      builder.connectedIPv6Subnets(args.map(_(argsBuilder).build)*)

    /**
     * @param exportRoutePolicy Export Route Policy either IPv4 or IPv6.
     * @return builder
     */
    inline def exportRoutePolicy(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ExportRoutePolicyArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.InternalNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ExportRoutePolicyArgs.builder
      builder.exportRoutePolicy(args(argsBuilder).build)

    /**
     * @param importRoutePolicy Import Route Policy either IPv4 or IPv6.
     * @return builder
     */
    inline def importRoutePolicy(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ImportRoutePolicyArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.InternalNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ImportRoutePolicyArgs.builder
      builder.importRoutePolicy(args(argsBuilder).build)

    /**
     * @param staticRouteConfiguration Static Route Configuration properties.
     * @return builder
     */
    inline def staticRouteConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.InternalNetworkPropertiesStaticRouteConfigurationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.InternalNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.InternalNetworkPropertiesStaticRouteConfigurationArgs.builder
      builder.staticRouteConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.InternetGatewayRuleArgs.Builder)
    /**
     * @param ruleProperties Rules for the InternetGateways
     * @return builder
     */
    inline def ruleProperties(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.RulePropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.InternetGatewayRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.RulePropertiesArgs.builder
      builder.ruleProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.IpCommunityArgs.Builder)
    /**
     * @param ipCommunityRules List of IP Community Rules.
     * @return builder
     */
    inline def ipCommunityRules(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.IpCommunityRuleArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.IpCommunityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.IpCommunityRuleArgs.builder
      builder.ipCommunityRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.IpExtendedCommunityArgs.Builder)
    /**
     * @param ipExtendedCommunityRules List of IP Extended Community Rules.
     * @return builder
     */
    inline def ipExtendedCommunityRules(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.IpExtendedCommunityRuleArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.IpExtendedCommunityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.IpExtendedCommunityRuleArgs.builder
      builder.ipExtendedCommunityRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.IpPrefixArgs.Builder)
    /**
     * @param ipPrefixRules The list of IP Prefix Rules.
     * @return builder
     */
    inline def ipPrefixRules(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.IpPrefixRuleArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.IpPrefixArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.IpPrefixRuleArgs.builder
      builder.ipPrefixRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.L3IsolationDomainArgs.Builder)
    /**
     * @param aggregateRouteConfiguration Aggregate route configurations.
     * @return builder
     */
    inline def aggregateRouteConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.AggregateRouteConfigurationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.L3IsolationDomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.AggregateRouteConfigurationArgs.builder
      builder.aggregateRouteConfiguration(args(argsBuilder).build)

    /**
     * @param connectedSubnetRoutePolicy Connected Subnet RoutePolicy
     * @return builder
     */
    inline def connectedSubnetRoutePolicy(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ConnectedSubnetRoutePolicyArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.L3IsolationDomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ConnectedSubnetRoutePolicyArgs.builder
      builder.connectedSubnetRoutePolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.NeighborGroupArgs.Builder)
    /**
     * @param destination An array of destination IPv4 Addresses or IPv6 Addresses.
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.NeighborGroupDestinationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.NeighborGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.NeighborGroupDestinationArgs.builder
      builder.destination(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.NetworkBootstrapDeviceArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.NetworkBootstrapDeviceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.NetworkFabricArgs.Builder)
    /**
     * @param managementNetworkConfiguration Configuration to be used to setup the management network.
     * @return builder
     */
    inline def managementNetworkConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ManagementNetworkConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.NetworkFabricArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ManagementNetworkConfigurationPropertiesArgs.builder
      builder.managementNetworkConfiguration(args(argsBuilder).build)

    /**
     * @param terminalServerConfiguration Network and credentials configuration currently applied to terminal server.
     * @return builder
     */
    inline def terminalServerConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.TerminalServerConfigurationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.NetworkFabricArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.TerminalServerConfigurationArgs.builder
      builder.terminalServerConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.NetworkFabricControllerArgs.Builder)
    /**
     * @param infrastructureExpressRouteConnections As part of an update, the Infrastructure ExpressRoute CircuitID should be provided to create and Provision a NFC. This Express route is dedicated for Infrastructure services. (This is a Mandatory attribute)
     * @return builder
     */
    inline def infrastructureExpressRouteConnections(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ExpressRouteConnectionInformationArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.NetworkFabricControllerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ExpressRouteConnectionInformationArgs.builder
      builder.infrastructureExpressRouteConnections(args.map(_(argsBuilder).build)*)

    /**
     * @param managedResourceGroupConfiguration Managed Resource Group configuration properties.
     * @return builder
     */
    inline def managedResourceGroupConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ManagedResourceGroupConfigurationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.NetworkFabricControllerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ManagedResourceGroupConfigurationArgs.builder
      builder.managedResourceGroupConfiguration(args(argsBuilder).build)

    /**
     * @param workloadExpressRouteConnections As part of an update, the workload ExpressRoute CircuitID should be provided to create and Provision a NFC. This Express route is dedicated for Workload services. (This is a Mandatory attribute).
     * @return builder
     */
    inline def workloadExpressRouteConnections(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ExpressRouteConnectionInformationArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.NetworkFabricControllerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ExpressRouteConnectionInformationArgs.builder
      builder.workloadExpressRouteConnections(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.NetworkMonitorArgs.Builder)
    /**
     * @param bmpConfiguration BMP Configurations for the Network Fabric.
     * @return builder
     */
    inline def bmpConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.BmpConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.NetworkMonitorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.BmpConfigurationPropertiesArgs.builder
      builder.bmpConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.NetworkTapArgs.Builder)
    /**
     * @param destinations List of destinations to send the filter traffic.
     * @return builder
     */
    inline def destinations(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapPropertiesDestinationsArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.NetworkTapArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapPropertiesDestinationsArgs.builder
      builder.destinations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.NetworkTapRuleArgs.Builder)
    /**
     * @param dynamicMatchConfigurations List of dynamic match configurations.
     * @return builder
     */
    inline def dynamicMatchConfigurations(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.CommonDynamicMatchConfigurationArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.NetworkTapRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.CommonDynamicMatchConfigurationArgs.builder
      builder.dynamicMatchConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param matchConfigurations List of match configurations.
     * @return builder
     */
    inline def matchConfigurations(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapRuleMatchConfigurationArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.NetworkTapRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapRuleMatchConfigurationArgs.builder
      builder.matchConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.NetworkToNetworkInterconnectArgs.Builder)
    /**
     * @param exportRoutePolicy Export Route Policy configuration.
     * @return builder
     */
    inline def exportRoutePolicy(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ExportRoutePolicyInformationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.NetworkToNetworkInterconnectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ExportRoutePolicyInformationArgs.builder
      builder.exportRoutePolicy(args(argsBuilder).build)

    /**
     * @param importRoutePolicy Import Route Policy configuration.
     * @return builder
     */
    inline def importRoutePolicy(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ImportRoutePolicyInformationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.NetworkToNetworkInterconnectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ImportRoutePolicyInformationArgs.builder
      builder.importRoutePolicy(args(argsBuilder).build)

    /**
     * @param layer2Configuration Common properties for Layer2 Configuration.
     * @return builder
     */
    inline def layer2Configuration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.Layer2ConfigurationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.NetworkToNetworkInterconnectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.Layer2ConfigurationArgs.builder
      builder.layer2Configuration(args(argsBuilder).build)

    /**
     * @param npbStaticRouteConfiguration NPB Static Route Configuration properties.
     * @return builder
     */
    inline def npbStaticRouteConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.NpbStaticRouteConfigurationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.NetworkToNetworkInterconnectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.NpbStaticRouteConfigurationArgs.builder
      builder.npbStaticRouteConfiguration(args(argsBuilder).build)

    /**
     * @param optionBLayer3Configuration Common properties for Layer3Configuration.
     * @return builder
     */
    inline def optionBLayer3Configuration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.NetworkToNetworkInterconnectPropertiesOptionBLayer3ConfigurationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.NetworkToNetworkInterconnectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.NetworkToNetworkInterconnectPropertiesOptionBLayer3ConfigurationArgs.builder
      builder.optionBLayer3Configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.RoutePolicyArgs.Builder)
    /**
     * @param statements Route Policy statements.
     * @return builder
     */
    inline def statements(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.RoutePolicyStatementPropertiesArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.RoutePolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.RoutePolicyStatementPropertiesArgs.builder
      builder.statements(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListMatchConditionArgs.Builder)
    /**
     * @param ipCondition IP condition that needs to be matched.
     * @return builder
     */
    inline def ipCondition(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.IpMatchConditionArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListMatchConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.IpMatchConditionArgs.builder
      builder.ipCondition(args(argsBuilder).build)

    /**
     * @param portCondition Defines the port condition that needs to be matched.
     * @return builder
     */
    inline def portCondition(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListPortConditionArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListMatchConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListPortConditionArgs.builder
      builder.portCondition(args(argsBuilder).build)

    /**
     * @param vlanMatchCondition Vlan match condition that needs to be matched.
     * @return builder
     */
    inline def vlanMatchCondition(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.VlanMatchConditionArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListMatchConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.VlanMatchConditionArgs.builder
      builder.vlanMatchCondition(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListMatchConfigurationArgs.Builder)
    /**
     * @param actions List of actions that need to be performed for the matched conditions.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListActionArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListMatchConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListActionArgs.builder
      builder.actions(args.map(_(argsBuilder).build)*)

    /**
     * @param matchConditions List of the match conditions.
     * @return builder
     */
    inline def matchConditions(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListMatchConditionArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListMatchConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.AccessControlListMatchConditionArgs.builder
      builder.matchConditions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.ActionIpCommunityPropertiesArgs.Builder)
    /**
     * @param add List of IP Community IDs.
     * @return builder
     */
    inline def add(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.IpCommunityIdListArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.ActionIpCommunityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.IpCommunityIdListArgs.builder
      builder.add(args(argsBuilder).build)

    /**
     * @param delete List of IP Community IDs.
     * @return builder
     */
    inline def delete(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.IpCommunityIdListArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.ActionIpCommunityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.IpCommunityIdListArgs.builder
      builder.delete(args(argsBuilder).build)

    /**
     * @param set List of IP Community IDs.
     * @return builder
     */
    inline def set(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.IpCommunityIdListArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.ActionIpCommunityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.IpCommunityIdListArgs.builder
      builder.set(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.ActionIpExtendedCommunityPropertiesArgs.Builder)
    /**
     * @param add List of IP Extended Community IDs.
     * @return builder
     */
    inline def add(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.IpExtendedCommunityIdListArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.ActionIpExtendedCommunityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.IpExtendedCommunityIdListArgs.builder
      builder.add(args(argsBuilder).build)

    /**
     * @param delete List of IP Extended Community IDs.
     * @return builder
     */
    inline def delete(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.IpExtendedCommunityIdListArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.ActionIpExtendedCommunityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.IpExtendedCommunityIdListArgs.builder
      builder.delete(args(argsBuilder).build)

    /**
     * @param set List of IP Extended Community IDs.
     * @return builder
     */
    inline def set(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.IpExtendedCommunityIdListArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.ActionIpExtendedCommunityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.IpExtendedCommunityIdListArgs.builder
      builder.set(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.AggregateRouteConfigurationArgs.Builder)
    /**
     * @param ipv4Routes List of IPv4 Route prefixes.
     * @return builder
     */
    inline def ipv4Routes(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.AggregateRouteArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.AggregateRouteConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.AggregateRouteArgs.builder
      builder.ipv4Routes(args.map(_(argsBuilder).build)*)

    /**
     * @param ipv6Routes List of Ipv6Routes prefixes.
     * @return builder
     */
    inline def ipv6Routes(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.AggregateRouteArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.AggregateRouteConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.AggregateRouteArgs.builder
      builder.ipv6Routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.BmpConfigurationPropertiesArgs.Builder)
    /**
     * @param stationConnectionProperties Station Connection Properties.
     * @return builder
     */
    inline def stationConnectionProperties(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.StationConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.BmpConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.StationConnectionPropertiesArgs.builder
      builder.stationConnectionProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.CommonDynamicMatchConfigurationArgs.Builder)
    /**
     * @param ipGroups List of IP Groups.
     * @return builder
     */
    inline def ipGroups(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.IpGroupPropertiesArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.CommonDynamicMatchConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.IpGroupPropertiesArgs.builder
      builder.ipGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param portGroups List of the port groups.
     * @return builder
     */
    inline def portGroups(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.PortGroupPropertiesArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.CommonDynamicMatchConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.PortGroupPropertiesArgs.builder
      builder.portGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param vlanGroups List of vlan groups.
     * @return builder
     */
    inline def vlanGroups(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.VlanGroupPropertiesArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.CommonDynamicMatchConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.VlanGroupPropertiesArgs.builder
      builder.vlanGroups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.ConnectedSubnetRoutePolicyArgs.Builder)
    /**
     * @param exportRoutePolicy Array of ARM Resource ID of the RoutePolicies.
     * @return builder
     */
    inline def exportRoutePolicy(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.L3ExportRoutePolicyArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.ConnectedSubnetRoutePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.L3ExportRoutePolicyArgs.builder
      builder.exportRoutePolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.ExternalNetworkPropertiesOptionAPropertiesArgs.Builder)
    /**
     * @param bfdConfiguration BFD configuration properties
     * @return builder
     */
    inline def bfdConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.BfdConfigurationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.ExternalNetworkPropertiesOptionAPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.BfdConfigurationArgs.builder
      builder.bfdConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.FabricOptionBPropertiesArgs.Builder)
    /**
     * @param routeTargets Route Targets to be applied.
     * @return builder
     */
    inline def routeTargets(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.RouteTargetInformationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.FabricOptionBPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.RouteTargetInformationArgs.builder
      builder.routeTargets(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.InternalNetworkPropertiesBgpConfigurationArgs.Builder)
    /**
     * @param bfdConfiguration BFD configuration properties
     * @return builder
     */
    inline def bfdConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.BfdConfigurationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.InternalNetworkPropertiesBgpConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.BfdConfigurationArgs.builder
      builder.bfdConfiguration(args(argsBuilder).build)

    /**
     * @param ipv4NeighborAddress List with stringified IPv4 Neighbor Addresses.
     * @return builder
     */
    inline def ipv4NeighborAddress(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.NeighborAddressArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.InternalNetworkPropertiesBgpConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.NeighborAddressArgs.builder
      builder.ipv4NeighborAddress(args.map(_(argsBuilder).build)*)

    /**
     * @param ipv6NeighborAddress List with stringified IPv6 Neighbor Address.
     * @return builder
     */
    inline def ipv6NeighborAddress(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.NeighborAddressArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.InternalNetworkPropertiesBgpConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.NeighborAddressArgs.builder
      builder.ipv6NeighborAddress(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.InternalNetworkPropertiesStaticRouteConfigurationArgs.Builder)
    /**
     * @param bfdConfiguration BFD configuration properties
     * @return builder
     */
    inline def bfdConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.BfdConfigurationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.InternalNetworkPropertiesStaticRouteConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.BfdConfigurationArgs.builder
      builder.bfdConfiguration(args(argsBuilder).build)

    /**
     * @param ipv4Routes List of IPv4 Routes.
     * @return builder
     */
    inline def ipv4Routes(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.StaticRoutePropertiesArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.InternalNetworkPropertiesStaticRouteConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.StaticRoutePropertiesArgs.builder
      builder.ipv4Routes(args.map(_(argsBuilder).build)*)

    /**
     * @param ipv6Routes List of IPv6 Routes.
     * @return builder
     */
    inline def ipv6Routes(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.StaticRoutePropertiesArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.InternalNetworkPropertiesStaticRouteConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.StaticRoutePropertiesArgs.builder
      builder.ipv6Routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.L3OptionBPropertiesArgs.Builder)
    /**
     * @param routeTargets RouteTargets to be applied.
     * @return builder
     */
    inline def routeTargets(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.RouteTargetInformationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.L3OptionBPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.RouteTargetInformationArgs.builder
      builder.routeTargets(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.ManagementNetworkConfigurationPropertiesArgs.Builder)
    /**
     * @param infrastructureVpnConfiguration VPN Configuration properties.
     * @return builder
     */
    inline def infrastructureVpnConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.VpnConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.ManagementNetworkConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.VpnConfigurationPropertiesArgs.builder
      builder.infrastructureVpnConfiguration(args(argsBuilder).build)

    /**
     * @param workloadVpnConfiguration VPN Configuration properties.
     * @return builder
     */
    inline def workloadVpnConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.VpnConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.ManagementNetworkConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.VpnConfigurationPropertiesArgs.builder
      builder.workloadVpnConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapPropertiesDestinationsArgs.Builder)
    /**
     * @param isolationDomainProperties Isolation Domain Properties.
     * @return builder
     */
    inline def isolationDomainProperties(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.IsolationDomainPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapPropertiesDestinationsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.IsolationDomainPropertiesArgs.builder
      builder.isolationDomainProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapRuleMatchConditionArgs.Builder)
    /**
     * @param ipCondition IP condition that needs to be matched.
     * @return builder
     */
    inline def ipCondition(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.IpMatchConditionArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapRuleMatchConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.IpMatchConditionArgs.builder
      builder.ipCondition(args(argsBuilder).build)

    /**
     * @param portCondition Defines the port condition that needs to be matched.
     * @return builder
     */
    inline def portCondition(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.PortConditionArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapRuleMatchConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.PortConditionArgs.builder
      builder.portCondition(args(argsBuilder).build)

    /**
     * @param vlanMatchCondition Vlan match condition that needs to be matched.
     * @return builder
     */
    inline def vlanMatchCondition(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.VlanMatchConditionArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapRuleMatchConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.VlanMatchConditionArgs.builder
      builder.vlanMatchCondition(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapRuleMatchConfigurationArgs.Builder)
    /**
     * @param actions List of actions that need to be performed for the matched conditions.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapRuleActionArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapRuleMatchConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapRuleActionArgs.builder
      builder.actions(args.map(_(argsBuilder).build)*)

    /**
     * @param matchConditions List of the match conditions.
     * @return builder
     */
    inline def matchConditions(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapRuleMatchConditionArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapRuleMatchConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.NetworkTapRuleMatchConditionArgs.builder
      builder.matchConditions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.NpbStaticRouteConfigurationArgs.Builder)
    /**
     * @param bfdConfiguration BFD Configuration properties.
     * @return builder
     */
    inline def bfdConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.BfdConfigurationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.NpbStaticRouteConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.BfdConfigurationArgs.builder
      builder.bfdConfiguration(args(argsBuilder).build)

    /**
     * @param ipv4Routes List of IPv4 Routes.
     * @return builder
     */
    inline def ipv4Routes(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.StaticRoutePropertiesArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.NpbStaticRouteConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.StaticRoutePropertiesArgs.builder
      builder.ipv4Routes(args.map(_(argsBuilder).build)*)

    /**
     * @param ipv6Routes List of IPv6 Routes.
     * @return builder
     */
    inline def ipv6Routes(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.StaticRoutePropertiesArgs.Builder]*):
        com.pulumi.azurenative.managednetworkfabric.inputs.NpbStaticRouteConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.StaticRoutePropertiesArgs.builder
      builder.ipv6Routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.RoutePolicyStatementPropertiesArgs.Builder)
    /**
     * @param action Route policy action properties.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.StatementActionPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.RoutePolicyStatementPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.StatementActionPropertiesArgs.builder
      builder.action(args(argsBuilder).build)

    /**
     * @param condition Route policy condition properties.
     * @return builder
     */
    inline def condition(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.StatementConditionPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.RoutePolicyStatementPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.StatementConditionPropertiesArgs.builder
      builder.condition(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.StatementActionPropertiesArgs.Builder)
    /**
     * @param ipCommunityProperties IP Community Properties.
     * @return builder
     */
    inline def ipCommunityProperties(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ActionIpCommunityPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.StatementActionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ActionIpCommunityPropertiesArgs.builder
      builder.ipCommunityProperties(args(argsBuilder).build)

    /**
     * @param ipExtendedCommunityProperties IP Extended Community Properties.
     * @return builder
     */
    inline def ipExtendedCommunityProperties(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.ActionIpExtendedCommunityPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.StatementActionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.ActionIpExtendedCommunityPropertiesArgs.builder
      builder.ipExtendedCommunityProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.VpnConfigurationPropertiesArgs.Builder)
    /**
     * @param optionAProperties option A properties
     * @return builder
     */
    inline def optionAProperties(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.VpnConfigurationPropertiesOptionAPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.VpnConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.VpnConfigurationPropertiesOptionAPropertiesArgs.builder
      builder.optionAProperties(args(argsBuilder).build)

    /**
     * @param optionBProperties option B properties
     * @return builder
     */
    inline def optionBProperties(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.FabricOptionBPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.VpnConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.FabricOptionBPropertiesArgs.builder
      builder.optionBProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetworkfabric.inputs.VpnConfigurationPropertiesOptionAPropertiesArgs.Builder)
    /**
     * @param bfdConfiguration BFD Configuration properties.
     * @return builder
     */
    inline def bfdConfiguration(args: Endofunction[com.pulumi.azurenative.managednetworkfabric.inputs.BfdConfigurationArgs.Builder]):
        com.pulumi.azurenative.managednetworkfabric.inputs.VpnConfigurationPropertiesOptionAPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetworkfabric.inputs.BfdConfigurationArgs.builder
      builder.bfdConfiguration(args(argsBuilder).build)
