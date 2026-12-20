package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object containerinstance:
  /**
   * A container group profile object
   * 
   * Uses Azure REST API version 2024-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-11-01-preview.
   * 
   * Other available API versions: 2025-09-01, 2026-06-01-preview, 2026-07-01, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native containerinstance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CGProfile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.containerinstance.CGProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.containerinstance.CGProfileArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.containerinstance.CGProfile(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A container group.
   * 
   * Uses Azure REST API version 2024-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2024-09-01-preview, 2024-10-01-preview, 2024-11-01-preview, 2025-09-01, 2026-06-01-preview, 2026-07-01, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native containerinstance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ContainerGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.containerinstance.ContainerGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.containerinstance.ContainerGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A container group profile.
   * 
   * Uses Azure REST API version 2024-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-05-01-preview.
   */
  inline def ContainerGroupProfile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.containerinstance.ContainerGroupProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.containerinstance.ContainerGroupProfileArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.containerinstance.ContainerGroupProfile(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ContainerinstanceFunctions:
    /**
     * Get the properties of the specified container group profile.
     * 
     * Uses Azure REST API version 2024-11-01-preview.
     * 
     * Other available API versions: 2025-09-01, 2026-06-01-preview, 2026-07-01, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native containerinstance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCGProfile(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.GetCGProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.containerinstance.outputs.GetCGProfileResult] =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.GetCGProfileArgs.builder
      com.pulumi.azurenative.containerinstance.ContainerinstanceFunctions.getCGProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the properties of the specified container group profile.
     * 
     * Uses Azure REST API version 2024-11-01-preview.
     * 
     * Other available API versions: 2025-09-01, 2026-06-01-preview, 2026-07-01, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native containerinstance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCGProfilePlain(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.GetCGProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.containerinstance.outputs.GetCGProfileResult] =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.GetCGProfilePlainArgs.builder
      com.pulumi.azurenative.containerinstance.ContainerinstanceFunctions.getCGProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the properties of the specified container group in the specified subscription and resource group. The operation returns the properties of each container group including containers, image registry credentials, restart policy, IP address type, OS type, state, and volumes.
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     * 
     * Other available API versions: 2023-05-01, 2024-09-01-preview, 2024-10-01-preview, 2024-11-01-preview, 2025-09-01, 2026-06-01-preview, 2026-07-01, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native containerinstance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerGroup(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.GetContainerGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.containerinstance.outputs.GetContainerGroupResult] =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.GetContainerGroupArgs.builder
      com.pulumi.azurenative.containerinstance.ContainerinstanceFunctions.getContainerGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of the specified container group in the specified subscription and resource group. The operation returns the properties of each container group including containers, image registry credentials, restart policy, IP address type, OS type, state, and volumes.
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     * 
     * Other available API versions: 2023-05-01, 2024-09-01-preview, 2024-10-01-preview, 2024-11-01-preview, 2025-09-01, 2026-06-01-preview, 2026-07-01, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native containerinstance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerGroupPlain(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.GetContainerGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.containerinstance.outputs.GetContainerGroupResult] =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.GetContainerGroupPlainArgs.builder
      com.pulumi.azurenative.containerinstance.ContainerinstanceFunctions.getContainerGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the properties of the specified container group profile in the specified subscription and resource group. The operation returns the properties of container group profile including containers, image registry credentials, restart policy, IP address type, OS type, volumes, current revision number, etc.
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     */
    inline def getContainerGroupProfile(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.GetContainerGroupProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.containerinstance.outputs.GetContainerGroupProfileResult] =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.GetContainerGroupProfileArgs.builder
      com.pulumi.azurenative.containerinstance.ContainerinstanceFunctions.getContainerGroupProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of the specified container group profile in the specified subscription and resource group. The operation returns the properties of container group profile including containers, image registry credentials, restart policy, IP address type, OS type, volumes, current revision number, etc.
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     */
    inline def getContainerGroupProfilePlain(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.GetContainerGroupProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.containerinstance.outputs.GetContainerGroupProfileResult] =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.GetContainerGroupProfilePlainArgs.builder
      com.pulumi.azurenative.containerinstance.ContainerinstanceFunctions.getContainerGroupProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the properties of the specified NGroups resource.
     * 
     * Uses Azure REST API version 2025-09-01.
     * 
     * Other available API versions: 2024-09-01-preview, 2024-11-01-preview, 2026-06-01-preview, 2026-07-01, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native containerinstance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNGroup(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.GetNGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.containerinstance.outputs.GetNGroupResult] =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.GetNGroupArgs.builder
      com.pulumi.azurenative.containerinstance.ContainerinstanceFunctions.getNGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the properties of the specified NGroups resource.
     * 
     * Uses Azure REST API version 2025-09-01.
     * 
     * Other available API versions: 2024-09-01-preview, 2024-11-01-preview, 2026-06-01-preview, 2026-07-01, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native containerinstance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNGroupPlain(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.GetNGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.containerinstance.outputs.GetNGroupResult] =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.GetNGroupPlainArgs.builder
      com.pulumi.azurenative.containerinstance.ContainerinstanceFunctions.getNGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Describes the NGroups resource.
   * 
   * Uses Azure REST API version 2025-09-01. In version 2.x of the Azure Native provider, it used API version 2024-09-01-preview.
   * 
   * Other available API versions: 2024-09-01-preview, 2024-11-01-preview, 2026-06-01-preview, 2026-07-01, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native containerinstance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.containerinstance.NGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.containerinstance.NGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.containerinstance.NGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
