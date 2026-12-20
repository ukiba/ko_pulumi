package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object costmanagement:
  /**
   * A budget resource.
   * 
   * Uses Azure REST API version 2024-08-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01-preview.
   * 
   * Other available API versions: 2019-04-01-preview, 2023-04-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Budget(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.BudgetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.costmanagement.BudgetArgs.builder
    com.pulumi.azurenative.costmanagement.Budget(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Connector model definition
   * 
   * Uses Azure REST API version 2019-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2019-03-01-preview.
   */
  inline def CloudConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.CloudConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.costmanagement.CloudConnectorArgs.builder
    com.pulumi.azurenative.costmanagement.CloudConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Connector model definition
   * 
   * Uses Azure REST API version 2018-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-08-01-preview.
   */
  inline def Connector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.ConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.costmanagement.ConnectorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.costmanagement.Connector(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The cost allocation rule model definition
   * 
   * Uses Azure REST API version 2024-08-01. In version 2.x of the Azure Native provider, it used API version 2020-03-01-preview.
   * 
   * Other available API versions: 2020-03-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CostAllocationRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.CostAllocationRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.costmanagement.CostAllocationRuleArgs.builder
    com.pulumi.azurenative.costmanagement.CostAllocationRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object CostmanagementFunctions:
    /**
     * Gets the budget for the scope by budget name.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2019-04-01-preview, 2023-04-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBudget(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetBudgetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetBudgetResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetBudgetArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getBudget(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the budget for the scope by budget name.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2019-04-01-preview, 2023-04-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBudgetPlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetBudgetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetBudgetResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetBudgetPlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getBudgetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a cloud connector definition
     * 
     * Uses Azure REST API version 2019-03-01-preview.
     */
    inline def getCloudConnector(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetCloudConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetCloudConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetCloudConnectorArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getCloudConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a cloud connector definition
     * 
     * Uses Azure REST API version 2019-03-01-preview.
     */
    inline def getCloudConnectorPlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetCloudConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetCloudConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetCloudConnectorPlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getCloudConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a connector definition
     * 
     * Uses Azure REST API version 2018-08-01-preview.
     */
    inline def getConnector(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetConnectorArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a connector definition
     * 
     * Uses Azure REST API version 2018-08-01-preview.
     */
    inline def getConnectorPlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetConnectorPlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a cost allocation rule by rule name and billing account or enterprise enrollment.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2020-03-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCostAllocationRule(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetCostAllocationRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetCostAllocationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetCostAllocationRuleArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getCostAllocationRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a cost allocation rule by rule name and billing account or enterprise enrollment.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2020-03-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCostAllocationRulePlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetCostAllocationRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetCostAllocationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetCostAllocationRulePlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getCostAllocationRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation to get the export for the defined scope by export name.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2019-01-01, 2019-09-01, 2019-10-01, 2019-11-01, 2020-06-01, 2020-12-01-preview, 2021-01-01, 2021-10-01, 2022-10-01, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExport(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetExportArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetExportResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetExportArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getExport(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation to get the export for the defined scope by export name.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2019-01-01, 2019-09-01, 2019-10-01, 2019-11-01, 2020-06-01, 2020-12-01-preview, 2021-01-01, 2021-10-01, 2022-10-01, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExportPlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetExportPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetExportResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetExportPlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getExportPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a markup rule by its rule name.
     * 
     * Uses Azure REST API version 2022-10-05-preview.
     */
    inline def getMarkupRule(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetMarkupRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetMarkupRuleResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetMarkupRuleArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getMarkupRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a markup rule by its rule name.
     * 
     * Uses Azure REST API version 2022-10-05-preview.
     */
    inline def getMarkupRulePlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetMarkupRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetMarkupRuleResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetMarkupRulePlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getMarkupRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the report for a subscription by report name.
     * 
     * Uses Azure REST API version 2018-08-01-preview.
     */
    inline def getReport(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetReportArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetReportResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetReportArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getReport(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the report for a subscription by report name.
     * 
     * Uses Azure REST API version 2018-08-01-preview.
     */
    inline def getReportPlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetReportPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetReportResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetReportPlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getReportPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the report for a billing account by report name.
     * 
     * Uses Azure REST API version 2018-08-01-preview.
     */
    inline def getReportByBillingAccount(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetReportByBillingAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetReportByBillingAccountResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetReportByBillingAccountArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getReportByBillingAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the report for a billing account by report name.
     * 
     * Uses Azure REST API version 2018-08-01-preview.
     */
    inline def getReportByBillingAccountPlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetReportByBillingAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetReportByBillingAccountResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetReportByBillingAccountPlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getReportByBillingAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the report for a department by report name.
     * 
     * Uses Azure REST API version 2018-08-01-preview.
     */
    inline def getReportByDepartment(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetReportByDepartmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetReportByDepartmentResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetReportByDepartmentArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getReportByDepartment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the report for a department by report name.
     * 
     * Uses Azure REST API version 2018-08-01-preview.
     */
    inline def getReportByDepartmentPlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetReportByDepartmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetReportByDepartmentResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetReportByDepartmentPlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getReportByDepartmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the report for a resource group under a subscription by report name.
     * 
     * Uses Azure REST API version 2018-08-01-preview.
     */
    inline def getReportByResourceGroupName(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetReportByResourceGroupNameArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetReportByResourceGroupNameResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetReportByResourceGroupNameArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getReportByResourceGroupName(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the report for a resource group under a subscription by report name.
     * 
     * Uses Azure REST API version 2018-08-01-preview.
     */
    inline def getReportByResourceGroupNamePlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetReportByResourceGroupNamePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetReportByResourceGroupNameResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetReportByResourceGroupNamePlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getReportByResourceGroupNamePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the private scheduled action by name.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2022-04-01-preview, 2022-06-01-preview, 2022-10-01, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScheduledAction(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetScheduledActionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetScheduledActionResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetScheduledActionArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getScheduledAction(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the private scheduled action by name.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2022-04-01-preview, 2022-06-01-preview, 2022-10-01, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScheduledActionPlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetScheduledActionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetScheduledActionResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetScheduledActionPlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getScheduledActionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the shared scheduled action from the given scope by name.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2022-04-01-preview, 2022-06-01-preview, 2022-10-01, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScheduledActionByScope(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetScheduledActionByScopeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetScheduledActionByScopeResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetScheduledActionByScopeArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getScheduledActionByScope(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the shared scheduled action from the given scope by name.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2022-04-01-preview, 2022-06-01-preview, 2022-10-01, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScheduledActionByScopePlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetScheduledActionByScopePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetScheduledActionByScopeResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetScheduledActionByScopePlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getScheduledActionByScopePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves the current value for a specific setting.
     * 
     * Uses Azure REST API version 2019-11-01.
     */
    inline def getSetting(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetSettingResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetSettingArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves the current value for a specific setting.
     * 
     * Uses Azure REST API version 2019-11-01.
     */
    inline def getSettingPlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetSettingResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetSettingPlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the setting from the given scope by name.
     * 
     * Uses Azure REST API version 2024-08-01.
     */
    inline def getTagInheritanceSetting(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetTagInheritanceSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetTagInheritanceSettingResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetTagInheritanceSettingArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getTagInheritanceSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the setting from the given scope by name.
     * 
     * Uses Azure REST API version 2024-08-01.
     */
    inline def getTagInheritanceSettingPlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetTagInheritanceSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetTagInheritanceSettingResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetTagInheritanceSettingPlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getTagInheritanceSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the view by view name.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2019-04-01-preview, 2019-11-01, 2020-06-01, 2021-10-01, 2022-08-01-preview, 2022-10-01, 2022-10-01-preview, 2022-10-05-preview, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getView(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetViewArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetViewResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetViewArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getView(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the view by view name.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2019-04-01-preview, 2019-11-01, 2020-06-01, 2021-10-01, 2022-08-01-preview, 2022-10-01, 2022-10-01-preview, 2022-10-05-preview, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getViewPlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetViewPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetViewResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetViewPlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getViewPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the view for the defined scope by view name.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2019-04-01-preview, 2019-11-01, 2020-06-01, 2021-10-01, 2022-08-01-preview, 2022-10-01, 2022-10-01-preview, 2022-10-05-preview, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getViewByScope(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetViewByScopeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.costmanagement.outputs.GetViewByScopeResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetViewByScopeArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getViewByScope(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the view for the defined scope by view name.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2019-04-01-preview, 2019-11-01, 2020-06-01, 2021-10-01, 2022-08-01-preview, 2022-10-01, 2022-10-01-preview, 2022-10-05-preview, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getViewByScopePlain(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.GetViewByScopePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.costmanagement.outputs.GetViewByScopeResult] =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.GetViewByScopePlainArgs.builder
      com.pulumi.azurenative.costmanagement.CostmanagementFunctions.getViewByScopePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * An export resource.
   * 
   * Uses Azure REST API version 2024-08-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01.
   * 
   * Other available API versions: 2019-01-01, 2019-09-01, 2019-10-01, 2019-11-01, 2020-06-01, 2020-12-01-preview, 2021-01-01, 2021-10-01, 2022-10-01, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Export(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.ExportArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.costmanagement.ExportArgs.builder
    com.pulumi.azurenative.costmanagement.Export(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Markup rule
   * 
   * Uses Azure REST API version 2022-10-05-preview. In version 2.x of the Azure Native provider, it used API version 2022-10-05-preview.
   */
  inline def MarkupRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.MarkupRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.costmanagement.MarkupRuleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.costmanagement.MarkupRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A report resource.
   * 
   * Uses Azure REST API version 2018-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-08-01-preview.
   */
  inline def Report(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.ReportArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.costmanagement.ReportArgs.builder
    com.pulumi.azurenative.costmanagement.Report(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A report resource.
   * 
   * Uses Azure REST API version 2018-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-08-01-preview.
   */
  inline def ReportByBillingAccount(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.ReportByBillingAccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.costmanagement.ReportByBillingAccountArgs.builder
    com.pulumi.azurenative.costmanagement.ReportByBillingAccount(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A report resource.
   * 
   * Uses Azure REST API version 2018-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-08-01-preview.
   */
  inline def ReportByDepartment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.ReportByDepartmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.costmanagement.ReportByDepartmentArgs.builder
    com.pulumi.azurenative.costmanagement.ReportByDepartment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A report resource.
   * 
   * Uses Azure REST API version 2018-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-08-01-preview.
   */
  inline def ReportByResourceGroupName(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.ReportByResourceGroupNameArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.costmanagement.ReportByResourceGroupNameArgs.builder
    com.pulumi.azurenative.costmanagement.ReportByResourceGroupName(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Scheduled action definition.
   * 
   * Uses Azure REST API version 2024-08-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01.
   * 
   * Other available API versions: 2022-04-01-preview, 2022-06-01-preview, 2022-10-01, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ScheduledAction(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.ScheduledActionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.costmanagement.ScheduledActionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.costmanagement.ScheduledAction(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Scheduled action definition.
   * 
   * Uses Azure REST API version 2024-08-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01.
   * 
   * Other available API versions: 2022-04-01-preview, 2022-06-01-preview, 2022-10-01, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ScheduledActionByScope(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.ScheduledActionByScopeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.costmanagement.ScheduledActionByScopeArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.costmanagement.ScheduledActionByScope(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * State of the myscope setting.
   * 
   * Uses Azure REST API version 2019-11-01. In version 2.x of the Azure Native provider, it used API version 2019-11-01.
   */
  inline def Setting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.SettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.costmanagement.SettingArgs.builder
    com.pulumi.azurenative.costmanagement.Setting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tag Inheritance Setting definition.
   * 
   * Uses Azure REST API version 2024-08-01. In version 2.x of the Azure Native provider, it used API version 2022-10-05-preview.
   */
  inline def TagInheritanceSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.TagInheritanceSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.costmanagement.TagInheritanceSettingArgs.builder
    com.pulumi.azurenative.costmanagement.TagInheritanceSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * States and configurations of Cost Analysis.
   * 
   * Uses Azure REST API version 2024-08-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01.
   * 
   * Other available API versions: 2019-04-01-preview, 2019-11-01, 2020-06-01, 2021-10-01, 2022-08-01-preview, 2022-10-01, 2022-10-01-preview, 2022-10-05-preview, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def View(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.ViewArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.costmanagement.ViewArgs.builder
    com.pulumi.azurenative.costmanagement.View(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * States and configurations of Cost Analysis.
   * 
   * Uses Azure REST API version 2024-08-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01.
   * 
   * Other available API versions: 2019-04-01-preview, 2019-11-01, 2020-06-01, 2021-10-01, 2022-08-01-preview, 2022-10-01, 2022-10-01-preview, 2022-10-05-preview, 2023-03-01, 2023-04-01-preview, 2023-07-01-preview, 2023-08-01, 2023-09-01, 2023-11-01, 2024-10-01-preview, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native costmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ViewByScope(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.costmanagement.ViewByScopeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.costmanagement.ViewByScopeArgs.builder
    com.pulumi.azurenative.costmanagement.ViewByScope(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
