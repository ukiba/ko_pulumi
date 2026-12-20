package org.ukiba.ko_pulumi
package azurenative

object powerbi_ext:
  extension (builder: com.pulumi.azurenative.powerbi.PowerBIResourceArgs.Builder)
    /**
     * @param privateEndpointConnections Specifies the private endpoint connections of the resource.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def privateEndpointConnections(args: Endofunction[com.pulumi.azurenative.powerbi.inputs.PrivateEndpointConnectionArgs.Builder]*):
        com.pulumi.azurenative.powerbi.PowerBIResourceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.powerbi.inputs.PrivateEndpointConnectionArgs.builder
      builder.privateEndpointConnections(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.powerbi.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint Specifies the private endpoint.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.powerbi.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.powerbi.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerbi.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Specifies the connection state.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.powerbi.inputs.ConnectionStateArgs.Builder]):
        com.pulumi.azurenative.powerbi.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerbi.inputs.ConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.powerbi.WorkspaceCollectionArgs.Builder)
    inline def sku(args: Endofunction[com.pulumi.azurenative.powerbi.inputs.AzureSkuArgs.Builder]):
        com.pulumi.azurenative.powerbi.WorkspaceCollectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerbi.inputs.AzureSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.powerbi.inputs.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint Specifies the private endpoint.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.powerbi.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.powerbi.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerbi.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Specifies the connection state.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.powerbi.inputs.ConnectionStateArgs.Builder]):
        com.pulumi.azurenative.powerbi.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerbi.inputs.ConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)
