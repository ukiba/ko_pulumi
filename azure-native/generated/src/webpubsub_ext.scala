package org.ukiba.ko_pulumi
package azurenative

object webpubsub_ext:
  extension (builder: com.pulumi.azurenative.webpubsub.WebPubSubArgs.Builder)
    /**
     * @param identity A class represent managed identities used for request and response
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.ManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.webpubsub.WebPubSubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.ManagedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param liveTraceConfiguration Live trace configuration of a Microsoft.SignalRService resource.
     * @return builder
     */
    inline def liveTraceConfiguration(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.LiveTraceConfigurationArgs.Builder]):
        com.pulumi.azurenative.webpubsub.WebPubSubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.LiveTraceConfigurationArgs.builder
      builder.liveTraceConfiguration(args(argsBuilder).build)

    /**
     * @param networkACLs Network ACLs for the resource
     * @return builder
     */
    inline def networkACLs(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.WebPubSubNetworkACLsArgs.Builder]):
        com.pulumi.azurenative.webpubsub.WebPubSubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.WebPubSubNetworkACLsArgs.builder
      builder.networkACLs(args(argsBuilder).build)

    /**
     * @param resourceLogConfiguration Resource log configuration of a Microsoft.SignalRService resource.
     * @return builder
     */
    inline def resourceLogConfiguration(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.ResourceLogConfigurationArgs.Builder]):
        com.pulumi.azurenative.webpubsub.WebPubSubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.ResourceLogConfigurationArgs.builder
      builder.resourceLogConfiguration(args(argsBuilder).build)

    /**
     * @param sku The billing information of the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.ResourceSkuArgs.Builder]):
        com.pulumi.azurenative.webpubsub.WebPubSubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.ResourceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param socketIO SocketIO settings for the resource
     * @return builder
     */
    inline def socketIO(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.WebPubSubSocketIOSettingsArgs.Builder]):
        com.pulumi.azurenative.webpubsub.WebPubSubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.WebPubSubSocketIOSettingsArgs.builder
      builder.socketIO(args(argsBuilder).build)

    /**
     * @param tls TLS settings for the resource
     * @return builder
     */
    inline def tls(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.WebPubSubTlsSettingsArgs.Builder]):
        com.pulumi.azurenative.webpubsub.WebPubSubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.WebPubSubTlsSettingsArgs.builder
      builder.tls(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.webpubsub.WebPubSubCustomDomainArgs.Builder)
    /**
     * @param customCertificate Reference to a resource.
     * @return builder
     */
    inline def customCertificate(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.webpubsub.WebPubSubCustomDomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.ResourceReferenceArgs.builder
      builder.customCertificate(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.webpubsub.WebPubSubHubArgs.Builder)
    /**
     * @param properties Properties of a hub.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.WebPubSubHubPropertiesArgs.Builder]):
        com.pulumi.azurenative.webpubsub.WebPubSubHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.WebPubSubHubPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.webpubsub.WebPubSubPrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint Private endpoint
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.webpubsub.WebPubSubPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Connection state of the private endpoint connection
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.webpubsub.WebPubSubPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.webpubsub.WebPubSubReplicaArgs.Builder)
    /**
     * @param sku The billing information of the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.ResourceSkuArgs.Builder]):
        com.pulumi.azurenative.webpubsub.WebPubSubReplicaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.ResourceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.webpubsub.inputs.EventHandlerArgs.Builder)
    /**
     * @param auth Upstream auth settings. If not set, no auth is used for upstream messages.
     * @return builder
     */
    inline def auth(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.UpstreamAuthSettingsArgs.Builder]):
        com.pulumi.azurenative.webpubsub.inputs.EventHandlerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.UpstreamAuthSettingsArgs.builder
      builder.auth(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.webpubsub.inputs.EventListenerArgs.Builder)
    /**
     * @param endpoint An endpoint specifying where Web PubSub should send events to.
     * @return builder
     */
    inline def endpoint(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.EventHubEndpointArgs.Builder]):
        com.pulumi.azurenative.webpubsub.inputs.EventListenerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.EventHubEndpointArgs.builder
      builder.endpoint(args(argsBuilder).build)

    /**
     * @param filter A base class for event filter which determines whether an event should be sent to an event listener.
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.EventNameFilterArgs.Builder]):
        com.pulumi.azurenative.webpubsub.inputs.EventListenerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.EventNameFilterArgs.builder
      builder.filter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.webpubsub.inputs.LiveTraceConfigurationArgs.Builder)
    /**
     * @param categories Gets or sets the list of category configurations.
     * @return builder
     */
    inline def categories(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.LiveTraceCategoryArgs.Builder]*):
        com.pulumi.azurenative.webpubsub.inputs.LiveTraceConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.webpubsub.inputs.LiveTraceCategoryArgs.builder
      builder.categories(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.webpubsub.inputs.ResourceLogConfigurationArgs.Builder)
    /**
     * @param categories Gets or sets the list of category configurations.
     * @return builder
     */
    inline def categories(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.ResourceLogCategoryArgs.Builder]*):
        com.pulumi.azurenative.webpubsub.inputs.ResourceLogConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.webpubsub.inputs.ResourceLogCategoryArgs.builder
      builder.categories(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.webpubsub.inputs.UpstreamAuthSettingsArgs.Builder)
    /**
     * @param managedIdentity Managed identity settings for upstream.
     * @return builder
     */
    inline def managedIdentity(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.ManagedIdentitySettingsArgs.Builder]):
        com.pulumi.azurenative.webpubsub.inputs.UpstreamAuthSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.ManagedIdentitySettingsArgs.builder
      builder.managedIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.webpubsub.inputs.WebPubSubHubPropertiesArgs.Builder)
    /**
     * @param eventHandlers Event handler of a hub.
     * @return builder
     */
    inline def eventHandlers(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.EventHandlerArgs.Builder]*):
        com.pulumi.azurenative.webpubsub.inputs.WebPubSubHubPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.webpubsub.inputs.EventHandlerArgs.builder
      builder.eventHandlers(args.map(_(argsBuilder).build)*)

    /**
     * @param eventListeners Event listener settings for forwarding your client events to listeners.
     * Event listener is transparent to Web PubSub clients, and it doesn&#39;t return any result to clients nor interrupt the lifetime of clients.
     * One event can be sent to multiple listeners, as long as it matches the filters in those listeners. The order of the array elements doesn&#39;t matter.
     * Maximum count of event listeners among all hubs is 10.
     * @return builder
     */
    inline def eventListeners(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.EventListenerArgs.Builder]*):
        com.pulumi.azurenative.webpubsub.inputs.WebPubSubHubPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.webpubsub.inputs.EventListenerArgs.builder
      builder.eventListeners(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.webpubsub.inputs.WebPubSubNetworkACLsArgs.Builder)
    /**
     * @param ipRules IP rules for filtering public traffic
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.IPRuleArgs.Builder]*):
        com.pulumi.azurenative.webpubsub.inputs.WebPubSubNetworkACLsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.webpubsub.inputs.IPRuleArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

    /**
     * @param privateEndpoints ACLs for requests from private endpoints
     * @return builder
     */
    inline def privateEndpoints(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.PrivateEndpointACLArgs.Builder]*):
        com.pulumi.azurenative.webpubsub.inputs.WebPubSubNetworkACLsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.webpubsub.inputs.PrivateEndpointACLArgs.builder
      builder.privateEndpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param publicNetwork Network ACL
     * @return builder
     */
    inline def publicNetwork(args: Endofunction[com.pulumi.azurenative.webpubsub.inputs.NetworkACLArgs.Builder]):
        com.pulumi.azurenative.webpubsub.inputs.WebPubSubNetworkACLsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.webpubsub.inputs.NetworkACLArgs.builder
      builder.publicNetwork(args(argsBuilder).build)
