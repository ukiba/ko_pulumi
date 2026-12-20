package org.ukiba.ko_pulumi
package azurenative

object machinelearning_ext:
  extension (builder: com.pulumi.azurenative.machinelearning.WorkspaceArgs.Builder)
    /**
     * @param sku The sku of the workspace.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearning.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.machinelearning.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearning.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)
