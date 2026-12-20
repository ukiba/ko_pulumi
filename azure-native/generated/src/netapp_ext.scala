package org.ukiba.ko_pulumi
package azurenative

object netapp_ext:
  extension (builder: com.pulumi.azurenative.netapp.AccountArgs.Builder)
    /**
     * @param activeDirectories Active Directories
     * @return builder
     */
    inline def activeDirectories(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ActiveDirectoryArgs.Builder]*):
        com.pulumi.azurenative.netapp.AccountArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.netapp.inputs.ActiveDirectoryArgs.builder
      builder.activeDirectories(args.map(_(argsBuilder).build)*)

    /**
     * @param encryption Encryption settings
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.netapp.inputs.AccountEncryptionArgs.Builder]):
        com.pulumi.azurenative.netapp.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.AccountEncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity The identity used for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.netapp.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.ActiveDirectoryConfigArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.netapp.ActiveDirectoryConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ActiveDirectoryConfigPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.ActiveDirectoryConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ActiveDirectoryConfigPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.CapacityPoolBucketArgs.Builder)
    /**
     * @param fileSystemUser File System user having access to volume data. For Unix, this is the user&#39;s uid and gid. For Windows, this is the user&#39;s username. Note that the Unix and Windows user details are mutually exclusive, meaning one or other must be supplied, but not both.
     * @return builder
     */
    inline def fileSystemUser(args: Endofunction[com.pulumi.azurenative.netapp.inputs.FileSystemUserArgs.Builder]):
        com.pulumi.azurenative.netapp.CapacityPoolBucketArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.FileSystemUserArgs.builder
      builder.fileSystemUser(args(argsBuilder).build)

    /**
     * @param server Properties of the server managing the lifecycle of volume buckets
     * @return builder
     */
    inline def server(args: Endofunction[com.pulumi.azurenative.netapp.inputs.BucketServerPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.CapacityPoolBucketArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.BucketServerPropertiesArgs.builder
      builder.server(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.CapacityPoolCacheArgs.Builder)
    /**
     * @param properties Cache properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.netapp.inputs.CachePropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.CapacityPoolCacheArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.CachePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.CapacityPoolVolumeArgs.Builder)
    /**
     * @param dataProtection DataProtection type volumes include an object containing details of the replication
     * @return builder
     */
    inline def dataProtection(args: Endofunction[com.pulumi.azurenative.netapp.inputs.VolumePropertiesDataProtectionArgs.Builder]):
        com.pulumi.azurenative.netapp.CapacityPoolVolumeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.VolumePropertiesDataProtectionArgs.builder
      builder.dataProtection(args(argsBuilder).build)

    /**
     * @param exportPolicy Set of export policy rules
     * @return builder
     */
    inline def exportPolicy(args: Endofunction[com.pulumi.azurenative.netapp.inputs.VolumePropertiesExportPolicyArgs.Builder]):
        com.pulumi.azurenative.netapp.CapacityPoolVolumeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.VolumePropertiesExportPolicyArgs.builder
      builder.exportPolicy(args(argsBuilder).build)

    /**
     * @param placementRules Application specific placement rules for the particular volume
     * @return builder
     */
    inline def placementRules(args: Endofunction[com.pulumi.azurenative.netapp.inputs.PlacementKeyValuePairsArgs.Builder]*):
        com.pulumi.azurenative.netapp.CapacityPoolVolumeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.netapp.inputs.PlacementKeyValuePairsArgs.builder
      builder.placementRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.netapp.ElasticAccountArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.netapp.ElasticAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticAccountPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.ElasticAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticAccountPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.ElasticBackupArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticBackupPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.ElasticBackupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticBackupPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.ElasticBackupPolicyArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticBackupPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.ElasticBackupPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticBackupPolicyPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.ElasticCapacityPoolArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticCapacityPoolPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.ElasticCapacityPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticCapacityPoolPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.ElasticSnapshotPolicyArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.ElasticSnapshotPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.ElasticVolumeArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticVolumePropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.ElasticVolumeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticVolumePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.SnapshotPolicyArgs.Builder)
    /**
     * @param dailySchedule Schedule for daily snapshots
     * @return builder
     */
    inline def dailySchedule(args: Endofunction[com.pulumi.azurenative.netapp.inputs.DailyScheduleArgs.Builder]):
        com.pulumi.azurenative.netapp.SnapshotPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.DailyScheduleArgs.builder
      builder.dailySchedule(args(argsBuilder).build)

    /**
     * @param hourlySchedule Schedule for hourly snapshots
     * @return builder
     */
    inline def hourlySchedule(args: Endofunction[com.pulumi.azurenative.netapp.inputs.HourlyScheduleArgs.Builder]):
        com.pulumi.azurenative.netapp.SnapshotPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.HourlyScheduleArgs.builder
      builder.hourlySchedule(args(argsBuilder).build)

    /**
     * @param monthlySchedule Schedule for monthly snapshots
     * @return builder
     */
    inline def monthlySchedule(args: Endofunction[com.pulumi.azurenative.netapp.inputs.MonthlyScheduleArgs.Builder]):
        com.pulumi.azurenative.netapp.SnapshotPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.MonthlyScheduleArgs.builder
      builder.monthlySchedule(args(argsBuilder).build)

    /**
     * @param weeklySchedule Schedule for weekly snapshots
     * @return builder
     */
    inline def weeklySchedule(args: Endofunction[com.pulumi.azurenative.netapp.inputs.WeeklyScheduleArgs.Builder]):
        com.pulumi.azurenative.netapp.SnapshotPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.WeeklyScheduleArgs.builder
      builder.weeklySchedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.VolumeGroupArgs.Builder)
    /**
     * @param groupMetaData Volume group details
     * @return builder
     */
    inline def groupMetaData(args: Endofunction[com.pulumi.azurenative.netapp.inputs.VolumeGroupMetaDataArgs.Builder]):
        com.pulumi.azurenative.netapp.VolumeGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.VolumeGroupMetaDataArgs.builder
      builder.groupMetaData(args(argsBuilder).build)

    /**
     * @param volumes List of volumes from group
     * @return builder
     */
    inline def volumes(args: Endofunction[com.pulumi.azurenative.netapp.inputs.VolumeGroupVolumePropertiesArgs.Builder]*):
        com.pulumi.azurenative.netapp.VolumeGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.netapp.inputs.VolumeGroupVolumePropertiesArgs.builder
      builder.volumes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.netapp.inputs.AccountEncryptionArgs.Builder)
    /**
     * @param identity Identity used to authenticate to KeyVault. Applicable if keySource is &#39;Microsoft.KeyVault&#39;.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.netapp.inputs.EncryptionIdentityArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.AccountEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.EncryptionIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param keyVaultProperties Properties provided by KeVault. Applicable if keySource is &#39;Microsoft.KeyVault&#39;.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.netapp.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.AccountEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.inputs.ActiveDirectoryArgs.Builder)
    /**
     * @param ldapSearchScope LDAP Search scope options
     * @return builder
     */
    inline def ldapSearchScope(args: Endofunction[com.pulumi.azurenative.netapp.inputs.LdapSearchScopeOptArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ActiveDirectoryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.LdapSearchScopeOptArgs.builder
      builder.ldapSearchScope(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.inputs.ActiveDirectoryConfigPropertiesArgs.Builder)
    /**
     * @param secretPassword Access password from Azure KeyVault Secrets to connect Active Directory
     * @return builder
     */
    inline def secretPassword(args: Endofunction[com.pulumi.azurenative.netapp.inputs.SecretPasswordArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ActiveDirectoryConfigPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.SecretPasswordArgs.builder
      builder.secretPassword(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.inputs.CachePropertiesArgs.Builder)
    /**
     * @param exportPolicy Set of export policy rules
     * @return builder
     */
    inline def exportPolicy(args: Endofunction[com.pulumi.azurenative.netapp.inputs.CachePropertiesExportPolicyArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.CachePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.CachePropertiesExportPolicyArgs.builder
      builder.exportPolicy(args(argsBuilder).build)

    /**
     * @param originClusterInformation Origin cluster information
     * @return builder
     */
    inline def originClusterInformation(args: Endofunction[com.pulumi.azurenative.netapp.inputs.OriginClusterInformationArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.CachePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.OriginClusterInformationArgs.builder
      builder.originClusterInformation(args(argsBuilder).build)

    /**
     * @param smbSettings SMB information for the cache
     * @return builder
     */
    inline def smbSettings(args: Endofunction[com.pulumi.azurenative.netapp.inputs.SmbSettingsArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.CachePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.SmbSettingsArgs.builder
      builder.smbSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.inputs.CachePropertiesExportPolicyArgs.Builder)
    /**
     * @param rules Export policy rule
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ExportPolicyRuleArgs.Builder]*):
        com.pulumi.azurenative.netapp.inputs.CachePropertiesExportPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.netapp.inputs.ExportPolicyRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.netapp.inputs.ElasticAccountPropertiesArgs.Builder)
    /**
     * @param encryption Encryption settings
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticEncryptionArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ElasticAccountPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticEncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.inputs.ElasticCapacityPoolPropertiesArgs.Builder)
    /**
     * @param encryption Encryption settings
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticEncryptionConfigurationArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ElasticCapacityPoolPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticEncryptionConfigurationArgs.builder
      builder.encryption(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.inputs.ElasticEncryptionArgs.Builder)
    /**
     * @param identity Identity used to authenticate to KeyVault. Applicable if keySource is &#39;Microsoft.KeyVault&#39;.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticEncryptionIdentityArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ElasticEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticEncryptionIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param keyVaultProperties Properties provided by KeyVault. Applicable if keySource is &#39;Microsoft.KeyVault&#39;.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticKeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ElasticEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticKeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.inputs.ElasticExportPolicyArgs.Builder)
    /**
     * @param rules Export policy rule
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticExportPolicyRuleArgs.Builder]*):
        com.pulumi.azurenative.netapp.inputs.ElasticExportPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticExportPolicyRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyPropertiesArgs.Builder)
    /**
     * @param dailySchedule Schedule for daily snapshots
     * @return builder
     */
    inline def dailySchedule(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyDailyScheduleArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyDailyScheduleArgs.builder
      builder.dailySchedule(args(argsBuilder).build)

    /**
     * @param hourlySchedule Schedule for hourly snapshots
     * @return builder
     */
    inline def hourlySchedule(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyHourlyScheduleArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyHourlyScheduleArgs.builder
      builder.hourlySchedule(args(argsBuilder).build)

    /**
     * @param monthlySchedule Schedule for monthly snapshots
     * @return builder
     */
    inline def monthlySchedule(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyMonthlyScheduleArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyMonthlyScheduleArgs.builder
      builder.monthlySchedule(args(argsBuilder).build)

    /**
     * @param weeklySchedule Schedule for weekly snapshots
     * @return builder
     */
    inline def weeklySchedule(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyWeeklyScheduleArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticSnapshotPolicyWeeklyScheduleArgs.builder
      builder.weeklySchedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.inputs.ElasticVolumeDataProtectionPropertiesArgs.Builder)
    /**
     * @param backup Used to configure backups on an elastic volume.
     * @return builder
     */
    inline def backup(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticVolumeBackupPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ElasticVolumeDataProtectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticVolumeBackupPropertiesArgs.builder
      builder.backup(args(argsBuilder).build)

    /**
     * @param snapshot Used to apply a snapshot policy to a volume.
     * @return builder
     */
    inline def snapshot(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticVolumeSnapshotPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ElasticVolumeDataProtectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticVolumeSnapshotPropertiesArgs.builder
      builder.snapshot(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.inputs.ElasticVolumePropertiesArgs.Builder)
    /**
     * @param dataProtection Data protection configuration option for the volume, including snapshot policies and backup.
     * @return builder
     */
    inline def dataProtection(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticVolumeDataProtectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ElasticVolumePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticVolumeDataProtectionPropertiesArgs.builder
      builder.dataProtection(args(argsBuilder).build)

    /**
     * @param exportPolicy Set of export policy rules
     * @return builder
     */
    inline def exportPolicy(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticExportPolicyArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ElasticVolumePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticExportPolicyArgs.builder
      builder.exportPolicy(args(argsBuilder).build)

    /**
     * @param smbProperties SMB Properties
     * @return builder
     */
    inline def smbProperties(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ElasticSmbPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ElasticVolumePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ElasticSmbPropertiesArgs.builder
      builder.smbProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.inputs.FileSystemUserArgs.Builder)
    /**
     * @param cifsUser The effective CIFS username when accessing the volume data.
     * @return builder
     */
    inline def cifsUser(args: Endofunction[com.pulumi.azurenative.netapp.inputs.CifsUserArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.FileSystemUserArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.CifsUserArgs.builder
      builder.cifsUser(args(argsBuilder).build)

    /**
     * @param nfsUser The effective NFS User ID and Group ID when accessing the volume data.
     * @return builder
     */
    inline def nfsUser(args: Endofunction[com.pulumi.azurenative.netapp.inputs.NfsUserArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.FileSystemUserArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.NfsUserArgs.builder
      builder.nfsUser(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.inputs.ReplicationObjectArgs.Builder)
    /**
     * @param remotePath The full path to a volume that is to be migrated into ANF. Required for Migration volumes
     * @return builder
     */
    inline def remotePath(args: Endofunction[com.pulumi.azurenative.netapp.inputs.RemotePathArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.ReplicationObjectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.RemotePathArgs.builder
      builder.remotePath(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.inputs.SecretPasswordArgs.Builder)
    /**
     * @param identity Identity used to authenticate to KeyVault. Applicable if keySource is &#39;Microsoft.KeyVault&#39;.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.netapp.inputs.SecretPasswordIdentityArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.SecretPasswordArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.SecretPasswordIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param keyVaultProperties Properties provided by KeyVault.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.netapp.inputs.SecretPasswordKeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.SecretPasswordArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.SecretPasswordKeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.inputs.VolumeGroupMetaDataArgs.Builder)
    /**
     * @param globalPlacementRules Application specific placement rules for the volume group
     * @return builder
     */
    inline def globalPlacementRules(args: Endofunction[com.pulumi.azurenative.netapp.inputs.PlacementKeyValuePairsArgs.Builder]*):
        com.pulumi.azurenative.netapp.inputs.VolumeGroupMetaDataArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.netapp.inputs.PlacementKeyValuePairsArgs.builder
      builder.globalPlacementRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.netapp.inputs.VolumeGroupVolumePropertiesArgs.Builder)
    /**
     * @param dataProtection DataProtection type volumes include an object containing details of the replication
     * @return builder
     */
    inline def dataProtection(args: Endofunction[com.pulumi.azurenative.netapp.inputs.VolumePropertiesDataProtectionArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.VolumeGroupVolumePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.VolumePropertiesDataProtectionArgs.builder
      builder.dataProtection(args(argsBuilder).build)

    /**
     * @param exportPolicy Set of export policy rules
     * @return builder
     */
    inline def exportPolicy(args: Endofunction[com.pulumi.azurenative.netapp.inputs.VolumePropertiesExportPolicyArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.VolumeGroupVolumePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.VolumePropertiesExportPolicyArgs.builder
      builder.exportPolicy(args(argsBuilder).build)

    /**
     * @param placementRules Application specific placement rules for the particular volume
     * @return builder
     */
    inline def placementRules(args: Endofunction[com.pulumi.azurenative.netapp.inputs.PlacementKeyValuePairsArgs.Builder]*):
        com.pulumi.azurenative.netapp.inputs.VolumeGroupVolumePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.netapp.inputs.PlacementKeyValuePairsArgs.builder
      builder.placementRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.netapp.inputs.VolumePropertiesDataProtectionArgs.Builder)
    /**
     * @param backup Backup Properties
     * @return builder
     */
    inline def backup(args: Endofunction[com.pulumi.azurenative.netapp.inputs.VolumeBackupPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.VolumePropertiesDataProtectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.VolumeBackupPropertiesArgs.builder
      builder.backup(args(argsBuilder).build)

    /**
     * @param replication Replication properties
     * @return builder
     */
    inline def replication(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ReplicationObjectArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.VolumePropertiesDataProtectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.ReplicationObjectArgs.builder
      builder.replication(args(argsBuilder).build)

    /**
     * @param snapshot Snapshot properties.
     * @return builder
     */
    inline def snapshot(args: Endofunction[com.pulumi.azurenative.netapp.inputs.VolumeSnapshotPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.VolumePropertiesDataProtectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.VolumeSnapshotPropertiesArgs.builder
      builder.snapshot(args(argsBuilder).build)

    /**
     * @param volumeRelocation VolumeRelocation properties
     * @return builder
     */
    inline def volumeRelocation(args: Endofunction[com.pulumi.azurenative.netapp.inputs.VolumeRelocationPropertiesArgs.Builder]):
        com.pulumi.azurenative.netapp.inputs.VolumePropertiesDataProtectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.netapp.inputs.VolumeRelocationPropertiesArgs.builder
      builder.volumeRelocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.netapp.inputs.VolumePropertiesExportPolicyArgs.Builder)
    /**
     * @param rules Export policy rule
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.netapp.inputs.ExportPolicyRuleArgs.Builder]*):
        com.pulumi.azurenative.netapp.inputs.VolumePropertiesExportPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.netapp.inputs.ExportPolicyRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)
