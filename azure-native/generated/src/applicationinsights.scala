package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object applicationinsights:
  /**
   * Properties that define an Analytics item that is associated to an Application Insights component.
   * 
   * Uses Azure REST API version 2015-05-01.
   */
  inline def AnalyticsItem(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.applicationinsights.AnalyticsItemArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.applicationinsights.AnalyticsItemArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.applicationinsights.AnalyticsItem(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ApplicationinsightsFunctions:
    /**
     * Gets a specific Analytics Items defined within an Application Insights component.
     * 
     * Uses Azure REST API version 2015-05-01.
     */
    inline def getAnalyticsItem(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetAnalyticsItemArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applicationinsights.outputs.GetAnalyticsItemResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetAnalyticsItemArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getAnalyticsItem(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a specific Analytics Items defined within an Application Insights component.
     * 
     * Uses Azure REST API version 2015-05-01.
     */
    inline def getAnalyticsItemPlain(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetAnalyticsItemPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applicationinsights.outputs.GetAnalyticsItemResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetAnalyticsItemPlainArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getAnalyticsItemPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns an Application Insights component.
     * 
     * Uses Azure REST API version 2020-02-02.
     * 
     * Other available API versions: 2015-05-01, 2018-05-01-preview, 2020-02-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getComponent(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetComponentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applicationinsights.outputs.GetComponentResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetComponentArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getComponent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns an Application Insights component.
     * 
     * Uses Azure REST API version 2020-02-02.
     * 
     * Other available API versions: 2015-05-01, 2018-05-01-preview, 2020-02-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getComponentPlain(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetComponentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applicationinsights.outputs.GetComponentResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetComponentPlainArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getComponentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns current billing features for an Application Insights component.
     * 
     * Uses Azure REST API version 2015-05-01.
     */
    inline def getComponentCurrentBillingFeature(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetComponentCurrentBillingFeatureArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applicationinsights.outputs.GetComponentCurrentBillingFeatureResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetComponentCurrentBillingFeatureArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getComponentCurrentBillingFeature(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns current billing features for an Application Insights component.
     * 
     * Uses Azure REST API version 2015-05-01.
     */
    inline def getComponentCurrentBillingFeaturePlain(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetComponentCurrentBillingFeaturePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applicationinsights.outputs.GetComponentCurrentBillingFeatureResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetComponentCurrentBillingFeaturePlainArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getComponentCurrentBillingFeaturePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the current linked storage settings for an Application Insights component.
     * 
     * Uses Azure REST API version 2020-03-01-preview.
     */
    inline def getComponentLinkedStorageAccount(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetComponentLinkedStorageAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applicationinsights.outputs.GetComponentLinkedStorageAccountResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetComponentLinkedStorageAccountArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getComponentLinkedStorageAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the current linked storage settings for an Application Insights component.
     * 
     * Uses Azure REST API version 2020-03-01-preview.
     */
    inline def getComponentLinkedStorageAccountPlain(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetComponentLinkedStorageAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applicationinsights.outputs.GetComponentLinkedStorageAccountResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetComponentLinkedStorageAccountPlainArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getComponentLinkedStorageAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Continuous Export configuration for this export id.
     * 
     * Uses Azure REST API version 2015-05-01.
     */
    inline def getExportConfiguration(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetExportConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applicationinsights.outputs.GetExportConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetExportConfigurationArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getExportConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Continuous Export configuration for this export id.
     * 
     * Uses Azure REST API version 2015-05-01.
     */
    inline def getExportConfigurationPlain(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetExportConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applicationinsights.outputs.GetExportConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetExportConfigurationPlainArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getExportConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a single favorite by its FavoriteId, defined within an Application Insights component.
     * 
     * Uses Azure REST API version 2015-05-01.
     */
    inline def getFavorite(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetFavoriteArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applicationinsights.outputs.GetFavoriteResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetFavoriteArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getFavorite(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a single favorite by its FavoriteId, defined within an Application Insights component.
     * 
     * Uses Azure REST API version 2015-05-01.
     */
    inline def getFavoritePlain(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetFavoritePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applicationinsights.outputs.GetFavoriteResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetFavoritePlainArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getFavoritePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * **Gets an access token for live metrics stream data.**
     * 
     * Uses Azure REST API version 2021-10-14.
     * 
     * Other available API versions: 2020-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLiveToken(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetLiveTokenArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applicationinsights.outputs.GetLiveTokenResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetLiveTokenArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getLiveToken(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * **Gets an access token for live metrics stream data.**
     * 
     * Uses Azure REST API version 2021-10-14.
     * 
     * Other available API versions: 2020-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLiveTokenPlain(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetLiveTokenPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applicationinsights.outputs.GetLiveTokenResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetLiveTokenPlainArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getLiveTokenPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a single private workbook by its resourceName.
     * 
     * Uses Azure REST API version 2021-03-08.
     * 
     * Other available API versions: 2015-05-01, 2020-10-20. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMyWorkbook(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetMyWorkbookArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applicationinsights.outputs.GetMyWorkbookResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetMyWorkbookArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getMyWorkbook(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a single private workbook by its resourceName.
     * 
     * Uses Azure REST API version 2021-03-08.
     * 
     * Other available API versions: 2015-05-01, 2020-10-20. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMyWorkbookPlain(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetMyWorkbookPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applicationinsights.outputs.GetMyWorkbookResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetMyWorkbookPlainArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getMyWorkbookPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the ProactiveDetection configuration for this configuration id.
     * 
     * Uses Azure REST API version 2018-05-01-preview.
     * 
     * Other available API versions: 2015-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProactiveDetectionConfiguration(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetProactiveDetectionConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applicationinsights.outputs.GetProactiveDetectionConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetProactiveDetectionConfigurationArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getProactiveDetectionConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the ProactiveDetection configuration for this configuration id.
     * 
     * Uses Azure REST API version 2018-05-01-preview.
     * 
     * Other available API versions: 2015-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProactiveDetectionConfigurationPlain(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetProactiveDetectionConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applicationinsights.outputs.GetProactiveDetectionConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetProactiveDetectionConfigurationPlainArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getProactiveDetectionConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a file test result for the matching test
     * 
     * Uses Azure REST API version 2020-02-10-preview.
     */
    inline def getTestResultFile(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetTestResultFileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applicationinsights.outputs.GetTestResultFileResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetTestResultFileArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getTestResultFile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a file test result for the matching test
     * 
     * Uses Azure REST API version 2020-02-10-preview.
     */
    inline def getTestResultFilePlain(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetTestResultFilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applicationinsights.outputs.GetTestResultFileResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetTestResultFilePlainArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getTestResultFilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific Application Insights web test definition.
     * 
     * Uses Azure REST API version 2022-06-15.
     * 
     * Other available API versions: 2015-05-01, 2018-05-01-preview, 2020-10-05-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWebTest(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetWebTestArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applicationinsights.outputs.GetWebTestResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetWebTestArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getWebTest(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific Application Insights web test definition.
     * 
     * Uses Azure REST API version 2022-06-15.
     * 
     * Other available API versions: 2015-05-01, 2018-05-01-preview, 2020-10-05-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWebTestPlain(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetWebTestPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applicationinsights.outputs.GetWebTestResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetWebTestPlainArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getWebTestPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a single workbook by its resourceName.
     * 
     * Uses Azure REST API version 2023-06-01.
     * 
     * Other available API versions: 2015-05-01, 2018-06-17-preview, 2020-10-20, 2021-03-08, 2021-08-01, 2022-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkbook(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetWorkbookArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applicationinsights.outputs.GetWorkbookResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetWorkbookArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getWorkbook(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a single workbook by its resourceName.
     * 
     * Uses Azure REST API version 2023-06-01.
     * 
     * Other available API versions: 2015-05-01, 2018-06-17-preview, 2020-10-20, 2021-03-08, 2021-08-01, 2022-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkbookPlain(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetWorkbookPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applicationinsights.outputs.GetWorkbookResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetWorkbookPlainArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getWorkbookPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a single workbook template by its resourceName.
     * 
     * Uses Azure REST API version 2020-11-20.
     * 
     * Other available API versions: 2019-10-17-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkbookTemplate(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetWorkbookTemplateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applicationinsights.outputs.GetWorkbookTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetWorkbookTemplateArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getWorkbookTemplate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a single workbook template by its resourceName.
     * 
     * Uses Azure REST API version 2020-11-20.
     * 
     * Other available API versions: 2019-10-17-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkbookTemplatePlain(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.GetWorkbookTemplatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applicationinsights.outputs.GetWorkbookTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.GetWorkbookTemplatePlainArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.getWorkbookTemplatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * list date to migrate to new pricing model.
     * 
     * Uses Azure REST API version 2017-10-01.
     */
    inline def listEASubscriptionListMigrationDatePost(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.ListEASubscriptionListMigrationDatePostArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applicationinsights.outputs.ListEASubscriptionListMigrationDatePostResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.ListEASubscriptionListMigrationDatePostArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.listEASubscriptionListMigrationDatePost(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * list date to migrate to new pricing model.
     * 
     * Uses Azure REST API version 2017-10-01.
     */
    inline def listEASubscriptionListMigrationDatePostPlain(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.ListEASubscriptionListMigrationDatePostPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applicationinsights.outputs.ListEASubscriptionListMigrationDatePostResult] =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.ListEASubscriptionListMigrationDatePostPlainArgs.builder
      com.pulumi.azurenative.applicationinsights.ApplicationinsightsFunctions.listEASubscriptionListMigrationDatePostPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * An Application Insights component definition.
   * 
   * Uses Azure REST API version 2020-02-02.
   * 
   * Other available API versions: 2015-05-01, 2018-05-01-preview, 2020-02-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Component(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.applicationinsights.ComponentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.applicationinsights.ComponentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.applicationinsights.Component(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Application Insights component billing features
   * 
   * Uses Azure REST API version 2015-05-01.
   */
  inline def ComponentCurrentBillingFeature(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.applicationinsights.ComponentCurrentBillingFeatureArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.applicationinsights.ComponentCurrentBillingFeatureArgs.builder
    com.pulumi.azurenative.applicationinsights.ComponentCurrentBillingFeature(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Application Insights component linked storage accounts
   * 
   * Uses Azure REST API version 2020-03-01-preview.
   */
  inline def ComponentLinkedStorageAccount(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.applicationinsights.ComponentLinkedStorageAccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.applicationinsights.ComponentLinkedStorageAccountArgs.builder
    com.pulumi.azurenative.applicationinsights.ComponentLinkedStorageAccount(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Properties that define a Continuous Export configuration.
   * 
   * Uses Azure REST API version 2015-05-01.
   */
  inline def ExportConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.applicationinsights.ExportConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.applicationinsights.ExportConfigurationArgs.builder
    com.pulumi.azurenative.applicationinsights.ExportConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Properties that define a favorite that is associated to an Application Insights component.
   * 
   * Uses Azure REST API version 2015-05-01.
   */
  inline def Favorite(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.applicationinsights.FavoriteArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.applicationinsights.FavoriteArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.applicationinsights.Favorite(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Application Insights private workbook definition.
   * 
   * Uses Azure REST API version 2021-03-08.
   * 
   * Other available API versions: 2015-05-01, 2020-10-20. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:applicationinsights:MyWorkbook deadb33f-8bee-4d3b-a059-9be8dac93960 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Insights/myWorkbooks/{resourceName}
   * ```
   */
  inline def MyWorkbook(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.applicationinsights.MyWorkbookArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.applicationinsights.MyWorkbookArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.applicationinsights.MyWorkbook(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A ProactiveDetection configuration definition.
   * 
   * Uses Azure REST API version 2018-05-01-preview.
   * 
   * Other available API versions: 2015-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ProactiveDetectionConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.applicationinsights.ProactiveDetectionConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.applicationinsights.ProactiveDetectionConfigurationArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.applicationinsights.ProactiveDetectionConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Application Insights WebTest definition.
   * 
   * Uses Azure REST API version 2022-06-15.
   * 
   * Other available API versions: 2015-05-01, 2018-05-01-preview, 2020-10-05-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WebTest(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.applicationinsights.WebTestArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.applicationinsights.WebTestArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.applicationinsights.WebTest(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A workbook definition.
   * 
   * Uses Azure REST API version 2023-06-01.
   * 
   * Other available API versions: 2015-05-01, 2018-06-17-preview, 2020-10-20, 2021-03-08, 2021-08-01, 2022-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Workbook(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.applicationinsights.WorkbookArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.applicationinsights.WorkbookArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.applicationinsights.Workbook(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Application Insights workbook template definition.
   * 
   * Uses Azure REST API version 2020-11-20.
   * 
   * Other available API versions: 2019-10-17-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native applicationinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkbookTemplate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.applicationinsights.WorkbookTemplateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.applicationinsights.WorkbookTemplateArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.applicationinsights.WorkbookTemplate(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
