package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object computebulkactions:
  /**
   * Location based type.
   * 
   * Uses Azure REST API version 2026-02-01-preview.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:computebulkactions:BulkAction kv /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.ComputeBulkActions/locations/{location}/launchBulkInstancesOperations/{name}
   * ```
   */
  inline def BulkAction(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.computebulkactions.BulkActionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.computebulkactions.BulkActionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.computebulkactions.BulkAction(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ComputebulkactionsFunctions:
    /**
     * Gets an instance of LaunchBulkInstancesOperations.
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     */
    inline def getBulkAction(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.GetBulkActionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.computebulkactions.outputs.GetBulkActionResult] =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.GetBulkActionArgs.builder
      com.pulumi.azurenative.computebulkactions.ComputebulkactionsFunctions.getBulkAction(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an instance of LaunchBulkInstancesOperations.
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     */
    inline def getBulkActionPlain(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.GetBulkActionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.computebulkactions.outputs.GetBulkActionResult] =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.GetBulkActionPlainArgs.builder
      com.pulumi.azurenative.computebulkactions.ComputebulkactionsFunctions.getBulkActionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
