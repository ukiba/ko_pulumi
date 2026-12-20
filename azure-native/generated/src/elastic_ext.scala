package org.ukiba.ko_pulumi
package azurenative

object elastic_ext:
  extension (builder: com.pulumi.azurenative.elastic.MonitorArgs.Builder)
    /**
     * @param identity Identity properties of the monitor resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.elastic.inputs.IdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.elastic.MonitorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.IdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Properties of the monitor resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.elastic.inputs.MonitorPropertiesArgs.Builder]):
        com.pulumi.azurenative.elastic.MonitorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.MonitorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku SKU of the monitor resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ResourceSkuArgs.Builder]):
        com.pulumi.azurenative.elastic.MonitorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ResourceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.elastic.MonitoredSubscriptionArgs.Builder)
    /**
     * @param properties The request to update subscriptions needed to be monitored by the Elastic monitor resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.elastic.inputs.SubscriptionListArgs.Builder]):
        com.pulumi.azurenative.elastic.MonitoredSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.SubscriptionListArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.elastic.OpenAIArgs.Builder)
    /**
     * @param properties Open AI Integration details.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.elastic.inputs.OpenAIIntegrationPropertiesArgs.Builder]):
        com.pulumi.azurenative.elastic.OpenAIArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.OpenAIIntegrationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.elastic.TagRuleArgs.Builder)
    /**
     * @param properties Properties of the monitoring tag rules.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.elastic.inputs.MonitoringTagRulesPropertiesArgs.Builder]):
        com.pulumi.azurenative.elastic.TagRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.MonitoringTagRulesPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.elastic.inputs.LogRulesArgs.Builder)
    /**
     * @param filteringTags List of filtering tags to be used for capturing logs. This only takes effect if SendActivityLogs flag is enabled. If empty, all resources will be captured. If only Exclude action is specified, the rules will apply to the list of all available resources. If Include actions are specified, the rules will only include resources with the associated tags.
     * @return builder
     */
    inline def filteringTags(args: Endofunction[com.pulumi.azurenative.elastic.inputs.FilteringTagArgs.Builder]*):
        com.pulumi.azurenative.elastic.inputs.LogRulesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.elastic.inputs.FilteringTagArgs.builder
      builder.filteringTags(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.elastic.inputs.MonitorPropertiesArgs.Builder)
    /**
     * @param planDetails Plan details of the monitor resource.
     * @return builder
     */
    inline def planDetails(args: Endofunction[com.pulumi.azurenative.elastic.inputs.PlanDetailsArgs.Builder]):
        com.pulumi.azurenative.elastic.inputs.MonitorPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.PlanDetailsArgs.builder
      builder.planDetails(args(argsBuilder).build)

    /**
     * @param userInfo User information.
     * @return builder
     */
    inline def userInfo(args: Endofunction[com.pulumi.azurenative.elastic.inputs.UserInfoArgs.Builder]):
        com.pulumi.azurenative.elastic.inputs.MonitorPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.UserInfoArgs.builder
      builder.userInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.elastic.inputs.MonitoredSubscriptionArgs.Builder)
    /**
     * @param tagRules Definition of the properties for a TagRules resource.
     * @return builder
     */
    inline def tagRules(args: Endofunction[com.pulumi.azurenative.elastic.inputs.MonitoringTagRulesPropertiesArgs.Builder]):
        com.pulumi.azurenative.elastic.inputs.MonitoredSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.MonitoringTagRulesPropertiesArgs.builder
      builder.tagRules(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.elastic.inputs.MonitoringTagRulesPropertiesArgs.Builder)
    /**
     * @param logRules Rules for sending logs.
     * @return builder
     */
    inline def logRules(args: Endofunction[com.pulumi.azurenative.elastic.inputs.LogRulesArgs.Builder]):
        com.pulumi.azurenative.elastic.inputs.MonitoringTagRulesPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.LogRulesArgs.builder
      builder.logRules(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.elastic.inputs.SubscriptionListArgs.Builder)
    /**
     * @param monitoredSubscriptionList List of subscriptions and the state of the monitoring.
     * @return builder
     */
    inline def monitoredSubscriptionList(args: Endofunction[com.pulumi.azurenative.elastic.inputs.MonitoredSubscriptionArgs.Builder]*):
        com.pulumi.azurenative.elastic.inputs.SubscriptionListArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.elastic.inputs.MonitoredSubscriptionArgs.builder
      builder.monitoredSubscriptionList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.elastic.inputs.UserInfoArgs.Builder)
    /**
     * @param companyInfo Company information of the user to be passed to partners.
     * @return builder
     */
    inline def companyInfo(args: Endofunction[com.pulumi.azurenative.elastic.inputs.CompanyInfoArgs.Builder]):
        com.pulumi.azurenative.elastic.inputs.UserInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.CompanyInfoArgs.builder
      builder.companyInfo(args(argsBuilder).build)
