package org.ukiba.ko_pulumi
package azurenative

object engagementfabric_ext:
  extension (builder: com.pulumi.azurenative.engagementfabric.AccountArgs.Builder)
    /**
     * @param sku The SKU of the resource
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.engagementfabric.inputs.SKUArgs.Builder]):
        com.pulumi.azurenative.engagementfabric.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.engagementfabric.inputs.SKUArgs.builder
      builder.sku(args(argsBuilder).build)
