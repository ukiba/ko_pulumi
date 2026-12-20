package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object machinelearning:
  object MachinelearningFunctions:
    /**
     * Gets the properties of the specified machine learning workspace.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getWorkspace(args: Endofunction[com.pulumi.azurenative.machinelearning.inputs.GetWorkspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.machinelearning.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.machinelearning.inputs.GetWorkspaceArgs.builder
      com.pulumi.azurenative.machinelearning.MachinelearningFunctions.getWorkspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of the specified machine learning workspace.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getWorkspacePlain(args: Endofunction[com.pulumi.azurenative.machinelearning.inputs.GetWorkspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.machinelearning.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.machinelearning.inputs.GetWorkspacePlainArgs.builder
      com.pulumi.azurenative.machinelearning.MachinelearningFunctions.getWorkspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List the authorization keys associated with this workspace.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def listWorkspaceKeys(args: Endofunction[com.pulumi.azurenative.machinelearning.inputs.ListWorkspaceKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.machinelearning.outputs.ListWorkspaceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.machinelearning.inputs.ListWorkspaceKeysArgs.builder
      com.pulumi.azurenative.machinelearning.MachinelearningFunctions.listWorkspaceKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List the authorization keys associated with this workspace.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def listWorkspaceKeysPlain(args: Endofunction[com.pulumi.azurenative.machinelearning.inputs.ListWorkspaceKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.machinelearning.outputs.ListWorkspaceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.machinelearning.inputs.ListWorkspaceKeysPlainArgs.builder
      com.pulumi.azurenative.machinelearning.MachinelearningFunctions.listWorkspaceKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * An object that represents a machine learning workspace.
   * 
   * Uses Azure REST API version 2019-10-01. In version 2.x of the Azure Native provider, it used API version 2019-10-01.
   */
  inline def Workspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.machinelearning.WorkspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.machinelearning.WorkspaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.machinelearning.Workspace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
