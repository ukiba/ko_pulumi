package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object quantum:
  object QuantumFunctions:
    /**
     * Returns the Workspace resource associated with the given name.
     * 
     * Uses Azure REST API version 2023-11-13-preview.
     * 
     * Other available API versions: 2022-01-10-preview, 2025-01-01-preview, 2025-08-11-preview, 2025-11-01-preview, 2025-12-15-preview, 2026-06-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native quantum [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspace(args: Endofunction[com.pulumi.azurenative.quantum.inputs.GetWorkspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.quantum.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.quantum.inputs.GetWorkspaceArgs.builder
      com.pulumi.azurenative.quantum.QuantumFunctions.getWorkspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the Workspace resource associated with the given name.
     * 
     * Uses Azure REST API version 2023-11-13-preview.
     * 
     * Other available API versions: 2022-01-10-preview, 2025-01-01-preview, 2025-08-11-preview, 2025-11-01-preview, 2025-12-15-preview, 2026-06-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native quantum [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspacePlain(args: Endofunction[com.pulumi.azurenative.quantum.inputs.GetWorkspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.quantum.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.quantum.inputs.GetWorkspacePlainArgs.builder
      com.pulumi.azurenative.quantum.QuantumFunctions.getWorkspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the keys to use with the Quantum APIs. A key is used to authenticate and authorize access to the Quantum REST APIs. Only one key is needed at a time; two are given to provide seamless key regeneration.
     * 
     * Uses Azure REST API version 2023-11-13-preview.
     * 
     * Other available API versions: 2025-01-01-preview, 2025-08-11-preview, 2025-11-01-preview, 2025-12-15-preview, 2026-06-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native quantum [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkspaceKeys(args: Endofunction[com.pulumi.azurenative.quantum.inputs.ListWorkspaceKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.quantum.outputs.ListWorkspaceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.quantum.inputs.ListWorkspaceKeysArgs.builder
      com.pulumi.azurenative.quantum.QuantumFunctions.listWorkspaceKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the keys to use with the Quantum APIs. A key is used to authenticate and authorize access to the Quantum REST APIs. Only one key is needed at a time; two are given to provide seamless key regeneration.
     * 
     * Uses Azure REST API version 2023-11-13-preview.
     * 
     * Other available API versions: 2025-01-01-preview, 2025-08-11-preview, 2025-11-01-preview, 2025-12-15-preview, 2026-06-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native quantum [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkspaceKeysPlain(args: Endofunction[com.pulumi.azurenative.quantum.inputs.ListWorkspaceKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.quantum.outputs.ListWorkspaceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.quantum.inputs.ListWorkspaceKeysPlainArgs.builder
      com.pulumi.azurenative.quantum.QuantumFunctions.listWorkspaceKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The resource proxy definition object for Quantum Workspace.
   * 
   * Uses Azure REST API version 2023-11-13-preview. In version 2.x of the Azure Native provider, it used API version 2022-01-10-preview.
   * 
   * Other available API versions: 2022-01-10-preview, 2025-01-01-preview, 2025-08-11-preview, 2025-11-01-preview, 2025-12-15-preview, 2026-06-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native quantum [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Workspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.quantum.WorkspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.quantum.WorkspaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.quantum.Workspace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
