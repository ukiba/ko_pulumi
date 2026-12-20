package org.ukiba.ko_pulumi
package azurenative

object hardwaresecuritymodules_ext:
  extension (builder: com.pulumi.azurenative.hardwaresecuritymodules.CloudHsmClusterArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.hardwaresecuritymodules.CloudHsmClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku SKU details
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.inputs.CloudHsmClusterSkuArgs.Builder]):
        com.pulumi.azurenative.hardwaresecuritymodules.CloudHsmClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.inputs.CloudHsmClusterSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hardwaresecuritymodules.CloudHsmClusterPrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.hardwaresecuritymodules.CloudHsmClusterPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hardwaresecuritymodules.DedicatedHsmArgs.Builder)
    /**
     * @param managementNetworkProfile Specifies the management network interfaces of the dedicated hsm.
     * @return builder
     */
    inline def managementNetworkProfile(args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.hardwaresecuritymodules.DedicatedHsmArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.inputs.NetworkProfileArgs.builder
      builder.managementNetworkProfile(args(argsBuilder).build)

    /**
     * @param networkProfile Specifies the network interfaces of the dedicated hsm.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.hardwaresecuritymodules.DedicatedHsmArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param sku SKU details
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.hardwaresecuritymodules.DedicatedHsmArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hardwaresecuritymodules.inputs.NetworkProfileArgs.Builder)
    /**
     * @param networkInterfaces Specifies the list of resource Ids for the network interfaces associated with the dedicated HSM.
     * @return builder
     */
    inline def networkInterfaces(args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.inputs.NetworkInterfaceArgs.Builder]*):
        com.pulumi.azurenative.hardwaresecuritymodules.inputs.NetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.inputs.NetworkInterfaceArgs.builder
      builder.networkInterfaces(args.map(_(argsBuilder).build)*)

    /**
     * @param subnet Specifies the identifier of the subnet.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.inputs.ApiEntityReferenceArgs.Builder]):
        com.pulumi.azurenative.hardwaresecuritymodules.inputs.NetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.inputs.ApiEntityReferenceArgs.builder
      builder.subnet(args(argsBuilder).build)
