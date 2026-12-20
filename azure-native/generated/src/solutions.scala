package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object solutions:
  /**
   * Information about managed application.
   * 
   * Uses Azure REST API version 2021-07-01. In version 2.x of the Azure Native provider, it used API version 2021-07-01.
   * 
   * Other available API versions: 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native solutions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Application(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.solutions.ApplicationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.solutions.ApplicationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.solutions.Application(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Information about managed application definition.
   * 
   * Uses Azure REST API version 2021-07-01. In version 2.x of the Azure Native provider, it used API version 2021-07-01.
   * 
   * Other available API versions: 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native solutions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApplicationDefinition(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.solutions.ApplicationDefinitionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.solutions.ApplicationDefinitionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.solutions.ApplicationDefinition(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Information about JIT request definition.
   * 
   * Uses Azure REST API version 2021-07-01. In version 2.x of the Azure Native provider, it used API version 2021-07-01.
   * 
   * Other available API versions: 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native solutions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def JitRequest(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.solutions.JitRequestArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.solutions.JitRequestArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.solutions.JitRequest(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object SolutionsFunctions:
    /**
     * Gets the managed application.
     * 
     * Uses Azure REST API version 2021-07-01.
     * 
     * Other available API versions: 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native solutions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplication(args: Endofunction[com.pulumi.azurenative.solutions.inputs.GetApplicationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.solutions.outputs.GetApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.GetApplicationArgs.builder
      com.pulumi.azurenative.solutions.SolutionsFunctions.getApplication(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the managed application.
     * 
     * Uses Azure REST API version 2021-07-01.
     * 
     * Other available API versions: 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native solutions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplicationPlain(args: Endofunction[com.pulumi.azurenative.solutions.inputs.GetApplicationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.solutions.outputs.GetApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.GetApplicationPlainArgs.builder
      com.pulumi.azurenative.solutions.SolutionsFunctions.getApplicationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the managed application definition.
     * 
     * Uses Azure REST API version 2021-07-01.
     * 
     * Other available API versions: 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native solutions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplicationDefinition(args: Endofunction[com.pulumi.azurenative.solutions.inputs.GetApplicationDefinitionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.solutions.outputs.GetApplicationDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.GetApplicationDefinitionArgs.builder
      com.pulumi.azurenative.solutions.SolutionsFunctions.getApplicationDefinition(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the managed application definition.
     * 
     * Uses Azure REST API version 2021-07-01.
     * 
     * Other available API versions: 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native solutions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplicationDefinitionPlain(args: Endofunction[com.pulumi.azurenative.solutions.inputs.GetApplicationDefinitionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.solutions.outputs.GetApplicationDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.GetApplicationDefinitionPlainArgs.builder
      com.pulumi.azurenative.solutions.SolutionsFunctions.getApplicationDefinitionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the JIT request.
     * 
     * Uses Azure REST API version 2021-07-01.
     * 
     * Other available API versions: 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native solutions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getJitRequest(args: Endofunction[com.pulumi.azurenative.solutions.inputs.GetJitRequestArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.solutions.outputs.GetJitRequestResult] =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.GetJitRequestArgs.builder
      com.pulumi.azurenative.solutions.SolutionsFunctions.getJitRequest(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the JIT request.
     * 
     * Uses Azure REST API version 2021-07-01.
     * 
     * Other available API versions: 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native solutions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getJitRequestPlain(args: Endofunction[com.pulumi.azurenative.solutions.inputs.GetJitRequestPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.solutions.outputs.GetJitRequestResult] =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.GetJitRequestPlainArgs.builder
      com.pulumi.azurenative.solutions.SolutionsFunctions.getJitRequestPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List allowed upgrade plans for application.
     * 
     * Uses Azure REST API version 2021-07-01.
     * 
     * Other available API versions: 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native solutions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listApplicationAllowedUpgradePlans(args: Endofunction[com.pulumi.azurenative.solutions.inputs.ListApplicationAllowedUpgradePlansArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.solutions.outputs.ListApplicationAllowedUpgradePlansResult] =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.ListApplicationAllowedUpgradePlansArgs.builder
      com.pulumi.azurenative.solutions.SolutionsFunctions.listApplicationAllowedUpgradePlans(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List allowed upgrade plans for application.
     * 
     * Uses Azure REST API version 2021-07-01.
     * 
     * Other available API versions: 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native solutions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listApplicationAllowedUpgradePlansPlain(args: Endofunction[com.pulumi.azurenative.solutions.inputs.ListApplicationAllowedUpgradePlansPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.solutions.outputs.ListApplicationAllowedUpgradePlansResult] =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.ListApplicationAllowedUpgradePlansPlainArgs.builder
      com.pulumi.azurenative.solutions.SolutionsFunctions.listApplicationAllowedUpgradePlansPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List tokens for application.
     * 
     * Uses Azure REST API version 2021-07-01.
     * 
     * Other available API versions: 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native solutions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listApplicationTokens(args: Endofunction[com.pulumi.azurenative.solutions.inputs.ListApplicationTokensArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.solutions.outputs.ListApplicationTokensResult] =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.ListApplicationTokensArgs.builder
      com.pulumi.azurenative.solutions.SolutionsFunctions.listApplicationTokens(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List tokens for application.
     * 
     * Uses Azure REST API version 2021-07-01.
     * 
     * Other available API versions: 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native solutions [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listApplicationTokensPlain(args: Endofunction[com.pulumi.azurenative.solutions.inputs.ListApplicationTokensPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.solutions.outputs.ListApplicationTokensResult] =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.ListApplicationTokensPlainArgs.builder
      com.pulumi.azurenative.solutions.SolutionsFunctions.listApplicationTokensPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
