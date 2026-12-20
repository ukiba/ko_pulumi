package org.ukiba.ko_pulumi
package azurenative

object cloudhealth_ext:
  extension (builder: com.pulumi.azurenative.cloudhealth.AuthenticationSettingArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.ManagedIdentityAuthenticationSettingPropertiesArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.AuthenticationSettingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.ManagedIdentityAuthenticationSettingPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudhealth.DiscoveryRuleArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.DiscoveryRulePropertiesArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.DiscoveryRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.DiscoveryRulePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudhealth.EntityArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.EntityPropertiesArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.EntityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.EntityPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudhealth.HealthModelArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.HealthModelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.HealthModelPropertiesArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.HealthModelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.HealthModelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudhealth.RelationshipArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.RelationshipPropertiesArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.RelationshipArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.RelationshipPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudhealth.inputs.AzureMonitorWorkspaceSignalGroupArgs.Builder)
    /**
     * @param signalAssignments Signal definitions which are assigned to this signal group. All assignments are combined with an OR operator.
     * @return builder
     */
    inline def signalAssignments(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.SignalAssignmentArgs.Builder]*):
        com.pulumi.azurenative.cloudhealth.inputs.AzureMonitorWorkspaceSignalGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.SignalAssignmentArgs.builder
      builder.signalAssignments(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cloudhealth.inputs.AzureResourceSignalGroupArgs.Builder)
    /**
     * @param signalAssignments Signal definitions which are assigned to this signal group. All assignments are combined with an OR operator.
     * @return builder
     */
    inline def signalAssignments(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.SignalAssignmentArgs.Builder]*):
        com.pulumi.azurenative.cloudhealth.inputs.AzureResourceSignalGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.SignalAssignmentArgs.builder
      builder.signalAssignments(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cloudhealth.inputs.EntityAlertsArgs.Builder)
    /**
     * @param degraded Alert to be triggered on state change to degraded
     * @return builder
     */
    inline def degraded(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.AlertConfigurationArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.EntityAlertsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.AlertConfigurationArgs.builder
      builder.degraded(args(argsBuilder).build)

    /**
     * @param unhealthy Alert to be triggered on state change to unhealthy
     * @return builder
     */
    inline def unhealthy(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.AlertConfigurationArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.EntityAlertsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.AlertConfigurationArgs.builder
      builder.unhealthy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudhealth.inputs.EntityPropertiesArgs.Builder)
    /**
     * @param alerts Alert configuration for this entity
     * @return builder
     */
    inline def alerts(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.EntityAlertsArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.EntityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.EntityAlertsArgs.builder
      builder.alerts(args(argsBuilder).build)

    /**
     * @param canvasPosition Positioning of the entity on the model canvas
     * @return builder
     */
    inline def canvasPosition(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.EntityCoordinatesArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.EntityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.EntityCoordinatesArgs.builder
      builder.canvasPosition(args(argsBuilder).build)

    /**
     * @param icon Visual icon definition. If not set, a default icon is used.
     * @return builder
     */
    inline def icon(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.IconDefinitionArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.EntityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.IconDefinitionArgs.builder
      builder.icon(args(argsBuilder).build)

    /**
     * @param signals Signal groups which are assigned to this entity
     * @return builder
     */
    inline def signals(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.SignalGroupArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.EntityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.SignalGroupArgs.builder
      builder.signals(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudhealth.inputs.EvaluationRuleArgs.Builder)
    /**
     * @param degradedRule Degraded rule with static threshold.
     * @return builder
     */
    inline def degradedRule(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.ThresholdRuleArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.EvaluationRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.ThresholdRuleArgs.builder
      builder.degradedRule(args(argsBuilder).build)

    /**
     * @param dynamicDetectionRule Configure to use ML-based dynamic thresholds. When used, degradedRule and unhealthyRule must not be set.
     * @return builder
     */
    inline def dynamicDetectionRule(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.DynamicDetectionRuleArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.EvaluationRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.DynamicDetectionRuleArgs.builder
      builder.dynamicDetectionRule(args(argsBuilder).build)

    /**
     * @param unhealthyRule Unhealthy rule with static threshold.
     * @return builder
     */
    inline def unhealthyRule(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.ThresholdRuleArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.EvaluationRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.ThresholdRuleArgs.builder
      builder.unhealthyRule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudhealth.inputs.HealthModelPropertiesArgs.Builder)
    /**
     * @param discovery Configure to automatically discover entities from a given scope, such as a Service Group. The discovered entities will be linked to the root entity of the health model.
     * @return builder
     */
    inline def discovery(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.ModelDiscoverySettingsArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.HealthModelPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.ModelDiscoverySettingsArgs.builder
      builder.discovery(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudhealth.inputs.LogAnalyticsQuerySignalDefinitionPropertiesArgs.Builder)
    /**
     * @param evaluationRules Evaluation rules for the signal definition
     * @return builder
     */
    inline def evaluationRules(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.EvaluationRuleArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.LogAnalyticsQuerySignalDefinitionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.EvaluationRuleArgs.builder
      builder.evaluationRules(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudhealth.inputs.LogAnalyticsSignalGroupArgs.Builder)
    /**
     * @param signalAssignments Signal definitions which are assigned to this signal group. All assignments are combined with an OR operator.
     * @return builder
     */
    inline def signalAssignments(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.SignalAssignmentArgs.Builder]*):
        com.pulumi.azurenative.cloudhealth.inputs.LogAnalyticsSignalGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.SignalAssignmentArgs.builder
      builder.signalAssignments(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cloudhealth.inputs.PrometheusMetricsSignalDefinitionPropertiesArgs.Builder)
    /**
     * @param evaluationRules Evaluation rules for the signal definition
     * @return builder
     */
    inline def evaluationRules(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.EvaluationRuleArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.PrometheusMetricsSignalDefinitionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.EvaluationRuleArgs.builder
      builder.evaluationRules(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudhealth.inputs.ResourceMetricSignalDefinitionPropertiesArgs.Builder)
    /**
     * @param evaluationRules Evaluation rules for the signal definition
     * @return builder
     */
    inline def evaluationRules(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.EvaluationRuleArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.ResourceMetricSignalDefinitionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.EvaluationRuleArgs.builder
      builder.evaluationRules(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cloudhealth.inputs.SignalGroupArgs.Builder)
    /**
     * @param azureLogAnalytics Log Analytics Signal Group
     * @return builder
     */
    inline def azureLogAnalytics(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.LogAnalyticsSignalGroupArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.SignalGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.LogAnalyticsSignalGroupArgs.builder
      builder.azureLogAnalytics(args(argsBuilder).build)

    /**
     * @param azureMonitorWorkspace Azure Monitor Workspace Signal Group
     * @return builder
     */
    inline def azureMonitorWorkspace(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.AzureMonitorWorkspaceSignalGroupArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.SignalGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.AzureMonitorWorkspaceSignalGroupArgs.builder
      builder.azureMonitorWorkspace(args(argsBuilder).build)

    /**
     * @param azureResource Azure Resource Signal Group
     * @return builder
     */
    inline def azureResource(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.AzureResourceSignalGroupArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.SignalGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.AzureResourceSignalGroupArgs.builder
      builder.azureResource(args(argsBuilder).build)

    /**
     * @param dependencies Settings for dependency signals to control how the health state of child entities influences the health state of the parent entity.
     * @return builder
     */
    inline def dependencies(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.DependenciesSignalGroupArgs.Builder]):
        com.pulumi.azurenative.cloudhealth.inputs.SignalGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.DependenciesSignalGroupArgs.builder
      builder.dependencies(args(argsBuilder).build)
