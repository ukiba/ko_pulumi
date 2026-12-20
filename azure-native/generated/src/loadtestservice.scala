package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object loadtestservice:
  /**
   * LoadTest details.
   * 
   * Uses Azure REST API version 2023-12-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-12-01.
   * 
   * Other available API versions: 2022-12-01, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native loadtestservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:loadtestservice:LoadTest myLoadTest /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.LoadTestService/loadTests/{loadTestName}
   * ```
   */
  inline def LoadTest(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.loadtestservice.LoadTestArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.loadtestservice.LoadTestArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.loadtestservice.LoadTest(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * LoadTest mapping resource details
   * 
   * Uses Azure REST API version 2023-12-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-12-01-preview.
   * 
   * Other available API versions: 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native loadtestservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def LoadTestMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.loadtestservice.LoadTestMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.loadtestservice.LoadTestMappingArgs.builder
    com.pulumi.azurenative.loadtestservice.LoadTestMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * LoadTest profile mapping resource details
   * 
   * Uses Azure REST API version 2023-12-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-12-01-preview.
   * 
   * Other available API versions: 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native loadtestservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def LoadTestProfileMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.loadtestservice.LoadTestProfileMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.loadtestservice.LoadTestProfileMappingArgs.builder
    com.pulumi.azurenative.loadtestservice.LoadTestProfileMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object LoadtestserviceFunctions:
    /**
     * Get a LoadTestResource
     * 
     * Uses Azure REST API version 2023-12-01-preview.
     * 
     * Other available API versions: 2022-12-01, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native loadtestservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLoadTest(args: Endofunction[com.pulumi.azurenative.loadtestservice.inputs.GetLoadTestArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.loadtestservice.outputs.GetLoadTestResult] =
      val argsBuilder = com.pulumi.azurenative.loadtestservice.inputs.GetLoadTestArgs.builder
      com.pulumi.azurenative.loadtestservice.LoadtestserviceFunctions.getLoadTest(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a LoadTestResource
     * 
     * Uses Azure REST API version 2023-12-01-preview.
     * 
     * Other available API versions: 2022-12-01, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native loadtestservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLoadTestPlain(args: Endofunction[com.pulumi.azurenative.loadtestservice.inputs.GetLoadTestPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.loadtestservice.outputs.GetLoadTestResult] =
      val argsBuilder = com.pulumi.azurenative.loadtestservice.inputs.GetLoadTestPlainArgs.builder
      com.pulumi.azurenative.loadtestservice.LoadtestserviceFunctions.getLoadTestPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a LoadTestMappingResource
     * 
     * Uses Azure REST API version 2023-12-01-preview.
     * 
     * Other available API versions: 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native loadtestservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLoadTestMapping(args: Endofunction[com.pulumi.azurenative.loadtestservice.inputs.GetLoadTestMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.loadtestservice.outputs.GetLoadTestMappingResult] =
      val argsBuilder = com.pulumi.azurenative.loadtestservice.inputs.GetLoadTestMappingArgs.builder
      com.pulumi.azurenative.loadtestservice.LoadtestserviceFunctions.getLoadTestMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a LoadTestMappingResource
     * 
     * Uses Azure REST API version 2023-12-01-preview.
     * 
     * Other available API versions: 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native loadtestservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLoadTestMappingPlain(args: Endofunction[com.pulumi.azurenative.loadtestservice.inputs.GetLoadTestMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.loadtestservice.outputs.GetLoadTestMappingResult] =
      val argsBuilder = com.pulumi.azurenative.loadtestservice.inputs.GetLoadTestMappingPlainArgs.builder
      com.pulumi.azurenative.loadtestservice.LoadtestserviceFunctions.getLoadTestMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a LoadTestProfileMappingResource
     * 
     * Uses Azure REST API version 2023-12-01-preview.
     * 
     * Other available API versions: 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native loadtestservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLoadTestProfileMapping(args: Endofunction[com.pulumi.azurenative.loadtestservice.inputs.GetLoadTestProfileMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.loadtestservice.outputs.GetLoadTestProfileMappingResult] =
      val argsBuilder = com.pulumi.azurenative.loadtestservice.inputs.GetLoadTestProfileMappingArgs.builder
      com.pulumi.azurenative.loadtestservice.LoadtestserviceFunctions.getLoadTestProfileMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a LoadTestProfileMappingResource
     * 
     * Uses Azure REST API version 2023-12-01-preview.
     * 
     * Other available API versions: 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native loadtestservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLoadTestProfileMappingPlain(args: Endofunction[com.pulumi.azurenative.loadtestservice.inputs.GetLoadTestProfileMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.loadtestservice.outputs.GetLoadTestProfileMappingResult] =
      val argsBuilder = com.pulumi.azurenative.loadtestservice.inputs.GetLoadTestProfileMappingPlainArgs.builder
      com.pulumi.azurenative.loadtestservice.LoadtestserviceFunctions.getLoadTestProfileMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a PlaywrightWorkspace
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-09-01, 2026-01-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native loadtestservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPlaywrightWorkspace(args: Endofunction[com.pulumi.azurenative.loadtestservice.inputs.GetPlaywrightWorkspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.loadtestservice.outputs.GetPlaywrightWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.loadtestservice.inputs.GetPlaywrightWorkspaceArgs.builder
      com.pulumi.azurenative.loadtestservice.LoadtestserviceFunctions.getPlaywrightWorkspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a PlaywrightWorkspace
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-09-01, 2026-01-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native loadtestservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPlaywrightWorkspacePlain(args: Endofunction[com.pulumi.azurenative.loadtestservice.inputs.GetPlaywrightWorkspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.loadtestservice.outputs.GetPlaywrightWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.loadtestservice.inputs.GetPlaywrightWorkspacePlainArgs.builder
      com.pulumi.azurenative.loadtestservice.LoadtestserviceFunctions.getPlaywrightWorkspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Playwright workspace resource.
   * 
   * Uses Azure REST API version 2025-07-01-preview.
   * 
   * Other available API versions: 2025-09-01, 2026-01-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native loadtestservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PlaywrightWorkspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.loadtestservice.PlaywrightWorkspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.loadtestservice.PlaywrightWorkspaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.loadtestservice.PlaywrightWorkspace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
