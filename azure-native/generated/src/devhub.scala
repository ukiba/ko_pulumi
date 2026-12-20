package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object devhub:
  object DevhubFunctions:
    /**
     * Gets ADOOAuth info used to authenticate users with ADO.
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2024-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getADOOAuthInfo(args: Endofunction[com.pulumi.azurenative.devhub.inputs.GetADOOAuthInfoArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devhub.outputs.GetADOOAuthInfoResult] =
      val argsBuilder = com.pulumi.azurenative.devhub.inputs.GetADOOAuthInfoArgs.builder
      com.pulumi.azurenative.devhub.DevhubFunctions.getADOOAuthInfo(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets ADOOAuth info used to authenticate users with ADO.
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2024-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getADOOAuthInfoPlain(args: Endofunction[com.pulumi.azurenative.devhub.inputs.GetADOOAuthInfoPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devhub.outputs.GetADOOAuthInfoResult] =
      val argsBuilder = com.pulumi.azurenative.devhub.inputs.GetADOOAuthInfoPlainArgs.builder
      com.pulumi.azurenative.devhub.DevhubFunctions.getADOOAuthInfoPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * URL used to authorize the Developer Hub GitHub App
     * 
     * Uses Azure REST API version 2023-08-01.
     * 
     * Other available API versions: 2022-10-11-preview, 2024-05-01-preview, 2024-08-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGitHubOAuth(args: Endofunction[com.pulumi.azurenative.devhub.inputs.GetGitHubOAuthArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devhub.outputs.GetGitHubOAuthResult] =
      val argsBuilder = com.pulumi.azurenative.devhub.inputs.GetGitHubOAuthArgs.builder
      com.pulumi.azurenative.devhub.DevhubFunctions.getGitHubOAuth(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * URL used to authorize the Developer Hub GitHub App
     * 
     * Uses Azure REST API version 2023-08-01.
     * 
     * Other available API versions: 2022-10-11-preview, 2024-05-01-preview, 2024-08-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGitHubOAuthPlain(args: Endofunction[com.pulumi.azurenative.devhub.inputs.GetGitHubOAuthPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devhub.outputs.GetGitHubOAuthResult] =
      val argsBuilder = com.pulumi.azurenative.devhub.inputs.GetGitHubOAuthPlainArgs.builder
      com.pulumi.azurenative.devhub.DevhubFunctions.getGitHubOAuthPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Resource representation of a IacProfile.
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     * 
     * Other available API versions: 2024-08-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIacProfile(args: Endofunction[com.pulumi.azurenative.devhub.inputs.GetIacProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devhub.outputs.GetIacProfileResult] =
      val argsBuilder = com.pulumi.azurenative.devhub.inputs.GetIacProfileArgs.builder
      com.pulumi.azurenative.devhub.DevhubFunctions.getIacProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Resource representation of a IacProfile.
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     * 
     * Other available API versions: 2024-08-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIacProfilePlain(args: Endofunction[com.pulumi.azurenative.devhub.inputs.GetIacProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devhub.outputs.GetIacProfileResult] =
      val argsBuilder = com.pulumi.azurenative.devhub.inputs.GetIacProfilePlainArgs.builder
      com.pulumi.azurenative.devhub.DevhubFunctions.getIacProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Resource representation of a workflow
     * 
     * Uses Azure REST API version 2023-08-01.
     * 
     * Other available API versions: 2022-10-11-preview, 2024-05-01-preview, 2024-08-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkflow(args: Endofunction[com.pulumi.azurenative.devhub.inputs.GetWorkflowArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devhub.outputs.GetWorkflowResult] =
      val argsBuilder = com.pulumi.azurenative.devhub.inputs.GetWorkflowArgs.builder
      com.pulumi.azurenative.devhub.DevhubFunctions.getWorkflow(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Resource representation of a workflow
     * 
     * Uses Azure REST API version 2023-08-01.
     * 
     * Other available API versions: 2022-10-11-preview, 2024-05-01-preview, 2024-08-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkflowPlain(args: Endofunction[com.pulumi.azurenative.devhub.inputs.GetWorkflowPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devhub.outputs.GetWorkflowResult] =
      val argsBuilder = com.pulumi.azurenative.devhub.inputs.GetWorkflowPlainArgs.builder
      com.pulumi.azurenative.devhub.DevhubFunctions.getWorkflowPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Resource representation of a IacProfile.
   * 
   * Uses Azure REST API version 2024-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-05-01-preview.
   * 
   * Other available API versions: 2024-08-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IacProfile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devhub.IacProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devhub.IacProfileArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devhub.IacProfile(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Resource representation of a workflow
   * 
   * Uses Azure REST API version 2023-08-01. In version 2.x of the Azure Native provider, it used API version 2022-10-11-preview.
   * 
   * Other available API versions: 2022-10-11-preview, 2024-05-01-preview, 2024-08-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Workflow(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devhub.WorkflowArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devhub.WorkflowArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devhub.Workflow(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
