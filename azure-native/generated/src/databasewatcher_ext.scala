package org.ukiba.ko_pulumi
package azurenative

object databasewatcher_ext:
  extension (builder: com.pulumi.azurenative.databasewatcher.WatcherArgs.Builder)
    /**
     * @param datastore The data store for collected monitoring data.
     * @return builder
     */
    inline def datastore(args: Endofunction[com.pulumi.azurenative.databasewatcher.inputs.DatastoreArgs.Builder]):
        com.pulumi.azurenative.databasewatcher.WatcherArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databasewatcher.inputs.DatastoreArgs.builder
      builder.datastore(args(argsBuilder).build)

    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.databasewatcher.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.databasewatcher.WatcherArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databasewatcher.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databasewatcher.inputs.SqlDbElasticPoolTargetPropertiesArgs.Builder)
    /**
     * @param targetVault To use SQL authentication when connecting to targets, specify the vault where the login name and password secrets are stored.
     * @return builder
     */
    inline def targetVault(args: Endofunction[com.pulumi.azurenative.databasewatcher.inputs.VaultSecretArgs.Builder]):
        com.pulumi.azurenative.databasewatcher.inputs.SqlDbElasticPoolTargetPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databasewatcher.inputs.VaultSecretArgs.builder
      builder.targetVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databasewatcher.inputs.SqlDbSingleDatabaseTargetPropertiesArgs.Builder)
    /**
     * @param targetVault To use SQL authentication when connecting to targets, specify the vault where the login name and password secrets are stored.
     * @return builder
     */
    inline def targetVault(args: Endofunction[com.pulumi.azurenative.databasewatcher.inputs.VaultSecretArgs.Builder]):
        com.pulumi.azurenative.databasewatcher.inputs.SqlDbSingleDatabaseTargetPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databasewatcher.inputs.VaultSecretArgs.builder
      builder.targetVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databasewatcher.inputs.SqlMiTargetPropertiesArgs.Builder)
    /**
     * @param targetVault To use SQL authentication when connecting to targets, specify the vault where the login name and password secrets are stored.
     * @return builder
     */
    inline def targetVault(args: Endofunction[com.pulumi.azurenative.databasewatcher.inputs.VaultSecretArgs.Builder]):
        com.pulumi.azurenative.databasewatcher.inputs.SqlMiTargetPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databasewatcher.inputs.VaultSecretArgs.builder
      builder.targetVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databasewatcher.inputs.SqlVmTargetPropertiesArgs.Builder)
    /**
     * @param targetVault To use SQL authentication when connecting to targets, specify the vault where the login name and password secrets are stored.
     * @return builder
     */
    inline def targetVault(args: Endofunction[com.pulumi.azurenative.databasewatcher.inputs.VaultSecretArgs.Builder]):
        com.pulumi.azurenative.databasewatcher.inputs.SqlVmTargetPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databasewatcher.inputs.VaultSecretArgs.builder
      builder.targetVault(args(argsBuilder).build)
