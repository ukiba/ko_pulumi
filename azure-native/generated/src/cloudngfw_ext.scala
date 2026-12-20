package org.ukiba.ko_pulumi
package azurenative

object cloudngfw_ext:
  extension (builder: com.pulumi.azurenative.cloudngfw.FirewallArgs.Builder)
    /**
     * @param associatedRulestack Associated Rulestack
     * @return builder
     */
    inline def associatedRulestack(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.RulestackDetailsArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.FirewallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.RulestackDetailsArgs.builder
      builder.associatedRulestack(args(argsBuilder).build)

    /**
     * @param dnsSettings DNS settings for Firewall
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.DNSSettingsArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.FirewallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.DNSSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param frontEndSettings Frontend settings for Firewall
     * @return builder
     */
    inline def frontEndSettings(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.FrontendSettingArgs.Builder]*):
        com.pulumi.azurenative.cloudngfw.FirewallArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.FrontendSettingArgs.builder
      builder.frontEndSettings(args.map(_(argsBuilder).build)*)

    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.AzureResourceManagerManagedIdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.FirewallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.AzureResourceManagerManagedIdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param marketplaceDetails Marketplace details
     * @return builder
     */
    inline def marketplaceDetails(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.MarketplaceDetailsArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.FirewallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.MarketplaceDetailsArgs.builder
      builder.marketplaceDetails(args(argsBuilder).build)

    /**
     * @param networkProfile Network settings
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.FirewallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param panoramaConfig Panorama Configuration
     * @return builder
     */
    inline def panoramaConfig(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.PanoramaConfigArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.FirewallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.PanoramaConfigArgs.builder
      builder.panoramaConfig(args(argsBuilder).build)

    /**
     * @param planData Billing plan information.
     * @return builder
     */
    inline def planData(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.PlanDataArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.FirewallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.PlanDataArgs.builder
      builder.planData(args(argsBuilder).build)

    /**
     * @param strataCloudManagerConfig Strata Cloud Manager Configuration, only applicable if Strata Cloud Manager is selected.
     * @return builder
     */
    inline def strataCloudManagerConfig(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.StrataCloudManagerConfigArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.FirewallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.StrataCloudManagerConfigArgs.builder
      builder.strataCloudManagerConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudngfw.GlobalRulestackArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.AzureResourceManagerManagedIdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.GlobalRulestackArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.AzureResourceManagerManagedIdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param securityServices Security Profile
     * @return builder
     */
    inline def securityServices(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.SecurityServicesArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.GlobalRulestackArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.SecurityServicesArgs.builder
      builder.securityServices(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudngfw.LocalRuleArgs.Builder)
    /**
     * @param category rule category
     * @return builder
     */
    inline def category(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.CategoryArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.LocalRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.CategoryArgs.builder
      builder.category(args(argsBuilder).build)

    /**
     * @param destination destination address
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.DestinationAddrArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.LocalRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.DestinationAddrArgs.builder
      builder.destination(args(argsBuilder).build)

    /**
     * @param source source address
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.SourceAddrArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.LocalRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.SourceAddrArgs.builder
      builder.source(args(argsBuilder).build)

    /**
     * @param tags tag for rule
     * @return builder
     */
    inline def tags(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.TagInfoArgs.Builder]*):
        com.pulumi.azurenative.cloudngfw.LocalRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.TagInfoArgs.builder
      builder.tags(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cloudngfw.LocalRulestackArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.AzureResourceManagerManagedIdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.LocalRulestackArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.AzureResourceManagerManagedIdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param securityServices Security Profile
     * @return builder
     */
    inline def securityServices(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.SecurityServicesArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.LocalRulestackArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.SecurityServicesArgs.builder
      builder.securityServices(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudngfw.PostRuleArgs.Builder)
    /**
     * @param category rule category
     * @return builder
     */
    inline def category(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.CategoryArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.PostRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.CategoryArgs.builder
      builder.category(args(argsBuilder).build)

    /**
     * @param destination destination address
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.DestinationAddrArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.PostRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.DestinationAddrArgs.builder
      builder.destination(args(argsBuilder).build)

    /**
     * @param source source address
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.SourceAddrArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.PostRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.SourceAddrArgs.builder
      builder.source(args(argsBuilder).build)

    /**
     * @param tags tag for rule
     * @return builder
     */
    inline def tags(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.TagInfoArgs.Builder]*):
        com.pulumi.azurenative.cloudngfw.PostRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.TagInfoArgs.builder
      builder.tags(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cloudngfw.PreRuleArgs.Builder)
    /**
     * @param category rule category
     * @return builder
     */
    inline def category(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.CategoryArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.PreRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.CategoryArgs.builder
      builder.category(args(argsBuilder).build)

    /**
     * @param destination destination address
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.DestinationAddrArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.PreRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.DestinationAddrArgs.builder
      builder.destination(args(argsBuilder).build)

    /**
     * @param source source address
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.SourceAddrArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.PreRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.SourceAddrArgs.builder
      builder.source(args(argsBuilder).build)

    /**
     * @param tags tag for rule
     * @return builder
     */
    inline def tags(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.TagInfoArgs.Builder]*):
        com.pulumi.azurenative.cloudngfw.PreRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.TagInfoArgs.builder
      builder.tags(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cloudngfw.inputs.AzureResourceManagerManagedIdentityPropertiesArgs.Builder)
    /**
     * @param userAssignedIdentities The identities assigned to this resource by the user.
     * @return builder
     */
    inline def userAssignedIdentities(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.cloudngfw.inputs.AzureResourceManagerUserAssignedIdentityArgs.Builder, com.pulumi.azurenative.cloudngfw.inputs.AzureResourceManagerUserAssignedIdentityArgs]]):
        com.pulumi.azurenative.cloudngfw.inputs.AzureResourceManagerManagedIdentityPropertiesArgs.Builder =
      builder.userAssignedIdentities(entries(MapEntries.empty(args => args(com.pulumi.azurenative.cloudngfw.inputs.AzureResourceManagerUserAssignedIdentityArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.cloudngfw.inputs.DNSSettingsArgs.Builder)
    /**
     * @param dnsServers List of IPs associated with the Firewall
     * @return builder
     */
    inline def dnsServers(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.IPAddressArgs.Builder]*):
        com.pulumi.azurenative.cloudngfw.inputs.DNSSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.IPAddressArgs.builder
      builder.dnsServers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cloudngfw.inputs.EndpointConfigurationArgs.Builder)
    /**
     * @param address Address Space
     * @return builder
     */
    inline def address(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.IPAddressArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.inputs.EndpointConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.IPAddressArgs.builder
      builder.address(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudngfw.inputs.FrontendSettingArgs.Builder)
    /**
     * @param backendConfiguration Backend configurations
     * @return builder
     */
    inline def backendConfiguration(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.EndpointConfigurationArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.inputs.FrontendSettingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.EndpointConfigurationArgs.builder
      builder.backendConfiguration(args(argsBuilder).build)

    /**
     * @param frontendConfiguration Frontend configurations
     * @return builder
     */
    inline def frontendConfiguration(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.EndpointConfigurationArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.inputs.FrontendSettingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.EndpointConfigurationArgs.builder
      builder.frontendConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudngfw.inputs.NetworkProfileArgs.Builder)
    /**
     * @param egressNatIp Egress nat IP to use
     * @return builder
     */
    inline def egressNatIp(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.IPAddressArgs.Builder]*):
        com.pulumi.azurenative.cloudngfw.inputs.NetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.IPAddressArgs.builder
      builder.egressNatIp(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIps List of IPs associated with the Firewall
     * @return builder
     */
    inline def publicIps(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.IPAddressArgs.Builder]*):
        com.pulumi.azurenative.cloudngfw.inputs.NetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.IPAddressArgs.builder
      builder.publicIps(args.map(_(argsBuilder).build)*)

    /**
     * @param vnetConfiguration Vnet configurations
     * @return builder
     */
    inline def vnetConfiguration(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.VnetConfigurationArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.inputs.NetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.VnetConfigurationArgs.builder
      builder.vnetConfiguration(args(argsBuilder).build)

    /**
     * @param vwanConfiguration Vwan configurations
     * @return builder
     */
    inline def vwanConfiguration(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.VwanConfigurationArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.inputs.NetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.VwanConfigurationArgs.builder
      builder.vwanConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudngfw.inputs.VnetConfigurationArgs.Builder)
    /**
     * @param ipOfTrustSubnetForUdr IP of trust subnet for UDR
     * @return builder
     */
    inline def ipOfTrustSubnetForUdr(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.IPAddressArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.inputs.VnetConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.IPAddressArgs.builder
      builder.ipOfTrustSubnetForUdr(args(argsBuilder).build)

    /**
     * @param trustSubnet Trust Subnet
     * @return builder
     */
    inline def trustSubnet(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.IPAddressSpaceArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.inputs.VnetConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.IPAddressSpaceArgs.builder
      builder.trustSubnet(args(argsBuilder).build)

    /**
     * @param unTrustSubnet Untrust Subnet
     * @return builder
     */
    inline def unTrustSubnet(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.IPAddressSpaceArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.inputs.VnetConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.IPAddressSpaceArgs.builder
      builder.unTrustSubnet(args(argsBuilder).build)

    /**
     * @param vnet Azure Virtual Network
     * @return builder
     */
    inline def vnet(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.IPAddressSpaceArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.inputs.VnetConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.IPAddressSpaceArgs.builder
      builder.vnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudngfw.inputs.VwanConfigurationArgs.Builder)
    /**
     * @param ipOfTrustSubnetForUdr IP of trust subnet for UDR
     * @return builder
     */
    inline def ipOfTrustSubnetForUdr(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.IPAddressArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.inputs.VwanConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.IPAddressArgs.builder
      builder.ipOfTrustSubnetForUdr(args(argsBuilder).build)

    /**
     * @param trustSubnet Trust Subnet
     * @return builder
     */
    inline def trustSubnet(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.IPAddressSpaceArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.inputs.VwanConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.IPAddressSpaceArgs.builder
      builder.trustSubnet(args(argsBuilder).build)

    /**
     * @param unTrustSubnet Untrust Subnet
     * @return builder
     */
    inline def unTrustSubnet(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.IPAddressSpaceArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.inputs.VwanConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.IPAddressSpaceArgs.builder
      builder.unTrustSubnet(args(argsBuilder).build)

    /**
     * @param vHub vHub Address
     * @return builder
     */
    inline def vHub(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.IPAddressSpaceArgs.Builder]):
        com.pulumi.azurenative.cloudngfw.inputs.VwanConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.IPAddressSpaceArgs.builder
      builder.vHub(args(argsBuilder).build)
