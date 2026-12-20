package org.ukiba.ko_pulumi
package azurenative

object fluidrelay_ext:
  extension (builder: com.pulumi.azurenative.fluidrelay.FluidRelayPrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.fluidrelay.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.fluidrelay.FluidRelayPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.fluidrelay.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.fluidrelay.FluidRelayServerArgs.Builder)
    /**
     * @param encryption All encryption configuration for a resource.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.fluidrelay.inputs.EncryptionPropertiesArgs.Builder]):
        com.pulumi.azurenative.fluidrelay.FluidRelayServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.fluidrelay.inputs.EncryptionPropertiesArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity The type of identity used for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.fluidrelay.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.fluidrelay.FluidRelayServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.fluidrelay.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.fluidrelay.inputs.CustomerManagedKeyEncryptionPropertiesArgs.Builder)
    /**
     * @param keyEncryptionKeyIdentity All identity configuration for Customer-managed key settings defining which identity should be used to auth to Key Vault.
     * @return builder
     */
    inline def keyEncryptionKeyIdentity(args: Endofunction[com.pulumi.azurenative.fluidrelay.inputs.CustomerManagedKeyEncryptionPropertiesKeyEncryptionKeyIdentityArgs.Builder]):
        com.pulumi.azurenative.fluidrelay.inputs.CustomerManagedKeyEncryptionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.fluidrelay.inputs.CustomerManagedKeyEncryptionPropertiesKeyEncryptionKeyIdentityArgs.builder
      builder.keyEncryptionKeyIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.fluidrelay.inputs.EncryptionPropertiesArgs.Builder)
    /**
     * @param customerManagedKeyEncryption All Customer-managed key encryption properties for the resource.
     * @return builder
     */
    inline def customerManagedKeyEncryption(args: Endofunction[com.pulumi.azurenative.fluidrelay.inputs.CustomerManagedKeyEncryptionPropertiesArgs.Builder]):
        com.pulumi.azurenative.fluidrelay.inputs.EncryptionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.fluidrelay.inputs.CustomerManagedKeyEncryptionPropertiesArgs.builder
      builder.customerManagedKeyEncryption(args(argsBuilder).build)
