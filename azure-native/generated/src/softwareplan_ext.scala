package org.ukiba.ko_pulumi
package azurenative

object softwareplan_ext:
  extension (builder: com.pulumi.azurenative.softwareplan.HybridUseBenefitArgs.Builder)
    /**
     * @param sku Hybrid use benefit SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.softwareplan.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.softwareplan.HybridUseBenefitArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.softwareplan.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)
