package org.ukiba.ko_pulumi
package azurenative

object signalrservice_ext:
  extension (builder: com.pulumi.azurenative.signalrservice.SignalRArgs.Builder)
    /**
     * @param cors Cross-Origin Resource Sharing (CORS) settings.
     * @return builder
     */
    inline def cors(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.SignalRCorsSettingsArgs.Builder]):
        com.pulumi.azurenative.signalrservice.SignalRArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.SignalRCorsSettingsArgs.builder
      builder.cors(args(argsBuilder).build)

    /**
     * @param features List of the featureFlags.
     * 
     * FeatureFlags that are not included in the parameters for the update operation will not be modified.
     * And the response will only include featureFlags that are explicitly set.
     * When a featureFlag is not explicitly set, its globally default value will be used
     * But keep in mind, the default value doesn&#39;t mean &#34;false&#34;. It varies in terms of different FeatureFlags.
     * @return builder
     */
    inline def features(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.SignalRFeatureArgs.Builder]*):
        com.pulumi.azurenative.signalrservice.SignalRArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.signalrservice.inputs.SignalRFeatureArgs.builder
      builder.features(args.map(_(argsBuilder).build)*)

    /**
     * @param identity A class represent managed identities used for request and response
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.ManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.signalrservice.SignalRArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.ManagedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param liveTraceConfiguration Live trace configuration of a Microsoft.SignalRService resource.
     * @return builder
     */
    inline def liveTraceConfiguration(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.LiveTraceConfigurationArgs.Builder]):
        com.pulumi.azurenative.signalrservice.SignalRArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.LiveTraceConfigurationArgs.builder
      builder.liveTraceConfiguration(args(argsBuilder).build)

    /**
     * @param networkACLs Network ACLs for the resource
     * @return builder
     */
    inline def networkACLs(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.SignalRNetworkACLsArgs.Builder]):
        com.pulumi.azurenative.signalrservice.SignalRArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.SignalRNetworkACLsArgs.builder
      builder.networkACLs(args(argsBuilder).build)

    /**
     * @param resourceLogConfiguration Resource log configuration of a Microsoft.SignalRService resource.
     * @return builder
     */
    inline def resourceLogConfiguration(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.ResourceLogConfigurationArgs.Builder]):
        com.pulumi.azurenative.signalrservice.SignalRArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.ResourceLogConfigurationArgs.builder
      builder.resourceLogConfiguration(args(argsBuilder).build)

    /**
     * @param serverless Serverless settings.
     * @return builder
     */
    inline def serverless(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.ServerlessSettingsArgs.Builder]):
        com.pulumi.azurenative.signalrservice.SignalRArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.ServerlessSettingsArgs.builder
      builder.serverless(args(argsBuilder).build)

    /**
     * @param sku The billing information of the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.ResourceSkuArgs.Builder]):
        com.pulumi.azurenative.signalrservice.SignalRArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.ResourceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param tls TLS settings for the resource
     * @return builder
     */
    inline def tls(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.SignalRTlsSettingsArgs.Builder]):
        com.pulumi.azurenative.signalrservice.SignalRArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.SignalRTlsSettingsArgs.builder
      builder.tls(args(argsBuilder).build)

    /**
     * @param upstream The settings for the Upstream when the service is in server-less mode.
     * @return builder
     */
    inline def upstream(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.ServerlessUpstreamSettingsArgs.Builder]):
        com.pulumi.azurenative.signalrservice.SignalRArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.ServerlessUpstreamSettingsArgs.builder
      builder.upstream(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.signalrservice.SignalRCustomDomainArgs.Builder)
    /**
     * @param customCertificate Reference to a resource.
     * @return builder
     */
    inline def customCertificate(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.signalrservice.SignalRCustomDomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.ResourceReferenceArgs.builder
      builder.customCertificate(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.signalrservice.SignalRPrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint Private endpoint
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.signalrservice.SignalRPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Connection state of the private endpoint connection
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.signalrservice.SignalRPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.signalrservice.SignalRReplicaArgs.Builder)
    /**
     * @param sku The billing information of the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.ResourceSkuArgs.Builder]):
        com.pulumi.azurenative.signalrservice.SignalRReplicaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.ResourceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.signalrservice.inputs.LiveTraceConfigurationArgs.Builder)
    /**
     * @param categories Gets or sets the list of category configurations.
     * @return builder
     */
    inline def categories(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.LiveTraceCategoryArgs.Builder]*):
        com.pulumi.azurenative.signalrservice.inputs.LiveTraceConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.signalrservice.inputs.LiveTraceCategoryArgs.builder
      builder.categories(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.signalrservice.inputs.ResourceLogConfigurationArgs.Builder)
    /**
     * @param categories Gets or sets the list of category configurations.
     * @return builder
     */
    inline def categories(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.ResourceLogCategoryArgs.Builder]*):
        com.pulumi.azurenative.signalrservice.inputs.ResourceLogConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.signalrservice.inputs.ResourceLogCategoryArgs.builder
      builder.categories(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.signalrservice.inputs.ServerlessUpstreamSettingsArgs.Builder)
    /**
     * @param templates Gets or sets the list of Upstream URL templates. Order matters, and the first matching template takes effects.
     * @return builder
     */
    inline def templates(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.UpstreamTemplateArgs.Builder]*):
        com.pulumi.azurenative.signalrservice.inputs.ServerlessUpstreamSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.signalrservice.inputs.UpstreamTemplateArgs.builder
      builder.templates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.signalrservice.inputs.SignalRNetworkACLsArgs.Builder)
    /**
     * @param ipRules IP rules for filtering public traffic
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.IPRuleArgs.Builder]*):
        com.pulumi.azurenative.signalrservice.inputs.SignalRNetworkACLsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.signalrservice.inputs.IPRuleArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

    /**
     * @param privateEndpoints ACLs for requests from private endpoints
     * @return builder
     */
    inline def privateEndpoints(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.PrivateEndpointACLArgs.Builder]*):
        com.pulumi.azurenative.signalrservice.inputs.SignalRNetworkACLsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.signalrservice.inputs.PrivateEndpointACLArgs.builder
      builder.privateEndpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param publicNetwork Network ACL
     * @return builder
     */
    inline def publicNetwork(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.NetworkACLArgs.Builder]):
        com.pulumi.azurenative.signalrservice.inputs.SignalRNetworkACLsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.NetworkACLArgs.builder
      builder.publicNetwork(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.signalrservice.inputs.UpstreamAuthSettingsArgs.Builder)
    /**
     * @param managedIdentity Managed identity settings for upstream.
     * @return builder
     */
    inline def managedIdentity(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.ManagedIdentitySettingsArgs.Builder]):
        com.pulumi.azurenative.signalrservice.inputs.UpstreamAuthSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.ManagedIdentitySettingsArgs.builder
      builder.managedIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.signalrservice.inputs.UpstreamTemplateArgs.Builder)
    /**
     * @param auth Upstream auth settings. If not set, no auth is used for upstream messages.
     * @return builder
     */
    inline def auth(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.UpstreamAuthSettingsArgs.Builder]):
        com.pulumi.azurenative.signalrservice.inputs.UpstreamTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.UpstreamAuthSettingsArgs.builder
      builder.auth(args(argsBuilder).build)
