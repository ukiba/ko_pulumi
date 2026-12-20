package org.ukiba.ko_pulumi
package azurenative

object iothub_ext:
  extension (builder: com.pulumi.azurenative.iothub.CertificateArgs.Builder)
    /**
     * @param properties The description of an X509 CA Certificate.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.iothub.inputs.CertificatePropertiesArgs.Builder]):
        com.pulumi.azurenative.iothub.CertificateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.CertificatePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iothub.IotHubResourceArgs.Builder)
    /**
     * @param identity The managed identities for the IotHub.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.iothub.inputs.ArmIdentityArgs.Builder]):
        com.pulumi.azurenative.iothub.IotHubResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.ArmIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties IotHub properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.iothub.inputs.IotHubPropertiesArgs.Builder]):
        com.pulumi.azurenative.iothub.IotHubResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.IotHubPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku IotHub SKU info
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.iothub.inputs.IotHubSkuInfoArgs.Builder]):
        com.pulumi.azurenative.iothub.IotHubResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.IotHubSkuInfoArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iothub.IotHubResourceEventHubConsumerGroupArgs.Builder)
    /**
     * @param properties The EventHub consumer group name.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.iothub.inputs.EventHubConsumerGroupNameArgs.Builder]):
        com.pulumi.azurenative.iothub.IotHubResourceEventHubConsumerGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.EventHubConsumerGroupNameArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iothub.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties The properties of a private endpoint connection
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.iothub.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.iothub.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iothub.inputs.CloudToDevicePropertiesArgs.Builder)
    /**
     * @param feedback The properties of the feedback queue for cloud-to-device messages.
     * @return builder
     */
    inline def feedback(args: Endofunction[com.pulumi.azurenative.iothub.inputs.FeedbackPropertiesArgs.Builder]):
        com.pulumi.azurenative.iothub.inputs.CloudToDevicePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.FeedbackPropertiesArgs.builder
      builder.feedback(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iothub.inputs.IotHubPropertiesArgs.Builder)
    /**
     * @param authorizationPolicies The shared access policies you can use to secure a connection to the IoT hub.
     * @return builder
     */
    inline def authorizationPolicies(args: Endofunction[com.pulumi.azurenative.iothub.inputs.SharedAccessSignatureAuthorizationRuleArgs.Builder]*):
        com.pulumi.azurenative.iothub.inputs.IotHubPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iothub.inputs.SharedAccessSignatureAuthorizationRuleArgs.builder
      builder.authorizationPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param cloudToDevice The IoT hub cloud-to-device messaging properties.
     * @return builder
     */
    inline def cloudToDevice(args: Endofunction[com.pulumi.azurenative.iothub.inputs.CloudToDevicePropertiesArgs.Builder]):
        com.pulumi.azurenative.iothub.inputs.IotHubPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.CloudToDevicePropertiesArgs.builder
      builder.cloudToDevice(args(argsBuilder).build)

    /**
     * @param eventHubEndpoints The Event Hub-compatible endpoint properties. The only possible keys to this dictionary is events. This key has to be present in the dictionary while making create or update calls for the IoT hub.
     * @return builder
     */
    inline def eventHubEndpoints(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.iothub.inputs.EventHubPropertiesArgs.Builder, com.pulumi.azurenative.iothub.inputs.EventHubPropertiesArgs]]):
        com.pulumi.azurenative.iothub.inputs.IotHubPropertiesArgs.Builder =
      builder.eventHubEndpoints(entries(MapEntries.empty(args => args(com.pulumi.azurenative.iothub.inputs.EventHubPropertiesArgs.builder).build)).asJava)

    /**
     * @param ipFilterRules The IP filter rules.
     * @return builder
     */
    inline def ipFilterRules(args: Endofunction[com.pulumi.azurenative.iothub.inputs.IpFilterRuleArgs.Builder]*):
        com.pulumi.azurenative.iothub.inputs.IotHubPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iothub.inputs.IpFilterRuleArgs.builder
      builder.ipFilterRules(args.map(_(argsBuilder).build)*)

    /**
     * @param messagingEndpoints The messaging endpoint properties for the file upload notification queue.
     * @return builder
     */
    inline def messagingEndpoints(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.iothub.inputs.MessagingEndpointPropertiesArgs.Builder, com.pulumi.azurenative.iothub.inputs.MessagingEndpointPropertiesArgs]]):
        com.pulumi.azurenative.iothub.inputs.IotHubPropertiesArgs.Builder =
      builder.messagingEndpoints(entries(MapEntries.empty(args => args(com.pulumi.azurenative.iothub.inputs.MessagingEndpointPropertiesArgs.builder).build)).asJava)

    /**
     * @param networkRuleSets Network Rule Set Properties of IotHub
     * @return builder
     */
    inline def networkRuleSets(args: Endofunction[com.pulumi.azurenative.iothub.inputs.NetworkRuleSetPropertiesArgs.Builder]):
        com.pulumi.azurenative.iothub.inputs.IotHubPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.NetworkRuleSetPropertiesArgs.builder
      builder.networkRuleSets(args(argsBuilder).build)

    /**
     * @param privateEndpointConnections Private endpoint connections created on this IotHub
     * @return builder
     */
    inline def privateEndpointConnections(args: Endofunction[com.pulumi.azurenative.iothub.inputs.PrivateEndpointConnectionArgs.Builder]*):
        com.pulumi.azurenative.iothub.inputs.IotHubPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iothub.inputs.PrivateEndpointConnectionArgs.builder
      builder.privateEndpointConnections(args.map(_(argsBuilder).build)*)

    /**
     * @param routing The routing related properties of the IoT hub. See: https://docs.microsoft.com/azure/iot-hub/iot-hub-devguide-messaging
     * @return builder
     */
    inline def routing(args: Endofunction[com.pulumi.azurenative.iothub.inputs.RoutingPropertiesArgs.Builder]):
        com.pulumi.azurenative.iothub.inputs.IotHubPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.RoutingPropertiesArgs.builder
      builder.routing(args(argsBuilder).build)

    /**
     * @param storageEndpoints The list of Azure Storage endpoints where you can upload files. Currently you can configure only one Azure Storage account and that MUST have its key as \$default. Specifying more than one storage account causes an error to be thrown. Not specifying a value for this property when the enableFileUploadNotifications property is set to True, causes an error to be thrown.
     * @return builder
     */
    inline def storageEndpoints(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.iothub.inputs.StorageEndpointPropertiesArgs.Builder, com.pulumi.azurenative.iothub.inputs.StorageEndpointPropertiesArgs]]):
        com.pulumi.azurenative.iothub.inputs.IotHubPropertiesArgs.Builder =
      builder.storageEndpoints(entries(MapEntries.empty(args => args(com.pulumi.azurenative.iothub.inputs.StorageEndpointPropertiesArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.iothub.inputs.NetworkRuleSetPropertiesArgs.Builder)
    /**
     * @param ipRules List of IP Rules
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.iothub.inputs.NetworkRuleSetIpRuleArgs.Builder]*):
        com.pulumi.azurenative.iothub.inputs.NetworkRuleSetPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iothub.inputs.NetworkRuleSetIpRuleArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.iothub.inputs.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties The properties of a private endpoint connection
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.iothub.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.iothub.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iothub.inputs.PrivateEndpointConnectionPropertiesArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState The current state of a private endpoint connection
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.iothub.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.iothub.inputs.PrivateEndpointConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iothub.inputs.RoutingCosmosDBSqlApiPropertiesArgs.Builder)
    /**
     * @param identity Managed identity properties of routing cosmos DB container endpoint.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.iothub.inputs.ManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.iothub.inputs.RoutingCosmosDBSqlApiPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.ManagedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iothub.inputs.RoutingEndpointsArgs.Builder)
    /**
     * @param cosmosDBSqlContainers The list of Cosmos DB container endpoints that IoT hub routes messages to, based on the routing rules.
     * @return builder
     */
    inline def cosmosDBSqlContainers(args: Endofunction[com.pulumi.azurenative.iothub.inputs.RoutingCosmosDBSqlApiPropertiesArgs.Builder]*):
        com.pulumi.azurenative.iothub.inputs.RoutingEndpointsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iothub.inputs.RoutingCosmosDBSqlApiPropertiesArgs.builder
      builder.cosmosDBSqlContainers(args.map(_(argsBuilder).build)*)

    /**
     * @param eventHubs The list of Event Hubs endpoints that IoT hub routes messages to, based on the routing rules. This list does not include the built-in Event Hubs endpoint.
     * @return builder
     */
    inline def eventHubs(args: Endofunction[com.pulumi.azurenative.iothub.inputs.RoutingEventHubPropertiesArgs.Builder]*):
        com.pulumi.azurenative.iothub.inputs.RoutingEndpointsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iothub.inputs.RoutingEventHubPropertiesArgs.builder
      builder.eventHubs(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceBusQueues The list of Service Bus queue endpoints that IoT hub routes the messages to, based on the routing rules.
     * @return builder
     */
    inline def serviceBusQueues(args: Endofunction[com.pulumi.azurenative.iothub.inputs.RoutingServiceBusQueueEndpointPropertiesArgs.Builder]*):
        com.pulumi.azurenative.iothub.inputs.RoutingEndpointsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iothub.inputs.RoutingServiceBusQueueEndpointPropertiesArgs.builder
      builder.serviceBusQueues(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceBusTopics The list of Service Bus topic endpoints that the IoT hub routes the messages to, based on the routing rules.
     * @return builder
     */
    inline def serviceBusTopics(args: Endofunction[com.pulumi.azurenative.iothub.inputs.RoutingServiceBusTopicEndpointPropertiesArgs.Builder]*):
        com.pulumi.azurenative.iothub.inputs.RoutingEndpointsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iothub.inputs.RoutingServiceBusTopicEndpointPropertiesArgs.builder
      builder.serviceBusTopics(args.map(_(argsBuilder).build)*)

    /**
     * @param storageContainers The list of storage container endpoints that IoT hub routes messages to, based on the routing rules.
     * @return builder
     */
    inline def storageContainers(args: Endofunction[com.pulumi.azurenative.iothub.inputs.RoutingStorageContainerPropertiesArgs.Builder]*):
        com.pulumi.azurenative.iothub.inputs.RoutingEndpointsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iothub.inputs.RoutingStorageContainerPropertiesArgs.builder
      builder.storageContainers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.iothub.inputs.RoutingEventHubPropertiesArgs.Builder)
    /**
     * @param identity Managed identity properties of routing event hub endpoint.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.iothub.inputs.ManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.iothub.inputs.RoutingEventHubPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.ManagedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iothub.inputs.RoutingPropertiesArgs.Builder)
    /**
     * @param endpoints The properties related to the custom endpoints to which your IoT hub routes messages based on the routing rules. A maximum of 10 custom endpoints are allowed across all endpoint types for paid hubs and only 1 custom endpoint is allowed across all endpoint types for free hubs.
     * @return builder
     */
    inline def endpoints(args: Endofunction[com.pulumi.azurenative.iothub.inputs.RoutingEndpointsArgs.Builder]):
        com.pulumi.azurenative.iothub.inputs.RoutingPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.RoutingEndpointsArgs.builder
      builder.endpoints(args(argsBuilder).build)

    /**
     * @param enrichments The list of user-provided enrichments that the IoT hub applies to messages to be delivered to built-in and custom endpoints. See: https://aka.ms/telemetryoneventgrid
     * @return builder
     */
    inline def enrichments(args: Endofunction[com.pulumi.azurenative.iothub.inputs.EnrichmentPropertiesArgs.Builder]*):
        com.pulumi.azurenative.iothub.inputs.RoutingPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iothub.inputs.EnrichmentPropertiesArgs.builder
      builder.enrichments(args.map(_(argsBuilder).build)*)

    /**
     * @param fallbackRoute The properties of the route that is used as a fall-back route when none of the conditions specified in the &#39;routes&#39; section are met. This is an optional parameter. When this property is not present in the template, the fallback route is disabled by default.
     * @return builder
     */
    inline def fallbackRoute(args: Endofunction[com.pulumi.azurenative.iothub.inputs.FallbackRoutePropertiesArgs.Builder]):
        com.pulumi.azurenative.iothub.inputs.RoutingPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.FallbackRoutePropertiesArgs.builder
      builder.fallbackRoute(args(argsBuilder).build)

    /**
     * @param routes The list of user-provided routing rules that the IoT hub uses to route messages to built-in and custom endpoints. A maximum of 100 routing rules are allowed for paid hubs and a maximum of 5 routing rules are allowed for free hubs.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.iothub.inputs.RoutePropertiesArgs.Builder]*):
        com.pulumi.azurenative.iothub.inputs.RoutingPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iothub.inputs.RoutePropertiesArgs.builder
      builder.routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.iothub.inputs.RoutingServiceBusQueueEndpointPropertiesArgs.Builder)
    /**
     * @param identity Managed identity properties of routing service bus queue endpoint.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.iothub.inputs.ManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.iothub.inputs.RoutingServiceBusQueueEndpointPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.ManagedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iothub.inputs.RoutingServiceBusTopicEndpointPropertiesArgs.Builder)
    /**
     * @param identity Managed identity properties of routing service bus topic endpoint.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.iothub.inputs.ManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.iothub.inputs.RoutingServiceBusTopicEndpointPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.ManagedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iothub.inputs.RoutingStorageContainerPropertiesArgs.Builder)
    /**
     * @param identity Managed identity properties of routing storage endpoint.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.iothub.inputs.ManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.iothub.inputs.RoutingStorageContainerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.ManagedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iothub.inputs.StorageEndpointPropertiesArgs.Builder)
    /**
     * @param identity Managed identity properties of storage endpoint for file upload.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.iothub.inputs.ManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.iothub.inputs.StorageEndpointPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iothub.inputs.ManagedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)
