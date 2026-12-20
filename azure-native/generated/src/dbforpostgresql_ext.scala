package org.ukiba.ko_pulumi
package azurenative

object dbforpostgresql_ext:
  extension (builder: com.pulumi.azurenative.dbforpostgresql.MigrationArgs.Builder)
    /**
     * @param secretParameters Migration secret parameters.
     * @return builder
     */
    inline def secretParameters(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.MigrationSecretParametersArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.MigrationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.MigrationSecretParametersArgs.builder
      builder.secretParameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbforpostgresql.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbforpostgresql.ServerArgs.Builder)
    /**
     * @param authConfig Authentication configuration properties of a server.
     * @return builder
     */
    inline def authConfig(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.AuthConfigArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.AuthConfigArgs.builder
      builder.authConfig(args(argsBuilder).build)

    /**
     * @param backup Backup properties of a server.
     * @return builder
     */
    inline def backup(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.BackupArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.BackupArgs.builder
      builder.backup(args(argsBuilder).build)

    /**
     * @param cluster Cluster properties of a server.
     * @return builder
     */
    inline def cluster(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.ClusterArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.ClusterArgs.builder
      builder.cluster(args(argsBuilder).build)

    /**
     * @param dataEncryption Data encryption properties of a server.
     * @return builder
     */
    inline def dataEncryption(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.DataEncryptionArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.DataEncryptionArgs.builder
      builder.dataEncryption(args(argsBuilder).build)

    /**
     * @param highAvailability High availability properties of a server.
     * @return builder
     */
    inline def highAvailability(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.HighAvailabilityArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.HighAvailabilityArgs.builder
      builder.highAvailability(args(argsBuilder).build)

    /**
     * @param identity User assigned managed identities assigned to the server.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.UserAssignedIdentityArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.UserAssignedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param maintenanceWindow Maintenance window properties of a server.
     * @return builder
     */
    inline def maintenanceWindow(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.MaintenanceWindowArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.MaintenanceWindowArgs.builder
      builder.maintenanceWindow(args(argsBuilder).build)

    /**
     * @param network Network properties of a server. Only required if you want your server to be integrated into a virtual network provided by customer.
     * @return builder
     */
    inline def network(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.NetworkArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.NetworkArgs.builder
      builder.network(args(argsBuilder).build)

    /**
     * @param replica Read replica properties of a server. Required only in case that you want to promote a server.
     * @return builder
     */
    inline def replica(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.ReplicaArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.ReplicaArgs.builder
      builder.replica(args(argsBuilder).build)

    /**
     * @param sku Compute tier and size of a server.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param storage Storage properties of a server.
     * @return builder
     */
    inline def storage(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.StorageArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.StorageArgs.builder
      builder.storage(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbforpostgresql.ServerGroupClusterArgs.Builder)
    /**
     * @param authConfig Authentication configuration of a cluster.
     * @return builder
     */
    inline def authConfig(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.ServerGroupClusterAuthConfigArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerGroupClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.ServerGroupClusterAuthConfigArgs.builder
      builder.authConfig(args(argsBuilder).build)

    /**
     * @param dataEncryption The data encryption properties of a cluster.
     * @return builder
     */
    inline def dataEncryption(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.ServerGroupClusterDataEncryptionArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerGroupClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.ServerGroupClusterDataEncryptionArgs.builder
      builder.dataEncryption(args(argsBuilder).build)

    /**
     * @param identity Describes the identity of the cluster.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.IdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerGroupClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.IdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param maintenanceWindow Maintenance window of a cluster.
     * @return builder
     */
    inline def maintenanceWindow(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.ServerGroupClusterMaintenanceWindowArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerGroupClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.ServerGroupClusterMaintenanceWindowArgs.builder
      builder.maintenanceWindow(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbforpostgresql.ServerGroupPrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.ServerGroupPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbforpostgresql.SingleServerArgs.Builder)
    /**
     * @param identity The Azure Active Directory identity of the server.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.ResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.SingleServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.ResourceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku The SKU (pricing tier) of the server.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.SingleServerSkuArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.SingleServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.SingleServerSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbforpostgresql.inputs.MigrationSecretParametersArgs.Builder)
    /**
     * @param adminCredentials Credentials of administrator users for source and target servers.
     * @return builder
     */
    inline def adminCredentials(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.AdminCredentialsArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.inputs.MigrationSecretParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.AdminCredentialsArgs.builder
      builder.adminCredentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbforpostgresql.inputs.ServerPropertiesForDefaultCreateArgs.Builder)
    /**
     * @param storageProfile Storage profile of a server.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.inputs.ServerPropertiesForDefaultCreateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbforpostgresql.inputs.ServerPropertiesForGeoRestoreArgs.Builder)
    /**
     * @param storageProfile Storage profile of a server.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.inputs.ServerPropertiesForGeoRestoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbforpostgresql.inputs.ServerPropertiesForReplicaArgs.Builder)
    /**
     * @param storageProfile Storage profile of a server.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.inputs.ServerPropertiesForReplicaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbforpostgresql.inputs.ServerPropertiesForRestoreArgs.Builder)
    /**
     * @param storageProfile Storage profile of a server.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.dbforpostgresql.inputs.ServerPropertiesForRestoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dbforpostgresql.inputs.UserAssignedIdentityArgs.Builder)
    /**
     * @param userAssignedIdentities Map of user assigned managed identities.
     * @return builder
     */
    inline def userAssignedIdentities(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.dbforpostgresql.inputs.UserIdentityArgs.Builder, com.pulumi.azurenative.dbforpostgresql.inputs.UserIdentityArgs]]):
        com.pulumi.azurenative.dbforpostgresql.inputs.UserAssignedIdentityArgs.Builder =
      builder.userAssignedIdentities(entries(MapEntries.empty(args => args(com.pulumi.azurenative.dbforpostgresql.inputs.UserIdentityArgs.builder).build)).asJava)
