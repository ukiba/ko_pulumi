package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object storagesync:
  /**
   * Cloud Endpoint object.
   * 
   * Uses Azure REST API version 2022-09-01. In version 2.x of the Azure Native provider, it used API version 2022-06-01.
   * 
   * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CloudEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagesync.CloudEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storagesync.CloudEndpointArgs.builder
    com.pulumi.azurenative.storagesync.CloudEndpoint(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The private endpoint connection resource.
   * 
   * Uses Azure REST API version 2022-09-01. In version 2.x of the Azure Native provider, it used API version 2022-06-01.
   * 
   * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagesync.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storagesync.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.storagesync.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Registered Server resource.
   * 
   * Uses Azure REST API version 2022-09-01. In version 2.x of the Azure Native provider, it used API version 2022-06-01.
   * 
   * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RegisteredServer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagesync.RegisteredServerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storagesync.RegisteredServerArgs.builder
    com.pulumi.azurenative.storagesync.RegisteredServer(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Server Endpoint object.
   * 
   * Uses Azure REST API version 2022-09-01. In version 2.x of the Azure Native provider, it used API version 2022-06-01.
   * 
   * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ServerEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagesync.ServerEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storagesync.ServerEndpointArgs.builder
    com.pulumi.azurenative.storagesync.ServerEndpoint(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Storage Sync Service object.
   * 
   * Uses Azure REST API version 2022-09-01. In version 2.x of the Azure Native provider, it used API version 2022-06-01.
   * 
   * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StorageSyncService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagesync.StorageSyncServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.storagesync.StorageSyncServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.storagesync.StorageSyncService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object StoragesyncFunctions:
    /**
     * Get a given CloudEndpoint.
     * 
     * Uses Azure REST API version 2022-09-01.
     * 
     * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCloudEndpoint(args: Endofunction[com.pulumi.azurenative.storagesync.inputs.GetCloudEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagesync.outputs.GetCloudEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.storagesync.inputs.GetCloudEndpointArgs.builder
      com.pulumi.azurenative.storagesync.StoragesyncFunctions.getCloudEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a given CloudEndpoint.
     * 
     * Uses Azure REST API version 2022-09-01.
     * 
     * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCloudEndpointPlain(args: Endofunction[com.pulumi.azurenative.storagesync.inputs.GetCloudEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagesync.outputs.GetCloudEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.storagesync.inputs.GetCloudEndpointPlainArgs.builder
      com.pulumi.azurenative.storagesync.StoragesyncFunctions.getCloudEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the storage sync service.
     * 
     * Uses Azure REST API version 2022-09-01.
     * 
     * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.storagesync.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagesync.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.storagesync.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.storagesync.StoragesyncFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the storage sync service.
     * 
     * Uses Azure REST API version 2022-09-01.
     * 
     * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.storagesync.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagesync.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.storagesync.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.storagesync.StoragesyncFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a given registered server.
     * 
     * Uses Azure REST API version 2022-09-01.
     * 
     * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRegisteredServer(args: Endofunction[com.pulumi.azurenative.storagesync.inputs.GetRegisteredServerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagesync.outputs.GetRegisteredServerResult] =
      val argsBuilder = com.pulumi.azurenative.storagesync.inputs.GetRegisteredServerArgs.builder
      com.pulumi.azurenative.storagesync.StoragesyncFunctions.getRegisteredServer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a given registered server.
     * 
     * Uses Azure REST API version 2022-09-01.
     * 
     * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRegisteredServerPlain(args: Endofunction[com.pulumi.azurenative.storagesync.inputs.GetRegisteredServerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagesync.outputs.GetRegisteredServerResult] =
      val argsBuilder = com.pulumi.azurenative.storagesync.inputs.GetRegisteredServerPlainArgs.builder
      com.pulumi.azurenative.storagesync.StoragesyncFunctions.getRegisteredServerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ServerEndpoint.
     * 
     * Uses Azure REST API version 2022-09-01.
     * 
     * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerEndpoint(args: Endofunction[com.pulumi.azurenative.storagesync.inputs.GetServerEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagesync.outputs.GetServerEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.storagesync.inputs.GetServerEndpointArgs.builder
      com.pulumi.azurenative.storagesync.StoragesyncFunctions.getServerEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ServerEndpoint.
     * 
     * Uses Azure REST API version 2022-09-01.
     * 
     * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerEndpointPlain(args: Endofunction[com.pulumi.azurenative.storagesync.inputs.GetServerEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagesync.outputs.GetServerEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.storagesync.inputs.GetServerEndpointPlainArgs.builder
      com.pulumi.azurenative.storagesync.StoragesyncFunctions.getServerEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a given StorageSyncService.
     * 
     * Uses Azure REST API version 2022-09-01.
     * 
     * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageSyncService(args: Endofunction[com.pulumi.azurenative.storagesync.inputs.GetStorageSyncServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagesync.outputs.GetStorageSyncServiceResult] =
      val argsBuilder = com.pulumi.azurenative.storagesync.inputs.GetStorageSyncServiceArgs.builder
      com.pulumi.azurenative.storagesync.StoragesyncFunctions.getStorageSyncService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a given StorageSyncService.
     * 
     * Uses Azure REST API version 2022-09-01.
     * 
     * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageSyncServicePlain(args: Endofunction[com.pulumi.azurenative.storagesync.inputs.GetStorageSyncServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagesync.outputs.GetStorageSyncServiceResult] =
      val argsBuilder = com.pulumi.azurenative.storagesync.inputs.GetStorageSyncServicePlainArgs.builder
      com.pulumi.azurenative.storagesync.StoragesyncFunctions.getStorageSyncServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a given SyncGroup.
     * 
     * Uses Azure REST API version 2022-09-01.
     * 
     * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSyncGroup(args: Endofunction[com.pulumi.azurenative.storagesync.inputs.GetSyncGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagesync.outputs.GetSyncGroupResult] =
      val argsBuilder = com.pulumi.azurenative.storagesync.inputs.GetSyncGroupArgs.builder
      com.pulumi.azurenative.storagesync.StoragesyncFunctions.getSyncGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a given SyncGroup.
     * 
     * Uses Azure REST API version 2022-09-01.
     * 
     * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSyncGroupPlain(args: Endofunction[com.pulumi.azurenative.storagesync.inputs.GetSyncGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagesync.outputs.GetSyncGroupResult] =
      val argsBuilder = com.pulumi.azurenative.storagesync.inputs.GetSyncGroupPlainArgs.builder
      com.pulumi.azurenative.storagesync.StoragesyncFunctions.getSyncGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Sync Group object.
   * 
   * Uses Azure REST API version 2022-09-01. In version 2.x of the Azure Native provider, it used API version 2022-06-01.
   * 
   * Other available API versions: 2022-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagesync [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SyncGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagesync.SyncGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storagesync.SyncGroupArgs.builder
    com.pulumi.azurenative.storagesync.SyncGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
