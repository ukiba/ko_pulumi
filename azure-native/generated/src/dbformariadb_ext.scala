package org.ukiba.ko_pulumi
package azurenative

object dbformariadb_ext:
  extension (builder: com.pulumi.azurenative.dbformariadb.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint Private endpoint which the connection belongs to.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.PrivateEndpointPropertyArgs.Builder]):
        com.pulumi.azurenative.dbformariadb.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.PrivateEndpointPropertyArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Connection state of the private endpoint connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.PrivateLinkServiceConnectionStatePropertyArgs.Builder]):
        com.pulumi.azurenative.dbformariadb.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.PrivateLinkServiceConnectionStatePropertyArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbformariadb.ServerArgs.Builder)
    /**
     * @param sku The SKU (pricing tier) of the server.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.dbformariadb.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbformariadb.inputs.ServerPropertiesForDefaultCreateArgs.Builder)
    /**
     * @param storageProfile Storage profile of a server.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.dbformariadb.inputs.ServerPropertiesForDefaultCreateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbformariadb.inputs.ServerPropertiesForGeoRestoreArgs.Builder)
    /**
     * @param storageProfile Storage profile of a server.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.dbformariadb.inputs.ServerPropertiesForGeoRestoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbformariadb.inputs.ServerPropertiesForReplicaArgs.Builder)
    /**
     * @param storageProfile Storage profile of a server.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.dbformariadb.inputs.ServerPropertiesForReplicaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbformariadb.inputs.ServerPropertiesForRestoreArgs.Builder)
    /**
     * @param storageProfile Storage profile of a server.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.dbformariadb.inputs.ServerPropertiesForRestoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)
