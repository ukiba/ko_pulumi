package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object durabletask:
  object DurabletaskFunctions:
    /**
     * Get a Retention Policy
     * 
     * Uses Azure REST API version 2026-02-01.
     * 
     * Other available API versions: 2025-04-01-preview, 2025-11-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native durabletask [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRetentionPolicy(args: Endofunction[com.pulumi.azurenative.durabletask.inputs.GetRetentionPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.durabletask.outputs.GetRetentionPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.durabletask.inputs.GetRetentionPolicyArgs.builder
      com.pulumi.azurenative.durabletask.DurabletaskFunctions.getRetentionPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Retention Policy
     * 
     * Uses Azure REST API version 2026-02-01.
     * 
     * Other available API versions: 2025-04-01-preview, 2025-11-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native durabletask [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRetentionPolicyPlain(args: Endofunction[com.pulumi.azurenative.durabletask.inputs.GetRetentionPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.durabletask.outputs.GetRetentionPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.durabletask.inputs.GetRetentionPolicyPlainArgs.builder
      com.pulumi.azurenative.durabletask.DurabletaskFunctions.getRetentionPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Scheduler
     * 
     * Uses Azure REST API version 2026-02-01.
     * 
     * Other available API versions: 2024-10-01-preview, 2025-04-01-preview, 2025-11-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native durabletask [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScheduler(args: Endofunction[com.pulumi.azurenative.durabletask.inputs.GetSchedulerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.durabletask.outputs.GetSchedulerResult] =
      val argsBuilder = com.pulumi.azurenative.durabletask.inputs.GetSchedulerArgs.builder
      com.pulumi.azurenative.durabletask.DurabletaskFunctions.getScheduler(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Scheduler
     * 
     * Uses Azure REST API version 2026-02-01.
     * 
     * Other available API versions: 2024-10-01-preview, 2025-04-01-preview, 2025-11-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native durabletask [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchedulerPlain(args: Endofunction[com.pulumi.azurenative.durabletask.inputs.GetSchedulerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.durabletask.outputs.GetSchedulerResult] =
      val argsBuilder = com.pulumi.azurenative.durabletask.inputs.GetSchedulerPlainArgs.builder
      com.pulumi.azurenative.durabletask.DurabletaskFunctions.getSchedulerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a private endpoint connection for the durable task scheduler
     * 
     * Uses Azure REST API version 2026-02-01.
     * 
     * Other available API versions: 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native durabletask [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchedulerPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.durabletask.inputs.GetSchedulerPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.durabletask.outputs.GetSchedulerPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.durabletask.inputs.GetSchedulerPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.durabletask.DurabletaskFunctions.getSchedulerPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a private endpoint connection for the durable task scheduler
     * 
     * Uses Azure REST API version 2026-02-01.
     * 
     * Other available API versions: 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native durabletask [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchedulerPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.durabletask.inputs.GetSchedulerPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.durabletask.outputs.GetSchedulerPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.durabletask.inputs.GetSchedulerPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.durabletask.DurabletaskFunctions.getSchedulerPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Task Hub
     * 
     * Uses Azure REST API version 2026-02-01.
     * 
     * Other available API versions: 2024-10-01-preview, 2025-04-01-preview, 2025-11-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native durabletask [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTaskHub(args: Endofunction[com.pulumi.azurenative.durabletask.inputs.GetTaskHubArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.durabletask.outputs.GetTaskHubResult] =
      val argsBuilder = com.pulumi.azurenative.durabletask.inputs.GetTaskHubArgs.builder
      com.pulumi.azurenative.durabletask.DurabletaskFunctions.getTaskHub(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Task Hub
     * 
     * Uses Azure REST API version 2026-02-01.
     * 
     * Other available API versions: 2024-10-01-preview, 2025-04-01-preview, 2025-11-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native durabletask [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTaskHubPlain(args: Endofunction[com.pulumi.azurenative.durabletask.inputs.GetTaskHubPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.durabletask.outputs.GetTaskHubResult] =
      val argsBuilder = com.pulumi.azurenative.durabletask.inputs.GetTaskHubPlainArgs.builder
      com.pulumi.azurenative.durabletask.DurabletaskFunctions.getTaskHubPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A retention policy resource belonging to the scheduler
   * 
   * Uses Azure REST API version 2026-02-01.
   * 
   * Other available API versions: 2025-04-01-preview, 2025-11-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native durabletask [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RetentionPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.durabletask.RetentionPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.durabletask.RetentionPolicyArgs.builder
    com.pulumi.azurenative.durabletask.RetentionPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Durable Task Scheduler resource
   * 
   * Uses Azure REST API version 2026-02-01. In version 2.x of the Azure Native provider, it used API version 2024-10-01-preview.
   * 
   * Other available API versions: 2024-10-01-preview, 2025-04-01-preview, 2025-11-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native durabletask [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Scheduler(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.durabletask.SchedulerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.durabletask.SchedulerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.durabletask.Scheduler(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The private endpoint connection resource.
   * 
   * Uses Azure REST API version 2026-02-01.
   * 
   * Other available API versions: 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native durabletask [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SchedulerPrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.durabletask.SchedulerPrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.durabletask.SchedulerPrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.durabletask.SchedulerPrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Task Hub resource belonging to the scheduler
   * 
   * Uses Azure REST API version 2026-02-01. In version 2.x of the Azure Native provider, it used API version 2024-10-01-preview.
   * 
   * Other available API versions: 2024-10-01-preview, 2025-04-01-preview, 2025-11-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native durabletask [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TaskHub(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.durabletask.TaskHubArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.durabletask.TaskHubArgs.builder
    com.pulumi.azurenative.durabletask.TaskHub(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
