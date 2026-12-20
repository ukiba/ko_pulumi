package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object easm:
  object EasmFunctions:
    /**
     * Returns a label in the given workspace.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     */
    inline def getLabelByWorkspace(args: Endofunction[com.pulumi.azurenative.easm.inputs.GetLabelByWorkspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.easm.outputs.GetLabelByWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.easm.inputs.GetLabelByWorkspaceArgs.builder
      com.pulumi.azurenative.easm.EasmFunctions.getLabelByWorkspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a label in the given workspace.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     */
    inline def getLabelByWorkspacePlain(args: Endofunction[com.pulumi.azurenative.easm.inputs.GetLabelByWorkspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.easm.outputs.GetLabelByWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.easm.inputs.GetLabelByWorkspacePlainArgs.builder
      com.pulumi.azurenative.easm.EasmFunctions.getLabelByWorkspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a workspace with the given name.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     */
    inline def getWorkspace(args: Endofunction[com.pulumi.azurenative.easm.inputs.GetWorkspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.easm.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.easm.inputs.GetWorkspaceArgs.builder
      com.pulumi.azurenative.easm.EasmFunctions.getWorkspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a workspace with the given name.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     */
    inline def getWorkspacePlain(args: Endofunction[com.pulumi.azurenative.easm.inputs.GetWorkspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.easm.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.easm.inputs.GetWorkspacePlainArgs.builder
      com.pulumi.azurenative.easm.EasmFunctions.getWorkspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Label details
   * 
   * Uses Azure REST API version 2023-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01-preview.
   */
  inline def LabelByWorkspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.easm.LabelByWorkspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.easm.LabelByWorkspaceArgs.builder
    com.pulumi.azurenative.easm.LabelByWorkspace(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workspace details.
   * 
   * Uses Azure REST API version 2023-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01-preview.
   */
  inline def Workspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.easm.WorkspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.easm.WorkspaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.easm.Workspace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
