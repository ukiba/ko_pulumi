package org.ukiba.ko_pulumi
package azurenative

object codesigning_ext:
  extension (builder: com.pulumi.azurenative.codesigning.CodeSigningAccountArgs.Builder)
    /**
     * @param sku SKU of the artifact signing account.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.codesigning.inputs.AccountSkuArgs.Builder]):
        com.pulumi.azurenative.codesigning.CodeSigningAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.codesigning.inputs.AccountSkuArgs.builder
      builder.sku(args(argsBuilder).build)
