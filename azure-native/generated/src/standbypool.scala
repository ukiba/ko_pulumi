package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object standbypool:
  /**
   * A StandbyContainerGroupPoolResource.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2023-12-01-preview.
   * 
   * Other available API versions: 2023-12-01-preview, 2024-03-01-preview, 2025-03-01, 2025-10-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native standbypool [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StandbyContainerGroupPool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.standbypool.StandbyContainerGroupPoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.standbypool.StandbyContainerGroupPoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.standbypool.StandbyContainerGroupPool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A StandbyVirtualMachinePoolResource.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2023-12-01-preview.
   * 
   * Other available API versions: 2023-12-01-preview, 2024-03-01-preview, 2025-03-01, 2025-10-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native standbypool [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StandbyVirtualMachinePool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.standbypool.StandbyVirtualMachinePoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.standbypool.StandbyVirtualMachinePoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.standbypool.StandbyVirtualMachinePool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object StandbypoolFunctions:
    /**
     * Get a StandbyContainerGroupPoolResource
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-12-01-preview, 2024-03-01-preview, 2025-03-01, 2025-10-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native standbypool [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStandbyContainerGroupPool(args: Endofunction[com.pulumi.azurenative.standbypool.inputs.GetStandbyContainerGroupPoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.standbypool.outputs.GetStandbyContainerGroupPoolResult] =
      val argsBuilder = com.pulumi.azurenative.standbypool.inputs.GetStandbyContainerGroupPoolArgs.builder
      com.pulumi.azurenative.standbypool.StandbypoolFunctions.getStandbyContainerGroupPool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a StandbyContainerGroupPoolResource
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-12-01-preview, 2024-03-01-preview, 2025-03-01, 2025-10-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native standbypool [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStandbyContainerGroupPoolPlain(args: Endofunction[com.pulumi.azurenative.standbypool.inputs.GetStandbyContainerGroupPoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.standbypool.outputs.GetStandbyContainerGroupPoolResult] =
      val argsBuilder = com.pulumi.azurenative.standbypool.inputs.GetStandbyContainerGroupPoolPlainArgs.builder
      com.pulumi.azurenative.standbypool.StandbypoolFunctions.getStandbyContainerGroupPoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a StandbyVirtualMachinePoolResource
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-12-01-preview, 2024-03-01-preview, 2025-03-01, 2025-10-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native standbypool [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStandbyVirtualMachinePool(args: Endofunction[com.pulumi.azurenative.standbypool.inputs.GetStandbyVirtualMachinePoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.standbypool.outputs.GetStandbyVirtualMachinePoolResult] =
      val argsBuilder = com.pulumi.azurenative.standbypool.inputs.GetStandbyVirtualMachinePoolArgs.builder
      com.pulumi.azurenative.standbypool.StandbypoolFunctions.getStandbyVirtualMachinePool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a StandbyVirtualMachinePoolResource
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-12-01-preview, 2024-03-01-preview, 2025-03-01, 2025-10-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native standbypool [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStandbyVirtualMachinePoolPlain(args: Endofunction[com.pulumi.azurenative.standbypool.inputs.GetStandbyVirtualMachinePoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.standbypool.outputs.GetStandbyVirtualMachinePoolResult] =
      val argsBuilder = com.pulumi.azurenative.standbypool.inputs.GetStandbyVirtualMachinePoolPlainArgs.builder
      com.pulumi.azurenative.standbypool.StandbypoolFunctions.getStandbyVirtualMachinePoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
