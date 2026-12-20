package org.ukiba.ko_pulumi
package azurenative

object digitaltwins_ext:
  extension (builder: com.pulumi.azurenative.digitaltwins.DigitalTwinArgs.Builder)
    /**
     * @param identity The managed identity for the DigitalTwinsInstance.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.DigitalTwinsIdentityArgs.Builder]):
        com.pulumi.azurenative.digitaltwins.DigitalTwinArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.DigitalTwinsIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param privateEndpointConnections The private endpoint connections.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def privateEndpointConnections(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.PrivateEndpointConnectionArgs.Builder]*):
        com.pulumi.azurenative.digitaltwins.DigitalTwinArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.PrivateEndpointConnectionArgs.builder
      builder.privateEndpointConnections(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.digitaltwins.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties The connection properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.ConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.digitaltwins.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.ConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.digitaltwins.TimeSeriesDatabaseConnectionArgs.Builder)
    /**
     * @param properties Properties of a specific time series database connection.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.AzureDataExplorerConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.digitaltwins.TimeSeriesDatabaseConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.AzureDataExplorerConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.digitaltwins.inputs.AzureDataExplorerConnectionPropertiesArgs.Builder)
    /**
     * @param identity Managed identity properties for the time series database connection resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.ManagedIdentityReferenceArgs.Builder]):
        com.pulumi.azurenative.digitaltwins.inputs.AzureDataExplorerConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.ManagedIdentityReferenceArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.digitaltwins.inputs.ConnectionPropertiesArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState The connection state.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.ConnectionPropertiesPrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.digitaltwins.inputs.ConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.ConnectionPropertiesPrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.digitaltwins.inputs.EventGridArgs.Builder)
    /**
     * @param identity Managed identity properties for the endpoint.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.ManagedIdentityReferenceArgs.Builder]):
        com.pulumi.azurenative.digitaltwins.inputs.EventGridArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.ManagedIdentityReferenceArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.digitaltwins.inputs.EventHubArgs.Builder)
    /**
     * @param identity Managed identity properties for the endpoint.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.ManagedIdentityReferenceArgs.Builder]):
        com.pulumi.azurenative.digitaltwins.inputs.EventHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.ManagedIdentityReferenceArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.digitaltwins.inputs.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties The connection properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.ConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.digitaltwins.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.ConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.digitaltwins.inputs.ServiceBusArgs.Builder)
    /**
     * @param identity Managed identity properties for the endpoint.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.ManagedIdentityReferenceArgs.Builder]):
        com.pulumi.azurenative.digitaltwins.inputs.ServiceBusArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.ManagedIdentityReferenceArgs.builder
      builder.identity(args(argsBuilder).build)
