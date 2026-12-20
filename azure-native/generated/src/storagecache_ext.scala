package org.ukiba.ko_pulumi
package azurenative

object storagecache_ext:
  extension (builder: com.pulumi.azurenative.storagecache.AmlFilesystemArgs.Builder)
    /**
     * @param encryptionSettings Specifies encryption settings of the AML file system.
     * @return builder
     */
    inline def encryptionSettings(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.AmlFilesystemEncryptionSettingsArgs.Builder]):
        com.pulumi.azurenative.storagecache.AmlFilesystemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.AmlFilesystemEncryptionSettingsArgs.builder
      builder.encryptionSettings(args(argsBuilder).build)

    /**
     * @param hsm Hydration and archive settings and status
     * @return builder
     */
    inline def hsm(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.AmlFilesystemHsmArgs.Builder]):
        com.pulumi.azurenative.storagecache.AmlFilesystemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.AmlFilesystemHsmArgs.builder
      builder.hsm(args(argsBuilder).build)

    /**
     * @param identity The managed identity used by the AML file system, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.AmlFilesystemIdentityArgs.Builder]):
        com.pulumi.azurenative.storagecache.AmlFilesystemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.AmlFilesystemIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param maintenanceWindow Start time of a 30-minute weekly maintenance window.
     * @return builder
     */
    inline def maintenanceWindow(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.AmlFilesystemMaintenanceWindowArgs.Builder]):
        com.pulumi.azurenative.storagecache.AmlFilesystemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.AmlFilesystemMaintenanceWindowArgs.builder
      builder.maintenanceWindow(args(argsBuilder).build)

    /**
     * @param rootSquashSettings Specifies root squash settings of the AML file system.
     * @return builder
     */
    inline def rootSquashSettings(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.AmlFilesystemRootSquashSettingsArgs.Builder]):
        com.pulumi.azurenative.storagecache.AmlFilesystemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.AmlFilesystemRootSquashSettingsArgs.builder
      builder.rootSquashSettings(args(argsBuilder).build)

    /**
     * @param sku SKU for the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.SkuNameArgs.Builder]):
        com.pulumi.azurenative.storagecache.AmlFilesystemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.SkuNameArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagecache.CacheArgs.Builder)
    /**
     * @param directoryServicesSettings Specifies Directory Services settings of the cache.
     * @return builder
     */
    inline def directoryServicesSettings(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.CacheDirectorySettingsArgs.Builder]):
        com.pulumi.azurenative.storagecache.CacheArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.CacheDirectorySettingsArgs.builder
      builder.directoryServicesSettings(args(argsBuilder).build)

    /**
     * @param encryptionSettings Specifies encryption settings of the cache.
     * @return builder
     */
    inline def encryptionSettings(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.CacheEncryptionSettingsArgs.Builder]):
        com.pulumi.azurenative.storagecache.CacheArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.CacheEncryptionSettingsArgs.builder
      builder.encryptionSettings(args(argsBuilder).build)

    /**
     * @param identity The identity of the cache, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.CacheIdentityArgs.Builder]):
        com.pulumi.azurenative.storagecache.CacheArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.CacheIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkSettings Specifies network settings of the cache.
     * @return builder
     */
    inline def networkSettings(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.CacheNetworkSettingsArgs.Builder]):
        com.pulumi.azurenative.storagecache.CacheArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.CacheNetworkSettingsArgs.builder
      builder.networkSettings(args(argsBuilder).build)

    /**
     * @param securitySettings Specifies security settings of the cache.
     * @return builder
     */
    inline def securitySettings(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.CacheSecuritySettingsArgs.Builder]):
        com.pulumi.azurenative.storagecache.CacheArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.CacheSecuritySettingsArgs.builder
      builder.securitySettings(args(argsBuilder).build)

    /**
     * @param sku SKU for the cache.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.CacheSkuArgs.Builder]):
        com.pulumi.azurenative.storagecache.CacheArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.CacheSkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param upgradeSettings Upgrade settings of the cache.
     * @return builder
     */
    inline def upgradeSettings(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.CacheUpgradeSettingsArgs.Builder]):
        com.pulumi.azurenative.storagecache.CacheArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.CacheUpgradeSettingsArgs.builder
      builder.upgradeSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagecache.StorageTargetArgs.Builder)
    /**
     * @param blobNfs Properties when targetType is blobNfs.
     * @return builder
     */
    inline def blobNfs(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.BlobNfsTargetArgs.Builder]):
        com.pulumi.azurenative.storagecache.StorageTargetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.BlobNfsTargetArgs.builder
      builder.blobNfs(args(argsBuilder).build)

    /**
     * @param clfs Properties when targetType is clfs.
     * @return builder
     */
    inline def clfs(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.ClfsTargetArgs.Builder]):
        com.pulumi.azurenative.storagecache.StorageTargetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.ClfsTargetArgs.builder
      builder.clfs(args(argsBuilder).build)

    /**
     * @param junctions List of cache namespace junctions to target for namespace associations.
     * @return builder
     */
    inline def junctions(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.NamespaceJunctionArgs.Builder]*):
        com.pulumi.azurenative.storagecache.StorageTargetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storagecache.inputs.NamespaceJunctionArgs.builder
      builder.junctions(args.map(_(argsBuilder).build)*)

    /**
     * @param nfs3 Properties when targetType is nfs3.
     * @return builder
     */
    inline def nfs3(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.Nfs3TargetArgs.Builder]):
        com.pulumi.azurenative.storagecache.StorageTargetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.Nfs3TargetArgs.builder
      builder.nfs3(args(argsBuilder).build)

    /**
     * @param unknown Properties when targetType is unknown.
     * @return builder
     */
    inline def unknown(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.UnknownTargetArgs.Builder]):
        com.pulumi.azurenative.storagecache.StorageTargetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.UnknownTargetArgs.builder
      builder.unknown(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagecache.inputs.AmlFilesystemEncryptionSettingsArgs.Builder)
    /**
     * @param keyEncryptionKey Specifies the location of the encryption key in Key Vault.
     * @return builder
     */
    inline def keyEncryptionKey(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.KeyVaultKeyReferenceArgs.Builder]):
        com.pulumi.azurenative.storagecache.inputs.AmlFilesystemEncryptionSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.KeyVaultKeyReferenceArgs.builder
      builder.keyEncryptionKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagecache.inputs.AmlFilesystemHsmArgs.Builder)
    /**
     * @param settings Specifies HSM settings of the AML file system.
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.AmlFilesystemHsmSettingsArgs.Builder]):
        com.pulumi.azurenative.storagecache.inputs.AmlFilesystemHsmArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.AmlFilesystemHsmSettingsArgs.builder
      builder.settings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagecache.inputs.CacheActiveDirectorySettingsArgs.Builder)
    /**
     * @param credentials Active Directory admin credentials used to join the HPC Cache to a domain.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.CacheActiveDirectorySettingsCredentialsArgs.Builder]):
        com.pulumi.azurenative.storagecache.inputs.CacheActiveDirectorySettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.CacheActiveDirectorySettingsCredentialsArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagecache.inputs.CacheDirectorySettingsArgs.Builder)
    /**
     * @param activeDirectory Specifies settings for joining the HPC Cache to an Active Directory domain.
     * @return builder
     */
    inline def activeDirectory(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.CacheActiveDirectorySettingsArgs.Builder]):
        com.pulumi.azurenative.storagecache.inputs.CacheDirectorySettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.CacheActiveDirectorySettingsArgs.builder
      builder.activeDirectory(args(argsBuilder).build)

    /**
     * @param usernameDownload Specifies settings for Extended Groups. Extended Groups allows users to be members of more than 16 groups.
     * @return builder
     */
    inline def usernameDownload(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.CacheUsernameDownloadSettingsArgs.Builder]):
        com.pulumi.azurenative.storagecache.inputs.CacheDirectorySettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.CacheUsernameDownloadSettingsArgs.builder
      builder.usernameDownload(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagecache.inputs.CacheEncryptionSettingsArgs.Builder)
    /**
     * @param keyEncryptionKey Specifies the location of the key encryption key in key vault.
     * @return builder
     */
    inline def keyEncryptionKey(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.KeyVaultKeyReferenceArgs.Builder]):
        com.pulumi.azurenative.storagecache.inputs.CacheEncryptionSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.KeyVaultKeyReferenceArgs.builder
      builder.keyEncryptionKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagecache.inputs.CacheSecuritySettingsArgs.Builder)
    /**
     * @param accessPolicies NFS access policies defined for this cache.
     * @return builder
     */
    inline def accessPolicies(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.NfsAccessPolicyArgs.Builder]*):
        com.pulumi.azurenative.storagecache.inputs.CacheSecuritySettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storagecache.inputs.NfsAccessPolicyArgs.builder
      builder.accessPolicies(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.storagecache.inputs.CacheUsernameDownloadSettingsArgs.Builder)
    /**
     * @param credentials When present, these are the credentials for the secure LDAP connection.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.CacheUsernameDownloadSettingsCredentialsArgs.Builder]):
        com.pulumi.azurenative.storagecache.inputs.CacheUsernameDownloadSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.CacheUsernameDownloadSettingsCredentialsArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagecache.inputs.GetRequiredAmlFSSubnetsSizeArgs.Builder)
    /**
     * @param sku SKU for the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.SkuNameArgs.Builder]):
        com.pulumi.azurenative.storagecache.inputs.GetRequiredAmlFSSubnetsSizeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.SkuNameArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagecache.inputs.GetRequiredAmlFSSubnetsSizePlainArgs.Builder)
    /**
     * @param sku SKU for the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.SkuName.Builder]):
        com.pulumi.azurenative.storagecache.inputs.GetRequiredAmlFSSubnetsSizePlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.SkuName.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagecache.inputs.KeyVaultKeyReferenceArgs.Builder)
    /**
     * @param sourceVault Describes a resource Id to source key vault.
     * @return builder
     */
    inline def sourceVault(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.KeyVaultKeyReferenceSourceVaultArgs.Builder]):
        com.pulumi.azurenative.storagecache.inputs.KeyVaultKeyReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagecache.inputs.KeyVaultKeyReferenceSourceVaultArgs.builder
      builder.sourceVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagecache.inputs.NfsAccessPolicyArgs.Builder)
    /**
     * @param accessRules The set of rules describing client accesses allowed under this policy.
     * @return builder
     */
    inline def accessRules(args: Endofunction[com.pulumi.azurenative.storagecache.inputs.NfsAccessRuleArgs.Builder]*):
        com.pulumi.azurenative.storagecache.inputs.NfsAccessPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storagecache.inputs.NfsAccessRuleArgs.builder
      builder.accessRules(args.map(_(argsBuilder).build)*)
