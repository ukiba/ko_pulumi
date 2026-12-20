package org.ukiba.ko_pulumi
package azurenative

object videoindexer_ext:
  extension (builder: com.pulumi.azurenative.videoindexer.AccountArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.videoindexer.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.videoindexer.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.videoindexer.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param storageServices The storage services details
     * @return builder
     */
    inline def storageServices(args: Endofunction[com.pulumi.azurenative.videoindexer.inputs.StorageServicesForPutRequestArgs.Builder]):
        com.pulumi.azurenative.videoindexer.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.videoindexer.inputs.StorageServicesForPutRequestArgs.builder
      builder.storageServices(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.videoindexer.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.videoindexer.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.videoindexer.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.videoindexer.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)
