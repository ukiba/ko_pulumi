package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object storagediscovery:
  /**
   * A Storage Discovery Workspace resource. This resource configures the collection of storage account metrics.
   * 
   * Uses Azure REST API version 2025-06-01-preview.
   * 
   * Other available API versions: 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagediscovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StorageDiscoveryWorkspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagediscovery.StorageDiscoveryWorkspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.storagediscovery.StorageDiscoveryWorkspaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.storagediscovery.StorageDiscoveryWorkspace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object StoragediscoveryFunctions:
    /**
     * Get a StorageDiscoveryWorkspace
     * 
     * Uses Azure REST API version 2025-06-01-preview.
     * 
     * Other available API versions: 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagediscovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageDiscoveryWorkspace(args: Endofunction[com.pulumi.azurenative.storagediscovery.inputs.GetStorageDiscoveryWorkspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagediscovery.outputs.GetStorageDiscoveryWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.storagediscovery.inputs.GetStorageDiscoveryWorkspaceArgs.builder
      com.pulumi.azurenative.storagediscovery.StoragediscoveryFunctions.getStorageDiscoveryWorkspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a StorageDiscoveryWorkspace
     * 
     * Uses Azure REST API version 2025-06-01-preview.
     * 
     * Other available API versions: 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagediscovery [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageDiscoveryWorkspacePlain(args: Endofunction[com.pulumi.azurenative.storagediscovery.inputs.GetStorageDiscoveryWorkspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagediscovery.outputs.GetStorageDiscoveryWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.storagediscovery.inputs.GetStorageDiscoveryWorkspacePlainArgs.builder
      com.pulumi.azurenative.storagediscovery.StoragediscoveryFunctions.getStorageDiscoveryWorkspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
