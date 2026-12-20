package org.ukiba.ko_pulumi
package azurenative

object onlineexperimentation_ext:
  extension (builder: com.pulumi.azurenative.onlineexperimentation.OnlineExperimentationWorkspaceArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.onlineexperimentation.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.onlineexperimentation.OnlineExperimentationWorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.onlineexperimentation.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.onlineexperimentation.inputs.OnlineExperimentationWorkspacePropertiesArgs.Builder]):
        com.pulumi.azurenative.onlineexperimentation.OnlineExperimentationWorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.onlineexperimentation.inputs.OnlineExperimentationWorkspacePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku The SKU (Stock Keeping Unit) assigned to this resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.onlineexperimentation.inputs.OnlineExperimentationWorkspaceSkuArgs.Builder]):
        com.pulumi.azurenative.onlineexperimentation.OnlineExperimentationWorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.onlineexperimentation.inputs.OnlineExperimentationWorkspaceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.onlineexperimentation.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.onlineexperimentation.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.onlineexperimentation.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.onlineexperimentation.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.onlineexperimentation.inputs.CustomerManagedKeyEncryptionArgs.Builder)
    /**
     * @param keyEncryptionKeyIdentity All identity configuration for Customer-managed key settings defining which identity should be used to auth to Key Vault.
     * @return builder
     */
    inline def keyEncryptionKeyIdentity(args: Endofunction[com.pulumi.azurenative.onlineexperimentation.inputs.KeyEncryptionKeyIdentityArgs.Builder]):
        com.pulumi.azurenative.onlineexperimentation.inputs.CustomerManagedKeyEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.onlineexperimentation.inputs.KeyEncryptionKeyIdentityArgs.builder
      builder.keyEncryptionKeyIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.onlineexperimentation.inputs.OnlineExperimentationWorkspacePropertiesArgs.Builder)
    /**
     * @param encryption The encryption configuration for the online experimentation workspace resource.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.onlineexperimentation.inputs.ResourceEncryptionConfigurationArgs.Builder]):
        com.pulumi.azurenative.onlineexperimentation.inputs.OnlineExperimentationWorkspacePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.onlineexperimentation.inputs.ResourceEncryptionConfigurationArgs.builder
      builder.encryption(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.onlineexperimentation.inputs.PrivateEndpointConnectionPropertiesArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.onlineexperimentation.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.onlineexperimentation.inputs.PrivateEndpointConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.onlineexperimentation.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.onlineexperimentation.inputs.ResourceEncryptionConfigurationArgs.Builder)
    /**
     * @param customerManagedKeyEncryption All Customer-managed key encryption properties for the resource.
     * @return builder
     */
    inline def customerManagedKeyEncryption(args: Endofunction[com.pulumi.azurenative.onlineexperimentation.inputs.CustomerManagedKeyEncryptionArgs.Builder]):
        com.pulumi.azurenative.onlineexperimentation.inputs.ResourceEncryptionConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.onlineexperimentation.inputs.CustomerManagedKeyEncryptionArgs.builder
      builder.customerManagedKeyEncryption(args(argsBuilder).build)
