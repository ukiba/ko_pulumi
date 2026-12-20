package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object devopsinfrastructure:
  object DevopsinfrastructureFunctions:
    /**
     * Get a Pool
     * 
     * Uses Azure REST API version 2025-01-21.
     * 
     * Other available API versions: 2023-10-30-preview, 2023-12-13-preview, 2024-03-26-preview, 2024-04-04-preview, 2024-10-19, 2025-09-20, 2026-04-17-preview, 2026-06-02, 2026-07-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devopsinfrastructure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPool(args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.inputs.GetPoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devopsinfrastructure.outputs.GetPoolResult] =
      val argsBuilder = com.pulumi.azurenative.devopsinfrastructure.inputs.GetPoolArgs.builder
      com.pulumi.azurenative.devopsinfrastructure.DevopsinfrastructureFunctions.getPool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Pool
     * 
     * Uses Azure REST API version 2025-01-21.
     * 
     * Other available API versions: 2023-10-30-preview, 2023-12-13-preview, 2024-03-26-preview, 2024-04-04-preview, 2024-10-19, 2025-09-20, 2026-04-17-preview, 2026-06-02, 2026-07-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devopsinfrastructure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPoolPlain(args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.inputs.GetPoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devopsinfrastructure.outputs.GetPoolResult] =
      val argsBuilder = com.pulumi.azurenative.devopsinfrastructure.inputs.GetPoolPlainArgs.builder
      com.pulumi.azurenative.devopsinfrastructure.DevopsinfrastructureFunctions.getPoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Concrete tracked resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2025-01-21. In version 2.x of the Azure Native provider, it used API version 2023-10-30-preview.
   * 
   * Other available API versions: 2023-10-30-preview, 2023-12-13-preview, 2024-03-26-preview, 2024-04-04-preview, 2024-10-19, 2025-09-20, 2026-04-17-preview, 2026-06-02, 2026-07-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devopsinfrastructure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Pool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.PoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devopsinfrastructure.PoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devopsinfrastructure.Pool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
