package org.ukiba.ko_pulumi
package azurenative

object servicebus_ext:
  extension (builder: com.pulumi.azurenative.servicebus.DefaultRuleArgs.Builder)
    /**
     * @param action Represents the filter actions which are allowed for the transformation of a message that have been matched by a filter expression.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.ActionArgs.Builder]):
        com.pulumi.azurenative.servicebus.DefaultRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.ActionArgs.builder
      builder.action(args(argsBuilder).build)

    /**
     * @param correlationFilter Properties of correlationFilter
     * @return builder
     */
    inline def correlationFilter(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.CorrelationFilterArgs.Builder]):
        com.pulumi.azurenative.servicebus.DefaultRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.CorrelationFilterArgs.builder
      builder.correlationFilter(args(argsBuilder).build)

    /**
     * @param sqlFilter Properties of sqlFilter
     * @return builder
     */
    inline def sqlFilter(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.SqlFilterArgs.Builder]):
        com.pulumi.azurenative.servicebus.DefaultRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.SqlFilterArgs.builder
      builder.sqlFilter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicebus.NamespaceArgs.Builder)
    /**
     * @param encryption Properties of BYOK Encryption description
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.servicebus.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.EncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param geoDataReplication Geo Data Replication settings for the namespace
     * @return builder
     */
    inline def geoDataReplication(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.GeoDataReplicationPropertiesArgs.Builder]):
        com.pulumi.azurenative.servicebus.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.GeoDataReplicationPropertiesArgs.builder
      builder.geoDataReplication(args(argsBuilder).build)

    /**
     * @param identity Properties of BYOK Identity description
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.servicebus.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    inline def platformCapabilities(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.PlatformCapabilitiesArgs.Builder]):
        com.pulumi.azurenative.servicebus.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.PlatformCapabilitiesArgs.builder
      builder.platformCapabilities(args(argsBuilder).build)

    /**
     * @param privateEndpointConnections List of private endpoint connections.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def privateEndpointConnections(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.PrivateEndpointConnectionArgs.Builder]*):
        com.pulumi.azurenative.servicebus.NamespaceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicebus.inputs.PrivateEndpointConnectionArgs.builder
      builder.privateEndpointConnections(args.map(_(argsBuilder).build)*)

    /**
     * @param sku Properties of SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.SBSkuArgs.Builder]):
        com.pulumi.azurenative.servicebus.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.SBSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicebus.NamespaceNetworkRuleSetArgs.Builder)
    /**
     * @param ipRules List of IpRules
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.NWRuleSetIpRulesArgs.Builder]*):
        com.pulumi.azurenative.servicebus.NamespaceNetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicebus.inputs.NWRuleSetIpRulesArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetworkRules List VirtualNetwork Rules
     * @return builder
     */
    inline def virtualNetworkRules(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.NWRuleSetVirtualNetworkRulesArgs.Builder]*):
        com.pulumi.azurenative.servicebus.NamespaceNetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicebus.inputs.NWRuleSetVirtualNetworkRulesArgs.builder
      builder.virtualNetworkRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicebus.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint The Private Endpoint resource for this Connection.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.servicebus.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Details about the state of the connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.ConnectionStateArgs.Builder]):
        com.pulumi.azurenative.servicebus.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.ConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicebus.RuleArgs.Builder)
    /**
     * @param action Represents the filter actions which are allowed for the transformation of a message that have been matched by a filter expression.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.ActionArgs.Builder]):
        com.pulumi.azurenative.servicebus.RuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.ActionArgs.builder
      builder.action(args(argsBuilder).build)

    /**
     * @param correlationFilter Properties of correlationFilter
     * @return builder
     */
    inline def correlationFilter(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.CorrelationFilterArgs.Builder]):
        com.pulumi.azurenative.servicebus.RuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.CorrelationFilterArgs.builder
      builder.correlationFilter(args(argsBuilder).build)

    /**
     * @param sqlFilter Properties of sqlFilter
     * @return builder
     */
    inline def sqlFilter(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.SqlFilterArgs.Builder]):
        com.pulumi.azurenative.servicebus.RuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.SqlFilterArgs.builder
      builder.sqlFilter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicebus.SubscriptionArgs.Builder)
    /**
     * @param clientAffineProperties Properties specific to client affine subscriptions.
     * @return builder
     */
    inline def clientAffineProperties(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.SBClientAffinePropertiesArgs.Builder]):
        com.pulumi.azurenative.servicebus.SubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.SBClientAffinePropertiesArgs.builder
      builder.clientAffineProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicebus.inputs.EncryptionArgs.Builder)
    /**
     * @param keyVaultProperties Properties of KeyVault
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.KeyVaultPropertiesArgs.Builder]*):
        com.pulumi.azurenative.servicebus.inputs.EncryptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicebus.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicebus.inputs.GeoDataReplicationPropertiesArgs.Builder)
    /**
     * @param locations A list of regions where replicas of the namespace are maintained.
     * @return builder
     */
    inline def locations(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.NamespaceReplicaLocationArgs.Builder]*):
        com.pulumi.azurenative.servicebus.inputs.GeoDataReplicationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicebus.inputs.NamespaceReplicaLocationArgs.builder
      builder.locations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicebus.inputs.KeyVaultPropertiesArgs.Builder)
    inline def identity(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.UserAssignedIdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.servicebus.inputs.KeyVaultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.UserAssignedIdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicebus.inputs.NWRuleSetVirtualNetworkRulesArgs.Builder)
    /**
     * @param subnet Subnet properties
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.SubnetArgs.Builder]):
        com.pulumi.azurenative.servicebus.inputs.NWRuleSetVirtualNetworkRulesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.SubnetArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicebus.inputs.PlatformCapabilitiesArgs.Builder)
    inline def confidentialCompute(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.ConfidentialComputeArgs.Builder]):
        com.pulumi.azurenative.servicebus.inputs.PlatformCapabilitiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.ConfidentialComputeArgs.builder
      builder.confidentialCompute(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicebus.inputs.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint The Private Endpoint resource for this Connection.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.servicebus.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Details about the state of the connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.servicebus.inputs.ConnectionStateArgs.Builder]):
        com.pulumi.azurenative.servicebus.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicebus.inputs.ConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)
