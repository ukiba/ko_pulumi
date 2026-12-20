package org.ukiba.ko_pulumi
package azurenative

object cdn_ext:
  extension (builder: com.pulumi.azurenative.cdn.AFDCustomDomainArgs.Builder)
    /**
     * @param azureDnsZone Resource reference to the Azure DNS zone
     * @return builder
     */
    inline def azureDnsZone(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.cdn.AFDCustomDomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.azureDnsZone(args(argsBuilder).build)

    /**
     * @param preValidatedCustomDomainResourceId Resource reference to the Azure resource where custom domain ownership was prevalidated
     * @return builder
     */
    inline def preValidatedCustomDomainResourceId(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.cdn.AFDCustomDomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.preValidatedCustomDomainResourceId(args(argsBuilder).build)

    /**
     * @param tlsSettings The configuration specifying how to enable HTTPS for the domain - using AzureFrontDoor managed certificate or user&#39;s own certificate. If not specified, enabling ssl uses AzureFrontDoor managed certificate by default.
     * @return builder
     */
    inline def tlsSettings(args: Endofunction[com.pulumi.azurenative.cdn.inputs.AFDDomainHttpsParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.AFDCustomDomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.AFDDomainHttpsParametersArgs.builder
      builder.tlsSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.AFDOriginArgs.Builder)
    /**
     * @param azureOrigin Resource reference to the Azure origin resource.
     * @return builder
     */
    inline def azureOrigin(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.cdn.AFDOriginArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.azureOrigin(args(argsBuilder).build)

    /**
     * @param sharedPrivateLinkResource The properties of the private link resource for private origin.
     * @return builder
     */
    inline def sharedPrivateLinkResource(args: Endofunction[com.pulumi.azurenative.cdn.inputs.SharedPrivateLinkResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.cdn.AFDOriginArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.SharedPrivateLinkResourcePropertiesArgs.builder
      builder.sharedPrivateLinkResource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.AFDOriginGroupArgs.Builder)
    /**
     * @param authentication Authentication settings for origin in origin group.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.cdn.inputs.OriginAuthenticationPropertiesArgs.Builder]):
        com.pulumi.azurenative.cdn.AFDOriginGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.OriginAuthenticationPropertiesArgs.builder
      builder.authentication(args(argsBuilder).build)

    /**
     * @param healthProbeSettings Health probe settings to the origin that is used to determine the health of the origin.
     * @return builder
     */
    inline def healthProbeSettings(args: Endofunction[com.pulumi.azurenative.cdn.inputs.HealthProbeParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.AFDOriginGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.HealthProbeParametersArgs.builder
      builder.healthProbeSettings(args(argsBuilder).build)

    /**
     * @param loadBalancingSettings Load balancing settings for a backend pool
     * @return builder
     */
    inline def loadBalancingSettings(args: Endofunction[com.pulumi.azurenative.cdn.inputs.LoadBalancingSettingsParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.AFDOriginGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.LoadBalancingSettingsParametersArgs.builder
      builder.loadBalancingSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.AFDTargetGroupArgs.Builder)
    /**
     * @param targetEndpoints TargetEndpoint list referenced by this target group.
     * @return builder
     */
    inline def targetEndpoints(args: Endofunction[com.pulumi.azurenative.cdn.inputs.TargetEndpointArgs.Builder]*):
        com.pulumi.azurenative.cdn.AFDTargetGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.TargetEndpointArgs.builder
      builder.targetEndpoints(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.EdgeActionArgs.Builder)
    /**
     * @param sku The sku type of the edge action
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.cdn.inputs.SkuTypeArgs.Builder]):
        com.pulumi.azurenative.cdn.EdgeActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.SkuTypeArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.EndpointArgs.Builder)
    /**
     * @param defaultOriginGroup A reference to the origin group.
     * @return builder
     */
    inline def defaultOriginGroup(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.cdn.EndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.defaultOriginGroup(args(argsBuilder).build)

    /**
     * @param deliveryPolicy A policy that specifies the delivery rules to be used for an endpoint.
     * @return builder
     */
    inline def deliveryPolicy(args: Endofunction[com.pulumi.azurenative.cdn.inputs.EndpointPropertiesUpdateParametersDeliveryPolicyArgs.Builder]):
        com.pulumi.azurenative.cdn.EndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.EndpointPropertiesUpdateParametersDeliveryPolicyArgs.builder
      builder.deliveryPolicy(args(argsBuilder).build)

    /**
     * @param geoFilters List of rules defining the user&#39;s geo access within a CDN endpoint. Each geo filter defines an access rule to a specified path or content, e.g. block APAC for path /pictures/
     * @return builder
     */
    inline def geoFilters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GeoFilterArgs.Builder]*):
        com.pulumi.azurenative.cdn.EndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.GeoFilterArgs.builder
      builder.geoFilters(args.map(_(argsBuilder).build)*)

    /**
     * @param originGroups The origin groups comprising of origins that are used for load balancing the traffic based on availability.
     * @return builder
     */
    inline def originGroups(args: Endofunction[com.pulumi.azurenative.cdn.inputs.DeepCreatedOriginGroupArgs.Builder]*):
        com.pulumi.azurenative.cdn.EndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.DeepCreatedOriginGroupArgs.builder
      builder.originGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param origins The source of the content being delivered via CDN.
     * @return builder
     */
    inline def origins(args: Endofunction[com.pulumi.azurenative.cdn.inputs.DeepCreatedOriginArgs.Builder]*):
        com.pulumi.azurenative.cdn.EndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.DeepCreatedOriginArgs.builder
      builder.origins(args.map(_(argsBuilder).build)*)

    /**
     * @param urlSigningKeys List of keys used to validate the signed URL hashes.
     * @return builder
     */
    inline def urlSigningKeys(args: Endofunction[com.pulumi.azurenative.cdn.inputs.UrlSigningKeyArgs.Builder]*):
        com.pulumi.azurenative.cdn.EndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.UrlSigningKeyArgs.builder
      builder.urlSigningKeys(args.map(_(argsBuilder).build)*)

    /**
     * @param webApplicationFirewallPolicyLink Defines the Web Application Firewall policy for the endpoint (if applicable)
     * @return builder
     */
    inline def webApplicationFirewallPolicyLink(args: Endofunction[com.pulumi.azurenative.cdn.inputs.EndpointPropertiesUpdateParametersWebApplicationFirewallPolicyLinkArgs.Builder]):
        com.pulumi.azurenative.cdn.EndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.EndpointPropertiesUpdateParametersWebApplicationFirewallPolicyLinkArgs.builder
      builder.webApplicationFirewallPolicyLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.KeyGroupArgs.Builder)
    /**
     * @param keyReferences Names of UrlSigningKey type secret objects
     * @return builder
     */
    inline def keyReferences(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]*):
        com.pulumi.azurenative.cdn.KeyGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.keyReferences(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.OriginGroupArgs.Builder)
    /**
     * @param healthProbeSettings Health probe settings to the origin that is used to determine the health of the origin.
     * @return builder
     */
    inline def healthProbeSettings(args: Endofunction[com.pulumi.azurenative.cdn.inputs.HealthProbeParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.OriginGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.HealthProbeParametersArgs.builder
      builder.healthProbeSettings(args(argsBuilder).build)

    /**
     * @param origins The source of the content being delivered via CDN within given origin group.
     * @return builder
     */
    inline def origins(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]*):
        com.pulumi.azurenative.cdn.OriginGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.origins(args.map(_(argsBuilder).build)*)

    /**
     * @param responseBasedOriginErrorDetectionSettings The JSON object that contains the properties to determine origin health using real requests/responses. This property is currently not supported.
     * @return builder
     */
    inline def responseBasedOriginErrorDetectionSettings(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResponseBasedOriginErrorDetectionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.OriginGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResponseBasedOriginErrorDetectionParametersArgs.builder
      builder.responseBasedOriginErrorDetectionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.PolicyArgs.Builder)
    /**
     * @param customRules Describes custom rules inside the policy.
     * @return builder
     */
    inline def customRules(args: Endofunction[com.pulumi.azurenative.cdn.inputs.CustomRuleListArgs.Builder]):
        com.pulumi.azurenative.cdn.PolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.CustomRuleListArgs.builder
      builder.customRules(args(argsBuilder).build)

    /**
     * @param managedRules Describes managed rules inside the policy.
     * @return builder
     */
    inline def managedRules(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ManagedRuleSetListArgs.Builder]):
        com.pulumi.azurenative.cdn.PolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ManagedRuleSetListArgs.builder
      builder.managedRules(args(argsBuilder).build)

    /**
     * @param policySettings Describes  policySettings for policy
     * @return builder
     */
    inline def policySettings(args: Endofunction[com.pulumi.azurenative.cdn.inputs.PolicySettingsArgs.Builder]):
        com.pulumi.azurenative.cdn.PolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.PolicySettingsArgs.builder
      builder.policySettings(args(argsBuilder).build)

    /**
     * @param rateLimitRules Describes rate limit rules inside the policy.
     * @return builder
     */
    inline def rateLimitRules(args: Endofunction[com.pulumi.azurenative.cdn.inputs.RateLimitRuleListArgs.Builder]):
        com.pulumi.azurenative.cdn.PolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.RateLimitRuleListArgs.builder
      builder.rateLimitRules(args(argsBuilder).build)

    /**
     * @param sku The pricing tier (defines a CDN provider, feature list and rate) of the CdnWebApplicationFirewallPolicy.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.cdn.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.cdn.PolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.ProfileAgentArgs.Builder)
    /**
     * @param customDomains List of custom domains associated with this agent link.
     * @return builder
     */
    inline def customDomains(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]*):
        com.pulumi.azurenative.cdn.ProfileAgentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.customDomains(args.map(_(argsBuilder).build)*)

    /**
     * @param webAgent Reference to the web agent resource.
     * @return builder
     */
    inline def webAgent(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.cdn.ProfileAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.webAgent(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.ProfileArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.cdn.ProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param logScrubbing Defines rules that scrub sensitive fields in the Azure Front Door profile logs.
     * @return builder
     */
    inline def logScrubbing(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ProfileLogScrubbingArgs.Builder]):
        com.pulumi.azurenative.cdn.ProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ProfileLogScrubbingArgs.builder
      builder.logScrubbing(args(argsBuilder).build)

    /**
     * @param sku The pricing tier (defines Azure Front Door Standard or Premium or a CDN provider, feature list and rate) of the profile.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.cdn.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.cdn.ProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.RouteArgs.Builder)
    /**
     * @param cacheConfiguration The caching configuration for this route. To disable caching, do not provide a cacheConfiguration object.
     * @return builder
     */
    inline def cacheConfiguration(args: Endofunction[com.pulumi.azurenative.cdn.inputs.AfdRouteCacheConfigurationArgs.Builder]):
        com.pulumi.azurenative.cdn.RouteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.AfdRouteCacheConfigurationArgs.builder
      builder.cacheConfiguration(args(argsBuilder).build)

    /**
     * @param customDomains Domains referenced by this endpoint.
     * @return builder
     */
    inline def customDomains(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ActivatedResourceReferenceArgs.Builder]*):
        com.pulumi.azurenative.cdn.RouteArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.ActivatedResourceReferenceArgs.builder
      builder.customDomains(args.map(_(argsBuilder).build)*)

    /**
     * @param originGroup A reference to the origin group.
     * @return builder
     */
    inline def originGroup(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.cdn.RouteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.originGroup(args(argsBuilder).build)

    /**
     * @param ruleSets rule sets referenced by this endpoint.
     * @return builder
     */
    inline def ruleSets(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]*):
        com.pulumi.azurenative.cdn.RouteArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.ruleSets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.SecurityPolicyArgs.Builder)
    /**
     * @param parameters object which contains security policy parameters
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.SecurityPolicyWebApplicationFirewallParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.SecurityPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.SecurityPolicyWebApplicationFirewallParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.TunnelPolicyArgs.Builder)
    /**
     * @param domains Domains referenced by this tunnel policy.
     * @return builder
     */
    inline def domains(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ActivatedResourceReferenceArgs.Builder]*):
        com.pulumi.azurenative.cdn.TunnelPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.ActivatedResourceReferenceArgs.builder
      builder.domains(args.map(_(argsBuilder).build)*)

    /**
     * @param targetGroups Target Groups referenced by this tunnel policy.
     * @return builder
     */
    inline def targetGroups(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]*):
        com.pulumi.azurenative.cdn.TunnelPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.targetGroups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.WebAgentArgs.Builder)
    /**
     * @param paths List of paths associated with the web agent.
     * @return builder
     */
    inline def paths(args: Endofunction[com.pulumi.azurenative.cdn.inputs.AgentPathArgs.Builder]*):
        com.pulumi.azurenative.cdn.WebAgentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.AgentPathArgs.builder
      builder.paths(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.inputs.AFDDomainHttpsParametersArgs.Builder)
    /**
     * @param customizedCipherSuiteSet Customized cipher suites object that will be used for Https when cipherSuiteSetType is Customized.
     * @return builder
     */
    inline def customizedCipherSuiteSet(args: Endofunction[com.pulumi.azurenative.cdn.inputs.AFDDomainHttpsCustomizedCipherSuiteSetArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.AFDDomainHttpsParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.AFDDomainHttpsCustomizedCipherSuiteSetArgs.builder
      builder.customizedCipherSuiteSet(args(argsBuilder).build)

    /**
     * @param secret Resource reference to the secret. ie. subs/rg/profile/secret
     * @return builder
     */
    inline def secret(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.AFDDomainHttpsParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.secret(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.AfdRouteCacheConfigurationArgs.Builder)
    /**
     * @param compressionSettings compression settings.
     * @return builder
     */
    inline def compressionSettings(args: Endofunction[com.pulumi.azurenative.cdn.inputs.CompressionSettingsArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.AfdRouteCacheConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.CompressionSettingsArgs.builder
      builder.compressionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.CustomRuleArgs.Builder)
    /**
     * @param matchConditions List of match conditions.
     * @return builder
     */
    inline def matchConditions(args: Endofunction[com.pulumi.azurenative.cdn.inputs.MatchConditionArgs.Builder]*):
        com.pulumi.azurenative.cdn.inputs.CustomRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.MatchConditionArgs.builder
      builder.matchConditions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.inputs.CustomRuleListArgs.Builder)
    /**
     * @param rules List of rules
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.cdn.inputs.CustomRuleArgs.Builder]*):
        com.pulumi.azurenative.cdn.inputs.CustomRuleListArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.CustomRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.inputs.CustomerCertificateParametersArgs.Builder)
    /**
     * @param secretSource Resource reference to the Azure Key Vault certificate. Expected to be in format of /subscriptions/{\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200bsubscriptionId}\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b/resourceGroups/{\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200bresourceGroupName}\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b/providers/Microsoft.KeyVault/vaults/{vaultName}\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b/secrets/{certificateName}\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b
     * @return builder
     */
    inline def secretSource(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.CustomerCertificateParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.secretSource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeepCreatedOriginGroupArgs.Builder)
    /**
     * @param healthProbeSettings Health probe settings to the origin that is used to determine the health of the origin.
     * @return builder
     */
    inline def healthProbeSettings(args: Endofunction[com.pulumi.azurenative.cdn.inputs.HealthProbeParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeepCreatedOriginGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.HealthProbeParametersArgs.builder
      builder.healthProbeSettings(args(argsBuilder).build)

    /**
     * @param origins The source of the content being delivered via CDN within given origin group.
     * @return builder
     */
    inline def origins(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]*):
        com.pulumi.azurenative.cdn.inputs.DeepCreatedOriginGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.origins(args.map(_(argsBuilder).build)*)

    /**
     * @param responseBasedOriginErrorDetectionSettings The JSON object that contains the properties to determine origin health using real requests/responses.This property is currently not supported.
     * @return builder
     */
    inline def responseBasedOriginErrorDetectionSettings(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResponseBasedOriginErrorDetectionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeepCreatedOriginGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResponseBasedOriginErrorDetectionParametersArgs.builder
      builder.responseBasedOriginErrorDetectionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleCacheExpirationActionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the action.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.CacheExpirationActionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleCacheExpirationActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.CacheExpirationActionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleCacheKeyQueryStringActionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the action.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.CacheKeyQueryStringActionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleCacheKeyQueryStringActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.CacheKeyQueryStringActionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleClientPortConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ClientPortMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleClientPortConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ClientPortMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleCookiesConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.CookiesMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleCookiesConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.CookiesMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleHostNameConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.HostNameMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleHostNameConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.HostNameMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleHttpVersionConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.HttpVersionMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleHttpVersionConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.HttpVersionMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleIsDeviceConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.IsDeviceMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleIsDeviceConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.IsDeviceMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRulePostArgsConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.PostArgsMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRulePostArgsConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.PostArgsMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleQueryStringConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.QueryStringMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleQueryStringConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.QueryStringMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleRemoteAddressConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.RemoteAddressMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleRemoteAddressConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.RemoteAddressMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleRequestBodyConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.RequestBodyMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleRequestBodyConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.RequestBodyMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleRequestHeaderActionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the action.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.HeaderActionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleRequestHeaderActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.HeaderActionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleRequestHeaderConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.RequestHeaderMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleRequestHeaderConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.RequestHeaderMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleRequestMethodConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.RequestMethodMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleRequestMethodConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.RequestMethodMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleRequestSchemeConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.RequestSchemeMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleRequestSchemeConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.RequestSchemeMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleRequestUriConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.RequestUriMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleRequestUriConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.RequestUriMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleResponseHeaderActionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the action.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.HeaderActionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleResponseHeaderActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.HeaderActionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleRouteConfigurationOverrideActionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the action.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.RouteConfigurationOverrideActionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleRouteConfigurationOverrideActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.RouteConfigurationOverrideActionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleServerPortConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ServerPortMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleServerPortConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ServerPortMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleSocketAddrConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.SocketAddrMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleSocketAddrConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.SocketAddrMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleSslProtocolConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.SslProtocolMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleSslProtocolConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.SslProtocolMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleUrlFileExtensionConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.UrlFileExtensionMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleUrlFileExtensionConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.UrlFileExtensionMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleUrlFileNameConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.UrlFileNameMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleUrlFileNameConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.UrlFileNameMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.DeliveryRuleUrlPathConditionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the condition.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.UrlPathMatchConditionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.DeliveryRuleUrlPathConditionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.UrlPathMatchConditionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.EndpointPropertiesUpdateParametersDeliveryPolicyArgs.Builder)
    /**
     * @param rules A list of the delivery rules.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.cdn.inputs.DeliveryRuleArgs.Builder]*):
        com.pulumi.azurenative.cdn.inputs.EndpointPropertiesUpdateParametersDeliveryPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.DeliveryRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.inputs.ManagedRuleGroupOverrideArgs.Builder)
    /**
     * @param rules List of rules that will be enabled. If none specified, all rules in the group will be disabled.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ManagedRuleOverrideArgs.Builder]*):
        com.pulumi.azurenative.cdn.inputs.ManagedRuleGroupOverrideArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.ManagedRuleOverrideArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.inputs.ManagedRuleSetArgs.Builder)
    /**
     * @param ruleGroupOverrides Defines the rule overrides to apply to the rule set.
     * @return builder
     */
    inline def ruleGroupOverrides(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ManagedRuleGroupOverrideArgs.Builder]*):
        com.pulumi.azurenative.cdn.inputs.ManagedRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.ManagedRuleGroupOverrideArgs.builder
      builder.ruleGroupOverrides(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.inputs.ManagedRuleSetListArgs.Builder)
    /**
     * @param managedRuleSets List of rule sets.
     * @return builder
     */
    inline def managedRuleSets(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ManagedRuleSetArgs.Builder]*):
        com.pulumi.azurenative.cdn.inputs.ManagedRuleSetListArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.ManagedRuleSetArgs.builder
      builder.managedRuleSets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.inputs.OriginAuthenticationPropertiesArgs.Builder)
    /**
     * @param userAssignedIdentity The user assigned managed identity to use for the origin authentication if type is UserAssignedIdentity.
     * @return builder
     */
    inline def userAssignedIdentity(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.OriginAuthenticationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.userAssignedIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.OriginGroupOverrideActionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the action.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.OriginGroupOverrideActionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.OriginGroupOverrideActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.OriginGroupOverrideActionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.OriginGroupOverrideActionParametersArgs.Builder)
    /**
     * @param originGroup defines the OriginGroup that would override the DefaultOriginGroup.
     * @return builder
     */
    inline def originGroup(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.OriginGroupOverrideActionParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.originGroup(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.OriginGroupOverrideArgs.Builder)
    /**
     * @param originGroup defines the OriginGroup that would override the DefaultOriginGroup on route.
     * @return builder
     */
    inline def originGroup(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.OriginGroupOverrideArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.originGroup(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.ProfileLogScrubbingArgs.Builder)
    /**
     * @param scrubbingRules List of log scrubbing rules applied to the Azure Front Door profile logs.
     * @return builder
     */
    inline def scrubbingRules(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ProfileScrubbingRulesArgs.Builder]*):
        com.pulumi.azurenative.cdn.inputs.ProfileLogScrubbingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.ProfileScrubbingRulesArgs.builder
      builder.scrubbingRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.inputs.RateLimitRuleArgs.Builder)
    /**
     * @param matchConditions List of match conditions.
     * @return builder
     */
    inline def matchConditions(args: Endofunction[com.pulumi.azurenative.cdn.inputs.MatchConditionArgs.Builder]*):
        com.pulumi.azurenative.cdn.inputs.RateLimitRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.MatchConditionArgs.builder
      builder.matchConditions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.inputs.RateLimitRuleListArgs.Builder)
    /**
     * @param rules List of rules
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.cdn.inputs.RateLimitRuleArgs.Builder]*):
        com.pulumi.azurenative.cdn.inputs.RateLimitRuleListArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.RateLimitRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.inputs.ResponseBasedOriginErrorDetectionParametersArgs.Builder)
    /**
     * @param httpErrorRanges The list of Http status code ranges that are considered as server errors for origin and it is marked as unhealthy.
     * @return builder
     */
    inline def httpErrorRanges(args: Endofunction[com.pulumi.azurenative.cdn.inputs.HttpErrorRangeParametersArgs.Builder]*):
        com.pulumi.azurenative.cdn.inputs.ResponseBasedOriginErrorDetectionParametersArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.HttpErrorRangeParametersArgs.builder
      builder.httpErrorRanges(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.inputs.RouteConfigurationOverrideActionParametersArgs.Builder)
    /**
     * @param cacheConfiguration The caching configuration associated with this rule. To disable caching, do not provide a cacheConfiguration object.
     * @return builder
     */
    inline def cacheConfiguration(args: Endofunction[com.pulumi.azurenative.cdn.inputs.CacheConfigurationArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.RouteConfigurationOverrideActionParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.CacheConfigurationArgs.builder
      builder.cacheConfiguration(args(argsBuilder).build)

    /**
     * @param originGroupOverride A reference to the origin group override configuration. Leave empty to use the default origin group on route.
     * @return builder
     */
    inline def originGroupOverride(args: Endofunction[com.pulumi.azurenative.cdn.inputs.OriginGroupOverrideArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.RouteConfigurationOverrideActionParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.OriginGroupOverrideArgs.builder
      builder.originGroupOverride(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.SecurityPolicyWebApplicationFirewallAssociationArgs.Builder)
    /**
     * @param domains List of domains.
     * @return builder
     */
    inline def domains(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ActivatedResourceReferenceArgs.Builder]*):
        com.pulumi.azurenative.cdn.inputs.SecurityPolicyWebApplicationFirewallAssociationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.ActivatedResourceReferenceArgs.builder
      builder.domains(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.inputs.SecurityPolicyWebApplicationFirewallParametersArgs.Builder)
    /**
     * @param associations Waf associations
     * @return builder
     */
    inline def associations(args: Endofunction[com.pulumi.azurenative.cdn.inputs.SecurityPolicyWebApplicationFirewallAssociationArgs.Builder]*):
        com.pulumi.azurenative.cdn.inputs.SecurityPolicyWebApplicationFirewallParametersArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.SecurityPolicyWebApplicationFirewallAssociationArgs.builder
      builder.associations(args.map(_(argsBuilder).build)*)

    /**
     * @param wafPolicy Resource ID.
     * @return builder
     */
    inline def wafPolicy(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.SecurityPolicyWebApplicationFirewallParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.wafPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.SharedPrivateLinkResourcePropertiesArgs.Builder)
    /**
     * @param privateLink The resource id of the resource the shared private link resource is for.
     * @return builder
     */
    inline def privateLink(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.SharedPrivateLinkResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.privateLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.UrlRedirectActionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the action.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.UrlRedirectActionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.UrlRedirectActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.UrlRedirectActionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.UrlRewriteActionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the action.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.UrlRewriteActionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.UrlRewriteActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.UrlRewriteActionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.UrlSigningActionArgs.Builder)
    /**
     * @param parameters Defines the parameters for the action.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.UrlSigningActionParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.UrlSigningActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.UrlSigningActionParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.UrlSigningActionParametersArgs.Builder)
    /**
     * @param parameterNameOverride Defines which query string parameters in the url to be considered for expires, key id etc.
     * @return builder
     */
    inline def parameterNameOverride(args: Endofunction[com.pulumi.azurenative.cdn.inputs.UrlSigningParamIdentifierArgs.Builder]*):
        com.pulumi.azurenative.cdn.inputs.UrlSigningActionParametersArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cdn.inputs.UrlSigningParamIdentifierArgs.builder
      builder.parameterNameOverride(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cdn.inputs.UrlSigningKeyArgs.Builder)
    /**
     * @param keySourceParameters Defines the parameters for using customer key vault for Url Signing Key.
     * @return builder
     */
    inline def keySourceParameters(args: Endofunction[com.pulumi.azurenative.cdn.inputs.KeyVaultSigningKeyParametersArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.UrlSigningKeyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.KeyVaultSigningKeyParametersArgs.builder
      builder.keySourceParameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cdn.inputs.UrlSigningKeyParametersArgs.Builder)
    /**
     * @param secretSource Resource reference to the Azure Key Vault secret. Expected to be in format of /subscriptions/{\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200bsubscriptionId}\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b/resourceGroups/{\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200bresourceGroupName}\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b/providers/Microsoft.KeyVault/vaults/{vaultName}\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b/secrets/{secretName}\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b\u200b
     * @return builder
     */
    inline def secretSource(args: Endofunction[com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.cdn.inputs.UrlSigningKeyParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.ResourceReferenceArgs.builder
      builder.secretSource(args(argsBuilder).build)
