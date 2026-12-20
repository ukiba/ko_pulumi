package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object fabric:
  /**
   * Fabric Capacity resource
   * 
   * Uses Azure REST API version 2023-11-01. In version 2.x of the Azure Native provider, it used API version 2023-11-01.
   * 
   * Other available API versions: 2025-01-15-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FabricCapacity(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.fabric.FabricCapacityArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.fabric.FabricCapacityArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.fabric.FabricCapacity(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object FabricFunctions:
    /**
     * Get a FabricCapacity
     * 
     * Uses Azure REST API version 2023-11-01.
     * 
     * Other available API versions: 2025-01-15-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFabricCapacity(args: Endofunction[com.pulumi.azurenative.fabric.inputs.GetFabricCapacityArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.fabric.outputs.GetFabricCapacityResult] =
      val argsBuilder = com.pulumi.azurenative.fabric.inputs.GetFabricCapacityArgs.builder
      com.pulumi.azurenative.fabric.FabricFunctions.getFabricCapacity(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a FabricCapacity
     * 
     * Uses Azure REST API version 2023-11-01.
     * 
     * Other available API versions: 2025-01-15-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFabricCapacityPlain(args: Endofunction[com.pulumi.azurenative.fabric.inputs.GetFabricCapacityPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.fabric.outputs.GetFabricCapacityResult] =
      val argsBuilder = com.pulumi.azurenative.fabric.inputs.GetFabricCapacityPlainArgs.builder
      com.pulumi.azurenative.fabric.FabricFunctions.getFabricCapacityPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
