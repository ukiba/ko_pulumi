package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object edgeorder:
  /**
   * Address Resource.
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01-preview.
   * 
   * Other available API versions: 2022-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edgeorder [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Address(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edgeorder.AddressArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.edgeorder.AddressArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.edgeorder.Address(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object EdgeorderFunctions:
    /**
     * Get information about the specified address.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edgeorder [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAddress(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.GetAddressArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edgeorder.outputs.GetAddressResult] =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.GetAddressArgs.builder
      com.pulumi.azurenative.edgeorder.EdgeorderFunctions.getAddress(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about the specified address.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edgeorder [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAddressPlain(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.GetAddressPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edgeorder.outputs.GetAddressResult] =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.GetAddressPlainArgs.builder
      com.pulumi.azurenative.edgeorder.EdgeorderFunctions.getAddressPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an order item.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edgeorder [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrderItem(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.GetOrderItemArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edgeorder.outputs.GetOrderItemResult] =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.GetOrderItemArgs.builder
      com.pulumi.azurenative.edgeorder.EdgeorderFunctions.getOrderItem(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an order item.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edgeorder [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrderItemPlain(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.GetOrderItemPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edgeorder.outputs.GetOrderItemResult] =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.GetOrderItemPlainArgs.builder
      com.pulumi.azurenative.edgeorder.EdgeorderFunctions.getOrderItemPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List product families for the given subscription.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edgeorder [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listProductsAndConfigurationProductFamilies(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationProductFamiliesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edgeorder.outputs.ListProductsAndConfigurationProductFamiliesResult] =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationProductFamiliesArgs.builder
      com.pulumi.azurenative.edgeorder.EdgeorderFunctions.listProductsAndConfigurationProductFamilies(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List product families for the given subscription.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edgeorder [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listProductsAndConfigurationProductFamiliesPlain(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationProductFamiliesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edgeorder.outputs.ListProductsAndConfigurationProductFamiliesResult] =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationProductFamiliesPlainArgs.builder
      com.pulumi.azurenative.edgeorder.EdgeorderFunctions.listProductsAndConfigurationProductFamiliesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List configurations for the given product family, product line and product for the given subscription.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edgeorder [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listProductsAndConfigurations(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edgeorder.outputs.ListProductsAndConfigurationsResult] =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationsArgs.builder
      com.pulumi.azurenative.edgeorder.EdgeorderFunctions.listProductsAndConfigurations(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List configurations for the given product family, product line and product for the given subscription.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edgeorder [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listProductsAndConfigurationsPlain(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edgeorder.outputs.ListProductsAndConfigurationsResult] =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationsPlainArgs.builder
      com.pulumi.azurenative.edgeorder.EdgeorderFunctions.listProductsAndConfigurationsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Represents order item resource.
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01-preview.
   * 
   * Other available API versions: 2022-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edgeorder [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def OrderItem(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edgeorder.OrderItemArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.edgeorder.OrderItemArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.edgeorder.OrderItem(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
