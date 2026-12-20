package org.ukiba.ko_pulumi
package azurenative

object purview_ext:
  extension (builder: com.pulumi.azurenative.purview.AccountArgs.Builder)
    /**
     * @param identity The Managed Identity of the resource
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.purview.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.purview.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param ingestionStorage Ingestion Storage Account Info
     * @return builder
     */
    inline def ingestionStorage(args: Endofunction[com.pulumi.azurenative.purview.inputs.IngestionStorageArgs.Builder]):
        com.pulumi.azurenative.purview.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.IngestionStorageArgs.builder
      builder.ingestionStorage(args(argsBuilder).build)

    /**
     * @param sku Gets or sets the Sku.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.purview.inputs.AccountSkuArgs.Builder]):
        com.pulumi.azurenative.purview.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.AccountSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.purview.KafkaConfigurationArgs.Builder)
    /**
     * @param credentials Credentials to access the event streaming service attached to the purview account.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.purview.inputs.CredentialsArgs.Builder]):
        com.pulumi.azurenative.purview.KafkaConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.CredentialsArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.purview.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint The private endpoint information.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.purview.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.purview.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState The private link service connection state.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.purview.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.purview.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.purview.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)
