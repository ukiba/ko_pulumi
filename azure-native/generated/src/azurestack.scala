package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object azurestack:
  object AzurestackFunctions:
    /**
     * Returns the specified product.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2020-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestack [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomerSubscription(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.GetCustomerSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestack.outputs.GetCustomerSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.GetCustomerSubscriptionArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.getCustomerSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the specified product.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2020-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestack [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomerSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.GetCustomerSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestack.outputs.GetCustomerSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.GetCustomerSubscriptionPlainArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.getCustomerSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the properties of a Linked Subscription resource.
     * 
     * Uses Azure REST API version 2020-06-01-preview.
     */
    inline def getLinkedSubscription(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.GetLinkedSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestack.outputs.GetLinkedSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.GetLinkedSubscriptionArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.getLinkedSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the properties of a Linked Subscription resource.
     * 
     * Uses Azure REST API version 2020-06-01-preview.
     */
    inline def getLinkedSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.GetLinkedSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestack.outputs.GetLinkedSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.GetLinkedSubscriptionPlainArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.getLinkedSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the specified product.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2020-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestack [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProduct(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.GetProductArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestack.outputs.GetProductResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.GetProductArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.getProduct(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the specified product.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2020-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestack [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProductPlain(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.GetProductPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestack.outputs.GetProductResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.GetProductPlainArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.getProductPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a list of products.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2020-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestack [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProducts(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.GetProductsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestack.outputs.GetProductsResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.GetProductsArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.getProducts(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a list of products.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2020-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestack [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProductsPlain(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.GetProductsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestack.outputs.GetProductsResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.GetProductsPlainArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.getProductsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the properties of an Azure Stack registration.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2020-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestack [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRegistration(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.GetRegistrationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestack.outputs.GetRegistrationResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.GetRegistrationArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.getRegistration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the properties of an Azure Stack registration.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2020-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestack [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRegistrationPlain(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.GetRegistrationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestack.outputs.GetRegistrationResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.GetRegistrationPlainArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.getRegistrationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns Azure Stack Activation Key.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2020-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestack [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRegistrationActivationKey(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.GetRegistrationActivationKeyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestack.outputs.GetRegistrationActivationKeyResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.GetRegistrationActivationKeyArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.getRegistrationActivationKey(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns Azure Stack Activation Key.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2020-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestack [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRegistrationActivationKeyPlain(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.GetRegistrationActivationKeyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestack.outputs.GetRegistrationActivationKeyResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.GetRegistrationActivationKeyPlainArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.getRegistrationActivationKeyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the extended properties of a product.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2020-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestack [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listProductDetails(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.ListProductDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestack.outputs.ListProductDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.ListProductDetailsArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.listProductDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the extended properties of a product.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2020-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestack [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listProductDetailsPlain(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.ListProductDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestack.outputs.ListProductDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.ListProductDetailsPlainArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.listProductDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a list of products.
     * 
     * Uses Azure REST API version 2022-06-01.
     */
    inline def listProducts(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.ListProductsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestack.outputs.ListProductsResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.ListProductsArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.listProducts(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a list of products.
     * 
     * Uses Azure REST API version 2022-06-01.
     */
    inline def listProductsPlain(args: Endofunction[com.pulumi.azurenative.azurestack.inputs.ListProductsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestack.outputs.ListProductsResult] =
      val argsBuilder = com.pulumi.azurenative.azurestack.inputs.ListProductsPlainArgs.builder
      com.pulumi.azurenative.azurestack.AzurestackFunctions.listProductsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Customer subscription.
   * 
   * Uses Azure REST API version 2022-06-01. In version 2.x of the Azure Native provider, it used API version 2022-06-01.
   * 
   * Other available API versions: 2020-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestack [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CustomerSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestack.CustomerSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestack.CustomerSubscriptionArgs.builder
    com.pulumi.azurenative.azurestack.CustomerSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Linked Subscription information.
   * 
   * Uses Azure REST API version 2020-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2020-06-01-preview.
   */
  inline def LinkedSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestack.LinkedSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestack.LinkedSubscriptionArgs.builder
    com.pulumi.azurenative.azurestack.LinkedSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Registration information.
   * 
   * Uses Azure REST API version 2022-06-01. In version 2.x of the Azure Native provider, it used API version 2022-06-01.
   * 
   * Other available API versions: 2020-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestack [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Registration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestack.RegistrationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestack.RegistrationArgs.builder
    com.pulumi.azurenative.azurestack.Registration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
