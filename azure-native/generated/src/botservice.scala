package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object botservice:
  /**
   * Bot resource definition
   * 
   * Uses Azure REST API version 2023-09-15-preview. In version 2.x of the Azure Native provider, it used API version 2022-09-15.
   * 
   * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Bot(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.botservice.BotArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.botservice.BotArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.botservice.Bot(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Bot channel resource definition
   * 
   * Uses Azure REST API version 2023-09-15-preview. In version 2.x of the Azure Native provider, it used API version 2022-09-15.
   * 
   * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BotConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.botservice.BotConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.botservice.BotConnectionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.botservice.BotConnection(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object BotserviceFunctions:
    /**
     * Returns a BotService specified by the parameters.
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBot(args: Endofunction[com.pulumi.azurenative.botservice.inputs.GetBotArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.botservice.outputs.GetBotResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.GetBotArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.getBot(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a BotService specified by the parameters.
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBotPlain(args: Endofunction[com.pulumi.azurenative.botservice.inputs.GetBotPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.botservice.outputs.GetBotResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.GetBotPlainArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.getBotPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Connection Setting registration for a Bot Service
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBotConnection(args: Endofunction[com.pulumi.azurenative.botservice.inputs.GetBotConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.botservice.outputs.GetBotConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.GetBotConnectionArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.getBotConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Connection Setting registration for a Bot Service
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBotConnectionPlain(args: Endofunction[com.pulumi.azurenative.botservice.inputs.GetBotConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.botservice.outputs.GetBotConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.GetBotConnectionPlainArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.getBotConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a BotService Channel registration specified by the parameters.
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getChannel(args: Endofunction[com.pulumi.azurenative.botservice.inputs.GetChannelArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.botservice.outputs.GetChannelResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.GetChannelArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.getChannel(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a BotService Channel registration specified by the parameters.
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getChannelPlain(args: Endofunction[com.pulumi.azurenative.botservice.inputs.GetChannelPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.botservice.outputs.GetChannelResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.GetChannelPlainArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.getChannelPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the Bot.
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.botservice.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.botservice.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the Bot.
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.botservice.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.botservice.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists the available Service Providers for creating Connection Settings
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listBotConnectionServiceProviders(args: Endofunction[com.pulumi.azurenative.botservice.inputs.ListBotConnectionServiceProvidersArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.botservice.outputs.ListBotConnectionServiceProvidersResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.ListBotConnectionServiceProvidersArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.listBotConnectionServiceProviders(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists the available Service Providers for creating Connection Settings
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listBotConnectionServiceProvidersPlain(args: Endofunction[com.pulumi.azurenative.botservice.inputs.ListBotConnectionServiceProvidersPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.botservice.outputs.ListBotConnectionServiceProvidersResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.ListBotConnectionServiceProvidersPlainArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.listBotConnectionServiceProvidersPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Connection Setting registration for a Bot Service
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listBotConnectionWithSecrets(args: Endofunction[com.pulumi.azurenative.botservice.inputs.ListBotConnectionWithSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.botservice.outputs.ListBotConnectionWithSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.ListBotConnectionWithSecretsArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.listBotConnectionWithSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Connection Setting registration for a Bot Service
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listBotConnectionWithSecretsPlain(args: Endofunction[com.pulumi.azurenative.botservice.inputs.ListBotConnectionWithSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.botservice.outputs.ListBotConnectionWithSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.ListBotConnectionWithSecretsPlainArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.listBotConnectionWithSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists a Channel registration for a Bot Service including secrets
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listChannelWithKeys(args: Endofunction[com.pulumi.azurenative.botservice.inputs.ListChannelWithKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.botservice.outputs.ListChannelWithKeysResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.ListChannelWithKeysArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.listChannelWithKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists a Channel registration for a Bot Service including secrets
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listChannelWithKeysPlain(args: Endofunction[com.pulumi.azurenative.botservice.inputs.ListChannelWithKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.botservice.outputs.ListChannelWithKeysResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.ListChannelWithKeysPlainArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.listChannelWithKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists the QnA Maker endpoint keys
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listQnAMakerEndpointKey(args: Endofunction[com.pulumi.azurenative.botservice.inputs.ListQnAMakerEndpointKeyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.botservice.outputs.ListQnAMakerEndpointKeyResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.ListQnAMakerEndpointKeyArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.listQnAMakerEndpointKey(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists the QnA Maker endpoint keys
     * 
     * Uses Azure REST API version 2023-09-15-preview.
     * 
     * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listQnAMakerEndpointKeyPlain(args: Endofunction[com.pulumi.azurenative.botservice.inputs.ListQnAMakerEndpointKeyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.botservice.outputs.ListQnAMakerEndpointKeyResult] =
      val argsBuilder = com.pulumi.azurenative.botservice.inputs.ListQnAMakerEndpointKeyPlainArgs.builder
      com.pulumi.azurenative.botservice.BotserviceFunctions.listQnAMakerEndpointKeyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Bot channel resource definition
   * 
   * Uses Azure REST API version 2023-09-15-preview. In version 2.x of the Azure Native provider, it used API version 2022-09-15.
   * 
   * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Channel(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.botservice.ChannelArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.botservice.ChannelArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.botservice.Channel(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2023-09-15-preview. In version 2.x of the Azure Native provider, it used API version 2022-09-15.
   * 
   * Other available API versions: 2022-09-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native botservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.botservice.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.botservice.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.botservice.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
