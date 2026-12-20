package org.ukiba.ko_pulumi
package azurenative

object network_ext:
  extension (builder: com.pulumi.azurenative.network.AdminRuleArgs.Builder)
    /**
     * @param destinations The destination address prefixes. CIDR or destination IP ranges.
     * @return builder
     */
    inline def destinations(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressPrefixItemArgs.Builder]*):
        com.pulumi.azurenative.network.AdminRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AddressPrefixItemArgs.builder
      builder.destinations(args.map(_(argsBuilder).build)*)

    /**
     * @param sources The CIDR or source IP ranges.
     * @return builder
     */
    inline def sources(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressPrefixItemArgs.Builder]*):
        com.pulumi.azurenative.network.AdminRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AddressPrefixItemArgs.builder
      builder.sources(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.AdminRuleCollectionArgs.Builder)
    /**
     * @param appliesToGroups Groups for configuration
     * @return builder
     */
    inline def appliesToGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.NetworkManagerSecurityGroupItemArgs.Builder]*):
        com.pulumi.azurenative.network.AdminRuleCollectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.NetworkManagerSecurityGroupItemArgs.builder
      builder.appliesToGroups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder)
    /**
     * @param authenticationCertificates Authentication certificates of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def authenticationCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayAuthenticationCertificateArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayAuthenticationCertificateArgs.builder
      builder.authenticationCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param autoscaleConfiguration Autoscale Configuration.
     * @return builder
     */
    inline def autoscaleConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayAutoscaleConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayAutoscaleConfigurationArgs.builder
      builder.autoscaleConfiguration(args(argsBuilder).build)

    /**
     * @param backendAddressPools Backend address pool of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def backendAddressPools(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendAddressPoolArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendAddressPoolArgs.builder
      builder.backendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param backendHttpSettingsCollection Backend http settings of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def backendHttpSettingsCollection(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendHttpSettingsArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendHttpSettingsArgs.builder
      builder.backendHttpSettingsCollection(args.map(_(argsBuilder).build)*)

    /**
     * @param backendSettingsCollection Backend settings of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def backendSettingsCollection(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendSettingsArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendSettingsArgs.builder
      builder.backendSettingsCollection(args.map(_(argsBuilder).build)*)

    /**
     * @param customErrorConfigurations Custom error configurations of the application gateway resource.
     * @return builder
     */
    inline def customErrorConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayCustomErrorArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayCustomErrorArgs.builder
      builder.customErrorConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param firewallPolicy Reference to the FirewallPolicy resource.
     * @return builder
     */
    inline def firewallPolicy(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.firewallPolicy(args(argsBuilder).build)

    /**
     * @param frontendIPConfigurations Frontend IP addresses of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def frontendIPConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayFrontendIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayFrontendIPConfigurationArgs.builder
      builder.frontendIPConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param frontendPorts Frontend ports of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def frontendPorts(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayFrontendPortArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayFrontendPortArgs.builder
      builder.frontendPorts(args.map(_(argsBuilder).build)*)

    /**
     * @param gatewayIPConfigurations Subnets of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def gatewayIPConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayIPConfigurationArgs.builder
      builder.gatewayIPConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param globalConfiguration Global Configuration.
     * @return builder
     */
    inline def globalConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayGlobalConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayGlobalConfigurationArgs.builder
      builder.globalConfiguration(args(argsBuilder).build)

    /**
     * @param httpListeners Http listeners of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def httpListeners(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayHttpListenerArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayHttpListenerArgs.builder
      builder.httpListeners(args.map(_(argsBuilder).build)*)

    /**
     * @param identity The identity of the application gateway, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.network.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param listeners Listeners of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def listeners(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayListenerArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayListenerArgs.builder
      builder.listeners(args.map(_(argsBuilder).build)*)

    /**
     * @param loadDistributionPolicies Load distribution policies of the application gateway resource.
     * @return builder
     */
    inline def loadDistributionPolicies(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayLoadDistributionPolicyArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayLoadDistributionPolicyArgs.builder
      builder.loadDistributionPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param privateLinkConfigurations PrivateLink configurations on application gateway.
     * @return builder
     */
    inline def privateLinkConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayPrivateLinkConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayPrivateLinkConfigurationArgs.builder
      builder.privateLinkConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param probes Probes of the application gateway resource.
     * @return builder
     */
    inline def probes(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayProbeArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayProbeArgs.builder
      builder.probes(args.map(_(argsBuilder).build)*)

    /**
     * @param redirectConfigurations Redirect configurations of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def redirectConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayRedirectConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayRedirectConfigurationArgs.builder
      builder.redirectConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param requestRoutingRules Request routing rules of the application gateway resource.
     * @return builder
     */
    inline def requestRoutingRules(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayRequestRoutingRuleArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayRequestRoutingRuleArgs.builder
      builder.requestRoutingRules(args.map(_(argsBuilder).build)*)

    /**
     * @param rewriteRuleSets Rewrite rules for the application gateway resource.
     * @return builder
     */
    inline def rewriteRuleSets(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleSetArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleSetArgs.builder
      builder.rewriteRuleSets(args.map(_(argsBuilder).build)*)

    /**
     * @param routingRules Routing rules of the application gateway resource.
     * @return builder
     */
    inline def routingRules(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayRoutingRuleArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayRoutingRuleArgs.builder
      builder.routingRules(args.map(_(argsBuilder).build)*)

    /**
     * @param sku SKU of the application gateway resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewaySkuArgs.Builder]):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewaySkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param sslCertificates SSL certificates of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def sslCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewaySslCertificateArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewaySslCertificateArgs.builder
      builder.sslCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param sslPolicy SSL policy of the application gateway resource.
     * @return builder
     */
    inline def sslPolicy(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewaySslPolicyArgs.Builder]):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewaySslPolicyArgs.builder
      builder.sslPolicy(args(argsBuilder).build)

    /**
     * @param sslProfiles SSL profiles of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def sslProfiles(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewaySslProfileArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewaySslProfileArgs.builder
      builder.sslProfiles(args.map(_(argsBuilder).build)*)

    /**
     * @param trustedClientCertificates Trusted client certificates of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def trustedClientCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayTrustedClientCertificateArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayTrustedClientCertificateArgs.builder
      builder.trustedClientCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param trustedRootCertificates Trusted Root certificates of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def trustedRootCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayTrustedRootCertificateArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayTrustedRootCertificateArgs.builder
      builder.trustedRootCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param urlPathMaps URL path map of the application gateway resource. For default limits, see [Application Gateway limits](https://docs.microsoft.com/azure/azure-subscription-service-limits#application-gateway-limits).
     * @return builder
     */
    inline def urlPathMaps(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayUrlPathMapArgs.Builder]*):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayUrlPathMapArgs.builder
      builder.urlPathMaps(args.map(_(argsBuilder).build)*)

    /**
     * @param webApplicationFirewallConfiguration Web application firewall configuration.
     * @return builder
     */
    inline def webApplicationFirewallConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayWebApplicationFirewallConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.ApplicationGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayWebApplicationFirewallConfigurationArgs.builder
      builder.webApplicationFirewallConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.ApplicationGatewayPrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.network.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.network.ApplicationGatewayPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.AzureFirewallArgs.Builder)
    /**
     * @param applicationRuleCollections Collection of application rule collections used by Azure Firewall.
     * @return builder
     */
    inline def applicationRuleCollections(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallApplicationRuleCollectionArgs.Builder]*):
        com.pulumi.azurenative.network.AzureFirewallArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallApplicationRuleCollectionArgs.builder
      builder.applicationRuleCollections(args.map(_(argsBuilder).build)*)

    /**
     * @param autoscaleConfiguration Properties to provide a custom autoscale configuration to this azure firewall.
     * @return builder
     */
    inline def autoscaleConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallAutoscaleConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.AzureFirewallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallAutoscaleConfigurationArgs.builder
      builder.autoscaleConfiguration(args(argsBuilder).build)

    /**
     * @param firewallPolicy The firewallPolicy associated with this azure firewall.
     * @return builder
     */
    inline def firewallPolicy(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.AzureFirewallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.firewallPolicy(args(argsBuilder).build)

    /**
     * @param hubIPAddresses IP addresses associated with AzureFirewall.
     * @return builder
     */
    inline def hubIPAddresses(args: Endofunction[com.pulumi.azurenative.network.inputs.HubIPAddressesArgs.Builder]):
        com.pulumi.azurenative.network.AzureFirewallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.HubIPAddressesArgs.builder
      builder.hubIPAddresses(args(argsBuilder).build)

    /**
     * @param ipConfigurations IP configuration of the Azure Firewall resource.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.AzureFirewallArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallIPConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param managementIpConfiguration IP configuration of the Azure Firewall used for management traffic.
     * @return builder
     */
    inline def managementIpConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallIPConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.AzureFirewallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallIPConfigurationArgs.builder
      builder.managementIpConfiguration(args(argsBuilder).build)

    /**
     * @param natRuleCollections Collection of NAT rule collections used by Azure Firewall.
     * @return builder
     */
    inline def natRuleCollections(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallNatRuleCollectionArgs.Builder]*):
        com.pulumi.azurenative.network.AzureFirewallArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallNatRuleCollectionArgs.builder
      builder.natRuleCollections(args.map(_(argsBuilder).build)*)

    /**
     * @param networkRuleCollections Collection of network rule collections used by Azure Firewall.
     * @return builder
     */
    inline def networkRuleCollections(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallNetworkRuleCollectionArgs.Builder]*):
        com.pulumi.azurenative.network.AzureFirewallArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallNetworkRuleCollectionArgs.builder
      builder.networkRuleCollections(args.map(_(argsBuilder).build)*)

    /**
     * @param sku The Azure Firewall Resource SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallSkuArgs.Builder]):
        com.pulumi.azurenative.network.AzureFirewallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallSkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param virtualHub The virtualHub to which the firewall belongs.
     * @return builder
     */
    inline def virtualHub(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.AzureFirewallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.virtualHub(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.BastionHostArgs.Builder)
    /**
     * @param ipConfigurations IP configuration of the Bastion Host resource.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.BastionHostIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.BastionHostArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.BastionHostIPConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

    inline def networkAcls(args: Endofunction[com.pulumi.azurenative.network.inputs.BastionHostPropertiesFormatNetworkAclsArgs.Builder]):
        com.pulumi.azurenative.network.BastionHostArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.BastionHostPropertiesFormatNetworkAclsArgs.builder
      builder.networkAcls(args(argsBuilder).build)

    /**
     * @param sku The sku of this Bastion Host.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.network.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.network.BastionHostArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param virtualNetwork Reference to an existing virtual network required for Developer Bastion Host only.
     * @return builder
     */
    inline def virtualNetwork(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.BastionHostArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.virtualNetwork(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.CommitArgs.Builder)
    /**
     * @param properties The Commit properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.network.inputs.CommitPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.CommitArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.CommitPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.ConfigurationPolicyGroupArgs.Builder)
    /**
     * @param policyMembers Multiple PolicyMembers for VpnServerConfigurationPolicyGroup.
     * @return builder
     */
    inline def policyMembers(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnServerConfigurationPolicyGroupMemberArgs.Builder]*):
        com.pulumi.azurenative.network.ConfigurationPolicyGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnServerConfigurationPolicyGroupMemberArgs.builder
      builder.policyMembers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.ConnectionMonitorArgs.Builder)
    /**
     * @param destination Describes the destination of connection monitor.
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorDestinationArgs.Builder]):
        com.pulumi.azurenative.network.ConnectionMonitorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorDestinationArgs.builder
      builder.destination(args(argsBuilder).build)

    /**
     * @param endpoints List of connection monitor endpoints.
     * @return builder
     */
    inline def endpoints(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointArgs.Builder]*):
        com.pulumi.azurenative.network.ConnectionMonitorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointArgs.builder
      builder.endpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param outputs List of connection monitor outputs.
     * @return builder
     */
    inline def outputs(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorOutputArgs.Builder]*):
        com.pulumi.azurenative.network.ConnectionMonitorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorOutputArgs.builder
      builder.outputs(args.map(_(argsBuilder).build)*)

    /**
     * @param source Describes the source of connection monitor.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorSourceArgs.Builder]):
        com.pulumi.azurenative.network.ConnectionMonitorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorSourceArgs.builder
      builder.source(args(argsBuilder).build)

    /**
     * @param testConfigurations List of connection monitor test configurations.
     * @return builder
     */
    inline def testConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorTestConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.ConnectionMonitorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorTestConfigurationArgs.builder
      builder.testConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param testGroups List of connection monitor test groups.
     * @return builder
     */
    inline def testGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorTestGroupArgs.Builder]*):
        com.pulumi.azurenative.network.ConnectionMonitorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorTestGroupArgs.builder
      builder.testGroups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.ConnectionPolicyArgs.Builder)
    /**
     * @param properties Properties of the ConnectionPolicy resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.ConnectionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionPolicyPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.ConnectivityConfigurationArgs.Builder)
    /**
     * @param appliesToGroups Groups for configuration
     * @return builder
     */
    inline def appliesToGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectivityGroupItemArgs.Builder]*):
        com.pulumi.azurenative.network.ConnectivityConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ConnectivityGroupItemArgs.builder
      builder.appliesToGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param hubs List of hubItems
     * @return builder
     */
    inline def hubs(args: Endofunction[com.pulumi.azurenative.network.inputs.HubArgs.Builder]*):
        com.pulumi.azurenative.network.ConnectivityConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.HubArgs.builder
      builder.hubs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.CustomIPPrefixArgs.Builder)
    /**
     * @param customIpPrefixParent The Parent CustomIpPrefix for IPv6 /64 CustomIpPrefix.
     * @return builder
     */
    inline def customIpPrefixParent(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.CustomIPPrefixArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.customIpPrefixParent(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the custom IP prefix.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.network.CustomIPPrefixArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.DscpConfigurationArgs.Builder)
    /**
     * @param destinationIpRanges Destination IP ranges.
     * @return builder
     */
    inline def destinationIpRanges(args: Endofunction[com.pulumi.azurenative.network.inputs.QosIpRangeArgs.Builder]*):
        com.pulumi.azurenative.network.DscpConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.QosIpRangeArgs.builder
      builder.destinationIpRanges(args.map(_(argsBuilder).build)*)

    /**
     * @param destinationPortRanges Destination port ranges.
     * @return builder
     */
    inline def destinationPortRanges(args: Endofunction[com.pulumi.azurenative.network.inputs.QosPortRangeArgs.Builder]*):
        com.pulumi.azurenative.network.DscpConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.QosPortRangeArgs.builder
      builder.destinationPortRanges(args.map(_(argsBuilder).build)*)

    /**
     * @param qosDefinitionCollection QoS object definitions
     * @return builder
     */
    inline def qosDefinitionCollection(args: Endofunction[com.pulumi.azurenative.network.inputs.QosDefinitionArgs.Builder]*):
        com.pulumi.azurenative.network.DscpConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.QosDefinitionArgs.builder
      builder.qosDefinitionCollection(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceIpRanges Source IP ranges.
     * @return builder
     */
    inline def sourceIpRanges(args: Endofunction[com.pulumi.azurenative.network.inputs.QosIpRangeArgs.Builder]*):
        com.pulumi.azurenative.network.DscpConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.QosIpRangeArgs.builder
      builder.sourceIpRanges(args.map(_(argsBuilder).build)*)

    /**
     * @param sourcePortRanges Sources port ranges.
     * @return builder
     */
    inline def sourcePortRanges(args: Endofunction[com.pulumi.azurenative.network.inputs.QosPortRangeArgs.Builder]*):
        com.pulumi.azurenative.network.DscpConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.QosPortRangeArgs.builder
      builder.sourcePortRanges(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.ExpressRouteCircuitArgs.Builder)
    /**
     * @param authorizations The list of authorizations.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def authorizations(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteCircuitAuthorizationArgs.Builder]*):
        com.pulumi.azurenative.network.ExpressRouteCircuitArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteCircuitAuthorizationArgs.builder
      builder.authorizations(args.map(_(argsBuilder).build)*)

    /**
     * @param expressRoutePort The reference to the ExpressRoutePort resource when the circuit is provisioned on an ExpressRoutePort resource.
     * @return builder
     */
    inline def expressRoutePort(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteCircuitArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.expressRoutePort(args(argsBuilder).build)

    /**
     * @param peerings The list of peerings.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def peerings(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringArgs.Builder]*):
        com.pulumi.azurenative.network.ExpressRouteCircuitArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringArgs.builder
      builder.peerings(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceProviderProperties The ServiceProviderProperties.
     * @return builder
     */
    inline def serviceProviderProperties(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteCircuitServiceProviderPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteCircuitArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteCircuitServiceProviderPropertiesArgs.builder
      builder.serviceProviderProperties(args(argsBuilder).build)

    /**
     * @param sku The SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteCircuitSkuArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteCircuitArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteCircuitSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.ExpressRouteCircuitConnectionArgs.Builder)
    /**
     * @param expressRouteCircuitPeering Reference to Express Route Circuit Private Peering Resource of the circuit initiating connection.
     * @return builder
     */
    inline def expressRouteCircuitPeering(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteCircuitConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.expressRouteCircuitPeering(args(argsBuilder).build)

    /**
     * @param ipv6CircuitConnectionConfig IPv6 Address PrefixProperties of the express route circuit connection.
     * @return builder
     */
    inline def ipv6CircuitConnectionConfig(args: Endofunction[com.pulumi.azurenative.network.inputs.Ipv6CircuitConnectionConfigArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteCircuitConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.Ipv6CircuitConnectionConfigArgs.builder
      builder.ipv6CircuitConnectionConfig(args(argsBuilder).build)

    /**
     * @param peerExpressRouteCircuitPeering Reference to Express Route Circuit Private Peering Resource of the peered circuit.
     * @return builder
     */
    inline def peerExpressRouteCircuitPeering(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteCircuitConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.peerExpressRouteCircuitPeering(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.ExpressRouteCircuitPeeringArgs.Builder)
    /**
     * @param connections The list of circuit connections associated with Azure Private Peering for this circuit.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def connections(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteCircuitConnectionArgs.Builder]*):
        com.pulumi.azurenative.network.ExpressRouteCircuitPeeringArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteCircuitConnectionArgs.builder
      builder.connections(args.map(_(argsBuilder).build)*)

    /**
     * @param ipv6PeeringConfig The IPv6 peering configuration.
     * @return builder
     */
    inline def ipv6PeeringConfig(args: Endofunction[com.pulumi.azurenative.network.inputs.Ipv6ExpressRouteCircuitPeeringConfigArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteCircuitPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.Ipv6ExpressRouteCircuitPeeringConfigArgs.builder
      builder.ipv6PeeringConfig(args(argsBuilder).build)

    /**
     * @param microsoftPeeringConfig The Microsoft peering configuration.
     * @return builder
     */
    inline def microsoftPeeringConfig(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringConfigArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteCircuitPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringConfigArgs.builder
      builder.microsoftPeeringConfig(args(argsBuilder).build)

    /**
     * @param routeFilter The reference to the RouteFilter resource.
     * @return builder
     */
    inline def routeFilter(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteCircuitPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.routeFilter(args(argsBuilder).build)

    /**
     * @param stats The peering stats of express route circuit.
     * @return builder
     */
    inline def stats(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteCircuitStatsArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteCircuitPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteCircuitStatsArgs.builder
      builder.stats(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.ExpressRouteConnectionArgs.Builder)
    /**
     * @param expressRouteCircuitPeering The ExpressRoute circuit peering.
     * @return builder
     */
    inline def expressRouteCircuitPeering(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringIdArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringIdArgs.builder
      builder.expressRouteCircuitPeering(args(argsBuilder).build)

    /**
     * @param routingConfiguration The Routing Configuration indicating the associated and propagated route tables on this connection.
     * @return builder
     */
    inline def routingConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.builder
      builder.routingConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.ExpressRouteCrossConnectionPeeringArgs.Builder)
    /**
     * @param ipv6PeeringConfig The IPv6 peering configuration.
     * @return builder
     */
    inline def ipv6PeeringConfig(args: Endofunction[com.pulumi.azurenative.network.inputs.Ipv6ExpressRouteCircuitPeeringConfigArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteCrossConnectionPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.Ipv6ExpressRouteCircuitPeeringConfigArgs.builder
      builder.ipv6PeeringConfig(args(argsBuilder).build)

    /**
     * @param microsoftPeeringConfig The Microsoft peering configuration.
     * @return builder
     */
    inline def microsoftPeeringConfig(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringConfigArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteCrossConnectionPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringConfigArgs.builder
      builder.microsoftPeeringConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.ExpressRouteGatewayArgs.Builder)
    /**
     * @param autoScaleConfiguration Configuration for auto scaling.
     * @return builder
     */
    inline def autoScaleConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteGatewayPropertiesAutoScaleConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteGatewayPropertiesAutoScaleConfigurationArgs.builder
      builder.autoScaleConfiguration(args(argsBuilder).build)

    /**
     * @param expressRouteConnections List of ExpressRoute connections to the ExpressRoute gateway.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def expressRouteConnections(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteConnectionArgs.Builder]*):
        com.pulumi.azurenative.network.ExpressRouteGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteConnectionArgs.builder
      builder.expressRouteConnections(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualHub The Virtual Hub where the ExpressRoute gateway is or will be deployed.
     * @return builder
     */
    inline def virtualHub(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualHubIdArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRouteGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualHubIdArgs.builder
      builder.virtualHub(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.ExpressRoutePortArgs.Builder)
    /**
     * @param identity The identity of ExpressRoutePort, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.network.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.network.ExpressRoutePortArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param links The set of physical links of the ExpressRoutePort resource.
     * @return builder
     */
    inline def links(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteLinkArgs.Builder]*):
        com.pulumi.azurenative.network.ExpressRoutePortArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteLinkArgs.builder
      builder.links(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.FirewallPolicyArgs.Builder)
    /**
     * @param basePolicy The parent firewall policy from which rules are inherited.
     * @return builder
     */
    inline def basePolicy(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.basePolicy(args(argsBuilder).build)

    /**
     * @param dnsSettings DNS Proxy Settings definition.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.DnsSettingsArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.DnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param explicitProxy Explicit Proxy Settings definition.
     * @return builder
     */
    inline def explicitProxy(args: Endofunction[com.pulumi.azurenative.network.inputs.ExplicitProxyArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExplicitProxyArgs.builder
      builder.explicitProxy(args(argsBuilder).build)

    /**
     * @param identity The identity of the firewall policy.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.network.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param insights Insights on Firewall Policy.
     * @return builder
     */
    inline def insights(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyInsightsArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyInsightsArgs.builder
      builder.insights(args(argsBuilder).build)

    /**
     * @param intrusionDetection The configuration for Intrusion detection.
     * @return builder
     */
    inline def intrusionDetection(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionArgs.builder
      builder.intrusionDetection(args(argsBuilder).build)

    /**
     * @param sku The Firewall Policy SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicySkuArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicySkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param snat The private IP addresses/IP ranges to which traffic will not be SNAT.
     * @return builder
     */
    inline def snat(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicySNATArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicySNATArgs.builder
      builder.snat(args(argsBuilder).build)

    /**
     * @param sql SQL Settings definition.
     * @return builder
     */
    inline def sql(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicySQLArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicySQLArgs.builder
      builder.sql(args(argsBuilder).build)

    /**
     * @param threatIntelWhitelist ThreatIntel Whitelist for Firewall Policy.
     * @return builder
     */
    inline def threatIntelWhitelist(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyThreatIntelWhitelistArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyThreatIntelWhitelistArgs.builder
      builder.threatIntelWhitelist(args(argsBuilder).build)

    /**
     * @param transportSecurity TLS Configuration definition.
     * @return builder
     */
    inline def transportSecurity(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyTransportSecurityArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyTransportSecurityArgs.builder
      builder.transportSecurity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.FirewallPolicyDraftArgs.Builder)
    /**
     * @param basePolicy The parent firewall policy from which rules are inherited.
     * @return builder
     */
    inline def basePolicy(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyDraftArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.basePolicy(args(argsBuilder).build)

    /**
     * @param dnsSettings DNS Proxy Settings definition.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.DnsSettingsArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyDraftArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.DnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param explicitProxy Explicit Proxy Settings definition.
     * @return builder
     */
    inline def explicitProxy(args: Endofunction[com.pulumi.azurenative.network.inputs.ExplicitProxyArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyDraftArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExplicitProxyArgs.builder
      builder.explicitProxy(args(argsBuilder).build)

    /**
     * @param insights Insights on Firewall Policy.
     * @return builder
     */
    inline def insights(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyInsightsArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyDraftArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyInsightsArgs.builder
      builder.insights(args(argsBuilder).build)

    /**
     * @param intrusionDetection The configuration for Intrusion detection.
     * @return builder
     */
    inline def intrusionDetection(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyDraftArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionArgs.builder
      builder.intrusionDetection(args(argsBuilder).build)

    /**
     * @param snat The private IP addresses/IP ranges to which traffic will not be SNAT.
     * @return builder
     */
    inline def snat(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicySNATArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyDraftArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicySNATArgs.builder
      builder.snat(args(argsBuilder).build)

    /**
     * @param sql SQL Settings definition.
     * @return builder
     */
    inline def sql(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicySQLArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyDraftArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicySQLArgs.builder
      builder.sql(args(argsBuilder).build)

    /**
     * @param threatIntelWhitelist ThreatIntel Whitelist for Firewall Policy.
     * @return builder
     */
    inline def threatIntelWhitelist(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyThreatIntelWhitelistArgs.Builder]):
        com.pulumi.azurenative.network.FirewallPolicyDraftArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyThreatIntelWhitelistArgs.builder
      builder.threatIntelWhitelist(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.FlowLogArgs.Builder)
    /**
     * @param flowAnalyticsConfiguration Parameters that define the configuration of traffic analytics.
     * @return builder
     */
    inline def flowAnalyticsConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.TrafficAnalyticsPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.FlowLogArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.TrafficAnalyticsPropertiesArgs.builder
      builder.flowAnalyticsConfiguration(args(argsBuilder).build)

    /**
     * @param format Parameters that define the flow log format.
     * @return builder
     */
    inline def format(args: Endofunction[com.pulumi.azurenative.network.inputs.FlowLogFormatParametersArgs.Builder]):
        com.pulumi.azurenative.network.FlowLogArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FlowLogFormatParametersArgs.builder
      builder.format(args(argsBuilder).build)

    /**
     * @param identity FlowLog resource Managed Identity
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.network.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.network.FlowLogArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param retentionPolicy Parameters that define the retention policy for flow log.
     * @return builder
     */
    inline def retentionPolicy(args: Endofunction[com.pulumi.azurenative.network.inputs.RetentionPolicyParametersArgs.Builder]):
        com.pulumi.azurenative.network.FlowLogArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RetentionPolicyParametersArgs.builder
      builder.retentionPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.HubRouteTableArgs.Builder)
    /**
     * @param routes List of all routes.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.network.inputs.HubRouteArgs.Builder]*):
        com.pulumi.azurenative.network.HubRouteTableArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.HubRouteArgs.builder
      builder.routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.HubVirtualNetworkConnectionArgs.Builder)
    /**
     * @param remoteVirtualNetwork Reference to the remote virtual network.
     * @return builder
     */
    inline def remoteVirtualNetwork(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.HubVirtualNetworkConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.remoteVirtualNetwork(args(argsBuilder).build)

    /**
     * @param routingConfiguration The Routing Configuration indicating the associated and propagated route tables on this connection.
     * @return builder
     */
    inline def routingConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.HubVirtualNetworkConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.builder
      builder.routingConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.InboundNatRuleArgs.Builder)
    /**
     * @param backendAddressPool A reference to backendAddressPool resource.
     * @return builder
     */
    inline def backendAddressPool(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.InboundNatRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.backendAddressPool(args(argsBuilder).build)

    /**
     * @param frontendIPConfiguration A reference to frontend IP addresses.
     * @return builder
     */
    inline def frontendIPConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.InboundNatRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.frontendIPConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.InterconnectGroupArgs.Builder)
    /**
     * @param subgroupProfile The subgroup profile of the interconnect group resource.
     * @return builder
     */
    inline def subgroupProfile(args: Endofunction[com.pulumi.azurenative.network.inputs.SubgroupProfileArgs.Builder]):
        com.pulumi.azurenative.network.InterconnectGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubgroupProfileArgs.builder
      builder.subgroupProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.InterfaceEndpointArgs.Builder)
    /**
     * @param endpointService A reference to the service being brought into the virtual network.
     * @return builder
     */
    inline def endpointService(args: Endofunction[com.pulumi.azurenative.network.inputs.EndpointServiceArgs.Builder]):
        com.pulumi.azurenative.network.InterfaceEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.EndpointServiceArgs.builder
      builder.endpointService(args(argsBuilder).build)

    /**
     * @param subnet The ID of the subnet from which the private IP will be allocated.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubnetArgs.Builder]):
        com.pulumi.azurenative.network.InterfaceEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubnetArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.IpamPoolArgs.Builder)
    /**
     * @param properties Properties of IpamPool resource properties which are specific to the Pool resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.network.inputs.IpamPoolPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.IpamPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.IpamPoolPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.LoadBalancerArgs.Builder)
    /**
     * @param backendAddressPools Collection of backend address pools used by a load balancer.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def backendAddressPools(args: Endofunction[com.pulumi.azurenative.network.inputs.BackendAddressPoolArgs.Builder]*):
        com.pulumi.azurenative.network.LoadBalancerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.BackendAddressPoolArgs.builder
      builder.backendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param extendedLocation The extended location of the load balancer.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.network.LoadBalancerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param frontendIPConfigurations Object representing the frontend IPs to be used for the load balancer.
     * @return builder
     */
    inline def frontendIPConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.LoadBalancerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.builder
      builder.frontendIPConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param inboundNatPools Defines an external port range for inbound NAT to a single backend port on NICs associated with a load balancer. Inbound NAT rules are created automatically for each NIC associated with the Load Balancer using an external port from this range. Defining an Inbound NAT pool on your Load Balancer is mutually exclusive with defining inbound NAT rules. Inbound NAT pools are referenced from virtual machine scale sets. NICs that are associated with individual virtual machines cannot reference an inbound NAT pool. They have to reference individual inbound NAT rules.
     * @return builder
     */
    inline def inboundNatPools(args: Endofunction[com.pulumi.azurenative.network.inputs.InboundNatPoolArgs.Builder]*):
        com.pulumi.azurenative.network.LoadBalancerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.InboundNatPoolArgs.builder
      builder.inboundNatPools(args.map(_(argsBuilder).build)*)

    /**
     * @param inboundNatRules Collection of inbound NAT Rules used by a load balancer. Defining inbound NAT rules on your load balancer is mutually exclusive with defining an inbound NAT pool. Inbound NAT pools are referenced from virtual machine scale sets. NICs that are associated with individual virtual machines cannot reference an Inbound NAT pool. They have to reference individual inbound NAT rules.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def inboundNatRules(args: Endofunction[com.pulumi.azurenative.network.inputs.InboundNatRuleArgs.Builder]*):
        com.pulumi.azurenative.network.LoadBalancerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.InboundNatRuleArgs.builder
      builder.inboundNatRules(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancingRules Object collection representing the load balancing rules Gets the provisioning.
     * @return builder
     */
    inline def loadBalancingRules(args: Endofunction[com.pulumi.azurenative.network.inputs.LoadBalancingRuleArgs.Builder]*):
        com.pulumi.azurenative.network.LoadBalancerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.LoadBalancingRuleArgs.builder
      builder.loadBalancingRules(args.map(_(argsBuilder).build)*)

    /**
     * @param outboundRules The outbound rules.
     * @return builder
     */
    inline def outboundRules(args: Endofunction[com.pulumi.azurenative.network.inputs.OutboundRuleArgs.Builder]*):
        com.pulumi.azurenative.network.LoadBalancerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.OutboundRuleArgs.builder
      builder.outboundRules(args.map(_(argsBuilder).build)*)

    /**
     * @param probes Collection of probe objects used in the load balancer.
     * @return builder
     */
    inline def probes(args: Endofunction[com.pulumi.azurenative.network.inputs.ProbeArgs.Builder]*):
        com.pulumi.azurenative.network.LoadBalancerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ProbeArgs.builder
      builder.probes(args.map(_(argsBuilder).build)*)

    /**
     * @param sku The load balancer SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.network.inputs.LoadBalancerSkuArgs.Builder]):
        com.pulumi.azurenative.network.LoadBalancerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.LoadBalancerSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.LoadBalancerBackendAddressPoolArgs.Builder)
    /**
     * @param loadBalancerBackendAddresses An array of backend addresses.
     * @return builder
     */
    inline def loadBalancerBackendAddresses(args: Endofunction[com.pulumi.azurenative.network.inputs.LoadBalancerBackendAddressArgs.Builder]*):
        com.pulumi.azurenative.network.LoadBalancerBackendAddressPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.LoadBalancerBackendAddressArgs.builder
      builder.loadBalancerBackendAddresses(args.map(_(argsBuilder).build)*)

    /**
     * @param tunnelInterfaces An array of gateway load balancer tunnel interfaces.
     * @return builder
     */
    inline def tunnelInterfaces(args: Endofunction[com.pulumi.azurenative.network.inputs.GatewayLoadBalancerTunnelInterfaceArgs.Builder]*):
        com.pulumi.azurenative.network.LoadBalancerBackendAddressPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.GatewayLoadBalancerTunnelInterfaceArgs.builder
      builder.tunnelInterfaces(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetwork A reference to a virtual network.
     * @return builder
     */
    inline def virtualNetwork(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.LoadBalancerBackendAddressPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.virtualNetwork(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.LocalNetworkGatewayArgs.Builder)
    /**
     * @param bgpSettings Local network gateway&#39;s BGP speaker settings.
     * @return builder
     */
    inline def bgpSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.BgpSettingsArgs.Builder]):
        com.pulumi.azurenative.network.LocalNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.BgpSettingsArgs.builder
      builder.bgpSettings(args(argsBuilder).build)

    /**
     * @param localNetworkAddressSpace Local network site address space.
     * @return builder
     */
    inline def localNetworkAddressSpace(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.LocalNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.localNetworkAddressSpace(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.NatGatewayArgs.Builder)
    /**
     * @param publicIpAddresses An array of public ip addresses associated with the nat gateway resource.
     * @return builder
     */
    inline def publicIpAddresses(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.NatGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.publicIpAddresses(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIpPrefixes An array of public ip prefixes associated with the nat gateway resource.
     * @return builder
     */
    inline def publicIpPrefixes(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.NatGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.publicIpPrefixes(args.map(_(argsBuilder).build)*)

    /**
     * @param sku The nat gateway SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.network.inputs.NatGatewaySkuArgs.Builder]):
        com.pulumi.azurenative.network.NatGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NatGatewaySkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.NatRuleArgs.Builder)
    /**
     * @param externalMappings The private IP address external mapping for NAT.
     * @return builder
     */
    inline def externalMappings(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.Builder]*):
        com.pulumi.azurenative.network.NatRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.builder
      builder.externalMappings(args.map(_(argsBuilder).build)*)

    /**
     * @param internalMappings The private IP address internal mapping for NAT.
     * @return builder
     */
    inline def internalMappings(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.Builder]*):
        com.pulumi.azurenative.network.NatRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.builder
      builder.internalMappings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.NetworkInterfaceArgs.Builder)
    /**
     * @param dnsSettings The DNS settings in network interface.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.NetworkInterfaceDnsSettingsArgs.Builder]):
        com.pulumi.azurenative.network.NetworkInterfaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NetworkInterfaceDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the network interface.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.network.NetworkInterfaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param ipConfigurations A list of IPConfigurations of the network interface.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.NetworkInterfaceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param networkSecurityGroup The reference to the NetworkSecurityGroup resource.
     * @return builder
     */
    inline def networkSecurityGroup(args: Endofunction[com.pulumi.azurenative.network.inputs.NetworkSecurityGroupArgs.Builder]):
        com.pulumi.azurenative.network.NetworkInterfaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NetworkSecurityGroupArgs.builder
      builder.networkSecurityGroup(args(argsBuilder).build)

    /**
     * @param privateLinkService Privatelinkservice of the network interface resource.
     * @return builder
     */
    inline def privateLinkService(args: Endofunction[com.pulumi.azurenative.network.inputs.PrivateLinkServiceArgs.Builder]):
        com.pulumi.azurenative.network.NetworkInterfaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PrivateLinkServiceArgs.builder
      builder.privateLinkService(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.NetworkInterfaceTapConfigurationArgs.Builder)
    /**
     * @param virtualNetworkTap The reference to the Virtual Network Tap resource.
     * @return builder
     */
    inline def virtualNetworkTap(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkTapArgs.Builder]):
        com.pulumi.azurenative.network.NetworkInterfaceTapConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkTapArgs.builder
      builder.virtualNetworkTap(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.NetworkManagerArgs.Builder)
    /**
     * @param networkManagerScopes Scope of Network Manager.
     * @return builder
     */
    inline def networkManagerScopes(args: Endofunction[com.pulumi.azurenative.network.inputs.NetworkManagerPropertiesNetworkManagerScopesArgs.Builder]):
        com.pulumi.azurenative.network.NetworkManagerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NetworkManagerPropertiesNetworkManagerScopesArgs.builder
      builder.networkManagerScopes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.NetworkProfileArgs.Builder)
    /**
     * @param containerNetworkInterfaceConfigurations List of chid container network interface configurations.
     * @return builder
     */
    inline def containerNetworkInterfaceConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.ContainerNetworkInterfaceConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.NetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ContainerNetworkInterfaceConfigurationArgs.builder
      builder.containerNetworkInterfaceConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.NetworkSecurityGroupArgs.Builder)
    /**
     * @param securityRules A collection of security rules of the network security group.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def securityRules(args: Endofunction[com.pulumi.azurenative.network.inputs.SecurityRuleArgs.Builder]*):
        com.pulumi.azurenative.network.NetworkSecurityGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SecurityRuleArgs.builder
      builder.securityRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.NetworkSecurityPerimeterAccessRuleArgs.Builder)
    /**
     * @param subscriptions List of subscription ids
     * @return builder
     */
    inline def subscriptions(args: Endofunction[com.pulumi.azurenative.network.inputs.SubscriptionIdArgs.Builder]*):
        com.pulumi.azurenative.network.NetworkSecurityPerimeterAccessRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubscriptionIdArgs.builder
      builder.subscriptions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.NetworkSecurityPerimeterAssociationArgs.Builder)
    /**
     * @param privateLinkResource The PaaS resource to be associated.
     * @return builder
     */
    inline def privateLinkResource(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.NetworkSecurityPerimeterAssociationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.privateLinkResource(args(argsBuilder).build)

    /**
     * @param profile Profile id to which the PaaS resource is associated.
     * @return builder
     */
    inline def profile(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.NetworkSecurityPerimeterAssociationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.profile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.NetworkSecurityPerimeterLoggingConfigurationArgs.Builder)
    /**
     * @param properties Properties of the NSP logging configuration.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.network.inputs.NspLoggingConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.NetworkSecurityPerimeterLoggingConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NspLoggingConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.NetworkVirtualApplianceArgs.Builder)
    /**
     * @param additionalNics Details required for Additional Network Interface.
     * @return builder
     */
    inline def additionalNics(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualApplianceAdditionalNicPropertiesArgs.Builder]*):
        com.pulumi.azurenative.network.NetworkVirtualApplianceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualApplianceAdditionalNicPropertiesArgs.builder
      builder.additionalNics(args.map(_(argsBuilder).build)*)

    /**
     * @param delegation The delegation for the Virtual Appliance
     * @return builder
     */
    inline def delegation(args: Endofunction[com.pulumi.azurenative.network.inputs.DelegationPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.NetworkVirtualApplianceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.DelegationPropertiesArgs.builder
      builder.delegation(args(argsBuilder).build)

    /**
     * @param identity The service principal that has read access to cloud-init and config blob.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.network.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.network.NetworkVirtualApplianceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param internetIngressPublicIps List of Resource Uri of Public IPs for Internet Ingress Scenario.
     * @return builder
     */
    inline def internetIngressPublicIps(args: Endofunction[com.pulumi.azurenative.network.inputs.InternetIngressPublicIpsPropertiesArgs.Builder]*):
        com.pulumi.azurenative.network.NetworkVirtualApplianceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.InternetIngressPublicIpsPropertiesArgs.builder
      builder.internetIngressPublicIps(args.map(_(argsBuilder).build)*)

    /**
     * @param networkProfile Network Profile containing configurations for Public and Private NIC.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.network.inputs.NetworkVirtualAppliancePropertiesFormatNetworkProfileArgs.Builder]):
        com.pulumi.azurenative.network.NetworkVirtualApplianceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NetworkVirtualAppliancePropertiesFormatNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param nvaSku Network Virtual Appliance SKU.
     * @return builder
     */
    inline def nvaSku(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualApplianceSkuPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.NetworkVirtualApplianceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualApplianceSkuPropertiesArgs.builder
      builder.nvaSku(args(argsBuilder).build)

    /**
     * @param virtualHub The Virtual Hub where Network Virtual Appliance is being deployed.
     * @return builder
     */
    inline def virtualHub(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.NetworkVirtualApplianceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.virtualHub(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.NetworkVirtualApplianceConnectionArgs.Builder)
    /**
     * @param properties Properties of the express route connection.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.network.inputs.NetworkVirtualApplianceConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.NetworkVirtualApplianceConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NetworkVirtualApplianceConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.NspAccessRuleArgs.Builder)
    /**
     * @param subscriptions List of subscription ids
     * @return builder
     */
    inline def subscriptions(args: Endofunction[com.pulumi.azurenative.network.inputs.SubscriptionIdArgs.Builder]*):
        com.pulumi.azurenative.network.NspAccessRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubscriptionIdArgs.builder
      builder.subscriptions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.NspAssociationArgs.Builder)
    /**
     * @param privateLinkResource The PaaS resource to be associated.
     * @return builder
     */
    inline def privateLinkResource(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.NspAssociationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.privateLinkResource(args(argsBuilder).build)

    /**
     * @param profile Profile id to which the PaaS resource is associated.
     * @return builder
     */
    inline def profile(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.NspAssociationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.profile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.P2sVpnGatewayArgs.Builder)
    /**
     * @param p2SConnectionConfigurations List of all p2s connection configurations of the gateway.
     * @return builder
     */
    inline def p2SConnectionConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.P2SConnectionConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.P2sVpnGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.P2SConnectionConfigurationArgs.builder
      builder.p2SConnectionConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualHub The VirtualHub to which the gateway belongs.
     * @return builder
     */
    inline def virtualHub(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.P2sVpnGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.virtualHub(args(argsBuilder).build)

    /**
     * @param vpnServerConfiguration The VpnServerConfiguration to which the p2sVpnGateway is attached to.
     * @return builder
     */
    inline def vpnServerConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.P2sVpnGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.vpnServerConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.P2sVpnServerConfigurationArgs.Builder)
    /**
     * @param properties Properties of the P2SVpnServer configuration.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.network.inputs.P2SVpnServerConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.P2sVpnServerConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.P2SVpnServerConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.PacketCaptureArgs.Builder)
    /**
     * @param captureSettings The capture setting holds the &#39;FileCount&#39;, &#39;FileSizeInBytes&#39;, &#39;SessionTimeLimitInSeconds&#39; values.
     * @return builder
     */
    inline def captureSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.PacketCaptureSettingsArgs.Builder]):
        com.pulumi.azurenative.network.PacketCaptureArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PacketCaptureSettingsArgs.builder
      builder.captureSettings(args(argsBuilder).build)

    /**
     * @param filters A list of packet capture filters.
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.azurenative.network.inputs.PacketCaptureFilterArgs.Builder]*):
        com.pulumi.azurenative.network.PacketCaptureArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.PacketCaptureFilterArgs.builder
      builder.filters(args.map(_(argsBuilder).build)*)

    /**
     * @param scope A list of AzureVMSS instances which can be included or excluded to run packet capture. If both included and excluded are empty, then the packet capture will run on all instances of AzureVMSS.
     * @return builder
     */
    inline def scope(args: Endofunction[com.pulumi.azurenative.network.inputs.PacketCaptureMachineScopeArgs.Builder]):
        com.pulumi.azurenative.network.PacketCaptureArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PacketCaptureMachineScopeArgs.builder
      builder.scope(args(argsBuilder).build)

    /**
     * @param storageLocation The storage location for a packet capture session.
     * @return builder
     */
    inline def storageLocation(args: Endofunction[com.pulumi.azurenative.network.inputs.PacketCaptureStorageLocationArgs.Builder]):
        com.pulumi.azurenative.network.PacketCaptureArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PacketCaptureStorageLocationArgs.builder
      builder.storageLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.PrivateDnsZoneGroupArgs.Builder)
    /**
     * @param privateDnsZoneConfigs A collection of private dns zone configurations of the private dns zone group.
     * @return builder
     */
    inline def privateDnsZoneConfigs(args: Endofunction[com.pulumi.azurenative.network.inputs.PrivateDnsZoneConfigArgs.Builder]*):
        com.pulumi.azurenative.network.PrivateDnsZoneGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.PrivateDnsZoneConfigArgs.builder
      builder.privateDnsZoneConfigs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.PrivateEndpointArgs.Builder)
    /**
     * @param applicationSecurityGroups Application security groups in which the private endpoint IP configuration is included.
     * @return builder
     */
    inline def applicationSecurityGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationSecurityGroupArgs.Builder]*):
        com.pulumi.azurenative.network.PrivateEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationSecurityGroupArgs.builder
      builder.applicationSecurityGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param customDnsConfigs An array of custom dns configurations.
     * @return builder
     */
    inline def customDnsConfigs(args: Endofunction[com.pulumi.azurenative.network.inputs.CustomDnsConfigPropertiesFormatArgs.Builder]*):
        com.pulumi.azurenative.network.PrivateEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.CustomDnsConfigPropertiesFormatArgs.builder
      builder.customDnsConfigs(args.map(_(argsBuilder).build)*)

    /**
     * @param extendedLocation The extended location of the load balancer.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.network.PrivateEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param ipConfigurations A list of IP configurations of the private endpoint. This will be used to map to the First Party Service&#39;s endpoints.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.PrivateEndpointIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.PrivateEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.PrivateEndpointIPConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param manualPrivateLinkServiceConnections A grouping of information about the connection to the remote resource. Used when the network admin does not have access to approve connections to the remote resource.
     * @return builder
     */
    inline def manualPrivateLinkServiceConnections(args: Endofunction[com.pulumi.azurenative.network.inputs.PrivateLinkServiceConnectionArgs.Builder]*):
        com.pulumi.azurenative.network.PrivateEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.PrivateLinkServiceConnectionArgs.builder
      builder.manualPrivateLinkServiceConnections(args.map(_(argsBuilder).build)*)

    /**
     * @param privateLinkServiceConnections A grouping of information about the connection to the remote resource.
     * @return builder
     */
    inline def privateLinkServiceConnections(args: Endofunction[com.pulumi.azurenative.network.inputs.PrivateLinkServiceConnectionArgs.Builder]*):
        com.pulumi.azurenative.network.PrivateEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.PrivateLinkServiceConnectionArgs.builder
      builder.privateLinkServiceConnections(args.map(_(argsBuilder).build)*)

    /**
     * @param subnet The ID of the subnet from which the private IP will be allocated.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubnetArgs.Builder]):
        com.pulumi.azurenative.network.PrivateEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubnetArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.PrivateLinkServiceArgs.Builder)
    /**
     * @param autoApproval The auto-approval list of the private link service.
     * @return builder
     */
    inline def autoApproval(args: Endofunction[com.pulumi.azurenative.network.inputs.PrivateLinkServicePropertiesAutoApprovalArgs.Builder]):
        com.pulumi.azurenative.network.PrivateLinkServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PrivateLinkServicePropertiesAutoApprovalArgs.builder
      builder.autoApproval(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the load balancer.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.network.PrivateLinkServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param ipConfigurations An array of private link service IP configurations.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.PrivateLinkServiceIpConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.PrivateLinkServiceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.PrivateLinkServiceIpConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancerFrontendIpConfigurations An array of references to the load balancer IP configurations.
     * @return builder
     */
    inline def loadBalancerFrontendIpConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.PrivateLinkServiceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.builder
      builder.loadBalancerFrontendIpConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param visibility The visibility list of the private link service.
     * @return builder
     */
    inline def visibility(args: Endofunction[com.pulumi.azurenative.network.inputs.PrivateLinkServicePropertiesVisibilityArgs.Builder]):
        com.pulumi.azurenative.network.PrivateLinkServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PrivateLinkServicePropertiesVisibilityArgs.builder
      builder.visibility(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.PrivateLinkServicePrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.network.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.network.PrivateLinkServicePrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.PublicIPAddressArgs.Builder)
    /**
     * @param ddosSettings The DDoS protection custom policy associated with the public IP address.
     * @return builder
     */
    inline def ddosSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.DdosSettingsArgs.Builder]):
        com.pulumi.azurenative.network.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.DdosSettingsArgs.builder
      builder.ddosSettings(args(argsBuilder).build)

    /**
     * @param dnsSettings The FQDN of the DNS record associated with the public IP address.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.PublicIPAddressDnsSettingsArgs.Builder]):
        com.pulumi.azurenative.network.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PublicIPAddressDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the public ip address.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.network.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param ipTags The list of tags associated with the public IP address.
     * @return builder
     */
    inline def ipTags(args: Endofunction[com.pulumi.azurenative.network.inputs.IpTagArgs.Builder]*):
        com.pulumi.azurenative.network.PublicIPAddressArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IpTagArgs.builder
      builder.ipTags(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedPublicIPAddress The linked public IP address of the public IP address resource.
     * @return builder
     */
    inline def linkedPublicIPAddress(args: Endofunction[com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder]):
        com.pulumi.azurenative.network.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.builder
      builder.linkedPublicIPAddress(args(argsBuilder).build)

    /**
     * @param natGateway The NatGateway for the Public IP address.
     * @return builder
     */
    inline def natGateway(args: Endofunction[com.pulumi.azurenative.network.inputs.NatGatewayArgs.Builder]):
        com.pulumi.azurenative.network.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NatGatewayArgs.builder
      builder.natGateway(args(argsBuilder).build)

    /**
     * @param publicIPPrefix The Public IP Prefix this Public IP Address should be allocated from.
     * @return builder
     */
    inline def publicIPPrefix(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.publicIPPrefix(args(argsBuilder).build)

    /**
     * @param servicePublicIPAddress The service public IP address of the public IP address resource.
     * @return builder
     */
    inline def servicePublicIPAddress(args: Endofunction[com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder]):
        com.pulumi.azurenative.network.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.builder
      builder.servicePublicIPAddress(args(argsBuilder).build)

    /**
     * @param sku The public IP address SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.network.inputs.PublicIPAddressSkuArgs.Builder]):
        com.pulumi.azurenative.network.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PublicIPAddressSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.PublicIPPrefixArgs.Builder)
    /**
     * @param customIPPrefix The customIpPrefix that this prefix is associated with.
     * @return builder
     */
    inline def customIPPrefix(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.PublicIPPrefixArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.customIPPrefix(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the public ip address.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.network.PublicIPPrefixArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param ipTags The list of tags associated with the public IP prefix.
     * @return builder
     */
    inline def ipTags(args: Endofunction[com.pulumi.azurenative.network.inputs.IpTagArgs.Builder]*):
        com.pulumi.azurenative.network.PublicIPPrefixArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IpTagArgs.builder
      builder.ipTags(args.map(_(argsBuilder).build)*)

    /**
     * @param natGateway NatGateway of Public IP Prefix.
     * @return builder
     */
    inline def natGateway(args: Endofunction[com.pulumi.azurenative.network.inputs.NatGatewayArgs.Builder]):
        com.pulumi.azurenative.network.PublicIPPrefixArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NatGatewayArgs.builder
      builder.natGateway(args(argsBuilder).build)

    /**
     * @param sku The public IP prefix SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.network.inputs.PublicIPPrefixSkuArgs.Builder]):
        com.pulumi.azurenative.network.PublicIPPrefixArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PublicIPPrefixSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.ReachabilityAnalysisIntentArgs.Builder)
    /**
     * @param properties Represents the Reachability Analysis Intent properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.network.inputs.ReachabilityAnalysisIntentPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.ReachabilityAnalysisIntentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ReachabilityAnalysisIntentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.ReachabilityAnalysisRunArgs.Builder)
    /**
     * @param properties Represents the Reachability Analysis Run properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.network.inputs.ReachabilityAnalysisRunPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.ReachabilityAnalysisRunArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ReachabilityAnalysisRunPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.RouteFilterArgs.Builder)
    /**
     * @param rules Collection of RouteFilterRules contained within a route filter.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.network.inputs.RouteFilterRuleArgs.Builder]*):
        com.pulumi.azurenative.network.RouteFilterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.RouteFilterRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.RouteMapArgs.Builder)
    /**
     * @param rules List of RouteMap rules to be applied.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.network.inputs.RouteMapRuleArgs.Builder]*):
        com.pulumi.azurenative.network.RouteMapArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.RouteMapRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.RouteTableArgs.Builder)
    /**
     * @param routes Collection of routes contained within a route table.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.network.inputs.RouteArgs.Builder]*):
        com.pulumi.azurenative.network.RouteTableArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.RouteArgs.builder
      builder.routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.RoutingIntentArgs.Builder)
    /**
     * @param routingPolicies List of routing policies.
     * @return builder
     */
    inline def routingPolicies(args: Endofunction[com.pulumi.azurenative.network.inputs.RoutingPolicyArgs.Builder]*):
        com.pulumi.azurenative.network.RoutingIntentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.RoutingPolicyArgs.builder
      builder.routingPolicies(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.RoutingRuleArgs.Builder)
    /**
     * @param destination Indicates the destination for this particular rule.
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.network.inputs.RoutingRuleRouteDestinationArgs.Builder]):
        com.pulumi.azurenative.network.RoutingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RoutingRuleRouteDestinationArgs.builder
      builder.destination(args(argsBuilder).build)

    /**
     * @param nextHop Indicates the next hop for this particular rule.
     * @return builder
     */
    inline def nextHop(args: Endofunction[com.pulumi.azurenative.network.inputs.RoutingRuleNextHopArgs.Builder]):
        com.pulumi.azurenative.network.RoutingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RoutingRuleNextHopArgs.builder
      builder.nextHop(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.RoutingRuleCollectionArgs.Builder)
    /**
     * @param appliesTo Groups for configuration
     * @return builder
     */
    inline def appliesTo(args: Endofunction[com.pulumi.azurenative.network.inputs.NetworkManagerRoutingGroupItemArgs.Builder]*):
        com.pulumi.azurenative.network.RoutingRuleCollectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.NetworkManagerRoutingGroupItemArgs.builder
      builder.appliesTo(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.SecurityPartnerProviderArgs.Builder)
    /**
     * @param virtualHub The virtualHub to which the Security Partner Provider belongs.
     * @return builder
     */
    inline def virtualHub(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.SecurityPartnerProviderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.virtualHub(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.SecurityRuleArgs.Builder)
    /**
     * @param destinationApplicationSecurityGroups The application security group specified as destination.
     * @return builder
     */
    inline def destinationApplicationSecurityGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationSecurityGroupArgs.Builder]*):
        com.pulumi.azurenative.network.SecurityRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationSecurityGroupArgs.builder
      builder.destinationApplicationSecurityGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceApplicationSecurityGroups The application security group specified as source.
     * @return builder
     */
    inline def sourceApplicationSecurityGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationSecurityGroupArgs.Builder]*):
        com.pulumi.azurenative.network.SecurityRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationSecurityGroupArgs.builder
      builder.sourceApplicationSecurityGroups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.SecurityUserRuleArgs.Builder)
    /**
     * @param destinations The destination address prefixes. CIDR or destination IP ranges.
     * @return builder
     */
    inline def destinations(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressPrefixItemArgs.Builder]*):
        com.pulumi.azurenative.network.SecurityUserRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AddressPrefixItemArgs.builder
      builder.destinations(args.map(_(argsBuilder).build)*)

    /**
     * @param sources The CIDR or source IP ranges.
     * @return builder
     */
    inline def sources(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressPrefixItemArgs.Builder]*):
        com.pulumi.azurenative.network.SecurityUserRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AddressPrefixItemArgs.builder
      builder.sources(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.SecurityUserRuleCollectionArgs.Builder)
    /**
     * @param appliesToGroups Groups for configuration
     * @return builder
     */
    inline def appliesToGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.SecurityUserGroupItemArgs.Builder]*):
        com.pulumi.azurenative.network.SecurityUserRuleCollectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SecurityUserGroupItemArgs.builder
      builder.appliesToGroups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.ServiceEndpointPolicyArgs.Builder)
    /**
     * @param serviceEndpointPolicyDefinitions A collection of service endpoint policy definitions of the service endpoint policy.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def serviceEndpointPolicyDefinitions(args: Endofunction[com.pulumi.azurenative.network.inputs.ServiceEndpointPolicyDefinitionArgs.Builder]*):
        com.pulumi.azurenative.network.ServiceEndpointPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ServiceEndpointPolicyDefinitionArgs.builder
      builder.serviceEndpointPolicyDefinitions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.ServiceGatewayArgs.Builder)
    /**
     * @param routeTargetAddress Route Target address of Service gateway
     * @return builder
     */
    inline def routeTargetAddress(args: Endofunction[com.pulumi.azurenative.network.inputs.RouteTargetAddressPropertiesFormatArgs.Builder]):
        com.pulumi.azurenative.network.ServiceGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RouteTargetAddressPropertiesFormatArgs.builder
      builder.routeTargetAddress(args(argsBuilder).build)

    /**
     * @param routeTargetAddressV6 Route Target address V6 of Service gateway
     * @return builder
     */
    inline def routeTargetAddressV6(args: Endofunction[com.pulumi.azurenative.network.inputs.RouteTargetAddressPropertiesFormatArgs.Builder]):
        com.pulumi.azurenative.network.ServiceGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RouteTargetAddressPropertiesFormatArgs.builder
      builder.routeTargetAddressV6(args(argsBuilder).build)

    /**
     * @param sku The service gateway SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.network.inputs.ServiceGatewaySkuArgs.Builder]):
        com.pulumi.azurenative.network.ServiceGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ServiceGatewaySkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param virtualNetwork Reference to an existing virtual network.
     * @return builder
     */
    inline def virtualNetwork(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkArgs.Builder]):
        com.pulumi.azurenative.network.ServiceGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkArgs.builder
      builder.virtualNetwork(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.StaticCidrArgs.Builder)
    /**
     * @param properties Properties of static CIDR resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.network.inputs.StaticCidrPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.StaticCidrArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.StaticCidrPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.SubnetArgs.Builder)
    /**
     * @param applicationGatewayIPConfigurations Application gateway IP configurations of virtual network resource.
     * @return builder
     */
    inline def applicationGatewayIPConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayIPConfigurationArgs.builder
      builder.applicationGatewayIPConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param delegations An array of references to the delegations on the subnet.
     * @return builder
     */
    inline def delegations(args: Endofunction[com.pulumi.azurenative.network.inputs.DelegationArgs.Builder]*):
        com.pulumi.azurenative.network.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.DelegationArgs.builder
      builder.delegations(args.map(_(argsBuilder).build)*)

    /**
     * @param ipAllocations Array of IpAllocation which reference this subnet.
     * @return builder
     */
    inline def ipAllocations(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.ipAllocations(args.map(_(argsBuilder).build)*)

    /**
     * @param ipamPoolPrefixAllocations A list of IPAM Pools for allocating IP address prefixes.
     * @return builder
     */
    inline def ipamPoolPrefixAllocations(args: Endofunction[com.pulumi.azurenative.network.inputs.IpamPoolPrefixAllocationArgs.Builder]*):
        com.pulumi.azurenative.network.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IpamPoolPrefixAllocationArgs.builder
      builder.ipamPoolPrefixAllocations(args.map(_(argsBuilder).build)*)

    /**
     * @param natGateway Nat gateway associated with this subnet.
     * @return builder
     */
    inline def natGateway(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.SubnetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.natGateway(args(argsBuilder).build)

    /**
     * @param networkSecurityGroup The reference to the NetworkSecurityGroup resource.
     * @return builder
     */
    inline def networkSecurityGroup(args: Endofunction[com.pulumi.azurenative.network.inputs.NetworkSecurityGroupArgs.Builder]):
        com.pulumi.azurenative.network.SubnetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NetworkSecurityGroupArgs.builder
      builder.networkSecurityGroup(args(argsBuilder).build)

    /**
     * @param routeTable The reference to the RouteTable resource.
     * @return builder
     */
    inline def routeTable(args: Endofunction[com.pulumi.azurenative.network.inputs.RouteTableArgs.Builder]):
        com.pulumi.azurenative.network.SubnetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RouteTableArgs.builder
      builder.routeTable(args(argsBuilder).build)

    /**
     * @param serviceEndpointPolicies An array of service endpoint policies.
     * @return builder
     */
    inline def serviceEndpointPolicies(args: Endofunction[com.pulumi.azurenative.network.inputs.ServiceEndpointPolicyArgs.Builder]*):
        com.pulumi.azurenative.network.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ServiceEndpointPolicyArgs.builder
      builder.serviceEndpointPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceEndpoints An array of service endpoints.
     * @return builder
     */
    inline def serviceEndpoints(args: Endofunction[com.pulumi.azurenative.network.inputs.ServiceEndpointPropertiesFormatArgs.Builder]*):
        com.pulumi.azurenative.network.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ServiceEndpointPropertiesFormatArgs.builder
      builder.serviceEndpoints(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.UserRuleArgs.Builder)
    /**
     * @param destinations The destination address prefixes. CIDR or destination IP ranges.
     * @return builder
     */
    inline def destinations(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressPrefixItemArgs.Builder]*):
        com.pulumi.azurenative.network.UserRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AddressPrefixItemArgs.builder
      builder.destinations(args.map(_(argsBuilder).build)*)

    /**
     * @param sources The CIDR or source IP ranges.
     * @return builder
     */
    inline def sources(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressPrefixItemArgs.Builder]*):
        com.pulumi.azurenative.network.UserRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AddressPrefixItemArgs.builder
      builder.sources(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.UserRuleCollectionArgs.Builder)
    /**
     * @param appliesToGroups Groups for configuration
     * @return builder
     */
    inline def appliesToGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.NetworkManagerSecurityGroupItemArgs.Builder]*):
        com.pulumi.azurenative.network.UserRuleCollectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.NetworkManagerSecurityGroupItemArgs.builder
      builder.appliesToGroups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.VerifierWorkspaceArgs.Builder)
    /**
     * @param properties Properties of Verifier Workspace resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.network.inputs.VerifierWorkspacePropertiesArgs.Builder]):
        com.pulumi.azurenative.network.VerifierWorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VerifierWorkspacePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.VirtualApplianceSiteArgs.Builder)
    /**
     * @param o365Policy Office 365 Policy.
     * @return builder
     */
    inline def o365Policy(args: Endofunction[com.pulumi.azurenative.network.inputs.Office365PolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.VirtualApplianceSiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.Office365PolicyPropertiesArgs.builder
      builder.o365Policy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.VirtualHubArgs.Builder)
    /**
     * @param azureFirewall The azureFirewall associated with this VirtualHub.
     * @return builder
     */
    inline def azureFirewall(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.azureFirewall(args(argsBuilder).build)

    /**
     * @param expressRouteGateway The expressRouteGateway associated with this VirtualHub.
     * @return builder
     */
    inline def expressRouteGateway(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.expressRouteGateway(args(argsBuilder).build)

    /**
     * @param p2SVpnGateway The P2SVpnGateway associated with this VirtualHub.
     * @return builder
     */
    inline def p2SVpnGateway(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.p2SVpnGateway(args(argsBuilder).build)

    /**
     * @param routeTable The routeTable associated with this virtual hub.
     * @return builder
     */
    inline def routeTable(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualHubRouteTableArgs.Builder]):
        com.pulumi.azurenative.network.VirtualHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualHubRouteTableArgs.builder
      builder.routeTable(args(argsBuilder).build)

    /**
     * @param securityPartnerProvider The securityPartnerProvider associated with this VirtualHub.
     * @return builder
     */
    inline def securityPartnerProvider(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.securityPartnerProvider(args(argsBuilder).build)

    /**
     * @param virtualHubRouteTableV2s List of all virtual hub route table v2s associated with this VirtualHub.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def virtualHubRouteTableV2s(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualHubRouteTableV2Args.Builder]*):
        com.pulumi.azurenative.network.VirtualHubArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualHubRouteTableV2Args.builder
      builder.virtualHubRouteTableV2s(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualRouterAutoScaleConfiguration The VirtualHub Router autoscale configuration.
     * @return builder
     */
    inline def virtualRouterAutoScaleConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualRouterAutoScaleConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.VirtualHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualRouterAutoScaleConfigurationArgs.builder
      builder.virtualRouterAutoScaleConfiguration(args(argsBuilder).build)

    /**
     * @param virtualWan The VirtualWAN to which the VirtualHub belongs.
     * @return builder
     */
    inline def virtualWan(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.virtualWan(args(argsBuilder).build)

    /**
     * @param vpnGateway The VpnGateway associated with this VirtualHub.
     * @return builder
     */
    inline def vpnGateway(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.vpnGateway(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.VirtualHubBgpConnectionArgs.Builder)
    /**
     * @param hubVirtualNetworkConnection The reference to the HubVirtualNetworkConnection resource.
     * @return builder
     */
    inline def hubVirtualNetworkConnection(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualHubBgpConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.hubVirtualNetworkConnection(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.VirtualHubIpConfigurationArgs.Builder)
    /**
     * @param publicIPAddress The reference to the public IP resource.
     * @return builder
     */
    inline def publicIPAddress(args: Endofunction[com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder]):
        com.pulumi.azurenative.network.VirtualHubIpConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.builder
      builder.publicIPAddress(args(argsBuilder).build)

    /**
     * @param subnet The reference to the subnet resource.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubnetArgs.Builder]):
        com.pulumi.azurenative.network.VirtualHubIpConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubnetArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.VirtualHubRouteTableV2Args.Builder)
    /**
     * @param routes List of all routes.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualHubRouteV2Args.Builder]*):
        com.pulumi.azurenative.network.VirtualHubRouteTableV2Args.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualHubRouteV2Args.builder
      builder.routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.VirtualNetworkApplianceArgs.Builder)
    /**
     * @param subnet The reference to the subnet resource.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubnetArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkApplianceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubnetArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.VirtualNetworkArgs.Builder)
    /**
     * @param addressSpace The AddressSpace that contains an array of IP address ranges that can be used by subnets.
     * @return builder
     */
    inline def addressSpace(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.addressSpace(args(argsBuilder).build)

    /**
     * @param bgpCommunities Bgp Communities sent over ExpressRoute with each route corresponding to a prefix in this VNET.
     * @return builder
     */
    inline def bgpCommunities(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkBgpCommunitiesArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkBgpCommunitiesArgs.builder
      builder.bgpCommunities(args(argsBuilder).build)

    /**
     * @param ddosProtectionPlan The DDoS protection plan associated with the virtual network.
     * @return builder
     */
    inline def ddosProtectionPlan(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.ddosProtectionPlan(args(argsBuilder).build)

    /**
     * @param dhcpOptions The dhcpOptions that contains an array of DNS servers available to VMs deployed in the virtual network.
     * @return builder
     */
    inline def dhcpOptions(args: Endofunction[com.pulumi.azurenative.network.inputs.DhcpOptionsArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.DhcpOptionsArgs.builder
      builder.dhcpOptions(args(argsBuilder).build)

    /**
     * @param encryption Indicates if encryption is enabled on virtual network and if VM without encryption is allowed in encrypted VNet.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkEncryptionArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkEncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the virtual network.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param ipAllocations Array of IpAllocation which reference this VNET.
     * @return builder
     */
    inline def ipAllocations(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.VirtualNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.ipAllocations(args.map(_(argsBuilder).build)*)

    /**
     * @param subnets A list of subnets in a Virtual Network.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def subnets(args: Endofunction[com.pulumi.azurenative.network.inputs.SubnetArgs.Builder]*):
        com.pulumi.azurenative.network.VirtualNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubnetArgs.builder
      builder.subnets(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetworkPeerings A list of peerings in a Virtual Network.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def virtualNetworkPeerings(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkPeeringArgs.Builder]*):
        com.pulumi.azurenative.network.VirtualNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkPeeringArgs.builder
      builder.virtualNetworkPeerings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.VirtualNetworkGatewayArgs.Builder)
    /**
     * @param autoScaleConfiguration Autoscale configuration for virutal network gateway
     * @return builder
     */
    inline def autoScaleConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayAutoScaleConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayAutoScaleConfigurationArgs.builder
      builder.autoScaleConfiguration(args(argsBuilder).build)

    /**
     * @param bgpSettings Virtual network gateway&#39;s BGP speaker settings.
     * @return builder
     */
    inline def bgpSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.BgpSettingsArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.BgpSettingsArgs.builder
      builder.bgpSettings(args(argsBuilder).build)

    /**
     * @param customRoutes The reference to the address space resource which represents the custom routes address space specified by the customer for virtual network gateway and VpnClient.
     * @return builder
     */
    inline def customRoutes(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.customRoutes(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of type local virtual network gateway.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param gatewayDefaultSite The reference to the LocalNetworkGateway resource which represents local network site having default routes. Assign Null value in case of removing existing default site setting.
     * @return builder
     */
    inline def gatewayDefaultSite(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.gatewayDefaultSite(args(argsBuilder).build)

    /**
     * @param identity The identity of the virtual network gateway, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.network.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param ipConfigurations IP configurations for virtual network gateway.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.VirtualNetworkGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayIPConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param natRules NatRules for virtual network gateway.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def natRules(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayNatRuleArgs.Builder]*):
        com.pulumi.azurenative.network.VirtualNetworkGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayNatRuleArgs.builder
      builder.natRules(args.map(_(argsBuilder).build)*)

    /**
     * @param sku The reference to the VirtualNetworkGatewaySku resource which represents the SKU selected for Virtual network gateway.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkGatewaySkuArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkGatewaySkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param virtualNetworkGatewayPolicyGroups The reference to the VirtualNetworkGatewayPolicyGroup resource which represents the available VirtualNetworkGatewayPolicyGroup for the gateway.
     * @return builder
     */
    inline def virtualNetworkGatewayPolicyGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayPolicyGroupArgs.Builder]*):
        com.pulumi.azurenative.network.VirtualNetworkGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayPolicyGroupArgs.builder
      builder.virtualNetworkGatewayPolicyGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param vpnClientConfiguration The reference to the VpnClientConfiguration resource which represents the P2S VpnClient configurations.
     * @return builder
     */
    inline def vpnClientConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnClientConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VpnClientConfigurationArgs.builder
      builder.vpnClientConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.VirtualNetworkGatewayConnectionArgs.Builder)
    /**
     * @param egressNatRules List of egress NatRules.
     * @return builder
     */
    inline def egressNatRules(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.VirtualNetworkGatewayConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.egressNatRules(args.map(_(argsBuilder).build)*)

    /**
     * @param gatewayCustomBgpIpAddresses GatewayCustomBgpIpAddresses to be used for virtual network gateway Connection.
     * @return builder
     */
    inline def gatewayCustomBgpIpAddresses(args: Endofunction[com.pulumi.azurenative.network.inputs.GatewayCustomBgpIpAddressIpConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.VirtualNetworkGatewayConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.GatewayCustomBgpIpAddressIpConfigurationArgs.builder
      builder.gatewayCustomBgpIpAddresses(args.map(_(argsBuilder).build)*)

    /**
     * @param ingressNatRules List of ingress NatRules.
     * @return builder
     */
    inline def ingressNatRules(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.VirtualNetworkGatewayConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.ingressNatRules(args.map(_(argsBuilder).build)*)

    /**
     * @param ipsecPolicies The IPSec Policies to be considered by this connection.
     * @return builder
     */
    inline def ipsecPolicies(args: Endofunction[com.pulumi.azurenative.network.inputs.IpsecPolicyArgs.Builder]*):
        com.pulumi.azurenative.network.VirtualNetworkGatewayConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IpsecPolicyArgs.builder
      builder.ipsecPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param localNetworkGateway2 The reference to local network gateway resource.
     * @return builder
     */
    inline def localNetworkGateway2(args: Endofunction[com.pulumi.azurenative.network.inputs.LocalNetworkGatewayArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkGatewayConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.LocalNetworkGatewayArgs.builder
      builder.localNetworkGateway2(args(argsBuilder).build)

    /**
     * @param peer The reference to peerings resource.
     * @return builder
     */
    inline def peer(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkGatewayConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.peer(args(argsBuilder).build)

    /**
     * @param trafficSelectorPolicies The Traffic Selector Policies to be considered by this connection.
     * @return builder
     */
    inline def trafficSelectorPolicies(args: Endofunction[com.pulumi.azurenative.network.inputs.TrafficSelectorPolicyArgs.Builder]*):
        com.pulumi.azurenative.network.VirtualNetworkGatewayConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.TrafficSelectorPolicyArgs.builder
      builder.trafficSelectorPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetworkGateway1 The reference to virtual network gateway resource.
     * @return builder
     */
    inline def virtualNetworkGateway1(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkGatewayConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.builder
      builder.virtualNetworkGateway1(args(argsBuilder).build)

    /**
     * @param virtualNetworkGateway2 The reference to virtual network gateway resource.
     * @return builder
     */
    inline def virtualNetworkGateway2(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkGatewayConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.builder
      builder.virtualNetworkGateway2(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.VirtualNetworkGatewayNatRuleArgs.Builder)
    /**
     * @param externalMappings The private IP address external mapping for NAT.
     * @return builder
     */
    inline def externalMappings(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.Builder]*):
        com.pulumi.azurenative.network.VirtualNetworkGatewayNatRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.builder
      builder.externalMappings(args.map(_(argsBuilder).build)*)

    /**
     * @param internalMappings The private IP address internal mapping for NAT.
     * @return builder
     */
    inline def internalMappings(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.Builder]*):
        com.pulumi.azurenative.network.VirtualNetworkGatewayNatRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.builder
      builder.internalMappings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.VirtualNetworkPeeringArgs.Builder)
    /**
     * @param localAddressSpace The local address space of the local virtual network that is peered.
     * @return builder
     */
    inline def localAddressSpace(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.localAddressSpace(args(argsBuilder).build)

    /**
     * @param localVirtualNetworkAddressSpace The current local address space of the local virtual network that is peered.
     * @return builder
     */
    inline def localVirtualNetworkAddressSpace(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.localVirtualNetworkAddressSpace(args(argsBuilder).build)

    /**
     * @param remoteAddressSpace The reference to the address space peered with the remote virtual network.
     * @return builder
     */
    inline def remoteAddressSpace(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.remoteAddressSpace(args(argsBuilder).build)

    /**
     * @param remoteBgpCommunities The reference to the remote virtual network&#39;s Bgp Communities.
     * @return builder
     */
    inline def remoteBgpCommunities(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkBgpCommunitiesArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkBgpCommunitiesArgs.builder
      builder.remoteBgpCommunities(args(argsBuilder).build)

    /**
     * @param remoteVirtualNetwork The reference to the remote virtual network. The remote virtual network can be in the same or different region (preview). See here to register for the preview and learn more (https://docs.microsoft.com/en-us/azure/virtual-network/virtual-network-create-peering).
     * @return builder
     */
    inline def remoteVirtualNetwork(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.remoteVirtualNetwork(args(argsBuilder).build)

    /**
     * @param remoteVirtualNetworkAddressSpace The reference to the current address space of the remote virtual network.
     * @return builder
     */
    inline def remoteVirtualNetworkAddressSpace(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.remoteVirtualNetworkAddressSpace(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.VirtualNetworkTapArgs.Builder)
    /**
     * @param destinationLoadBalancerFrontEndIPConfiguration The reference to the private IP address on the internal Load Balancer that will receive the tap.
     * @return builder
     */
    inline def destinationLoadBalancerFrontEndIPConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkTapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.builder
      builder.destinationLoadBalancerFrontEndIPConfiguration(args(argsBuilder).build)

    /**
     * @param destinationNetworkInterfaceIPConfiguration The reference to the private IP Address of the collector nic that will receive the tap.
     * @return builder
     */
    inline def destinationNetworkInterfaceIPConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.VirtualNetworkTapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.builder
      builder.destinationNetworkInterfaceIPConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.VirtualRouterArgs.Builder)
    /**
     * @param hostedGateway The Gateway on which VirtualRouter is hosted.
     * @return builder
     */
    inline def hostedGateway(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualRouterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.hostedGateway(args(argsBuilder).build)

    /**
     * @param hostedSubnet The Subnet on which VirtualRouter is hosted.
     * @return builder
     */
    inline def hostedSubnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VirtualRouterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.hostedSubnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.VpnConnectionArgs.Builder)
    /**
     * @param ipsecPolicies The IPSec Policies to be considered by this connection.
     * @return builder
     */
    inline def ipsecPolicies(args: Endofunction[com.pulumi.azurenative.network.inputs.IpsecPolicyArgs.Builder]*):
        com.pulumi.azurenative.network.VpnConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IpsecPolicyArgs.builder
      builder.ipsecPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param remoteVpnSite Id of the connected vpn site.
     * @return builder
     */
    inline def remoteVpnSite(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VpnConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.remoteVpnSite(args(argsBuilder).build)

    /**
     * @param routingConfiguration The Routing Configuration indicating the associated and propagated route tables on this connection.
     * @return builder
     */
    inline def routingConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.VpnConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.builder
      builder.routingConfiguration(args(argsBuilder).build)

    /**
     * @param trafficSelectorPolicies The Traffic Selector Policies to be considered by this connection.
     * @return builder
     */
    inline def trafficSelectorPolicies(args: Endofunction[com.pulumi.azurenative.network.inputs.TrafficSelectorPolicyArgs.Builder]*):
        com.pulumi.azurenative.network.VpnConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.TrafficSelectorPolicyArgs.builder
      builder.trafficSelectorPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param vpnLinkConnections List of all vpn site link connections to the gateway.
     * @return builder
     */
    inline def vpnLinkConnections(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnSiteLinkConnectionArgs.Builder]*):
        com.pulumi.azurenative.network.VpnConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnSiteLinkConnectionArgs.builder
      builder.vpnLinkConnections(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.VpnGatewayArgs.Builder)
    /**
     * @param bgpSettings Local network gateway&#39;s BGP speaker settings.
     * @return builder
     */
    inline def bgpSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.BgpSettingsArgs.Builder]):
        com.pulumi.azurenative.network.VpnGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.BgpSettingsArgs.builder
      builder.bgpSettings(args(argsBuilder).build)

    /**
     * @param connections List of all vpn connections to the gateway.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def connections(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnConnectionArgs.Builder]*):
        com.pulumi.azurenative.network.VpnGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnConnectionArgs.builder
      builder.connections(args.map(_(argsBuilder).build)*)

    /**
     * @param natRules List of all the nat Rules associated with the gateway.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def natRules(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnGatewayNatRuleArgs.Builder]*):
        com.pulumi.azurenative.network.VpnGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnGatewayNatRuleArgs.builder
      builder.natRules(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualHub The VirtualHub to which the gateway belongs.
     * @return builder
     */
    inline def virtualHub(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VpnGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.virtualHub(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.VpnServerConfigurationArgs.Builder)
    /**
     * @param properties Properties of the P2SVpnServer configuration.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnServerConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.VpnServerConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VpnServerConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.VpnSiteArgs.Builder)
    /**
     * @param addressSpace The AddressSpace that contains an array of IP address ranges.
     * @return builder
     */
    inline def addressSpace(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.VpnSiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.addressSpace(args(argsBuilder).build)

    /**
     * @param bgpProperties The set of bgp properties.
     * @return builder
     */
    inline def bgpProperties(args: Endofunction[com.pulumi.azurenative.network.inputs.BgpSettingsArgs.Builder]):
        com.pulumi.azurenative.network.VpnSiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.BgpSettingsArgs.builder
      builder.bgpProperties(args(argsBuilder).build)

    /**
     * @param deviceProperties The device properties.
     * @return builder
     */
    inline def deviceProperties(args: Endofunction[com.pulumi.azurenative.network.inputs.DevicePropertiesArgs.Builder]):
        com.pulumi.azurenative.network.VpnSiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.DevicePropertiesArgs.builder
      builder.deviceProperties(args(argsBuilder).build)

    /**
     * @param o365Policy Office365 Policy.
     * @return builder
     */
    inline def o365Policy(args: Endofunction[com.pulumi.azurenative.network.inputs.O365PolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.VpnSiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.O365PolicyPropertiesArgs.builder
      builder.o365Policy(args(argsBuilder).build)

    /**
     * @param virtualWan The VirtualWAN to which the vpnSite belongs.
     * @return builder
     */
    inline def virtualWan(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.VpnSiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.virtualWan(args(argsBuilder).build)

    /**
     * @param vpnSiteLinks List of all vpn site links.
     * @return builder
     */
    inline def vpnSiteLinks(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnSiteLinkArgs.Builder]*):
        com.pulumi.azurenative.network.VpnSiteArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnSiteLinkArgs.builder
      builder.vpnSiteLinks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.WebApplicationFirewallPolicyArgs.Builder)
    /**
     * @param customRules The custom rules inside the policy.
     * @return builder
     */
    inline def customRules(args: Endofunction[com.pulumi.azurenative.network.inputs.WebApplicationFirewallCustomRuleArgs.Builder]*):
        com.pulumi.azurenative.network.WebApplicationFirewallPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.WebApplicationFirewallCustomRuleArgs.builder
      builder.customRules(args.map(_(argsBuilder).build)*)

    /**
     * @param managedRules Describes the managedRules structure.
     * @return builder
     */
    inline def managedRules(args: Endofunction[com.pulumi.azurenative.network.inputs.ManagedRulesDefinitionArgs.Builder]):
        com.pulumi.azurenative.network.WebApplicationFirewallPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ManagedRulesDefinitionArgs.builder
      builder.managedRules(args(argsBuilder).build)

    /**
     * @param policySettings The PolicySettings for policy.
     * @return builder
     */
    inline def policySettings(args: Endofunction[com.pulumi.azurenative.network.inputs.PolicySettingsArgs.Builder]):
        com.pulumi.azurenative.network.WebApplicationFirewallPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PolicySettingsArgs.builder
      builder.policySettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ActionArgs.Builder)
    /**
     * @param parameters List of parameters relevant to the action.For instance if type is drop then parameters has list of prefixes to be dropped.If type is add, parameters would have list of ASN numbers to be added
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.network.inputs.ParameterArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ActionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder)
    /**
     * @param ipamPoolPrefixAllocations A list of IPAM Pools allocating IP address prefixes.
     * @return builder
     */
    inline def ipamPoolPrefixAllocations(args: Endofunction[com.pulumi.azurenative.network.inputs.IpamPoolPrefixAllocationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IpamPoolPrefixAllocationArgs.builder
      builder.ipamPoolPrefixAllocations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendAddressPoolArgs.Builder)
    /**
     * @param backendAddresses Backend addresses.
     * @return builder
     */
    inline def backendAddresses(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendAddressArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendAddressPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendAddressArgs.builder
      builder.backendAddresses(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendHttpSettingsArgs.Builder)
    /**
     * @param authenticationCertificates Array of references to application gateway authentication certificates.
     * @return builder
     */
    inline def authenticationCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendHttpSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.authenticationCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param connectionDraining Connection draining of the backend http settings resource.
     * @return builder
     */
    inline def connectionDraining(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayConnectionDrainingArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendHttpSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayConnectionDrainingArgs.builder
      builder.connectionDraining(args(argsBuilder).build)

    /**
     * @param probe Probe resource of an application gateway.
     * @return builder
     */
    inline def probe(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendHttpSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.probe(args(argsBuilder).build)

    /**
     * @param trustedRootCertificates Array of references to application gateway trusted root certificates.
     * @return builder
     */
    inline def trustedRootCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendHttpSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.trustedRootCertificates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendSettingsArgs.Builder)
    /**
     * @param probe Probe resource of an application gateway.
     * @return builder
     */
    inline def probe(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.probe(args(argsBuilder).build)

    /**
     * @param trustedRootCertificates Array of references to application gateway trusted root certificates.
     * @return builder
     */
    inline def trustedRootCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.trustedRootCertificates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayFrontendIPConfigurationArgs.Builder)
    /**
     * @param privateLinkConfiguration Reference to the application gateway private link configuration.
     * @return builder
     */
    inline def privateLinkConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayFrontendIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.privateLinkConfiguration(args(argsBuilder).build)

    /**
     * @param publicIPAddress Reference to the PublicIP resource.
     * @return builder
     */
    inline def publicIPAddress(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayFrontendIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.publicIPAddress(args(argsBuilder).build)

    /**
     * @param subnet Reference to the subnet resource.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayFrontendIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayHeaderConfigurationArgs.Builder)
    /**
     * @param headerValueMatcher An optional field under &#34;Rewrite Action&#34;. It lets you capture and modify the value(s) of a specific header when multiple headers with the same name exist. Currently supported for Set-Cookie Response header only. For more details, visit https://aka.ms/appgwheadercrud
     * @return builder
     */
    inline def headerValueMatcher(args: Endofunction[com.pulumi.azurenative.network.inputs.HeaderValueMatcherArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayHeaderConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.HeaderValueMatcherArgs.builder
      builder.headerValueMatcher(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayHttpListenerArgs.Builder)
    /**
     * @param customErrorConfigurations Custom error configurations of the HTTP listener.
     * @return builder
     */
    inline def customErrorConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayCustomErrorArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayHttpListenerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayCustomErrorArgs.builder
      builder.customErrorConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param firewallPolicy Reference to the FirewallPolicy resource.
     * @return builder
     */
    inline def firewallPolicy(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayHttpListenerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.firewallPolicy(args(argsBuilder).build)

    /**
     * @param frontendIPConfiguration Frontend IP configuration resource of an application gateway.
     * @return builder
     */
    inline def frontendIPConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayHttpListenerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.frontendIPConfiguration(args(argsBuilder).build)

    /**
     * @param frontendPort Frontend port resource of an application gateway.
     * @return builder
     */
    inline def frontendPort(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayHttpListenerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.frontendPort(args(argsBuilder).build)

    /**
     * @param sslCertificate SSL certificate resource of an application gateway.
     * @return builder
     */
    inline def sslCertificate(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayHttpListenerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.sslCertificate(args(argsBuilder).build)

    /**
     * @param sslProfile SSL profile resource of the application gateway.
     * @return builder
     */
    inline def sslProfile(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayHttpListenerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.sslProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayIPConfigurationArgs.Builder)
    /**
     * @param subnet Reference to the subnet resource. A subnet from where application gateway gets its private address.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayListenerArgs.Builder)
    /**
     * @param frontendIPConfiguration Frontend IP configuration resource of an application gateway.
     * @return builder
     */
    inline def frontendIPConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayListenerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.frontendIPConfiguration(args(argsBuilder).build)

    /**
     * @param frontendPort Frontend port resource of an application gateway.
     * @return builder
     */
    inline def frontendPort(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayListenerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.frontendPort(args(argsBuilder).build)

    /**
     * @param sslCertificate SSL certificate resource of an application gateway.
     * @return builder
     */
    inline def sslCertificate(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayListenerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.sslCertificate(args(argsBuilder).build)

    /**
     * @param sslProfile SSL profile resource of the application gateway.
     * @return builder
     */
    inline def sslProfile(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayListenerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.sslProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayLoadDistributionPolicyArgs.Builder)
    /**
     * @param loadDistributionTargets Load Distribution Targets resource of an application gateway.
     * @return builder
     */
    inline def loadDistributionTargets(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayLoadDistributionTargetArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayLoadDistributionPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayLoadDistributionTargetArgs.builder
      builder.loadDistributionTargets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayLoadDistributionTargetArgs.Builder)
    /**
     * @param backendAddressPool Backend address pool resource of the application gateway.
     * @return builder
     */
    inline def backendAddressPool(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayLoadDistributionTargetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.backendAddressPool(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayPathRuleArgs.Builder)
    /**
     * @param backendAddressPool Backend address pool resource of URL path map path rule.
     * @return builder
     */
    inline def backendAddressPool(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayPathRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.backendAddressPool(args(argsBuilder).build)

    /**
     * @param backendHttpSettings Backend http settings resource of URL path map path rule.
     * @return builder
     */
    inline def backendHttpSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayPathRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.backendHttpSettings(args(argsBuilder).build)

    /**
     * @param firewallPolicy Reference to the FirewallPolicy resource.
     * @return builder
     */
    inline def firewallPolicy(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayPathRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.firewallPolicy(args(argsBuilder).build)

    /**
     * @param loadDistributionPolicy Load Distribution Policy resource of URL path map path rule.
     * @return builder
     */
    inline def loadDistributionPolicy(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayPathRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.loadDistributionPolicy(args(argsBuilder).build)

    /**
     * @param redirectConfiguration Redirect configuration resource of URL path map path rule.
     * @return builder
     */
    inline def redirectConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayPathRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.redirectConfiguration(args(argsBuilder).build)

    /**
     * @param rewriteRuleSet Rewrite rule set resource of URL path map path rule.
     * @return builder
     */
    inline def rewriteRuleSet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayPathRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.rewriteRuleSet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayPrivateLinkConfigurationArgs.Builder)
    /**
     * @param ipConfigurations An array of application gateway private link ip configurations.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayPrivateLinkIpConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayPrivateLinkConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayPrivateLinkIpConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayPrivateLinkIpConfigurationArgs.Builder)
    /**
     * @param subnet Reference to the subnet resource.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayPrivateLinkIpConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayProbeArgs.Builder)
    /**
     * @param match Criterion for classifying a healthy probe response.
     * @return builder
     */
    inline def `match`(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayProbeHealthResponseMatchArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayProbeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayProbeHealthResponseMatchArgs.builder
      builder.`match`(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayRedirectConfigurationArgs.Builder)
    /**
     * @param pathRules Path rules specifying redirect configuration.
     * @return builder
     */
    inline def pathRules(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRedirectConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.pathRules(args.map(_(argsBuilder).build)*)

    /**
     * @param requestRoutingRules Request routing specifying redirect configuration.
     * @return builder
     */
    inline def requestRoutingRules(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRedirectConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.requestRoutingRules(args.map(_(argsBuilder).build)*)

    /**
     * @param targetListener Reference to a listener to redirect the request to.
     * @return builder
     */
    inline def targetListener(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRedirectConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.targetListener(args(argsBuilder).build)

    /**
     * @param urlPathMaps Url path maps specifying default redirect configuration.
     * @return builder
     */
    inline def urlPathMaps(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRedirectConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.urlPathMaps(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayRequestRoutingRuleArgs.Builder)
    /**
     * @param backendAddressPool Backend address pool resource of the application gateway.
     * @return builder
     */
    inline def backendAddressPool(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRequestRoutingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.backendAddressPool(args(argsBuilder).build)

    /**
     * @param backendHttpSettings Backend http settings resource of the application gateway.
     * @return builder
     */
    inline def backendHttpSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRequestRoutingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.backendHttpSettings(args(argsBuilder).build)

    /**
     * @param httpListener Http listener resource of the application gateway.
     * @return builder
     */
    inline def httpListener(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRequestRoutingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.httpListener(args(argsBuilder).build)

    /**
     * @param loadDistributionPolicy Load Distribution Policy resource of the application gateway.
     * @return builder
     */
    inline def loadDistributionPolicy(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRequestRoutingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.loadDistributionPolicy(args(argsBuilder).build)

    /**
     * @param redirectConfiguration Redirect configuration resource of the application gateway.
     * @return builder
     */
    inline def redirectConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRequestRoutingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.redirectConfiguration(args(argsBuilder).build)

    /**
     * @param rewriteRuleSet Rewrite Rule Set resource in Basic rule of the application gateway.
     * @return builder
     */
    inline def rewriteRuleSet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRequestRoutingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.rewriteRuleSet(args(argsBuilder).build)

    /**
     * @param urlPathMap URL path map resource of the application gateway.
     * @return builder
     */
    inline def urlPathMap(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRequestRoutingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.urlPathMap(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleActionSetArgs.Builder)
    /**
     * @param requestHeaderConfigurations Request Header Actions in the Action Set.
     * @return builder
     */
    inline def requestHeaderConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayHeaderConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleActionSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayHeaderConfigurationArgs.builder
      builder.requestHeaderConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param responseHeaderConfigurations Response Header Actions in the Action Set.
     * @return builder
     */
    inline def responseHeaderConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayHeaderConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleActionSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayHeaderConfigurationArgs.builder
      builder.responseHeaderConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param urlConfiguration Url Configuration Action in the Action Set.
     * @return builder
     */
    inline def urlConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayUrlConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleActionSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayUrlConfigurationArgs.builder
      builder.urlConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleArgs.Builder)
    /**
     * @param actionSet Set of actions to be done as part of the rewrite Rule.
     * @return builder
     */
    inline def actionSet(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleActionSetArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleActionSetArgs.builder
      builder.actionSet(args(argsBuilder).build)

    /**
     * @param conditions Conditions based on which the action set execution will be evaluated.
     * @return builder
     */
    inline def conditions(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleConditionArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleConditionArgs.builder
      builder.conditions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleSetArgs.Builder)
    /**
     * @param rewriteRules Rewrite rules in the rewrite rule set.
     * @return builder
     */
    inline def rewriteRules(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayRewriteRuleArgs.builder
      builder.rewriteRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayRoutingRuleArgs.Builder)
    /**
     * @param backendAddressPool Backend address pool resource of the application gateway.
     * @return builder
     */
    inline def backendAddressPool(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRoutingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.backendAddressPool(args(argsBuilder).build)

    /**
     * @param backendSettings Backend settings resource of the application gateway.
     * @return builder
     */
    inline def backendSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRoutingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.backendSettings(args(argsBuilder).build)

    /**
     * @param listener Listener resource of the application gateway.
     * @return builder
     */
    inline def listener(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayRoutingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.listener(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewaySslProfileArgs.Builder)
    /**
     * @param clientAuthConfiguration Client authentication configuration of the application gateway resource.
     * @return builder
     */
    inline def clientAuthConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayClientAuthConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewaySslProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayClientAuthConfigurationArgs.builder
      builder.clientAuthConfiguration(args(argsBuilder).build)

    /**
     * @param sslPolicy SSL policy of the application gateway resource.
     * @return builder
     */
    inline def sslPolicy(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewaySslPolicyArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewaySslProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewaySslPolicyArgs.builder
      builder.sslPolicy(args(argsBuilder).build)

    /**
     * @param trustedClientCertificates Array of references to application gateway trusted client certificates.
     * @return builder
     */
    inline def trustedClientCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewaySslProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.trustedClientCertificates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayUrlPathMapArgs.Builder)
    /**
     * @param defaultBackendAddressPool Default backend address pool resource of URL path map.
     * @return builder
     */
    inline def defaultBackendAddressPool(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayUrlPathMapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.defaultBackendAddressPool(args(argsBuilder).build)

    /**
     * @param defaultBackendHttpSettings Default backend http settings resource of URL path map.
     * @return builder
     */
    inline def defaultBackendHttpSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayUrlPathMapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.defaultBackendHttpSettings(args(argsBuilder).build)

    /**
     * @param defaultLoadDistributionPolicy Default Load Distribution Policy resource of URL path map.
     * @return builder
     */
    inline def defaultLoadDistributionPolicy(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayUrlPathMapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.defaultLoadDistributionPolicy(args(argsBuilder).build)

    /**
     * @param defaultRedirectConfiguration Default redirect configuration resource of URL path map.
     * @return builder
     */
    inline def defaultRedirectConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayUrlPathMapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.defaultRedirectConfiguration(args(argsBuilder).build)

    /**
     * @param defaultRewriteRuleSet Default Rewrite rule set resource of URL path map.
     * @return builder
     */
    inline def defaultRewriteRuleSet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayUrlPathMapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.defaultRewriteRuleSet(args(argsBuilder).build)

    /**
     * @param pathRules Path rule of URL path map resource.
     * @return builder
     */
    inline def pathRules(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayPathRuleArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayUrlPathMapArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayPathRuleArgs.builder
      builder.pathRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationGatewayWebApplicationFirewallConfigurationArgs.Builder)
    /**
     * @param disabledRuleGroups The disabled rule groups.
     * @return builder
     */
    inline def disabledRuleGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayFirewallDisabledRuleGroupArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayWebApplicationFirewallConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayFirewallDisabledRuleGroupArgs.builder
      builder.disabledRuleGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param exclusions The exclusion list.
     * @return builder
     */
    inline def exclusions(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayFirewallExclusionArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationGatewayWebApplicationFirewallConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayFirewallExclusionArgs.builder
      builder.exclusions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationRuleArgs.Builder)
    /**
     * @param httpHeadersToInsert List of HTTP/S headers to insert.
     * @return builder
     */
    inline def httpHeadersToInsert(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyHttpHeaderToInsertArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyHttpHeaderToInsertArgs.builder
      builder.httpHeadersToInsert(args.map(_(argsBuilder).build)*)

    /**
     * @param protocols Array of Application Protocols.
     * @return builder
     */
    inline def protocols(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyRuleApplicationProtocolArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyRuleApplicationProtocolArgs.builder
      builder.protocols(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ApplicationRuleConditionArgs.Builder)
    /**
     * @param protocols Array of Application Protocols.
     * @return builder
     */
    inline def protocols(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyRuleConditionApplicationProtocolArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ApplicationRuleConditionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyRuleConditionApplicationProtocolArgs.builder
      builder.protocols(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.AzureFirewallApplicationRuleArgs.Builder)
    /**
     * @param protocols Array of ApplicationRuleProtocols.
     * @return builder
     */
    inline def protocols(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallApplicationRuleProtocolArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.AzureFirewallApplicationRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallApplicationRuleProtocolArgs.builder
      builder.protocols(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.AzureFirewallApplicationRuleCollectionArgs.Builder)
    /**
     * @param action The action type of a rule collection.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallRCActionArgs.Builder]):
        com.pulumi.azurenative.network.inputs.AzureFirewallApplicationRuleCollectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallRCActionArgs.builder
      builder.action(args(argsBuilder).build)

    /**
     * @param rules Collection of rules used by a application rule collection.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallApplicationRuleArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.AzureFirewallApplicationRuleCollectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallApplicationRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.AzureFirewallIPConfigurationArgs.Builder)
    /**
     * @param publicIPAddress Reference to the PublicIP resource. This field is a mandatory input if subnet is not null.
     * @return builder
     */
    inline def publicIPAddress(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.AzureFirewallIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.publicIPAddress(args(argsBuilder).build)

    /**
     * @param subnet Reference to the subnet resource. This resource must be named &#39;AzureFirewallSubnet&#39; or &#39;AzureFirewallManagementSubnet&#39;.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.AzureFirewallIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.AzureFirewallNatRuleCollectionArgs.Builder)
    /**
     * @param action The action type of a NAT rule collection.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallNatRCActionArgs.Builder]):
        com.pulumi.azurenative.network.inputs.AzureFirewallNatRuleCollectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallNatRCActionArgs.builder
      builder.action(args(argsBuilder).build)

    /**
     * @param rules Collection of rules used by a NAT rule collection.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallNatRuleArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.AzureFirewallNatRuleCollectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallNatRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.AzureFirewallNetworkRuleCollectionArgs.Builder)
    /**
     * @param action The action type of a rule collection.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallRCActionArgs.Builder]):
        com.pulumi.azurenative.network.inputs.AzureFirewallNetworkRuleCollectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallRCActionArgs.builder
      builder.action(args(argsBuilder).build)

    /**
     * @param rules Collection of rules used by a network rule collection.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallNetworkRuleArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.AzureFirewallNetworkRuleCollectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallNetworkRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.BackendAddressPoolArgs.Builder)
    /**
     * @param loadBalancerBackendAddresses An array of backend addresses.
     * @return builder
     */
    inline def loadBalancerBackendAddresses(args: Endofunction[com.pulumi.azurenative.network.inputs.LoadBalancerBackendAddressArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.BackendAddressPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.LoadBalancerBackendAddressArgs.builder
      builder.loadBalancerBackendAddresses(args.map(_(argsBuilder).build)*)

    /**
     * @param tunnelInterfaces An array of gateway load balancer tunnel interfaces.
     * @return builder
     */
    inline def tunnelInterfaces(args: Endofunction[com.pulumi.azurenative.network.inputs.GatewayLoadBalancerTunnelInterfaceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.BackendAddressPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.GatewayLoadBalancerTunnelInterfaceArgs.builder
      builder.tunnelInterfaces(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetwork A reference to a virtual network.
     * @return builder
     */
    inline def virtualNetwork(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.BackendAddressPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.virtualNetwork(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.BastionHostIPConfigurationArgs.Builder)
    /**
     * @param publicIPAddress Reference of the PublicIP resource. Null for private only bastion
     * @return builder
     */
    inline def publicIPAddress(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.BastionHostIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.publicIPAddress(args(argsBuilder).build)

    /**
     * @param subnet Reference of the subnet resource.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.BastionHostIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.BastionHostPropertiesFormatNetworkAclsArgs.Builder)
    /**
     * @param ipRules Sets the IP ACL rules for Developer Bastion Host.
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.network.inputs.IPRuleArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.BastionHostPropertiesFormatNetworkAclsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IPRuleArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.BastionShareableLink.Builder)
    /**
     * @param vm Reference of the virtual machine resource.
     * @return builder
     */
    inline def vm(args: Endofunction[com.pulumi.azurenative.network.inputs.VM.Builder]):
        com.pulumi.azurenative.network.inputs.BastionShareableLink.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VM.builder
      builder.vm(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.BastionShareableLinkArgs.Builder)
    /**
     * @param vm Reference of the virtual machine resource.
     * @return builder
     */
    inline def vm(args: Endofunction[com.pulumi.azurenative.network.inputs.VMArgs.Builder]):
        com.pulumi.azurenative.network.inputs.BastionShareableLinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VMArgs.builder
      builder.vm(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.BgpSettingsArgs.Builder)
    /**
     * @param bgpPeeringAddresses BGP peering address with IP configuration ID for virtual network gateway.
     * @return builder
     */
    inline def bgpPeeringAddresses(args: Endofunction[com.pulumi.azurenative.network.inputs.IPConfigurationBgpPeeringAddressArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.BgpSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IPConfigurationBgpPeeringAddressArgs.builder
      builder.bgpPeeringAddresses(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointArgs.Builder)
    /**
     * @param filter Filter field is getting deprecated and should not be used. Instead use Include/Exclude scope fields for it.
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointFilterArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointFilterArgs.builder
      builder.filter(args(argsBuilder).build)

    /**
     * @param locationDetails Location details is optional and only being used for &#39;AzureArcNetwork&#39; type endpoints, which contains region details.
     * @return builder
     */
    inline def locationDetails(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointLocationDetailsArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointLocationDetailsArgs.builder
      builder.locationDetails(args(argsBuilder).build)

    /**
     * @param scope Endpoint scope defines which target resource to monitor in case of compound resource endpoints like VMSS, AzureSubnet, AzureVNet, MMAWorkspaceNetwork, AzureArcNetwork.
     * @return builder
     */
    inline def scope(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointScopeArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointScopeArgs.builder
      builder.scope(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointFilterArgs.Builder)
    /**
     * @param items List of items in the filter.
     * @return builder
     */
    inline def items(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointFilterItemArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointFilterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointFilterItemArgs.builder
      builder.items(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointScopeArgs.Builder)
    /**
     * @param exclude List of items which needs to be excluded from the endpoint scope.
     * @return builder
     */
    inline def exclude(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointScopeItemArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointScopeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointScopeItemArgs.builder
      builder.exclude(args.map(_(argsBuilder).build)*)

    /**
     * @param include List of items which needs to be included to the endpoint scope.
     * @return builder
     */
    inline def include(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointScopeItemArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointScopeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorEndpointScopeItemArgs.builder
      builder.include(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ConnectionMonitorHttpConfigurationArgs.Builder)
    /**
     * @param requestHeaders The HTTP headers to transmit with the request.
     * @return builder
     */
    inline def requestHeaders(args: Endofunction[com.pulumi.azurenative.network.inputs.HTTPHeaderArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ConnectionMonitorHttpConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.HTTPHeaderArgs.builder
      builder.requestHeaders(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ConnectionMonitorOutputArgs.Builder)
    /**
     * @param workspaceSettings Describes the settings for producing output into a log analytics workspace.
     * @return builder
     */
    inline def workspaceSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorWorkspaceSettingsArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ConnectionMonitorOutputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorWorkspaceSettingsArgs.builder
      builder.workspaceSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ConnectionMonitorTestConfigurationArgs.Builder)
    /**
     * @param httpConfiguration The parameters used to perform test evaluation over HTTP.
     * @return builder
     */
    inline def httpConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorHttpConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ConnectionMonitorTestConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorHttpConfigurationArgs.builder
      builder.httpConfiguration(args(argsBuilder).build)

    /**
     * @param icmpConfiguration The parameters used to perform test evaluation over ICMP.
     * @return builder
     */
    inline def icmpConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorIcmpConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ConnectionMonitorTestConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorIcmpConfigurationArgs.builder
      builder.icmpConfiguration(args(argsBuilder).build)

    /**
     * @param successThreshold The threshold for declaring a test successful.
     * @return builder
     */
    inline def successThreshold(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorSuccessThresholdArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ConnectionMonitorTestConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorSuccessThresholdArgs.builder
      builder.successThreshold(args(argsBuilder).build)

    /**
     * @param tcpConfiguration The parameters used to perform test evaluation over TCP.
     * @return builder
     */
    inline def tcpConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.ConnectionMonitorTcpConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ConnectionMonitorTestConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ConnectionMonitorTcpConfigurationArgs.builder
      builder.tcpConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ConnectionPolicyPropertiesArgs.Builder)
    /**
     * @param routingConfiguration The Routing Configuration indicating the associated and propagated route tables on this connection.
     * @return builder
     */
    inline def routingConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ConnectionPolicyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.builder
      builder.routingConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ContainerNetworkInterfaceConfigurationArgs.Builder)
    /**
     * @param containerNetworkInterfaces A list of container network interfaces created from this container network interface configuration.
     * @return builder
     */
    inline def containerNetworkInterfaces(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ContainerNetworkInterfaceConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.containerNetworkInterfaces(args.map(_(argsBuilder).build)*)

    /**
     * @param ipConfigurations A list of ip configurations of the container network interface configuration.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.IPConfigurationProfileArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ContainerNetworkInterfaceConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IPConfigurationProfileArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.DdosSettingsArgs.Builder)
    /**
     * @param ddosProtectionPlan The DDoS protection plan associated with the public IP. Can only be set if ProtectionMode is Enabled
     * @return builder
     */
    inline def ddosProtectionPlan(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.DdosSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.ddosProtectionPlan(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ExceptionEntryArgs.Builder)
    /**
     * @param exceptionManagedRuleSets The managed rule sets that are associated with the exception.
     * @return builder
     */
    inline def exceptionManagedRuleSets(args: Endofunction[com.pulumi.azurenative.network.inputs.ExclusionManagedRuleSetArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ExceptionEntryArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ExclusionManagedRuleSetArgs.builder
      builder.exceptionManagedRuleSets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ExclusionManagedRuleGroupArgs.Builder)
    /**
     * @param rules List of rules that will be excluded. If none specified, all rules in the group will be excluded.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.network.inputs.ExclusionManagedRuleArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ExclusionManagedRuleGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ExclusionManagedRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ExclusionManagedRuleSetArgs.Builder)
    /**
     * @param ruleGroups Defines the rule groups to apply to the rule set.
     * @return builder
     */
    inline def ruleGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.ExclusionManagedRuleGroupArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ExclusionManagedRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ExclusionManagedRuleGroupArgs.builder
      builder.ruleGroups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ExpressRouteCircuitConnectionArgs.Builder)
    /**
     * @param expressRouteCircuitPeering Reference to Express Route Circuit Private Peering Resource of the circuit initiating connection.
     * @return builder
     */
    inline def expressRouteCircuitPeering(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ExpressRouteCircuitConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.expressRouteCircuitPeering(args(argsBuilder).build)

    /**
     * @param ipv6CircuitConnectionConfig IPv6 Address PrefixProperties of the express route circuit connection.
     * @return builder
     */
    inline def ipv6CircuitConnectionConfig(args: Endofunction[com.pulumi.azurenative.network.inputs.Ipv6CircuitConnectionConfigArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ExpressRouteCircuitConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.Ipv6CircuitConnectionConfigArgs.builder
      builder.ipv6CircuitConnectionConfig(args(argsBuilder).build)

    /**
     * @param peerExpressRouteCircuitPeering Reference to Express Route Circuit Private Peering Resource of the peered circuit.
     * @return builder
     */
    inline def peerExpressRouteCircuitPeering(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ExpressRouteCircuitConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.peerExpressRouteCircuitPeering(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringArgs.Builder)
    /**
     * @param connections The list of circuit connections associated with Azure Private Peering for this circuit.
     * @return builder
     */
    inline def connections(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteCircuitConnectionArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteCircuitConnectionArgs.builder
      builder.connections(args.map(_(argsBuilder).build)*)

    /**
     * @param ipv6PeeringConfig The IPv6 peering configuration.
     * @return builder
     */
    inline def ipv6PeeringConfig(args: Endofunction[com.pulumi.azurenative.network.inputs.Ipv6ExpressRouteCircuitPeeringConfigArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.Ipv6ExpressRouteCircuitPeeringConfigArgs.builder
      builder.ipv6PeeringConfig(args(argsBuilder).build)

    /**
     * @param microsoftPeeringConfig The Microsoft peering configuration.
     * @return builder
     */
    inline def microsoftPeeringConfig(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringConfigArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringConfigArgs.builder
      builder.microsoftPeeringConfig(args(argsBuilder).build)

    /**
     * @param routeFilter The reference to the RouteFilter resource.
     * @return builder
     */
    inline def routeFilter(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.routeFilter(args(argsBuilder).build)

    /**
     * @param stats The peering stats of express route circuit.
     * @return builder
     */
    inline def stats(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteCircuitStatsArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteCircuitStatsArgs.builder
      builder.stats(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ExpressRouteConnectionArgs.Builder)
    /**
     * @param expressRouteCircuitPeering The ExpressRoute circuit peering.
     * @return builder
     */
    inline def expressRouteCircuitPeering(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringIdArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ExpressRouteConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringIdArgs.builder
      builder.expressRouteCircuitPeering(args(argsBuilder).build)

    /**
     * @param routingConfiguration The Routing Configuration indicating the associated and propagated route tables on this connection.
     * @return builder
     */
    inline def routingConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ExpressRouteConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.builder
      builder.routingConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ExpressRouteGatewayPropertiesAutoScaleConfigurationArgs.Builder)
    /**
     * @param bounds Minimum and maximum number of scale units to deploy.
     * @return builder
     */
    inline def bounds(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteGatewayPropertiesBoundsArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ExpressRouteGatewayPropertiesAutoScaleConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteGatewayPropertiesBoundsArgs.builder
      builder.bounds(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ExpressRouteLinkArgs.Builder)
    /**
     * @param macSecConfig MacSec configuration.
     * @return builder
     */
    inline def macSecConfig(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteLinkMacSecConfigArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ExpressRouteLinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteLinkMacSecConfigArgs.builder
      builder.macSecConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.FirewallPolicyFilterRuleArgs.Builder)
    /**
     * @param action The action type of a Filter rule.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyFilterRuleActionArgs.Builder]):
        com.pulumi.azurenative.network.inputs.FirewallPolicyFilterRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyFilterRuleActionArgs.builder
      builder.action(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.FirewallPolicyFilterRuleCollectionArgs.Builder)
    /**
     * @param action The action type of a Filter rule collection.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyFilterRuleCollectionActionArgs.Builder]):
        com.pulumi.azurenative.network.inputs.FirewallPolicyFilterRuleCollectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyFilterRuleCollectionActionArgs.builder
      builder.action(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.FirewallPolicyInsightsArgs.Builder)
    /**
     * @param logAnalyticsResources Workspaces needed to configure the Firewall Policy Insights.
     * @return builder
     */
    inline def logAnalyticsResources(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyLogAnalyticsResourcesArgs.Builder]):
        com.pulumi.azurenative.network.inputs.FirewallPolicyInsightsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyLogAnalyticsResourcesArgs.builder
      builder.logAnalyticsResources(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionArgs.Builder)
    /**
     * @param configuration Intrusion detection configuration properties.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionConfigurationArgs.Builder)
    /**
     * @param bypassTrafficSettings List of rules for traffic to bypass.
     * @return builder
     */
    inline def bypassTrafficSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionBypassTrafficSpecificationsArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionBypassTrafficSpecificationsArgs.builder
      builder.bypassTrafficSettings(args.map(_(argsBuilder).build)*)

    /**
     * @param signatureOverrides List of specific signatures states.
     * @return builder
     */
    inline def signatureOverrides(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionSignatureSpecificationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyIntrusionDetectionSignatureSpecificationArgs.builder
      builder.signatureOverrides(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.FirewallPolicyLogAnalyticsResourcesArgs.Builder)
    /**
     * @param defaultWorkspaceId The default workspace Id for Firewall Policy Insights.
     * @return builder
     */
    inline def defaultWorkspaceId(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.FirewallPolicyLogAnalyticsResourcesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.defaultWorkspaceId(args(argsBuilder).build)

    /**
     * @param workspaces List of workspaces for Firewall Policy Insights.
     * @return builder
     */
    inline def workspaces(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyLogAnalyticsWorkspaceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.FirewallPolicyLogAnalyticsResourcesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyLogAnalyticsWorkspaceArgs.builder
      builder.workspaces(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.FirewallPolicyLogAnalyticsWorkspaceArgs.Builder)
    /**
     * @param workspaceId The workspace Id for Firewall Policy Insights.
     * @return builder
     */
    inline def workspaceId(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.FirewallPolicyLogAnalyticsWorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.workspaceId(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.FirewallPolicyNatRuleArgs.Builder)
    /**
     * @param action The action type of a Nat rule.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyNatRuleActionArgs.Builder]):
        com.pulumi.azurenative.network.inputs.FirewallPolicyNatRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyNatRuleActionArgs.builder
      builder.action(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.FirewallPolicyNatRuleCollectionArgs.Builder)
    /**
     * @param action The action type of a Nat rule collection.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyNatRuleCollectionActionArgs.Builder]):
        com.pulumi.azurenative.network.inputs.FirewallPolicyNatRuleCollectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyNatRuleCollectionActionArgs.builder
      builder.action(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.FirewallPolicyTransportSecurityArgs.Builder)
    /**
     * @param certificateAuthority The CA used for intermediate CA generation.
     * @return builder
     */
    inline def certificateAuthority(args: Endofunction[com.pulumi.azurenative.network.inputs.FirewallPolicyCertificateAuthorityArgs.Builder]):
        com.pulumi.azurenative.network.inputs.FirewallPolicyTransportSecurityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FirewallPolicyCertificateAuthorityArgs.builder
      builder.certificateAuthority(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.Builder)
    /**
     * @param gatewayLoadBalancer The reference to gateway load balancer frontend IP.
     * @return builder
     */
    inline def gatewayLoadBalancer(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.gatewayLoadBalancer(args(argsBuilder).build)

    /**
     * @param publicIPAddress The reference to the Public IP resource.
     * @return builder
     */
    inline def publicIPAddress(args: Endofunction[com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder]):
        com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.builder
      builder.publicIPAddress(args(argsBuilder).build)

    /**
     * @param publicIPPrefix The reference to the Public IP Prefix resource.
     * @return builder
     */
    inline def publicIPPrefix(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.publicIPPrefix(args(argsBuilder).build)

    /**
     * @param subnet The reference to the subnet resource.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubnetArgs.Builder]):
        com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubnetArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.GetApplicationGatewayBackendHealthOnDemandArgs.Builder)
    /**
     * @param backendAddressPool Reference to backend pool of application gateway to which probe request will be sent.
     * @return builder
     */
    inline def backendAddressPool(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.GetApplicationGatewayBackendHealthOnDemandArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.backendAddressPool(args(argsBuilder).build)

    /**
     * @param backendHttpSettings Reference to backend http setting of application gateway to be used for test probe.
     * @return builder
     */
    inline def backendHttpSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.GetApplicationGatewayBackendHealthOnDemandArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.backendHttpSettings(args(argsBuilder).build)

    /**
     * @param match Criterion for classifying a healthy probe response.
     * @return builder
     */
    inline def `match`(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayProbeHealthResponseMatchArgs.Builder]):
        com.pulumi.azurenative.network.inputs.GetApplicationGatewayBackendHealthOnDemandArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayProbeHealthResponseMatchArgs.builder
      builder.`match`(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.GetApplicationGatewayBackendHealthOnDemandPlainArgs.Builder)
    /**
     * @param backendAddressPool Reference to backend pool of application gateway to which probe request will be sent.
     * @return builder
     */
    inline def backendAddressPool(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResource.Builder]):
        com.pulumi.azurenative.network.inputs.GetApplicationGatewayBackendHealthOnDemandPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResource.builder
      builder.backendAddressPool(args(argsBuilder).build)

    /**
     * @param backendHttpSettings Reference to backend http setting of application gateway to be used for test probe.
     * @return builder
     */
    inline def backendHttpSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResource.Builder]):
        com.pulumi.azurenative.network.inputs.GetApplicationGatewayBackendHealthOnDemandPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResource.builder
      builder.backendHttpSettings(args(argsBuilder).build)

    /**
     * @param match Criterion for classifying a healthy probe response.
     * @return builder
     */
    inline def `match`(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayProbeHealthResponseMatch.Builder]):
        com.pulumi.azurenative.network.inputs.GetApplicationGatewayBackendHealthOnDemandPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayProbeHealthResponseMatch.builder
      builder.`match`(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.GetBastionShareableLinkArgs.Builder)
    /**
     * @param vms List of VM references.
     * @return builder
     */
    inline def vms(args: Endofunction[com.pulumi.azurenative.network.inputs.BastionShareableLinkArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.GetBastionShareableLinkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.BastionShareableLinkArgs.builder
      builder.vms(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.GetBastionShareableLinkPlainArgs.Builder)
    /**
     * @param vms List of VM references.
     * @return builder
     */
    inline def vms(args: Endofunction[com.pulumi.azurenative.network.inputs.BastionShareableLink.Builder]*):
        com.pulumi.azurenative.network.inputs.GetBastionShareableLinkPlainArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.BastionShareableLink.builder
      builder.vms(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.GroupByUserSessionArgs.Builder)
    /**
     * @param groupByVariables List of group by clause variables.
     * @return builder
     */
    inline def groupByVariables(args: Endofunction[com.pulumi.azurenative.network.inputs.GroupByVariableArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.GroupByUserSessionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.GroupByVariableArgs.builder
      builder.groupByVariables(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.HubIPAddressesArgs.Builder)
    /**
     * @param publicIPs Public IP addresses associated with azure firewall.
     * @return builder
     */
    inline def publicIPs(args: Endofunction[com.pulumi.azurenative.network.inputs.HubPublicIPAddressesArgs.Builder]):
        com.pulumi.azurenative.network.inputs.HubIPAddressesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.HubPublicIPAddressesArgs.builder
      builder.publicIPs(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.HubPublicIPAddressesArgs.Builder)
    /**
     * @param addresses The list of Public IP addresses associated with azure firewall or IP addresses to be retained.
     * @return builder
     */
    inline def addresses(args: Endofunction[com.pulumi.azurenative.network.inputs.AzureFirewallPublicIPAddressArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.HubPublicIPAddressesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.AzureFirewallPublicIPAddressArgs.builder
      builder.addresses(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.IPConfigurationProfileArgs.Builder)
    /**
     * @param subnet The reference to the subnet resource to create a container network interface ip configuration.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubnetArgs.Builder]):
        com.pulumi.azurenative.network.inputs.IPConfigurationProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubnetArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.InboundNatPoolArgs.Builder)
    /**
     * @param frontendIPConfiguration A reference to frontend IP addresses.
     * @return builder
     */
    inline def frontendIPConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.InboundNatPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.frontendIPConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.InboundNatRuleArgs.Builder)
    /**
     * @param backendAddressPool A reference to backendAddressPool resource.
     * @return builder
     */
    inline def backendAddressPool(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.InboundNatRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.backendAddressPool(args(argsBuilder).build)

    /**
     * @param frontendIPConfiguration A reference to frontend IP addresses.
     * @return builder
     */
    inline def frontendIPConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.InboundNatRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.frontendIPConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.Ipv6ExpressRouteCircuitPeeringConfigArgs.Builder)
    /**
     * @param microsoftPeeringConfig The Microsoft peering configuration.
     * @return builder
     */
    inline def microsoftPeeringConfig(args: Endofunction[com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringConfigArgs.Builder]):
        com.pulumi.azurenative.network.inputs.Ipv6ExpressRouteCircuitPeeringConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExpressRouteCircuitPeeringConfigArgs.builder
      builder.microsoftPeeringConfig(args(argsBuilder).build)

    /**
     * @param routeFilter The reference to the RouteFilter resource.
     * @return builder
     */
    inline def routeFilter(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.Ipv6ExpressRouteCircuitPeeringConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.routeFilter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ListFirewallPolicyIdpsSignatureArgs.Builder)
    /**
     * @param filters Contain all filters names and values
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.azurenative.network.inputs.FilterItemsArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ListFirewallPolicyIdpsSignatureArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.FilterItemsArgs.builder
      builder.filters(args.map(_(argsBuilder).build)*)

    /**
     * @param orderBy Column to sort response by
     * @return builder
     */
    inline def orderBy(args: Endofunction[com.pulumi.azurenative.network.inputs.OrderByArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ListFirewallPolicyIdpsSignatureArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.OrderByArgs.builder
      builder.orderBy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ListFirewallPolicyIdpsSignaturePlainArgs.Builder)
    /**
     * @param filters Contain all filters names and values
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.azurenative.network.inputs.FilterItems.Builder]*):
        com.pulumi.azurenative.network.inputs.ListFirewallPolicyIdpsSignaturePlainArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.FilterItems.builder
      builder.filters(args.map(_(argsBuilder).build)*)

    /**
     * @param orderBy Column to sort response by
     * @return builder
     */
    inline def orderBy(args: Endofunction[com.pulumi.azurenative.network.inputs.OrderBy.Builder]):
        com.pulumi.azurenative.network.inputs.ListFirewallPolicyIdpsSignaturePlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.OrderBy.builder
      builder.orderBy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.LoadBalancerBackendAddressArgs.Builder)
    /**
     * @param loadBalancerFrontendIPConfiguration Reference to the frontend ip address configuration defined in regional loadbalancer.
     * @return builder
     */
    inline def loadBalancerFrontendIPConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.LoadBalancerBackendAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.loadBalancerFrontendIPConfiguration(args(argsBuilder).build)

    /**
     * @param subnet Reference to an existing subnet.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.LoadBalancerBackendAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.subnet(args(argsBuilder).build)

    /**
     * @param virtualNetwork Reference to an existing virtual network.
     * @return builder
     */
    inline def virtualNetwork(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.LoadBalancerBackendAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.virtualNetwork(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.LoadBalancingRuleArgs.Builder)
    /**
     * @param backendAddressPool A reference to a pool of DIPs. Inbound traffic is randomly load balanced across IPs in the backend IPs.
     * @return builder
     */
    inline def backendAddressPool(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.LoadBalancingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.backendAddressPool(args(argsBuilder).build)

    /**
     * @param backendAddressPools An array of references to pool of DIPs.
     * @return builder
     */
    inline def backendAddressPools(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.LoadBalancingRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.backendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param frontendIPConfiguration A reference to frontend IP addresses.
     * @return builder
     */
    inline def frontendIPConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.LoadBalancingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.frontendIPConfiguration(args(argsBuilder).build)

    /**
     * @param probe The reference to the load balancer probe used by the load balancing rule.
     * @return builder
     */
    inline def probe(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.LoadBalancingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.probe(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.LocalNetworkGatewayArgs.Builder)
    /**
     * @param bgpSettings Local network gateway&#39;s BGP speaker settings.
     * @return builder
     */
    inline def bgpSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.BgpSettingsArgs.Builder]):
        com.pulumi.azurenative.network.inputs.LocalNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.BgpSettingsArgs.builder
      builder.bgpSettings(args(argsBuilder).build)

    /**
     * @param localNetworkAddressSpace Local network site address space.
     * @return builder
     */
    inline def localNetworkAddressSpace(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.LocalNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.localNetworkAddressSpace(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.ManagedRuleGroupOverrideArgs.Builder)
    /**
     * @param rules List of rules that will be disabled. If none specified, all rules in the group will be disabled.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.network.inputs.ManagedRuleOverrideArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ManagedRuleGroupOverrideArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ManagedRuleOverrideArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ManagedRuleSetArgs.Builder)
    /**
     * @param ruleGroupOverrides Defines the rule group overrides to apply to the rule set.
     * @return builder
     */
    inline def ruleGroupOverrides(args: Endofunction[com.pulumi.azurenative.network.inputs.ManagedRuleGroupOverrideArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ManagedRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ManagedRuleGroupOverrideArgs.builder
      builder.ruleGroupOverrides(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ManagedRulesDefinitionArgs.Builder)
    /**
     * @param exceptions The exceptions that are applied on the policy.
     * @return builder
     */
    inline def exceptions(args: Endofunction[com.pulumi.azurenative.network.inputs.ExceptionEntryArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ManagedRulesDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ExceptionEntryArgs.builder
      builder.exceptions(args.map(_(argsBuilder).build)*)

    /**
     * @param exclusions The Exclusions that are applied on the policy.
     * @return builder
     */
    inline def exclusions(args: Endofunction[com.pulumi.azurenative.network.inputs.OwaspCrsExclusionEntryArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ManagedRulesDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.OwaspCrsExclusionEntryArgs.builder
      builder.exclusions(args.map(_(argsBuilder).build)*)

    /**
     * @param managedRuleSets The managed rule sets that are associated with the policy.
     * @return builder
     */
    inline def managedRuleSets(args: Endofunction[com.pulumi.azurenative.network.inputs.ManagedRuleSetArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ManagedRulesDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ManagedRuleSetArgs.builder
      builder.managedRuleSets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.MatchConditionArgs.Builder)
    /**
     * @param matchVariables List of match variables.
     * @return builder
     */
    inline def matchVariables(args: Endofunction[com.pulumi.azurenative.network.inputs.MatchVariableArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.MatchConditionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.MatchVariableArgs.builder
      builder.matchVariables(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.NatGatewayArgs.Builder)
    /**
     * @param publicIpAddresses An array of public ip addresses associated with the nat gateway resource.
     * @return builder
     */
    inline def publicIpAddresses(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.NatGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.publicIpAddresses(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIpPrefixes An array of public ip prefixes associated with the nat gateway resource.
     * @return builder
     */
    inline def publicIpPrefixes(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.NatGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.publicIpPrefixes(args.map(_(argsBuilder).build)*)

    /**
     * @param sku The nat gateway SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.network.inputs.NatGatewaySkuArgs.Builder]):
        com.pulumi.azurenative.network.inputs.NatGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NatGatewaySkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.Builder)
    /**
     * @param applicationGatewayBackendAddressPools The reference to ApplicationGatewayBackendAddressPool resource.
     * @return builder
     */
    inline def applicationGatewayBackendAddressPools(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendAddressPoolArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayBackendAddressPoolArgs.builder
      builder.applicationGatewayBackendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param applicationSecurityGroups Application security groups in which the IP configuration is included.
     * @return builder
     */
    inline def applicationSecurityGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationSecurityGroupArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationSecurityGroupArgs.builder
      builder.applicationSecurityGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param gatewayLoadBalancer The reference to gateway load balancer frontend IP.
     * @return builder
     */
    inline def gatewayLoadBalancer(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.gatewayLoadBalancer(args(argsBuilder).build)

    /**
     * @param loadBalancerBackendAddressPools The reference to LoadBalancerBackendAddressPool resource.
     * @return builder
     */
    inline def loadBalancerBackendAddressPools(args: Endofunction[com.pulumi.azurenative.network.inputs.BackendAddressPoolArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.BackendAddressPoolArgs.builder
      builder.loadBalancerBackendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancerInboundNatRules A list of references of LoadBalancerInboundNatRules.
     * @return builder
     */
    inline def loadBalancerInboundNatRules(args: Endofunction[com.pulumi.azurenative.network.inputs.InboundNatRuleArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.InboundNatRuleArgs.builder
      builder.loadBalancerInboundNatRules(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIPAddress Public IP address bound to the IP configuration.
     * @return builder
     */
    inline def publicIPAddress(args: Endofunction[com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder]):
        com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.builder
      builder.publicIPAddress(args(argsBuilder).build)

    /**
     * @param subnet Subnet bound to the IP configuration.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubnetArgs.Builder]):
        com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubnetArgs.builder
      builder.subnet(args(argsBuilder).build)

    /**
     * @param virtualNetworkTaps The reference to Virtual Network Taps.
     * @return builder
     */
    inline def virtualNetworkTaps(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkTapArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkTapArgs.builder
      builder.virtualNetworkTaps(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.NetworkSecurityGroupArgs.Builder)
    /**
     * @param defaultSecurityRules The default security rules of network security group.
     * @return builder
     */
    inline def defaultSecurityRules(args: Endofunction[com.pulumi.azurenative.network.inputs.SecurityRuleArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.NetworkSecurityGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SecurityRuleArgs.builder
      builder.defaultSecurityRules(args.map(_(argsBuilder).build)*)

    /**
     * @param securityRules A collection of security rules of the network security group.
     * @return builder
     */
    inline def securityRules(args: Endofunction[com.pulumi.azurenative.network.inputs.SecurityRuleArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.NetworkSecurityGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SecurityRuleArgs.builder
      builder.securityRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.NetworkVirtualApplianceConnectionPropertiesArgs.Builder)
    /**
     * @param routingConfiguration The Routing Configuration indicating the associated and propagated route tables on this connection.
     * @return builder
     */
    inline def routingConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.NetworkVirtualApplianceConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.builder
      builder.routingConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.NetworkVirtualAppliancePropertiesFormatNetworkProfileArgs.Builder)
    inline def networkInterfaceConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualApplianceNetworkInterfaceConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.NetworkVirtualAppliancePropertiesFormatNetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualApplianceNetworkInterfaceConfigurationArgs.builder
      builder.networkInterfaceConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.O365PolicyPropertiesArgs.Builder)
    /**
     * @param breakOutCategories Office365 breakout categories.
     * @return builder
     */
    inline def breakOutCategories(args: Endofunction[com.pulumi.azurenative.network.inputs.O365BreakOutCategoryPoliciesArgs.Builder]):
        com.pulumi.azurenative.network.inputs.O365PolicyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.O365BreakOutCategoryPoliciesArgs.builder
      builder.breakOutCategories(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.Office365PolicyPropertiesArgs.Builder)
    /**
     * @param breakOutCategories Office 365 breakout categories.
     * @return builder
     */
    inline def breakOutCategories(args: Endofunction[com.pulumi.azurenative.network.inputs.BreakOutCategoryPoliciesArgs.Builder]):
        com.pulumi.azurenative.network.inputs.Office365PolicyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.BreakOutCategoryPoliciesArgs.builder
      builder.breakOutCategories(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.OutboundRuleArgs.Builder)
    /**
     * @param backendAddressPool A reference to a pool of DIPs. Outbound traffic is randomly load balanced across IPs in the backend IPs.
     * @return builder
     */
    inline def backendAddressPool(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.OutboundRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.backendAddressPool(args(argsBuilder).build)

    /**
     * @param frontendIPConfigurations The Frontend IP addresses of the load balancer.
     * @return builder
     */
    inline def frontendIPConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.OutboundRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.frontendIPConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.OwaspCrsExclusionEntryArgs.Builder)
    /**
     * @param exclusionManagedRuleSets The managed rule sets that are associated with the exclusion.
     * @return builder
     */
    inline def exclusionManagedRuleSets(args: Endofunction[com.pulumi.azurenative.network.inputs.ExclusionManagedRuleSetArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.OwaspCrsExclusionEntryArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ExclusionManagedRuleSetArgs.builder
      builder.exclusionManagedRuleSets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.P2SConnectionConfigurationArgs.Builder)
    /**
     * @param routingConfiguration The Routing Configuration indicating the associated and propagated route tables on this connection.
     * @return builder
     */
    inline def routingConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.P2SConnectionConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.builder
      builder.routingConfiguration(args(argsBuilder).build)

    /**
     * @param vpnClientAddressPool The reference to the address space resource which represents Address space for P2S VpnClient.
     * @return builder
     */
    inline def vpnClientAddressPool(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.P2SConnectionConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.vpnClientAddressPool(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.P2SVpnServerConfigurationPropertiesArgs.Builder)
    /**
     * @param p2SVpnServerConfigRadiusClientRootCertificates Radius client root certificate of P2SVpnServerConfiguration.
     * @return builder
     */
    inline def p2SVpnServerConfigRadiusClientRootCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.P2SVpnServerConfigRadiusClientRootCertificateArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.P2SVpnServerConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.P2SVpnServerConfigRadiusClientRootCertificateArgs.builder
      builder.p2SVpnServerConfigRadiusClientRootCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param p2SVpnServerConfigRadiusServerRootCertificates Radius Server root certificate of P2SVpnServerConfiguration.
     * @return builder
     */
    inline def p2SVpnServerConfigRadiusServerRootCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.P2SVpnServerConfigRadiusServerRootCertificateArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.P2SVpnServerConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.P2SVpnServerConfigRadiusServerRootCertificateArgs.builder
      builder.p2SVpnServerConfigRadiusServerRootCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param p2SVpnServerConfigVpnClientRevokedCertificates VPN client revoked certificate of P2SVpnServerConfiguration.
     * @return builder
     */
    inline def p2SVpnServerConfigVpnClientRevokedCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.P2SVpnServerConfigVpnClientRevokedCertificateArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.P2SVpnServerConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.P2SVpnServerConfigVpnClientRevokedCertificateArgs.builder
      builder.p2SVpnServerConfigVpnClientRevokedCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param p2SVpnServerConfigVpnClientRootCertificates VPN client root certificate of P2SVpnServerConfiguration.
     * @return builder
     */
    inline def p2SVpnServerConfigVpnClientRootCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.P2SVpnServerConfigVpnClientRootCertificateArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.P2SVpnServerConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.P2SVpnServerConfigVpnClientRootCertificateArgs.builder
      builder.p2SVpnServerConfigVpnClientRootCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param vpnClientIpsecPolicies VpnClientIpsecPolicies for P2SVpnServerConfiguration.
     * @return builder
     */
    inline def vpnClientIpsecPolicies(args: Endofunction[com.pulumi.azurenative.network.inputs.IpsecPolicyArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.P2SVpnServerConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IpsecPolicyArgs.builder
      builder.vpnClientIpsecPolicies(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.PolicySettingsArgs.Builder)
    /**
     * @param logScrubbing To scrub sensitive log fields
     * @return builder
     */
    inline def logScrubbing(args: Endofunction[com.pulumi.azurenative.network.inputs.PolicySettingsLogScrubbingArgs.Builder]):
        com.pulumi.azurenative.network.inputs.PolicySettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PolicySettingsLogScrubbingArgs.builder
      builder.logScrubbing(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.PolicySettingsLogScrubbingArgs.Builder)
    /**
     * @param scrubbingRules The rules that are applied to the logs for scrubbing.
     * @return builder
     */
    inline def scrubbingRules(args: Endofunction[com.pulumi.azurenative.network.inputs.WebApplicationFirewallScrubbingRulesArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.PolicySettingsLogScrubbingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.WebApplicationFirewallScrubbingRulesArgs.builder
      builder.scrubbingRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.PrivateLinkServiceArgs.Builder)
    /**
     * @param autoApproval The auto-approval list of the private link service.
     * @return builder
     */
    inline def autoApproval(args: Endofunction[com.pulumi.azurenative.network.inputs.PrivateLinkServicePropertiesAutoApprovalArgs.Builder]):
        com.pulumi.azurenative.network.inputs.PrivateLinkServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PrivateLinkServicePropertiesAutoApprovalArgs.builder
      builder.autoApproval(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the load balancer.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.PrivateLinkServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param ipConfigurations An array of private link service IP configurations.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.PrivateLinkServiceIpConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.PrivateLinkServiceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.PrivateLinkServiceIpConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancerFrontendIpConfigurations An array of references to the load balancer IP configurations.
     * @return builder
     */
    inline def loadBalancerFrontendIpConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.PrivateLinkServiceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.builder
      builder.loadBalancerFrontendIpConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param visibility The visibility list of the private link service.
     * @return builder
     */
    inline def visibility(args: Endofunction[com.pulumi.azurenative.network.inputs.PrivateLinkServicePropertiesVisibilityArgs.Builder]):
        com.pulumi.azurenative.network.inputs.PrivateLinkServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PrivateLinkServicePropertiesVisibilityArgs.builder
      builder.visibility(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.PrivateLinkServiceConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of read-only information about the state of the connection to the remote resource.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.network.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.network.inputs.PrivateLinkServiceConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.PrivateLinkServiceIpConfigurationArgs.Builder)
    /**
     * @param subnet The reference to the subnet resource.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubnetArgs.Builder]):
        com.pulumi.azurenative.network.inputs.PrivateLinkServiceIpConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubnetArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.PropagatedRouteTableArgs.Builder)
    /**
     * @param ids The list of resource ids of all the RouteTables.
     * @return builder
     */
    inline def ids(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.PropagatedRouteTableArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.ids(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder)
    /**
     * @param ddosSettings The DDoS protection custom policy associated with the public IP address.
     * @return builder
     */
    inline def ddosSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.DdosSettingsArgs.Builder]):
        com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.DdosSettingsArgs.builder
      builder.ddosSettings(args(argsBuilder).build)

    /**
     * @param dnsSettings The FQDN of the DNS record associated with the public IP address.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.PublicIPAddressDnsSettingsArgs.Builder]):
        com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PublicIPAddressDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the public ip address.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param ipTags The list of tags associated with the public IP address.
     * @return builder
     */
    inline def ipTags(args: Endofunction[com.pulumi.azurenative.network.inputs.IpTagArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IpTagArgs.builder
      builder.ipTags(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedPublicIPAddress The linked public IP address of the public IP address resource.
     * @return builder
     */
    inline def linkedPublicIPAddress(args: Endofunction[com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder]):
        com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.builder
      builder.linkedPublicIPAddress(args(argsBuilder).build)

    /**
     * @param natGateway The NatGateway for the Public IP address.
     * @return builder
     */
    inline def natGateway(args: Endofunction[com.pulumi.azurenative.network.inputs.NatGatewayArgs.Builder]):
        com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NatGatewayArgs.builder
      builder.natGateway(args(argsBuilder).build)

    /**
     * @param publicIPPrefix The Public IP Prefix this Public IP Address should be allocated from.
     * @return builder
     */
    inline def publicIPPrefix(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.publicIPPrefix(args(argsBuilder).build)

    /**
     * @param servicePublicIPAddress The service public IP address of the public IP address resource.
     * @return builder
     */
    inline def servicePublicIPAddress(args: Endofunction[com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder]):
        com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.builder
      builder.servicePublicIPAddress(args(argsBuilder).build)

    /**
     * @param sku The public IP address SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.network.inputs.PublicIPAddressSkuArgs.Builder]):
        com.pulumi.azurenative.network.inputs.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PublicIPAddressSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.QosDefinitionArgs.Builder)
    /**
     * @param destinationIpRanges Destination IP ranges.
     * @return builder
     */
    inline def destinationIpRanges(args: Endofunction[com.pulumi.azurenative.network.inputs.QosIpRangeArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.QosDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.QosIpRangeArgs.builder
      builder.destinationIpRanges(args.map(_(argsBuilder).build)*)

    /**
     * @param destinationPortRanges Destination port ranges.
     * @return builder
     */
    inline def destinationPortRanges(args: Endofunction[com.pulumi.azurenative.network.inputs.QosPortRangeArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.QosDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.QosPortRangeArgs.builder
      builder.destinationPortRanges(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceIpRanges Source IP ranges.
     * @return builder
     */
    inline def sourceIpRanges(args: Endofunction[com.pulumi.azurenative.network.inputs.QosIpRangeArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.QosDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.QosIpRangeArgs.builder
      builder.sourceIpRanges(args.map(_(argsBuilder).build)*)

    /**
     * @param sourcePortRanges Sources port ranges.
     * @return builder
     */
    inline def sourcePortRanges(args: Endofunction[com.pulumi.azurenative.network.inputs.QosPortRangeArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.QosDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.QosPortRangeArgs.builder
      builder.sourcePortRanges(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ReachabilityAnalysisIntentPropertiesArgs.Builder)
    /**
     * @param ipTraffic IP traffic information.
     * @return builder
     */
    inline def ipTraffic(args: Endofunction[com.pulumi.azurenative.network.inputs.IPTrafficArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ReachabilityAnalysisIntentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.IPTrafficArgs.builder
      builder.ipTraffic(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.RouteMapRuleArgs.Builder)
    /**
     * @param actions List of actions which will be applied on a match.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.azurenative.network.inputs.ActionArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.RouteMapRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ActionArgs.builder
      builder.actions(args.map(_(argsBuilder).build)*)

    /**
     * @param matchCriteria List of matching criterion which will be applied to traffic.
     * @return builder
     */
    inline def matchCriteria(args: Endofunction[com.pulumi.azurenative.network.inputs.CriterionArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.RouteMapRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.CriterionArgs.builder
      builder.matchCriteria(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.RouteTableArgs.Builder)
    /**
     * @param routes Collection of routes contained within a route table.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.network.inputs.RouteArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.RouteTableArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.RouteArgs.builder
      builder.routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.RouteTargetAddressPropertiesFormatArgs.Builder)
    /**
     * @param subnet The reference to the subnet resource.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubnetArgs.Builder]):
        com.pulumi.azurenative.network.inputs.RouteTargetAddressPropertiesFormatArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubnetArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.Builder)
    /**
     * @param associatedRouteTable The resource id RouteTable associated with this RoutingConfiguration.
     * @return builder
     */
    inline def associatedRouteTable(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.associatedRouteTable(args(argsBuilder).build)

    /**
     * @param inboundRouteMap The resource id of the RouteMap associated with this RoutingConfiguration for inbound learned routes.
     * @return builder
     */
    inline def inboundRouteMap(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.inboundRouteMap(args(argsBuilder).build)

    /**
     * @param outboundRouteMap The resource id of theRouteMap associated with this RoutingConfiguration for outbound advertised routes.
     * @return builder
     */
    inline def outboundRouteMap(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.outboundRouteMap(args(argsBuilder).build)

    /**
     * @param propagatedRouteTables The list of RouteTables to advertise the routes to.
     * @return builder
     */
    inline def propagatedRouteTables(args: Endofunction[com.pulumi.azurenative.network.inputs.PropagatedRouteTableArgs.Builder]):
        com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.PropagatedRouteTableArgs.builder
      builder.propagatedRouteTables(args(argsBuilder).build)

    /**
     * @param vnetRoutes List of routes that control routing from VirtualHub into a virtual network connection.
     * @return builder
     */
    inline def vnetRoutes(args: Endofunction[com.pulumi.azurenative.network.inputs.VnetRouteArgs.Builder]):
        com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VnetRouteArgs.builder
      builder.vnetRoutes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.SecurityRuleArgs.Builder)
    /**
     * @param destinationApplicationSecurityGroups The application security group specified as destination.
     * @return builder
     */
    inline def destinationApplicationSecurityGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationSecurityGroupArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.SecurityRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationSecurityGroupArgs.builder
      builder.destinationApplicationSecurityGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceApplicationSecurityGroups The application security group specified as source.
     * @return builder
     */
    inline def sourceApplicationSecurityGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationSecurityGroupArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.SecurityRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationSecurityGroupArgs.builder
      builder.sourceApplicationSecurityGroups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ServiceEndpointPolicyArgs.Builder)
    /**
     * @param serviceEndpointPolicyDefinitions A collection of service endpoint policy definitions of the service endpoint policy.
     * @return builder
     */
    inline def serviceEndpointPolicyDefinitions(args: Endofunction[com.pulumi.azurenative.network.inputs.ServiceEndpointPolicyDefinitionArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.ServiceEndpointPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ServiceEndpointPolicyDefinitionArgs.builder
      builder.serviceEndpointPolicyDefinitions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.ServiceEndpointPropertiesFormatArgs.Builder)
    /**
     * @param networkIdentifier SubResource as network identifier.
     * @return builder
     */
    inline def networkIdentifier(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.ServiceEndpointPropertiesFormatArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.networkIdentifier(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.SubnetArgs.Builder)
    /**
     * @param applicationGatewayIPConfigurations Application gateway IP configurations of virtual network resource.
     * @return builder
     */
    inline def applicationGatewayIPConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.ApplicationGatewayIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ApplicationGatewayIPConfigurationArgs.builder
      builder.applicationGatewayIPConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param delegations An array of references to the delegations on the subnet.
     * @return builder
     */
    inline def delegations(args: Endofunction[com.pulumi.azurenative.network.inputs.DelegationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.DelegationArgs.builder
      builder.delegations(args.map(_(argsBuilder).build)*)

    /**
     * @param ipAllocations Array of IpAllocation which reference this subnet.
     * @return builder
     */
    inline def ipAllocations(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.ipAllocations(args.map(_(argsBuilder).build)*)

    /**
     * @param ipamPoolPrefixAllocations A list of IPAM Pools for allocating IP address prefixes.
     * @return builder
     */
    inline def ipamPoolPrefixAllocations(args: Endofunction[com.pulumi.azurenative.network.inputs.IpamPoolPrefixAllocationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IpamPoolPrefixAllocationArgs.builder
      builder.ipamPoolPrefixAllocations(args.map(_(argsBuilder).build)*)

    /**
     * @param natGateway Nat gateway associated with this subnet.
     * @return builder
     */
    inline def natGateway(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.SubnetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.natGateway(args(argsBuilder).build)

    /**
     * @param networkSecurityGroup The reference to the NetworkSecurityGroup resource.
     * @return builder
     */
    inline def networkSecurityGroup(args: Endofunction[com.pulumi.azurenative.network.inputs.NetworkSecurityGroupArgs.Builder]):
        com.pulumi.azurenative.network.inputs.SubnetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NetworkSecurityGroupArgs.builder
      builder.networkSecurityGroup(args(argsBuilder).build)

    /**
     * @param resourceNavigationLinks Gets an array of references to the external resources using subnet.
     * @return builder
     */
    inline def resourceNavigationLinks(args: Endofunction[com.pulumi.azurenative.network.inputs.ResourceNavigationLinkArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ResourceNavigationLinkArgs.builder
      builder.resourceNavigationLinks(args.map(_(argsBuilder).build)*)

    /**
     * @param routeTable The reference to the RouteTable resource.
     * @return builder
     */
    inline def routeTable(args: Endofunction[com.pulumi.azurenative.network.inputs.RouteTableArgs.Builder]):
        com.pulumi.azurenative.network.inputs.SubnetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RouteTableArgs.builder
      builder.routeTable(args(argsBuilder).build)

    /**
     * @param serviceAssociationLinks Gets an array of references to services injecting into this subnet.
     * @return builder
     */
    inline def serviceAssociationLinks(args: Endofunction[com.pulumi.azurenative.network.inputs.ServiceAssociationLinkArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ServiceAssociationLinkArgs.builder
      builder.serviceAssociationLinks(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceEndpointPolicies An array of service endpoint policies.
     * @return builder
     */
    inline def serviceEndpointPolicies(args: Endofunction[com.pulumi.azurenative.network.inputs.ServiceEndpointPolicyArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ServiceEndpointPolicyArgs.builder
      builder.serviceEndpointPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceEndpoints An array of service endpoints.
     * @return builder
     */
    inline def serviceEndpoints(args: Endofunction[com.pulumi.azurenative.network.inputs.ServiceEndpointPropertiesFormatArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.ServiceEndpointPropertiesFormatArgs.builder
      builder.serviceEndpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceGateway Reference to an existing service gateway.
     * @return builder
     */
    inline def serviceGateway(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.SubnetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.serviceGateway(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.TrafficAnalyticsPropertiesArgs.Builder)
    /**
     * @param networkWatcherFlowAnalyticsConfiguration Parameters that define the configuration of traffic analytics.
     * @return builder
     */
    inline def networkWatcherFlowAnalyticsConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.TrafficAnalyticsConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.inputs.TrafficAnalyticsPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.TrafficAnalyticsConfigurationPropertiesArgs.builder
      builder.networkWatcherFlowAnalyticsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.VirtualApplianceIPConfigurationArgs.Builder)
    /**
     * @param properties Represents a single IP configuration properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualApplianceIPConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualApplianceIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualApplianceIPConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.VirtualApplianceNetworkInterfaceConfigurationArgs.Builder)
    /**
     * @param properties Represents a single NIC configuration properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualApplianceNetworkInterfaceConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualApplianceNetworkInterfaceConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualApplianceNetworkInterfaceConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.VirtualApplianceNetworkInterfaceConfigurationPropertiesArgs.Builder)
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualApplianceIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VirtualApplianceNetworkInterfaceConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualApplianceIPConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.VirtualHubRouteTableArgs.Builder)
    /**
     * @param routes List of all routes.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualHubRouteArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VirtualHubRouteTableArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualHubRouteArgs.builder
      builder.routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.VirtualHubRouteTableV2Args.Builder)
    /**
     * @param routes List of all routes.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualHubRouteV2Args.Builder]*):
        com.pulumi.azurenative.network.inputs.VirtualHubRouteTableV2Args.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualHubRouteV2Args.builder
      builder.routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.VirtualNetworkArgs.Builder)
    /**
     * @param addressSpace The AddressSpace that contains an array of IP address ranges that can be used by subnets.
     * @return builder
     */
    inline def addressSpace(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.addressSpace(args(argsBuilder).build)

    /**
     * @param bgpCommunities Bgp Communities sent over ExpressRoute with each route corresponding to a prefix in this VNET.
     * @return builder
     */
    inline def bgpCommunities(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkBgpCommunitiesArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkBgpCommunitiesArgs.builder
      builder.bgpCommunities(args(argsBuilder).build)

    /**
     * @param ddosProtectionPlan The DDoS protection plan associated with the virtual network.
     * @return builder
     */
    inline def ddosProtectionPlan(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.ddosProtectionPlan(args(argsBuilder).build)

    /**
     * @param dhcpOptions The dhcpOptions that contains an array of DNS servers available to VMs deployed in the virtual network.
     * @return builder
     */
    inline def dhcpOptions(args: Endofunction[com.pulumi.azurenative.network.inputs.DhcpOptionsArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.DhcpOptionsArgs.builder
      builder.dhcpOptions(args(argsBuilder).build)

    /**
     * @param encryption Indicates if encryption is enabled on virtual network and if VM without encryption is allowed in encrypted VNet.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkEncryptionArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkEncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the virtual network.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param ipAllocations Array of IpAllocation which reference this VNET.
     * @return builder
     */
    inline def ipAllocations(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VirtualNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.ipAllocations(args.map(_(argsBuilder).build)*)

    /**
     * @param subnets A list of subnets in a Virtual Network.
     * @return builder
     */
    inline def subnets(args: Endofunction[com.pulumi.azurenative.network.inputs.SubnetArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VirtualNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubnetArgs.builder
      builder.subnets(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetworkPeerings A list of peerings in a Virtual Network.
     * @return builder
     */
    inline def virtualNetworkPeerings(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkPeeringArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VirtualNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkPeeringArgs.builder
      builder.virtualNetworkPeerings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.Builder)
    /**
     * @param autoScaleConfiguration Autoscale configuration for virutal network gateway
     * @return builder
     */
    inline def autoScaleConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayAutoScaleConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayAutoScaleConfigurationArgs.builder
      builder.autoScaleConfiguration(args(argsBuilder).build)

    /**
     * @param bgpSettings Virtual network gateway&#39;s BGP speaker settings.
     * @return builder
     */
    inline def bgpSettings(args: Endofunction[com.pulumi.azurenative.network.inputs.BgpSettingsArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.BgpSettingsArgs.builder
      builder.bgpSettings(args(argsBuilder).build)

    /**
     * @param customRoutes The reference to the address space resource which represents the custom routes address space specified by the customer for virtual network gateway and VpnClient.
     * @return builder
     */
    inline def customRoutes(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.customRoutes(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of type local virtual network gateway.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param gatewayDefaultSite The reference to the LocalNetworkGateway resource which represents local network site having default routes. Assign Null value in case of removing existing default site setting.
     * @return builder
     */
    inline def gatewayDefaultSite(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.gatewayDefaultSite(args(argsBuilder).build)

    /**
     * @param identity The identity of the virtual network gateway, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.network.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param ipConfigurations IP configurations for virtual network gateway.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayIPConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param natRules NatRules for virtual network gateway.
     * @return builder
     */
    inline def natRules(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayNatRuleArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayNatRuleArgs.builder
      builder.natRules(args.map(_(argsBuilder).build)*)

    /**
     * @param sku The reference to the VirtualNetworkGatewaySku resource which represents the SKU selected for Virtual network gateway.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkGatewaySkuArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkGatewaySkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param virtualNetworkGatewayPolicyGroups The reference to the VirtualNetworkGatewayPolicyGroup resource which represents the available VirtualNetworkGatewayPolicyGroup for the gateway.
     * @return builder
     */
    inline def virtualNetworkGatewayPolicyGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayPolicyGroupArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayPolicyGroupArgs.builder
      builder.virtualNetworkGatewayPolicyGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param vpnClientConfiguration The reference to the VpnClientConfiguration resource which represents the P2S VpnClient configurations.
     * @return builder
     */
    inline def vpnClientConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnClientConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VpnClientConfigurationArgs.builder
      builder.vpnClientConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayAutoScaleConfigurationArgs.Builder)
    /**
     * @param bounds The bounds of the autoscale configuration
     * @return builder
     */
    inline def bounds(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayAutoScaleBoundsArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayAutoScaleConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayAutoScaleBoundsArgs.builder
      builder.bounds(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayIPConfigurationArgs.Builder)
    /**
     * @param publicIPAddress The reference to the public IP resource.
     * @return builder
     */
    inline def publicIPAddress(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.publicIPAddress(args(argsBuilder).build)

    /**
     * @param subnet The reference to the subnet resource.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayNatRuleArgs.Builder)
    /**
     * @param externalMappings The private IP address external mapping for NAT.
     * @return builder
     */
    inline def externalMappings(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayNatRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.builder
      builder.externalMappings(args.map(_(argsBuilder).build)*)

    /**
     * @param internalMappings The private IP address internal mapping for NAT.
     * @return builder
     */
    inline def internalMappings(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayNatRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.builder
      builder.internalMappings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayPolicyGroupArgs.Builder)
    /**
     * @param policyMembers Multiple PolicyMembers for VirtualNetworkGatewayPolicyGroup.
     * @return builder
     */
    inline def policyMembers(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayPolicyGroupMemberArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayPolicyGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkGatewayPolicyGroupMemberArgs.builder
      builder.policyMembers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.VirtualNetworkPeeringArgs.Builder)
    /**
     * @param localAddressSpace The local address space of the local virtual network that is peered.
     * @return builder
     */
    inline def localAddressSpace(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.localAddressSpace(args(argsBuilder).build)

    /**
     * @param localVirtualNetworkAddressSpace The current local address space of the local virtual network that is peered.
     * @return builder
     */
    inline def localVirtualNetworkAddressSpace(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.localVirtualNetworkAddressSpace(args(argsBuilder).build)

    /**
     * @param remoteAddressSpace The reference to the address space peered with the remote virtual network.
     * @return builder
     */
    inline def remoteAddressSpace(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.remoteAddressSpace(args(argsBuilder).build)

    /**
     * @param remoteBgpCommunities The reference to the remote virtual network&#39;s Bgp Communities.
     * @return builder
     */
    inline def remoteBgpCommunities(args: Endofunction[com.pulumi.azurenative.network.inputs.VirtualNetworkBgpCommunitiesArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VirtualNetworkBgpCommunitiesArgs.builder
      builder.remoteBgpCommunities(args(argsBuilder).build)

    /**
     * @param remoteVirtualNetwork The reference to the remote virtual network. The remote virtual network can be in the same or different region (preview). See here to register for the preview and learn more (https://docs.microsoft.com/en-us/azure/virtual-network/virtual-network-create-peering).
     * @return builder
     */
    inline def remoteVirtualNetwork(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.remoteVirtualNetwork(args(argsBuilder).build)

    /**
     * @param remoteVirtualNetworkAddressSpace The reference to the current address space of the remote virtual network.
     * @return builder
     */
    inline def remoteVirtualNetworkAddressSpace(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.remoteVirtualNetworkAddressSpace(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.VirtualNetworkTapArgs.Builder)
    /**
     * @param destinationLoadBalancerFrontEndIPConfiguration The reference to the private IP address on the internal Load Balancer that will receive the tap.
     * @return builder
     */
    inline def destinationLoadBalancerFrontEndIPConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkTapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.FrontendIPConfigurationArgs.builder
      builder.destinationLoadBalancerFrontEndIPConfiguration(args(argsBuilder).build)

    /**
     * @param destinationNetworkInterfaceIPConfiguration The reference to the private IP Address of the collector nic that will receive the tap.
     * @return builder
     */
    inline def destinationNetworkInterfaceIPConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VirtualNetworkTapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.NetworkInterfaceIPConfigurationArgs.builder
      builder.destinationNetworkInterfaceIPConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.VnetRouteArgs.Builder)
    /**
     * @param staticRoutes List of all Static Routes.
     * @return builder
     */
    inline def staticRoutes(args: Endofunction[com.pulumi.azurenative.network.inputs.StaticRouteArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VnetRouteArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.StaticRouteArgs.builder
      builder.staticRoutes(args.map(_(argsBuilder).build)*)

    /**
     * @param staticRoutesConfig Configuration for static routes on this HubVnetConnection.
     * @return builder
     */
    inline def staticRoutesConfig(args: Endofunction[com.pulumi.azurenative.network.inputs.StaticRoutesConfigArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VnetRouteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.StaticRoutesConfigArgs.builder
      builder.staticRoutesConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.VngClientConnectionConfigurationArgs.Builder)
    /**
     * @param virtualNetworkGatewayPolicyGroups List of references to virtualNetworkGatewayPolicyGroups
     * @return builder
     */
    inline def virtualNetworkGatewayPolicyGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VngClientConnectionConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.virtualNetworkGatewayPolicyGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param vpnClientAddressPool The reference to the address space resource which represents Address space for P2S VpnClient.
     * @return builder
     */
    inline def vpnClientAddressPool(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VngClientConnectionConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.vpnClientAddressPool(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.VpnClientConfigurationArgs.Builder)
    /**
     * @param radiusServers The radiusServers property for multiple radius server configuration.
     * @return builder
     */
    inline def radiusServers(args: Endofunction[com.pulumi.azurenative.network.inputs.RadiusServerArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnClientConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.RadiusServerArgs.builder
      builder.radiusServers(args.map(_(argsBuilder).build)*)

    /**
     * @param vngClientConnectionConfigurations per ip address pool connection policy for virtual network gateway P2S client.
     * @return builder
     */
    inline def vngClientConnectionConfigurations(args: Endofunction[com.pulumi.azurenative.network.inputs.VngClientConnectionConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnClientConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VngClientConnectionConfigurationArgs.builder
      builder.vngClientConnectionConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param vpnClientAddressPool The reference to the address space resource which represents Address space for P2S VpnClient.
     * @return builder
     */
    inline def vpnClientAddressPool(args: Endofunction[com.pulumi.azurenative.network.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VpnClientConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AddressSpaceArgs.builder
      builder.vpnClientAddressPool(args(argsBuilder).build)

    /**
     * @param vpnClientIpsecPolicies VpnClientIpsecPolicies for virtual network gateway P2S client.
     * @return builder
     */
    inline def vpnClientIpsecPolicies(args: Endofunction[com.pulumi.azurenative.network.inputs.IpsecPolicyArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnClientConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IpsecPolicyArgs.builder
      builder.vpnClientIpsecPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param vpnClientRevokedCertificates VpnClientRevokedCertificate for Virtual network gateway.
     * @return builder
     */
    inline def vpnClientRevokedCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnClientRevokedCertificateArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnClientConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnClientRevokedCertificateArgs.builder
      builder.vpnClientRevokedCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param vpnClientRootCertificates VpnClientRootCertificate for virtual network gateway.
     * @return builder
     */
    inline def vpnClientRootCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnClientRootCertificateArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnClientConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnClientRootCertificateArgs.builder
      builder.vpnClientRootCertificates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.VpnConnectionArgs.Builder)
    /**
     * @param ipsecPolicies The IPSec Policies to be considered by this connection.
     * @return builder
     */
    inline def ipsecPolicies(args: Endofunction[com.pulumi.azurenative.network.inputs.IpsecPolicyArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IpsecPolicyArgs.builder
      builder.ipsecPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param remoteVpnSite Id of the connected vpn site.
     * @return builder
     */
    inline def remoteVpnSite(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VpnConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.remoteVpnSite(args(argsBuilder).build)

    /**
     * @param routingConfiguration The Routing Configuration indicating the associated and propagated route tables on this connection.
     * @return builder
     */
    inline def routingConfiguration(args: Endofunction[com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VpnConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.RoutingConfigurationArgs.builder
      builder.routingConfiguration(args(argsBuilder).build)

    /**
     * @param trafficSelectorPolicies The Traffic Selector Policies to be considered by this connection.
     * @return builder
     */
    inline def trafficSelectorPolicies(args: Endofunction[com.pulumi.azurenative.network.inputs.TrafficSelectorPolicyArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.TrafficSelectorPolicyArgs.builder
      builder.trafficSelectorPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param vpnLinkConnections List of all vpn site link connections to the gateway.
     * @return builder
     */
    inline def vpnLinkConnections(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnSiteLinkConnectionArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnSiteLinkConnectionArgs.builder
      builder.vpnLinkConnections(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.VpnGatewayNatRuleArgs.Builder)
    /**
     * @param externalMappings The private IP address external mapping for NAT.
     * @return builder
     */
    inline def externalMappings(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnGatewayNatRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.builder
      builder.externalMappings(args.map(_(argsBuilder).build)*)

    /**
     * @param internalMappings The private IP address internal mapping for NAT.
     * @return builder
     */
    inline def internalMappings(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnGatewayNatRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnNatRuleMappingArgs.builder
      builder.internalMappings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.VpnServerConfigurationPolicyGroupArgs.Builder)
    /**
     * @param policyMembers Multiple PolicyMembers for VpnServerConfigurationPolicyGroup.
     * @return builder
     */
    inline def policyMembers(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnServerConfigurationPolicyGroupMemberArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnServerConfigurationPolicyGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnServerConfigurationPolicyGroupMemberArgs.builder
      builder.policyMembers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.VpnServerConfigurationPropertiesArgs.Builder)
    /**
     * @param aadAuthenticationParameters The set of aad vpn authentication parameters.
     * @return builder
     */
    inline def aadAuthenticationParameters(args: Endofunction[com.pulumi.azurenative.network.inputs.AadAuthenticationParametersArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VpnServerConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.AadAuthenticationParametersArgs.builder
      builder.aadAuthenticationParameters(args(argsBuilder).build)

    /**
     * @param configurationPolicyGroups List of all VpnServerConfigurationPolicyGroups.
     * @return builder
     */
    inline def configurationPolicyGroups(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnServerConfigurationPolicyGroupArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnServerConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnServerConfigurationPolicyGroupArgs.builder
      builder.configurationPolicyGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param radiusClientRootCertificates Radius client root certificate of VpnServerConfiguration.
     * @return builder
     */
    inline def radiusClientRootCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnServerConfigRadiusClientRootCertificateArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnServerConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnServerConfigRadiusClientRootCertificateArgs.builder
      builder.radiusClientRootCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param radiusServerRootCertificates Radius Server root certificate of VpnServerConfiguration.
     * @return builder
     */
    inline def radiusServerRootCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnServerConfigRadiusServerRootCertificateArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnServerConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnServerConfigRadiusServerRootCertificateArgs.builder
      builder.radiusServerRootCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param radiusServers Multiple Radius Server configuration for VpnServerConfiguration.
     * @return builder
     */
    inline def radiusServers(args: Endofunction[com.pulumi.azurenative.network.inputs.RadiusServerArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnServerConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.RadiusServerArgs.builder
      builder.radiusServers(args.map(_(argsBuilder).build)*)

    /**
     * @param vpnClientIpsecPolicies VpnClientIpsecPolicies for VpnServerConfiguration.
     * @return builder
     */
    inline def vpnClientIpsecPolicies(args: Endofunction[com.pulumi.azurenative.network.inputs.IpsecPolicyArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnServerConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IpsecPolicyArgs.builder
      builder.vpnClientIpsecPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param vpnClientRevokedCertificates VPN client revoked certificate of VpnServerConfiguration.
     * @return builder
     */
    inline def vpnClientRevokedCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnServerConfigVpnClientRevokedCertificateArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnServerConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnServerConfigVpnClientRevokedCertificateArgs.builder
      builder.vpnClientRevokedCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param vpnClientRootCertificates VPN client root certificate of VpnServerConfiguration.
     * @return builder
     */
    inline def vpnClientRootCertificates(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnServerConfigVpnClientRootCertificateArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnServerConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.VpnServerConfigVpnClientRootCertificateArgs.builder
      builder.vpnClientRootCertificates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.network.inputs.VpnSiteLinkArgs.Builder)
    /**
     * @param bgpProperties The set of bgp properties.
     * @return builder
     */
    inline def bgpProperties(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnLinkBgpSettingsArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VpnSiteLinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VpnLinkBgpSettingsArgs.builder
      builder.bgpProperties(args(argsBuilder).build)

    /**
     * @param linkProperties The link provider properties.
     * @return builder
     */
    inline def linkProperties(args: Endofunction[com.pulumi.azurenative.network.inputs.VpnLinkProviderPropertiesArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VpnSiteLinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.VpnLinkProviderPropertiesArgs.builder
      builder.linkProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.VpnSiteLinkConnectionArgs.Builder)
    /**
     * @param egressNatRules List of egress NatRules.
     * @return builder
     */
    inline def egressNatRules(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnSiteLinkConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.egressNatRules(args.map(_(argsBuilder).build)*)

    /**
     * @param ingressNatRules List of ingress NatRules.
     * @return builder
     */
    inline def ingressNatRules(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnSiteLinkConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.ingressNatRules(args.map(_(argsBuilder).build)*)

    /**
     * @param ipsecPolicies The IPSec Policies to be considered by this connection.
     * @return builder
     */
    inline def ipsecPolicies(args: Endofunction[com.pulumi.azurenative.network.inputs.IpsecPolicyArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnSiteLinkConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.IpsecPolicyArgs.builder
      builder.ipsecPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param vpnGatewayCustomBgpAddresses vpnGatewayCustomBgpAddresses used by this connection.
     * @return builder
     */
    inline def vpnGatewayCustomBgpAddresses(args: Endofunction[com.pulumi.azurenative.network.inputs.GatewayCustomBgpIpAddressIpConfigurationArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.VpnSiteLinkConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.GatewayCustomBgpIpAddressIpConfigurationArgs.builder
      builder.vpnGatewayCustomBgpAddresses(args.map(_(argsBuilder).build)*)

    /**
     * @param vpnSiteLink Id of the connected vpn site link.
     * @return builder
     */
    inline def vpnSiteLink(args: Endofunction[com.pulumi.azurenative.network.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.network.inputs.VpnSiteLinkConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.network.inputs.SubResourceArgs.builder
      builder.vpnSiteLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.network.inputs.WebApplicationFirewallCustomRuleArgs.Builder)
    /**
     * @param groupByUserSession List of user session identifier group by clauses.
     * @return builder
     */
    inline def groupByUserSession(args: Endofunction[com.pulumi.azurenative.network.inputs.GroupByUserSessionArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.WebApplicationFirewallCustomRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.GroupByUserSessionArgs.builder
      builder.groupByUserSession(args.map(_(argsBuilder).build)*)

    /**
     * @param matchConditions List of match conditions.
     * @return builder
     */
    inline def matchConditions(args: Endofunction[com.pulumi.azurenative.network.inputs.MatchConditionArgs.Builder]*):
        com.pulumi.azurenative.network.inputs.WebApplicationFirewallCustomRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.network.inputs.MatchConditionArgs.builder
      builder.matchConditions(args.map(_(argsBuilder).build)*)
