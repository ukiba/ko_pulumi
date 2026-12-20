package org.ukiba.ko_pulumi
package azurenative

object powerplatform_ext:
  extension (builder: com.pulumi.azurenative.powerplatform.EnterprisePolicyArgs.Builder)
    /**
     * @param encryption The encryption settings for a configuration store.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.PropertiesEncryptionArgs.Builder]):
        com.pulumi.azurenative.powerplatform.EnterprisePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerplatform.inputs.PropertiesEncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity The identity of the EnterprisePolicy.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.EnterprisePolicyIdentityArgs.Builder]):
        com.pulumi.azurenative.powerplatform.EnterprisePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerplatform.inputs.EnterprisePolicyIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param lockbox Settings concerning lockbox.
     * @return builder
     */
    inline def lockbox(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.PropertiesLockboxArgs.Builder]):
        com.pulumi.azurenative.powerplatform.EnterprisePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerplatform.inputs.PropertiesLockboxArgs.builder
      builder.lockbox(args(argsBuilder).build)

    /**
     * @param networkInjection Settings concerning network injection.
     * @return builder
     */
    inline def networkInjection(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.PropertiesNetworkInjectionArgs.Builder]):
        com.pulumi.azurenative.powerplatform.EnterprisePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerplatform.inputs.PropertiesNetworkInjectionArgs.builder
      builder.networkInjection(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.powerplatform.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.powerplatform.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerplatform.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.powerplatform.inputs.KeyVaultPropertiesArgs.Builder)
    /**
     * @param key Identity of the secret that includes name and version.
     * @return builder
     */
    inline def key(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.KeyPropertiesArgs.Builder]):
        com.pulumi.azurenative.powerplatform.inputs.KeyVaultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerplatform.inputs.KeyPropertiesArgs.builder
      builder.key(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.powerplatform.inputs.PropertiesEncryptionArgs.Builder)
    /**
     * @param keyVault Key vault properties.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.powerplatform.inputs.PropertiesEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerplatform.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.powerplatform.inputs.PropertiesNetworkInjectionArgs.Builder)
    /**
     * @param virtualNetworks Network injection configuration
     * @return builder
     */
    inline def virtualNetworks(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.VirtualNetworkPropertiesArgs.Builder]*):
        com.pulumi.azurenative.powerplatform.inputs.PropertiesNetworkInjectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.powerplatform.inputs.VirtualNetworkPropertiesArgs.builder
      builder.virtualNetworks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.powerplatform.inputs.VirtualNetworkPropertiesArgs.Builder)
    /**
     * @param subnet Properties of a subnet.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.SubnetPropertiesArgs.Builder]):
        com.pulumi.azurenative.powerplatform.inputs.VirtualNetworkPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.powerplatform.inputs.SubnetPropertiesArgs.builder
      builder.subnet(args(argsBuilder).build)
