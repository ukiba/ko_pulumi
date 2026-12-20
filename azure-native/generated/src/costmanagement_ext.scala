package org.ukiba.ko_pulumi
package azurenative

object costmanagement_ext:
  extension (builder: com.pulumi.azurenative.costmanagement.BudgetArgs.Builder)
    /**
     * @param filter May be used to filter budgets by user-specified dimensions and/or tags.
     * 
     *  Supported for CategoryType(s): Cost, ReservationUtilization.
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.BudgetFilterArgs.Builder]):
        com.pulumi.azurenative.costmanagement.BudgetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.BudgetFilterArgs.builder
      builder.filter(args(argsBuilder).build)

    /**
     * @param notifications Dictionary of notifications associated with the budget.
     * 
     *  Supported for CategoryType(s): Cost, ReservationUtilization.
     * 
     * - Constraints for **CategoryType: Cost** - Budget can have up to 5 notifications with thresholdType: Actual and 5 notifications with thresholdType: Forecasted.
     * - Constraints for **CategoryType: ReservationUtilization** - Only one notification allowed. thresholdType is not applicable.
     * @return builder
     */
    inline def notifications(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.costmanagement.inputs.NotificationArgs.Builder, com.pulumi.azurenative.costmanagement.inputs.NotificationArgs]]):
        com.pulumi.azurenative.costmanagement.BudgetArgs.Builder =
      builder.notifications(entries(MapEntries.empty(args => args(com.pulumi.azurenative.costmanagement.inputs.NotificationArgs.builder).build)).asJava)

    /**
     * @param timePeriod The time period that defines the active period of the budget. The budget will evaluate data on or after the startDate and will expire on the endDate.
     * 
     *  Supported for CategoryType(s): Cost, ReservationUtilization.
     * 
     *  Required for CategoryType(s): Cost, ReservationUtilization.
     * @return builder
     */
    inline def timePeriod(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.BudgetTimePeriodArgs.Builder]):
        com.pulumi.azurenative.costmanagement.BudgetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.BudgetTimePeriodArgs.builder
      builder.timePeriod(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.CostAllocationRuleArgs.Builder)
    /**
     * @param properties Cost allocation rule properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.CostAllocationRulePropertiesArgs.Builder]):
        com.pulumi.azurenative.costmanagement.CostAllocationRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.CostAllocationRulePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.ExportArgs.Builder)
    /**
     * @param definition Has the definition for the export.
     * @return builder
     */
    inline def definition(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ExportDefinitionArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ExportArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ExportDefinitionArgs.builder
      builder.definition(args(argsBuilder).build)

    /**
     * @param deliveryInfo Has delivery information for the export.
     * @return builder
     */
    inline def deliveryInfo(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ExportDeliveryInfoArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ExportArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ExportDeliveryInfoArgs.builder
      builder.deliveryInfo(args(argsBuilder).build)

    /**
     * @param identity The managed identity associated with Export
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.SystemAssignedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ExportArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.SystemAssignedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param schedule Has schedule information for the export.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ExportScheduleArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ExportArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ExportScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.MarkupRuleArgs.Builder)
    /**
     * @param customerDetails Customer information for the markup rule.
     * @return builder
     */
    inline def customerDetails(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.CustomerMetadataArgs.Builder]):
        com.pulumi.azurenative.costmanagement.MarkupRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.CustomerMetadataArgs.builder
      builder.customerDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.ReportArgs.Builder)
    /**
     * @param definition Has definition for the report.
     * @return builder
     */
    inline def definition(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportDefinitionArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ReportArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportDefinitionArgs.builder
      builder.definition(args(argsBuilder).build)

    /**
     * @param deliveryInfo Has delivery information for the report.
     * @return builder
     */
    inline def deliveryInfo(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportDeliveryInfoArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ReportArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportDeliveryInfoArgs.builder
      builder.deliveryInfo(args(argsBuilder).build)

    /**
     * @param schedule Has schedule information for the report.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportScheduleArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ReportArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.ReportByBillingAccountArgs.Builder)
    /**
     * @param definition Has definition for the report.
     * @return builder
     */
    inline def definition(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportDefinitionArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ReportByBillingAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportDefinitionArgs.builder
      builder.definition(args(argsBuilder).build)

    /**
     * @param deliveryInfo Has delivery information for the report.
     * @return builder
     */
    inline def deliveryInfo(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportDeliveryInfoArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ReportByBillingAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportDeliveryInfoArgs.builder
      builder.deliveryInfo(args(argsBuilder).build)

    /**
     * @param schedule Has schedule information for the report.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportScheduleArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ReportByBillingAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.ReportByDepartmentArgs.Builder)
    /**
     * @param definition Has definition for the report.
     * @return builder
     */
    inline def definition(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportDefinitionArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ReportByDepartmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportDefinitionArgs.builder
      builder.definition(args(argsBuilder).build)

    /**
     * @param deliveryInfo Has delivery information for the report.
     * @return builder
     */
    inline def deliveryInfo(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportDeliveryInfoArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ReportByDepartmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportDeliveryInfoArgs.builder
      builder.deliveryInfo(args(argsBuilder).build)

    /**
     * @param schedule Has schedule information for the report.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportScheduleArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ReportByDepartmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.ReportByResourceGroupNameArgs.Builder)
    /**
     * @param definition Has definition for the report.
     * @return builder
     */
    inline def definition(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportDefinitionArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ReportByResourceGroupNameArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportDefinitionArgs.builder
      builder.definition(args(argsBuilder).build)

    /**
     * @param deliveryInfo Has delivery information for the report.
     * @return builder
     */
    inline def deliveryInfo(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportDeliveryInfoArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ReportByResourceGroupNameArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportDeliveryInfoArgs.builder
      builder.deliveryInfo(args(argsBuilder).build)

    /**
     * @param schedule Has schedule information for the report.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportScheduleArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ReportByResourceGroupNameArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.ScheduledActionArgs.Builder)
    /**
     * @param fileDestination Destination format of the view data. This is optional.
     * @return builder
     */
    inline def fileDestination(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.FileDestinationArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ScheduledActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.FileDestinationArgs.builder
      builder.fileDestination(args(argsBuilder).build)

    /**
     * @param notification Notification properties based on scheduled action kind.
     * @return builder
     */
    inline def notification(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.NotificationPropertiesArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ScheduledActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.NotificationPropertiesArgs.builder
      builder.notification(args(argsBuilder).build)

    /**
     * @param schedule Schedule of the scheduled action.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.SchedulePropertiesArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ScheduledActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.SchedulePropertiesArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.ScheduledActionByScopeArgs.Builder)
    /**
     * @param fileDestination Destination format of the view data. This is optional.
     * @return builder
     */
    inline def fileDestination(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.FileDestinationArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ScheduledActionByScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.FileDestinationArgs.builder
      builder.fileDestination(args(argsBuilder).build)

    /**
     * @param notification Notification properties based on scheduled action kind.
     * @return builder
     */
    inline def notification(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.NotificationPropertiesArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ScheduledActionByScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.NotificationPropertiesArgs.builder
      builder.notification(args(argsBuilder).build)

    /**
     * @param schedule Schedule of the scheduled action.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.SchedulePropertiesArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ScheduledActionByScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.SchedulePropertiesArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.SettingArgs.Builder)
    /**
     * @param cache Array of scopes with additional details used by Cost Management in the Azure portal.
     * @return builder
     */
    inline def cache(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.SettingsPropertiesCacheArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.SettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.SettingsPropertiesCacheArgs.builder
      builder.cache(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.costmanagement.TagInheritanceSettingArgs.Builder)
    /**
     * @param properties The properties of the tag inheritance setting.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.TagInheritancePropertiesArgs.Builder]):
        com.pulumi.azurenative.costmanagement.TagInheritanceSettingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.TagInheritancePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.ViewArgs.Builder)
    /**
     * @param dataSet Has definition for data in this report config.
     * @return builder
     */
    inline def dataSet(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportConfigDatasetArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ViewArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportConfigDatasetArgs.builder
      builder.dataSet(args(argsBuilder).build)

    /**
     * @param kpis List of KPIs to show in Cost Analysis UI.
     * @return builder
     */
    inline def kpis(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.KpiPropertiesArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.ViewArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.KpiPropertiesArgs.builder
      builder.kpis(args.map(_(argsBuilder).build)*)

    /**
     * @param pivots Configuration of 3 sub-views in the Cost Analysis UI.
     * @return builder
     */
    inline def pivots(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.PivotPropertiesArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.ViewArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.PivotPropertiesArgs.builder
      builder.pivots(args.map(_(argsBuilder).build)*)

    /**
     * @param timePeriod Has time period for pulling data for the report.
     * @return builder
     */
    inline def timePeriod(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportConfigTimePeriodArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ViewArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportConfigTimePeriodArgs.builder
      builder.timePeriod(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.ViewByScopeArgs.Builder)
    /**
     * @param dataSet Has definition for data in this report config.
     * @return builder
     */
    inline def dataSet(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportConfigDatasetArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ViewByScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportConfigDatasetArgs.builder
      builder.dataSet(args(argsBuilder).build)

    /**
     * @param kpis List of KPIs to show in Cost Analysis UI.
     * @return builder
     */
    inline def kpis(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.KpiPropertiesArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.ViewByScopeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.KpiPropertiesArgs.builder
      builder.kpis(args.map(_(argsBuilder).build)*)

    /**
     * @param pivots Configuration of 3 sub-views in the Cost Analysis UI.
     * @return builder
     */
    inline def pivots(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.PivotPropertiesArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.ViewByScopeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.PivotPropertiesArgs.builder
      builder.pivots(args.map(_(argsBuilder).build)*)

    /**
     * @param timePeriod Has time period for pulling data for the report.
     * @return builder
     */
    inline def timePeriod(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportConfigTimePeriodArgs.Builder]):
        com.pulumi.azurenative.costmanagement.ViewByScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportConfigTimePeriodArgs.builder
      builder.timePeriod(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.BudgetFilterArgs.Builder)
    /**
     * @param and The logical &#34;AND&#34; expression. Must have at least 2 items.
     * 
     *  Supported for CategoryType(s): Cost.
     * @return builder
     */
    inline def and(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.BudgetFilterPropertiesArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.inputs.BudgetFilterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.BudgetFilterPropertiesArgs.builder
      builder.and(args.map(_(argsBuilder).build)*)

    /**
     * @param dimensions Has comparison expression for a dimension.
     * 
     *  Supported for CategoryType(s): Cost, ReservationUtilization.
     * 
     * Supported dimension names for **CategoryType: ReservationUtilization**
     * - ReservationId
     * - ReservedResourceType
     * @return builder
     */
    inline def dimensions(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.BudgetComparisonExpressionArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.BudgetFilterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.BudgetComparisonExpressionArgs.builder
      builder.dimensions(args(argsBuilder).build)

    /**
     * @param tags Has comparison expression for a tag.
     * 
     *  Supported for CategoryType(s): Cost.
     * @return builder
     */
    inline def tags(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.BudgetComparisonExpressionArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.BudgetFilterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.BudgetComparisonExpressionArgs.builder
      builder.tags(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.BudgetFilterPropertiesArgs.Builder)
    /**
     * @param dimensions Has comparison expression for a dimension.
     * 
     *  Supported for CategoryType(s): Cost, ReservationUtilization.
     * 
     * Supported dimension names for **CategoryType: ReservationUtilization**
     * - ReservationId
     * - ReservedResourceType
     * @return builder
     */
    inline def dimensions(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.BudgetComparisonExpressionArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.BudgetFilterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.BudgetComparisonExpressionArgs.builder
      builder.dimensions(args(argsBuilder).build)

    /**
     * @param tags Has comparison expression for a tag.
     * 
     *  Supported for CategoryType(s): Cost.
     * @return builder
     */
    inline def tags(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.BudgetComparisonExpressionArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.BudgetFilterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.BudgetComparisonExpressionArgs.builder
      builder.tags(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.CostAllocationRuleDetailsArgs.Builder)
    /**
     * @param sourceResources Source resources for cost allocation. At this time, this list can contain no more than one element.
     * @return builder
     */
    inline def sourceResources(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.SourceCostAllocationResourceArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.inputs.CostAllocationRuleDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.SourceCostAllocationResourceArgs.builder
      builder.sourceResources(args.map(_(argsBuilder).build)*)

    /**
     * @param targetResources Target resources for cost allocation. At this time, this list can contain no more than one element.
     * @return builder
     */
    inline def targetResources(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.TargetCostAllocationResourceArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.inputs.CostAllocationRuleDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.TargetCostAllocationResourceArgs.builder
      builder.targetResources(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.CostAllocationRulePropertiesArgs.Builder)
    /**
     * @param details Resource information for the cost allocation rule
     * @return builder
     */
    inline def details(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.CostAllocationRuleDetailsArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.CostAllocationRulePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.CostAllocationRuleDetailsArgs.builder
      builder.details(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.ExportDatasetArgs.Builder)
    /**
     * @param configuration The export dataset configuration.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ExportDatasetConfigurationArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ExportDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ExportDatasetConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.ExportDefinitionArgs.Builder)
    /**
     * @param dataSet The definition for data in the export.
     * @return builder
     */
    inline def dataSet(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ExportDatasetArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ExportDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ExportDatasetArgs.builder
      builder.dataSet(args(argsBuilder).build)

    /**
     * @param timePeriod Has time period for pulling data for the export.
     * @return builder
     */
    inline def timePeriod(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ExportTimePeriodArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ExportDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ExportTimePeriodArgs.builder
      builder.timePeriod(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.ExportDeliveryInfoArgs.Builder)
    /**
     * @param destination Has destination for the export being delivered.
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ExportDeliveryDestinationArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ExportDeliveryInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ExportDeliveryDestinationArgs.builder
      builder.destination(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.ExportScheduleArgs.Builder)
    /**
     * @param recurrencePeriod Has start and end date of the recurrence. The start date must be in future. If present, the end date must be greater than start date.
     * @return builder
     */
    inline def recurrencePeriod(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ExportRecurrencePeriodArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ExportScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ExportRecurrencePeriodArgs.builder
      builder.recurrencePeriod(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.ReportConfigDatasetArgs.Builder)
    /**
     * @param aggregation Dictionary of aggregation expression to use in the report. The key of each item in the dictionary is the alias for the aggregated column. Report can have up to 2 aggregation clauses.
     * @return builder
     */
    inline def aggregation(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.costmanagement.inputs.ReportConfigAggregationArgs.Builder, com.pulumi.azurenative.costmanagement.inputs.ReportConfigAggregationArgs]]):
        com.pulumi.azurenative.costmanagement.inputs.ReportConfigDatasetArgs.Builder =
      builder.aggregation(entries(MapEntries.empty(args => args(com.pulumi.azurenative.costmanagement.inputs.ReportConfigAggregationArgs.builder).build)).asJava)

    /**
     * @param configuration Has configuration information for the data in the report. The configuration will be ignored if aggregation and grouping are provided.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportConfigDatasetConfigurationArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ReportConfigDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportConfigDatasetConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

    /**
     * @param filter Has filter expression to use in the report.
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportConfigFilterArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ReportConfigDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportConfigFilterArgs.builder
      builder.filter(args(argsBuilder).build)

    /**
     * @param grouping Array of group by expression to use in the report. Report can have up to 2 group by clauses.
     * @return builder
     */
    inline def grouping(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportConfigGroupingArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.inputs.ReportConfigDatasetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportConfigGroupingArgs.builder
      builder.grouping(args.map(_(argsBuilder).build)*)

    /**
     * @param sorting Array of order by expression to use in the report.
     * @return builder
     */
    inline def sorting(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportConfigSortingArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.inputs.ReportConfigDatasetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportConfigSortingArgs.builder
      builder.sorting(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.ReportConfigFilterArgs.Builder)
    /**
     * @param and The logical &#34;AND&#34; expression. Must have at least 2 items.
     * @return builder
     */
    inline def and(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportConfigFilterArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.inputs.ReportConfigFilterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportConfigFilterArgs.builder
      builder.and(args.map(_(argsBuilder).build)*)

    /**
     * @param dimensions Has comparison expression for a dimension
     * @return builder
     */
    inline def dimensions(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportConfigComparisonExpressionArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ReportConfigFilterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportConfigComparisonExpressionArgs.builder
      builder.dimensions(args(argsBuilder).build)

    /**
     * @param or The logical &#34;OR&#34; expression. Must have at least 2 items.
     * @return builder
     */
    inline def or(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportConfigFilterArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.inputs.ReportConfigFilterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportConfigFilterArgs.builder
      builder.or(args.map(_(argsBuilder).build)*)

    /**
     * @param tags Has comparison expression for a tag
     * @return builder
     */
    inline def tags(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportConfigComparisonExpressionArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ReportConfigFilterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportConfigComparisonExpressionArgs.builder
      builder.tags(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.ReportDatasetArgs.Builder)
    /**
     * @param aggregation Dictionary of aggregation expression to use in the report. The key of each item in the dictionary is the alias for the aggregated column. Report can have up to 2 aggregation clauses.
     * @return builder
     */
    inline def aggregation(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.costmanagement.inputs.ReportAggregationArgs.Builder, com.pulumi.azurenative.costmanagement.inputs.ReportAggregationArgs]]):
        com.pulumi.azurenative.costmanagement.inputs.ReportDatasetArgs.Builder =
      builder.aggregation(entries(MapEntries.empty(args => args(com.pulumi.azurenative.costmanagement.inputs.ReportAggregationArgs.builder).build)).asJava)

    /**
     * @param configuration Has configuration information for the data in the report. The configuration will be ignored if aggregation and grouping are provided.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportDatasetConfigurationArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ReportDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportDatasetConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

    /**
     * @param filter Has filter expression to use in the report.
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportFilterArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ReportDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportFilterArgs.builder
      builder.filter(args(argsBuilder).build)

    /**
     * @param grouping Array of group by expression to use in the report. Report can have up to 2 group by clauses.
     * @return builder
     */
    inline def grouping(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportGroupingArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.inputs.ReportDatasetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportGroupingArgs.builder
      builder.grouping(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.ReportDefinitionArgs.Builder)
    /**
     * @param dataset Has definition for data in this report.
     * @return builder
     */
    inline def dataset(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportDatasetArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ReportDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportDatasetArgs.builder
      builder.dataset(args(argsBuilder).build)

    /**
     * @param timePeriod Has time period for pulling data for the report.
     * @return builder
     */
    inline def timePeriod(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportTimePeriodArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ReportDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportTimePeriodArgs.builder
      builder.timePeriod(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.ReportDeliveryInfoArgs.Builder)
    /**
     * @param destination Has destination for the report being delivered.
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportDeliveryDestinationArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ReportDeliveryInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportDeliveryDestinationArgs.builder
      builder.destination(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.ReportFilterArgs.Builder)
    /**
     * @param and The logical &#34;AND&#34; expression. Must have at least 2 items.
     * @return builder
     */
    inline def and(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportFilterArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.inputs.ReportFilterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportFilterArgs.builder
      builder.and(args.map(_(argsBuilder).build)*)

    /**
     * @param dimension Has comparison expression for a dimension
     * @return builder
     */
    inline def dimension(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportComparisonExpressionArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ReportFilterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportComparisonExpressionArgs.builder
      builder.dimension(args(argsBuilder).build)

    /**
     * @param not The logical &#34;NOT&#34; expression.
     * @return builder
     */
    inline def not(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportFilterArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ReportFilterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportFilterArgs.builder
      builder.not(args(argsBuilder).build)

    /**
     * @param or The logical &#34;OR&#34; expression. Must have at least 2 items.
     * @return builder
     */
    inline def or(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportFilterArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.inputs.ReportFilterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportFilterArgs.builder
      builder.or(args.map(_(argsBuilder).build)*)

    /**
     * @param tag Has comparison expression for a tag
     * @return builder
     */
    inline def tag(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportComparisonExpressionArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ReportFilterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportComparisonExpressionArgs.builder
      builder.tag(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.ReportScheduleArgs.Builder)
    /**
     * @param recurrencePeriod Has start and end date of the recurrence. The start date must be in future. If present, the end date must be greater than start date.
     * @return builder
     */
    inline def recurrencePeriod(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.ReportRecurrencePeriodArgs.Builder]):
        com.pulumi.azurenative.costmanagement.inputs.ReportScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.costmanagement.inputs.ReportRecurrencePeriodArgs.builder
      builder.recurrencePeriod(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.costmanagement.inputs.TargetCostAllocationResourceArgs.Builder)
    /**
     * @param values Target resources for cost allocation. This list cannot contain more than 25 values.
     * @return builder
     */
    inline def values(args: Endofunction[com.pulumi.azurenative.costmanagement.inputs.CostAllocationProportionArgs.Builder]*):
        com.pulumi.azurenative.costmanagement.inputs.TargetCostAllocationResourceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.costmanagement.inputs.CostAllocationProportionArgs.builder
      builder.values(args.map(_(argsBuilder).build)*)
