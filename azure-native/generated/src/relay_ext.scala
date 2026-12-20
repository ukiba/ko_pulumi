package org.ukiba.ko_pulumi
package azurenative

object relay_ext:
  extension (builder: com.pulumi.azurenative.relay.NamespaceArgs.Builder)
    /**
     * @param privateEndpointConnections List of private endpoint connections.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def privateEndpointConnections(args: Endofunction[com.pulumi.azurenative.relay.inputs.PrivateEndpointConnectionArgs.Builder]*):
        com.pulumi.azurenative.relay.NamespaceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.relay.inputs.PrivateEndpointConnectionArgs.builder
      builder.privateEndpointConnections(args.map(_(argsBuilder).build)*)

    /**
     * @param sku SKU of the namespace.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.relay.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.relay.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.relay.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint The Private Endpoint resource for this Connection.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.relay.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.relay.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Details about the state of the connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.relay.inputs.ConnectionStateArgs.Builder]):
        com.pulumi.azurenative.relay.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.ConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.relay.inputs.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint The Private Endpoint resource for this Connection.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.relay.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.relay.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Details about the state of the connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.relay.inputs.ConnectionStateArgs.Builder]):
        com.pulumi.azurenative.relay.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.relay.inputs.ConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)
