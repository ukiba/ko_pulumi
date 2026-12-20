package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object manufacturingplatform:
  /**
   * A ManufacturingPlatformProviderHub resource
   * 
   * Uses Azure REST API version 2025-03-01. In version 2.x of the Azure Native provider, it used API version 2025-03-01.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:manufacturingplatform:ManufacturingDataService -JC180-G53HQ-DV45--2 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.ManufacturingPlatform/manufacturingDataServices/{mdsResourceName}
   * ```
   */
  inline def ManufacturingDataService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.manufacturingplatform.ManufacturingDataServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.manufacturingplatform.ManufacturingDataServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.manufacturingplatform.ManufacturingDataService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ManufacturingplatformFunctions:
    /**
     * Get a MdsResource
     * 
     * Uses Azure REST API version 2025-03-01.
     */
    inline def getManufacturingDataService(args: Endofunction[com.pulumi.azurenative.manufacturingplatform.inputs.GetManufacturingDataServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.manufacturingplatform.outputs.GetManufacturingDataServiceResult] =
      val argsBuilder = com.pulumi.azurenative.manufacturingplatform.inputs.GetManufacturingDataServiceArgs.builder
      com.pulumi.azurenative.manufacturingplatform.ManufacturingplatformFunctions.getManufacturingDataService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a MdsResource
     * 
     * Uses Azure REST API version 2025-03-01.
     */
    inline def getManufacturingDataServicePlain(args: Endofunction[com.pulumi.azurenative.manufacturingplatform.inputs.GetManufacturingDataServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.manufacturingplatform.outputs.GetManufacturingDataServiceResult] =
      val argsBuilder = com.pulumi.azurenative.manufacturingplatform.inputs.GetManufacturingDataServicePlainArgs.builder
      com.pulumi.azurenative.manufacturingplatform.ManufacturingplatformFunctions.getManufacturingDataServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the list of available versions
     * 
     * Uses Azure REST API version 2025-03-01.
     */
    inline def listManufacturingDataServiceAvailableVersions(args: Endofunction[com.pulumi.azurenative.manufacturingplatform.inputs.ListManufacturingDataServiceAvailableVersionsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.manufacturingplatform.outputs.ListManufacturingDataServiceAvailableVersionsResult] =
      val argsBuilder = com.pulumi.azurenative.manufacturingplatform.inputs.ListManufacturingDataServiceAvailableVersionsArgs.builder
      com.pulumi.azurenative.manufacturingplatform.ManufacturingplatformFunctions.listManufacturingDataServiceAvailableVersions(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the list of available versions
     * 
     * Uses Azure REST API version 2025-03-01.
     */
    inline def listManufacturingDataServiceAvailableVersionsPlain(args: Endofunction[com.pulumi.azurenative.manufacturingplatform.inputs.ListManufacturingDataServiceAvailableVersionsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.manufacturingplatform.outputs.ListManufacturingDataServiceAvailableVersionsResult] =
      val argsBuilder = com.pulumi.azurenative.manufacturingplatform.inputs.ListManufacturingDataServiceAvailableVersionsPlainArgs.builder
      com.pulumi.azurenative.manufacturingplatform.ManufacturingplatformFunctions.listManufacturingDataServiceAvailableVersionsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
