package org.ukiba.ko_pulumi
package azurenative

object servicelinker_ext:
  extension (builder: com.pulumi.azurenative.servicelinker.ConnectorArgs.Builder)
    /**
     * @param configurationInfo The connection information consumed by applications, including secrets, connection strings.
     * @return builder
     */
    inline def configurationInfo(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.ConfigurationInfoArgs.Builder]):
        com.pulumi.azurenative.servicelinker.ConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.ConfigurationInfoArgs.builder
      builder.configurationInfo(args(argsBuilder).build)

    /**
     * @param publicNetworkSolution The network solution.
     * @return builder
     */
    inline def publicNetworkSolution(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.PublicNetworkSolutionArgs.Builder]):
        com.pulumi.azurenative.servicelinker.ConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.PublicNetworkSolutionArgs.builder
      builder.publicNetworkSolution(args(argsBuilder).build)

    /**
     * @param secretStore An option to store secret value in secure place
     * @return builder
     */
    inline def secretStore(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.SecretStoreArgs.Builder]):
        com.pulumi.azurenative.servicelinker.ConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.SecretStoreArgs.builder
      builder.secretStore(args(argsBuilder).build)

    /**
     * @param vNetSolution The VNet solution.
     * @return builder
     */
    inline def vNetSolution(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.VNetSolutionArgs.Builder]):
        com.pulumi.azurenative.servicelinker.ConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.VNetSolutionArgs.builder
      builder.vNetSolution(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicelinker.ConnectorDryrunArgs.Builder)
    /**
     * @param parameters The parameters of the dryrun
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.CreateOrUpdateDryrunParametersArgs.Builder]):
        com.pulumi.azurenative.servicelinker.ConnectorDryrunArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.CreateOrUpdateDryrunParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicelinker.LinkerArgs.Builder)
    /**
     * @param configurationInfo The connection information consumed by applications, including secrets, connection strings.
     * @return builder
     */
    inline def configurationInfo(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.ConfigurationInfoArgs.Builder]):
        com.pulumi.azurenative.servicelinker.LinkerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.ConfigurationInfoArgs.builder
      builder.configurationInfo(args(argsBuilder).build)

    /**
     * @param publicNetworkSolution The network solution.
     * @return builder
     */
    inline def publicNetworkSolution(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.PublicNetworkSolutionArgs.Builder]):
        com.pulumi.azurenative.servicelinker.LinkerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.PublicNetworkSolutionArgs.builder
      builder.publicNetworkSolution(args(argsBuilder).build)

    /**
     * @param secretStore An option to store secret value in secure place
     * @return builder
     */
    inline def secretStore(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.SecretStoreArgs.Builder]):
        com.pulumi.azurenative.servicelinker.LinkerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.SecretStoreArgs.builder
      builder.secretStore(args(argsBuilder).build)

    /**
     * @param vNetSolution The VNet solution.
     * @return builder
     */
    inline def vNetSolution(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.VNetSolutionArgs.Builder]):
        com.pulumi.azurenative.servicelinker.LinkerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.VNetSolutionArgs.builder
      builder.vNetSolution(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicelinker.LinkerDryrunArgs.Builder)
    /**
     * @param parameters The parameters of the dryrun
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.CreateOrUpdateDryrunParametersArgs.Builder]):
        com.pulumi.azurenative.servicelinker.LinkerDryrunArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.CreateOrUpdateDryrunParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicelinker.inputs.AzureResourceArgs.Builder)
    /**
     * @param resourceProperties The azure resource connection related properties.
     * @return builder
     */
    inline def resourceProperties(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.AzureKeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.servicelinker.inputs.AzureResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.AzureKeyVaultPropertiesArgs.builder
      builder.resourceProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicelinker.inputs.ConfigurationInfoArgs.Builder)
    /**
     * @param configurationStore An option to store configuration into different place
     * @return builder
     */
    inline def configurationStore(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.ConfigurationStoreArgs.Builder]):
        com.pulumi.azurenative.servicelinker.inputs.ConfigurationInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.ConfigurationStoreArgs.builder
      builder.configurationStore(args(argsBuilder).build)

    /**
     * @param daprProperties Indicates some additional properties for dapr client type
     * @return builder
     */
    inline def daprProperties(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.DaprPropertiesArgs.Builder]):
        com.pulumi.azurenative.servicelinker.inputs.ConfigurationInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.DaprPropertiesArgs.builder
      builder.daprProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicelinker.inputs.CreateOrUpdateDryrunParametersArgs.Builder)
    /**
     * @param configurationInfo The connection information consumed by applications, including secrets, connection strings.
     * @return builder
     */
    inline def configurationInfo(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.ConfigurationInfoArgs.Builder]):
        com.pulumi.azurenative.servicelinker.inputs.CreateOrUpdateDryrunParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.ConfigurationInfoArgs.builder
      builder.configurationInfo(args(argsBuilder).build)

    /**
     * @param publicNetworkSolution The network solution.
     * @return builder
     */
    inline def publicNetworkSolution(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.PublicNetworkSolutionArgs.Builder]):
        com.pulumi.azurenative.servicelinker.inputs.CreateOrUpdateDryrunParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.PublicNetworkSolutionArgs.builder
      builder.publicNetworkSolution(args(argsBuilder).build)

    /**
     * @param secretStore An option to store secret value in secure place
     * @return builder
     */
    inline def secretStore(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.SecretStoreArgs.Builder]):
        com.pulumi.azurenative.servicelinker.inputs.CreateOrUpdateDryrunParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.SecretStoreArgs.builder
      builder.secretStore(args(argsBuilder).build)

    /**
     * @param vNetSolution The VNet solution.
     * @return builder
     */
    inline def vNetSolution(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.VNetSolutionArgs.Builder]):
        com.pulumi.azurenative.servicelinker.inputs.CreateOrUpdateDryrunParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.VNetSolutionArgs.builder
      builder.vNetSolution(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicelinker.inputs.DaprPropertiesArgs.Builder)
    /**
     * @param metadata Additional dapr metadata
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.DaprMetadataArgs.Builder]*):
        com.pulumi.azurenative.servicelinker.inputs.DaprPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicelinker.inputs.DaprMetadataArgs.builder
      builder.metadata(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicelinker.inputs.PublicNetworkSolutionArgs.Builder)
    /**
     * @param firewallRules Describe firewall rules of target service to make sure source application could connect to the target.
     * @return builder
     */
    inline def firewallRules(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.FirewallRulesArgs.Builder]):
        com.pulumi.azurenative.servicelinker.inputs.PublicNetworkSolutionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.FirewallRulesArgs.builder
      builder.firewallRules(args(argsBuilder).build)
