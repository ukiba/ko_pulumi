package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object chaos:
  /**
   * Model that represents a Capability resource.
   * 
   * Uses Azure REST API version 2024-03-22-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-15-preview.
   * 
   * Other available API versions: 2023-04-15-preview, 2023-09-01-preview, 2023-10-27-preview, 2023-11-01, 2024-01-01, 2024-11-01-preview, 2025-01-01, 2026-05-01-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native chaos [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Capability(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.chaos.CapabilityArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.chaos.CapabilityArgs.builder
    com.pulumi.azurenative.chaos.Capability(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ChaosFunctions:
    /**
     * Get a Capability resource that extends a Target resource.
     * 
     * Uses Azure REST API version 2024-03-22-preview.
     * 
     * Other available API versions: 2023-04-15-preview, 2023-09-01-preview, 2023-10-27-preview, 2023-11-01, 2024-01-01, 2024-11-01-preview, 2025-01-01, 2026-05-01-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native chaos [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCapability(args: Endofunction[com.pulumi.azurenative.chaos.inputs.GetCapabilityArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.chaos.outputs.GetCapabilityResult] =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.GetCapabilityArgs.builder
      com.pulumi.azurenative.chaos.ChaosFunctions.getCapability(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Capability resource that extends a Target resource.
     * 
     * Uses Azure REST API version 2024-03-22-preview.
     * 
     * Other available API versions: 2023-04-15-preview, 2023-09-01-preview, 2023-10-27-preview, 2023-11-01, 2024-01-01, 2024-11-01-preview, 2025-01-01, 2026-05-01-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native chaos [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCapabilityPlain(args: Endofunction[com.pulumi.azurenative.chaos.inputs.GetCapabilityPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.chaos.outputs.GetCapabilityResult] =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.GetCapabilityPlainArgs.builder
      com.pulumi.azurenative.chaos.ChaosFunctions.getCapabilityPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Experiment resource.
     * 
     * Uses Azure REST API version 2024-03-22-preview.
     * 
     * Other available API versions: 2023-04-15-preview, 2023-09-01-preview, 2023-10-27-preview, 2023-11-01, 2024-01-01, 2024-11-01-preview, 2025-01-01, 2026-05-01-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native chaos [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExperiment(args: Endofunction[com.pulumi.azurenative.chaos.inputs.GetExperimentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.chaos.outputs.GetExperimentResult] =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.GetExperimentArgs.builder
      com.pulumi.azurenative.chaos.ChaosFunctions.getExperiment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Experiment resource.
     * 
     * Uses Azure REST API version 2024-03-22-preview.
     * 
     * Other available API versions: 2023-04-15-preview, 2023-09-01-preview, 2023-10-27-preview, 2023-11-01, 2024-01-01, 2024-11-01-preview, 2025-01-01, 2026-05-01-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native chaos [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExperimentPlain(args: Endofunction[com.pulumi.azurenative.chaos.inputs.GetExperimentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.chaos.outputs.GetExperimentResult] =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.GetExperimentPlainArgs.builder
      com.pulumi.azurenative.chaos.ChaosFunctions.getExperimentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Execution details of an experiment resource.
     * 
     * Uses Azure REST API version 2024-03-22-preview.
     * 
     * Other available API versions: 2023-11-01, 2024-01-01, 2024-11-01-preview, 2025-01-01, 2026-05-01-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native chaos [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExperimentExecutionDetails(args: Endofunction[com.pulumi.azurenative.chaos.inputs.GetExperimentExecutionDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.chaos.outputs.GetExperimentExecutionDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.GetExperimentExecutionDetailsArgs.builder
      com.pulumi.azurenative.chaos.ChaosFunctions.getExperimentExecutionDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Execution details of an experiment resource.
     * 
     * Uses Azure REST API version 2024-03-22-preview.
     * 
     * Other available API versions: 2023-11-01, 2024-01-01, 2024-11-01-preview, 2025-01-01, 2026-05-01-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native chaos [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExperimentExecutionDetailsPlain(args: Endofunction[com.pulumi.azurenative.chaos.inputs.GetExperimentExecutionDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.chaos.outputs.GetExperimentExecutionDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.GetExperimentExecutionDetailsPlainArgs.builder
      com.pulumi.azurenative.chaos.ChaosFunctions.getExperimentExecutionDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a private access resource
     * 
     * Uses Azure REST API version 2024-03-22-preview.
     * 
     * Other available API versions: 2023-10-27-preview, 2024-11-01-preview, 2026-05-01-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native chaos [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateAccess(args: Endofunction[com.pulumi.azurenative.chaos.inputs.GetPrivateAccessArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.chaos.outputs.GetPrivateAccessResult] =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.GetPrivateAccessArgs.builder
      com.pulumi.azurenative.chaos.ChaosFunctions.getPrivateAccess(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a private access resource
     * 
     * Uses Azure REST API version 2024-03-22-preview.
     * 
     * Other available API versions: 2023-10-27-preview, 2024-11-01-preview, 2026-05-01-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native chaos [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateAccessPlain(args: Endofunction[com.pulumi.azurenative.chaos.inputs.GetPrivateAccessPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.chaos.outputs.GetPrivateAccessResult] =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.GetPrivateAccessPlainArgs.builder
      com.pulumi.azurenative.chaos.ChaosFunctions.getPrivateAccessPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Target resource that extends a tracked regional resource.
     * 
     * Uses Azure REST API version 2024-03-22-preview.
     * 
     * Other available API versions: 2023-04-15-preview, 2023-09-01-preview, 2023-10-27-preview, 2023-11-01, 2024-01-01, 2024-11-01-preview, 2025-01-01, 2026-05-01-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native chaos [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTarget(args: Endofunction[com.pulumi.azurenative.chaos.inputs.GetTargetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.chaos.outputs.GetTargetResult] =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.GetTargetArgs.builder
      com.pulumi.azurenative.chaos.ChaosFunctions.getTarget(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Target resource that extends a tracked regional resource.
     * 
     * Uses Azure REST API version 2024-03-22-preview.
     * 
     * Other available API versions: 2023-04-15-preview, 2023-09-01-preview, 2023-10-27-preview, 2023-11-01, 2024-01-01, 2024-11-01-preview, 2025-01-01, 2026-05-01-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native chaos [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTargetPlain(args: Endofunction[com.pulumi.azurenative.chaos.inputs.GetTargetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.chaos.outputs.GetTargetResult] =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.GetTargetPlainArgs.builder
      com.pulumi.azurenative.chaos.ChaosFunctions.getTargetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Model that represents a Experiment resource.
   * 
   * Uses Azure REST API version 2024-03-22-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-15-preview.
   * 
   * Other available API versions: 2023-04-15-preview, 2023-09-01-preview, 2023-10-27-preview, 2023-11-01, 2024-01-01, 2024-11-01-preview, 2025-01-01, 2026-05-01-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native chaos [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Experiment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.chaos.ExperimentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.chaos.ExperimentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.chaos.Experiment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * PrivateAccesses tracked resource.
   * 
   * Uses Azure REST API version 2024-03-22-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-27-preview.
   * 
   * Other available API versions: 2023-10-27-preview, 2024-11-01-preview, 2026-05-01-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native chaos [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateAccess(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.chaos.PrivateAccessArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.chaos.PrivateAccessArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.chaos.PrivateAccess(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Model that represents a Target resource.
   * 
   * Uses Azure REST API version 2024-03-22-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-15-preview.
   * 
   * Other available API versions: 2023-04-15-preview, 2023-09-01-preview, 2023-10-27-preview, 2023-11-01, 2024-01-01, 2024-11-01-preview, 2025-01-01, 2026-05-01-preview, 2026-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native chaos [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Target(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.chaos.TargetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.chaos.TargetArgs.builder
    com.pulumi.azurenative.chaos.Target(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
