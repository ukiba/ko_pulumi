package org.ukiba.ko_pulumi
package azurenative

object weightsandbiases_ext:
  extension (builder: com.pulumi.azurenative.weightsandbiases.InstanceArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.weightsandbiases.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.weightsandbiases.InstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.weightsandbiases.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.weightsandbiases.inputs.InstancePropertiesArgs.Builder]):
        com.pulumi.azurenative.weightsandbiases.InstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.weightsandbiases.inputs.InstancePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.weightsandbiases.inputs.InstancePropertiesArgs.Builder)
    /**
     * @param marketplace Marketplace details of the resource.
     * @return builder
     */
    inline def marketplace(args: Endofunction[com.pulumi.azurenative.weightsandbiases.inputs.LiftrBaseMarketplaceDetailsArgs.Builder]):
        com.pulumi.azurenative.weightsandbiases.inputs.InstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.weightsandbiases.inputs.LiftrBaseMarketplaceDetailsArgs.builder
      builder.marketplace(args(argsBuilder).build)

    /**
     * @param partnerProperties partner properties
     * @return builder
     */
    inline def partnerProperties(args: Endofunction[com.pulumi.azurenative.weightsandbiases.inputs.PartnerPropertiesArgs.Builder]):
        com.pulumi.azurenative.weightsandbiases.inputs.InstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.weightsandbiases.inputs.PartnerPropertiesArgs.builder
      builder.partnerProperties(args(argsBuilder).build)

    /**
     * @param singleSignOnProperties Single sign-on properties
     * @return builder
     */
    inline def singleSignOnProperties(args: Endofunction[com.pulumi.azurenative.weightsandbiases.inputs.LiftrBaseSingleSignOnPropertiesV2Args.Builder]):
        com.pulumi.azurenative.weightsandbiases.inputs.InstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.weightsandbiases.inputs.LiftrBaseSingleSignOnPropertiesV2Args.builder
      builder.singleSignOnProperties(args(argsBuilder).build)

    /**
     * @param user Details of the user.
     * @return builder
     */
    inline def user(args: Endofunction[com.pulumi.azurenative.weightsandbiases.inputs.LiftrBaseUserDetailsArgs.Builder]):
        com.pulumi.azurenative.weightsandbiases.inputs.InstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.weightsandbiases.inputs.LiftrBaseUserDetailsArgs.builder
      builder.user(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.weightsandbiases.inputs.LiftrBaseMarketplaceDetailsArgs.Builder)
    /**
     * @param offerDetails Offer details for the marketplace that is selected by the user
     * @return builder
     */
    inline def offerDetails(args: Endofunction[com.pulumi.azurenative.weightsandbiases.inputs.LiftrBaseOfferDetailsArgs.Builder]):
        com.pulumi.azurenative.weightsandbiases.inputs.LiftrBaseMarketplaceDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.weightsandbiases.inputs.LiftrBaseOfferDetailsArgs.builder
      builder.offerDetails(args(argsBuilder).build)
