package org.ukiba.ko_pulumi
package azurenative

object dbformysql_ext:
  extension (builder: com.pulumi.azurenative.dbformysql.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.dbformysql.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbformysql.ServerArgs.Builder)
    /**
     * @param backup Backup related properties of a server.
     * @return builder
     */
    inline def backup(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.BackupArgs.Builder]):
        com.pulumi.azurenative.dbformysql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.BackupArgs.builder
      builder.backup(args(argsBuilder).build)

    /**
     * @param dataEncryption The Data Encryption for CMK.
     * @return builder
     */
    inline def dataEncryption(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.DataEncryptionArgs.Builder]):
        com.pulumi.azurenative.dbformysql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.DataEncryptionArgs.builder
      builder.dataEncryption(args(argsBuilder).build)

    /**
     * @param highAvailability High availability related properties of a server.
     * @return builder
     */
    inline def highAvailability(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.HighAvailabilityArgs.Builder]):
        com.pulumi.azurenative.dbformysql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.HighAvailabilityArgs.builder
      builder.highAvailability(args(argsBuilder).build)

    /**
     * @param identity The cmk identity for the server.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.MySQLServerIdentityArgs.Builder]):
        com.pulumi.azurenative.dbformysql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.MySQLServerIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param importSourceProperties Source properties for import from storage.
     * @return builder
     */
    inline def importSourceProperties(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.ImportSourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.dbformysql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.ImportSourcePropertiesArgs.builder
      builder.importSourceProperties(args(argsBuilder).build)

    /**
     * @param maintenanceWindow Maintenance window of a server.
     * @return builder
     */
    inline def maintenanceWindow(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.MaintenanceWindowArgs.Builder]):
        com.pulumi.azurenative.dbformysql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.MaintenanceWindowArgs.builder
      builder.maintenanceWindow(args(argsBuilder).build)

    /**
     * @param network Network related properties of a server.
     * @return builder
     */
    inline def network(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.NetworkArgs.Builder]):
        com.pulumi.azurenative.dbformysql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.NetworkArgs.builder
      builder.network(args(argsBuilder).build)

    /**
     * @param sku The SKU (pricing tier) of the server.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.MySQLServerSkuArgs.Builder]):
        com.pulumi.azurenative.dbformysql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.MySQLServerSkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param storage Storage related properties of a server.
     * @return builder
     */
    inline def storage(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.StorageArgs.Builder]):
        com.pulumi.azurenative.dbformysql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.StorageArgs.builder
      builder.storage(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbformysql.SingleServerArgs.Builder)
    /**
     * @param identity The Azure Active Directory identity of the server.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.ResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.dbformysql.SingleServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.ResourceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku The SKU (pricing tier) of the server.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.dbformysql.SingleServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbformysql.inputs.ServerPropertiesForDefaultCreateArgs.Builder)
    /**
     * @param storageProfile Storage profile of a server.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.dbformysql.inputs.ServerPropertiesForDefaultCreateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbformysql.inputs.ServerPropertiesForGeoRestoreArgs.Builder)
    /**
     * @param storageProfile Storage profile of a server.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.dbformysql.inputs.ServerPropertiesForGeoRestoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbformysql.inputs.ServerPropertiesForReplicaArgs.Builder)
    /**
     * @param storageProfile Storage profile of a server.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.dbformysql.inputs.ServerPropertiesForReplicaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbformysql.inputs.ServerPropertiesForRestoreArgs.Builder)
    /**
     * @param storageProfile Storage profile of a server.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.dbformysql.inputs.ServerPropertiesForRestoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)
