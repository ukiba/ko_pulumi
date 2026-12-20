package org.ukiba.ko_pulumi
package azurenative

object datadog_ext:
  extension (builder: com.pulumi.azurenative.datadog.MonitorArgs.Builder)
    inline def identity(args: Endofunction[com.pulumi.azurenative.datadog.inputs.IdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.datadog.MonitorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.IdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Properties specific to the monitor resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datadog.inputs.MonitorPropertiesArgs.Builder]):
        com.pulumi.azurenative.datadog.MonitorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.MonitorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    inline def sku(args: Endofunction[com.pulumi.azurenative.datadog.inputs.ResourceSkuArgs.Builder]):
        com.pulumi.azurenative.datadog.MonitorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.ResourceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datadog.MonitoredSubscriptionArgs.Builder)
    /**
     * @param properties The request to update subscriptions needed to be monitored by the Datadog monitor resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datadog.inputs.SubscriptionListArgs.Builder]):
        com.pulumi.azurenative.datadog.MonitoredSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.SubscriptionListArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datadog.inputs.LogRulesArgs.Builder)
    /**
     * @param filteringTags List of filtering tags to be used for capturing logs. This only takes effect if SendResourceLogs flag is enabled. If empty, all resources will be captured. If only Exclude action is specified, the rules will apply to the list of all available resources. If Include actions are specified, the rules will only include resources with the associated tags.
     * @return builder
     */
    inline def filteringTags(args: Endofunction[com.pulumi.azurenative.datadog.inputs.FilteringTagArgs.Builder]*):
        com.pulumi.azurenative.datadog.inputs.LogRulesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datadog.inputs.FilteringTagArgs.builder
      builder.filteringTags(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datadog.inputs.MetricRulesArgs.Builder)
    /**
     * @param filteringTags List of filtering tags to be used for capturing metrics. If empty, all resources will be captured. If only Exclude action is specified, the rules will apply to the list of all available resources. If Include actions are specified, the rules will only include resources with the associated tags.
     * @return builder
     */
    inline def filteringTags(args: Endofunction[com.pulumi.azurenative.datadog.inputs.FilteringTagArgs.Builder]*):
        com.pulumi.azurenative.datadog.inputs.MetricRulesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datadog.inputs.FilteringTagArgs.builder
      builder.filteringTags(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datadog.inputs.MonitorPropertiesArgs.Builder)
    /**
     * @param datadogOrganizationProperties Specify the Datadog organization name. In the case of linking to existing organizations, Id, ApiKey, and Applicationkey is required as well.
     * @return builder
     */
    inline def datadogOrganizationProperties(args: Endofunction[com.pulumi.azurenative.datadog.inputs.DatadogOrganizationPropertiesArgs.Builder]):
        com.pulumi.azurenative.datadog.inputs.MonitorPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.DatadogOrganizationPropertiesArgs.builder
      builder.datadogOrganizationProperties(args(argsBuilder).build)

    /**
     * @param userInfo Includes name, email and optionally, phone number. User Information can&#39;t be null.
     * @return builder
     */
    inline def userInfo(args: Endofunction[com.pulumi.azurenative.datadog.inputs.UserInfoArgs.Builder]):
        com.pulumi.azurenative.datadog.inputs.MonitorPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.UserInfoArgs.builder
      builder.userInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datadog.inputs.MonitoredSubscriptionArgs.Builder)
    /**
     * @param tagRules Definition of the properties for a TagRules resource.
     * @return builder
     */
    inline def tagRules(args: Endofunction[com.pulumi.azurenative.datadog.inputs.MonitoringTagRulesPropertiesArgs.Builder]):
        com.pulumi.azurenative.datadog.inputs.MonitoredSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.MonitoringTagRulesPropertiesArgs.builder
      builder.tagRules(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datadog.inputs.MonitoringTagRulesPropertiesArgs.Builder)
    /**
     * @param logRules Set of rules for sending logs for the Monitor resource.
     * @return builder
     */
    inline def logRules(args: Endofunction[com.pulumi.azurenative.datadog.inputs.LogRulesArgs.Builder]):
        com.pulumi.azurenative.datadog.inputs.MonitoringTagRulesPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.LogRulesArgs.builder
      builder.logRules(args(argsBuilder).build)

    /**
     * @param metricRules Set of rules for sending metrics for the Monitor resource.
     * @return builder
     */
    inline def metricRules(args: Endofunction[com.pulumi.azurenative.datadog.inputs.MetricRulesArgs.Builder]):
        com.pulumi.azurenative.datadog.inputs.MonitoringTagRulesPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datadog.inputs.MetricRulesArgs.builder
      builder.metricRules(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datadog.inputs.SubscriptionListArgs.Builder)
    /**
     * @param monitoredSubscriptionList List of subscriptions and the state of the monitoring.
     * @return builder
     */
    inline def monitoredSubscriptionList(args: Endofunction[com.pulumi.azurenative.datadog.inputs.MonitoredSubscriptionArgs.Builder]*):
        com.pulumi.azurenative.datadog.inputs.SubscriptionListArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datadog.inputs.MonitoredSubscriptionArgs.builder
      builder.monitoredSubscriptionList(args.map(_(argsBuilder).build)*)
