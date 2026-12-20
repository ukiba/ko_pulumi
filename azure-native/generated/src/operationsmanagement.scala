package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object operationsmanagement:
  /**
   * The container for solution.
   * 
   * Uses Azure REST API version 2015-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2015-11-01-preview.
   */
  inline def ManagementAssociation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationsmanagement.ManagementAssociationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.operationsmanagement.ManagementAssociationArgs.builder
    com.pulumi.azurenative.operationsmanagement.ManagementAssociation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The container for solution.
   * 
   * Uses Azure REST API version 2015-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2015-11-01-preview.
   */
  inline def ManagementConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationsmanagement.ManagementConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.operationsmanagement.ManagementConfigurationArgs.builder
    com.pulumi.azurenative.operationsmanagement.ManagementConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object OperationsmanagementFunctions:
    /**
     * Retrieves the user ManagementAssociation.
     * 
     * Uses Azure REST API version 2015-11-01-preview.
     */
    inline def getManagementAssociation(args: Endofunction[com.pulumi.azurenative.operationsmanagement.inputs.GetManagementAssociationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationsmanagement.outputs.GetManagementAssociationResult] =
      val argsBuilder = com.pulumi.azurenative.operationsmanagement.inputs.GetManagementAssociationArgs.builder
      com.pulumi.azurenative.operationsmanagement.OperationsmanagementFunctions.getManagementAssociation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves the user ManagementAssociation.
     * 
     * Uses Azure REST API version 2015-11-01-preview.
     */
    inline def getManagementAssociationPlain(args: Endofunction[com.pulumi.azurenative.operationsmanagement.inputs.GetManagementAssociationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationsmanagement.outputs.GetManagementAssociationResult] =
      val argsBuilder = com.pulumi.azurenative.operationsmanagement.inputs.GetManagementAssociationPlainArgs.builder
      com.pulumi.azurenative.operationsmanagement.OperationsmanagementFunctions.getManagementAssociationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves the user ManagementConfiguration.
     * 
     * Uses Azure REST API version 2015-11-01-preview.
     */
    inline def getManagementConfiguration(args: Endofunction[com.pulumi.azurenative.operationsmanagement.inputs.GetManagementConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationsmanagement.outputs.GetManagementConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.operationsmanagement.inputs.GetManagementConfigurationArgs.builder
      com.pulumi.azurenative.operationsmanagement.OperationsmanagementFunctions.getManagementConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves the user ManagementConfiguration.
     * 
     * Uses Azure REST API version 2015-11-01-preview.
     */
    inline def getManagementConfigurationPlain(args: Endofunction[com.pulumi.azurenative.operationsmanagement.inputs.GetManagementConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationsmanagement.outputs.GetManagementConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.operationsmanagement.inputs.GetManagementConfigurationPlainArgs.builder
      com.pulumi.azurenative.operationsmanagement.OperationsmanagementFunctions.getManagementConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves the user solution.
     * 
     * Uses Azure REST API version 2015-11-01-preview.
     */
    inline def getSolution(args: Endofunction[com.pulumi.azurenative.operationsmanagement.inputs.GetSolutionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationsmanagement.outputs.GetSolutionResult] =
      val argsBuilder = com.pulumi.azurenative.operationsmanagement.inputs.GetSolutionArgs.builder
      com.pulumi.azurenative.operationsmanagement.OperationsmanagementFunctions.getSolution(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves the user solution.
     * 
     * Uses Azure REST API version 2015-11-01-preview.
     */
    inline def getSolutionPlain(args: Endofunction[com.pulumi.azurenative.operationsmanagement.inputs.GetSolutionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationsmanagement.outputs.GetSolutionResult] =
      val argsBuilder = com.pulumi.azurenative.operationsmanagement.inputs.GetSolutionPlainArgs.builder
      com.pulumi.azurenative.operationsmanagement.OperationsmanagementFunctions.getSolutionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The container for solution.
   * 
   * Uses Azure REST API version 2015-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2015-11-01-preview.
   */
  inline def Solution(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationsmanagement.SolutionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.operationsmanagement.SolutionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.operationsmanagement.Solution(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
