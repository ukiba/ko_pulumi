package org.ukiba.ko_pulumi
package azurenative

object deviceupdate_ext:
  extension (builder: com.pulumi.azurenative.deviceupdate.AccountArgs.Builder)
    /**
     * @param encryption CMK encryption at rest properties
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.deviceupdate.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.EncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity The type of identity used for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.deviceupdate.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param privateEndpointConnections List of private endpoint connections associated with the account.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def privateEndpointConnections(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.PrivateEndpointConnectionArgs.Builder]*):
        com.pulumi.azurenative.deviceupdate.AccountArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.PrivateEndpointConnectionArgs.builder
      builder.privateEndpointConnections(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.deviceupdate.InstanceArgs.Builder)
    /**
     * @param diagnosticStorageProperties Customer-initiated diagnostic log collection storage properties
     * @return builder
     */
    inline def diagnosticStorageProperties(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.DiagnosticStoragePropertiesArgs.Builder]):
        com.pulumi.azurenative.deviceupdate.InstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.DiagnosticStoragePropertiesArgs.builder
      builder.diagnosticStorageProperties(args(argsBuilder).build)

    /**
     * @param iotHubs List of IoT Hubs associated with the account.
     * @return builder
     */
    inline def iotHubs(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.IotHubSettingsArgs.Builder]*):
        com.pulumi.azurenative.deviceupdate.InstanceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.IotHubSettingsArgs.builder
      builder.iotHubs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.deviceupdate.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.deviceupdate.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceupdate.PrivateEndpointConnectionProxyArgs.Builder)
    /**
     * @param remotePrivateEndpoint Remote private endpoint details.
     * @return builder
     */
    inline def remotePrivateEndpoint(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.RemotePrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.deviceupdate.PrivateEndpointConnectionProxyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.RemotePrivateEndpointArgs.builder
      builder.remotePrivateEndpoint(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceupdate.inputs.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.deviceupdate.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceProxyArgs.Builder)
    /**
     * @param groupConnectivityInformation Group connectivity information.
     * @return builder
     */
    inline def groupConnectivityInformation(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.GroupConnectivityInformationArgs.Builder]*):
        com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceProxyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.GroupConnectivityInformationArgs.builder
      builder.groupConnectivityInformation(args.map(_(argsBuilder).build)*)

    /**
     * @param remotePrivateLinkServiceConnectionState Remote private link service connection state
     * @return builder
     */
    inline def remotePrivateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceProxyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.remotePrivateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceupdate.inputs.RemotePrivateEndpointArgs.Builder)
    /**
     * @param manualPrivateLinkServiceConnections List of private link service connections that need manual approval.
     * @return builder
     */
    inline def manualPrivateLinkServiceConnections(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceConnectionArgs.Builder]*):
        com.pulumi.azurenative.deviceupdate.inputs.RemotePrivateEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceConnectionArgs.builder
      builder.manualPrivateLinkServiceConnections(args.map(_(argsBuilder).build)*)

    /**
     * @param privateLinkServiceConnections List of automatically approved private link service connections.
     * @return builder
     */
    inline def privateLinkServiceConnections(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceConnectionArgs.Builder]*):
        com.pulumi.azurenative.deviceupdate.inputs.RemotePrivateEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceConnectionArgs.builder
      builder.privateLinkServiceConnections(args.map(_(argsBuilder).build)*)

    /**
     * @param privateLinkServiceProxies List of private link service proxies.
     * @return builder
     */
    inline def privateLinkServiceProxies(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceProxyArgs.Builder]*):
        com.pulumi.azurenative.deviceupdate.inputs.RemotePrivateEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.PrivateLinkServiceProxyArgs.builder
      builder.privateLinkServiceProxies(args.map(_(argsBuilder).build)*)
