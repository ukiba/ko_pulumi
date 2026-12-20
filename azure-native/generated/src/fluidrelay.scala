package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object fluidrelay:
  /**
   * The private endpoint connection resource.
   * 
   * Uses Azure REST API version 2025-06-20-preview.
   */
  inline def FluidRelayPrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.fluidrelay.FluidRelayPrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.fluidrelay.FluidRelayPrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.fluidrelay.FluidRelayPrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A FluidRelay Server.
   * 
   * Uses Azure REST API version 2022-06-01. In version 2.x of the Azure Native provider, it used API version 2022-06-01.
   * 
   * Other available API versions: 2025-06-20-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fluidrelay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FluidRelayServer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.fluidrelay.FluidRelayServerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.fluidrelay.FluidRelayServerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.fluidrelay.FluidRelayServer(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object FluidrelayFunctions:
    /**
     * The private endpoint connection resource.
     * 
     * Uses Azure REST API version 2025-06-20-preview.
     */
    inline def getFluidRelayPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.fluidrelay.inputs.GetFluidRelayPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.fluidrelay.outputs.GetFluidRelayPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.fluidrelay.inputs.GetFluidRelayPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.fluidrelay.FluidrelayFunctions.getFluidRelayPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The private endpoint connection resource.
     * 
     * Uses Azure REST API version 2025-06-20-preview.
     */
    inline def getFluidRelayPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.fluidrelay.inputs.GetFluidRelayPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.fluidrelay.outputs.GetFluidRelayPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.fluidrelay.inputs.GetFluidRelayPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.fluidrelay.FluidrelayFunctions.getFluidRelayPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * A FluidRelay Server.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2025-06-20-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fluidrelay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFluidRelayServer(args: Endofunction[com.pulumi.azurenative.fluidrelay.inputs.GetFluidRelayServerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.fluidrelay.outputs.GetFluidRelayServerResult] =
      val argsBuilder = com.pulumi.azurenative.fluidrelay.inputs.GetFluidRelayServerArgs.builder
      com.pulumi.azurenative.fluidrelay.FluidrelayFunctions.getFluidRelayServer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * A FluidRelay Server.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2025-06-20-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fluidrelay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFluidRelayServerPlain(args: Endofunction[com.pulumi.azurenative.fluidrelay.inputs.GetFluidRelayServerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.fluidrelay.outputs.GetFluidRelayServerResult] =
      val argsBuilder = com.pulumi.azurenative.fluidrelay.inputs.GetFluidRelayServerPlainArgs.builder
      com.pulumi.azurenative.fluidrelay.FluidrelayFunctions.getFluidRelayServerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The set of available keys for this server.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2025-06-20-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fluidrelay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listFluidRelayServerKeys(args: Endofunction[com.pulumi.azurenative.fluidrelay.inputs.ListFluidRelayServerKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.fluidrelay.outputs.ListFluidRelayServerKeysResult] =
      val argsBuilder = com.pulumi.azurenative.fluidrelay.inputs.ListFluidRelayServerKeysArgs.builder
      com.pulumi.azurenative.fluidrelay.FluidrelayFunctions.listFluidRelayServerKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The set of available keys for this server.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2025-06-20-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fluidrelay [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listFluidRelayServerKeysPlain(args: Endofunction[com.pulumi.azurenative.fluidrelay.inputs.ListFluidRelayServerKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.fluidrelay.outputs.ListFluidRelayServerKeysResult] =
      val argsBuilder = com.pulumi.azurenative.fluidrelay.inputs.ListFluidRelayServerKeysPlainArgs.builder
      com.pulumi.azurenative.fluidrelay.FluidrelayFunctions.listFluidRelayServerKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
