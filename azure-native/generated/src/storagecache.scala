package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object storagecache:
  /**
   * An AML file system instance. Follows Azure Resource Manager standards: https://github.com/Azure/azure-resource-manager-rpc/blob/master/v1.0/resource-api-reference.md
   * 
   * Uses Azure REST API version 2024-03-01.
   * 
   * Other available API versions: 2023-05-01, 2023-11-01-preview, 2024-07-01, 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:storagecache:AmlFilesystem fs1 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.StorageCache/amlFilesystems/{amlFilesystemName}
   * ```
   */
  inline def AmlFilesystem(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagecache.AmlFilesystemArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.storagecache.AmlFilesystemArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.storagecache.AmlFilesystem(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An auto export job instance. Follows Azure Resource Manager standards: https://github.com/Azure/azure-resource-manager-rpc/blob/master/v1.0/resource-api-reference.md
   * 
   * Uses Azure REST API version 2024-07-01.
   * 
   * Other available API versions: 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AutoExportJob(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagecache.AutoExportJobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.storagecache.AutoExportJobArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.storagecache.AutoExportJob(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An auto import job instance. Follows Azure Resource Manager standards: https://github.com/Azure/azure-resource-manager-rpc/blob/master/v1.0/resource-api-reference.md
   * 
   * Uses Azure REST API version 2025-07-01.
   * 
   * Other available API versions: 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AutoImportJob(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagecache.AutoImportJobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.storagecache.AutoImportJobArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.storagecache.AutoImportJob(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A cache instance. Follows Azure Resource Manager standards: https://github.com/Azure/azure-resource-manager-rpc/blob/master/v1.0/resource-api-reference.md
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-11-01-preview, 2024-07-01, 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Cache(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagecache.CacheArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.storagecache.CacheArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.storagecache.Cache(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An import job instance. Follows Azure Resource Manager standards: https://github.com/Azure/azure-resource-manager-rpc/blob/master/v1.0/resource-api-reference.md
   * 
   * Uses Azure REST API version 2024-03-01.
   * 
   * Other available API versions: 2024-07-01, 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ImportJob(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagecache.ImportJobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.storagecache.ImportJobArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.storagecache.ImportJob(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Type of the Storage Target.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-11-01-preview, 2024-07-01, 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StorageTarget(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagecache.StorageTargetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storagecache.StorageTargetArgs.builder
    com.pulumi.azurenative.storagecache.StorageTarget(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object StoragecacheFunctions:
    /**
     * Returns an AML file system.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01-preview, 2024-07-01, 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAmlFilesystem(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.GetAmlFilesystemArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagecache.outputs.GetAmlFilesystemResult] =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.GetAmlFilesystemArgs.builder
      com.pulumi.azurenative.storagecache.StoragecacheFunctions.getAmlFilesystem(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns an AML file system.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01-preview, 2024-07-01, 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAmlFilesystemPlain(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.GetAmlFilesystemPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagecache.outputs.GetAmlFilesystemResult] =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.GetAmlFilesystemPlainArgs.builder
      com.pulumi.azurenative.storagecache.StoragecacheFunctions.getAmlFilesystemPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns an auto export job.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAutoExportJob(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.GetAutoExportJobArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagecache.outputs.GetAutoExportJobResult] =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.GetAutoExportJobArgs.builder
      com.pulumi.azurenative.storagecache.StoragecacheFunctions.getAutoExportJob(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns an auto export job.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAutoExportJobPlain(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.GetAutoExportJobPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagecache.outputs.GetAutoExportJobResult] =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.GetAutoExportJobPlainArgs.builder
      com.pulumi.azurenative.storagecache.StoragecacheFunctions.getAutoExportJobPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns an auto import job.
     * 
     * Uses Azure REST API version 2025-07-01.
     * 
     * Other available API versions: 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAutoImportJob(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.GetAutoImportJobArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagecache.outputs.GetAutoImportJobResult] =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.GetAutoImportJobArgs.builder
      com.pulumi.azurenative.storagecache.StoragecacheFunctions.getAutoImportJob(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns an auto import job.
     * 
     * Uses Azure REST API version 2025-07-01.
     * 
     * Other available API versions: 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAutoImportJobPlain(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.GetAutoImportJobPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagecache.outputs.GetAutoImportJobResult] =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.GetAutoImportJobPlainArgs.builder
      com.pulumi.azurenative.storagecache.StoragecacheFunctions.getAutoImportJobPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a cache.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01-preview, 2024-07-01, 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCache(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.GetCacheArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagecache.outputs.GetCacheResult] =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.GetCacheArgs.builder
      com.pulumi.azurenative.storagecache.StoragecacheFunctions.getCache(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a cache.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01-preview, 2024-07-01, 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCachePlain(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.GetCachePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagecache.outputs.GetCacheResult] =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.GetCachePlainArgs.builder
      com.pulumi.azurenative.storagecache.StoragecacheFunctions.getCachePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns an import job.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2024-07-01, 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getImportJob(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.GetImportJobArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagecache.outputs.GetImportJobResult] =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.GetImportJobArgs.builder
      com.pulumi.azurenative.storagecache.StoragecacheFunctions.getImportJob(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns an import job.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2024-07-01, 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getImportJobPlain(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.GetImportJobPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagecache.outputs.GetImportJobResult] =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.GetImportJobPlainArgs.builder
      com.pulumi.azurenative.storagecache.StoragecacheFunctions.getImportJobPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the number of available IP addresses needed for the AML file system information provided.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01-preview, 2024-07-01, 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRequiredAmlFSSubnetsSize(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.GetRequiredAmlFSSubnetsSizeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagecache.outputs.GetRequiredAmlFSSubnetsSizeResult] =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.GetRequiredAmlFSSubnetsSizeArgs.builder
      com.pulumi.azurenative.storagecache.StoragecacheFunctions.getRequiredAmlFSSubnetsSize(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the number of available IP addresses needed for the AML file system information provided.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01-preview, 2024-07-01, 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRequiredAmlFSSubnetsSizePlain(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.GetRequiredAmlFSSubnetsSizePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagecache.outputs.GetRequiredAmlFSSubnetsSizeResult] =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.GetRequiredAmlFSSubnetsSizePlainArgs.builder
      com.pulumi.azurenative.storagecache.StoragecacheFunctions.getRequiredAmlFSSubnetsSizePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a Storage Target from a cache.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01-preview, 2024-07-01, 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageTarget(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.GetStorageTargetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagecache.outputs.GetStorageTargetResult] =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.GetStorageTargetArgs.builder
      com.pulumi.azurenative.storagecache.StoragecacheFunctions.getStorageTarget(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a Storage Target from a cache.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01-preview, 2024-07-01, 2025-07-01, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storagecache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageTargetPlain(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.GetStorageTargetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagecache.outputs.GetStorageTargetResult] =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.GetStorageTargetPlainArgs.builder
      com.pulumi.azurenative.storagecache.StoragecacheFunctions.getStorageTargetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
