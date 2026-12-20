package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object healthbot:
  /**
   * Azure Health Bot resource definition
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2025-05-25, 2025-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native healthbot [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:healthbot:Bot samplebotname /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.HealthBot/healthBots/{botName}
   * ```
   */
  inline def Bot(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.healthbot.BotArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.healthbot.BotArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.healthbot.Bot(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object HealthbotFunctions:
    /**
     * Get a HealthBot.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-05-01, 2025-05-25, 2025-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native healthbot [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBot(args: Endofunction[com.pulumi.azurenative.healthbot.inputs.GetBotArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.healthbot.outputs.GetBotResult] =
      val argsBuilder = com.pulumi.azurenative.healthbot.inputs.GetBotArgs.builder
      com.pulumi.azurenative.healthbot.HealthbotFunctions.getBot(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a HealthBot.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-05-01, 2025-05-25, 2025-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native healthbot [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBotPlain(args: Endofunction[com.pulumi.azurenative.healthbot.inputs.GetBotPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.healthbot.outputs.GetBotResult] =
      val argsBuilder = com.pulumi.azurenative.healthbot.inputs.GetBotPlainArgs.builder
      com.pulumi.azurenative.healthbot.HealthbotFunctions.getBotPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List all secrets of a HealthBot.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-05-01, 2025-05-25, 2025-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native healthbot [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listBotSecrets(args: Endofunction[com.pulumi.azurenative.healthbot.inputs.ListBotSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.healthbot.outputs.ListBotSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.healthbot.inputs.ListBotSecretsArgs.builder
      com.pulumi.azurenative.healthbot.HealthbotFunctions.listBotSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List all secrets of a HealthBot.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-05-01, 2025-05-25, 2025-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native healthbot [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listBotSecretsPlain(args: Endofunction[com.pulumi.azurenative.healthbot.inputs.ListBotSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.healthbot.outputs.ListBotSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.healthbot.inputs.ListBotSecretsPlainArgs.builder
      com.pulumi.azurenative.healthbot.HealthbotFunctions.listBotSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
