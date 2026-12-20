package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object powerbidedicated:
  /**
   * Represents an instance of an auto scale v-core resource.
   * 
   * Uses Azure REST API version 2021-01-01. In version 2.x of the Azure Native provider, it used API version 2021-01-01.
   */
  inline def AutoScaleVCore(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.powerbidedicated.AutoScaleVCoreArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.powerbidedicated.AutoScaleVCoreArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.powerbidedicated.AutoScaleVCore(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents an instance of a Dedicated Capacity resource.
   * 
   * Uses Azure REST API version 2021-01-01. In version 2.x of the Azure Native provider, it used API version 2021-01-01.
   */
  inline def CapacityDetails(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.powerbidedicated.CapacityDetailsArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.powerbidedicated.CapacityDetailsArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.powerbidedicated.CapacityDetails(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object PowerbidedicatedFunctions:
    /**
     * Gets details about the specified auto scale v-core.
     * 
     * Uses Azure REST API version 2021-01-01.
     */
    inline def getAutoScaleVCore(args: Endofunction[com.pulumi.azurenative.powerbidedicated.inputs.GetAutoScaleVCoreArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.powerbidedicated.outputs.GetAutoScaleVCoreResult] =
      val argsBuilder = com.pulumi.azurenative.powerbidedicated.inputs.GetAutoScaleVCoreArgs.builder
      com.pulumi.azurenative.powerbidedicated.PowerbidedicatedFunctions.getAutoScaleVCore(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details about the specified auto scale v-core.
     * 
     * Uses Azure REST API version 2021-01-01.
     */
    inline def getAutoScaleVCorePlain(args: Endofunction[com.pulumi.azurenative.powerbidedicated.inputs.GetAutoScaleVCorePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.powerbidedicated.outputs.GetAutoScaleVCoreResult] =
      val argsBuilder = com.pulumi.azurenative.powerbidedicated.inputs.GetAutoScaleVCorePlainArgs.builder
      com.pulumi.azurenative.powerbidedicated.PowerbidedicatedFunctions.getAutoScaleVCorePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets details about the specified dedicated capacity.
     * 
     * Uses Azure REST API version 2021-01-01.
     */
    inline def getCapacityDetails(args: Endofunction[com.pulumi.azurenative.powerbidedicated.inputs.GetCapacityDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.powerbidedicated.outputs.GetCapacityDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.powerbidedicated.inputs.GetCapacityDetailsArgs.builder
      com.pulumi.azurenative.powerbidedicated.PowerbidedicatedFunctions.getCapacityDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details about the specified dedicated capacity.
     * 
     * Uses Azure REST API version 2021-01-01.
     */
    inline def getCapacityDetailsPlain(args: Endofunction[com.pulumi.azurenative.powerbidedicated.inputs.GetCapacityDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.powerbidedicated.outputs.GetCapacityDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.powerbidedicated.inputs.GetCapacityDetailsPlainArgs.builder
      com.pulumi.azurenative.powerbidedicated.PowerbidedicatedFunctions.getCapacityDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
