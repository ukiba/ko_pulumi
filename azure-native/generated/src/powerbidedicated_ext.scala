package org.ukiba.ko_pulumi
package azurenative

object powerbidedicated_ext:
  extension (builder: com.pulumi.azurenative.powerbidedicated.AutoScaleVCoreArgs.Builder)
    /**
     * @param sku The SKU of the auto scale v-core resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.powerbidedicated.inputs.AutoScaleVCoreSkuArgs.Builder]):
        com.pulumi.azurenative.powerbidedicated.AutoScaleVCoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerbidedicated.inputs.AutoScaleVCoreSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.powerbidedicated.CapacityDetailsArgs.Builder)
    /**
     * @param administration A collection of Dedicated capacity administrators
     * @return builder
     */
    inline def administration(args: Endofunction[com.pulumi.azurenative.powerbidedicated.inputs.DedicatedCapacityAdministratorsArgs.Builder]):
        com.pulumi.azurenative.powerbidedicated.CapacityDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerbidedicated.inputs.DedicatedCapacityAdministratorsArgs.builder
      builder.administration(args(argsBuilder).build)

    /**
     * @param sku The SKU of the PowerBI Dedicated capacity resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.powerbidedicated.inputs.CapacitySkuArgs.Builder]):
        com.pulumi.azurenative.powerbidedicated.CapacityDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerbidedicated.inputs.CapacitySkuArgs.builder
      builder.sku(args(argsBuilder).build)
