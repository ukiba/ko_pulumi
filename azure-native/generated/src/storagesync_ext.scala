package org.ukiba.ko_pulumi
package azurenative

object storagesync_ext:
  extension (builder: com.pulumi.azurenative.storagesync.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.storagesync.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.storagesync.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagesync.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagesync.StorageSyncServiceArgs.Builder)
    /**
     * @param identity managed identities for the Storage Sync to interact with other Azure services without maintaining any secrets or credentials in code.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.storagesync.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.storagesync.StorageSyncServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagesync.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)
