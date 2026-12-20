package org.ukiba.ko_pulumi
package azurenative

object eventhub_ext:
  extension (builder: com.pulumi.azurenative.eventhub.ApplicationGroupArgs.Builder)
    /**
     * @param policies List of group policies that define the behavior of application group. The policies can support resource governance scenarios such as limiting ingress or egress traffic.
     * @return builder
     */
    inline def policies(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.ThrottlingPolicyArgs.Builder]*):
        com.pulumi.azurenative.eventhub.ApplicationGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventhub.inputs.ThrottlingPolicyArgs.builder
      builder.policies(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.eventhub.ClusterArgs.Builder)
    /**
     * @param sku Properties of the cluster SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.ClusterSkuArgs.Builder]):
        com.pulumi.azurenative.eventhub.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.ClusterSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventhub.EventHubArgs.Builder)
    /**
     * @param captureDescription Properties of capture description
     * @return builder
     */
    inline def captureDescription(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.CaptureDescriptionArgs.Builder]):
        com.pulumi.azurenative.eventhub.EventHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.CaptureDescriptionArgs.builder
      builder.captureDescription(args(argsBuilder).build)

    /**
     * @param retentionDescription Event Hub retention settings
     * @return builder
     */
    inline def retentionDescription(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.RetentionDescriptionArgs.Builder]):
        com.pulumi.azurenative.eventhub.EventHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.RetentionDescriptionArgs.builder
      builder.retentionDescription(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventhub.NamespaceArgs.Builder)
    /**
     * @param encryption Properties of BYOK Encryption description
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.eventhub.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.EncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity Properties of BYOK Identity description
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.eventhub.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param privateEndpointConnections List of private endpoint connections.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def privateEndpointConnections(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.PrivateEndpointConnectionArgs.Builder]*):
        com.pulumi.azurenative.eventhub.NamespaceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventhub.inputs.PrivateEndpointConnectionArgs.builder
      builder.privateEndpointConnections(args.map(_(argsBuilder).build)*)

    /**
     * @param sku Properties of sku resource
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.eventhub.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventhub.NamespaceNetworkRuleSetArgs.Builder)
    /**
     * @param ipRules List of IpRules
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.NWRuleSetIpRulesArgs.Builder]*):
        com.pulumi.azurenative.eventhub.NamespaceNetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventhub.inputs.NWRuleSetIpRulesArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetworkRules List VirtualNetwork Rules
     * @return builder
     */
    inline def virtualNetworkRules(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.NWRuleSetVirtualNetworkRulesArgs.Builder]*):
        com.pulumi.azurenative.eventhub.NamespaceNetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventhub.inputs.NWRuleSetVirtualNetworkRulesArgs.builder
      builder.virtualNetworkRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.eventhub.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint The Private Endpoint resource for this Connection.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.eventhub.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Details about the state of the connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.ConnectionStateArgs.Builder]):
        com.pulumi.azurenative.eventhub.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.ConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventhub.inputs.CaptureDescriptionArgs.Builder)
    /**
     * @param destination Properties of Destination where capture will be stored. (Storage Account, Blob Names)
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.DestinationArgs.Builder]):
        com.pulumi.azurenative.eventhub.inputs.CaptureDescriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.DestinationArgs.builder
      builder.destination(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventhub.inputs.DestinationArgs.Builder)
    /**
     * @param identity A value that indicates whether capture description is enabled.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.CaptureIdentityArgs.Builder]):
        com.pulumi.azurenative.eventhub.inputs.DestinationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.CaptureIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventhub.inputs.EncryptionArgs.Builder)
    /**
     * @param keyVaultProperties Properties of KeyVault
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.KeyVaultPropertiesArgs.Builder]*):
        com.pulumi.azurenative.eventhub.inputs.EncryptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.eventhub.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.eventhub.inputs.KeyVaultPropertiesArgs.Builder)
    inline def identity(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.UserAssignedIdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.eventhub.inputs.KeyVaultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.UserAssignedIdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventhub.inputs.NWRuleSetVirtualNetworkRulesArgs.Builder)
    /**
     * @param subnet Subnet properties
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.SubnetArgs.Builder]):
        com.pulumi.azurenative.eventhub.inputs.NWRuleSetVirtualNetworkRulesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.SubnetArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.eventhub.inputs.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint The Private Endpoint resource for this Connection.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.eventhub.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Details about the state of the connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.eventhub.inputs.ConnectionStateArgs.Builder]):
        com.pulumi.azurenative.eventhub.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.eventhub.inputs.ConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)
