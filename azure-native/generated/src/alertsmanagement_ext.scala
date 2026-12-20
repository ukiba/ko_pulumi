package org.ukiba.ko_pulumi
package azurenative

object alertsmanagement_ext:
  extension (builder: com.pulumi.azurenative.alertsmanagement.AlertProcessingRuleByNameArgs.Builder)
    /**
     * @param properties Alert processing rule properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.AlertProcessingRulePropertiesArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.AlertProcessingRuleByNameArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.AlertProcessingRulePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.alertsmanagement.IssueArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.IssuePropertiesArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.IssueArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.IssuePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.alertsmanagement.PrometheusRuleGroupArgs.Builder)
    /**
     * @param rules Defines the rules in the Prometheus rule group.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.PrometheusRuleArgs.Builder]*):
        com.pulumi.azurenative.alertsmanagement.PrometheusRuleGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.PrometheusRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.alertsmanagement.SmartDetectorAlertRuleArgs.Builder)
    /**
     * @param actionGroups The alert rule actions.
     * @return builder
     */
    inline def actionGroups(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ActionGroupsInformationArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.SmartDetectorAlertRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ActionGroupsInformationArgs.builder
      builder.actionGroups(args(argsBuilder).build)

    /**
     * @param detector The alert rule&#39;s detector.
     * @return builder
     */
    inline def detector(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.DetectorArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.SmartDetectorAlertRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.DetectorArgs.builder
      builder.detector(args(argsBuilder).build)

    /**
     * @param throttling The alert rule throttling information.
     * @return builder
     */
    inline def throttling(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ThrottlingInformationArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.SmartDetectorAlertRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ThrottlingInformationArgs.builder
      builder.throttling(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.alertsmanagement.inputs.ActionGroupArgs.Builder)
    /**
     * @param conditions conditions on which alerts will be filtered
     * @return builder
     */
    inline def conditions(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.ActionGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.builder
      builder.conditions(args(argsBuilder).build)

    /**
     * @param scope scope on which action rule will apply
     * @return builder
     */
    inline def scope(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ScopeArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.ActionGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ScopeArgs.builder
      builder.scope(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.alertsmanagement.inputs.AlertProcessingRulePropertiesArgs.Builder)
    /**
     * @param conditions Conditions on which alerts will be filtered.
     * @return builder
     */
    inline def conditions(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.Builder]*):
        com.pulumi.azurenative.alertsmanagement.inputs.AlertProcessingRulePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.builder
      builder.conditions(args.map(_(argsBuilder).build)*)

    /**
     * @param schedule Scheduling for alert processing rule.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ScheduleArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.AlertProcessingRulePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.Builder)
    /**
     * @param alertContext filter alerts by alert context (payload)
     * @return builder
     */
    inline def alertContext(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.builder
      builder.alertContext(args(argsBuilder).build)

    /**
     * @param alertRuleId filter alerts by alert rule id
     * @return builder
     */
    inline def alertRuleId(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.builder
      builder.alertRuleId(args(argsBuilder).build)

    /**
     * @param alertRuleName filter alerts by alert rule name
     * @return builder
     */
    inline def alertRuleName(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.builder
      builder.alertRuleName(args(argsBuilder).build)

    /**
     * @param description filter alerts by alert rule description
     * @return builder
     */
    inline def description(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.builder
      builder.description(args(argsBuilder).build)

    /**
     * @param monitorCondition filter alerts by monitor condition
     * @return builder
     */
    inline def monitorCondition(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.builder
      builder.monitorCondition(args(argsBuilder).build)

    /**
     * @param monitorService filter alerts by monitor service
     * @return builder
     */
    inline def monitorService(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.builder
      builder.monitorService(args(argsBuilder).build)

    /**
     * @param severity filter alerts by severity
     * @return builder
     */
    inline def severity(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.builder
      builder.severity(args(argsBuilder).build)

    /**
     * @param targetResourceType filter alerts by target resource type
     * @return builder
     */
    inline def targetResourceType(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ConditionArgs.builder
      builder.targetResourceType(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.alertsmanagement.inputs.DiagnosticsArgs.Builder)
    /**
     * @param conditions conditions on which alerts will be filtered
     * @return builder
     */
    inline def conditions(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.DiagnosticsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.builder
      builder.conditions(args(argsBuilder).build)

    /**
     * @param scope scope on which action rule will apply
     * @return builder
     */
    inline def scope(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ScopeArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.DiagnosticsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ScopeArgs.builder
      builder.scope(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.alertsmanagement.inputs.PrometheusRuleArgs.Builder)
    /**
     * @param actions Actions that are performed when the alert rule becomes active, and when an alert condition is resolved.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.PrometheusRuleGroupActionArgs.Builder]*):
        com.pulumi.azurenative.alertsmanagement.inputs.PrometheusRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.PrometheusRuleGroupActionArgs.builder
      builder.actions(args.map(_(argsBuilder).build)*)

    /**
     * @param resolveConfiguration Defines the configuration for resolving fired alerts. Only relevant for alerts.
     * @return builder
     */
    inline def resolveConfiguration(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.PrometheusRuleResolveConfigurationArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.PrometheusRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.PrometheusRuleResolveConfigurationArgs.builder
      builder.resolveConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.alertsmanagement.inputs.SuppressionArgs.Builder)
    /**
     * @param conditions conditions on which alerts will be filtered
     * @return builder
     */
    inline def conditions(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.SuppressionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ConditionsArgs.builder
      builder.conditions(args(argsBuilder).build)

    /**
     * @param scope scope on which action rule will apply
     * @return builder
     */
    inline def scope(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ScopeArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.SuppressionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ScopeArgs.builder
      builder.scope(args(argsBuilder).build)

    /**
     * @param suppressionConfig suppression configuration for the action rule
     * @return builder
     */
    inline def suppressionConfig(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.SuppressionConfigArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.SuppressionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.SuppressionConfigArgs.builder
      builder.suppressionConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.alertsmanagement.inputs.SuppressionConfigArgs.Builder)
    /**
     * @param schedule suppression schedule configuration
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.SuppressionScheduleArgs.Builder]):
        com.pulumi.azurenative.alertsmanagement.inputs.SuppressionConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.SuppressionScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)
