package org.ukiba.ko_pulumi
package azurenative

object healthbot_ext:
  extension (builder: com.pulumi.azurenative.healthbot.BotArgs.Builder)
    /**
     * @param identity The identity of the Azure Health Bot.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.healthbot.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.healthbot.BotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthbot.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The set of properties specific to Azure Health Bot resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.healthbot.inputs.HealthBotPropertiesArgs.Builder]):
        com.pulumi.azurenative.healthbot.BotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthbot.inputs.HealthBotPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku SKU of the Azure Health Bot.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.healthbot.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.healthbot.BotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthbot.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.healthbot.inputs.HealthBotPropertiesArgs.Builder)
    /**
     * @param keyVaultProperties KeyVault properties for the resource encryption.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.healthbot.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.healthbot.inputs.HealthBotPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthbot.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)
