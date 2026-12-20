package org.ukiba.ko_pulumi
package azurenative

object appconfiguration_ext:
  extension (builder: com.pulumi.azurenative.appconfiguration.ConfigurationStoreArgs.Builder)
    /**
     * @param dataPlaneProxy Property specifying the configuration of data plane proxy for Azure Resource Manager (ARM).
     * @return builder
     */
    inline def dataPlaneProxy(args: Endofunction[com.pulumi.azurenative.appconfiguration.inputs.DataPlaneProxyPropertiesArgs.Builder]):
        com.pulumi.azurenative.appconfiguration.ConfigurationStoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appconfiguration.inputs.DataPlaneProxyPropertiesArgs.builder
      builder.dataPlaneProxy(args(argsBuilder).build)

    /**
     * @param encryption The encryption settings of the configuration store.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.appconfiguration.inputs.EncryptionPropertiesArgs.Builder]):
        com.pulumi.azurenative.appconfiguration.ConfigurationStoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appconfiguration.inputs.EncryptionPropertiesArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity The managed identity information, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.appconfiguration.inputs.ResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.appconfiguration.ConfigurationStoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appconfiguration.inputs.ResourceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku The sku of the configuration store.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.appconfiguration.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.appconfiguration.ConfigurationStoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appconfiguration.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appconfiguration.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint The resource of private endpoint.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.appconfiguration.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.appconfiguration.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appconfiguration.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.appconfiguration.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.appconfiguration.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appconfiguration.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appconfiguration.inputs.EncryptionPropertiesArgs.Builder)
    /**
     * @param keyVaultProperties Key vault properties.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.appconfiguration.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.appconfiguration.inputs.EncryptionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appconfiguration.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)
