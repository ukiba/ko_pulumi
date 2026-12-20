package org.ukiba.ko_pulumi
package azurenative

object subscription_ext:
  extension (builder: com.pulumi.azurenative.subscription.AliasArgs.Builder)
    /**
     * @param properties Put alias request properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.subscription.inputs.PutAliasRequestPropertiesArgs.Builder]):
        com.pulumi.azurenative.subscription.AliasArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.subscription.inputs.PutAliasRequestPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.subscription.SubscriptionTarDirectoryArgs.Builder)
    /**
     * @param properties Target Directory request properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.subscription.inputs.TargetDirectoryRequestPropertiesArgs.Builder]):
        com.pulumi.azurenative.subscription.SubscriptionTarDirectoryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.subscription.inputs.TargetDirectoryRequestPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.subscription.inputs.PutAliasRequestPropertiesArgs.Builder)
    /**
     * @param additionalProperties Put alias request additional properties.
     * @return builder
     */
    inline def additionalProperties(args: Endofunction[com.pulumi.azurenative.subscription.inputs.PutAliasRequestAdditionalPropertiesArgs.Builder]):
        com.pulumi.azurenative.subscription.inputs.PutAliasRequestPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.subscription.inputs.PutAliasRequestAdditionalPropertiesArgs.builder
      builder.additionalProperties(args(argsBuilder).build)
