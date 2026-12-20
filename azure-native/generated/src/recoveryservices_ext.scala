package org.ukiba.ko_pulumi
package azurenative

object recoveryservices_ext:
  extension (builder: com.pulumi.azurenative.recoveryservices.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties PrivateEndpointConnectionResource properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.PrivateEndpointConnectionArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.PrivateEndpointConnectionArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.ReplicationFabricArgs.Builder)
    /**
     * @param properties Fabric creation input.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.FabricCreationInputPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.ReplicationFabricArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.FabricCreationInputPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.ReplicationMigrationItemArgs.Builder)
    /**
     * @param properties Enable migration input properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.EnableMigrationInputPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.ReplicationMigrationItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.EnableMigrationInputPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.ReplicationNetworkMappingArgs.Builder)
    /**
     * @param properties Input properties for creating network mapping.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.CreateNetworkMappingInputPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.ReplicationNetworkMappingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.CreateNetworkMappingInputPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.ReplicationPolicyArgs.Builder)
    /**
     * @param properties Policy creation properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.CreatePolicyInputPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.ReplicationPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.CreatePolicyInputPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.ReplicationProtectedItemArgs.Builder)
    /**
     * @param properties Enable protection input properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.EnableProtectionInputPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.ReplicationProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.EnableProtectionInputPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.ReplicationProtectionClusterArgs.Builder)
    /**
     * @param properties The custom data.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ReplicationProtectionClusterPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.ReplicationProtectionClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ReplicationProtectionClusterPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.ReplicationProtectionContainerMappingArgs.Builder)
    /**
     * @param properties Configure protection input properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.CreateProtectionContainerMappingInputPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.ReplicationProtectionContainerMappingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.CreateProtectionContainerMappingInputPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.ReplicationRecoveryPlanArgs.Builder)
    /**
     * @param properties Recovery plan creation properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.CreateRecoveryPlanInputPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.ReplicationRecoveryPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.CreateRecoveryPlanInputPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.ReplicationRecoveryServicesProviderArgs.Builder)
    /**
     * @param properties The properties of an add provider request.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AddRecoveryServicesProviderInputPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.ReplicationRecoveryServicesProviderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AddRecoveryServicesProviderInputPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.ReplicationStorageClassificationMappingArgs.Builder)
    /**
     * @param properties Storage mapping input properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.StorageMappingInputPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.ReplicationStorageClassificationMappingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.StorageMappingInputPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.ReplicationvCenterArgs.Builder)
    /**
     * @param properties The properties of an add vCenter request.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AddVCenterRequestPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.ReplicationvCenterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AddVCenterRequestPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.ResourceGuardProxyArgs.Builder)
    /**
     * @param properties ResourceGuardProxyBaseResource properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ResourceGuardProxyBaseArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.ResourceGuardProxyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ResourceGuardProxyBaseArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.VaultArgs.Builder)
    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.IdentityDataArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.VaultArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.IdentityDataArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Properties of the vault.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.VaultArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Identifies the unique system identifier for each Azure resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.VaultArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.A2AEnableProtectionInputArgs.Builder)
    /**
     * @param diskEncryptionInfo The recovery disk encryption information (for two pass flows).
     * @return builder
     */
    inline def diskEncryptionInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DiskEncryptionInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.A2AEnableProtectionInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DiskEncryptionInfoArgs.builder
      builder.diskEncryptionInfo(args(argsBuilder).build)

    /**
     * @param recoveryExtendedLocation The recovery extended location.
     * @return builder
     */
    inline def recoveryExtendedLocation(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.A2AEnableProtectionInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ExtendedLocationArgs.builder
      builder.recoveryExtendedLocation(args(argsBuilder).build)

    /**
     * @param vmDisks The list of vm disk details.
     * @return builder
     */
    inline def vmDisks(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.A2AVmDiskInputDetailsArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.A2AEnableProtectionInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.A2AVmDiskInputDetailsArgs.builder
      builder.vmDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param vmManagedDisks The list of vm managed disk details.
     * @return builder
     */
    inline def vmManagedDisks(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.A2AVmManagedDiskInputDetailsArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.A2AEnableProtectionInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.A2AVmManagedDiskInputDetailsArgs.builder
      builder.vmManagedDisks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.A2AReplicationProtectionClusterDetailsArgs.Builder)
    /**
     * @param initialPrimaryExtendedLocation The initial primary extended location.
     * @return builder
     */
    inline def initialPrimaryExtendedLocation(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.A2AReplicationProtectionClusterDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ExtendedLocationArgs.builder
      builder.initialPrimaryExtendedLocation(args(argsBuilder).build)

    /**
     * @param initialRecoveryExtendedLocation The initial recovery extended location.
     * @return builder
     */
    inline def initialRecoveryExtendedLocation(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.A2AReplicationProtectionClusterDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ExtendedLocationArgs.builder
      builder.initialRecoveryExtendedLocation(args(argsBuilder).build)

    /**
     * @param primaryExtendedLocation The primary Extended Location.
     * @return builder
     */
    inline def primaryExtendedLocation(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.A2AReplicationProtectionClusterDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ExtendedLocationArgs.builder
      builder.primaryExtendedLocation(args(argsBuilder).build)

    /**
     * @param recoveryExtendedLocation The recovery Extended Location.
     * @return builder
     */
    inline def recoveryExtendedLocation(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.A2AReplicationProtectionClusterDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ExtendedLocationArgs.builder
      builder.recoveryExtendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.A2ASharedDiskReplicationDetailsArgs.Builder)
    /**
     * @param protectedManagedDisks The list of protected managed disks.
     * @return builder
     */
    inline def protectedManagedDisks(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.A2AProtectedManagedDiskDetailsArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.A2ASharedDiskReplicationDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.A2AProtectedManagedDiskDetailsArgs.builder
      builder.protectedManagedDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param unprotectedDisks The list of unprotected disks.
     * @return builder
     */
    inline def unprotectedDisks(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.A2AUnprotectedDiskDetailsArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.A2ASharedDiskReplicationDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.A2AUnprotectedDiskDetailsArgs.builder
      builder.unprotectedDisks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.A2AVmManagedDiskInputDetailsArgs.Builder)
    /**
     * @param diskEncryptionInfo The recovery disk encryption information (for one / single pass flows).
     * @return builder
     */
    inline def diskEncryptionInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DiskEncryptionInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.A2AVmManagedDiskInputDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DiskEncryptionInfoArgs.builder
      builder.diskEncryptionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AddRecoveryServicesProviderInputPropertiesArgs.Builder)
    /**
     * @param authenticationIdentityInput The identity provider input for DRA authentication.
     * @return builder
     */
    inline def authenticationIdentityInput(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.IdentityProviderInputArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AddRecoveryServicesProviderInputPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.IdentityProviderInputArgs.builder
      builder.authenticationIdentityInput(args(argsBuilder).build)

    /**
     * @param dataPlaneAuthenticationIdentityInput The identity provider input for data plane authentication.
     * @return builder
     */
    inline def dataPlaneAuthenticationIdentityInput(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.IdentityProviderInputArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AddRecoveryServicesProviderInputPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.IdentityProviderInputArgs.builder
      builder.dataPlaneAuthenticationIdentityInput(args(argsBuilder).build)

    /**
     * @param resourceAccessIdentityInput The identity provider input for resource access.
     * @return builder
     */
    inline def resourceAccessIdentityInput(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.IdentityProviderInputArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AddRecoveryServicesProviderInputPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.IdentityProviderInputArgs.builder
      builder.resourceAccessIdentityInput(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureBackupServerContainerArgs.Builder)
    /**
     * @param extendedInfo Extended Info of the container.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DPMContainerExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureBackupServerContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DPMContainerExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureFileShareProtectionPolicyArgs.Builder)
    /**
     * @param vaultRetentionPolicy Retention policy with the details on hardened backup copy retention ranges.
     * @return builder
     */
    inline def vaultRetentionPolicy(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.VaultRetentionPolicyArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureFileShareProtectionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.VaultRetentionPolicyArgs.builder
      builder.vaultRetentionPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureFileshareProtectedItemArgs.Builder)
    /**
     * @param extendedInfo Additional information with this backup item.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AzureFileshareProtectedItemExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureFileshareProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AzureFileshareProtectedItemExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

    /**
     * @param kpisHealths Health details of different KPIs
     * @return builder
     */
    inline def kpisHealths(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.Builder, com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs]]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureFileshareProtectedItemArgs.Builder =
      builder.kpisHealths(entries(MapEntries.empty(args => args(com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSClassicComputeVMProtectedItemArgs.Builder)
    /**
     * @param extendedInfo Additional information for this backup item.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSVMProtectedItemExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSClassicComputeVMProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSVMProtectedItemExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

    /**
     * @param extendedProperties Extended Properties for Azure IaasVM Backup.
     * @return builder
     */
    inline def extendedProperties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ExtendedPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSClassicComputeVMProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ExtendedPropertiesArgs.builder
      builder.extendedProperties(args(argsBuilder).build)

    /**
     * @param kpisHealths Health details of different KPIs
     * @return builder
     */
    inline def kpisHealths(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.Builder, com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs]]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSClassicComputeVMProtectedItemArgs.Builder =
      builder.kpisHealths(entries(MapEntries.empty(args => args(com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSComputeVMProtectedItemArgs.Builder)
    /**
     * @param extendedInfo Additional information for this backup item.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSVMProtectedItemExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSComputeVMProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSVMProtectedItemExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

    /**
     * @param extendedProperties Extended Properties for Azure IaasVM Backup.
     * @return builder
     */
    inline def extendedProperties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ExtendedPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSComputeVMProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ExtendedPropertiesArgs.builder
      builder.extendedProperties(args(argsBuilder).build)

    /**
     * @param kpisHealths Health details of different KPIs
     * @return builder
     */
    inline def kpisHealths(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.Builder, com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs]]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSComputeVMProtectedItemArgs.Builder =
      builder.kpisHealths(entries(MapEntries.empty(args => args(com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSVMProtectedItemArgs.Builder)
    /**
     * @param extendedInfo Additional information for this backup item.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSVMProtectedItemExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSVMProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSVMProtectedItemExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

    /**
     * @param extendedProperties Extended Properties for Azure IaasVM Backup.
     * @return builder
     */
    inline def extendedProperties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ExtendedPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSVMProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ExtendedPropertiesArgs.builder
      builder.extendedProperties(args(argsBuilder).build)

    /**
     * @param kpisHealths Health details of different KPIs
     * @return builder
     */
    inline def kpisHealths(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.Builder, com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs]]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSVMProtectedItemArgs.Builder =
      builder.kpisHealths(entries(MapEntries.empty(args => args(com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSVMProtectionPolicyArgs.Builder)
    inline def instantRPDetails(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.InstantRPAdditionalDetailsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSVMProtectionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.InstantRPAdditionalDetailsArgs.builder
      builder.instantRPDetails(args(argsBuilder).build)

    /**
     * @param tieringPolicy Tiering policy to automatically move RPs to another tier
     * Key is Target Tier, defined in RecoveryPointTierType enum.
     * Tiering policy specifies the criteria to move RP to the target tier.
     * @return builder
     */
    inline def tieringPolicy(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.recoveryservices.inputs.TieringPolicyArgs.Builder, com.pulumi.azurenative.recoveryservices.inputs.TieringPolicyArgs]]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureIaaSVMProtectionPolicyArgs.Builder =
      builder.tieringPolicy(entries(MapEntries.empty(args => args(com.pulumi.azurenative.recoveryservices.inputs.TieringPolicyArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureSQLAGWorkloadContainerProtectionContainerArgs.Builder)
    /**
     * @param extendedInfo Additional details of a workload container.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AzureWorkloadContainerExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureSQLAGWorkloadContainerProtectionContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AzureWorkloadContainerExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureSqlProtectedItemArgs.Builder)
    /**
     * @param extendedInfo Additional information for this backup item.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AzureSqlProtectedItemExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureSqlProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AzureSqlProtectedItemExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureVMAppContainerProtectionContainerArgs.Builder)
    /**
     * @param extendedInfo Additional details of a workload container.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AzureWorkloadContainerExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVMAppContainerProtectionContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AzureWorkloadContainerExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectedItemArgs.Builder)
    /**
     * @param extendedInfo Additional information for this backup item.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectedItemExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectedItemExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

    /**
     * @param kpisHealths Health details of different KPIs
     * @return builder
     */
    inline def kpisHealths(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.Builder, com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs]]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectedItemArgs.Builder =
      builder.kpisHealths(entries(MapEntries.empty(args => args(com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.builder).build)).asJava)

    /**
     * @param nodesList List of the nodes in case of distributed container.
     * @return builder
     */
    inline def nodesList(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DistributedNodesInfoArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectedItemArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DistributedNodesInfoArgs.builder
      builder.nodesList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectionPolicyArgs.Builder)
    /**
     * @param settings Common settings for the backup management
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.SettingsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.SettingsArgs.builder
      builder.settings(args(argsBuilder).build)

    /**
     * @param subProtectionPolicy List of sub-protection policies which includes schedule and retention
     * @return builder
     */
    inline def subProtectionPolicy(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.SubProtectionPolicyArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectionPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.SubProtectionPolicyArgs.builder
      builder.subProtectionPolicy(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSAPAseDatabaseProtectedItemArgs.Builder)
    /**
     * @param extendedInfo Additional information for this backup item.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectedItemExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSAPAseDatabaseProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectedItemExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

    /**
     * @param kpisHealths Health details of different KPIs
     * @return builder
     */
    inline def kpisHealths(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.Builder, com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs]]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSAPAseDatabaseProtectedItemArgs.Builder =
      builder.kpisHealths(entries(MapEntries.empty(args => args(com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.builder).build)).asJava)

    /**
     * @param nodesList List of the nodes in case of distributed container.
     * @return builder
     */
    inline def nodesList(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DistributedNodesInfoArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSAPAseDatabaseProtectedItemArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DistributedNodesInfoArgs.builder
      builder.nodesList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSAPHanaDBInstanceProtectedItemArgs.Builder)
    /**
     * @param extendedInfo Additional information for this backup item.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectedItemExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSAPHanaDBInstanceProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectedItemExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

    /**
     * @param kpisHealths Health details of different KPIs
     * @return builder
     */
    inline def kpisHealths(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.Builder, com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs]]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSAPHanaDBInstanceProtectedItemArgs.Builder =
      builder.kpisHealths(entries(MapEntries.empty(args => args(com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.builder).build)).asJava)

    /**
     * @param nodesList List of the nodes in case of distributed container.
     * @return builder
     */
    inline def nodesList(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DistributedNodesInfoArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSAPHanaDBInstanceProtectedItemArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DistributedNodesInfoArgs.builder
      builder.nodesList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSAPHanaDatabaseProtectedItemArgs.Builder)
    /**
     * @param extendedInfo Additional information for this backup item.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectedItemExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSAPHanaDatabaseProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectedItemExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

    /**
     * @param kpisHealths Health details of different KPIs
     * @return builder
     */
    inline def kpisHealths(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.Builder, com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs]]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSAPHanaDatabaseProtectedItemArgs.Builder =
      builder.kpisHealths(entries(MapEntries.empty(args => args(com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.builder).build)).asJava)

    /**
     * @param nodesList List of the nodes in case of distributed container.
     * @return builder
     */
    inline def nodesList(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DistributedNodesInfoArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSAPHanaDatabaseProtectedItemArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DistributedNodesInfoArgs.builder
      builder.nodesList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSQLDatabaseProtectedItemArgs.Builder)
    /**
     * @param extendedInfo Additional information for this backup item.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectedItemExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSQLDatabaseProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadProtectedItemExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

    /**
     * @param kpisHealths Health details of different KPIs
     * @return builder
     */
    inline def kpisHealths(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.Builder, com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs]]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSQLDatabaseProtectedItemArgs.Builder =
      builder.kpisHealths(entries(MapEntries.empty(args => args(com.pulumi.azurenative.recoveryservices.inputs.KPIResourceHealthDetailsArgs.builder).build)).asJava)

    /**
     * @param nodesList List of the nodes in case of distributed container.
     * @return builder
     */
    inline def nodesList(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DistributedNodesInfoArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.AzureVmWorkloadSQLDatabaseProtectedItemArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DistributedNodesInfoArgs.builder
      builder.nodesList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureWorkloadContainerArgs.Builder)
    /**
     * @param extendedInfo Additional details of a workload container.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AzureWorkloadContainerExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureWorkloadContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AzureWorkloadContainerExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.AzureWorkloadContainerExtendedInfoArgs.Builder)
    /**
     * @param inquiryInfo Inquiry Status for the container.
     * @return builder
     */
    inline def inquiryInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.InquiryInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.AzureWorkloadContainerExtendedInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.InquiryInfoArgs.builder
      builder.inquiryInfo(args(argsBuilder).build)

    /**
     * @param nodesList List of the nodes in case of distributed container.
     * @return builder
     */
    inline def nodesList(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DistributedNodesInfoArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.AzureWorkloadContainerExtendedInfoArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DistributedNodesInfoArgs.builder
      builder.nodesList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.CreateRecoveryPlanInputPropertiesArgs.Builder)
    /**
     * @param groups The recovery plan groups.
     * @return builder
     */
    inline def groups(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanGroupArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.CreateRecoveryPlanInputPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanGroupArgs.builder
      builder.groups(args.map(_(argsBuilder).build)*)

    /**
     * @param providerSpecificInput The provider specific input.
     * @return builder
     */
    inline def providerSpecificInput(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanA2AInputArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.CreateRecoveryPlanInputPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanA2AInputArgs.builder
      builder.providerSpecificInput(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.DPMProtectedItemArgs.Builder)
    /**
     * @param extendedInfo Extended info of the backup item.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DPMProtectedItemExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.DPMProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DPMProtectedItemExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.DailyRetentionFormatArgs.Builder)
    /**
     * @param daysOfTheMonth List of days of the month.
     * @return builder
     */
    inline def daysOfTheMonth(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DayArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.DailyRetentionFormatArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DayArgs.builder
      builder.daysOfTheMonth(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.DailyRetentionScheduleArgs.Builder)
    /**
     * @param retentionDuration Retention duration of retention Policy.
     * @return builder
     */
    inline def retentionDuration(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.RetentionDurationArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.DailyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.RetentionDurationArgs.builder
      builder.retentionDuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.DiskEncryptionInfoArgs.Builder)
    /**
     * @param diskEncryptionKeyInfo The recovery KeyVault reference for secret.
     * @return builder
     */
    inline def diskEncryptionKeyInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DiskEncryptionKeyInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.DiskEncryptionInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DiskEncryptionKeyInfoArgs.builder
      builder.diskEncryptionKeyInfo(args(argsBuilder).build)

    /**
     * @param keyEncryptionKeyInfo The recovery KeyVault reference for key.
     * @return builder
     */
    inline def keyEncryptionKeyInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.KeyEncryptionKeyInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.DiskEncryptionInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.KeyEncryptionKeyInfoArgs.builder
      builder.keyEncryptionKeyInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.DpmContainerArgs.Builder)
    /**
     * @param extendedInfo Extended Info of the container.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DPMContainerExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.DpmContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DPMContainerExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.EnableMigrationInputPropertiesArgs.Builder)
    /**
     * @param providerSpecificDetails The provider specific details.
     * @return builder
     */
    inline def providerSpecificDetails(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.VMwareCbtEnableMigrationInputArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.EnableMigrationInputPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.VMwareCbtEnableMigrationInputArgs.builder
      builder.providerSpecificDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.ExtendedPropertiesArgs.Builder)
    /**
     * @param diskExclusionProperties Extended Properties for Disk Exclusion.
     * @return builder
     */
    inline def diskExclusionProperties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DiskExclusionPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.ExtendedPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DiskExclusionPropertiesArgs.builder
      builder.diskExclusionProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.GenericContainerArgs.Builder)
    /**
     * @param extendedInformation Extended information (not returned in List container API calls)
     * @return builder
     */
    inline def extendedInformation(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.GenericContainerExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.GenericContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.GenericContainerExtendedInfoArgs.builder
      builder.extendedInformation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.GenericContainerExtendedInfoArgs.Builder)
    /**
     * @param containerIdentityInfo Container identity information
     * @return builder
     */
    inline def containerIdentityInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ContainerIdentityInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.GenericContainerExtendedInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ContainerIdentityInfoArgs.builder
      builder.containerIdentityInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.GenericProtectionPolicyArgs.Builder)
    /**
     * @param subProtectionPolicy List of sub-protection policies which includes schedule and retention
     * @return builder
     */
    inline def subProtectionPolicy(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.SubProtectionPolicyArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.GenericProtectionPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.SubProtectionPolicyArgs.builder
      builder.subProtectionPolicy(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.GetRecoveryPointAccessTokenArgs.Builder)
    /**
     * @param properties AADPropertiesResource properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AADPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.GetRecoveryPointAccessTokenArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AADPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.GetRecoveryPointAccessTokenPlainArgs.Builder)
    /**
     * @param properties AADPropertiesResource properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AADProperties.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.GetRecoveryPointAccessTokenPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AADProperties.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.HealthErrorArgs.Builder)
    /**
     * @param innerHealthErrors The inner health errors. HealthError having a list of HealthError as child errors is problematic. InnerHealthError is used because this will prevent an infinite loop of structures when Hydra tries to auto-generate the contract. We are exposing the related health errors as inner health errors and all API consumers can utilize this in the same fashion as Exception -&amp;gt; InnerException.
     * @return builder
     */
    inline def innerHealthErrors(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.InnerHealthErrorArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.HealthErrorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.InnerHealthErrorArgs.builder
      builder.innerHealthErrors(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.HyperVReplicaAzureEnableProtectionInputArgs.Builder)
    /**
     * @param disksToIncludeForManagedDisks The disks to include list for managed disks.
     * @return builder
     */
    inline def disksToIncludeForManagedDisks(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.HyperVReplicaAzureDiskInputDetailsArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.HyperVReplicaAzureEnableProtectionInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.HyperVReplicaAzureDiskInputDetailsArgs.builder
      builder.disksToIncludeForManagedDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param targetVmSecurityProfile The target VM security profile.
     * @return builder
     */
    inline def targetVmSecurityProfile(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.SecurityProfilePropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.HyperVReplicaAzureEnableProtectionInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.SecurityProfilePropertiesArgs.builder
      builder.targetVmSecurityProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.InMageAzureV2EnableProtectionInputArgs.Builder)
    /**
     * @param disksToInclude The disks to include list.
     * @return builder
     */
    inline def disksToInclude(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.InMageAzureV2DiskInputDetailsArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.InMageAzureV2EnableProtectionInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.InMageAzureV2DiskInputDetailsArgs.builder
      builder.disksToInclude(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.InMageDiskExclusionInputArgs.Builder)
    /**
     * @param diskSignatureOptions The guest disk signature based option for disk exclusion.
     * @return builder
     */
    inline def diskSignatureOptions(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.InMageDiskSignatureExclusionOptionsArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.InMageDiskExclusionInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.InMageDiskSignatureExclusionOptionsArgs.builder
      builder.diskSignatureOptions(args.map(_(argsBuilder).build)*)

    /**
     * @param volumeOptions The volume label based option for disk exclusion.
     * @return builder
     */
    inline def volumeOptions(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.InMageVolumeExclusionOptionsArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.InMageDiskExclusionInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.InMageVolumeExclusionOptionsArgs.builder
      builder.volumeOptions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.InMageEnableProtectionInputArgs.Builder)
    /**
     * @param diskExclusionInput The enable disk exclusion input.
     * @return builder
     */
    inline def diskExclusionInput(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.InMageDiskExclusionInputArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.InMageEnableProtectionInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.InMageDiskExclusionInputArgs.builder
      builder.diskExclusionInput(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.InMageRcmEnableProtectionInputArgs.Builder)
    /**
     * @param disksDefault The default disk input.
     * @return builder
     */
    inline def disksDefault(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.InMageRcmDisksDefaultInputArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.InMageRcmEnableProtectionInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.InMageRcmDisksDefaultInputArgs.builder
      builder.disksDefault(args(argsBuilder).build)

    /**
     * @param disksToInclude The disks to include list.
     * @return builder
     */
    inline def disksToInclude(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.InMageRcmDiskInputArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.InMageRcmEnableProtectionInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.InMageRcmDiskInputArgs.builder
      builder.disksToInclude(args.map(_(argsBuilder).build)*)

    /**
     * @param seedManagedDiskTags The tags for the seed managed disks.
     * @return builder
     */
    inline def seedManagedDiskTags(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.UserCreatedResourceTagArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.InMageRcmEnableProtectionInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.UserCreatedResourceTagArgs.builder
      builder.seedManagedDiskTags(args.map(_(argsBuilder).build)*)

    /**
     * @param targetManagedDiskTags The tags for the target managed disks.
     * @return builder
     */
    inline def targetManagedDiskTags(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.UserCreatedResourceTagArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.InMageRcmEnableProtectionInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.UserCreatedResourceTagArgs.builder
      builder.targetManagedDiskTags(args.map(_(argsBuilder).build)*)

    /**
     * @param targetNicTags The tags for the target NICs.
     * @return builder
     */
    inline def targetNicTags(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.UserCreatedResourceTagArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.InMageRcmEnableProtectionInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.UserCreatedResourceTagArgs.builder
      builder.targetNicTags(args.map(_(argsBuilder).build)*)

    /**
     * @param targetVmSecurityProfile The target VM security profile.
     * @return builder
     */
    inline def targetVmSecurityProfile(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.SecurityProfilePropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.InMageRcmEnableProtectionInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.SecurityProfilePropertiesArgs.builder
      builder.targetVmSecurityProfile(args(argsBuilder).build)

    /**
     * @param targetVmTags The target VM tags.
     * @return builder
     */
    inline def targetVmTags(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.UserCreatedResourceTagArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.InMageRcmEnableProtectionInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.UserCreatedResourceTagArgs.builder
      builder.targetVmTags(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.InMageRcmFabricCreationInputArgs.Builder)
    /**
     * @param sourceAgentIdentity The identity provider input for source agent authentication.
     * @return builder
     */
    inline def sourceAgentIdentity(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.IdentityProviderInputArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.InMageRcmFabricCreationInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.IdentityProviderInputArgs.builder
      builder.sourceAgentIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.InquiryInfoArgs.Builder)
    /**
     * @param inquiryDetails Inquiry Details which will have workload specific details.
     * For e.g. - For SQL and oracle this will contain different details.
     * @return builder
     */
    inline def inquiryDetails(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.WorkloadInquiryDetailsArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.InquiryInfoArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.WorkloadInquiryDetailsArgs.builder
      builder.inquiryDetails(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.LongTermRetentionPolicyArgs.Builder)
    /**
     * @param dailySchedule Daily retention schedule of the protection policy.
     * @return builder
     */
    inline def dailySchedule(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DailyRetentionScheduleArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.LongTermRetentionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DailyRetentionScheduleArgs.builder
      builder.dailySchedule(args(argsBuilder).build)

    /**
     * @param monthlySchedule Monthly retention schedule of the protection policy.
     * @return builder
     */
    inline def monthlySchedule(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.MonthlyRetentionScheduleArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.LongTermRetentionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.MonthlyRetentionScheduleArgs.builder
      builder.monthlySchedule(args(argsBuilder).build)

    /**
     * @param weeklySchedule Weekly retention schedule of the protection policy.
     * @return builder
     */
    inline def weeklySchedule(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.WeeklyRetentionScheduleArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.LongTermRetentionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.WeeklyRetentionScheduleArgs.builder
      builder.weeklySchedule(args(argsBuilder).build)

    /**
     * @param yearlySchedule Yearly retention schedule of the protection policy.
     * @return builder
     */
    inline def yearlySchedule(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.YearlyRetentionScheduleArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.LongTermRetentionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.YearlyRetentionScheduleArgs.builder
      builder.yearlySchedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.MabContainerArgs.Builder)
    /**
     * @param extendedInfo Additional information for this container
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.MabContainerExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.MabContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.MabContainerExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

    /**
     * @param mabContainerHealthDetails Health details on this mab container.
     * @return builder
     */
    inline def mabContainerHealthDetails(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.MABContainerHealthDetailsArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.MabContainerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.MABContainerHealthDetailsArgs.builder
      builder.mabContainerHealthDetails(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.MabFileFolderProtectedItemArgs.Builder)
    /**
     * @param extendedInfo Additional information with this backup item.
     * @return builder
     */
    inline def extendedInfo(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.MabFileFolderProtectedItemExtendedInfoArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.MabFileFolderProtectedItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.MabFileFolderProtectedItemExtendedInfoArgs.builder
      builder.extendedInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.MonitoringSettingsArgs.Builder)
    /**
     * @param azureMonitorAlertSettings Settings for Azure Monitor based alerts
     * @return builder
     */
    inline def azureMonitorAlertSettings(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.AzureMonitorAlertSettingsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.MonitoringSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.AzureMonitorAlertSettingsArgs.builder
      builder.azureMonitorAlertSettings(args(argsBuilder).build)

    /**
     * @param classicAlertSettings Settings for classic alerts
     * @return builder
     */
    inline def classicAlertSettings(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ClassicAlertSettingsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.MonitoringSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ClassicAlertSettingsArgs.builder
      builder.classicAlertSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.MonthlyRetentionScheduleArgs.Builder)
    /**
     * @param retentionDuration Retention duration of retention Policy.
     * @return builder
     */
    inline def retentionDuration(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.RetentionDurationArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.MonthlyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.RetentionDurationArgs.builder
      builder.retentionDuration(args(argsBuilder).build)

    /**
     * @param retentionScheduleDaily Daily retention format for monthly retention policy.
     * @return builder
     */
    inline def retentionScheduleDaily(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DailyRetentionFormatArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.MonthlyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DailyRetentionFormatArgs.builder
      builder.retentionScheduleDaily(args(argsBuilder).build)

    /**
     * @param retentionScheduleWeekly Weekly retention format for monthly retention policy.
     * @return builder
     */
    inline def retentionScheduleWeekly(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.WeeklyRetentionFormatArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.MonthlyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.WeeklyRetentionFormatArgs.builder
      builder.retentionScheduleWeekly(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint Gets or sets private endpoint associated with the private endpoint connection
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Gets or sets private link service connection state
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanA2AInputArgs.Builder)
    /**
     * @param primaryExtendedLocation The primary extended location.
     * @return builder
     */
    inline def primaryExtendedLocation(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanA2AInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ExtendedLocationArgs.builder
      builder.primaryExtendedLocation(args(argsBuilder).build)

    /**
     * @param recoveryExtendedLocation The recovery extended location.
     * @return builder
     */
    inline def recoveryExtendedLocation(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanA2AInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ExtendedLocationArgs.builder
      builder.recoveryExtendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanGroupArgs.Builder)
    /**
     * @param endGroupActions The end group actions.
     * @return builder
     */
    inline def endGroupActions(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanActionArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanActionArgs.builder
      builder.endGroupActions(args.map(_(argsBuilder).build)*)

    /**
     * @param replicationProtectedItems The list of protected items.
     * @return builder
     */
    inline def replicationProtectedItems(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanProtectedItemArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanProtectedItemArgs.builder
      builder.replicationProtectedItems(args.map(_(argsBuilder).build)*)

    /**
     * @param startGroupActions The start group actions.
     * @return builder
     */
    inline def startGroupActions(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanActionArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.RecoveryPlanActionArgs.builder
      builder.startGroupActions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.ReplicationProtectionClusterPropertiesArgs.Builder)
    /**
     * @param clusterRegisteredNodes The registered node details.
     * @return builder
     */
    inline def clusterRegisteredNodes(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.RegisteredClusterNodesArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.ReplicationProtectionClusterPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.RegisteredClusterNodesArgs.builder
      builder.clusterRegisteredNodes(args.map(_(argsBuilder).build)*)

    /**
     * @param currentScenario The current scenario.
     * @return builder
     */
    inline def currentScenario(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.CurrentScenarioDetailsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.ReplicationProtectionClusterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.CurrentScenarioDetailsArgs.builder
      builder.currentScenario(args(argsBuilder).build)

    /**
     * @param healthErrors List of health errors.
     * @return builder
     */
    inline def healthErrors(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.HealthErrorArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.ReplicationProtectionClusterPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.HealthErrorArgs.builder
      builder.healthErrors(args.map(_(argsBuilder).build)*)

    /**
     * @param providerSpecificDetails The Replication cluster provider custom settings.
     * @return builder
     */
    inline def providerSpecificDetails(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.A2AReplicationProtectionClusterDetailsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.ReplicationProtectionClusterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.A2AReplicationProtectionClusterDetailsArgs.builder
      builder.providerSpecificDetails(args(argsBuilder).build)

    /**
     * @param sharedDiskProperties The shared disk properties.
     * @return builder
     */
    inline def sharedDiskProperties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.SharedDiskReplicationItemPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.ReplicationProtectionClusterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.SharedDiskReplicationItemPropertiesArgs.builder
      builder.sharedDiskProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.ResourceGuardProxyBaseArgs.Builder)
    inline def resourceGuardOperationDetails(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ResourceGuardOperationDetailArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.ResourceGuardProxyBaseArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ResourceGuardOperationDetailArgs.builder
      builder.resourceGuardOperationDetails(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.RestoreSettingsArgs.Builder)
    /**
     * @param crossSubscriptionRestoreSettings Settings for CrossSubscriptionRestore
     * @return builder
     */
    inline def crossSubscriptionRestoreSettings(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.CrossSubscriptionRestoreSettingsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.RestoreSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.CrossSubscriptionRestoreSettingsArgs.builder
      builder.crossSubscriptionRestoreSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.SecuritySettingsArgs.Builder)
    /**
     * @param immutabilitySettings Immutability Settings of a vault
     * @return builder
     */
    inline def immutabilitySettings(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.ImmutabilitySettingsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.SecuritySettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.ImmutabilitySettingsArgs.builder
      builder.immutabilitySettings(args(argsBuilder).build)

    /**
     * @param softDeleteSettings Soft delete Settings of a vault
     * @return builder
     */
    inline def softDeleteSettings(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.SoftDeleteSettingsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.SecuritySettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.SoftDeleteSettingsArgs.builder
      builder.softDeleteSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.SharedDiskReplicationItemPropertiesArgs.Builder)
    /**
     * @param currentScenario The current scenario.
     * @return builder
     */
    inline def currentScenario(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.CurrentScenarioDetailsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.SharedDiskReplicationItemPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.CurrentScenarioDetailsArgs.builder
      builder.currentScenario(args(argsBuilder).build)

    /**
     * @param healthErrors List of health errors.
     * @return builder
     */
    inline def healthErrors(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.HealthErrorArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.SharedDiskReplicationItemPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.HealthErrorArgs.builder
      builder.healthErrors(args.map(_(argsBuilder).build)*)

    /**
     * @param sharedDiskProviderSpecificDetails The Replication provider custom settings.
     * @return builder
     */
    inline def sharedDiskProviderSpecificDetails(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.A2ASharedDiskReplicationDetailsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.SharedDiskReplicationItemPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.A2ASharedDiskReplicationDetailsArgs.builder
      builder.sharedDiskProviderSpecificDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.SimpleRetentionPolicyArgs.Builder)
    /**
     * @param retentionDuration Retention duration of the protection policy.
     * @return builder
     */
    inline def retentionDuration(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.RetentionDurationArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.SimpleRetentionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.RetentionDurationArgs.builder
      builder.retentionDuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.SimpleSchedulePolicyArgs.Builder)
    /**
     * @param hourlySchedule Hourly Schedule of this Policy
     * @return builder
     */
    inline def hourlySchedule(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.HourlyScheduleArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.SimpleSchedulePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.HourlyScheduleArgs.builder
      builder.hourlySchedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.SimpleSchedulePolicyV2Args.Builder)
    /**
     * @param dailySchedule Daily schedule of this policy
     * @return builder
     */
    inline def dailySchedule(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DailyScheduleArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.SimpleSchedulePolicyV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DailyScheduleArgs.builder
      builder.dailySchedule(args(argsBuilder).build)

    /**
     * @param hourlySchedule hourly schedule of this policy
     * @return builder
     */
    inline def hourlySchedule(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.HourlyScheduleArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.SimpleSchedulePolicyV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.HourlyScheduleArgs.builder
      builder.hourlySchedule(args(argsBuilder).build)

    /**
     * @param weeklySchedule Weekly schedule of this policy
     * @return builder
     */
    inline def weeklySchedule(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.WeeklyScheduleArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.SimpleSchedulePolicyV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.WeeklyScheduleArgs.builder
      builder.weeklySchedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.SnapshotBackupAdditionalDetailsArgs.Builder)
    /**
     * @param userAssignedManagedIdentityDetails User assigned managed identity details
     * @return builder
     */
    inline def userAssignedManagedIdentityDetails(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.UserAssignedManagedIdentityDetailsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.SnapshotBackupAdditionalDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.UserAssignedManagedIdentityDetailsArgs.builder
      builder.userAssignedManagedIdentityDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.SubProtectionPolicyArgs.Builder)
    /**
     * @param snapshotBackupAdditionalDetails Snapshot Backup related fields for WorkloadType SaPHanaSystem
     * @return builder
     */
    inline def snapshotBackupAdditionalDetails(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.SnapshotBackupAdditionalDetailsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.SubProtectionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.SnapshotBackupAdditionalDetailsArgs.builder
      builder.snapshotBackupAdditionalDetails(args(argsBuilder).build)

    /**
     * @param tieringPolicy Tiering policy to automatically move RPs to another tier.
     * Key is Target Tier, defined in RecoveryPointTierType enum.
     * Tiering policy specifies the criteria to move RP to the target tier.
     * @return builder
     */
    inline def tieringPolicy(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.recoveryservices.inputs.TieringPolicyArgs.Builder, com.pulumi.azurenative.recoveryservices.inputs.TieringPolicyArgs]]):
        com.pulumi.azurenative.recoveryservices.inputs.SubProtectionPolicyArgs.Builder =
      builder.tieringPolicy(entries(MapEntries.empty(args => args(com.pulumi.azurenative.recoveryservices.inputs.TieringPolicyArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.UserAssignedManagedIdentityDetailsArgs.Builder)
    /**
     * @param userAssignedIdentityProperties User assigned managed identity properties
     * @return builder
     */
    inline def userAssignedIdentityProperties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.UserAssignedIdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.UserAssignedManagedIdentityDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.UserAssignedIdentityPropertiesArgs.builder
      builder.userAssignedIdentityProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.VMwareCbtEnableMigrationInputArgs.Builder)
    /**
     * @param disksToInclude The disks to include list.
     * @return builder
     */
    inline def disksToInclude(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.VMwareCbtDiskInputArgs.Builder]*):
        com.pulumi.azurenative.recoveryservices.inputs.VMwareCbtEnableMigrationInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.VMwareCbtDiskInputArgs.builder
      builder.disksToInclude(args.map(_(argsBuilder).build)*)

    /**
     * @param targetVmSecurityProfile The target VM security profile.
     * @return builder
     */
    inline def targetVmSecurityProfile(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.VMwareCbtSecurityProfilePropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.VMwareCbtEnableMigrationInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.VMwareCbtSecurityProfilePropertiesArgs.builder
      builder.targetVmSecurityProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesArgs.Builder)
    /**
     * @param encryption Customer Managed Key details of the resource.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesEncryptionArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesEncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param monitoringSettings Monitoring Settings of the vault
     * @return builder
     */
    inline def monitoringSettings(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.MonitoringSettingsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.MonitoringSettingsArgs.builder
      builder.monitoringSettings(args(argsBuilder).build)

    /**
     * @param redundancySettings The redundancy Settings of a Vault
     * @return builder
     */
    inline def redundancySettings(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesRedundancySettingsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesRedundancySettingsArgs.builder
      builder.redundancySettings(args(argsBuilder).build)

    /**
     * @param restoreSettings Restore Settings of the vault
     * @return builder
     */
    inline def restoreSettings(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.RestoreSettingsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.RestoreSettingsArgs.builder
      builder.restoreSettings(args(argsBuilder).build)

    /**
     * @param securitySettings Security Settings of the vault
     * @return builder
     */
    inline def securitySettings(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.SecuritySettingsArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.SecuritySettingsArgs.builder
      builder.securitySettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesEncryptionArgs.Builder)
    /**
     * @param kekIdentity The details of the identity used for CMK
     * @return builder
     */
    inline def kekIdentity(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.CmkKekIdentityArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.CmkKekIdentityArgs.builder
      builder.kekIdentity(args(argsBuilder).build)

    /**
     * @param keyVaultProperties The properties of the Key Vault which hosts CMK
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.CmkKeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.VaultPropertiesEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.CmkKeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.WeeklyRetentionScheduleArgs.Builder)
    /**
     * @param retentionDuration Retention duration of retention Policy.
     * @return builder
     */
    inline def retentionDuration(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.RetentionDurationArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.WeeklyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.RetentionDurationArgs.builder
      builder.retentionDuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.WorkloadInquiryDetailsArgs.Builder)
    /**
     * @param inquiryValidation Inquiry validation such as permissions and other backup validations.
     * @return builder
     */
    inline def inquiryValidation(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.InquiryValidationArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.WorkloadInquiryDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.InquiryValidationArgs.builder
      builder.inquiryValidation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recoveryservices.inputs.YearlyRetentionScheduleArgs.Builder)
    /**
     * @param retentionDuration Retention duration of retention Policy.
     * @return builder
     */
    inline def retentionDuration(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.RetentionDurationArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.YearlyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.RetentionDurationArgs.builder
      builder.retentionDuration(args(argsBuilder).build)

    /**
     * @param retentionScheduleDaily Daily retention format for yearly retention policy.
     * @return builder
     */
    inline def retentionScheduleDaily(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.DailyRetentionFormatArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.YearlyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.DailyRetentionFormatArgs.builder
      builder.retentionScheduleDaily(args(argsBuilder).build)

    /**
     * @param retentionScheduleWeekly Weekly retention format for yearly retention policy.
     * @return builder
     */
    inline def retentionScheduleWeekly(args: Endofunction[com.pulumi.azurenative.recoveryservices.inputs.WeeklyRetentionFormatArgs.Builder]):
        com.pulumi.azurenative.recoveryservices.inputs.YearlyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recoveryservices.inputs.WeeklyRetentionFormatArgs.builder
      builder.retentionScheduleWeekly(args(argsBuilder).build)
