package org.ukiba.ko_pulumi
package azurenative

object monitor_ext:
  extension (builder: com.pulumi.azurenative.monitor.ActionGroupArgs.Builder)
    /**
     * @param armRoleReceivers The list of ARM role receivers that are part of this action group. Roles are Azure RBAC roles and only built-in roles are supported.
     * @return builder
     */
    inline def armRoleReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ArmRoleReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.ActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ArmRoleReceiverArgs.builder
      builder.armRoleReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param automationRunbookReceivers The list of AutomationRunbook receivers that are part of this action group.
     * @return builder
     */
    inline def automationRunbookReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AutomationRunbookReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.ActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.AutomationRunbookReceiverArgs.builder
      builder.automationRunbookReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param azureAppPushReceivers The list of AzureAppPush receivers that are part of this action group.
     * @return builder
     */
    inline def azureAppPushReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MicrosoftCommonAzureAppPushReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.ActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.MicrosoftCommonAzureAppPushReceiverArgs.builder
      builder.azureAppPushReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param azureFunctionReceivers The list of azure function receivers that are part of this action group.
     * @return builder
     */
    inline def azureFunctionReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AzureFunctionReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.ActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.AzureFunctionReceiverArgs.builder
      builder.azureFunctionReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param emailReceivers The list of email receivers that are part of this action group.
     * @return builder
     */
    inline def emailReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MicrosoftCommonEmailReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.ActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.MicrosoftCommonEmailReceiverArgs.builder
      builder.emailReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param eventHubReceivers The list of event hub receivers that are part of this action group.
     * @return builder
     */
    inline def eventHubReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.EventHubReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.ActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.EventHubReceiverArgs.builder
      builder.eventHubReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.monitor.ActionGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param incidentReceivers The list of incident receivers that are part of this action group.
     * @return builder
     */
    inline def incidentReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.IncidentReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.ActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.IncidentReceiverArgs.builder
      builder.incidentReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param itsmReceivers The list of ITSM receivers that are part of this action group.
     * @return builder
     */
    inline def itsmReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ItsmReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.ActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ItsmReceiverArgs.builder
      builder.itsmReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param logicAppReceivers The list of logic app receivers that are part of this action group.
     * @return builder
     */
    inline def logicAppReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.LogicAppReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.ActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.LogicAppReceiverArgs.builder
      builder.logicAppReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param smsReceivers The list of SMS receivers that are part of this action group.
     * @return builder
     */
    inline def smsReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MicrosoftCommonSmsReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.ActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.MicrosoftCommonSmsReceiverArgs.builder
      builder.smsReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param voiceReceivers The list of voice receivers that are part of this action group.
     * @return builder
     */
    inline def voiceReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MicrosoftCommonVoiceReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.ActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.MicrosoftCommonVoiceReceiverArgs.builder
      builder.voiceReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param webhookReceivers The list of webhook receivers that are part of this action group.
     * @return builder
     */
    inline def webhookReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.WebhookReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.ActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.WebhookReceiverArgs.builder
      builder.webhookReceivers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.ActivityLogAlertArgs.Builder)
    /**
     * @param actions The actions that will activate when the condition is met.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ActionListArgs.Builder]):
        com.pulumi.azurenative.monitor.ActivityLogAlertArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ActionListArgs.builder
      builder.actions(args(argsBuilder).build)

    /**
     * @param condition The condition that will cause this alert to activate.
     * @return builder
     */
    inline def condition(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AlertRuleAllOfConditionArgs.Builder]):
        com.pulumi.azurenative.monitor.ActivityLogAlertArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.AlertRuleAllOfConditionArgs.builder
      builder.condition(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.AuthenticationSettingArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ManagedIdentityAuthenticationSettingPropertiesArgs.Builder]):
        com.pulumi.azurenative.monitor.AuthenticationSettingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ManagedIdentityAuthenticationSettingPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.AutoscaleSettingArgs.Builder)
    /**
     * @param notifications the collection of notifications.
     * @return builder
     */
    inline def notifications(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AutoscaleNotificationArgs.Builder]*):
        com.pulumi.azurenative.monitor.AutoscaleSettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.AutoscaleNotificationArgs.builder
      builder.notifications(args.map(_(argsBuilder).build)*)

    /**
     * @param predictiveAutoscalePolicy the predictive autoscale policy mode.
     * @return builder
     */
    inline def predictiveAutoscalePolicy(args: Endofunction[com.pulumi.azurenative.monitor.inputs.PredictiveAutoscalePolicyArgs.Builder]):
        com.pulumi.azurenative.monitor.AutoscaleSettingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.PredictiveAutoscalePolicyArgs.builder
      builder.predictiveAutoscalePolicy(args(argsBuilder).build)

    /**
     * @param profiles the collection of automatic scaling profiles that specify different scaling parameters for different time periods. A maximum of 20 profiles can be specified.
     * @return builder
     */
    inline def profiles(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AutoscaleProfileArgs.Builder]*):
        com.pulumi.azurenative.monitor.AutoscaleSettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.AutoscaleProfileArgs.builder
      builder.profiles(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.DataCollectionEndpointArgs.Builder)
    /**
     * @param identity Managed service identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DataCollectionEndpointResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.monitor.DataCollectionEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.DataCollectionEndpointResourceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkAcls Network access control rules for the endpoints.
     * @return builder
     */
    inline def networkAcls(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DataCollectionEndpointNetworkAclsArgs.Builder]):
        com.pulumi.azurenative.monitor.DataCollectionEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.DataCollectionEndpointNetworkAclsArgs.builder
      builder.networkAcls(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.DataCollectionRuleArgs.Builder)
    /**
     * @param dataFlows The specification of data flows.
     * @return builder
     */
    inline def dataFlows(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DataFlowArgs.Builder]*):
        com.pulumi.azurenative.monitor.DataCollectionRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.DataFlowArgs.builder
      builder.dataFlows(args.map(_(argsBuilder).build)*)

    /**
     * @param dataSources The specification of data sources.
     * This property is optional and can be omitted if the rule is meant to be used via direct calls to the provisioned endpoint.
     * @return builder
     */
    inline def dataSources(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDataSourcesArgs.Builder]):
        com.pulumi.azurenative.monitor.DataCollectionRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDataSourcesArgs.builder
      builder.dataSources(args(argsBuilder).build)

    /**
     * @param destinations The specification of destinations.
     * @return builder
     */
    inline def destinations(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDestinationsArgs.Builder]):
        com.pulumi.azurenative.monitor.DataCollectionRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDestinationsArgs.builder
      builder.destinations(args(argsBuilder).build)

    /**
     * @param identity Managed service identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DataCollectionRuleResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.monitor.DataCollectionRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.DataCollectionRuleResourceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param streamDeclarations Declaration of custom streams used in this rule.
     * @return builder
     */
    inline def streamDeclarations(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.monitor.inputs.StreamDeclarationArgs.Builder, com.pulumi.azurenative.monitor.inputs.StreamDeclarationArgs]]):
        com.pulumi.azurenative.monitor.DataCollectionRuleArgs.Builder =
      builder.streamDeclarations(entries(MapEntries.empty(args => args(com.pulumi.azurenative.monitor.inputs.StreamDeclarationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.monitor.DiagnosticSettingArgs.Builder)
    /**
     * @param logs The list of logs settings.
     * @return builder
     */
    inline def logs(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DiagnosticsLogSettingsArgs.Builder]*):
        com.pulumi.azurenative.monitor.DiagnosticSettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.DiagnosticsLogSettingsArgs.builder
      builder.logs(args.map(_(argsBuilder).build)*)

    /**
     * @param metrics The list of metric settings.
     * @return builder
     */
    inline def metrics(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DiagnosticsMetricSettingsArgs.Builder]*):
        com.pulumi.azurenative.monitor.DiagnosticSettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.DiagnosticsMetricSettingsArgs.builder
      builder.metrics(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.EntityArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.monitor.inputs.EntityPropertiesArgs.Builder]):
        com.pulumi.azurenative.monitor.EntityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.EntityPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.HealthModelArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.monitor.HealthModelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.monitor.inputs.HealthModelPropertiesArgs.Builder]):
        com.pulumi.azurenative.monitor.HealthModelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.HealthModelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.IssueArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.monitor.inputs.IssuePropertiesArgs.Builder]):
        com.pulumi.azurenative.monitor.IssueArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.IssuePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.ManagementGroupDiagnosticSettingArgs.Builder)
    /**
     * @param logs The list of logs settings.
     * @return builder
     */
    inline def logs(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ManagementGroupLogSettingsArgs.Builder]*):
        com.pulumi.azurenative.monitor.ManagementGroupDiagnosticSettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ManagementGroupLogSettingsArgs.builder
      builder.logs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.MetricAlertArgs.Builder)
    /**
     * @param actions the array of actions that are performed when the alert rule becomes active, and when an alert condition is resolved.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MetricAlertActionArgs.Builder]*):
        com.pulumi.azurenative.monitor.MetricAlertArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.MetricAlertActionArgs.builder
      builder.actions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.PipelineGroupArgs.Builder)
    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.monitor.PipelineGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.monitor.inputs.PipelineGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.monitor.PipelineGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.PipelineGroupPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.monitor.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.monitor.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.PrivateLinkScopeArgs.Builder)
    /**
     * @param accessModeSettings Access mode settings
     * @return builder
     */
    inline def accessModeSettings(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AccessModeSettingsArgs.Builder]):
        com.pulumi.azurenative.monitor.PrivateLinkScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.AccessModeSettingsArgs.builder
      builder.accessModeSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.RelationshipArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.monitor.inputs.RelationshipPropertiesArgs.Builder]):
        com.pulumi.azurenative.monitor.RelationshipArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.RelationshipPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.ScheduledQueryRuleArgs.Builder)
    /**
     * @param actions Actions to invoke when the alert fires.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ActionsArgs.Builder]):
        com.pulumi.azurenative.monitor.ScheduledQueryRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ActionsArgs.builder
      builder.actions(args(argsBuilder).build)

    /**
     * @param criteria The rule criteria that defines the conditions of the scheduled query rule.
     * @return builder
     */
    inline def criteria(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ScheduledQueryRuleCriteriaArgs.Builder]):
        com.pulumi.azurenative.monitor.ScheduledQueryRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ScheduledQueryRuleCriteriaArgs.builder
      builder.criteria(args(argsBuilder).build)

    /**
     * @param identity The identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.monitor.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.monitor.ScheduledQueryRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param resolveConfiguration Defines the configuration for resolving fired alerts. Relevant only for rules of kinds LogAlert and SimpleLogAlert.
     * @return builder
     */
    inline def resolveConfiguration(args: Endofunction[com.pulumi.azurenative.monitor.inputs.RuleResolveConfigurationArgs.Builder]):
        com.pulumi.azurenative.monitor.ScheduledQueryRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.RuleResolveConfigurationArgs.builder
      builder.resolveConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.SliArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.monitor.SliArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SliResourceArgs.Builder]):
        com.pulumi.azurenative.monitor.SliArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.SliResourceArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.SubscriptionDiagnosticSettingArgs.Builder)
    /**
     * @param logs The list of logs settings.
     * @return builder
     */
    inline def logs(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SubscriptionLogSettingsArgs.Builder]*):
        com.pulumi.azurenative.monitor.SubscriptionDiagnosticSettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.SubscriptionLogSettingsArgs.builder
      builder.logs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.TenantActionGroupArgs.Builder)
    /**
     * @param azureAppPushReceivers The list of AzureAppPush receivers that are part of this tenant action group.
     * @return builder
     */
    inline def azureAppPushReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MicrosoftCommonAzureAppPushReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.TenantActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.MicrosoftCommonAzureAppPushReceiverArgs.builder
      builder.azureAppPushReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param emailReceivers The list of email receivers that are part of this tenant action group.
     * @return builder
     */
    inline def emailReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MicrosoftCommonEmailReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.TenantActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.MicrosoftCommonEmailReceiverArgs.builder
      builder.emailReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param smsReceivers The list of SMS receivers that are part of this tenant action group.
     * @return builder
     */
    inline def smsReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MicrosoftCommonSmsReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.TenantActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.MicrosoftCommonSmsReceiverArgs.builder
      builder.smsReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param voiceReceivers The list of voice receivers that are part of this tenant action group.
     * @return builder
     */
    inline def voiceReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MicrosoftCommonVoiceReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.TenantActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.MicrosoftCommonVoiceReceiverArgs.builder
      builder.voiceReceivers(args.map(_(argsBuilder).build)*)

    /**
     * @param webhookReceivers The list of webhook receivers that are part of this tenant action group.
     * @return builder
     */
    inline def webhookReceivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.WebhookReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.TenantActionGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.WebhookReceiverArgs.builder
      builder.webhookReceivers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.AccessModeSettingsArgs.Builder)
    /**
     * @param exclusions List of exclusions that override the default access mode settings for specific private endpoint connections.
     * @return builder
     */
    inline def exclusions(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AccessModeSettingsExclusionArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.AccessModeSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.AccessModeSettingsExclusionArgs.builder
      builder.exclusions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.ActionListArgs.Builder)
    /**
     * @param actionGroups The list of the Action Groups.
     * @return builder
     */
    inline def actionGroups(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ActionGroupArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.ActionListArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ActionGroupArgs.builder
      builder.actionGroups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.AlertRuleAllOfConditionArgs.Builder)
    /**
     * @param allOf The list of Activity Log Alert rule conditions.
     * @return builder
     */
    inline def allOf(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AlertRuleAnyOfOrLeafConditionArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.AlertRuleAllOfConditionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.AlertRuleAnyOfOrLeafConditionArgs.builder
      builder.allOf(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.AlertRuleAnyOfOrLeafConditionArgs.Builder)
    /**
     * @param anyOf An Activity Log Alert rule condition that is met when at least one of its member leaf conditions are met.
     * @return builder
     */
    inline def anyOf(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AlertRuleLeafConditionArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.AlertRuleAnyOfOrLeafConditionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.AlertRuleLeafConditionArgs.builder
      builder.anyOf(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.AutoscaleNotificationArgs.Builder)
    /**
     * @param email the email notification.
     * @return builder
     */
    inline def email(args: Endofunction[com.pulumi.azurenative.monitor.inputs.EmailNotificationArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.AutoscaleNotificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.EmailNotificationArgs.builder
      builder.email(args(argsBuilder).build)

    /**
     * @param webhooks the collection of webhook notifications.
     * @return builder
     */
    inline def webhooks(args: Endofunction[com.pulumi.azurenative.monitor.inputs.WebhookNotificationArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.AutoscaleNotificationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.WebhookNotificationArgs.builder
      builder.webhooks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.AutoscaleProfileArgs.Builder)
    /**
     * @param capacity the number of instances that can be used during this profile.
     * @return builder
     */
    inline def capacity(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ScaleCapacityArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.AutoscaleProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ScaleCapacityArgs.builder
      builder.capacity(args(argsBuilder).build)

    /**
     * @param fixedDate the specific date-time for the profile. This element is not used if the Recurrence element is used.
     * @return builder
     */
    inline def fixedDate(args: Endofunction[com.pulumi.azurenative.monitor.inputs.TimeWindowArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.AutoscaleProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.TimeWindowArgs.builder
      builder.fixedDate(args(argsBuilder).build)

    /**
     * @param recurrence the repeating times at which this profile begins. This element is not used if the FixedDate element is used.
     * @return builder
     */
    inline def recurrence(args: Endofunction[com.pulumi.azurenative.monitor.inputs.RecurrenceArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.AutoscaleProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.RecurrenceArgs.builder
      builder.recurrence(args(argsBuilder).build)

    /**
     * @param rules the collection of rules that provide the triggers and parameters for the scaling action. A maximum of 10 rules can be specified.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ScaleRuleArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.AutoscaleProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ScaleRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.AzureMonitorWorkspaceLogsApiConfigArgs.Builder)
    /**
     * @param schema The schema mapping for incoming data.
     * @return builder
     */
    inline def schema(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SchemaMapArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.AzureMonitorWorkspaceLogsApiConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.SchemaMapArgs.builder
      builder.schema(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.AzureMonitorWorkspaceLogsExporterArgs.Builder)
    /**
     * @param api API configurations for Azure Monitor workspace exporter.
     * @return builder
     */
    inline def api(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AzureMonitorWorkspaceLogsApiConfigArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.AzureMonitorWorkspaceLogsExporterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.AzureMonitorWorkspaceLogsApiConfigArgs.builder
      builder.api(args(argsBuilder).build)

    /**
     * @param cache Cache configurations.
     * @return builder
     */
    inline def cache(args: Endofunction[com.pulumi.azurenative.monitor.inputs.CacheConfigurationArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.AzureMonitorWorkspaceLogsExporterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.CacheConfigurationArgs.builder
      builder.cache(args(argsBuilder).build)

    /**
     * @param concurrency Concurrency configuration for the exporter.
     * @return builder
     */
    inline def concurrency(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ConcurrencyConfigurationArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.AzureMonitorWorkspaceLogsExporterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ConcurrencyConfigurationArgs.builder
      builder.concurrency(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.AzureMonitorWorkspaceSignalGroupArgs.Builder)
    /**
     * @param signalAssignments Signal definitions which are assigned to this signal group. All assignments are combined with an OR operator.
     * @return builder
     */
    inline def signalAssignments(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SignalAssignmentArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.AzureMonitorWorkspaceSignalGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.SignalAssignmentArgs.builder
      builder.signalAssignments(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.AzureResourceSignalGroupArgs.Builder)
    /**
     * @param signalAssignments Signal definitions which are assigned to this signal group. All assignments are combined with an OR operator.
     * @return builder
     */
    inline def signalAssignments(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SignalAssignmentArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.AzureResourceSignalGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.SignalAssignmentArgs.builder
      builder.signalAssignments(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.BaselinePropertiesArgs.Builder)
    /**
     * @param baseline Defines the baseline target, which is compared against the SLI value to determine compliance.
     * @return builder
     */
    inline def baseline(args: Endofunction[com.pulumi.azurenative.monitor.inputs.BaselineArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.BaselinePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.BaselineArgs.builder
      builder.baseline(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.ConditionArgs.Builder)
    /**
     * @param dimensions List of Dimensions conditions. Relevant only for rules of the kind LogAlert and LogToMetric.
     * @return builder
     */
    inline def dimensions(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DimensionArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.ConditionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.DimensionArgs.builder
      builder.dimensions(args.map(_(argsBuilder).build)*)

    /**
     * @param failingPeriods The minimum number of violations required within the selected lookback time window required to raise an alert. Relevant only for rules of the kind LogAlert.
     * @return builder
     */
    inline def failingPeriods(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ConditionFailingPeriodsArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.ConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ConditionFailingPeriodsArgs.builder
      builder.failingPeriods(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDataSourcesArgs.Builder)
    /**
     * @param dataImports Specifications of pull based data sources
     * @return builder
     */
    inline def dataImports(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DataSourcesSpecDataImportsArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDataSourcesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.DataSourcesSpecDataImportsArgs.builder
      builder.dataImports(args(argsBuilder).build)

    /**
     * @param extensions The list of Azure VM extension data source configurations.
     * @return builder
     */
    inline def extensions(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ExtensionDataSourceArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDataSourcesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ExtensionDataSourceArgs.builder
      builder.extensions(args.map(_(argsBuilder).build)*)

    /**
     * @param iisLogs The list of IIS logs source configurations.
     * @return builder
     */
    inline def iisLogs(args: Endofunction[com.pulumi.azurenative.monitor.inputs.IisLogsDataSourceArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDataSourcesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.IisLogsDataSourceArgs.builder
      builder.iisLogs(args.map(_(argsBuilder).build)*)

    /**
     * @param logFiles The list of Log files source configurations.
     * @return builder
     */
    inline def logFiles(args: Endofunction[com.pulumi.azurenative.monitor.inputs.LogFilesDataSourceArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDataSourcesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.LogFilesDataSourceArgs.builder
      builder.logFiles(args.map(_(argsBuilder).build)*)

    /**
     * @param performanceCounters The list of performance counter data source configurations.
     * @return builder
     */
    inline def performanceCounters(args: Endofunction[com.pulumi.azurenative.monitor.inputs.PerfCounterDataSourceArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDataSourcesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.PerfCounterDataSourceArgs.builder
      builder.performanceCounters(args.map(_(argsBuilder).build)*)

    /**
     * @param platformTelemetry The list of platform telemetry configurations
     * @return builder
     */
    inline def platformTelemetry(args: Endofunction[com.pulumi.azurenative.monitor.inputs.PlatformTelemetryDataSourceArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDataSourcesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.PlatformTelemetryDataSourceArgs.builder
      builder.platformTelemetry(args.map(_(argsBuilder).build)*)

    /**
     * @param prometheusForwarder The list of Prometheus forwarder data source configurations.
     * @return builder
     */
    inline def prometheusForwarder(args: Endofunction[com.pulumi.azurenative.monitor.inputs.PrometheusForwarderDataSourceArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDataSourcesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.PrometheusForwarderDataSourceArgs.builder
      builder.prometheusForwarder(args.map(_(argsBuilder).build)*)

    /**
     * @param syslog The list of Syslog data source configurations.
     * @return builder
     */
    inline def syslog(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SyslogDataSourceArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDataSourcesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.SyslogDataSourceArgs.builder
      builder.syslog(args.map(_(argsBuilder).build)*)

    /**
     * @param windowsEventLogs The list of Windows Event Log data source configurations.
     * @return builder
     */
    inline def windowsEventLogs(args: Endofunction[com.pulumi.azurenative.monitor.inputs.WindowsEventLogDataSourceArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDataSourcesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.WindowsEventLogDataSourceArgs.builder
      builder.windowsEventLogs(args.map(_(argsBuilder).build)*)

    /**
     * @param windowsFirewallLogs The list of Windows Firewall logs source configurations.
     * @return builder
     */
    inline def windowsFirewallLogs(args: Endofunction[com.pulumi.azurenative.monitor.inputs.WindowsFirewallLogsDataSourceArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDataSourcesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.WindowsFirewallLogsDataSourceArgs.builder
      builder.windowsFirewallLogs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDestinationsArgs.Builder)
    /**
     * @param azureMonitorMetrics Azure Monitor Metrics destination.
     * @return builder
     */
    inline def azureMonitorMetrics(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DestinationsSpecAzureMonitorMetricsArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDestinationsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.DestinationsSpecAzureMonitorMetricsArgs.builder
      builder.azureMonitorMetrics(args(argsBuilder).build)

    /**
     * @param eventHubs List of Event Hubs destinations.
     * @return builder
     */
    inline def eventHubs(args: Endofunction[com.pulumi.azurenative.monitor.inputs.EventHubDestinationArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDestinationsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.EventHubDestinationArgs.builder
      builder.eventHubs(args.map(_(argsBuilder).build)*)

    /**
     * @param eventHubsDirect List of Event Hubs Direct destinations.
     * @return builder
     */
    inline def eventHubsDirect(args: Endofunction[com.pulumi.azurenative.monitor.inputs.EventHubDirectDestinationArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDestinationsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.EventHubDirectDestinationArgs.builder
      builder.eventHubsDirect(args.map(_(argsBuilder).build)*)

    /**
     * @param logAnalytics List of Log Analytics destinations.
     * @return builder
     */
    inline def logAnalytics(args: Endofunction[com.pulumi.azurenative.monitor.inputs.LogAnalyticsDestinationArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDestinationsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.LogAnalyticsDestinationArgs.builder
      builder.logAnalytics(args.map(_(argsBuilder).build)*)

    /**
     * @param monitoringAccounts List of monitoring account destinations.
     * @return builder
     */
    inline def monitoringAccounts(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MonitoringAccountDestinationArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDestinationsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.MonitoringAccountDestinationArgs.builder
      builder.monitoringAccounts(args.map(_(argsBuilder).build)*)

    /**
     * @param storageAccounts List of storage accounts destinations.
     * @return builder
     */
    inline def storageAccounts(args: Endofunction[com.pulumi.azurenative.monitor.inputs.StorageBlobDestinationArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDestinationsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.StorageBlobDestinationArgs.builder
      builder.storageAccounts(args.map(_(argsBuilder).build)*)

    /**
     * @param storageBlobsDirect List of Storage Blob Direct destinations. To be used only for sending data directly to store from the agent.
     * @return builder
     */
    inline def storageBlobsDirect(args: Endofunction[com.pulumi.azurenative.monitor.inputs.StorageBlobDestinationArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDestinationsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.StorageBlobDestinationArgs.builder
      builder.storageBlobsDirect(args.map(_(argsBuilder).build)*)

    /**
     * @param storageTablesDirect List of Storage Table Direct destinations.
     * @return builder
     */
    inline def storageTablesDirect(args: Endofunction[com.pulumi.azurenative.monitor.inputs.StorageTableDestinationArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DataCollectionRuleDestinationsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.StorageTableDestinationArgs.builder
      builder.storageTablesDirect(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.DataSourcesSpecDataImportsArgs.Builder)
    /**
     * @param eventHub Definition of Event Hub configuration.
     * @return builder
     */
    inline def eventHub(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DataImportSourcesEventHubArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.DataSourcesSpecDataImportsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.DataImportSourcesEventHubArgs.builder
      builder.eventHub(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.DiagnosticsLogSettingsArgs.Builder)
    /**
     * @param retentionPolicy the retention policy for this log.
     * @return builder
     */
    inline def retentionPolicy(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MicrosoftCommonRetentionPolicyArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.DiagnosticsLogSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.MicrosoftCommonRetentionPolicyArgs.builder
      builder.retentionPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.DiagnosticsMetricSettingsArgs.Builder)
    /**
     * @param retentionPolicy the retention policy for this category.
     * @return builder
     */
    inline def retentionPolicy(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MicrosoftCommonRetentionPolicyArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.DiagnosticsMetricSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.MicrosoftCommonRetentionPolicyArgs.builder
      builder.retentionPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.DynamicMetricCriteriaArgs.Builder)
    /**
     * @param dimensions List of dimension conditions.
     * @return builder
     */
    inline def dimensions(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MetricDimensionArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.DynamicMetricCriteriaArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.MetricDimensionArgs.builder
      builder.dimensions(args.map(_(argsBuilder).build)*)

    /**
     * @param failingPeriods The minimum number of violations required within the selected lookback time window required to raise an alert.
     * @return builder
     */
    inline def failingPeriods(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DynamicThresholdFailingPeriodsArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.DynamicMetricCriteriaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.DynamicThresholdFailingPeriodsArgs.builder
      builder.failingPeriods(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.EntityAlertsArgs.Builder)
    /**
     * @param degraded Alert to be triggered on state change to degraded
     * @return builder
     */
    inline def degraded(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AlertConfigurationArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.EntityAlertsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.AlertConfigurationArgs.builder
      builder.degraded(args(argsBuilder).build)

    /**
     * @param unhealthy Alert to be triggered on state change to unhealthy
     * @return builder
     */
    inline def unhealthy(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AlertConfigurationArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.EntityAlertsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.AlertConfigurationArgs.builder
      builder.unhealthy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.EntityPropertiesArgs.Builder)
    /**
     * @param alerts Alert configuration for this entity
     * @return builder
     */
    inline def alerts(args: Endofunction[com.pulumi.azurenative.monitor.inputs.EntityAlertsArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.EntityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.EntityAlertsArgs.builder
      builder.alerts(args(argsBuilder).build)

    /**
     * @param canvasPosition Positioning of the entity on the model canvas
     * @return builder
     */
    inline def canvasPosition(args: Endofunction[com.pulumi.azurenative.monitor.inputs.EntityCoordinatesArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.EntityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.EntityCoordinatesArgs.builder
      builder.canvasPosition(args(argsBuilder).build)

    /**
     * @param icon Visual icon definition. If not set, a default icon is used.
     * @return builder
     */
    inline def icon(args: Endofunction[com.pulumi.azurenative.monitor.inputs.IconDefinitionArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.EntityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.IconDefinitionArgs.builder
      builder.icon(args(argsBuilder).build)

    /**
     * @param signals Signal groups which are assigned to this entity
     * @return builder
     */
    inline def signals(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SignalGroupArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.EntityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.SignalGroupArgs.builder
      builder.signals(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.EvaluationRuleArgs.Builder)
    /**
     * @param degradedRule Degraded rule with static threshold. When used, dynamicDetectionRule must not be set.
     * @return builder
     */
    inline def degradedRule(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ThresholdRuleArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.EvaluationRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ThresholdRuleArgs.builder
      builder.degradedRule(args(argsBuilder).build)

    /**
     * @param dynamicDetectionRule Configure to use ML-based dynamic thresholds. When used, degradedRule and unhealthyRule must not be set.
     * @return builder
     */
    inline def dynamicDetectionRule(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DynamicDetectionRuleArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.EvaluationRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.DynamicDetectionRuleArgs.builder
      builder.dynamicDetectionRule(args(argsBuilder).build)

    /**
     * @param unhealthyRule Unhealthy rule with static threshold. When used, dynamicDetectionRule must not be set.
     * @return builder
     */
    inline def unhealthyRule(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ThresholdRuleArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.EvaluationRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ThresholdRuleArgs.builder
      builder.unhealthyRule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.ExporterArgs.Builder)
    /**
     * @param azureMonitorWorkspaceLogs Azure Monitor Workspace Logs specific configurations.
     * @return builder
     */
    inline def azureMonitorWorkspaceLogs(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AzureMonitorWorkspaceLogsExporterArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.ExporterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.AzureMonitorWorkspaceLogsExporterArgs.builder
      builder.azureMonitorWorkspaceLogs(args(argsBuilder).build)

    /**
     * @param tcp TCP based exporter. Used for pipelineGroup exporter.
     * @return builder
     */
    inline def tcp(args: Endofunction[com.pulumi.azurenative.monitor.inputs.TcpExporterArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.ExporterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.TcpExporterArgs.builder
      builder.tcp(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.HealthModelPropertiesArgs.Builder)
    /**
     * @param discovery Configure to automatically discover entities from a given scope, such as a Service Group. The discovered entities will be linked to the root entity of the health model.
     * @return builder
     */
    inline def discovery(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ModelDiscoverySettingsArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.HealthModelPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ModelDiscoverySettingsArgs.builder
      builder.discovery(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.IncidentReceiverArgs.Builder)
    /**
     * @param connection The incident service connection
     * @return builder
     */
    inline def connection(args: Endofunction[com.pulumi.azurenative.monitor.inputs.IncidentServiceConnectionArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.IncidentReceiverArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.IncidentServiceConnectionArgs.builder
      builder.connection(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.JsonArrayMapperArgs.Builder)
    /**
     * @param destinationField Define a destination field to which the parsed output will be written. The output is a map, it&#39;s keys is the given keys array and the matching values are the parsed json array elements.
     * @return builder
     */
    inline def destinationField(args: Endofunction[com.pulumi.azurenative.monitor.inputs.JsonMapperDestinationFieldArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.JsonArrayMapperArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.JsonMapperDestinationFieldArgs.builder
      builder.destinationField(args(argsBuilder).build)

    /**
     * @param sourceField Define a source field from which a json array will be read and parsed to it&#39;s elements. The number of elements in the json array is expected to be the same as the length of keys.
     * @return builder
     */
    inline def sourceField(args: Endofunction[com.pulumi.azurenative.monitor.inputs.JsonMapperSourceFieldArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.JsonArrayMapperArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.JsonMapperSourceFieldArgs.builder
      builder.sourceField(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.LogAnalyticsQuerySignalDefinitionPropertiesArgs.Builder)
    /**
     * @param evaluationRules Evaluation rules for the signal definition
     * @return builder
     */
    inline def evaluationRules(args: Endofunction[com.pulumi.azurenative.monitor.inputs.EvaluationRuleArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.LogAnalyticsQuerySignalDefinitionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.EvaluationRuleArgs.builder
      builder.evaluationRules(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.LogAnalyticsSignalGroupArgs.Builder)
    /**
     * @param signalAssignments Signal definitions which are assigned to this signal group. All assignments are combined with an OR operator.
     * @return builder
     */
    inline def signalAssignments(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SignalAssignmentArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.LogAnalyticsSignalGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.SignalAssignmentArgs.builder
      builder.signalAssignments(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.LogFilesDataSourceArgs.Builder)
    /**
     * @param settings The log files specific settings.
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.monitor.inputs.LogFilesDataSourceSettingsArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.LogFilesDataSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.LogFilesDataSourceSettingsArgs.builder
      builder.settings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.LogFilesDataSourceSettingsArgs.Builder)
    /**
     * @param text Text settings
     * @return builder
     */
    inline def text(args: Endofunction[com.pulumi.azurenative.monitor.inputs.LogFileSettingsTextArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.LogFilesDataSourceSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.LogFileSettingsTextArgs.builder
      builder.text(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.MetricAlertSingleResourceMultipleMetricCriteriaArgs.Builder)
    /**
     * @param allOf The list of metric criteria for this &#39;all of&#39; operation.
     * @return builder
     */
    inline def allOf(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MetricCriteriaArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.MetricAlertSingleResourceMultipleMetricCriteriaArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.MetricCriteriaArgs.builder
      builder.allOf(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.MetricCriteriaArgs.Builder)
    /**
     * @param dimensions List of dimension conditions.
     * @return builder
     */
    inline def dimensions(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MetricDimensionArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.MetricCriteriaArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.MetricDimensionArgs.builder
      builder.dimensions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.MetricTriggerArgs.Builder)
    /**
     * @param dimensions List of dimension conditions. For example: [{&#34;DimensionName&#34;:&#34;AppName&#34;,&#34;Operator&#34;:&#34;Equals&#34;,&#34;Values&#34;:[&#34;App1&#34;]},{&#34;DimensionName&#34;:&#34;Deployment&#34;,&#34;Operator&#34;:&#34;Equals&#34;,&#34;Values&#34;:[&#34;default&#34;]}].
     * @return builder
     */
    inline def dimensions(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ScaleRuleMetricDimensionArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.MetricTriggerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ScaleRuleMetricDimensionArgs.builder
      builder.dimensions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.NetworkingConfigurationArgs.Builder)
    /**
     * @param routes Networking routes configuration.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.monitor.inputs.NetworkingRouteArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.NetworkingConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.NetworkingRouteArgs.builder
      builder.routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.PipelineGroupPropertiesArgs.Builder)
    /**
     * @param exporters The exporters specified for a pipeline group instance.
     * @return builder
     */
    inline def exporters(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ExporterArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.PipelineGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ExporterArgs.builder
      builder.exporters(args.map(_(argsBuilder).build)*)

    /**
     * @param networkingConfigurations Networking configurations for the pipeline group instance.
     * @return builder
     */
    inline def networkingConfigurations(args: Endofunction[com.pulumi.azurenative.monitor.inputs.NetworkingConfigurationArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.PipelineGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.NetworkingConfigurationArgs.builder
      builder.networkingConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param processors The processors specified for a pipeline group instance.
     * @return builder
     */
    inline def processors(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ProcessorArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.PipelineGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ProcessorArgs.builder
      builder.processors(args.map(_(argsBuilder).build)*)

    /**
     * @param receivers The receivers specified for a pipeline group instance.
     * @return builder
     */
    inline def receivers(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ReceiverArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.PipelineGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ReceiverArgs.builder
      builder.receivers(args.map(_(argsBuilder).build)*)

    /**
     * @param service The service section for a given pipeline group instance.
     * @return builder
     */
    inline def service(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ServiceArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.PipelineGroupPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ServiceArgs.builder
      builder.service(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.ProcessorArgs.Builder)
    /**
     * @param batch Batch processor configurations.
     * @return builder
     */
    inline def batch(args: Endofunction[com.pulumi.azurenative.monitor.inputs.BatchProcessorArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.ProcessorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.BatchProcessorArgs.builder
      builder.batch(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.PrometheusMetricsSignalDefinitionPropertiesArgs.Builder)
    /**
     * @param evaluationRules Evaluation rules for the signal definition
     * @return builder
     */
    inline def evaluationRules(args: Endofunction[com.pulumi.azurenative.monitor.inputs.EvaluationRuleArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.PrometheusMetricsSignalDefinitionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.EvaluationRuleArgs.builder
      builder.evaluationRules(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.ReceiverArgs.Builder)
    /**
     * @param otlp OTLP receiver configurations. This field is mandatory for OTLP and pipelineGroup receivers.
     * @return builder
     */
    inline def otlp(args: Endofunction[com.pulumi.azurenative.monitor.inputs.OtlpReceiverArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.ReceiverArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.OtlpReceiverArgs.builder
      builder.otlp(args(argsBuilder).build)

    /**
     * @param syslog Syslog configurations. This field is mandatory for syslog type receivers.
     * @return builder
     */
    inline def syslog(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SyslogReceiverArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.ReceiverArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.SyslogReceiverArgs.builder
      builder.syslog(args(argsBuilder).build)

    /**
     * @param udp UDP receiver configurations. This field is mandatory for UDP receivers.
     * @return builder
     */
    inline def udp(args: Endofunction[com.pulumi.azurenative.monitor.inputs.UdpReceiverArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.ReceiverArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.UdpReceiverArgs.builder
      builder.udp(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.RecurrenceArgs.Builder)
    /**
     * @param schedule the scheduling constraints for when the profile begins.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.monitor.inputs.RecurrentScheduleArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.RecurrenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.RecurrentScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.ResourceMetricSignalDefinitionPropertiesArgs.Builder)
    /**
     * @param evaluationRules Evaluation rules for the signal definition
     * @return builder
     */
    inline def evaluationRules(args: Endofunction[com.pulumi.azurenative.monitor.inputs.EvaluationRuleArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.ResourceMetricSignalDefinitionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.EvaluationRuleArgs.builder
      builder.evaluationRules(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.ScaleRuleArgs.Builder)
    /**
     * @param metricTrigger the trigger that results in a scaling action.
     * @return builder
     */
    inline def metricTrigger(args: Endofunction[com.pulumi.azurenative.monitor.inputs.MetricTriggerArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.ScaleRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.MetricTriggerArgs.builder
      builder.metricTrigger(args(argsBuilder).build)

    /**
     * @param scaleAction the parameters for the scaling action.
     * @return builder
     */
    inline def scaleAction(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ScaleActionArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.ScaleRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ScaleActionArgs.builder
      builder.scaleAction(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.ScheduledQueryRuleCriteriaArgs.Builder)
    /**
     * @param allOf A list of conditions to evaluate against the specified scopes
     * @return builder
     */
    inline def allOf(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ConditionArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.ScheduledQueryRuleCriteriaArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ConditionArgs.builder
      builder.allOf(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.SchemaMapArgs.Builder)
    /**
     * @param recordMap Record Map.
     * @return builder
     */
    inline def recordMap(args: Endofunction[com.pulumi.azurenative.monitor.inputs.RecordMapArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.SchemaMapArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.RecordMapArgs.builder
      builder.recordMap(args.map(_(argsBuilder).build)*)

    /**
     * @param resourceMap Resource Map captures information about the entity for which telemetry is recorded. For example, metrics exposed by a Kubernetes container can be linked to a resource that specifies the cluster, namespace, pod, and container name.Resource may capture an entire hierarchy of entity identification. It may describe the host in the cloud and specific container or an application running in the process.
     * @return builder
     */
    inline def resourceMap(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ResourceMapArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.SchemaMapArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ResourceMapArgs.builder
      builder.resourceMap(args.map(_(argsBuilder).build)*)

    /**
     * @param scopeMap A scope map is a logical unit of the application code with which the emitted telemetry can be associated.
     * @return builder
     */
    inline def scopeMap(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ScopeMapArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.SchemaMapArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ScopeMapArgs.builder
      builder.scopeMap(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.ServiceArgs.Builder)
    /**
     * @param persistence Persistence options to all pipelines in the instance.
     * @return builder
     */
    inline def persistence(args: Endofunction[com.pulumi.azurenative.monitor.inputs.PersistenceConfigurationsArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.ServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.PersistenceConfigurationsArgs.builder
      builder.persistence(args(argsBuilder).build)

    /**
     * @param pipelines Pipelines belonging to a given pipeline group.
     * @return builder
     */
    inline def pipelines(args: Endofunction[com.pulumi.azurenative.monitor.inputs.PipelineArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.ServiceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.PipelineArgs.builder
      builder.pipelines(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.SignalArgs.Builder)
    /**
     * @param signalSources Sources of metrics used for SLIs.
     * @return builder
     */
    inline def signalSources(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SignalSourceArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.SignalArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.SignalSourceArgs.builder
      builder.signalSources(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.SignalGroupArgs.Builder)
    /**
     * @param azureLogAnalytics Log Analytics Signal Group
     * @return builder
     */
    inline def azureLogAnalytics(args: Endofunction[com.pulumi.azurenative.monitor.inputs.LogAnalyticsSignalGroupArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.SignalGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.LogAnalyticsSignalGroupArgs.builder
      builder.azureLogAnalytics(args(argsBuilder).build)

    /**
     * @param azureMonitorWorkspace Azure Monitor Workspace Signal Group
     * @return builder
     */
    inline def azureMonitorWorkspace(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AzureMonitorWorkspaceSignalGroupArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.SignalGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.AzureMonitorWorkspaceSignalGroupArgs.builder
      builder.azureMonitorWorkspace(args(argsBuilder).build)

    /**
     * @param azureResource Azure Resource Signal Group
     * @return builder
     */
    inline def azureResource(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AzureResourceSignalGroupArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.SignalGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.AzureResourceSignalGroupArgs.builder
      builder.azureResource(args(argsBuilder).build)

    /**
     * @param dependencies Settings for dependency signals to control how the health state of child entities influences the health state of the parent entity.
     * @return builder
     */
    inline def dependencies(args: Endofunction[com.pulumi.azurenative.monitor.inputs.DependenciesSignalGroupArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.SignalGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.DependenciesSignalGroupArgs.builder
      builder.dependencies(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.SignalSourceArgs.Builder)
    /**
     * @param filters Filters applied to modify signal values.
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ConditionV1Args.Builder]*):
        com.pulumi.azurenative.monitor.inputs.SignalSourceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ConditionV1Args.builder
      builder.filters(args.map(_(argsBuilder).build)*)

    /**
     * @param spatialAggregation Defines how measurements are aggregated across multiple time series.
     * @return builder
     */
    inline def spatialAggregation(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SpatialAggregationArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.SignalSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.SpatialAggregationArgs.builder
      builder.spatialAggregation(args(argsBuilder).build)

    /**
     * @param temporalAggregation Defines how measurements are aggregated over a specific time window within the same time series.
     * @return builder
     */
    inline def temporalAggregation(args: Endofunction[com.pulumi.azurenative.monitor.inputs.TemporalAggregationArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.SignalSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.TemporalAggregationArgs.builder
      builder.temporalAggregation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.SliPropertiesArgs.Builder)
    /**
     * @param goodSignals Represents good signals used in request-based SLI calculations.
     * @return builder
     */
    inline def goodSignals(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SignalArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.SliPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.SignalArgs.builder
      builder.goodSignals(args(argsBuilder).build)

    /**
     * @param signals Signals used for window-based SLI calculations.
     * @return builder
     */
    inline def signals(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SignalArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.SliPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.SignalArgs.builder
      builder.signals(args(argsBuilder).build)

    /**
     * @param totalSignals Represents total signals used in request-based SLI calculations.
     * @return builder
     */
    inline def totalSignals(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SignalArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.SliPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.SignalArgs.builder
      builder.totalSignals(args(argsBuilder).build)

    /**
     * @param windowUptimeCriteria Defines the uptime criteria for window-based SLIs.
     * @return builder
     */
    inline def windowUptimeCriteria(args: Endofunction[com.pulumi.azurenative.monitor.inputs.WindowUptimeCriteriaArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.SliPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.WindowUptimeCriteriaArgs.builder
      builder.windowUptimeCriteria(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.SliResourceArgs.Builder)
    /**
     * @param baselineProperties Defines the SLO baseline associated with the SLI.
     * @return builder
     */
    inline def baselineProperties(args: Endofunction[com.pulumi.azurenative.monitor.inputs.BaselinePropertiesArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.SliResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.BaselinePropertiesArgs.builder
      builder.baselineProperties(args(argsBuilder).build)

    /**
     * @param destinationAmwAccounts Destination AMW accounts.
     * @return builder
     */
    inline def destinationAmwAccounts(args: Endofunction[com.pulumi.azurenative.monitor.inputs.AmwAccountArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.SliResourceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.AmwAccountArgs.builder
      builder.destinationAmwAccounts(args.map(_(argsBuilder).build)*)

    /**
     * @param sliProperties Defines the SLI properties associated with the SLI.
     * @return builder
     */
    inline def sliProperties(args: Endofunction[com.pulumi.azurenative.monitor.inputs.SliPropertiesArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.SliResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.SliPropertiesArgs.builder
      builder.sliProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.monitor.inputs.StreamDeclarationArgs.Builder)
    /**
     * @param columns List of columns used by data in this stream.
     * @return builder
     */
    inline def columns(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ColumnDefinitionArgs.Builder]*):
        com.pulumi.azurenative.monitor.inputs.StreamDeclarationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.monitor.inputs.ColumnDefinitionArgs.builder
      builder.columns(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.monitor.inputs.UdpReceiverArgs.Builder)
    /**
     * @param jsonArrayMapper Json array mapper - allows this udp receiver to parse a value from a given source field as a json array, match a key to each parsed value and output the key-value map to a given output field.
     * @return builder
     */
    inline def jsonArrayMapper(args: Endofunction[com.pulumi.azurenative.monitor.inputs.JsonArrayMapperArgs.Builder]):
        com.pulumi.azurenative.monitor.inputs.UdpReceiverArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.JsonArrayMapperArgs.builder
      builder.jsonArrayMapper(args(argsBuilder).build)
