package org.ukiba.ko_pulumi
package aws

object alb_ext:
  extension (builder: com.pulumi.aws.alb.ListenerArgs.Builder)
    /**
     * @param defaultActions Configuration block for default actions. See below.
     * @return builder
     */
    inline def defaultActions(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerDefaultActionArgs.Builder]*):
        com.pulumi.aws.alb.ListenerArgs.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.ListenerDefaultActionArgs.builder
      builder.defaultActions(args.map(_(argsBuilder).build)*)

    /**
     * @param mutualAuthentication The mutual authentication configuration information. See below.
     * @return builder
     */
    inline def mutualAuthentication(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerMutualAuthenticationArgs.Builder]):
        com.pulumi.aws.alb.ListenerArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerMutualAuthenticationArgs.builder
      builder.mutualAuthentication(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.alb.ListenerRuleArgs.Builder)
    /**
     * @param actions An Action block. Action blocks are documented below.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleActionArgs.Builder]*):
        com.pulumi.aws.alb.ListenerRuleArgs.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleActionArgs.builder
      builder.actions(args.map(_(argsBuilder).build)*)

    /**
     * @param conditions A Condition block. Multiple condition blocks of different types can be set and all must be satisfied for the rule to match. Condition blocks are documented below.
     * @return builder
     */
    inline def conditions(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleConditionArgs.Builder]*):
        com.pulumi.aws.alb.ListenerRuleArgs.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleConditionArgs.builder
      builder.conditions(args.map(_(argsBuilder).build)*)

    /**
     * @param transforms Configuration block that defines the transform to apply to requests matching this rule. See Transform Blocks below for more details. Once specified, to remove the transform from the rule, remove the `transform` block from the configuration.
     * @return builder
     */
    inline def transforms(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleTransformArgs.Builder]*):
        com.pulumi.aws.alb.ListenerRuleArgs.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleTransformArgs.builder
      builder.transforms(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.alb.LoadBalancerArgs.Builder)
    /**
     * @param accessLogs Access Logs block. See below.
     * @return builder
     */
    inline def accessLogs(args: Endofunction[com.pulumi.aws.alb.inputs.LoadBalancerAccessLogsArgs.Builder]):
        com.pulumi.aws.alb.LoadBalancerArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.LoadBalancerAccessLogsArgs.builder
      builder.accessLogs(args(argsBuilder).build)

    /**
     * @param connectionLogs Connection Logs block. See below. Only valid for Load Balancers of type `application`.
     * @return builder
     */
    inline def connectionLogs(args: Endofunction[com.pulumi.aws.alb.inputs.LoadBalancerConnectionLogsArgs.Builder]):
        com.pulumi.aws.alb.LoadBalancerArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.LoadBalancerConnectionLogsArgs.builder
      builder.connectionLogs(args(argsBuilder).build)

    /**
     * @param healthCheckLogs Health Check Logs block. See below. Only valid for Load Balancers of type `application`.
     * @return builder
     */
    inline def healthCheckLogs(args: Endofunction[com.pulumi.aws.alb.inputs.LoadBalancerHealthCheckLogsArgs.Builder]):
        com.pulumi.aws.alb.LoadBalancerArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.LoadBalancerHealthCheckLogsArgs.builder
      builder.healthCheckLogs(args(argsBuilder).build)

    /**
     * @param ipamPools . The IPAM pools to use with the load balancer.  Only valid for Load Balancers of type `application`. See ipamPools for more information.
     * @return builder
     */
    inline def ipamPools(args: Endofunction[com.pulumi.aws.alb.inputs.LoadBalancerIpamPoolsArgs.Builder]):
        com.pulumi.aws.alb.LoadBalancerArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.LoadBalancerIpamPoolsArgs.builder
      builder.ipamPools(args(argsBuilder).build)

    /**
     * @param minimumLoadBalancerCapacity Minimum capacity for a load balancer. Only valid for Load Balancers of type `application` or `network`.
     * @return builder
     */
    inline def minimumLoadBalancerCapacity(args: Endofunction[com.pulumi.aws.alb.inputs.LoadBalancerMinimumLoadBalancerCapacityArgs.Builder]):
        com.pulumi.aws.alb.LoadBalancerArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.LoadBalancerMinimumLoadBalancerCapacityArgs.builder
      builder.minimumLoadBalancerCapacity(args(argsBuilder).build)

    /**
     * @param subnetMappings Subnet mapping block. See below. For Load Balancers of type `network` subnet mappings can only be added.
     * @return builder
     */
    inline def subnetMappings(args: Endofunction[com.pulumi.aws.alb.inputs.LoadBalancerSubnetMappingArgs.Builder]*):
        com.pulumi.aws.alb.LoadBalancerArgs.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.LoadBalancerSubnetMappingArgs.builder
      builder.subnetMappings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.alb.TargetGroupArgs.Builder)
    /**
     * @param healthCheck Health Check configuration block. Detailed below.
     * @return builder
     */
    inline def healthCheck(args: Endofunction[com.pulumi.aws.alb.inputs.TargetGroupHealthCheckArgs.Builder]):
        com.pulumi.aws.alb.TargetGroupArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.TargetGroupHealthCheckArgs.builder
      builder.healthCheck(args(argsBuilder).build)

    /**
     * @param stickiness Stickiness configuration block. Detailed below.
     * @return builder
     */
    inline def stickiness(args: Endofunction[com.pulumi.aws.alb.inputs.TargetGroupStickinessArgs.Builder]):
        com.pulumi.aws.alb.TargetGroupArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.TargetGroupStickinessArgs.builder
      builder.stickiness(args(argsBuilder).build)

    /**
     * @param targetFailovers Target failover block. Only applicable for Gateway Load Balancer target groups. See targetFailover for more information.
     * @return builder
     */
    inline def targetFailovers(args: Endofunction[com.pulumi.aws.alb.inputs.TargetGroupTargetFailoverArgs.Builder]*):
        com.pulumi.aws.alb.TargetGroupArgs.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.TargetGroupTargetFailoverArgs.builder
      builder.targetFailovers(args.map(_(argsBuilder).build)*)

    /**
     * @param targetGroupHealth Target health requirements block. See targetGroupHealth for more information.
     * @return builder
     */
    inline def targetGroupHealth(args: Endofunction[com.pulumi.aws.alb.inputs.TargetGroupTargetGroupHealthArgs.Builder]):
        com.pulumi.aws.alb.TargetGroupArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.TargetGroupTargetGroupHealthArgs.builder
      builder.targetGroupHealth(args(argsBuilder).build)

    /**
     * @param targetHealthStates Target health state block. Only applicable for Network Load Balancer target groups when `protocol` is `TCP` or `TLS`. See targetHealthState for more information.
     * @return builder
     */
    inline def targetHealthStates(args: Endofunction[com.pulumi.aws.alb.inputs.TargetGroupTargetHealthStateArgs.Builder]*):
        com.pulumi.aws.alb.TargetGroupArgs.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.TargetGroupTargetHealthStateArgs.builder
      builder.targetHealthStates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.alb.inputs.ListenerDefaultActionArgs.Builder)
    /**
     * @param authenticateCognito Configuration block for using Amazon Cognito to authenticate users. Specify only when `type` is `authenticate-cognito`. See below.
     * @return builder
     */
    inline def authenticateCognito(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerDefaultActionAuthenticateCognitoArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerDefaultActionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerDefaultActionAuthenticateCognitoArgs.builder
      builder.authenticateCognito(args(argsBuilder).build)

    /**
     * @param authenticateOidc Configuration block for an identity provider that is compliant with OpenID Connect (OIDC). Specify only when `type` is `authenticate-oidc`. See below.
     * @return builder
     */
    inline def authenticateOidc(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerDefaultActionAuthenticateOidcArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerDefaultActionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerDefaultActionAuthenticateOidcArgs.builder
      builder.authenticateOidc(args(argsBuilder).build)

    /**
     * @param fixedResponse Information for creating an action that returns a custom HTTP response. Required if `type` is `fixed-response`.
     * @return builder
     */
    inline def fixedResponse(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerDefaultActionFixedResponseArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerDefaultActionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerDefaultActionFixedResponseArgs.builder
      builder.fixedResponse(args(argsBuilder).build)

    /**
     * @param forward Configuration block for creating an action that distributes requests among one or more target groups. Specify only if `type` is `forward`. See below.
     * @return builder
     */
    inline def forward(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerDefaultActionForwardArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerDefaultActionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerDefaultActionForwardArgs.builder
      builder.forward(args(argsBuilder).build)

    /**
     * @param jwtValidation Configuration block for creating a JWT validation action. Required if `type` is `jwt-validation`.
     * @return builder
     */
    inline def jwtValidation(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerDefaultActionJwtValidationArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerDefaultActionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerDefaultActionJwtValidationArgs.builder
      builder.jwtValidation(args(argsBuilder).build)

    /**
     * @param redirect Configuration block for creating a redirect action. Required if `type` is `redirect`. See below.
     * @return builder
     */
    inline def redirect(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerDefaultActionRedirectArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerDefaultActionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerDefaultActionRedirectArgs.builder
      builder.redirect(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.alb.inputs.ListenerDefaultActionForwardArgs.Builder)
    /**
     * @param stickiness Configuration block for target group stickiness for the rule. See below.
     * @return builder
     */
    inline def stickiness(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerDefaultActionForwardStickinessArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerDefaultActionForwardArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerDefaultActionForwardStickinessArgs.builder
      builder.stickiness(args(argsBuilder).build)

    /**
     * @param targetGroups Set of 1-5 target group blocks. See below.
     * 
     * The following arguments are optional:
     * @return builder
     */
    inline def targetGroups(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerDefaultActionForwardTargetGroupArgs.Builder]*):
        com.pulumi.aws.alb.inputs.ListenerDefaultActionForwardArgs.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.ListenerDefaultActionForwardTargetGroupArgs.builder
      builder.targetGroups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.alb.inputs.ListenerDefaultActionJwtValidationArgs.Builder)
    /**
     * @param additionalClaims Repeatable configuration block for additional claims to validate.
     * @return builder
     */
    inline def additionalClaims(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerDefaultActionJwtValidationAdditionalClaimArgs.Builder]*):
        com.pulumi.aws.alb.inputs.ListenerDefaultActionJwtValidationArgs.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.ListenerDefaultActionJwtValidationAdditionalClaimArgs.builder
      builder.additionalClaims(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.alb.inputs.ListenerRuleActionArgs.Builder)
    /**
     * @param authenticateCognito Information for creating an authenticate action using Cognito. Required if `type` is `authenticate-cognito`.
     * @return builder
     */
    inline def authenticateCognito(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleActionAuthenticateCognitoArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleActionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleActionAuthenticateCognitoArgs.builder
      builder.authenticateCognito(args(argsBuilder).build)

    /**
     * @param authenticateOidc Information for creating an authenticate action using OIDC. Required if `type` is `authenticate-oidc`.
     * @return builder
     */
    inline def authenticateOidc(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleActionAuthenticateOidcArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleActionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleActionAuthenticateOidcArgs.builder
      builder.authenticateOidc(args(argsBuilder).build)

    /**
     * @param fixedResponse Information for creating an action that returns a custom HTTP response. Required if `type` is `fixed-response`.
     * @return builder
     */
    inline def fixedResponse(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleActionFixedResponseArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleActionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleActionFixedResponseArgs.builder
      builder.fixedResponse(args(argsBuilder).build)

    /**
     * @param forward Configuration block for creating an action that distributes requests among one or more target groups.
     * Specify only if `type` is `forward`.
     * Cannot be specified with `targetGroupArn`.
     * @return builder
     */
    inline def forward(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleActionForwardArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleActionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleActionForwardArgs.builder
      builder.forward(args(argsBuilder).build)

    /**
     * @param jwtValidation Information for creating a JWT validation action. Required if `type` is `jwt-validation`.
     * @return builder
     */
    inline def jwtValidation(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleActionJwtValidationArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleActionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleActionJwtValidationArgs.builder
      builder.jwtValidation(args(argsBuilder).build)

    /**
     * @param redirect Information for creating a redirect action. Required if `type` is `redirect`.
     * @return builder
     */
    inline def redirect(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleActionRedirectArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleActionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleActionRedirectArgs.builder
      builder.redirect(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.alb.inputs.ListenerRuleActionForwardArgs.Builder)
    /**
     * @param stickiness The target group stickiness for the rule.
     * @return builder
     */
    inline def stickiness(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleActionForwardStickinessArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleActionForwardArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleActionForwardStickinessArgs.builder
      builder.stickiness(args(argsBuilder).build)

    /**
     * @param targetGroups One or more target group blocks.
     * @return builder
     */
    inline def targetGroups(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleActionForwardTargetGroupArgs.Builder]*):
        com.pulumi.aws.alb.inputs.ListenerRuleActionForwardArgs.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleActionForwardTargetGroupArgs.builder
      builder.targetGroups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.alb.inputs.ListenerRuleActionJwtValidationArgs.Builder)
    /**
     * @param additionalClaims Repeatable configuration block for additional claims to validate.
     * @return builder
     */
    inline def additionalClaims(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleActionJwtValidationAdditionalClaimArgs.Builder]*):
        com.pulumi.aws.alb.inputs.ListenerRuleActionJwtValidationArgs.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleActionJwtValidationAdditionalClaimArgs.builder
      builder.additionalClaims(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.alb.inputs.ListenerRuleConditionArgs.Builder)
    /**
     * @param hostHeader Host header patterns to match. Host Header block fields documented below.
     * @return builder
     */
    inline def hostHeader(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleConditionHostHeaderArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleConditionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleConditionHostHeaderArgs.builder
      builder.hostHeader(args(argsBuilder).build)

    /**
     * @param httpHeader HTTP headers to match. HTTP Header block fields documented below.
     * @return builder
     */
    inline def httpHeader(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleConditionHttpHeaderArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleConditionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleConditionHttpHeaderArgs.builder
      builder.httpHeader(args(argsBuilder).build)

    /**
     * @param httpRequestMethod Contains a single `values` item which is a list of HTTP request methods or verbs to match. Maximum size is 40 characters. Only allowed characters are A-Z, hyphen (-) and underscore (&#92;_). Comparison is case sensitive. Wildcards are not supported. Only one needs to match for the condition to be satisfied. AWS recommends that GET and HEAD requests are routed in the same way because the response to a HEAD request may be cached.
     * @return builder
     */
    inline def httpRequestMethod(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleConditionHttpRequestMethodArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleConditionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleConditionHttpRequestMethodArgs.builder
      builder.httpRequestMethod(args(argsBuilder).build)

    /**
     * @param pathPattern Path patterns to match against the request URL. Path Pattern block fields documented below.
     * @return builder
     */
    inline def pathPattern(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleConditionPathPatternArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleConditionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleConditionPathPatternArgs.builder
      builder.pathPattern(args(argsBuilder).build)

    /**
     * @param queryStrings Query strings to match. Query String block fields documented below.
     * @return builder
     */
    inline def queryStrings(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleConditionQueryStringArgs.Builder]*):
        com.pulumi.aws.alb.inputs.ListenerRuleConditionArgs.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleConditionQueryStringArgs.builder
      builder.queryStrings(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceIp Source IP address to match. For ALB, use `values` to specify CIDR ranges. For NLB, use `ipAddressType` to match the IP address type (`ipv4` or `ipv6`). Source IP block fields documented below.
     * 
     * &gt; **NOTE::** Exactly one of `hostHeader`, `httpHeader`, `httpRequestMethod`, `pathPattern`, `queryString` or `sourceIp` must be set per condition.
     * @return builder
     */
    inline def sourceIp(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleConditionSourceIpArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleConditionArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleConditionSourceIpArgs.builder
      builder.sourceIp(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.alb.inputs.ListenerRuleState.Builder)
    /**
     * @param actions An Action block. Action blocks are documented below.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleActionArgs.Builder]*):
        com.pulumi.aws.alb.inputs.ListenerRuleState.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleActionArgs.builder
      builder.actions(args.map(_(argsBuilder).build)*)

    /**
     * @param conditions A Condition block. Multiple condition blocks of different types can be set and all must be satisfied for the rule to match. Condition blocks are documented below.
     * @return builder
     */
    inline def conditions(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleConditionArgs.Builder]*):
        com.pulumi.aws.alb.inputs.ListenerRuleState.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleConditionArgs.builder
      builder.conditions(args.map(_(argsBuilder).build)*)

    /**
     * @param transforms Configuration block that defines the transform to apply to requests matching this rule. See Transform Blocks below for more details. Once specified, to remove the transform from the rule, remove the `transform` block from the configuration.
     * @return builder
     */
    inline def transforms(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleTransformArgs.Builder]*):
        com.pulumi.aws.alb.inputs.ListenerRuleState.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleTransformArgs.builder
      builder.transforms(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.alb.inputs.ListenerRuleTransformArgs.Builder)
    /**
     * @param hostHeaderRewriteConfig Configuration block for host header rewrite. Required if `type` is `host-header-rewrite`. See Host Header Rewrite Config Blocks below.
     * @return builder
     */
    inline def hostHeaderRewriteConfig(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleTransformHostHeaderRewriteConfigArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleTransformArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleTransformHostHeaderRewriteConfigArgs.builder
      builder.hostHeaderRewriteConfig(args(argsBuilder).build)

    /**
     * @param urlRewriteConfig Configuration block for URL rewrite. Required if `type` is `url-rewrite`. See URL Rewrite Config Blocks below.
     * @return builder
     */
    inline def urlRewriteConfig(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleTransformUrlRewriteConfigArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleTransformArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleTransformUrlRewriteConfigArgs.builder
      builder.urlRewriteConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.alb.inputs.ListenerRuleTransformHostHeaderRewriteConfigArgs.Builder)
    /**
     * @param rewrite Block for host header rewrite configuration. Only one block is accepted. See Rewrite Blocks below.
     * @return builder
     */
    inline def rewrite(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleTransformHostHeaderRewriteConfigRewriteArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleTransformHostHeaderRewriteConfigArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleTransformHostHeaderRewriteConfigRewriteArgs.builder
      builder.rewrite(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.alb.inputs.ListenerRuleTransformUrlRewriteConfigArgs.Builder)
    /**
     * @param rewrite Block for URL rewrite configuration. Only one block is accepted. See Rewrite Blocks below.
     * @return builder
     */
    inline def rewrite(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerRuleTransformUrlRewriteConfigRewriteArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerRuleTransformUrlRewriteConfigArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerRuleTransformUrlRewriteConfigRewriteArgs.builder
      builder.rewrite(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.alb.inputs.ListenerState.Builder)
    /**
     * @param defaultActions Configuration block for default actions. See below.
     * @return builder
     */
    inline def defaultActions(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerDefaultActionArgs.Builder]*):
        com.pulumi.aws.alb.inputs.ListenerState.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.ListenerDefaultActionArgs.builder
      builder.defaultActions(args.map(_(argsBuilder).build)*)

    /**
     * @param mutualAuthentication The mutual authentication configuration information. See below.
     * @return builder
     */
    inline def mutualAuthentication(args: Endofunction[com.pulumi.aws.alb.inputs.ListenerMutualAuthenticationArgs.Builder]):
        com.pulumi.aws.alb.inputs.ListenerState.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.ListenerMutualAuthenticationArgs.builder
      builder.mutualAuthentication(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.alb.inputs.LoadBalancerState.Builder)
    /**
     * @param accessLogs Access Logs block. See below.
     * @return builder
     */
    inline def accessLogs(args: Endofunction[com.pulumi.aws.alb.inputs.LoadBalancerAccessLogsArgs.Builder]):
        com.pulumi.aws.alb.inputs.LoadBalancerState.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.LoadBalancerAccessLogsArgs.builder
      builder.accessLogs(args(argsBuilder).build)

    /**
     * @param connectionLogs Connection Logs block. See below. Only valid for Load Balancers of type `application`.
     * @return builder
     */
    inline def connectionLogs(args: Endofunction[com.pulumi.aws.alb.inputs.LoadBalancerConnectionLogsArgs.Builder]):
        com.pulumi.aws.alb.inputs.LoadBalancerState.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.LoadBalancerConnectionLogsArgs.builder
      builder.connectionLogs(args(argsBuilder).build)

    /**
     * @param healthCheckLogs Health Check Logs block. See below. Only valid for Load Balancers of type `application`.
     * @return builder
     */
    inline def healthCheckLogs(args: Endofunction[com.pulumi.aws.alb.inputs.LoadBalancerHealthCheckLogsArgs.Builder]):
        com.pulumi.aws.alb.inputs.LoadBalancerState.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.LoadBalancerHealthCheckLogsArgs.builder
      builder.healthCheckLogs(args(argsBuilder).build)

    /**
     * @param ipamPools . The IPAM pools to use with the load balancer.  Only valid for Load Balancers of type `application`. See ipamPools for more information.
     * @return builder
     */
    inline def ipamPools(args: Endofunction[com.pulumi.aws.alb.inputs.LoadBalancerIpamPoolsArgs.Builder]):
        com.pulumi.aws.alb.inputs.LoadBalancerState.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.LoadBalancerIpamPoolsArgs.builder
      builder.ipamPools(args(argsBuilder).build)

    /**
     * @param minimumLoadBalancerCapacity Minimum capacity for a load balancer. Only valid for Load Balancers of type `application` or `network`.
     * @return builder
     */
    inline def minimumLoadBalancerCapacity(args: Endofunction[com.pulumi.aws.alb.inputs.LoadBalancerMinimumLoadBalancerCapacityArgs.Builder]):
        com.pulumi.aws.alb.inputs.LoadBalancerState.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.LoadBalancerMinimumLoadBalancerCapacityArgs.builder
      builder.minimumLoadBalancerCapacity(args(argsBuilder).build)

    /**
     * @param subnetMappings Subnet mapping block. See below. For Load Balancers of type `network` subnet mappings can only be added.
     * @return builder
     */
    inline def subnetMappings(args: Endofunction[com.pulumi.aws.alb.inputs.LoadBalancerSubnetMappingArgs.Builder]*):
        com.pulumi.aws.alb.inputs.LoadBalancerState.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.LoadBalancerSubnetMappingArgs.builder
      builder.subnetMappings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.alb.inputs.TargetGroupState.Builder)
    /**
     * @param healthCheck Health Check configuration block. Detailed below.
     * @return builder
     */
    inline def healthCheck(args: Endofunction[com.pulumi.aws.alb.inputs.TargetGroupHealthCheckArgs.Builder]):
        com.pulumi.aws.alb.inputs.TargetGroupState.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.TargetGroupHealthCheckArgs.builder
      builder.healthCheck(args(argsBuilder).build)

    /**
     * @param stickiness Stickiness configuration block. Detailed below.
     * @return builder
     */
    inline def stickiness(args: Endofunction[com.pulumi.aws.alb.inputs.TargetGroupStickinessArgs.Builder]):
        com.pulumi.aws.alb.inputs.TargetGroupState.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.TargetGroupStickinessArgs.builder
      builder.stickiness(args(argsBuilder).build)

    /**
     * @param targetFailovers Target failover block. Only applicable for Gateway Load Balancer target groups. See targetFailover for more information.
     * @return builder
     */
    inline def targetFailovers(args: Endofunction[com.pulumi.aws.alb.inputs.TargetGroupTargetFailoverArgs.Builder]*):
        com.pulumi.aws.alb.inputs.TargetGroupState.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.TargetGroupTargetFailoverArgs.builder
      builder.targetFailovers(args.map(_(argsBuilder).build)*)

    /**
     * @param targetGroupHealth Target health requirements block. See targetGroupHealth for more information.
     * @return builder
     */
    inline def targetGroupHealth(args: Endofunction[com.pulumi.aws.alb.inputs.TargetGroupTargetGroupHealthArgs.Builder]):
        com.pulumi.aws.alb.inputs.TargetGroupState.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.TargetGroupTargetGroupHealthArgs.builder
      builder.targetGroupHealth(args(argsBuilder).build)

    /**
     * @param targetHealthStates Target health state block. Only applicable for Network Load Balancer target groups when `protocol` is `TCP` or `TLS`. See targetHealthState for more information.
     * @return builder
     */
    inline def targetHealthStates(args: Endofunction[com.pulumi.aws.alb.inputs.TargetGroupTargetHealthStateArgs.Builder]*):
        com.pulumi.aws.alb.inputs.TargetGroupState.Builder =
      def argsBuilder = com.pulumi.aws.alb.inputs.TargetGroupTargetHealthStateArgs.builder
      builder.targetHealthStates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.alb.inputs.TargetGroupTargetGroupHealthArgs.Builder)
    /**
     * @param dnsFailover Block to configure DNS Failover requirements. See DNS Failover below for details on attributes.
     * @return builder
     */
    inline def dnsFailover(args: Endofunction[com.pulumi.aws.alb.inputs.TargetGroupTargetGroupHealthDnsFailoverArgs.Builder]):
        com.pulumi.aws.alb.inputs.TargetGroupTargetGroupHealthArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.TargetGroupTargetGroupHealthDnsFailoverArgs.builder
      builder.dnsFailover(args(argsBuilder).build)

    /**
     * @param unhealthyStateRouting Block to configure Unhealthy State Routing requirements. See Unhealthy State Routing below for details on attributes.
     * @return builder
     */
    inline def unhealthyStateRouting(args: Endofunction[com.pulumi.aws.alb.inputs.TargetGroupTargetGroupHealthUnhealthyStateRoutingArgs.Builder]):
        com.pulumi.aws.alb.inputs.TargetGroupTargetGroupHealthArgs.Builder =
      val argsBuilder = com.pulumi.aws.alb.inputs.TargetGroupTargetGroupHealthUnhealthyStateRoutingArgs.builder
      builder.unhealthyStateRouting(args(argsBuilder).build)
