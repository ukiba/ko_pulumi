package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object databasewatcher:
  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-07-19-preview.
   * 
   * Other available API versions: 2024-07-19-preview, 2025-01-02. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databasewatcher [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AlertRuleResource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databasewatcher.AlertRuleResourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.databasewatcher.AlertRuleResourceArgs.builder
    com.pulumi.azurenative.databasewatcher.AlertRuleResource(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DatabasewatcherFunctions:
    /**
     * Get a AlertRuleResource
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-07-19-preview, 2025-01-02. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databasewatcher [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAlertRuleResource(args: Endofunction[com.pulumi.azurenative.databasewatcher.inputs.GetAlertRuleResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databasewatcher.outputs.GetAlertRuleResourceResult] =
      val argsBuilder = com.pulumi.azurenative.databasewatcher.inputs.GetAlertRuleResourceArgs.builder
      com.pulumi.azurenative.databasewatcher.DatabasewatcherFunctions.getAlertRuleResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AlertRuleResource
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-07-19-preview, 2025-01-02. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databasewatcher [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAlertRuleResourcePlain(args: Endofunction[com.pulumi.azurenative.databasewatcher.inputs.GetAlertRuleResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databasewatcher.outputs.GetAlertRuleResourceResult] =
      val argsBuilder = com.pulumi.azurenative.databasewatcher.inputs.GetAlertRuleResourcePlainArgs.builder
      com.pulumi.azurenative.databasewatcher.DatabasewatcherFunctions.getAlertRuleResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SharedPrivateLinkResource
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-07-19-preview, 2025-01-02. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databasewatcher [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSharedPrivateLinkResource(args: Endofunction[com.pulumi.azurenative.databasewatcher.inputs.GetSharedPrivateLinkResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databasewatcher.outputs.GetSharedPrivateLinkResourceResult] =
      val argsBuilder = com.pulumi.azurenative.databasewatcher.inputs.GetSharedPrivateLinkResourceArgs.builder
      com.pulumi.azurenative.databasewatcher.DatabasewatcherFunctions.getSharedPrivateLinkResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SharedPrivateLinkResource
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-07-19-preview, 2025-01-02. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databasewatcher [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSharedPrivateLinkResourcePlain(args: Endofunction[com.pulumi.azurenative.databasewatcher.inputs.GetSharedPrivateLinkResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databasewatcher.outputs.GetSharedPrivateLinkResourceResult] =
      val argsBuilder = com.pulumi.azurenative.databasewatcher.inputs.GetSharedPrivateLinkResourcePlainArgs.builder
      com.pulumi.azurenative.databasewatcher.DatabasewatcherFunctions.getSharedPrivateLinkResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Target
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-07-19-preview, 2025-01-02. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databasewatcher [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTarget(args: Endofunction[com.pulumi.azurenative.databasewatcher.inputs.GetTargetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databasewatcher.outputs.GetTargetResult] =
      val argsBuilder = com.pulumi.azurenative.databasewatcher.inputs.GetTargetArgs.builder
      com.pulumi.azurenative.databasewatcher.DatabasewatcherFunctions.getTarget(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Target
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-07-19-preview, 2025-01-02. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databasewatcher [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTargetPlain(args: Endofunction[com.pulumi.azurenative.databasewatcher.inputs.GetTargetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databasewatcher.outputs.GetTargetResult] =
      val argsBuilder = com.pulumi.azurenative.databasewatcher.inputs.GetTargetPlainArgs.builder
      com.pulumi.azurenative.databasewatcher.DatabasewatcherFunctions.getTargetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Watcher
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-07-19-preview, 2025-01-02. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databasewatcher [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWatcher(args: Endofunction[com.pulumi.azurenative.databasewatcher.inputs.GetWatcherArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databasewatcher.outputs.GetWatcherResult] =
      val argsBuilder = com.pulumi.azurenative.databasewatcher.inputs.GetWatcherArgs.builder
      com.pulumi.azurenative.databasewatcher.DatabasewatcherFunctions.getWatcher(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Watcher
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-07-19-preview, 2025-01-02. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databasewatcher [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWatcherPlain(args: Endofunction[com.pulumi.azurenative.databasewatcher.inputs.GetWatcherPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databasewatcher.outputs.GetWatcherResult] =
      val argsBuilder = com.pulumi.azurenative.databasewatcher.inputs.GetWatcherPlainArgs.builder
      com.pulumi.azurenative.databasewatcher.DatabasewatcherFunctions.getWatcherPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-09-01-preview.
   * 
   * Other available API versions: 2023-09-01-preview, 2024-07-19-preview, 2025-01-02. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databasewatcher [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SharedPrivateLinkResource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databasewatcher.SharedPrivateLinkResourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.databasewatcher.SharedPrivateLinkResourceArgs.builder
    com.pulumi.azurenative.databasewatcher.SharedPrivateLinkResource(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-09-01-preview.
   * 
   * Other available API versions: 2023-09-01-preview, 2024-07-19-preview, 2025-01-02. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databasewatcher [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Target(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databasewatcher.TargetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.databasewatcher.TargetArgs.builder
    com.pulumi.azurenative.databasewatcher.Target(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The DatabaseWatcherProviderHub resource.
   * 
   * Uses Azure REST API version 2024-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-09-01-preview.
   * 
   * Other available API versions: 2023-09-01-preview, 2024-07-19-preview, 2025-01-02. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databasewatcher [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Watcher(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databasewatcher.WatcherArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.databasewatcher.WatcherArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.databasewatcher.Watcher(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
