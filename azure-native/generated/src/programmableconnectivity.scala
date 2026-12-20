package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object programmableconnectivity:
  /**
   * A Programmable Connectivity Gateway resource.
   * 
   * Uses Azure REST API version 2024-01-15-preview. In version 2.x of the Azure Native provider, it used API version 2024-01-15-preview.
   * 
   * Other available API versions: 2025-03-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native programmableconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Gateway(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.programmableconnectivity.GatewayArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.programmableconnectivity.GatewayArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.programmableconnectivity.Gateway(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Programmable Connectivity Operator API Connection resource
   * 
   * Uses Azure REST API version 2024-01-15-preview. In version 2.x of the Azure Native provider, it used API version 2024-01-15-preview.
   * 
   * Other available API versions: 2025-03-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native programmableconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def OperatorApiConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.programmableconnectivity.OperatorApiConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.programmableconnectivity.OperatorApiConnectionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.programmableconnectivity.OperatorApiConnection(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ProgrammableconnectivityFunctions:
    /**
     * Get a Gateway resource by name.
     * 
     * Uses Azure REST API version 2024-01-15-preview.
     * 
     * Other available API versions: 2025-03-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native programmableconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGateway(args: Endofunction[com.pulumi.azurenative.programmableconnectivity.inputs.GetGatewayArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.programmableconnectivity.outputs.GetGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.programmableconnectivity.inputs.GetGatewayArgs.builder
      com.pulumi.azurenative.programmableconnectivity.ProgrammableconnectivityFunctions.getGateway(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Gateway resource by name.
     * 
     * Uses Azure REST API version 2024-01-15-preview.
     * 
     * Other available API versions: 2025-03-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native programmableconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGatewayPlain(args: Endofunction[com.pulumi.azurenative.programmableconnectivity.inputs.GetGatewayPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.programmableconnectivity.outputs.GetGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.programmableconnectivity.inputs.GetGatewayPlainArgs.builder
      com.pulumi.azurenative.programmableconnectivity.ProgrammableconnectivityFunctions.getGatewayPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an Operator API Connection.
     * 
     * Uses Azure REST API version 2024-01-15-preview.
     * 
     * Other available API versions: 2025-03-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native programmableconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOperatorApiConnection(args: Endofunction[com.pulumi.azurenative.programmableconnectivity.inputs.GetOperatorApiConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.programmableconnectivity.outputs.GetOperatorApiConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.programmableconnectivity.inputs.GetOperatorApiConnectionArgs.builder
      com.pulumi.azurenative.programmableconnectivity.ProgrammableconnectivityFunctions.getOperatorApiConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an Operator API Connection.
     * 
     * Uses Azure REST API version 2024-01-15-preview.
     * 
     * Other available API versions: 2025-03-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native programmableconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOperatorApiConnectionPlain(args: Endofunction[com.pulumi.azurenative.programmableconnectivity.inputs.GetOperatorApiConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.programmableconnectivity.outputs.GetOperatorApiConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.programmableconnectivity.inputs.GetOperatorApiConnectionPlainArgs.builder
      com.pulumi.azurenative.programmableconnectivity.ProgrammableconnectivityFunctions.getOperatorApiConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
