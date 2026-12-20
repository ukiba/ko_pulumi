package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object computelimit:
  object ComputelimitFunctions:
    /**
     * Gets the properties of a guest subscription.
     * 
     * Uses Azure REST API version 2025-08-15.
     * 
     * Other available API versions: 2026-03-20, 2026-04-30, 2026-06-01, 2026-07-01, 2026-07-31. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native computelimit [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestSubscription(args: Endofunction[com.pulumi.azurenative.computelimit.inputs.GetGuestSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.computelimit.outputs.GetGuestSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.computelimit.inputs.GetGuestSubscriptionArgs.builder
      com.pulumi.azurenative.computelimit.ComputelimitFunctions.getGuestSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of a guest subscription.
     * 
     * Uses Azure REST API version 2025-08-15.
     * 
     * Other available API versions: 2026-03-20, 2026-04-30, 2026-06-01, 2026-07-01, 2026-07-31. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native computelimit [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.computelimit.inputs.GetGuestSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.computelimit.outputs.GetGuestSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.computelimit.inputs.GetGuestSubscriptionPlainArgs.builder
      com.pulumi.azurenative.computelimit.ComputelimitFunctions.getGuestSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the properties of a compute limit shared by the host subscription with its guest subscriptions.
     * 
     * Uses Azure REST API version 2025-08-15.
     * 
     * Other available API versions: 2026-03-20, 2026-04-30, 2026-06-01, 2026-07-01, 2026-07-31. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native computelimit [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSharedLimit(args: Endofunction[com.pulumi.azurenative.computelimit.inputs.GetSharedLimitArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.computelimit.outputs.GetSharedLimitResult] =
      val argsBuilder = com.pulumi.azurenative.computelimit.inputs.GetSharedLimitArgs.builder
      com.pulumi.azurenative.computelimit.ComputelimitFunctions.getSharedLimit(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of a compute limit shared by the host subscription with its guest subscriptions.
     * 
     * Uses Azure REST API version 2025-08-15.
     * 
     * Other available API versions: 2026-03-20, 2026-04-30, 2026-06-01, 2026-07-01, 2026-07-31. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native computelimit [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSharedLimitPlain(args: Endofunction[com.pulumi.azurenative.computelimit.inputs.GetSharedLimitPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.computelimit.outputs.GetSharedLimitResult] =
      val argsBuilder = com.pulumi.azurenative.computelimit.inputs.GetSharedLimitPlainArgs.builder
      com.pulumi.azurenative.computelimit.ComputelimitFunctions.getSharedLimitPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Guest subscription that consumes shared compute limits.
   * 
   * Uses Azure REST API version 2025-08-15.
   * 
   * Other available API versions: 2026-03-20, 2026-04-30, 2026-06-01, 2026-07-01, 2026-07-31. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native computelimit [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GuestSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.computelimit.GuestSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.computelimit.GuestSubscriptionArgs.builder
    com.pulumi.azurenative.computelimit.GuestSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Compute limits shared by the subscription.
   * 
   * Uses Azure REST API version 2025-08-15.
   * 
   * Other available API versions: 2026-03-20, 2026-04-30, 2026-06-01, 2026-07-01, 2026-07-31. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native computelimit [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SharedLimit(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.computelimit.SharedLimitArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.computelimit.SharedLimitArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.computelimit.SharedLimit(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
