package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object purview:
  /**
   * Account resource
   * 
   * Uses Azure REST API version 2024-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-12-01.
   * 
   * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Account(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.purview.AccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.purview.AccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.purview.Account(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The configuration of the event streaming service resource attached to the Purview account for kafka notifications.
   * 
   * Uses Azure REST API version 2024-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-12-01.
   * 
   * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def KafkaConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.purview.KafkaConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.purview.KafkaConfigurationArgs.builder
    com.pulumi.azurenative.purview.KafkaConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A private endpoint connection class.
   * 
   * Uses Azure REST API version 2024-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-12-01.
   * 
   * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.purview.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.purview.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.purview.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object PurviewFunctions:
    /**
     * Get an account
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccount(args: Endofunction[com.pulumi.azurenative.purview.inputs.GetAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.purview.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.GetAccountArgs.builder
      com.pulumi.azurenative.purview.PurviewFunctions.getAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an account
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccountPlain(args: Endofunction[com.pulumi.azurenative.purview.inputs.GetAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.purview.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.GetAccountPlainArgs.builder
      com.pulumi.azurenative.purview.PurviewFunctions.getAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the kafka configuration for the account
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKafkaConfiguration(args: Endofunction[com.pulumi.azurenative.purview.inputs.GetKafkaConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.purview.outputs.GetKafkaConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.GetKafkaConfigurationArgs.builder
      com.pulumi.azurenative.purview.PurviewFunctions.getKafkaConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the kafka configuration for the account
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKafkaConfigurationPlain(args: Endofunction[com.pulumi.azurenative.purview.inputs.GetKafkaConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.purview.outputs.GetKafkaConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.GetKafkaConfigurationPlainArgs.builder
      com.pulumi.azurenative.purview.PurviewFunctions.getKafkaConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a private endpoint connection
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.purview.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.purview.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.purview.PurviewFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a private endpoint connection
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.purview.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.purview.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.purview.PurviewFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List the authorization keys associated with this account.
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccountKeys(args: Endofunction[com.pulumi.azurenative.purview.inputs.ListAccountKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.purview.outputs.ListAccountKeysResult] =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.ListAccountKeysArgs.builder
      com.pulumi.azurenative.purview.PurviewFunctions.listAccountKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List the authorization keys associated with this account.
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccountKeysPlain(args: Endofunction[com.pulumi.azurenative.purview.inputs.ListAccountKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.purview.outputs.ListAccountKeysResult] =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.ListAccountKeysPlainArgs.builder
      com.pulumi.azurenative.purview.PurviewFunctions.listAccountKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets details from a list of feature names.
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listFeatureAccount(args: Endofunction[com.pulumi.azurenative.purview.inputs.ListFeatureAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.purview.outputs.ListFeatureAccountResult] =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.ListFeatureAccountArgs.builder
      com.pulumi.azurenative.purview.PurviewFunctions.listFeatureAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details from a list of feature names.
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listFeatureAccountPlain(args: Endofunction[com.pulumi.azurenative.purview.inputs.ListFeatureAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.purview.outputs.ListFeatureAccountResult] =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.ListFeatureAccountPlainArgs.builder
      com.pulumi.azurenative.purview.PurviewFunctions.listFeatureAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets details from a list of feature names.
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listFeatureSubscription(args: Endofunction[com.pulumi.azurenative.purview.inputs.ListFeatureSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.purview.outputs.ListFeatureSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.ListFeatureSubscriptionArgs.builder
      com.pulumi.azurenative.purview.PurviewFunctions.listFeatureSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details from a list of feature names.
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2021-12-01, 2023-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native purview [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listFeatureSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.purview.inputs.ListFeatureSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.purview.outputs.ListFeatureSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.ListFeatureSubscriptionPlainArgs.builder
      com.pulumi.azurenative.purview.PurviewFunctions.listFeatureSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
