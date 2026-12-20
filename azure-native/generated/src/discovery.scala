package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object discovery:
  /**
   * Bookshelf tracked resource
   * 
   * Uses Azure REST API version 2026-02-01-preview.
   * 
   * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:discovery:Bookshelf 21b8f5a6a47fa1fdcc /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Discovery/bookshelves/{bookshelfName}
   * ```
   */
  inline def Bookshelf(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.discovery.BookshelfArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.discovery.BookshelfArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.discovery.Bookshelf(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource for Bookshelf.
   * 
   * Uses Azure REST API version 2026-02-01-preview.
   * 
   * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BookshelfPrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.discovery.BookshelfPrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.discovery.BookshelfPrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.discovery.BookshelfPrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a deployment that ties a specific model family to a user defined deployment name used when invoking the chat model.
   * 
   * Uses Azure REST API version 2026-02-01-preview.
   * 
   * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ChatModelDeployment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.discovery.ChatModelDeploymentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.discovery.ChatModelDeploymentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.discovery.ChatModelDeployment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DiscoveryFunctions:
    /**
     * Get a Bookshelf
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBookshelf(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetBookshelfArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.discovery.outputs.GetBookshelfResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetBookshelfArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getBookshelf(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Bookshelf
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBookshelfPlain(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetBookshelfPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.discovery.outputs.GetBookshelfResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetBookshelfPlainArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getBookshelfPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the bookshelf.
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBookshelfPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetBookshelfPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.discovery.outputs.GetBookshelfPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetBookshelfPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getBookshelfPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the bookshelf.
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBookshelfPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetBookshelfPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.discovery.outputs.GetBookshelfPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetBookshelfPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getBookshelfPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ChatModelDeployment
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getChatModelDeployment(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetChatModelDeploymentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.discovery.outputs.GetChatModelDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetChatModelDeploymentArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getChatModelDeployment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ChatModelDeployment
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getChatModelDeploymentPlain(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetChatModelDeploymentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.discovery.outputs.GetChatModelDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetChatModelDeploymentPlainArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getChatModelDeploymentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a NodePool
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNodePool(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetNodePoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.discovery.outputs.GetNodePoolResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetNodePoolArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getNodePool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a NodePool
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNodePoolPlain(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetNodePoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.discovery.outputs.GetNodePoolResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetNodePoolPlainArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getNodePoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Project
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProject(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetProjectArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.discovery.outputs.GetProjectResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetProjectArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getProject(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Project
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectPlain(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetProjectPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.discovery.outputs.GetProjectResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetProjectPlainArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getProjectPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a StorageAsset
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageAsset(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetStorageAssetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.discovery.outputs.GetStorageAssetResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetStorageAssetArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getStorageAsset(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a StorageAsset
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageAssetPlain(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetStorageAssetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.discovery.outputs.GetStorageAssetResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetStorageAssetPlainArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getStorageAssetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a StorageContainer
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageContainer(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetStorageContainerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.discovery.outputs.GetStorageContainerResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetStorageContainerArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getStorageContainer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a StorageContainer
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageContainerPlain(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetStorageContainerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.discovery.outputs.GetStorageContainerResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetStorageContainerPlainArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getStorageContainerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Supercomputer
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSupercomputer(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetSupercomputerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.discovery.outputs.GetSupercomputerResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetSupercomputerArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getSupercomputer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Supercomputer
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSupercomputerPlain(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetSupercomputerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.discovery.outputs.GetSupercomputerResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetSupercomputerPlainArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getSupercomputerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Tool
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTool(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetToolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.discovery.outputs.GetToolResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetToolArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getTool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Tool
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getToolPlain(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetToolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.discovery.outputs.GetToolResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetToolPlainArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getToolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Workspace
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspace(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetWorkspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.discovery.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetWorkspaceArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getWorkspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Workspace
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspacePlain(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetWorkspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.discovery.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetWorkspacePlainArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getWorkspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the workspace.
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspacePrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetWorkspacePrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.discovery.outputs.GetWorkspacePrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetWorkspacePrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getWorkspacePrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the workspace.
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspacePrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.discovery.inputs.GetWorkspacePrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.discovery.outputs.GetWorkspacePrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.GetWorkspacePrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.discovery.DiscoveryFunctions.getWorkspacePrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * NodePool tracked resource
   * 
   * Uses Azure REST API version 2026-02-01-preview.
   * 
   * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NodePool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.discovery.NodePoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.discovery.NodePoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.discovery.NodePool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Project tracked resource
   * 
   * Uses Azure REST API version 2026-02-01-preview.
   * 
   * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Project(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.discovery.ProjectArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.discovery.ProjectArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.discovery.Project(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Storage Asset tracked resource
   * 
   * Uses Azure REST API version 2026-02-01-preview.
   * 
   * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StorageAsset(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.discovery.StorageAssetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.discovery.StorageAssetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.discovery.StorageAsset(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Storage Container tracked resource
   * 
   * Uses Azure REST API version 2026-02-01-preview.
   * 
   * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StorageContainer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.discovery.StorageContainerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.discovery.StorageContainerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.discovery.StorageContainer(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Supercomputer tracked resource
   * 
   * Uses Azure REST API version 2026-02-01-preview.
   * 
   * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:discovery:Supercomputer 85fd61f68e7207bbd3 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Discovery/supercomputers/{supercomputerName}
   * ```
   */
  inline def Supercomputer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.discovery.SupercomputerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.discovery.SupercomputerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.discovery.Supercomputer(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tool tracked resource
   * 
   * Uses Azure REST API version 2026-02-01-preview.
   * 
   * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Tool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.discovery.ToolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.discovery.ToolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.discovery.Tool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workspace tracked resource
   * 
   * Uses Azure REST API version 2026-02-01-preview.
   * 
   * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Workspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.discovery.WorkspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.discovery.WorkspaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.discovery.Workspace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource for Workspace.
   * 
   * Uses Azure REST API version 2026-02-01-preview.
   * 
   * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native discovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspacePrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.discovery.WorkspacePrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.discovery.WorkspacePrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.discovery.WorkspacePrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
