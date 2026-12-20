package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object computeschedule:
  object ComputescheduleFunctions:
    /**
     * Get a ScheduledAction
     * 
     * Uses Azure REST API version 2025-04-15-preview.
     * 
     * Other available API versions: 2026-01-01-preview, 2026-03-01-preview, 2026-04-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native computeschedule [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScheduledAction(args: Endofunction[com.pulumi.azurenative.computeschedule.inputs.GetScheduledActionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.computeschedule.outputs.GetScheduledActionResult] =
      val argsBuilder = com.pulumi.azurenative.computeschedule.inputs.GetScheduledActionArgs.builder
      com.pulumi.azurenative.computeschedule.ComputescheduleFunctions.getScheduledAction(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ScheduledAction
     * 
     * Uses Azure REST API version 2025-04-15-preview.
     * 
     * Other available API versions: 2026-01-01-preview, 2026-03-01-preview, 2026-04-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native computeschedule [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScheduledActionPlain(args: Endofunction[com.pulumi.azurenative.computeschedule.inputs.GetScheduledActionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.computeschedule.outputs.GetScheduledActionResult] =
      val argsBuilder = com.pulumi.azurenative.computeschedule.inputs.GetScheduledActionPlainArgs.builder
      com.pulumi.azurenative.computeschedule.ComputescheduleFunctions.getScheduledActionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The scheduled action resource
   * 
   * Uses Azure REST API version 2025-04-15-preview.
   * 
   * Other available API versions: 2026-01-01-preview, 2026-03-01-preview, 2026-04-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native computeschedule [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ScheduledAction(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.computeschedule.ScheduledActionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.computeschedule.ScheduledActionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.computeschedule.ScheduledAction(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
