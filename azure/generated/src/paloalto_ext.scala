package org.ukiba.ko_pulumi
package azure

object paloalto_ext:
  extension (builder: com.pulumi.azure.paloalto.LocalRulestackRuleArgs.Builder)
    /**
     * @param category A `category` block as defined below.
     * @return builder
     */
    inline def category(args: Endofunction[com.pulumi.azure.paloalto.inputs.LocalRulestackRuleCategoryArgs.Builder]):
        com.pulumi.azure.paloalto.LocalRulestackRuleArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.LocalRulestackRuleCategoryArgs.builder
      builder.category(args(argsBuilder).build)

    /**
     * @param destination One or more `destination` blocks as defined below.
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azure.paloalto.inputs.LocalRulestackRuleDestinationArgs.Builder]):
        com.pulumi.azure.paloalto.LocalRulestackRuleArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.LocalRulestackRuleDestinationArgs.builder
      builder.destination(args(argsBuilder).build)

    /**
     * @param source One or more `source` blocks as defined below.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azure.paloalto.inputs.LocalRulestackRuleSourceArgs.Builder]):
        com.pulumi.azure.paloalto.LocalRulestackRuleArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.LocalRulestackRuleSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.NextGenerationFirewallVirtualHubLocalRulestackArgs.Builder)
    /**
     * @param destinationNats One or more `destinationNat` blocks as defined below.
     * @return builder
     */
    inline def destinationNats(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDestinationNatArgs.Builder]*):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualHubLocalRulestackArgs.Builder =
      def argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDestinationNatArgs.builder
      builder.destinationNats(args.map(_(argsBuilder).build)*)

    /**
     * @param dnsSettings A `dnsSettings` block as defined below.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDnsSettingsArgs.Builder]):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualHubLocalRulestackArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param networkProfile A `networkProfile` block as defined below.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackNetworkProfileArgs.Builder]):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualHubLocalRulestackArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.NextGenerationFirewallVirtualHubPanoramaArgs.Builder)
    /**
     * @param destinationNats One or more `destinationNat` blocks as defined below.
     * @return builder
     */
    inline def destinationNats(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDestinationNatArgs.Builder]*):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualHubPanoramaArgs.Builder =
      def argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDestinationNatArgs.builder
      builder.destinationNats(args.map(_(argsBuilder).build)*)

    /**
     * @param dnsSettings A `dnsSettings` block as defined below.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDnsSettingsArgs.Builder]):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualHubPanoramaArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param networkProfile A `networkProfile` block as defined below.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaNetworkProfileArgs.Builder]):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualHubPanoramaArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.NextGenerationFirewallVirtualHubStrataCloudManagerArgs.Builder)
    /**
     * @param destinationNats One or more `destinationNat` blocks as defined below.
     * @return builder
     */
    inline def destinationNats(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDestinationNatArgs.Builder]*):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualHubStrataCloudManagerArgs.Builder =
      def argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDestinationNatArgs.builder
      builder.destinationNats(args.map(_(argsBuilder).build)*)

    /**
     * @param dnsSettings A `dnsSettings` block as defined below.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDnsSettingsArgs.Builder]):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualHubStrataCloudManagerArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param identity A `identity` block as defined below.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerIdentityArgs.Builder]):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualHubStrataCloudManagerArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkProfile A `networkProfile` block as defined below.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerNetworkProfileArgs.Builder]):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualHubStrataCloudManagerArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.NextGenerationFirewallVirtualNetworkLocalRulestackArgs.Builder)
    /**
     * @param destinationNats One or more `destinationNat` blocks as defined below.
     * @return builder
     */
    inline def destinationNats(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDestinationNatArgs.Builder]*):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualNetworkLocalRulestackArgs.Builder =
      def argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDestinationNatArgs.builder
      builder.destinationNats(args.map(_(argsBuilder).build)*)

    /**
     * @param dnsSettings A `dnsSettings` block as defined below.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDnsSettingsArgs.Builder]):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualNetworkLocalRulestackArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param networkProfile A `networkProfile` block as defined below.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackNetworkProfileArgs.Builder]):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualNetworkLocalRulestackArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.NextGenerationFirewallVirtualNetworkPanoramaArgs.Builder)
    /**
     * @param destinationNats One or more `destinationNat` blocks as defined below.
     * @return builder
     */
    inline def destinationNats(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDestinationNatArgs.Builder]*):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualNetworkPanoramaArgs.Builder =
      def argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDestinationNatArgs.builder
      builder.destinationNats(args.map(_(argsBuilder).build)*)

    /**
     * @param dnsSettings A `dnsSettings` block as defined below.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDnsSettingsArgs.Builder]):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualNetworkPanoramaArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param networkProfile A `networkProfile` block as defined below.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaNetworkProfileArgs.Builder]):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualNetworkPanoramaArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.NextGenerationFirewallVirtualNetworkStrataCloudManagerArgs.Builder)
    /**
     * @param destinationNats One or more `destinationNat` blocks as defined below.
     * @return builder
     */
    inline def destinationNats(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDestinationNatArgs.Builder]*):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualNetworkStrataCloudManagerArgs.Builder =
      def argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDestinationNatArgs.builder
      builder.destinationNats(args.map(_(argsBuilder).build)*)

    /**
     * @param dnsSettings A `dnsSettings` block as defined below.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDnsSettingsArgs.Builder]):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualNetworkStrataCloudManagerArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param identity An `identity` block as defined below.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerIdentityArgs.Builder]):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualNetworkStrataCloudManagerArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkProfile A `networkProfile` block as defined below.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerNetworkProfileArgs.Builder]):
        com.pulumi.azure.paloalto.NextGenerationFirewallVirtualNetworkStrataCloudManagerArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.inputs.LocalRulestackRuleState.Builder)
    /**
     * @param category A `category` block as defined below.
     * @return builder
     */
    inline def category(args: Endofunction[com.pulumi.azure.paloalto.inputs.LocalRulestackRuleCategoryArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.LocalRulestackRuleState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.LocalRulestackRuleCategoryArgs.builder
      builder.category(args(argsBuilder).build)

    /**
     * @param destination One or more `destination` blocks as defined below.
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azure.paloalto.inputs.LocalRulestackRuleDestinationArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.LocalRulestackRuleState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.LocalRulestackRuleDestinationArgs.builder
      builder.destination(args(argsBuilder).build)

    /**
     * @param source One or more `source` blocks as defined below.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azure.paloalto.inputs.LocalRulestackRuleSourceArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.LocalRulestackRuleState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.LocalRulestackRuleSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDestinationNatArgs.Builder)
    /**
     * @param backendConfig A `backendConfig` block as defined above.
     * @return builder
     */
    inline def backendConfig(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDestinationNatBackendConfigArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDestinationNatArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDestinationNatBackendConfigArgs.builder
      builder.backendConfig(args(argsBuilder).build)

    /**
     * @param frontendConfig A `frontendConfig` block as defined below.
     * @return builder
     */
    inline def frontendConfig(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDestinationNatFrontendConfigArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDestinationNatArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDestinationNatFrontendConfigArgs.builder
      builder.frontendConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackState.Builder)
    /**
     * @param destinationNats One or more `destinationNat` blocks as defined below.
     * @return builder
     */
    inline def destinationNats(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDestinationNatArgs.Builder]*):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackState.Builder =
      def argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDestinationNatArgs.builder
      builder.destinationNats(args.map(_(argsBuilder).build)*)

    /**
     * @param dnsSettings A `dnsSettings` block as defined below.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDnsSettingsArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param networkProfile A `networkProfile` block as defined below.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackNetworkProfileArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubLocalRulestackNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDestinationNatArgs.Builder)
    /**
     * @param backendConfig A `backendConfig` block as defined above.
     * @return builder
     */
    inline def backendConfig(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDestinationNatBackendConfigArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDestinationNatArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDestinationNatBackendConfigArgs.builder
      builder.backendConfig(args(argsBuilder).build)

    /**
     * @param frontendConfig A `frontendConfig` block as defined below.
     * @return builder
     */
    inline def frontendConfig(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDestinationNatFrontendConfigArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDestinationNatArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDestinationNatFrontendConfigArgs.builder
      builder.frontendConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaState.Builder)
    /**
     * @param destinationNats One or more `destinationNat` blocks as defined below.
     * @return builder
     */
    inline def destinationNats(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDestinationNatArgs.Builder]*):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaState.Builder =
      def argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDestinationNatArgs.builder
      builder.destinationNats(args.map(_(argsBuilder).build)*)

    /**
     * @param dnsSettings A `dnsSettings` block as defined below.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDnsSettingsArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param networkProfile A `networkProfile` block as defined below.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaNetworkProfileArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    inline def panoramas(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaPanoramaArgs.Builder]*):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaState.Builder =
      def argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubPanoramaPanoramaArgs.builder
      builder.panoramas(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDestinationNatArgs.Builder)
    /**
     * @param backendConfig One or more `backendConfig` block as defined below.
     * @return builder
     */
    inline def backendConfig(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDestinationNatBackendConfigArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDestinationNatArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDestinationNatBackendConfigArgs.builder
      builder.backendConfig(args(argsBuilder).build)

    /**
     * @param frontendConfig One or more `frontendConfig` block as defined below.
     * @return builder
     */
    inline def frontendConfig(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDestinationNatFrontendConfigArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDestinationNatArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDestinationNatFrontendConfigArgs.builder
      builder.frontendConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerState.Builder)
    /**
     * @param destinationNats One or more `destinationNat` blocks as defined below.
     * @return builder
     */
    inline def destinationNats(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDestinationNatArgs.Builder]*):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerState.Builder =
      def argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDestinationNatArgs.builder
      builder.destinationNats(args.map(_(argsBuilder).build)*)

    /**
     * @param dnsSettings A `dnsSettings` block as defined below.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDnsSettingsArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param identity A `identity` block as defined below.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerIdentityArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkProfile A `networkProfile` block as defined below.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerNetworkProfileArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualHubStrataCloudManagerNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDestinationNatArgs.Builder)
    /**
     * @param backendConfig A `backendConfig` block as defined above.
     * @return builder
     */
    inline def backendConfig(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDestinationNatBackendConfigArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDestinationNatArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDestinationNatBackendConfigArgs.builder
      builder.backendConfig(args(argsBuilder).build)

    /**
     * @param frontendConfig A `frontendConfig` block as defined below.
     * @return builder
     */
    inline def frontendConfig(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDestinationNatFrontendConfigArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDestinationNatArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDestinationNatFrontendConfigArgs.builder
      builder.frontendConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackNetworkProfileArgs.Builder)
    /**
     * @param vnetConfiguration A `vnetConfiguration` block as defined below.
     * @return builder
     */
    inline def vnetConfiguration(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackNetworkProfileVnetConfigurationArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackNetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackNetworkProfileVnetConfigurationArgs.builder
      builder.vnetConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackState.Builder)
    /**
     * @param destinationNats One or more `destinationNat` blocks as defined below.
     * @return builder
     */
    inline def destinationNats(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDestinationNatArgs.Builder]*):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackState.Builder =
      def argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDestinationNatArgs.builder
      builder.destinationNats(args.map(_(argsBuilder).build)*)

    /**
     * @param dnsSettings A `dnsSettings` block as defined below.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDnsSettingsArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param networkProfile A `networkProfile` block as defined below.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackNetworkProfileArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkLocalRulestackNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDestinationNatArgs.Builder)
    /**
     * @param backendConfig A `backendConfig` block as defined above.
     * @return builder
     */
    inline def backendConfig(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDestinationNatBackendConfigArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDestinationNatArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDestinationNatBackendConfigArgs.builder
      builder.backendConfig(args(argsBuilder).build)

    /**
     * @param frontendConfig A `frontendConfig` block as defined below.
     * @return builder
     */
    inline def frontendConfig(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDestinationNatFrontendConfigArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDestinationNatArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDestinationNatFrontendConfigArgs.builder
      builder.frontendConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaNetworkProfileArgs.Builder)
    /**
     * @param vnetConfiguration A `vnetConfiguration` block as defined below.
     * @return builder
     */
    inline def vnetConfiguration(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaNetworkProfileVnetConfigurationArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaNetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaNetworkProfileVnetConfigurationArgs.builder
      builder.vnetConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaState.Builder)
    /**
     * @param destinationNats One or more `destinationNat` blocks as defined below.
     * @return builder
     */
    inline def destinationNats(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDestinationNatArgs.Builder]*):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaState.Builder =
      def argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDestinationNatArgs.builder
      builder.destinationNats(args.map(_(argsBuilder).build)*)

    /**
     * @param dnsSettings A `dnsSettings` block as defined below.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDnsSettingsArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param networkProfile A `networkProfile` block as defined below.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaNetworkProfileArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param panoramas A `panorama` block as defined below.
     * @return builder
     */
    inline def panoramas(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaPanoramaArgs.Builder]*):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaState.Builder =
      def argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkPanoramaPanoramaArgs.builder
      builder.panoramas(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDestinationNatArgs.Builder)
    /**
     * @param backendConfig One or more `backendConfig` block as defined below.
     * @return builder
     */
    inline def backendConfig(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDestinationNatBackendConfigArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDestinationNatArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDestinationNatBackendConfigArgs.builder
      builder.backendConfig(args(argsBuilder).build)

    /**
     * @param frontendConfig One or more `frontendConfig` block as defined below.
     * @return builder
     */
    inline def frontendConfig(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDestinationNatFrontendConfigArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDestinationNatArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDestinationNatFrontendConfigArgs.builder
      builder.frontendConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerNetworkProfileArgs.Builder)
    /**
     * @param vnetConfiguration A `vnetConfiguration` block as defined below.
     * @return builder
     */
    inline def vnetConfiguration(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerNetworkProfileVnetConfigurationArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerNetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerNetworkProfileVnetConfigurationArgs.builder
      builder.vnetConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerState.Builder)
    /**
     * @param destinationNats One or more `destinationNat` blocks as defined below.
     * @return builder
     */
    inline def destinationNats(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDestinationNatArgs.Builder]*):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerState.Builder =
      def argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDestinationNatArgs.builder
      builder.destinationNats(args.map(_(argsBuilder).build)*)

    /**
     * @param dnsSettings A `dnsSettings` block as defined below.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDnsSettingsArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param identity An `identity` block as defined below.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerIdentityArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkProfile A `networkProfile` block as defined below.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerNetworkProfileArgs.Builder]):
        com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerState.Builder =
      val argsBuilder = com.pulumi.azure.paloalto.inputs.NextGenerationFirewallVirtualNetworkStrataCloudManagerNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)
