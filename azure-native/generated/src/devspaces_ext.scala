package org.ukiba.ko_pulumi
package azurenative

object devspaces_ext:
  extension (builder: com.pulumi.azurenative.devspaces.ControllerArgs.Builder)
    /**
     * @param sku Model representing SKU for Azure Dev Spaces Controller.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.devspaces.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.devspaces.ControllerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devspaces.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)
