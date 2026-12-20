package org.ukiba.ko_pulumi
package azurenative

object analysisservices_ext:
  extension (builder: com.pulumi.azurenative.analysisservices.ServerDetailsArgs.Builder)
    /**
     * @param asAdministrators A collection of AS server administrators
     * @return builder
     */
    inline def asAdministrators(args: Endofunction[com.pulumi.azurenative.analysisservices.inputs.ServerAdministratorsArgs.Builder]):
        com.pulumi.azurenative.analysisservices.ServerDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.analysisservices.inputs.ServerAdministratorsArgs.builder
      builder.asAdministrators(args(argsBuilder).build)

    /**
     * @param gatewayDetails The gateway details configured for the AS server.
     * @return builder
     */
    inline def gatewayDetails(args: Endofunction[com.pulumi.azurenative.analysisservices.inputs.GatewayDetailsArgs.Builder]):
        com.pulumi.azurenative.analysisservices.ServerDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.analysisservices.inputs.GatewayDetailsArgs.builder
      builder.gatewayDetails(args(argsBuilder).build)

    /**
     * @param ipV4FirewallSettings The firewall settings for the AS server.
     * @return builder
     */
    inline def ipV4FirewallSettings(args: Endofunction[com.pulumi.azurenative.analysisservices.inputs.IPv4FirewallSettingsArgs.Builder]):
        com.pulumi.azurenative.analysisservices.ServerDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.analysisservices.inputs.IPv4FirewallSettingsArgs.builder
      builder.ipV4FirewallSettings(args(argsBuilder).build)

    /**
     * @param sku The SKU of the Analysis Services resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.analysisservices.inputs.ResourceSkuArgs.Builder]):
        com.pulumi.azurenative.analysisservices.ServerDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.analysisservices.inputs.ResourceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.analysisservices.inputs.IPv4FirewallSettingsArgs.Builder)
    /**
     * @param firewallRules An array of firewall rules.
     * @return builder
     */
    inline def firewallRules(args: Endofunction[com.pulumi.azurenative.analysisservices.inputs.IPv4FirewallRuleArgs.Builder]*):
        com.pulumi.azurenative.analysisservices.inputs.IPv4FirewallSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.analysisservices.inputs.IPv4FirewallRuleArgs.builder
      builder.firewallRules(args.map(_(argsBuilder).build)*)
