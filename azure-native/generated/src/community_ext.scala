package org.ukiba.ko_pulumi
package azurenative

object community_ext:
  extension (builder: com.pulumi.azurenative.community.CommunityTrainingArgs.Builder)
    /**
     * @param identityConfiguration The identity configuration of the Community Training resource
     * @return builder
     */
    inline def identityConfiguration(args: Endofunction[com.pulumi.azurenative.community.inputs.IdentityConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.community.CommunityTrainingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.community.inputs.IdentityConfigurationPropertiesArgs.builder
      builder.identityConfiguration(args(argsBuilder).build)

    /**
     * @param sku The SKU (Stock Keeping Unit) assigned to this resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.community.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.community.CommunityTrainingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.community.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)
