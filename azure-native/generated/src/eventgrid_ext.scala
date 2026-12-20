package org.ukiba.ko_pulumi
package azurenative

object eventgrid_ext:
  extension (builder: com.pulumi.azurenative.eventgrid.ChannelArgs.Builder)
    /**
     * @param partnerTopicInfo This property should be populated when channelType is PartnerTopic and represents information about the partner topic resource corresponding to the channel.
     * @return builder
     */
    inline def partnerTopicInfo(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.PartnerTopicInfoArgs.Builder]):
        com.pulumi.azurenative.eventgrid.ChannelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.PartnerTopicInfoArgs.builder
      builder.partnerTopicInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.ClientArgs.Builder)
    /**
     * @param clientCertificateAuthentication The client certificate authentication information.
     * @return builder
     */
    inline def clientCertificateAuthentication(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.ClientCertificateAuthenticationArgs.Builder]):
        com.pulumi.azurenative.eventgrid.ClientArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.ClientCertificateAuthenticationArgs.builder
      builder.clientCertificateAuthentication(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.DomainArgs.Builder)
    /**
     * @param eventTypeInfo Event Type Information for the domain. This information is provided by the publisher and can be used by the
     * subscriber to view different types of events that are published.
     * @return builder
     */
    inline def eventTypeInfo(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.EventTypeInfoArgs.Builder]):
        com.pulumi.azurenative.eventgrid.DomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.EventTypeInfoArgs.builder
      builder.eventTypeInfo(args(argsBuilder).build)

    /**
     * @param identity Identity information for the Event Grid Domain resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.IdentityInfoArgs.Builder]):
        com.pulumi.azurenative.eventgrid.DomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.IdentityInfoArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param inboundIpRules This can be used to restrict traffic from specific IPs instead of all IPs. Note: These are considered only if PublicNetworkAccess is enabled.
     * @return builder
     */
    inline def inboundIpRules(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.InboundIpRuleArgs.Builder]*):
        com.pulumi.azurenative.eventgrid.DomainArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventgrid.inputs.InboundIpRuleArgs.builder
      builder.inboundIpRules(args.map(_(argsBuilder).build)*)

    /**
     * @param inputSchemaMapping Information about the InputSchemaMapping which specified the info about mapping event payload.
     * @return builder
     */
    inline def inputSchemaMapping(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.JsonInputSchemaMappingArgs.Builder]):
        com.pulumi.azurenative.eventgrid.DomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.JsonInputSchemaMappingArgs.builder
      builder.inputSchemaMapping(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.DomainEventSubscriptionArgs.Builder)
    /**
     * @param deadLetterDestination The dead letter destination of the event subscription. Any event that cannot be delivered to its&#39; destination is sent to the dead letter destination.
     * Uses Azure Event Grid&#39;s identity to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deadLetterDestination(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.StorageBlobDeadLetterDestinationArgs.Builder]):
        com.pulumi.azurenative.eventgrid.DomainEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.StorageBlobDeadLetterDestinationArgs.builder
      builder.deadLetterDestination(args(argsBuilder).build)

    /**
     * @param deadLetterWithResourceIdentity The dead letter destination of the event subscription. Any event that cannot be delivered to its&#39; destination is sent to the dead letter destination.
     * Uses the managed identity setup on the parent resource (namely, topic or domain) to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deadLetterWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.DomainEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.builder
      builder.deadLetterWithResourceIdentity(args(argsBuilder).build)

    /**
     * @param deliveryWithResourceIdentity Information about the destination where events have to be delivered for the event subscription.
     * Uses the managed identity setup on the parent resource (namely, topic or domain) to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deliveryWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.DomainEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.builder
      builder.deliveryWithResourceIdentity(args(argsBuilder).build)

    /**
     * @param filter Information about the filter for the event subscription.
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionFilterArgs.Builder]):
        com.pulumi.azurenative.eventgrid.DomainEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionFilterArgs.builder
      builder.filter(args(argsBuilder).build)

    /**
     * @param retryPolicy The retry policy for events. This can be used to configure maximum number of delivery attempts and time to live for events.
     * @return builder
     */
    inline def retryPolicy(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.RetryPolicyArgs.Builder]):
        com.pulumi.azurenative.eventgrid.DomainEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.RetryPolicyArgs.builder
      builder.retryPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.DomainTopicEventSubscriptionArgs.Builder)
    /**
     * @param deadLetterDestination The dead letter destination of the event subscription. Any event that cannot be delivered to its&#39; destination is sent to the dead letter destination.
     * Uses Azure Event Grid&#39;s identity to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deadLetterDestination(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.StorageBlobDeadLetterDestinationArgs.Builder]):
        com.pulumi.azurenative.eventgrid.DomainTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.StorageBlobDeadLetterDestinationArgs.builder
      builder.deadLetterDestination(args(argsBuilder).build)

    /**
     * @param deadLetterWithResourceIdentity The dead letter destination of the event subscription. Any event that cannot be delivered to its&#39; destination is sent to the dead letter destination.
     * Uses the managed identity setup on the parent resource (namely, topic or domain) to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deadLetterWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.DomainTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.builder
      builder.deadLetterWithResourceIdentity(args(argsBuilder).build)

    /**
     * @param deliveryWithResourceIdentity Information about the destination where events have to be delivered for the event subscription.
     * Uses the managed identity setup on the parent resource (namely, topic or domain) to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deliveryWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.DomainTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.builder
      builder.deliveryWithResourceIdentity(args(argsBuilder).build)

    /**
     * @param filter Information about the filter for the event subscription.
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionFilterArgs.Builder]):
        com.pulumi.azurenative.eventgrid.DomainTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionFilterArgs.builder
      builder.filter(args(argsBuilder).build)

    /**
     * @param retryPolicy The retry policy for events. This can be used to configure maximum number of delivery attempts and time to live for events.
     * @return builder
     */
    inline def retryPolicy(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.RetryPolicyArgs.Builder]):
        com.pulumi.azurenative.eventgrid.DomainTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.RetryPolicyArgs.builder
      builder.retryPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.EventSubscriptionArgs.Builder)
    /**
     * @param deadLetterDestination The dead letter destination of the event subscription. Any event that cannot be delivered to its&#39; destination is sent to the dead letter destination.
     * Uses Azure Event Grid&#39;s identity to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deadLetterDestination(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.StorageBlobDeadLetterDestinationArgs.Builder]):
        com.pulumi.azurenative.eventgrid.EventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.StorageBlobDeadLetterDestinationArgs.builder
      builder.deadLetterDestination(args(argsBuilder).build)

    /**
     * @param deadLetterWithResourceIdentity The dead letter destination of the event subscription. Any event that cannot be delivered to its&#39; destination is sent to the dead letter destination.
     * Uses the managed identity setup on the parent resource (namely, topic or domain) to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deadLetterWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.EventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.builder
      builder.deadLetterWithResourceIdentity(args(argsBuilder).build)

    /**
     * @param deliveryWithResourceIdentity Information about the destination where events have to be delivered for the event subscription.
     * Uses the managed identity setup on the parent resource (namely, topic or domain) to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deliveryWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.EventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.builder
      builder.deliveryWithResourceIdentity(args(argsBuilder).build)

    /**
     * @param filter Information about the filter for the event subscription.
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionFilterArgs.Builder]):
        com.pulumi.azurenative.eventgrid.EventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionFilterArgs.builder
      builder.filter(args(argsBuilder).build)

    /**
     * @param retryPolicy The retry policy for events. This can be used to configure maximum number of delivery attempts and time to live for events.
     * @return builder
     */
    inline def retryPolicy(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.RetryPolicyArgs.Builder]):
        com.pulumi.azurenative.eventgrid.EventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.RetryPolicyArgs.builder
      builder.retryPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.NamespaceArgs.Builder)
    /**
     * @param identity Identity information for the Namespace resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.IdentityInfoArgs.Builder]):
        com.pulumi.azurenative.eventgrid.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.IdentityInfoArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param inboundIpRules This can be used to restrict traffic from specific IPs instead of all IPs. Note: These are considered only if PublicNetworkAccess is enabled.
     * @return builder
     */
    inline def inboundIpRules(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.InboundIpRuleArgs.Builder]*):
        com.pulumi.azurenative.eventgrid.NamespaceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventgrid.inputs.InboundIpRuleArgs.builder
      builder.inboundIpRules(args.map(_(argsBuilder).build)*)

    /**
     * @param privateEndpointConnections List of private endpoint connections.
     * @return builder
     */
    inline def privateEndpointConnections(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.PrivateEndpointConnectionArgs.Builder]*):
        com.pulumi.azurenative.eventgrid.NamespaceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventgrid.inputs.PrivateEndpointConnectionArgs.builder
      builder.privateEndpointConnections(args.map(_(argsBuilder).build)*)

    /**
     * @param sku Represents available Sku pricing tiers.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.NamespaceSkuArgs.Builder]):
        com.pulumi.azurenative.eventgrid.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.NamespaceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param topicSpacesConfiguration Topic spaces configuration information for the namespace resource
     * @return builder
     */
    inline def topicSpacesConfiguration(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.TopicSpacesConfigurationArgs.Builder]):
        com.pulumi.azurenative.eventgrid.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.TopicSpacesConfigurationArgs.builder
      builder.topicSpacesConfiguration(args(argsBuilder).build)

    /**
     * @param topicsConfiguration Topics configuration information for the namespace resource
     * @return builder
     */
    inline def topicsConfiguration(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.TopicsConfigurationArgs.Builder]):
        com.pulumi.azurenative.eventgrid.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.TopicsConfigurationArgs.builder
      builder.topicsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.NamespaceTopicEventSubscriptionArgs.Builder)
    /**
     * @param deliveryConfiguration Information about the delivery configuration of the event subscription.
     * @return builder
     */
    inline def deliveryConfiguration(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeliveryConfigurationArgs.Builder]):
        com.pulumi.azurenative.eventgrid.NamespaceTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeliveryConfigurationArgs.builder
      builder.deliveryConfiguration(args(argsBuilder).build)

    /**
     * @param filtersConfiguration Information about the filter for the event subscription.
     * @return builder
     */
    inline def filtersConfiguration(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.FiltersConfigurationArgs.Builder]):
        com.pulumi.azurenative.eventgrid.NamespaceTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.FiltersConfigurationArgs.builder
      builder.filtersConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.PartnerConfigurationArgs.Builder)
    /**
     * @param partnerAuthorization The details of authorized partners.
     * @return builder
     */
    inline def partnerAuthorization(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.PartnerAuthorizationArgs.Builder]):
        com.pulumi.azurenative.eventgrid.PartnerConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.PartnerAuthorizationArgs.builder
      builder.partnerAuthorization(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.PartnerNamespaceArgs.Builder)
    /**
     * @param inboundIpRules This can be used to restrict traffic from specific IPs instead of all IPs. Note: These are considered only if PublicNetworkAccess is enabled.
     * @return builder
     */
    inline def inboundIpRules(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.InboundIpRuleArgs.Builder]*):
        com.pulumi.azurenative.eventgrid.PartnerNamespaceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventgrid.inputs.InboundIpRuleArgs.builder
      builder.inboundIpRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.eventgrid.PartnerTopicArgs.Builder)
    /**
     * @param eventTypeInfo Event Type information from the corresponding event channel.
     * @return builder
     */
    inline def eventTypeInfo(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.EventTypeInfoArgs.Builder]):
        com.pulumi.azurenative.eventgrid.PartnerTopicArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.EventTypeInfoArgs.builder
      builder.eventTypeInfo(args(argsBuilder).build)

    /**
     * @param identity Identity information for the Partner Topic resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.IdentityInfoArgs.Builder]):
        com.pulumi.azurenative.eventgrid.PartnerTopicArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.IdentityInfoArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.PartnerTopicEventSubscriptionArgs.Builder)
    /**
     * @param deadLetterDestination The dead letter destination of the event subscription. Any event that cannot be delivered to its&#39; destination is sent to the dead letter destination.
     * Uses Azure Event Grid&#39;s identity to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deadLetterDestination(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.StorageBlobDeadLetterDestinationArgs.Builder]):
        com.pulumi.azurenative.eventgrid.PartnerTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.StorageBlobDeadLetterDestinationArgs.builder
      builder.deadLetterDestination(args(argsBuilder).build)

    /**
     * @param deadLetterWithResourceIdentity The dead letter destination of the event subscription. Any event that cannot be delivered to its&#39; destination is sent to the dead letter destination.
     * Uses the managed identity setup on the parent resource (namely, topic or domain) to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deadLetterWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.PartnerTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.builder
      builder.deadLetterWithResourceIdentity(args(argsBuilder).build)

    /**
     * @param deliveryWithResourceIdentity Information about the destination where events have to be delivered for the event subscription.
     * Uses the managed identity setup on the parent resource (namely, topic or domain) to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deliveryWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.PartnerTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.builder
      builder.deliveryWithResourceIdentity(args(argsBuilder).build)

    /**
     * @param filter Information about the filter for the event subscription.
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionFilterArgs.Builder]):
        com.pulumi.azurenative.eventgrid.PartnerTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionFilterArgs.builder
      builder.filter(args(argsBuilder).build)

    /**
     * @param retryPolicy The retry policy for events. This can be used to configure maximum number of delivery attempts and time to live for events.
     * @return builder
     */
    inline def retryPolicy(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.RetryPolicyArgs.Builder]):
        com.pulumi.azurenative.eventgrid.PartnerTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.RetryPolicyArgs.builder
      builder.retryPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint The Private Endpoint resource for this Connection.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.eventgrid.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Details about the state of the connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.ConnectionStateArgs.Builder]):
        com.pulumi.azurenative.eventgrid.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.ConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.SystemTopicArgs.Builder)
    /**
     * @param identity Identity information for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.IdentityInfoArgs.Builder]):
        com.pulumi.azurenative.eventgrid.SystemTopicArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.IdentityInfoArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.SystemTopicEventSubscriptionArgs.Builder)
    /**
     * @param deadLetterDestination The dead letter destination of the event subscription. Any event that cannot be delivered to its&#39; destination is sent to the dead letter destination.
     * Uses Azure Event Grid&#39;s identity to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deadLetterDestination(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.StorageBlobDeadLetterDestinationArgs.Builder]):
        com.pulumi.azurenative.eventgrid.SystemTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.StorageBlobDeadLetterDestinationArgs.builder
      builder.deadLetterDestination(args(argsBuilder).build)

    /**
     * @param deadLetterWithResourceIdentity The dead letter destination of the event subscription. Any event that cannot be delivered to its&#39; destination is sent to the dead letter destination.
     * Uses the managed identity setup on the parent resource (namely, topic or domain) to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deadLetterWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.SystemTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.builder
      builder.deadLetterWithResourceIdentity(args(argsBuilder).build)

    /**
     * @param deliveryWithResourceIdentity Information about the destination where events have to be delivered for the event subscription.
     * Uses the managed identity setup on the parent resource (namely, topic or domain) to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deliveryWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.SystemTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.builder
      builder.deliveryWithResourceIdentity(args(argsBuilder).build)

    /**
     * @param filter Information about the filter for the event subscription.
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionFilterArgs.Builder]):
        com.pulumi.azurenative.eventgrid.SystemTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionFilterArgs.builder
      builder.filter(args(argsBuilder).build)

    /**
     * @param retryPolicy The retry policy for events. This can be used to configure maximum number of delivery attempts and time to live for events.
     * @return builder
     */
    inline def retryPolicy(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.RetryPolicyArgs.Builder]):
        com.pulumi.azurenative.eventgrid.SystemTopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.RetryPolicyArgs.builder
      builder.retryPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.TopicArgs.Builder)
    /**
     * @param eventTypeInfo Event Type Information for the user topic. This information is provided by the publisher and can be used by the
     * subscriber to view different types of events that are published.
     * @return builder
     */
    inline def eventTypeInfo(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.EventTypeInfoArgs.Builder]):
        com.pulumi.azurenative.eventgrid.TopicArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.EventTypeInfoArgs.builder
      builder.eventTypeInfo(args(argsBuilder).build)

    /**
     * @param identity Identity information for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.IdentityInfoArgs.Builder]):
        com.pulumi.azurenative.eventgrid.TopicArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.IdentityInfoArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param inboundIpRules This can be used to restrict traffic from specific IPs instead of all IPs. Note: These are considered only if PublicNetworkAccess is enabled.
     * @return builder
     */
    inline def inboundIpRules(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.InboundIpRuleArgs.Builder]*):
        com.pulumi.azurenative.eventgrid.TopicArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventgrid.inputs.InboundIpRuleArgs.builder
      builder.inboundIpRules(args.map(_(argsBuilder).build)*)

    /**
     * @param inputSchemaMapping This enables publishing using custom event schemas. An InputSchemaMapping can be specified to map various properties of a source schema to various required properties of the EventGridEvent schema.
     * @return builder
     */
    inline def inputSchemaMapping(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.JsonInputSchemaMappingArgs.Builder]):
        com.pulumi.azurenative.eventgrid.TopicArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.JsonInputSchemaMappingArgs.builder
      builder.inputSchemaMapping(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.TopicEventSubscriptionArgs.Builder)
    /**
     * @param deadLetterDestination The dead letter destination of the event subscription. Any event that cannot be delivered to its&#39; destination is sent to the dead letter destination.
     * Uses Azure Event Grid&#39;s identity to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deadLetterDestination(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.StorageBlobDeadLetterDestinationArgs.Builder]):
        com.pulumi.azurenative.eventgrid.TopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.StorageBlobDeadLetterDestinationArgs.builder
      builder.deadLetterDestination(args(argsBuilder).build)

    /**
     * @param deadLetterWithResourceIdentity The dead letter destination of the event subscription. Any event that cannot be delivered to its&#39; destination is sent to the dead letter destination.
     * Uses the managed identity setup on the parent resource (namely, topic or domain) to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deadLetterWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.TopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.builder
      builder.deadLetterWithResourceIdentity(args(argsBuilder).build)

    /**
     * @param deliveryWithResourceIdentity Information about the destination where events have to be delivered for the event subscription.
     * Uses the managed identity setup on the parent resource (namely, topic or domain) to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deliveryWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.TopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.builder
      builder.deliveryWithResourceIdentity(args(argsBuilder).build)

    /**
     * @param filter Information about the filter for the event subscription.
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionFilterArgs.Builder]):
        com.pulumi.azurenative.eventgrid.TopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionFilterArgs.builder
      builder.filter(args(argsBuilder).build)

    /**
     * @param retryPolicy The retry policy for events. This can be used to configure maximum number of delivery attempts and time to live for events.
     * @return builder
     */
    inline def retryPolicy(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.RetryPolicyArgs.Builder]):
        com.pulumi.azurenative.eventgrid.TopicEventSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.RetryPolicyArgs.builder
      builder.retryPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.CustomDomainConfigurationArgs.Builder)
    /**
     * @param identity Identity info for accessing the certificate for the custom domain. This identity info must match an identity that has been set on the namespace.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.CustomDomainIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.CustomDomainConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.CustomDomainIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.Builder)
    /**
     * @param deadLetterDestination Information about the destination where events have to be delivered for the event subscription.
     * Uses the managed identity setup on the parent resource (namely, topic or domain) to acquire the authentication tokens being used during dead-lettering.
     * @return builder
     */
    inline def deadLetterDestination(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.StorageBlobDeadLetterDestinationArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.StorageBlobDeadLetterDestinationArgs.builder
      builder.deadLetterDestination(args(argsBuilder).build)

    /**
     * @param identity The identity to use when dead-lettering events.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.DeliveryConfigurationArgs.Builder)
    /**
     * @param push This property should be populated when deliveryMode is push and represents information about the push subscription.
     * @return builder
     */
    inline def push(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.PushInfoArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.DeliveryConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.PushInfoArgs.builder
      builder.push(args(argsBuilder).build)

    /**
     * @param queue This property should be populated when deliveryMode is queue and represents information about the queue subscription.
     * @return builder
     */
    inline def queue(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.QueueInfoArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.DeliveryConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.QueueInfoArgs.builder
      builder.queue(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.Builder)
    /**
     * @param identity The identity to use when delivering events.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.EventSubscriptionIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.EventTypeInfoArgs.Builder)
    /**
     * @param inlineEventTypes A collection of inline event types for the resource. The inline event type keys are of type string which represents the name of the event.
     * An example of a valid inline event name is &#34;Contoso.OrderCreated&#34;.
     * The inline event type values are of type InlineEventProperties and will contain additional information for every inline event type.
     * @return builder
     */
    inline def inlineEventTypes(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.eventgrid.inputs.InlineEventPropertiesArgs.Builder, com.pulumi.azurenative.eventgrid.inputs.InlineEventPropertiesArgs]]):
        com.pulumi.azurenative.eventgrid.inputs.EventTypeInfoArgs.Builder =
      builder.inlineEventTypes(entries(MapEntries.empty(args => args(com.pulumi.azurenative.eventgrid.inputs.InlineEventPropertiesArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.IdentityInfoArgs.Builder)
    /**
     * @param userAssignedIdentities The list of user identities associated with the resource. The user identity dictionary key references will be ARM resource ids in the form:
     * &#39;/subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.ManagedIdentity/userAssignedIdentities/{identityName}&#39;.
     * This property is currently not used and reserved for future usage.
     * @return builder
     */
    inline def userAssignedIdentities(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.eventgrid.inputs.UserIdentityPropertiesArgs.Builder, com.pulumi.azurenative.eventgrid.inputs.UserIdentityPropertiesArgs]]):
        com.pulumi.azurenative.eventgrid.inputs.IdentityInfoArgs.Builder =
      builder.userAssignedIdentities(entries(MapEntries.empty(args => args(com.pulumi.azurenative.eventgrid.inputs.UserIdentityPropertiesArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.JsonInputSchemaMappingArgs.Builder)
    /**
     * @param dataVersion The mapping information for the DataVersion property of the Event Grid Event.
     * @return builder
     */
    inline def dataVersion(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.JsonFieldWithDefaultArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.JsonInputSchemaMappingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.JsonFieldWithDefaultArgs.builder
      builder.dataVersion(args(argsBuilder).build)

    /**
     * @param eventTime The mapping information for the EventTime property of the Event Grid Event.
     * @return builder
     */
    inline def eventTime(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.JsonFieldArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.JsonInputSchemaMappingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.JsonFieldArgs.builder
      builder.eventTime(args(argsBuilder).build)

    /**
     * @param eventType The mapping information for the EventType property of the Event Grid Event.
     * @return builder
     */
    inline def eventType(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.JsonFieldWithDefaultArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.JsonInputSchemaMappingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.JsonFieldWithDefaultArgs.builder
      builder.eventType(args(argsBuilder).build)

    /**
     * @param id The mapping information for the Id property of the Event Grid Event.
     * @return builder
     */
    inline def id(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.JsonFieldArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.JsonInputSchemaMappingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.JsonFieldArgs.builder
      builder.id(args(argsBuilder).build)

    /**
     * @param subject The mapping information for the Subject property of the Event Grid Event.
     * @return builder
     */
    inline def subject(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.JsonFieldWithDefaultArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.JsonInputSchemaMappingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.JsonFieldWithDefaultArgs.builder
      builder.subject(args(argsBuilder).build)

    /**
     * @param topic The mapping information for the Topic property of the Event Grid Event.
     * @return builder
     */
    inline def topic(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.JsonFieldArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.JsonInputSchemaMappingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.JsonFieldArgs.builder
      builder.topic(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.PartnerAuthorizationArgs.Builder)
    /**
     * @param authorizedPartnersList The list of authorized partners.
     * @return builder
     */
    inline def authorizedPartnersList(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.PartnerArgs.Builder]*):
        com.pulumi.azurenative.eventgrid.inputs.PartnerAuthorizationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventgrid.inputs.PartnerArgs.builder
      builder.authorizedPartnersList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.PartnerTopicInfoArgs.Builder)
    /**
     * @param eventTypeInfo Event Type Information for the partner topic. This information is provided by the publisher and can be used by the
     * subscriber to view different types of events that are published.
     * @return builder
     */
    inline def eventTypeInfo(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.EventTypeInfoArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.PartnerTopicInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.EventTypeInfoArgs.builder
      builder.eventTypeInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint The Private Endpoint resource for this Connection.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Details about the state of the connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.ConnectionStateArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.ConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.PushInfoArgs.Builder)
    /**
     * @param deadLetterDestinationWithResourceIdentity The dead letter destination of the event subscription. Any event that cannot be delivered to its&#39; destination is sent to the dead letter destination.
     * Uses the managed identity setup on the parent resource (namely, namespace) to acquire the authentication tokens being used during dead-lettering.
     * @return builder
     */
    inline def deadLetterDestinationWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.PushInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.builder
      builder.deadLetterDestinationWithResourceIdentity(args(argsBuilder).build)

    /**
     * @param deliveryWithResourceIdentity Information about the destination where events have to be delivered for the event subscription.
     * Uses the managed identity setup on the parent resource (namely, topic or domain) to acquire the authentication tokens being used during delivery.
     * @return builder
     */
    inline def deliveryWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.PushInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeliveryWithResourceIdentityArgs.builder
      builder.deliveryWithResourceIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.QueueInfoArgs.Builder)
    /**
     * @param deadLetterDestinationWithResourceIdentity The dead letter destination of the event subscription. Any event that cannot be delivered to its&#39; destination is sent to the dead letter destination.
     * Uses the managed identity setup on the parent resource (namely, topic) to acquire the authentication tokens being used during delivery / dead-lettering.
     * @return builder
     */
    inline def deadLetterDestinationWithResourceIdentity(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.QueueInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DeadLetterWithResourceIdentityArgs.builder
      builder.deadLetterDestinationWithResourceIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.RoutingEnrichmentsArgs.Builder)
    inline def dynamic(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.DynamicRoutingEnrichmentArgs.Builder]*):
        com.pulumi.azurenative.eventgrid.inputs.RoutingEnrichmentsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventgrid.inputs.DynamicRoutingEnrichmentArgs.builder
      builder.dynamic(args.map(_(argsBuilder).build)*)

    inline def static_(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.StaticStringRoutingEnrichmentArgs.Builder]*):
        com.pulumi.azurenative.eventgrid.inputs.RoutingEnrichmentsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventgrid.inputs.StaticStringRoutingEnrichmentArgs.builder
      builder.static_(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.TopicSpacesConfigurationArgs.Builder)
    /**
     * @param customDomains List of custom domain configurations for the namespace.
     * @return builder
     */
    inline def customDomains(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.CustomDomainConfigurationArgs.Builder]*):
        com.pulumi.azurenative.eventgrid.inputs.TopicSpacesConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventgrid.inputs.CustomDomainConfigurationArgs.builder
      builder.customDomains(args.map(_(argsBuilder).build)*)

    /**
     * @param routingEnrichments Routing enrichments for topic spaces configuration
     * @return builder
     */
    inline def routingEnrichments(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.RoutingEnrichmentsArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.TopicSpacesConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.RoutingEnrichmentsArgs.builder
      builder.routingEnrichments(args(argsBuilder).build)

    /**
     * @param routingIdentityInfo Routing identity info for topic spaces configuration.
     * @return builder
     */
    inline def routingIdentityInfo(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.RoutingIdentityInfoArgs.Builder]):
        com.pulumi.azurenative.eventgrid.inputs.TopicSpacesConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.RoutingIdentityInfoArgs.builder
      builder.routingIdentityInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventgrid.inputs.TopicsConfigurationArgs.Builder)
    /**
     * @param customDomains List of custom domain configurations for the namespace.
     * @return builder
     */
    inline def customDomains(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.CustomDomainConfigurationArgs.Builder]*):
        com.pulumi.azurenative.eventgrid.inputs.TopicsConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventgrid.inputs.CustomDomainConfigurationArgs.builder
      builder.customDomains(args.map(_(argsBuilder).build)*)
