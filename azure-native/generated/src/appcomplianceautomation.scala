package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object appcomplianceautomation:
  object AppcomplianceautomationFunctions:
    /**
     * Get the evidence metadata
     * 
     * Uses Azure REST API version 2024-06-27.
     */
    inline def getEvidence(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.GetEvidenceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appcomplianceautomation.outputs.GetEvidenceResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.GetEvidenceArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.getEvidence(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the evidence metadata
     * 
     * Uses Azure REST API version 2024-06-27.
     */
    inline def getEvidencePlain(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.GetEvidencePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appcomplianceautomation.outputs.GetEvidenceResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.GetEvidencePlainArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.getEvidencePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the count of reports.
     * 
     * Uses Azure REST API version 2024-06-27.
     */
    inline def getProviderActionCollectionCount(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.GetProviderActionCollectionCountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appcomplianceautomation.outputs.GetProviderActionCollectionCountResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.GetProviderActionCollectionCountArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.getProviderActionCollectionCount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the count of reports.
     * 
     * Uses Azure REST API version 2024-06-27.
     */
    inline def getProviderActionCollectionCountPlain(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.GetProviderActionCollectionCountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appcomplianceautomation.outputs.GetProviderActionCollectionCountResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.GetProviderActionCollectionCountPlainArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.getProviderActionCollectionCountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the resource overview status.
     * 
     * Uses Azure REST API version 2024-06-27.
     */
    inline def getProviderActionOverviewStatus(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.GetProviderActionOverviewStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appcomplianceautomation.outputs.GetProviderActionOverviewStatusResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.GetProviderActionOverviewStatusArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.getProviderActionOverviewStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the resource overview status.
     * 
     * Uses Azure REST API version 2024-06-27.
     */
    inline def getProviderActionOverviewStatusPlain(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.GetProviderActionOverviewStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appcomplianceautomation.outputs.GetProviderActionOverviewStatusResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.GetProviderActionOverviewStatusPlainArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.getProviderActionOverviewStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the AppComplianceAutomation report and its properties.
     * 
     * Uses Azure REST API version 2024-06-27.
     * 
     * Other available API versions: 2022-11-16-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appcomplianceautomation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getReport(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.GetReportArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appcomplianceautomation.outputs.GetReportResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.GetReportArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.getReport(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the AppComplianceAutomation report and its properties.
     * 
     * Uses Azure REST API version 2024-06-27.
     * 
     * Other available API versions: 2022-11-16-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appcomplianceautomation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getReportPlain(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.GetReportPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appcomplianceautomation.outputs.GetReportResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.GetReportPlainArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.getReportPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Fix the AppComplianceAutomation report error. e.g: App Compliance Automation Tool service unregistered, automation removed.
     * 
     * Uses Azure REST API version 2024-06-27.
     */
    inline def getReportScopingQuestions(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.GetReportScopingQuestionsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appcomplianceautomation.outputs.GetReportScopingQuestionsResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.GetReportScopingQuestionsArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.getReportScopingQuestions(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Fix the AppComplianceAutomation report error. e.g: App Compliance Automation Tool service unregistered, automation removed.
     * 
     * Uses Azure REST API version 2024-06-27.
     */
    inline def getReportScopingQuestionsPlain(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.GetReportScopingQuestionsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appcomplianceautomation.outputs.GetReportScopingQuestionsResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.GetReportScopingQuestionsPlainArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.getReportScopingQuestionsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the AppComplianceAutomation scoping configuration of the specific report.
     * 
     * Uses Azure REST API version 2024-06-27.
     */
    inline def getScopingConfiguration(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.GetScopingConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appcomplianceautomation.outputs.GetScopingConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.GetScopingConfigurationArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.getScopingConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the AppComplianceAutomation scoping configuration of the specific report.
     * 
     * Uses Azure REST API version 2024-06-27.
     */
    inline def getScopingConfigurationPlain(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.GetScopingConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appcomplianceautomation.outputs.GetScopingConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.GetScopingConfigurationPlainArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.getScopingConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the AppComplianceAutomation webhook and its properties.
     * 
     * Uses Azure REST API version 2024-06-27.
     */
    inline def getWebhook(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.GetWebhookArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appcomplianceautomation.outputs.GetWebhookResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.GetWebhookArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.getWebhook(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the AppComplianceAutomation webhook and its properties.
     * 
     * Uses Azure REST API version 2024-06-27.
     */
    inline def getWebhookPlain(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.GetWebhookPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appcomplianceautomation.outputs.GetWebhookResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.GetWebhookPlainArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.getWebhookPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List the storage accounts which are in use by related reports
     * 
     * Uses Azure REST API version 2024-06-27.
     */
    inline def listProviderActionInUseStorageAccounts(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.ListProviderActionInUseStorageAccountsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appcomplianceautomation.outputs.ListProviderActionInUseStorageAccountsResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.ListProviderActionInUseStorageAccountsArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.listProviderActionInUseStorageAccounts(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List the storage accounts which are in use by related reports
     * 
     * Uses Azure REST API version 2024-06-27.
     */
    inline def listProviderActionInUseStorageAccountsPlain(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.ListProviderActionInUseStorageAccountsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appcomplianceautomation.outputs.ListProviderActionInUseStorageAccountsResult] =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.ListProviderActionInUseStorageAccountsPlainArgs.builder
      com.pulumi.azurenative.appcomplianceautomation.AppcomplianceautomationFunctions.listProviderActionInUseStorageAccountsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A class represent an AppComplianceAutomation evidence resource.
   * 
   * Uses Azure REST API version 2024-06-27. In version 2.x of the Azure Native provider, it used API version 2024-06-27.
   */
  inline def Evidence(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.EvidenceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.EvidenceArgs.builder
    com.pulumi.azurenative.appcomplianceautomation.Evidence(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A class represent an AppComplianceAutomation report resource.
   * 
   * Uses Azure REST API version 2024-06-27. In version 2.x of the Azure Native provider, it used API version 2022-11-16-preview.
   * 
   * Other available API versions: 2022-11-16-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appcomplianceautomation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Report(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.ReportArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.ReportArgs.builder
    com.pulumi.azurenative.appcomplianceautomation.Report(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A class represent an AppComplianceAutomation scoping configuration resource.
   * 
   * Uses Azure REST API version 2024-06-27. In version 2.x of the Azure Native provider, it used API version 2024-06-27.
   */
  inline def ScopingConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.ScopingConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.ScopingConfigurationArgs.builder
    com.pulumi.azurenative.appcomplianceautomation.ScopingConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A class represent an AppComplianceAutomation webhook resource.
   * 
   * Uses Azure REST API version 2024-06-27. In version 2.x of the Azure Native provider, it used API version 2024-06-27.
   */
  inline def Webhook(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.WebhookArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.WebhookArgs.builder
    com.pulumi.azurenative.appcomplianceautomation.Webhook(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
