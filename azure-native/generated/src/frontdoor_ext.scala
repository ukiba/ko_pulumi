package org.ukiba.ko_pulumi
package azurenative

object frontdoor_ext:
  extension (builder: com.pulumi.azurenative.frontdoor.ExperimentArgs.Builder)
    /**
     * @param endpointA The endpoint A of an experiment
     * @return builder
     */
    inline def endpointA(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.EndpointArgs.Builder]):
        com.pulumi.azurenative.frontdoor.ExperimentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.EndpointArgs.builder
      builder.endpointA(args(argsBuilder).build)

    /**
     * @param endpointB The endpoint B of an experiment
     * @return builder
     */
    inline def endpointB(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.EndpointArgs.Builder]):
        com.pulumi.azurenative.frontdoor.ExperimentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.EndpointArgs.builder
      builder.endpointB(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.frontdoor.FrontDoorArgs.Builder)
    /**
     * @param backendPools Backend pools available to routing rules.
     * @return builder
     */
    inline def backendPools(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.BackendPoolArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.FrontDoorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.BackendPoolArgs.builder
      builder.backendPools(args.map(_(argsBuilder).build)*)

    /**
     * @param backendPoolsSettings Settings for all backendPools
     * @return builder
     */
    inline def backendPoolsSettings(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.BackendPoolsSettingsArgs.Builder]):
        com.pulumi.azurenative.frontdoor.FrontDoorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.BackendPoolsSettingsArgs.builder
      builder.backendPoolsSettings(args(argsBuilder).build)

    /**
     * @param frontendEndpoints Frontend endpoints available to routing rules.
     * @return builder
     */
    inline def frontendEndpoints(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.FrontendEndpointArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.FrontDoorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.FrontendEndpointArgs.builder
      builder.frontendEndpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param healthProbeSettings Health probe settings associated with this Front Door instance.
     * @return builder
     */
    inline def healthProbeSettings(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.HealthProbeSettingsModelArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.FrontDoorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.HealthProbeSettingsModelArgs.builder
      builder.healthProbeSettings(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancingSettings Load balancing settings associated with this Front Door instance.
     * @return builder
     */
    inline def loadBalancingSettings(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.LoadBalancingSettingsModelArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.FrontDoorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.LoadBalancingSettingsModelArgs.builder
      builder.loadBalancingSettings(args.map(_(argsBuilder).build)*)

    /**
     * @param routingRules Routing rules associated with this Front Door.
     * @return builder
     */
    inline def routingRules(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.RoutingRuleArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.FrontDoorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.RoutingRuleArgs.builder
      builder.routingRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.frontdoor.PolicyArgs.Builder)
    /**
     * @param customRules Describes custom rules inside the policy.
     * @return builder
     */
    inline def customRules(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.CustomRuleListArgs.Builder]):
        com.pulumi.azurenative.frontdoor.PolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.CustomRuleListArgs.builder
      builder.customRules(args(argsBuilder).build)

    /**
     * @param managedRules Describes managed rules inside the policy.
     * @return builder
     */
    inline def managedRules(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetListArgs.Builder]):
        com.pulumi.azurenative.frontdoor.PolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetListArgs.builder
      builder.managedRules(args(argsBuilder).build)

    /**
     * @param policySettings Describes settings for the policy.
     * @return builder
     */
    inline def policySettings(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.PolicySettingsArgs.Builder]):
        com.pulumi.azurenative.frontdoor.PolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.PolicySettingsArgs.builder
      builder.policySettings(args(argsBuilder).build)

    /**
     * @param sku The pricing tier of web application firewall policy. Defaults to Classic_AzureFrontDoor if not specified.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.frontdoor.PolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.frontdoor.RulesEngineArgs.Builder)
    /**
     * @param rules A list of rules that define a particular Rules Engine Configuration.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.RulesEngineRuleArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.RulesEngineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.RulesEngineRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.BackendPoolArgs.Builder)
    /**
     * @param backends The set of backends for this pool
     * @return builder
     */
    inline def backends(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.BackendArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.BackendPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.BackendArgs.builder
      builder.backends(args.map(_(argsBuilder).build)*)

    /**
     * @param healthProbeSettings L7 health probe settings for a backend pool
     * @return builder
     */
    inline def healthProbeSettings(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.frontdoor.inputs.BackendPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.SubResourceArgs.builder
      builder.healthProbeSettings(args(argsBuilder).build)

    /**
     * @param loadBalancingSettings Load balancing settings for a backend pool
     * @return builder
     */
    inline def loadBalancingSettings(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.frontdoor.inputs.BackendPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.SubResourceArgs.builder
      builder.loadBalancingSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.CustomRuleArgs.Builder)
    /**
     * @param groupBy Describes the list of variables to group the rate limit requests
     * @return builder
     */
    inline def groupBy(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.GroupByVariableArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.CustomRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.GroupByVariableArgs.builder
      builder.groupBy(args.map(_(argsBuilder).build)*)

    /**
     * @param matchConditions List of match conditions.
     * @return builder
     */
    inline def matchConditions(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.MatchConditionArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.CustomRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.MatchConditionArgs.builder
      builder.matchConditions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.CustomRuleListArgs.Builder)
    /**
     * @param rules List of rules
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.CustomRuleArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.CustomRuleListArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.CustomRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.ForwardingConfigurationArgs.Builder)
    /**
     * @param backendPool A reference to the BackendPool which this rule routes to.
     * @return builder
     */
    inline def backendPool(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.frontdoor.inputs.ForwardingConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.SubResourceArgs.builder
      builder.backendPool(args(argsBuilder).build)

    /**
     * @param cacheConfiguration The caching configuration associated with this rule.
     * @return builder
     */
    inline def cacheConfiguration(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.CacheConfigurationArgs.Builder]):
        com.pulumi.azurenative.frontdoor.inputs.ForwardingConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.CacheConfigurationArgs.builder
      builder.cacheConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.FrontendEndpointArgs.Builder)
    /**
     * @param webApplicationFirewallPolicyLink Defines the Web Application Firewall policy for each host (if applicable)
     * @return builder
     */
    inline def webApplicationFirewallPolicyLink(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.FrontendEndpointUpdateParametersWebApplicationFirewallPolicyLinkArgs.Builder]):
        com.pulumi.azurenative.frontdoor.inputs.FrontendEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.FrontendEndpointUpdateParametersWebApplicationFirewallPolicyLinkArgs.builder
      builder.webApplicationFirewallPolicyLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.ManagedRuleGroupOverrideArgs.Builder)
    /**
     * @param exclusions Describes the exclusions that are applied to all rules in the group.
     * @return builder
     */
    inline def exclusions(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.ManagedRuleExclusionArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.ManagedRuleGroupOverrideArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.ManagedRuleExclusionArgs.builder
      builder.exclusions(args.map(_(argsBuilder).build)*)

    /**
     * @param rules List of rules that will be disabled. If none specified, all rules in the group will be disabled.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.ManagedRuleOverrideArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.ManagedRuleGroupOverrideArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.ManagedRuleOverrideArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.ManagedRuleOverrideArgs.Builder)
    /**
     * @param exclusions Describes the exclusions that are applied to this specific rule.
     * @return builder
     */
    inline def exclusions(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.ManagedRuleExclusionArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.ManagedRuleOverrideArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.ManagedRuleExclusionArgs.builder
      builder.exclusions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetArgs.Builder)
    /**
     * @param exclusions Describes the exclusions that are applied to all rules in the set.
     * @return builder
     */
    inline def exclusions(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.ManagedRuleExclusionArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.ManagedRuleExclusionArgs.builder
      builder.exclusions(args.map(_(argsBuilder).build)*)

    /**
     * @param ruleGroupOverrides Defines the rule group overrides to apply to the rule set.
     * @return builder
     */
    inline def ruleGroupOverrides(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.ManagedRuleGroupOverrideArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.ManagedRuleGroupOverrideArgs.builder
      builder.ruleGroupOverrides(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetExceptionArgs.Builder)
    /**
     * @param scopes Scope(s) of the exception.
     * @return builder
     */
    inline def scopes(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetScopeArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetExceptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetScopeArgs.builder
      builder.scopes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetExceptionListArgs.Builder)
    /**
     * @param exceptions List of exceptions.
     * @return builder
     */
    inline def exceptions(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetExceptionArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetExceptionListArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetExceptionArgs.builder
      builder.exceptions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetListArgs.Builder)
    /**
     * @param exceptionsList List of exceptions applied on the managed rule sets.
     * @return builder
     */
    inline def exceptionsList(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetExceptionListArgs.Builder]):
        com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetListArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetExceptionListArgs.builder
      builder.exceptionsList(args(argsBuilder).build)

    /**
     * @param managedRuleSets List of rule sets.
     * @return builder
     */
    inline def managedRuleSets(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetListArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetArgs.builder
      builder.managedRuleSets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetScopeArgs.Builder)
    /**
     * @param ruleGroupScopes List of rule group scopes.
     * @return builder
     */
    inline def ruleGroupScopes(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.RuleGroupScopeArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.ManagedRuleSetScopeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.RuleGroupScopeArgs.builder
      builder.ruleGroupScopes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.PolicySettingsArgs.Builder)
    /**
     * @param scrubbingRules List of log scrubbing rules applied to the Web Application Firewall logs.
     * @return builder
     */
    inline def scrubbingRules(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.WebApplicationFirewallScrubbingRulesArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.PolicySettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.WebApplicationFirewallScrubbingRulesArgs.builder
      builder.scrubbingRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.RoutingRuleArgs.Builder)
    /**
     * @param frontendEndpoints Frontend endpoints associated with this rule
     * @return builder
     */
    inline def frontendEndpoints(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.RoutingRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.SubResourceArgs.builder
      builder.frontendEndpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param rulesEngine A reference to a specific Rules Engine Configuration to apply to this route.
     * @return builder
     */
    inline def rulesEngine(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.frontdoor.inputs.RoutingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.SubResourceArgs.builder
      builder.rulesEngine(args(argsBuilder).build)

    /**
     * @param webApplicationFirewallPolicyLink Defines the Web Application Firewall policy for each routing rule (if applicable)
     * @return builder
     */
    inline def webApplicationFirewallPolicyLink(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.RoutingRuleUpdateParametersWebApplicationFirewallPolicyLinkArgs.Builder]):
        com.pulumi.azurenative.frontdoor.inputs.RoutingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.RoutingRuleUpdateParametersWebApplicationFirewallPolicyLinkArgs.builder
      builder.webApplicationFirewallPolicyLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.RuleGroupScopeArgs.Builder)
    /**
     * @param ruleScopes List of rule scopes.
     * @return builder
     */
    inline def ruleScopes(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.RuleScopeArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.RuleGroupScopeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.RuleScopeArgs.builder
      builder.ruleScopes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.RulesEngineActionArgs.Builder)
    /**
     * @param requestHeaderActions A list of header actions to apply from the request from AFD to the origin.
     * @return builder
     */
    inline def requestHeaderActions(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.HeaderActionArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.RulesEngineActionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.HeaderActionArgs.builder
      builder.requestHeaderActions(args.map(_(argsBuilder).build)*)

    /**
     * @param responseHeaderActions A list of header actions to apply from the response from AFD to the client.
     * @return builder
     */
    inline def responseHeaderActions(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.HeaderActionArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.RulesEngineActionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.HeaderActionArgs.builder
      builder.responseHeaderActions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.frontdoor.inputs.RulesEngineRuleArgs.Builder)
    /**
     * @param action Actions to perform on the request and response if all of the match conditions are met.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.RulesEngineActionArgs.Builder]):
        com.pulumi.azurenative.frontdoor.inputs.RulesEngineRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.frontdoor.inputs.RulesEngineActionArgs.builder
      builder.action(args(argsBuilder).build)

    /**
     * @param matchConditions A list of match conditions that must meet in order for the actions of this rule to run. Having no match conditions means the actions will always run.
     * @return builder
     */
    inline def matchConditions(args: Endofunction[com.pulumi.azurenative.frontdoor.inputs.RulesEngineMatchConditionArgs.Builder]*):
        com.pulumi.azurenative.frontdoor.inputs.RulesEngineRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.frontdoor.inputs.RulesEngineMatchConditionArgs.builder
      builder.matchConditions(args.map(_(argsBuilder).build)*)
