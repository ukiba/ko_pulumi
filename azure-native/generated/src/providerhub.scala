package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object providerhub:
  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-09-01.
   */
  inline def AuthorizedApplication(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.providerhub.AuthorizedApplicationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.providerhub.AuthorizedApplicationArgs.builder
    com.pulumi.azurenative.providerhub.AuthorizedApplication(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-09-01.
   */
  inline def CustomRollout(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.providerhub.CustomRolloutArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.providerhub.CustomRolloutArgs.builder
    com.pulumi.azurenative.providerhub.CustomRollout(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2021-09-01-preview.
   * 
   * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DefaultRollout(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.providerhub.DefaultRolloutArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.providerhub.DefaultRolloutArgs.builder
    com.pulumi.azurenative.providerhub.DefaultRollout(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2021-09-01-preview.
   * 
   * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NotificationRegistration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.providerhub.NotificationRegistrationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.providerhub.NotificationRegistrationArgs.builder
    com.pulumi.azurenative.providerhub.NotificationRegistration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2021-09-01-preview.
   * 
   * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def OperationByProviderRegistration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.providerhub.OperationByProviderRegistrationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.providerhub.OperationByProviderRegistrationArgs.builder
    com.pulumi.azurenative.providerhub.OperationByProviderRegistration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete tracked resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-09-01.
   */
  inline def ProviderMonitorSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.providerhub.ProviderMonitorSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.providerhub.ProviderMonitorSettingArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.providerhub.ProviderMonitorSetting(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2021-09-01-preview.
   * 
   * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ProviderRegistration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.providerhub.ProviderRegistrationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.providerhub.ProviderRegistrationArgs.builder
    com.pulumi.azurenative.providerhub.ProviderRegistration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ProviderhubFunctions:
    /**
     * Gets the authorized application details.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getAuthorizedApplication(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetAuthorizedApplicationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.providerhub.outputs.GetAuthorizedApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetAuthorizedApplicationArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getAuthorizedApplication(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the authorized application details.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getAuthorizedApplicationPlain(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetAuthorizedApplicationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.providerhub.outputs.GetAuthorizedApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetAuthorizedApplicationPlainArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getAuthorizedApplicationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the custom rollout details.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getCustomRollout(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetCustomRolloutArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.providerhub.outputs.GetCustomRolloutResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetCustomRolloutArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getCustomRollout(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the custom rollout details.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getCustomRolloutPlain(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetCustomRolloutPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.providerhub.outputs.GetCustomRolloutResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetCustomRolloutPlainArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getCustomRolloutPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the default rollout details.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDefaultRollout(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetDefaultRolloutArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.providerhub.outputs.GetDefaultRolloutResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetDefaultRolloutArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getDefaultRollout(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the default rollout details.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDefaultRolloutPlain(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetDefaultRolloutPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.providerhub.outputs.GetDefaultRolloutResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetDefaultRolloutPlainArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getDefaultRolloutPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the notification registration details.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNotificationRegistration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetNotificationRegistrationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.providerhub.outputs.GetNotificationRegistrationResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetNotificationRegistrationArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getNotificationRegistration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the notification registration details.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNotificationRegistrationPlain(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetNotificationRegistrationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.providerhub.outputs.GetNotificationRegistrationResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetNotificationRegistrationPlainArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getNotificationRegistrationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the provider monitor setting details.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getProviderMonitorSetting(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetProviderMonitorSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.providerhub.outputs.GetProviderMonitorSettingResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetProviderMonitorSettingArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getProviderMonitorSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the provider monitor setting details.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getProviderMonitorSettingPlain(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetProviderMonitorSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.providerhub.outputs.GetProviderMonitorSettingResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetProviderMonitorSettingPlainArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getProviderMonitorSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the provider registration details.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProviderRegistration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetProviderRegistrationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.providerhub.outputs.GetProviderRegistrationResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetProviderRegistrationArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getProviderRegistration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the provider registration details.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProviderRegistrationPlain(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetProviderRegistrationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.providerhub.outputs.GetProviderRegistrationResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetProviderRegistrationPlainArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getProviderRegistrationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a resource type details in the given subscription and provider.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getResourceTypeRegistration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetResourceTypeRegistrationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.providerhub.outputs.GetResourceTypeRegistrationResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetResourceTypeRegistrationArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getResourceTypeRegistration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a resource type details in the given subscription and provider.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getResourceTypeRegistrationPlain(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetResourceTypeRegistrationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.providerhub.outputs.GetResourceTypeRegistrationResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetResourceTypeRegistrationPlainArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getResourceTypeRegistrationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the sku details for the given resource type and sku name.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSkus(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetSkusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.providerhub.outputs.GetSkusResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetSkusArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getSkus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the sku details for the given resource type and sku name.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSkusPlain(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetSkusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.providerhub.outputs.GetSkusResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetSkusPlainArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getSkusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the sku details for the given resource type and sku name.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSkusNestedResourceTypeFirst(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetSkusNestedResourceTypeFirstArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.providerhub.outputs.GetSkusNestedResourceTypeFirstResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetSkusNestedResourceTypeFirstArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getSkusNestedResourceTypeFirst(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the sku details for the given resource type and sku name.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSkusNestedResourceTypeFirstPlain(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetSkusNestedResourceTypeFirstPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.providerhub.outputs.GetSkusNestedResourceTypeFirstResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetSkusNestedResourceTypeFirstPlainArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getSkusNestedResourceTypeFirstPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the sku details for the given resource type and sku name.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSkusNestedResourceTypeSecond(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetSkusNestedResourceTypeSecondArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.providerhub.outputs.GetSkusNestedResourceTypeSecondResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetSkusNestedResourceTypeSecondArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getSkusNestedResourceTypeSecond(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the sku details for the given resource type and sku name.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSkusNestedResourceTypeSecondPlain(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetSkusNestedResourceTypeSecondPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.providerhub.outputs.GetSkusNestedResourceTypeSecondResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetSkusNestedResourceTypeSecondPlainArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getSkusNestedResourceTypeSecondPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the sku details for the given resource type and sku name.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSkusNestedResourceTypeThird(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetSkusNestedResourceTypeThirdArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.providerhub.outputs.GetSkusNestedResourceTypeThirdResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetSkusNestedResourceTypeThirdArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getSkusNestedResourceTypeThird(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the sku details for the given resource type and sku name.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSkusNestedResourceTypeThirdPlain(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.GetSkusNestedResourceTypeThirdPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.providerhub.outputs.GetSkusNestedResourceTypeThirdResult] =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.GetSkusNestedResourceTypeThirdPlainArgs.builder
      com.pulumi.azurenative.providerhub.ProviderhubFunctions.getSkusNestedResourceTypeThirdPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2021-09-01-preview.
   * 
   * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ResourceTypeRegistration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.providerhub.ResourceTypeRegistrationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.providerhub.ResourceTypeRegistrationArgs.builder
    com.pulumi.azurenative.providerhub.ResourceTypeRegistration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2021-09-01-preview.
   * 
   * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Skus(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.providerhub.SkusArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.providerhub.SkusArgs.builder
    com.pulumi.azurenative.providerhub.Skus(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2021-09-01-preview.
   * 
   * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SkusNestedResourceTypeFirst(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.providerhub.SkusNestedResourceTypeFirstArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.providerhub.SkusNestedResourceTypeFirstArgs.builder
    com.pulumi.azurenative.providerhub.SkusNestedResourceTypeFirst(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2021-09-01-preview.
   * 
   * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SkusNestedResourceTypeSecond(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.providerhub.SkusNestedResourceTypeSecondArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.providerhub.SkusNestedResourceTypeSecondArgs.builder
    com.pulumi.azurenative.providerhub.SkusNestedResourceTypeSecond(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2021-09-01-preview.
   * 
   * Other available API versions: 2021-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native providerhub [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SkusNestedResourceTypeThird(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.providerhub.SkusNestedResourceTypeThirdArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.providerhub.SkusNestedResourceTypeThirdArgs.builder
    com.pulumi.azurenative.providerhub.SkusNestedResourceTypeThird(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
