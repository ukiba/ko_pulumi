package org.ukiba.ko_pulumi
package aws

object networksecuritymanager_ext:
  extension (builder: com.pulumi.aws.networksecuritymanager.AdminAccountArgs.Builder)
    /**
     * @param adminScope Scope of what the administrator account can manage. If omitted, AWS applies its default scope. See `adminScope` Block below.
     * @return builder
     */
    inline def adminScope(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.AdminAccountArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeArgs.builder
      builder.adminScope(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.AdminAccountTimeoutsArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.AdminAccountArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.AdminAccountTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.DeploymentArgs.Builder)
    /**
     * @param configuration Settings for the deployment. See `configuration` Block below.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.DeploymentConfigurationArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.DeploymentArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.DeploymentConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.PolicyArgs.Builder)
    /**
     * @param configuration Settings that control the policy&#39;s behavior. See `configuration` below.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.PolicyArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

    /**
     * @param templateOrRules Ordered list of templates and rules to associate with the policy. For `WAF` policies, specify 1 to 100 entries, of which at most 2 can be templates. `IGW_FIREWALL` policies require at least 1 entry. Must be omitted for `SHIELD_ADVANCED` policies. See `templateOrRule` below.
     * 
     * &gt; **Note:** A rule or template referenced by a published policy cannot be deleted. Configure `createBeforeDestroy` on referenced rule and template resources so that a replacement is associated with the policy before the old resource is deleted.
     * @return builder
     */
    inline def templateOrRules(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.PolicyTemplateOrRuleArgs.Builder]*):
        com.pulumi.aws.networksecuritymanager.PolicyArgs.Builder =
      def argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.PolicyTemplateOrRuleArgs.builder
      builder.templateOrRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.networksecuritymanager.ScopeArgs.Builder)
    /**
     * @param scopeConfiguration Accounts and resources that are in scope. See `scopeConfiguration` Block below.
     * 
     * The following arguments are optional:
     * @return builder
     */
    inline def scopeConfiguration(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.ScopeArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationArgs.builder
      builder.scopeConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeArgs.Builder)
    /**
     * @param firewallTypeScope Firewall types that the administrator can create and manage. See `firewallTypeScope` Block below.
     * @return builder
     */
    inline def firewallTypeScope(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeFirewallTypeScopeArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeFirewallTypeScopeArgs.builder
      builder.firewallTypeScope(args(argsBuilder).build)

    /**
     * @param scopeFilter Accounts and OUs that are in the administrator&#39;s scope. See `scopeFilter` Block below.
     * @return builder
     */
    inline def scopeFilter(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeScopeFilterArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeScopeFilterArgs.builder
      builder.scopeFilter(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeScopeFilterArgs.Builder)
    /**
     * @param excludeOnly Accounts and OUs to exclude from the administrator&#39;s scope; everything else is in scope. See `excludeOnly` Block below.
     * @return builder
     */
    inline def excludeOnly(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeScopeFilterExcludeOnlyArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeScopeFilterArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeScopeFilterExcludeOnlyArgs.builder
      builder.excludeOnly(args(argsBuilder).build)

    /**
     * @param includeOnly Only the specified accounts and OUs are in the administrator&#39;s scope. See `includeOnly` Block below.
     * @return builder
     */
    inline def includeOnly(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeScopeFilterIncludeOnlyArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeScopeFilterArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeScopeFilterIncludeOnlyArgs.builder
      builder.includeOnly(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.AdminAccountState.Builder)
    /**
     * @param adminScope Scope of what the administrator account can manage. If omitted, AWS applies its default scope. See `adminScope` Block below.
     * @return builder
     */
    inline def adminScope(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.AdminAccountState.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.AdminAccountAdminScopeArgs.builder
      builder.adminScope(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.AdminAccountTimeoutsArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.AdminAccountState.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.AdminAccountTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.DeploymentState.Builder)
    /**
     * @param configuration Settings for the deployment. See `configuration` Block below.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.DeploymentConfigurationArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.DeploymentState.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.DeploymentConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationArgs.Builder)
    /**
     * @param igwFirewallConfig Internet Gateway Firewall-specific settings. Required for `IGW_FIREWALL` policies. See `igwFirewallConfig` below.
     * @return builder
     */
    inline def igwFirewallConfig(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationIgwFirewallConfigArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationIgwFirewallConfigArgs.builder
      builder.igwFirewallConfig(args(argsBuilder).build)

    /**
     * @param wafConfig AWS WAF-specific settings. Required for `WAF` policies. See `wafConfig` below.
     * @return builder
     */
    inline def wafConfig(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationWafConfigArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationWafConfigArgs.builder
      builder.wafConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationIgwFirewallConfigArgs.Builder)
    /**
     * @param subnetConnectivityOverrides Ordered list of up to 4 overrides that apply a different connectivity to the subnets a scope selects. When a subnet matches more than one override, the first one applies. At most one override per connectivity type. See `subnetConnectivityOverride` below.
     * @return builder
     */
    inline def subnetConnectivityOverrides(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationIgwFirewallConfigSubnetConnectivityOverrideArgs.Builder]*):
        com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationIgwFirewallConfigArgs.Builder =
      def argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationIgwFirewallConfigSubnetConnectivityOverrideArgs.builder
      builder.subnetConnectivityOverrides(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.PolicyState.Builder)
    /**
     * @param configuration Settings that control the policy&#39;s behavior. See `configuration` below.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.PolicyState.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.PolicyConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

    /**
     * @param templateOrRules Ordered list of templates and rules to associate with the policy. For `WAF` policies, specify 1 to 100 entries, of which at most 2 can be templates. `IGW_FIREWALL` policies require at least 1 entry. Must be omitted for `SHIELD_ADVANCED` policies. See `templateOrRule` below.
     * 
     * &gt; **Note:** A rule or template referenced by a published policy cannot be deleted. Configure `createBeforeDestroy` on referenced rule and template resources so that a replacement is associated with the policy before the old resource is deleted.
     * @return builder
     */
    inline def templateOrRules(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.PolicyTemplateOrRuleArgs.Builder]*):
        com.pulumi.aws.networksecuritymanager.inputs.PolicyState.Builder =
      def argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.PolicyTemplateOrRuleArgs.builder
      builder.templateOrRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationAccountFilterArgs.Builder)
    /**
     * @param exclude Resources to exclude. All other resources of the type are in scope. See `scope_configuration.resource_scope.exclude` Block below.
     * @return builder
     */
    inline def exclude(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationAccountFilterExcludeArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationAccountFilterArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationAccountFilterExcludeArgs.builder
      builder.exclude(args(argsBuilder).build)

    /**
     * @param include Resources to include. See `scope_configuration.resource_scope.include` Block below.
     * @return builder
     */
    inline def include(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationAccountFilterIncludeArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationAccountFilterArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationAccountFilterIncludeArgs.builder
      builder.include(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationArgs.Builder)
    /**
     * @param accountFilter Accounts that are in scope. Organization administrators must set it, and single-account administrators must omit it. Adding or removing the block forces a new resource. See `scope_configuration.account_filter` Block below.
     * @return builder
     */
    inline def accountFilter(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationAccountFilterArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationAccountFilterArgs.builder
      builder.accountFilter(args(argsBuilder).build)

    /**
     * @param resourceScopes Resources that are in scope, one block per resource type. A scope selects either the global resource type `AWS::CloudFront::Distribution` or regional resource types, not both. Changing between them forces a new resource. See `scope_configuration.resource_scope` Block below.
     * @return builder
     */
    inline def resourceScopes(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeArgs.Builder]*):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeArgs.builder
      builder.resourceScopes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeArgs.Builder)
    /**
     * @param exclude Resources to exclude. All other resources of the type are in scope. See `scope_configuration.resource_scope.exclude` Block below.
     * @return builder
     */
    inline def exclude(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeArgs.builder
      builder.exclude(args(argsBuilder).build)

    /**
     * @param include Resources to include. See `scope_configuration.resource_scope.include` Block below.
     * @return builder
     */
    inline def include(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeArgs.builder
      builder.include(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeArgs.Builder)
    /**
     * @param expression Expression that matches resources. See `expression` Block below.
     * @return builder
     */
    inline def expression(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionArgs.builder
      builder.expression(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionAndArgs.Builder)
    /**
     * @param albConfig Application Load Balancer properties to match. See `albConfig` Block below.
     * @return builder
     */
    inline def albConfig(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionAndAlbConfigArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionAndArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionAndAlbConfigArgs.builder
      builder.albConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionArgs.Builder)
    /**
     * @param ands Matches resources that match every operand. Up to 20 blocks. See `and` Block below.
     * @return builder
     */
    inline def ands(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionAndArgs.Builder]*):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionArgs.Builder =
      def argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionAndArgs.builder
      builder.ands(args.map(_(argsBuilder).build)*)

    /**
     * @param criteria Matches resources that match the criteria. See `criteria` Block below.
     * @return builder
     */
    inline def criteria(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionCriteriaArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionCriteriaArgs.builder
      builder.criteria(args(argsBuilder).build)

    /**
     * @param not Matches resources that don&#39;t match the operand. Exactly 1 block. See `not` Block below.
     * @return builder
     */
    inline def not(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionNotArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionNotArgs.builder
      builder.not(args(argsBuilder).build)

    /**
     * @param ors Matches resources that match at least one operand. Up to 20 blocks. See `or` Block below.
     * @return builder
     */
    inline def ors(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionOrArgs.Builder]*):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionArgs.Builder =
      def argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionOrArgs.builder
      builder.ors(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionCriteriaArgs.Builder)
    /**
     * @param albConfig Application Load Balancer properties to match. See `albConfig` Block below.
     * @return builder
     */
    inline def albConfig(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionCriteriaAlbConfigArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionCriteriaArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionCriteriaAlbConfigArgs.builder
      builder.albConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionNotArgs.Builder)
    /**
     * @param albConfig Application Load Balancer properties to match. See `albConfig` Block below.
     * @return builder
     */
    inline def albConfig(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionNotAlbConfigArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionNotArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionNotAlbConfigArgs.builder
      builder.albConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionOrArgs.Builder)
    /**
     * @param albConfig Application Load Balancer properties to match. See `albConfig` Block below.
     * @return builder
     */
    inline def albConfig(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionOrAlbConfigArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionOrArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeExcludeExpressionOrAlbConfigArgs.builder
      builder.albConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeArgs.Builder)
    /**
     * @param expression Expression that matches resources. See `expression` Block below.
     * @return builder
     */
    inline def expression(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionArgs.builder
      builder.expression(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionAndArgs.Builder)
    /**
     * @param albConfig Application Load Balancer properties to match. See `albConfig` Block below.
     * @return builder
     */
    inline def albConfig(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionAndAlbConfigArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionAndArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionAndAlbConfigArgs.builder
      builder.albConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionArgs.Builder)
    /**
     * @param ands Matches resources that match every operand. Up to 20 blocks. See `and` Block below.
     * @return builder
     */
    inline def ands(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionAndArgs.Builder]*):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionArgs.Builder =
      def argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionAndArgs.builder
      builder.ands(args.map(_(argsBuilder).build)*)

    /**
     * @param criteria Matches resources that match the criteria. See `criteria` Block below.
     * @return builder
     */
    inline def criteria(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionCriteriaArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionCriteriaArgs.builder
      builder.criteria(args(argsBuilder).build)

    /**
     * @param not Matches resources that don&#39;t match the operand. Exactly 1 block. See `not` Block below.
     * @return builder
     */
    inline def not(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionNotArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionNotArgs.builder
      builder.not(args(argsBuilder).build)

    /**
     * @param ors Matches resources that match at least one operand. Up to 20 blocks. See `or` Block below.
     * @return builder
     */
    inline def ors(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionOrArgs.Builder]*):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionArgs.Builder =
      def argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionOrArgs.builder
      builder.ors(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionCriteriaArgs.Builder)
    /**
     * @param albConfig Application Load Balancer properties to match. See `albConfig` Block below.
     * @return builder
     */
    inline def albConfig(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionCriteriaAlbConfigArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionCriteriaArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionCriteriaAlbConfigArgs.builder
      builder.albConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionNotArgs.Builder)
    /**
     * @param albConfig Application Load Balancer properties to match. See `albConfig` Block below.
     * @return builder
     */
    inline def albConfig(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionNotAlbConfigArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionNotArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionNotAlbConfigArgs.builder
      builder.albConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionOrArgs.Builder)
    /**
     * @param albConfig Application Load Balancer properties to match. See `albConfig` Block below.
     * @return builder
     */
    inline def albConfig(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionOrAlbConfigArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionOrArgs.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationResourceScopeIncludeExpressionOrAlbConfigArgs.builder
      builder.albConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networksecuritymanager.inputs.ScopeState.Builder)
    /**
     * @param scopeConfiguration Accounts and resources that are in scope. See `scopeConfiguration` Block below.
     * 
     * The following arguments are optional:
     * @return builder
     */
    inline def scopeConfiguration(args: Endofunction[com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationArgs.Builder]):
        com.pulumi.aws.networksecuritymanager.inputs.ScopeState.Builder =
      val argsBuilder = com.pulumi.aws.networksecuritymanager.inputs.ScopeScopeConfigurationArgs.builder
      builder.scopeConfiguration(args(argsBuilder).build)
