package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object iotoperationsorchestrator:
  /**
   * A Instance resource belonging to an Instance resource.
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def Instance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.InstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.InstanceArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsorchestrator.Instance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object IotoperationsorchestratorFunctions:
    /**
     * Get a Instance
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getInstance(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.GetInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsorchestrator.outputs.GetInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.GetInstanceArgs.builder
      com.pulumi.azurenative.iotoperationsorchestrator.IotoperationsorchestratorFunctions.getInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Instance
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getInstancePlain(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.GetInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsorchestrator.outputs.GetInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.GetInstancePlainArgs.builder
      com.pulumi.azurenative.iotoperationsorchestrator.IotoperationsorchestratorFunctions.getInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Solution
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getSolution(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.GetSolutionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsorchestrator.outputs.GetSolutionResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.GetSolutionArgs.builder
      com.pulumi.azurenative.iotoperationsorchestrator.IotoperationsorchestratorFunctions.getSolution(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Solution
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getSolutionPlain(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.GetSolutionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsorchestrator.outputs.GetSolutionResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.GetSolutionPlainArgs.builder
      com.pulumi.azurenative.iotoperationsorchestrator.IotoperationsorchestratorFunctions.getSolutionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Target
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getTarget(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.GetTargetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsorchestrator.outputs.GetTargetResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.GetTargetArgs.builder
      com.pulumi.azurenative.iotoperationsorchestrator.IotoperationsorchestratorFunctions.getTarget(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Target
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getTargetPlain(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.GetTargetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsorchestrator.outputs.GetTargetResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.GetTargetPlainArgs.builder
      com.pulumi.azurenative.iotoperationsorchestrator.IotoperationsorchestratorFunctions.getTargetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A Solution resource belonging to an Instance resource.
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def Solution(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.SolutionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.SolutionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsorchestrator.Solution(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Target resource belonging to an Instance resource.
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def Target(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.TargetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.TargetArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsorchestrator.Target(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
