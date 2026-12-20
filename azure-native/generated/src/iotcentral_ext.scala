package org.ukiba.ko_pulumi
package azurenative

object iotcentral_ext:
  extension (builder: com.pulumi.azurenative.iotcentral.AppArgs.Builder)
    /**
     * @param identity The managed identities for the IoT Central application.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.iotcentral.inputs.SystemAssignedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.iotcentral.AppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotcentral.inputs.SystemAssignedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkRuleSets Network Rule Set Properties of this IoT Central application.
     * @return builder
     */
    inline def networkRuleSets(args: Endofunction[com.pulumi.azurenative.iotcentral.inputs.NetworkRuleSetsArgs.Builder]):
        com.pulumi.azurenative.iotcentral.AppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotcentral.inputs.NetworkRuleSetsArgs.builder
      builder.networkRuleSets(args(argsBuilder).build)

    /**
     * @param sku A valid instance SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.iotcentral.inputs.AppSkuInfoArgs.Builder]):
        com.pulumi.azurenative.iotcentral.AppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotcentral.inputs.AppSkuInfoArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotcentral.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.iotcentral.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.iotcentral.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotcentral.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotcentral.inputs.NetworkRuleSetsArgs.Builder)
    /**
     * @param ipRules List of IP rules.
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.iotcentral.inputs.NetworkRuleSetIpRuleArgs.Builder]*):
        com.pulumi.azurenative.iotcentral.inputs.NetworkRuleSetsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iotcentral.inputs.NetworkRuleSetIpRuleArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)
