package org.ukiba.ko_pulumi
package azurenative

object fabric_ext:
  extension (builder: com.pulumi.azurenative.fabric.FabricCapacityArgs.Builder)
    /**
     * @param administration The capacity administration
     * @return builder
     */
    inline def administration(args: Endofunction[com.pulumi.azurenative.fabric.inputs.CapacityAdministrationArgs.Builder]):
        com.pulumi.azurenative.fabric.FabricCapacityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.fabric.inputs.CapacityAdministrationArgs.builder
      builder.administration(args(argsBuilder).build)

    /**
     * @param sku The SKU details
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.fabric.inputs.RpSkuArgs.Builder]):
        com.pulumi.azurenative.fabric.FabricCapacityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.fabric.inputs.RpSkuArgs.builder
      builder.sku(args(argsBuilder).build)
