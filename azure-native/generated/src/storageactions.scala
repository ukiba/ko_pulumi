package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object storageactions:
  /**
   * Represents Storage Task.
   * 
   * Uses Azure REST API version 2023-01-01. In version 2.x of the Azure Native provider, it used API version 2023-01-01.
   * 
   * Other available API versions: 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storageactions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StorageTask(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storageactions.StorageTaskArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.storageactions.StorageTaskArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.storageactions.StorageTask(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object StorageactionsFunctions:
    /**
     * Get the storage task properties
     * 
     * Uses Azure REST API version 2023-01-01.
     * 
     * Other available API versions: 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storageactions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageTask(args: Endofunction[com.pulumi.azurenative.storageactions.inputs.GetStorageTaskArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storageactions.outputs.GetStorageTaskResult] =
      val argsBuilder = com.pulumi.azurenative.storageactions.inputs.GetStorageTaskArgs.builder
      com.pulumi.azurenative.storageactions.StorageactionsFunctions.getStorageTask(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the storage task properties
     * 
     * Uses Azure REST API version 2023-01-01.
     * 
     * Other available API versions: 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storageactions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageTaskPlain(args: Endofunction[com.pulumi.azurenative.storageactions.inputs.GetStorageTaskPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storageactions.outputs.GetStorageTaskResult] =
      val argsBuilder = com.pulumi.azurenative.storageactions.inputs.GetStorageTaskPlainArgs.builder
      com.pulumi.azurenative.storageactions.StorageactionsFunctions.getStorageTaskPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
