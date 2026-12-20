package org.ukiba.ko_pulumi
package azurenative

object datareplication_ext:
  extension (builder: com.pulumi.azurenative.datareplication.DraArgs.Builder)
    /**
     * @param properties Dra model properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.DraModelPropertiesArgs.Builder]):
        com.pulumi.azurenative.datareplication.DraArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.DraModelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datareplication.FabricAgentArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.FabricAgentModelPropertiesArgs.Builder]):
        com.pulumi.azurenative.datareplication.FabricAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.FabricAgentModelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datareplication.FabricArgs.Builder)
    /**
     * @param properties Fabric model properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.FabricModelPropertiesArgs.Builder]):
        com.pulumi.azurenative.datareplication.FabricArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.FabricModelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datareplication.PolicyArgs.Builder)
    /**
     * @param properties Policy model properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.PolicyModelPropertiesArgs.Builder]):
        com.pulumi.azurenative.datareplication.PolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.PolicyModelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datareplication.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.PrivateEndpointConnectionResponsePropertiesArgs.Builder]):
        com.pulumi.azurenative.datareplication.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.PrivateEndpointConnectionResponsePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datareplication.ProtectedItemArgs.Builder)
    /**
     * @param properties Protected item model properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.ProtectedItemModelPropertiesArgs.Builder]):
        com.pulumi.azurenative.datareplication.ProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.ProtectedItemModelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datareplication.ReplicationExtensionArgs.Builder)
    /**
     * @param properties Replication extension model properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.ReplicationExtensionModelPropertiesArgs.Builder]):
        com.pulumi.azurenative.datareplication.ReplicationExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.ReplicationExtensionModelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datareplication.VaultArgs.Builder)
    /**
     * @param properties Vault properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.VaultModelPropertiesArgs.Builder]):
        com.pulumi.azurenative.datareplication.VaultArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.VaultModelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datareplication.inputs.AzStackHCIClusterPropertiesArgs.Builder)
    /**
     * @param storageContainers Gets or sets the list of AzStackHCICluster Storage Container.
     * @return builder
     */
    inline def storageContainers(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.StorageContainerPropertiesArgs.Builder]*):
        com.pulumi.azurenative.datareplication.inputs.AzStackHCIClusterPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datareplication.inputs.StorageContainerPropertiesArgs.builder
      builder.storageContainers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datareplication.inputs.AzStackHCIFabricModelCustomPropertiesArgs.Builder)
    /**
     * @param cluster AzStackHCI cluster properties.
     * @return builder
     */
    inline def cluster(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.AzStackHCIClusterPropertiesArgs.Builder]):
        com.pulumi.azurenative.datareplication.inputs.AzStackHCIFabricModelCustomPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.AzStackHCIClusterPropertiesArgs.builder
      builder.cluster(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datareplication.inputs.DraModelPropertiesArgs.Builder)
    /**
     * @param authenticationIdentity Identity model.
     * @return builder
     */
    inline def authenticationIdentity(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.IdentityModelArgs.Builder]):
        com.pulumi.azurenative.datareplication.inputs.DraModelPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.IdentityModelArgs.builder
      builder.authenticationIdentity(args(argsBuilder).build)

    /**
     * @param customProperties Dra model custom properties.
     * @return builder
     */
    inline def customProperties(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.VMwareDraModelCustomPropertiesArgs.Builder]):
        com.pulumi.azurenative.datareplication.inputs.DraModelPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.VMwareDraModelCustomPropertiesArgs.builder
      builder.customProperties(args(argsBuilder).build)

    /**
     * @param resourceAccessIdentity Identity model.
     * @return builder
     */
    inline def resourceAccessIdentity(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.IdentityModelArgs.Builder]):
        com.pulumi.azurenative.datareplication.inputs.DraModelPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.IdentityModelArgs.builder
      builder.resourceAccessIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datareplication.inputs.FabricAgentModelPropertiesArgs.Builder)
    /**
     * @param authenticationIdentity Identity model.
     * @return builder
     */
    inline def authenticationIdentity(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.IdentityModelArgs.Builder]):
        com.pulumi.azurenative.datareplication.inputs.FabricAgentModelPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.IdentityModelArgs.builder
      builder.authenticationIdentity(args(argsBuilder).build)

    /**
     * @param customProperties Fabric agent model custom properties.
     * @return builder
     */
    inline def customProperties(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.VMwareFabricAgentModelCustomPropertiesArgs.Builder]):
        com.pulumi.azurenative.datareplication.inputs.FabricAgentModelPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.VMwareFabricAgentModelCustomPropertiesArgs.builder
      builder.customProperties(args(argsBuilder).build)

    /**
     * @param resourceAccessIdentity Identity model.
     * @return builder
     */
    inline def resourceAccessIdentity(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.IdentityModelArgs.Builder]):
        com.pulumi.azurenative.datareplication.inputs.FabricAgentModelPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.IdentityModelArgs.builder
      builder.resourceAccessIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datareplication.inputs.HyperVToAzStackHCIProtectedItemModelCustomPropertiesArgs.Builder)
    /**
     * @param disksToInclude Gets or sets the list of disks to replicate.
     * @return builder
     */
    inline def disksToInclude(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.HyperVToAzStackHCIDiskInputArgs.Builder]*):
        com.pulumi.azurenative.datareplication.inputs.HyperVToAzStackHCIProtectedItemModelCustomPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datareplication.inputs.HyperVToAzStackHCIDiskInputArgs.builder
      builder.disksToInclude(args.map(_(argsBuilder).build)*)

    /**
     * @param dynamicMemoryConfig Protected item dynamic memory config.
     * @return builder
     */
    inline def dynamicMemoryConfig(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.ProtectedItemDynamicMemoryConfigArgs.Builder]):
        com.pulumi.azurenative.datareplication.inputs.HyperVToAzStackHCIProtectedItemModelCustomPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.ProtectedItemDynamicMemoryConfigArgs.builder
      builder.dynamicMemoryConfig(args(argsBuilder).build)

    /**
     * @param nicsToInclude Gets or sets the list of VM NIC to replicate.
     * @return builder
     */
    inline def nicsToInclude(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.HyperVToAzStackHCINicInputArgs.Builder]*):
        com.pulumi.azurenative.datareplication.inputs.HyperVToAzStackHCIProtectedItemModelCustomPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datareplication.inputs.HyperVToAzStackHCINicInputArgs.builder
      builder.nicsToInclude(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datareplication.inputs.PrivateEndpointConnectionResponsePropertiesArgs.Builder)
    /**
     * @param privateEndpoint Represent private Endpoint network resource that is linked to the Private Endpoint connection.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.datareplication.inputs.PrivateEndpointConnectionResponsePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Represents Private link service connection state.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.datareplication.inputs.PrivateEndpointConnectionResponsePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datareplication.inputs.VMwareDraModelCustomPropertiesArgs.Builder)
    /**
     * @param marsAuthenticationIdentity Identity model.
     * @return builder
     */
    inline def marsAuthenticationIdentity(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.IdentityModelArgs.Builder]):
        com.pulumi.azurenative.datareplication.inputs.VMwareDraModelCustomPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.IdentityModelArgs.builder
      builder.marsAuthenticationIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datareplication.inputs.VMwareFabricAgentModelCustomPropertiesArgs.Builder)
    /**
     * @param marsAuthenticationIdentity Identity model.
     * @return builder
     */
    inline def marsAuthenticationIdentity(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.IdentityModelArgs.Builder]):
        com.pulumi.azurenative.datareplication.inputs.VMwareFabricAgentModelCustomPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.IdentityModelArgs.builder
      builder.marsAuthenticationIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datareplication.inputs.VMwareToAzStackHCIProtectedItemModelCustomPropertiesArgs.Builder)
    /**
     * @param disksToInclude Gets or sets the list of disks to replicate.
     * @return builder
     */
    inline def disksToInclude(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.VMwareToAzStackHCIDiskInputArgs.Builder]*):
        com.pulumi.azurenative.datareplication.inputs.VMwareToAzStackHCIProtectedItemModelCustomPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datareplication.inputs.VMwareToAzStackHCIDiskInputArgs.builder
      builder.disksToInclude(args.map(_(argsBuilder).build)*)

    /**
     * @param dynamicMemoryConfig Protected item dynamic memory config.
     * @return builder
     */
    inline def dynamicMemoryConfig(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.ProtectedItemDynamicMemoryConfigArgs.Builder]):
        com.pulumi.azurenative.datareplication.inputs.VMwareToAzStackHCIProtectedItemModelCustomPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.ProtectedItemDynamicMemoryConfigArgs.builder
      builder.dynamicMemoryConfig(args(argsBuilder).build)

    /**
     * @param nicsToInclude Gets or sets the list of VM NIC to replicate.
     * @return builder
     */
    inline def nicsToInclude(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.VMwareToAzStackHCINicInputArgs.Builder]*):
        com.pulumi.azurenative.datareplication.inputs.VMwareToAzStackHCIProtectedItemModelCustomPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datareplication.inputs.VMwareToAzStackHCINicInputArgs.builder
      builder.nicsToInclude(args.map(_(argsBuilder).build)*)
