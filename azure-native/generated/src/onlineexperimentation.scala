package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object onlineexperimentation:
  /**
   * An online experimentation workspace resource.
   * 
   * Uses Azure REST API version 2025-05-31-preview.
   * 
   * Other available API versions: 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native onlineexperimentation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:onlineexperimentation:OnlineExperimentationWorkspace expworkspace7 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.OnlineExperimentation/workspaces/{workspaceName}
   * ```
   */
  inline def OnlineExperimentationWorkspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.onlineexperimentation.OnlineExperimentationWorkspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.onlineexperimentation.OnlineExperimentationWorkspaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.onlineexperimentation.OnlineExperimentationWorkspace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object OnlineexperimentationFunctions:
    /**
     * Gets an online experimentation workspace.
     * 
     * Uses Azure REST API version 2025-05-31-preview.
     * 
     * Other available API versions: 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native onlineexperimentation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOnlineExperimentationWorkspace(args: Endofunction[com.pulumi.azurenative.onlineexperimentation.inputs.GetOnlineExperimentationWorkspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.onlineexperimentation.outputs.GetOnlineExperimentationWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.onlineexperimentation.inputs.GetOnlineExperimentationWorkspaceArgs.builder
      com.pulumi.azurenative.onlineexperimentation.OnlineexperimentationFunctions.getOnlineExperimentationWorkspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an online experimentation workspace.
     * 
     * Uses Azure REST API version 2025-05-31-preview.
     * 
     * Other available API versions: 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native onlineexperimentation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOnlineExperimentationWorkspacePlain(args: Endofunction[com.pulumi.azurenative.onlineexperimentation.inputs.GetOnlineExperimentationWorkspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.onlineexperimentation.outputs.GetOnlineExperimentationWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.onlineexperimentation.inputs.GetOnlineExperimentationWorkspacePlainArgs.builder
      com.pulumi.azurenative.onlineexperimentation.OnlineexperimentationFunctions.getOnlineExperimentationWorkspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the private endpoint connection details for an online experimentation workspace resource.
     * 
     * Uses Azure REST API version 2025-08-01-preview.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.onlineexperimentation.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.onlineexperimentation.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.onlineexperimentation.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.onlineexperimentation.OnlineexperimentationFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the private endpoint connection details for an online experimentation workspace resource.
     * 
     * Uses Azure REST API version 2025-08-01-preview.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.onlineexperimentation.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.onlineexperimentation.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.onlineexperimentation.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.onlineexperimentation.OnlineexperimentationFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Private endpoint connection resource for an online experimentation workspace resource.
   * 
   * Uses Azure REST API version 2025-08-01-preview.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.onlineexperimentation.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.onlineexperimentation.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.onlineexperimentation.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
