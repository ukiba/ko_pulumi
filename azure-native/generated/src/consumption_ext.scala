package org.ukiba.ko_pulumi
package azurenative

object consumption_ext:
  extension (builder: com.pulumi.azurenative.consumption.BudgetArgs.Builder)
    /**
     * @param filter May be used to filter budgets by user-specified dimensions and/or tags.
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.consumption.inputs.BudgetFilterArgs.Builder]):
        com.pulumi.azurenative.consumption.BudgetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.consumption.inputs.BudgetFilterArgs.builder
      builder.filter(args(argsBuilder).build)

    /**
     * @param notifications Dictionary of notifications associated with the budget. Budget can have up to five notifications.
     * @return builder
     */
    inline def notifications(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.consumption.inputs.NotificationArgs.Builder, com.pulumi.azurenative.consumption.inputs.NotificationArgs]]):
        com.pulumi.azurenative.consumption.BudgetArgs.Builder =
      builder.notifications(entries(MapEntries.empty(args => args(com.pulumi.azurenative.consumption.inputs.NotificationArgs.builder).build)).asJava)

    /**
     * @param timePeriod Has start and end date of the budget. The start date must be first of the month and should be less than the end date. Budget start date must be on or after June 1, 2017. Future start date should not be more than twelve months. Past start date should  be selected within the timegrain period. There are no restrictions on the end date.
     * @return builder
     */
    inline def timePeriod(args: Endofunction[com.pulumi.azurenative.consumption.inputs.BudgetTimePeriodArgs.Builder]):
        com.pulumi.azurenative.consumption.BudgetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.consumption.inputs.BudgetTimePeriodArgs.builder
      builder.timePeriod(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.consumption.inputs.BudgetFilterArgs.Builder)
    /**
     * @param and The logical &#34;AND&#34; expression. Must have at least 2 items.
     * @return builder
     */
    inline def and(args: Endofunction[com.pulumi.azurenative.consumption.inputs.BudgetFilterPropertiesArgs.Builder]*):
        com.pulumi.azurenative.consumption.inputs.BudgetFilterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.consumption.inputs.BudgetFilterPropertiesArgs.builder
      builder.and(args.map(_(argsBuilder).build)*)

    /**
     * @param dimensions Has comparison expression for a dimension
     * @return builder
     */
    inline def dimensions(args: Endofunction[com.pulumi.azurenative.consumption.inputs.BudgetComparisonExpressionArgs.Builder]):
        com.pulumi.azurenative.consumption.inputs.BudgetFilterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.consumption.inputs.BudgetComparisonExpressionArgs.builder
      builder.dimensions(args(argsBuilder).build)

    /**
     * @param tags Has comparison expression for a tag
     * @return builder
     */
    inline def tags(args: Endofunction[com.pulumi.azurenative.consumption.inputs.BudgetComparisonExpressionArgs.Builder]):
        com.pulumi.azurenative.consumption.inputs.BudgetFilterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.consumption.inputs.BudgetComparisonExpressionArgs.builder
      builder.tags(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.consumption.inputs.BudgetFilterPropertiesArgs.Builder)
    /**
     * @param dimensions Has comparison expression for a dimension
     * @return builder
     */
    inline def dimensions(args: Endofunction[com.pulumi.azurenative.consumption.inputs.BudgetComparisonExpressionArgs.Builder]):
        com.pulumi.azurenative.consumption.inputs.BudgetFilterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.consumption.inputs.BudgetComparisonExpressionArgs.builder
      builder.dimensions(args(argsBuilder).build)

    /**
     * @param tags Has comparison expression for a tag
     * @return builder
     */
    inline def tags(args: Endofunction[com.pulumi.azurenative.consumption.inputs.BudgetComparisonExpressionArgs.Builder]):
        com.pulumi.azurenative.consumption.inputs.BudgetFilterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.consumption.inputs.BudgetComparisonExpressionArgs.builder
      builder.tags(args(argsBuilder).build)
