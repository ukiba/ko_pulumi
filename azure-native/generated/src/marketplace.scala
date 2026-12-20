package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object marketplace:
  object MarketplaceFunctions:
    /**
     * Gets private store collection
     * 
     * Uses Azure REST API version 2023-01-01.
     * 
     * Other available API versions: 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native marketplace [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateStoreCollection(args: Endofunction[com.pulumi.azurenative.marketplace.inputs.GetPrivateStoreCollectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.marketplace.outputs.GetPrivateStoreCollectionResult] =
      val argsBuilder = com.pulumi.azurenative.marketplace.inputs.GetPrivateStoreCollectionArgs.builder
      com.pulumi.azurenative.marketplace.MarketplaceFunctions.getPrivateStoreCollection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets private store collection
     * 
     * Uses Azure REST API version 2023-01-01.
     * 
     * Other available API versions: 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native marketplace [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateStoreCollectionPlain(args: Endofunction[com.pulumi.azurenative.marketplace.inputs.GetPrivateStoreCollectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.marketplace.outputs.GetPrivateStoreCollectionResult] =
      val argsBuilder = com.pulumi.azurenative.marketplace.inputs.GetPrivateStoreCollectionPlainArgs.builder
      com.pulumi.azurenative.marketplace.MarketplaceFunctions.getPrivateStoreCollectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a specific offer.
     * 
     * Uses Azure REST API version 2023-01-01.
     * 
     * Other available API versions: 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native marketplace [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateStoreCollectionOffer(args: Endofunction[com.pulumi.azurenative.marketplace.inputs.GetPrivateStoreCollectionOfferArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.marketplace.outputs.GetPrivateStoreCollectionOfferResult] =
      val argsBuilder = com.pulumi.azurenative.marketplace.inputs.GetPrivateStoreCollectionOfferArgs.builder
      com.pulumi.azurenative.marketplace.MarketplaceFunctions.getPrivateStoreCollectionOffer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a specific offer.
     * 
     * Uses Azure REST API version 2023-01-01.
     * 
     * Other available API versions: 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native marketplace [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateStoreCollectionOfferPlain(args: Endofunction[com.pulumi.azurenative.marketplace.inputs.GetPrivateStoreCollectionOfferPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.marketplace.outputs.GetPrivateStoreCollectionOfferResult] =
      val argsBuilder = com.pulumi.azurenative.marketplace.inputs.GetPrivateStoreCollectionOfferPlainArgs.builder
      com.pulumi.azurenative.marketplace.MarketplaceFunctions.getPrivateStoreCollectionOfferPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get information about the user solution
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     */
    inline def getUserSolution(args: Endofunction[com.pulumi.azurenative.marketplace.inputs.GetUserSolutionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.marketplace.outputs.GetUserSolutionResult] =
      val argsBuilder = com.pulumi.azurenative.marketplace.inputs.GetUserSolutionArgs.builder
      com.pulumi.azurenative.marketplace.MarketplaceFunctions.getUserSolution(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about the user solution
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     */
    inline def getUserSolutionPlain(args: Endofunction[com.pulumi.azurenative.marketplace.inputs.GetUserSolutionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.marketplace.outputs.GetUserSolutionResult] =
      val argsBuilder = com.pulumi.azurenative.marketplace.inputs.GetUserSolutionPlainArgs.builder
      com.pulumi.azurenative.marketplace.MarketplaceFunctions.getUserSolutionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List new plans notifications
     * 
     * Uses Azure REST API version 2023-01-01.
     * 
     * Other available API versions: 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native marketplace [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPrivateStoreNewPlansNotifications(args: Endofunction[com.pulumi.azurenative.marketplace.inputs.ListPrivateStoreNewPlansNotificationsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.marketplace.outputs.ListPrivateStoreNewPlansNotificationsResult] =
      val argsBuilder = com.pulumi.azurenative.marketplace.inputs.ListPrivateStoreNewPlansNotificationsArgs.builder
      com.pulumi.azurenative.marketplace.MarketplaceFunctions.listPrivateStoreNewPlansNotifications(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List new plans notifications
     * 
     * Uses Azure REST API version 2023-01-01.
     * 
     * Other available API versions: 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native marketplace [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPrivateStoreNewPlansNotificationsPlain(args: Endofunction[com.pulumi.azurenative.marketplace.inputs.ListPrivateStoreNewPlansNotificationsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.marketplace.outputs.ListPrivateStoreNewPlansNotificationsResult] =
      val argsBuilder = com.pulumi.azurenative.marketplace.inputs.ListPrivateStoreNewPlansNotificationsPlainArgs.builder
      com.pulumi.azurenative.marketplace.MarketplaceFunctions.listPrivateStoreNewPlansNotificationsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List stop sell notifications for both stop sell offers and stop sell plans
     * 
     * Uses Azure REST API version 2023-01-01.
     * 
     * Other available API versions: 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native marketplace [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPrivateStoreStopSellOffersPlansNotifications(args: Endofunction[com.pulumi.azurenative.marketplace.inputs.ListPrivateStoreStopSellOffersPlansNotificationsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.marketplace.outputs.ListPrivateStoreStopSellOffersPlansNotificationsResult] =
      val argsBuilder = com.pulumi.azurenative.marketplace.inputs.ListPrivateStoreStopSellOffersPlansNotificationsArgs.builder
      com.pulumi.azurenative.marketplace.MarketplaceFunctions.listPrivateStoreStopSellOffersPlansNotifications(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List stop sell notifications for both stop sell offers and stop sell plans
     * 
     * Uses Azure REST API version 2023-01-01.
     * 
     * Other available API versions: 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native marketplace [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPrivateStoreStopSellOffersPlansNotificationsPlain(args: Endofunction[com.pulumi.azurenative.marketplace.inputs.ListPrivateStoreStopSellOffersPlansNotificationsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.marketplace.outputs.ListPrivateStoreStopSellOffersPlansNotificationsResult] =
      val argsBuilder = com.pulumi.azurenative.marketplace.inputs.ListPrivateStoreStopSellOffersPlansNotificationsPlainArgs.builder
      com.pulumi.azurenative.marketplace.MarketplaceFunctions.listPrivateStoreStopSellOffersPlansNotificationsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List all the subscriptions in the private store context
     * 
     * Uses Azure REST API version 2023-01-01.
     * 
     * Other available API versions: 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native marketplace [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPrivateStoreSubscriptionsContext(args: Endofunction[com.pulumi.azurenative.marketplace.inputs.ListPrivateStoreSubscriptionsContextArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.marketplace.outputs.ListPrivateStoreSubscriptionsContextResult] =
      val argsBuilder = com.pulumi.azurenative.marketplace.inputs.ListPrivateStoreSubscriptionsContextArgs.builder
      com.pulumi.azurenative.marketplace.MarketplaceFunctions.listPrivateStoreSubscriptionsContext(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List all the subscriptions in the private store context
     * 
     * Uses Azure REST API version 2023-01-01.
     * 
     * Other available API versions: 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native marketplace [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPrivateStoreSubscriptionsContextPlain(args: Endofunction[com.pulumi.azurenative.marketplace.inputs.ListPrivateStoreSubscriptionsContextPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.marketplace.outputs.ListPrivateStoreSubscriptionsContextResult] =
      val argsBuilder = com.pulumi.azurenative.marketplace.inputs.ListPrivateStoreSubscriptionsContextPlainArgs.builder
      com.pulumi.azurenative.marketplace.MarketplaceFunctions.listPrivateStoreSubscriptionsContextPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The Collection data structure.
   * 
   * Uses Azure REST API version 2023-01-01. In version 2.x of the Azure Native provider, it used API version 2023-01-01.
   * 
   * Other available API versions: 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native marketplace [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateStoreCollection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.marketplace.PrivateStoreCollectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.marketplace.PrivateStoreCollectionArgs.builder
    com.pulumi.azurenative.marketplace.PrivateStoreCollection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The privateStore offer data structure.
   * 
   * Uses Azure REST API version 2023-01-01. In version 2.x of the Azure Native provider, it used API version 2023-01-01.
   * 
   * Other available API versions: 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native marketplace [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateStoreCollectionOffer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.marketplace.PrivateStoreCollectionOfferArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.marketplace.PrivateStoreCollectionOfferArgs.builder
    com.pulumi.azurenative.marketplace.PrivateStoreCollectionOffer(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Solution data structure
   * 
   * Uses Azure REST API version 2023-03-01-preview.
   */
  inline def UserSolution(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.marketplace.UserSolutionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.marketplace.UserSolutionArgs.builder
    com.pulumi.azurenative.marketplace.UserSolution(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
