package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object subscription:
  /**
   * Subscription Information with the alias.
   * 
   * Uses Azure REST API version 2024-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-10-01.
   * 
   * Other available API versions: 2021-10-01, 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native subscription [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Alias(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.subscription.AliasArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.subscription.AliasArgs.builder
    com.pulumi.azurenative.subscription.Alias(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object SubscriptionFunctions:
    /**
     * Get Alias Subscription.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-10-01, 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native subscription [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAlias(args: Endofunction[com.pulumi.azurenative.subscription.inputs.GetAliasArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.subscription.outputs.GetAliasResult] =
      val argsBuilder = com.pulumi.azurenative.subscription.inputs.GetAliasArgs.builder
      com.pulumi.azurenative.subscription.SubscriptionFunctions.getAlias(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Alias Subscription.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-10-01, 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native subscription [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAliasPlain(args: Endofunction[com.pulumi.azurenative.subscription.inputs.GetAliasPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.subscription.outputs.GetAliasResult] =
      val argsBuilder = com.pulumi.azurenative.subscription.inputs.GetAliasPlainArgs.builder
      com.pulumi.azurenative.subscription.SubscriptionFunctions.getAliasPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation to view Initiator Subscription Changed Request
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native subscription [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSubscriptionTarDirectory(args: Endofunction[com.pulumi.azurenative.subscription.inputs.GetSubscriptionTarDirectoryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.subscription.outputs.GetSubscriptionTarDirectoryResult] =
      val argsBuilder = com.pulumi.azurenative.subscription.inputs.GetSubscriptionTarDirectoryArgs.builder
      com.pulumi.azurenative.subscription.SubscriptionFunctions.getSubscriptionTarDirectory(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation to view Initiator Subscription Changed Request
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native subscription [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSubscriptionTarDirectoryPlain(args: Endofunction[com.pulumi.azurenative.subscription.inputs.GetSubscriptionTarDirectoryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.subscription.outputs.GetSubscriptionTarDirectoryResult] =
      val argsBuilder = com.pulumi.azurenative.subscription.inputs.GetSubscriptionTarDirectoryPlainArgs.builder
      com.pulumi.azurenative.subscription.SubscriptionFunctions.getSubscriptionTarDirectoryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Subscription Response for Changed Target Directory.
   * 
   * Uses Azure REST API version 2024-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-08-01-preview.
   * 
   * Other available API versions: 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native subscription [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SubscriptionTarDirectory(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.subscription.SubscriptionTarDirectoryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.subscription.SubscriptionTarDirectoryArgs.builder
    com.pulumi.azurenative.subscription.SubscriptionTarDirectory(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
