package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object portal:
  /**
   * Cloud shell console
   * 
   * Uses Azure REST API version 2018-10-01. In version 2.x of the Azure Native provider, it used API version 2018-10-01.
   */
  inline def Console(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.portal.ConsoleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.portal.ConsoleArgs.builder
    com.pulumi.azurenative.portal.Console(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cloud shell console
   * 
   * Uses Azure REST API version 2018-10-01. In version 2.x of the Azure Native provider, it used API version 2018-10-01.
   */
  inline def ConsoleWithLocation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.portal.ConsoleWithLocationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.portal.ConsoleWithLocationArgs.builder
    com.pulumi.azurenative.portal.ConsoleWithLocation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The shared dashboard resource definition.
   * 
   * Uses Azure REST API version 2022-12-01-preview. In version 2.x of the Azure Native provider, it used API version 2020-09-01-preview.
   * 
   * Other available API versions: 2019-01-01-preview, 2020-09-01-preview, 2025-04-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native portal [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Dashboard(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.portal.DashboardArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.portal.DashboardArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.portal.Dashboard(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object PortalFunctions:
    /**
     * Gets the console for the user.
     * 
     * Uses Azure REST API version 2018-10-01.
     */
    inline def getConsole(args: Endofunction[com.pulumi.azurenative.portal.inputs.GetConsoleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.portal.outputs.GetConsoleResult] =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.GetConsoleArgs.builder
      com.pulumi.azurenative.portal.PortalFunctions.getConsole(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the console for the user.
     * 
     * Uses Azure REST API version 2018-10-01.
     */
    inline def getConsolePlain(args: Endofunction[com.pulumi.azurenative.portal.inputs.GetConsolePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.portal.outputs.GetConsoleResult] =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.GetConsolePlainArgs.builder
      com.pulumi.azurenative.portal.PortalFunctions.getConsolePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the console for the user.
     * 
     * Uses Azure REST API version 2018-10-01.
     */
    inline def getConsoleWithLocation(args: Endofunction[com.pulumi.azurenative.portal.inputs.GetConsoleWithLocationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.portal.outputs.GetConsoleWithLocationResult] =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.GetConsoleWithLocationArgs.builder
      com.pulumi.azurenative.portal.PortalFunctions.getConsoleWithLocation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the console for the user.
     * 
     * Uses Azure REST API version 2018-10-01.
     */
    inline def getConsoleWithLocationPlain(args: Endofunction[com.pulumi.azurenative.portal.inputs.GetConsoleWithLocationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.portal.outputs.GetConsoleWithLocationResult] =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.GetConsoleWithLocationPlainArgs.builder
      com.pulumi.azurenative.portal.PortalFunctions.getConsoleWithLocationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Dashboard.
     * 
     * Uses Azure REST API version 2022-12-01-preview.
     * 
     * Other available API versions: 2019-01-01-preview, 2020-09-01-preview, 2025-04-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native portal [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDashboard(args: Endofunction[com.pulumi.azurenative.portal.inputs.GetDashboardArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.portal.outputs.GetDashboardResult] =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.GetDashboardArgs.builder
      com.pulumi.azurenative.portal.PortalFunctions.getDashboard(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Dashboard.
     * 
     * Uses Azure REST API version 2022-12-01-preview.
     * 
     * Other available API versions: 2019-01-01-preview, 2020-09-01-preview, 2025-04-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native portal [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDashboardPlain(args: Endofunction[com.pulumi.azurenative.portal.inputs.GetDashboardPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.portal.outputs.GetDashboardResult] =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.GetDashboardPlainArgs.builder
      com.pulumi.azurenative.portal.PortalFunctions.getDashboardPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the tenant configuration.
     * 
     * Uses Azure REST API version 2022-12-01-preview.
     * 
     * Other available API versions: 2019-01-01-preview, 2020-09-01-preview, 2025-04-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native portal [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTenantConfiguration(args: Endofunction[com.pulumi.azurenative.portal.inputs.GetTenantConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.portal.outputs.GetTenantConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.GetTenantConfigurationArgs.builder
      com.pulumi.azurenative.portal.PortalFunctions.getTenantConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the tenant configuration.
     * 
     * Uses Azure REST API version 2022-12-01-preview.
     * 
     * Other available API versions: 2019-01-01-preview, 2020-09-01-preview, 2025-04-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native portal [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTenantConfigurationPlain(args: Endofunction[com.pulumi.azurenative.portal.inputs.GetTenantConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.portal.outputs.GetTenantConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.GetTenantConfigurationPlainArgs.builder
      com.pulumi.azurenative.portal.PortalFunctions.getTenantConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get current user settings for current signed in user. This operation returns settings for the user&#39;s cloud shell preferences including preferred location, storage profile, shell type, font and size settings.
     * 
     * Uses Azure REST API version 2018-10-01.
     */
    inline def getUserSettings(args: Endofunction[com.pulumi.azurenative.portal.inputs.GetUserSettingsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.portal.outputs.GetUserSettingsResult] =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.GetUserSettingsArgs.builder
      com.pulumi.azurenative.portal.PortalFunctions.getUserSettings(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get current user settings for current signed in user. This operation returns settings for the user&#39;s cloud shell preferences including preferred location, storage profile, shell type, font and size settings.
     * 
     * Uses Azure REST API version 2018-10-01.
     */
    inline def getUserSettingsPlain(args: Endofunction[com.pulumi.azurenative.portal.inputs.GetUserSettingsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.portal.outputs.GetUserSettingsResult] =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.GetUserSettingsPlainArgs.builder
      com.pulumi.azurenative.portal.PortalFunctions.getUserSettingsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get current user settings for current signed in user. This operation returns settings for the user&#39;s cloud shell preferences including preferred location, storage profile, shell type, font and size settings.
     * 
     * Uses Azure REST API version 2018-10-01.
     */
    inline def getUserSettingsWithLocation(args: Endofunction[com.pulumi.azurenative.portal.inputs.GetUserSettingsWithLocationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.portal.outputs.GetUserSettingsWithLocationResult] =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.GetUserSettingsWithLocationArgs.builder
      com.pulumi.azurenative.portal.PortalFunctions.getUserSettingsWithLocation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get current user settings for current signed in user. This operation returns settings for the user&#39;s cloud shell preferences including preferred location, storage profile, shell type, font and size settings.
     * 
     * Uses Azure REST API version 2018-10-01.
     */
    inline def getUserSettingsWithLocationPlain(args: Endofunction[com.pulumi.azurenative.portal.inputs.GetUserSettingsWithLocationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.portal.outputs.GetUserSettingsWithLocationResult] =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.GetUserSettingsWithLocationPlainArgs.builder
      com.pulumi.azurenative.portal.PortalFunctions.getUserSettingsWithLocationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets list of items that violate tenant&#39;s configuration.
     * 
     * Uses Azure REST API version 2022-12-01-preview.
     * 
     * Other available API versions: 2020-09-01-preview, 2025-04-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native portal [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listListTenantConfigurationViolation(args: Endofunction[com.pulumi.azurenative.portal.inputs.ListListTenantConfigurationViolationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.portal.outputs.ListListTenantConfigurationViolationResult] =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.ListListTenantConfigurationViolationArgs.builder
      com.pulumi.azurenative.portal.PortalFunctions.listListTenantConfigurationViolation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets list of items that violate tenant&#39;s configuration.
     * 
     * Uses Azure REST API version 2022-12-01-preview.
     * 
     * Other available API versions: 2020-09-01-preview, 2025-04-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native portal [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listListTenantConfigurationViolationPlain(args: Endofunction[com.pulumi.azurenative.portal.inputs.ListListTenantConfigurationViolationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.portal.outputs.ListListTenantConfigurationViolationResult] =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.ListListTenantConfigurationViolationPlainArgs.builder
      com.pulumi.azurenative.portal.PortalFunctions.listListTenantConfigurationViolationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The tenant configuration resource definition.
   * 
   * Uses Azure REST API version 2022-12-01-preview. In version 2.x of the Azure Native provider, it used API version 2020-09-01-preview.
   * 
   * Other available API versions: 2019-01-01-preview, 2020-09-01-preview, 2025-04-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native portal [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TenantConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.portal.TenantConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.portal.TenantConfigurationArgs.builder
    com.pulumi.azurenative.portal.TenantConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Response to get user settings
   * 
   * Uses Azure REST API version 2018-10-01. In version 2.x of the Azure Native provider, it used API version 2018-10-01.
   */
  inline def UserSettings(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.portal.UserSettingsArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.portal.UserSettingsArgs.builder
    com.pulumi.azurenative.portal.UserSettings(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Response to get user settings
   * 
   * Uses Azure REST API version 2018-10-01. In version 2.x of the Azure Native provider, it used API version 2018-10-01.
   */
  inline def UserSettingsWithLocation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.portal.UserSettingsWithLocationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.portal.UserSettingsWithLocationArgs.builder
    com.pulumi.azurenative.portal.UserSettingsWithLocation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
