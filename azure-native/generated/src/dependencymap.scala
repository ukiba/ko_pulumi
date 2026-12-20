package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object dependencymap:
  object DependencymapFunctions:
    /**
     * Get a DiscoverySourceResource
     * 
     * Uses Azure REST API version 2025-01-31-preview.
     * 
     * Other available API versions: 2025-05-01-preview, 2025-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dependencymap [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDiscoverySource(args: Endofunction[com.pulumi.azurenative.dependencymap.inputs.GetDiscoverySourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dependencymap.outputs.GetDiscoverySourceResult] =
      val argsBuilder = com.pulumi.azurenative.dependencymap.inputs.GetDiscoverySourceArgs.builder
      com.pulumi.azurenative.dependencymap.DependencymapFunctions.getDiscoverySource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DiscoverySourceResource
     * 
     * Uses Azure REST API version 2025-01-31-preview.
     * 
     * Other available API versions: 2025-05-01-preview, 2025-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dependencymap [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDiscoverySourcePlain(args: Endofunction[com.pulumi.azurenative.dependencymap.inputs.GetDiscoverySourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dependencymap.outputs.GetDiscoverySourceResult] =
      val argsBuilder = com.pulumi.azurenative.dependencymap.inputs.GetDiscoverySourcePlainArgs.builder
      com.pulumi.azurenative.dependencymap.DependencymapFunctions.getDiscoverySourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a MapsResource
     * 
     * Uses Azure REST API version 2025-01-31-preview.
     * 
     * Other available API versions: 2025-05-01-preview, 2025-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dependencymap [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMap(args: Endofunction[com.pulumi.azurenative.dependencymap.inputs.GetMapArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dependencymap.outputs.GetMapResult] =
      val argsBuilder = com.pulumi.azurenative.dependencymap.inputs.GetMapArgs.builder
      com.pulumi.azurenative.dependencymap.DependencymapFunctions.getMap(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a MapsResource
     * 
     * Uses Azure REST API version 2025-01-31-preview.
     * 
     * Other available API versions: 2025-05-01-preview, 2025-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dependencymap [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMapPlain(args: Endofunction[com.pulumi.azurenative.dependencymap.inputs.GetMapPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dependencymap.outputs.GetMapResult] =
      val argsBuilder = com.pulumi.azurenative.dependencymap.inputs.GetMapPlainArgs.builder
      com.pulumi.azurenative.dependencymap.DependencymapFunctions.getMapPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get dependencies for all machines
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     */
    inline def getMapDependencyViewForAllMachines(args: Endofunction[com.pulumi.azurenative.dependencymap.inputs.GetMapDependencyViewForAllMachinesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dependencymap.outputs.GetMapDependencyViewForAllMachinesResult] =
      val argsBuilder = com.pulumi.azurenative.dependencymap.inputs.GetMapDependencyViewForAllMachinesArgs.builder
      com.pulumi.azurenative.dependencymap.DependencymapFunctions.getMapDependencyViewForAllMachines(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get dependencies for all machines
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     */
    inline def getMapDependencyViewForAllMachinesPlain(args: Endofunction[com.pulumi.azurenative.dependencymap.inputs.GetMapDependencyViewForAllMachinesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dependencymap.outputs.GetMapDependencyViewForAllMachinesResult] =
      val argsBuilder = com.pulumi.azurenative.dependencymap.inputs.GetMapDependencyViewForAllMachinesPlainArgs.builder
      com.pulumi.azurenative.dependencymap.DependencymapFunctions.getMapDependencyViewForAllMachinesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A Discovery Source resource
   * 
   * Uses Azure REST API version 2025-01-31-preview. In version 2.x of the Azure Native provider, it used API version 2025-01-31-preview.
   * 
   * Other available API versions: 2025-05-01-preview, 2025-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dependencymap [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DiscoverySource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dependencymap.DiscoverySourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dependencymap.DiscoverySourceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dependencymap.DiscoverySource(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Maps resource
   * 
   * Uses Azure REST API version 2025-01-31-preview. In version 2.x of the Azure Native provider, it used API version 2025-01-31-preview.
   * 
   * Other available API versions: 2025-05-01-preview, 2025-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dependencymap [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Map(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dependencymap.MapArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dependencymap.MapArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dependencymap.Map(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
