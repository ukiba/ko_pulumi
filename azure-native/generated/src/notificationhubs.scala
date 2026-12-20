package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object notificationhubs:
  /**
   * Notification Hubs Namespace Resource.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-01-preview.
   * 
   * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Namespace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.notificationhubs.NamespaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.notificationhubs.NamespaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.notificationhubs.Namespace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Response for POST requests that return single SharedAccessAuthorizationRule.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-01-preview.
   * 
   * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NamespaceAuthorizationRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.notificationhubs.NamespaceAuthorizationRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.notificationhubs.NamespaceAuthorizationRuleArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.notificationhubs.NamespaceAuthorizationRule(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Notification Hub Resource.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-01-preview.
   * 
   * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NotificationHub(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.notificationhubs.NotificationHubArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.notificationhubs.NotificationHubArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.notificationhubs.NotificationHub(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Response for POST requests that return single SharedAccessAuthorizationRule.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-01-preview.
   * 
   * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NotificationHubAuthorizationRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.notificationhubs.NotificationHubAuthorizationRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.notificationhubs.NotificationHubAuthorizationRuleArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.notificationhubs.NotificationHubAuthorizationRule(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object NotificationhubsFunctions:
    /**
     * Returns the given namespace.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespace(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GetNamespaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.notificationhubs.outputs.GetNamespaceResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GetNamespaceArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.getNamespace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the given namespace.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespacePlain(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GetNamespacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.notificationhubs.outputs.GetNamespaceResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GetNamespacePlainArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.getNamespacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an authorization rule for a namespace by name.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceAuthorizationRule(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GetNamespaceAuthorizationRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.notificationhubs.outputs.GetNamespaceAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GetNamespaceAuthorizationRuleArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.getNamespaceAuthorizationRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an authorization rule for a namespace by name.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceAuthorizationRulePlain(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GetNamespaceAuthorizationRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.notificationhubs.outputs.GetNamespaceAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GetNamespaceAuthorizationRulePlainArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.getNamespaceAuthorizationRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists the PNS credentials associated with a namespace.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespacePnsCredentials(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GetNamespacePnsCredentialsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.notificationhubs.outputs.GetNamespacePnsCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GetNamespacePnsCredentialsArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.getNamespacePnsCredentials(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists the PNS credentials associated with a namespace.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespacePnsCredentialsPlain(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GetNamespacePnsCredentialsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.notificationhubs.outputs.GetNamespacePnsCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GetNamespacePnsCredentialsPlainArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.getNamespacePnsCredentialsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the notification hub.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNotificationHub(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GetNotificationHubArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.notificationhubs.outputs.GetNotificationHubResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GetNotificationHubArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.getNotificationHub(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the notification hub.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNotificationHubPlain(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GetNotificationHubPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.notificationhubs.outputs.GetNotificationHubResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GetNotificationHubPlainArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.getNotificationHubPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an authorization rule for a NotificationHub by name.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNotificationHubAuthorizationRule(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GetNotificationHubAuthorizationRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.notificationhubs.outputs.GetNotificationHubAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GetNotificationHubAuthorizationRuleArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.getNotificationHubAuthorizationRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an authorization rule for a NotificationHub by name.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNotificationHubAuthorizationRulePlain(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GetNotificationHubAuthorizationRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.notificationhubs.outputs.GetNotificationHubAuthorizationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GetNotificationHubAuthorizationRulePlainArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.getNotificationHubAuthorizationRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists the PNS Credentials associated with a notification hub.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNotificationHubPnsCredentials(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GetNotificationHubPnsCredentialsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.notificationhubs.outputs.GetNotificationHubPnsCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GetNotificationHubPnsCredentialsArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.getNotificationHubPnsCredentials(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists the PNS Credentials associated with a notification hub.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNotificationHubPnsCredentialsPlain(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GetNotificationHubPnsCredentialsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.notificationhubs.outputs.GetNotificationHubPnsCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GetNotificationHubPnsCredentialsPlainArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.getNotificationHubPnsCredentialsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a Private Endpoint Connection with a given name.
     * This is a public API that can be called directly by Notification Hubs users.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.notificationhubs.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a Private Endpoint Connection with a given name.
     * This is a public API that can be called directly by Notification Hubs users.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.notificationhubs.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Primary and Secondary ConnectionStrings to the namespace.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNamespaceKeys(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.ListNamespaceKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.notificationhubs.outputs.ListNamespaceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.ListNamespaceKeysArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.listNamespaceKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Primary and Secondary ConnectionStrings to the namespace.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNamespaceKeysPlain(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.ListNamespaceKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.notificationhubs.outputs.ListNamespaceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.ListNamespaceKeysPlainArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.listNamespaceKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Primary and Secondary ConnectionStrings to the NotificationHub
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNotificationHubKeys(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.ListNotificationHubKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.notificationhubs.outputs.ListNotificationHubKeysResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.ListNotificationHubKeysArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.listNotificationHubKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Primary and Secondary ConnectionStrings to the NotificationHub
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNotificationHubKeysPlain(args: Endofunction[com.pulumi.azurenative.notificationhubs.inputs.ListNotificationHubKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.notificationhubs.outputs.ListNotificationHubKeysResult] =
      val argsBuilder = com.pulumi.azurenative.notificationhubs.inputs.ListNotificationHubKeysPlainArgs.builder
      com.pulumi.azurenative.notificationhubs.NotificationhubsFunctions.listNotificationHubKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Represents a Private Endpoint Connection ARM resource - a sub-resource of Notification Hubs namespace.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-01-preview.
   * 
   * Other available API versions: 2023-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native notificationhubs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.notificationhubs.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.notificationhubs.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.notificationhubs.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
