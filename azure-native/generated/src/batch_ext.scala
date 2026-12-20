package org.ukiba.ko_pulumi
package azurenative

object batch_ext:
  extension (builder: com.pulumi.azurenative.batch.BatchAccountArgs.Builder)
    /**
     * @param autoStorage The properties related to the auto-storage account.
     * @return builder
     */
    inline def autoStorage(args: Endofunction[com.pulumi.azurenative.batch.inputs.AutoStorageBasePropertiesArgs.Builder]):
        com.pulumi.azurenative.batch.BatchAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.AutoStorageBasePropertiesArgs.builder
      builder.autoStorage(args(argsBuilder).build)

    /**
     * @param encryption Configures how customer data is encrypted inside the Batch account. By default, accounts are encrypted using a Microsoft managed key. For additional control, a customer-managed key can be used instead.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.batch.inputs.EncryptionPropertiesArgs.Builder]):
        com.pulumi.azurenative.batch.BatchAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.EncryptionPropertiesArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity The identity of the Batch account.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.batch.inputs.BatchAccountIdentityArgs.Builder]):
        com.pulumi.azurenative.batch.BatchAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.BatchAccountIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param keyVaultReference A reference to the Azure key vault associated with the Batch account.
     * @return builder
     */
    inline def keyVaultReference(args: Endofunction[com.pulumi.azurenative.batch.inputs.KeyVaultReferenceArgs.Builder]):
        com.pulumi.azurenative.batch.BatchAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.KeyVaultReferenceArgs.builder
      builder.keyVaultReference(args(argsBuilder).build)

    /**
     * @param networkProfile The network profile only takes effect when publicNetworkAccess is enabled.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.batch.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.batch.BatchAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.PoolArgs.Builder)
    /**
     * @param applicationPackages Changes to application package references affect all new compute nodes joining the pool, but do not affect compute nodes that are already in the pool until they are rebooted or reimaged. There is a maximum of 10 application package references on any given pool.
     * @return builder
     */
    inline def applicationPackages(args: Endofunction[com.pulumi.azurenative.batch.inputs.ApplicationPackageReferenceArgs.Builder]*):
        com.pulumi.azurenative.batch.PoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.batch.inputs.ApplicationPackageReferenceArgs.builder
      builder.applicationPackages(args.map(_(argsBuilder).build)*)

    /**
     * @param certificates For Windows compute nodes, the Batch service installs the certificates to the specified certificate store and location. For Linux compute nodes, the certificates are stored in a directory inside the task working directory and an environment variable AZ_BATCH_CERTIFICATES_DIR is supplied to the task to query for this location. For certificates with visibility of &#39;remoteUser&#39;, a &#39;certs&#39; directory is created in the user&#39;s home directory (e.g., /home/{user-name}/certs) and certificates are placed in that directory.
     * 
     * Warning: This property is deprecated and will be removed after February, 2024. Please use the [Azure KeyVault Extension](https://learn.microsoft.com/azure/batch/batch-certificate-migration-guide) instead.
     * @return builder
     */
    inline def certificates(args: Endofunction[com.pulumi.azurenative.batch.inputs.CertificateReferenceArgs.Builder]*):
        com.pulumi.azurenative.batch.PoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.batch.inputs.CertificateReferenceArgs.builder
      builder.certificates(args.map(_(argsBuilder).build)*)

    /**
     * @param deploymentConfiguration Deployment configuration properties.
     * @return builder
     */
    inline def deploymentConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.DeploymentConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.PoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.DeploymentConfigurationArgs.builder
      builder.deploymentConfiguration(args(argsBuilder).build)

    /**
     * @param identity The type of identity used for the Batch Pool.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.batch.inputs.BatchPoolIdentityArgs.Builder]):
        com.pulumi.azurenative.batch.PoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.BatchPoolIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param metadata The Batch service does not assign any meaning to metadata; it is solely for the use of user code.
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.batch.inputs.MetadataItemArgs.Builder]*):
        com.pulumi.azurenative.batch.PoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.batch.inputs.MetadataItemArgs.builder
      builder.metadata(args.map(_(argsBuilder).build)*)

    /**
     * @param mountConfiguration This supports Azure Files, NFS, CIFS/SMB, and Blobfuse.
     * @return builder
     */
    inline def mountConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.MountConfigurationArgs.Builder]*):
        com.pulumi.azurenative.batch.PoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.batch.inputs.MountConfigurationArgs.builder
      builder.mountConfiguration(args.map(_(argsBuilder).build)*)

    /**
     * @param networkConfiguration The network configuration for a pool.
     * @return builder
     */
    inline def networkConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.NetworkConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.PoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.NetworkConfigurationArgs.builder
      builder.networkConfiguration(args(argsBuilder).build)

    /**
     * @param scaleSettings Defines the desired size of the pool. This can either be &#39;fixedScale&#39; where the requested targetDedicatedNodes is specified, or &#39;autoScale&#39; which defines a formula which is periodically reevaluated. If this property is not specified, the pool will have a fixed scale with 0 targetDedicatedNodes.
     * @return builder
     */
    inline def scaleSettings(args: Endofunction[com.pulumi.azurenative.batch.inputs.ScaleSettingsArgs.Builder]):
        com.pulumi.azurenative.batch.PoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.ScaleSettingsArgs.builder
      builder.scaleSettings(args(argsBuilder).build)

    /**
     * @param startTask In an PATCH (update) operation, this property can be set to an empty object to remove the start task from the pool.
     * @return builder
     */
    inline def startTask(args: Endofunction[com.pulumi.azurenative.batch.inputs.StartTaskArgs.Builder]):
        com.pulumi.azurenative.batch.PoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.StartTaskArgs.builder
      builder.startTask(args(argsBuilder).build)

    /**
     * @param taskSchedulingPolicy If not specified, the default is spread.
     * @return builder
     */
    inline def taskSchedulingPolicy(args: Endofunction[com.pulumi.azurenative.batch.inputs.TaskSchedulingPolicyArgs.Builder]):
        com.pulumi.azurenative.batch.PoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.TaskSchedulingPolicyArgs.builder
      builder.taskSchedulingPolicy(args(argsBuilder).build)

    /**
     * @param upgradePolicy Describes an upgrade policy - automatic, manual, or rolling.
     * @return builder
     */
    inline def upgradePolicy(args: Endofunction[com.pulumi.azurenative.batch.inputs.UpgradePolicyArgs.Builder]):
        com.pulumi.azurenative.batch.PoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.UpgradePolicyArgs.builder
      builder.upgradePolicy(args(argsBuilder).build)

    /**
     * @param userAccounts The list of user accounts to be created on each node in the pool.
     * @return builder
     */
    inline def userAccounts(args: Endofunction[com.pulumi.azurenative.batch.inputs.UserAccountArgs.Builder]*):
        com.pulumi.azurenative.batch.PoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.batch.inputs.UserAccountArgs.builder
      builder.userAccounts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.batch.inputs.AutoStorageBasePropertiesArgs.Builder)
    /**
     * @param nodeIdentityReference The identity referenced here must be assigned to pools which have compute nodes that need access to auto-storage.
     * @return builder
     */
    inline def nodeIdentityReference(args: Endofunction[com.pulumi.azurenative.batch.inputs.ComputeNodeIdentityReferenceArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.AutoStorageBasePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.ComputeNodeIdentityReferenceArgs.builder
      builder.nodeIdentityReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.AzureBlobFileSystemConfigurationArgs.Builder)
    /**
     * @param identityReference This property is mutually exclusive with both accountKey and sasKey; exactly one must be specified.
     * @return builder
     */
    inline def identityReference(args: Endofunction[com.pulumi.azurenative.batch.inputs.ComputeNodeIdentityReferenceArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.AzureBlobFileSystemConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.ComputeNodeIdentityReferenceArgs.builder
      builder.identityReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.ContainerConfigurationArgs.Builder)
    /**
     * @param containerRegistries If any images must be downloaded from a private registry which requires credentials, then those credentials must be provided here.
     * @return builder
     */
    inline def containerRegistries(args: Endofunction[com.pulumi.azurenative.batch.inputs.ContainerRegistryArgs.Builder]*):
        com.pulumi.azurenative.batch.inputs.ContainerConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.batch.inputs.ContainerRegistryArgs.builder
      builder.containerRegistries(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.batch.inputs.ContainerRegistryArgs.Builder)
    /**
     * @param identityReference The reference to a user assigned identity associated with the Batch pool which a compute node will use.
     * @return builder
     */
    inline def identityReference(args: Endofunction[com.pulumi.azurenative.batch.inputs.ComputeNodeIdentityReferenceArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.ContainerRegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.ComputeNodeIdentityReferenceArgs.builder
      builder.identityReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.DeploymentConfigurationArgs.Builder)
    /**
     * @param virtualMachineConfiguration The configuration for compute nodes in a pool based on the Azure Virtual Machines infrastructure.
     * @return builder
     */
    inline def virtualMachineConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.VirtualMachineConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.DeploymentConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.VirtualMachineConfigurationArgs.builder
      builder.virtualMachineConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.EncryptionPropertiesArgs.Builder)
    /**
     * @param keyVaultProperties Additional details when using Microsoft.KeyVault
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.batch.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.EncryptionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.EndpointAccessProfileArgs.Builder)
    /**
     * @param ipRules Array of IP ranges to filter client IP address.
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.batch.inputs.IPRuleArgs.Builder]*):
        com.pulumi.azurenative.batch.inputs.EndpointAccessProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.batch.inputs.IPRuleArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.batch.inputs.InboundNatPoolArgs.Builder)
    /**
     * @param networkSecurityGroupRules The maximum number of rules that can be specified across all the endpoints on a Batch pool is 25. If no network security group rules are specified, a default rule will be created to allow inbound access to the specified backendPort. If the maximum number of network security group rules is exceeded the request fails with HTTP status code 400.
     * @return builder
     */
    inline def networkSecurityGroupRules(args: Endofunction[com.pulumi.azurenative.batch.inputs.NetworkSecurityGroupRuleArgs.Builder]*):
        com.pulumi.azurenative.batch.inputs.InboundNatPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.batch.inputs.NetworkSecurityGroupRuleArgs.builder
      builder.networkSecurityGroupRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.batch.inputs.ManagedDiskArgs.Builder)
    /**
     * @param securityProfile Specifies the security profile settings for the managed disk. **Note**: It can only be set for Confidential VMs and is required when using Confidential VMs.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.batch.inputs.VMDiskSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.ManagedDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.VMDiskSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.MountConfigurationArgs.Builder)
    /**
     * @param azureBlobFileSystemConfiguration This property is mutually exclusive with all other properties.
     * @return builder
     */
    inline def azureBlobFileSystemConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.AzureBlobFileSystemConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.MountConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.AzureBlobFileSystemConfigurationArgs.builder
      builder.azureBlobFileSystemConfiguration(args(argsBuilder).build)

    /**
     * @param azureFileShareConfiguration This property is mutually exclusive with all other properties.
     * @return builder
     */
    inline def azureFileShareConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.AzureFileShareConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.MountConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.AzureFileShareConfigurationArgs.builder
      builder.azureFileShareConfiguration(args(argsBuilder).build)

    /**
     * @param cifsMountConfiguration This property is mutually exclusive with all other properties.
     * @return builder
     */
    inline def cifsMountConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.CIFSMountConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.MountConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.CIFSMountConfigurationArgs.builder
      builder.cifsMountConfiguration(args(argsBuilder).build)

    /**
     * @param nfsMountConfiguration This property is mutually exclusive with all other properties.
     * @return builder
     */
    inline def nfsMountConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.NFSMountConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.MountConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.NFSMountConfigurationArgs.builder
      builder.nfsMountConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.NetworkConfigurationArgs.Builder)
    /**
     * @param endpointConfiguration The endpoint configuration for a pool.
     * @return builder
     */
    inline def endpointConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.PoolEndpointConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.NetworkConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.PoolEndpointConfigurationArgs.builder
      builder.endpointConfiguration(args(argsBuilder).build)

    /**
     * @param publicIPAddressConfiguration The public IP Address configuration of the networking configuration of a Pool.
     * @return builder
     */
    inline def publicIPAddressConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.PublicIPAddressConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.NetworkConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.PublicIPAddressConfigurationArgs.builder
      builder.publicIPAddressConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.NetworkProfileArgs.Builder)
    /**
     * @param accountAccess Network access profile for batchAccount endpoint (Batch account data plane API).
     * @return builder
     */
    inline def accountAccess(args: Endofunction[com.pulumi.azurenative.batch.inputs.EndpointAccessProfileArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.NetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.EndpointAccessProfileArgs.builder
      builder.accountAccess(args(argsBuilder).build)

    /**
     * @param nodeManagementAccess Network access profile for nodeManagement endpoint (Batch service managing compute nodes for Batch pools).
     * @return builder
     */
    inline def nodeManagementAccess(args: Endofunction[com.pulumi.azurenative.batch.inputs.EndpointAccessProfileArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.NetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.EndpointAccessProfileArgs.builder
      builder.nodeManagementAccess(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.OSDiskArgs.Builder)
    /**
     * @param ephemeralOSDiskSettings Specifies the ephemeral Disk Settings for the operating system disk used by the virtual machine.
     * @return builder
     */
    inline def ephemeralOSDiskSettings(args: Endofunction[com.pulumi.azurenative.batch.inputs.DiffDiskSettingsArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.OSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.DiffDiskSettingsArgs.builder
      builder.ephemeralOSDiskSettings(args(argsBuilder).build)

    /**
     * @param managedDisk The managed disk parameters.
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.batch.inputs.ManagedDiskArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.OSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.ManagedDiskArgs.builder
      builder.managedDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.PoolEndpointConfigurationArgs.Builder)
    /**
     * @param inboundNatPools The maximum number of inbound NAT pools per Batch pool is 5. If the maximum number of inbound NAT pools is exceeded the request fails with HTTP status code 400. This cannot be specified if the IPAddressProvisioningType is NoPublicIPAddresses.
     * @return builder
     */
    inline def inboundNatPools(args: Endofunction[com.pulumi.azurenative.batch.inputs.InboundNatPoolArgs.Builder]*):
        com.pulumi.azurenative.batch.inputs.PoolEndpointConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.batch.inputs.InboundNatPoolArgs.builder
      builder.inboundNatPools(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.batch.inputs.ResourceFileArgs.Builder)
    /**
     * @param identityReference The reference to a user assigned identity associated with the Batch pool which a compute node will use.
     * @return builder
     */
    inline def identityReference(args: Endofunction[com.pulumi.azurenative.batch.inputs.ComputeNodeIdentityReferenceArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.ResourceFileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.ComputeNodeIdentityReferenceArgs.builder
      builder.identityReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.ScaleSettingsArgs.Builder)
    /**
     * @param autoScale This property and fixedScale are mutually exclusive and one of the properties must be specified.
     * @return builder
     */
    inline def autoScale(args: Endofunction[com.pulumi.azurenative.batch.inputs.AutoScaleSettingsArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.ScaleSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.AutoScaleSettingsArgs.builder
      builder.autoScale(args(argsBuilder).build)

    /**
     * @param fixedScale This property and autoScale are mutually exclusive and one of the properties must be specified.
     * @return builder
     */
    inline def fixedScale(args: Endofunction[com.pulumi.azurenative.batch.inputs.FixedScaleSettingsArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.ScaleSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.FixedScaleSettingsArgs.builder
      builder.fixedScale(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.SecurityProfileArgs.Builder)
    /**
     * @param uefiSettings Specifies the security settings like secure boot and vTPM used while creating the virtual machine.
     * @return builder
     */
    inline def uefiSettings(args: Endofunction[com.pulumi.azurenative.batch.inputs.UefiSettingsArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.SecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.UefiSettingsArgs.builder
      builder.uefiSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.StartTaskArgs.Builder)
    /**
     * @param containerSettings When this is specified, all directories recursively below the AZ_BATCH_NODE_ROOT_DIR (the root of Azure Batch directories on the node) are mapped into the container, all task environment variables are mapped into the container, and the task command line is executed in the container.
     * @return builder
     */
    inline def containerSettings(args: Endofunction[com.pulumi.azurenative.batch.inputs.TaskContainerSettingsArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.StartTaskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.TaskContainerSettingsArgs.builder
      builder.containerSettings(args(argsBuilder).build)

    /**
     * @param environmentSettings A list of environment variable settings for the start task.
     * @return builder
     */
    inline def environmentSettings(args: Endofunction[com.pulumi.azurenative.batch.inputs.EnvironmentSettingArgs.Builder]*):
        com.pulumi.azurenative.batch.inputs.StartTaskArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.batch.inputs.EnvironmentSettingArgs.builder
      builder.environmentSettings(args.map(_(argsBuilder).build)*)

    /**
     * @param resourceFiles A list of files that the Batch service will download to the compute node before running the command line.
     * @return builder
     */
    inline def resourceFiles(args: Endofunction[com.pulumi.azurenative.batch.inputs.ResourceFileArgs.Builder]*):
        com.pulumi.azurenative.batch.inputs.StartTaskArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.batch.inputs.ResourceFileArgs.builder
      builder.resourceFiles(args.map(_(argsBuilder).build)*)

    /**
     * @param userIdentity If omitted, the task runs as a non-administrative user unique to the task.
     * @return builder
     */
    inline def userIdentity(args: Endofunction[com.pulumi.azurenative.batch.inputs.UserIdentityArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.StartTaskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.UserIdentityArgs.builder
      builder.userIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.TaskContainerSettingsArgs.Builder)
    /**
     * @param containerHostBatchBindMounts If this array is null or be not present, container task will mount entire temporary disk drive in windows (or AZ_BATCH_NODE_ROOT_DIR in Linux). It won&#39;t&#39; mount any data paths into container if this array is set as empty.
     * @return builder
     */
    inline def containerHostBatchBindMounts(args: Endofunction[com.pulumi.azurenative.batch.inputs.ContainerHostBatchBindMountEntryArgs.Builder]*):
        com.pulumi.azurenative.batch.inputs.TaskContainerSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.batch.inputs.ContainerHostBatchBindMountEntryArgs.builder
      builder.containerHostBatchBindMounts(args.map(_(argsBuilder).build)*)

    /**
     * @param registry This setting can be omitted if was already provided at pool creation.
     * @return builder
     */
    inline def registry(args: Endofunction[com.pulumi.azurenative.batch.inputs.ContainerRegistryArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.TaskContainerSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.ContainerRegistryArgs.builder
      builder.registry(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.UpgradePolicyArgs.Builder)
    /**
     * @param automaticOSUpgradePolicy The configuration parameters used for performing automatic OS upgrade.
     * @return builder
     */
    inline def automaticOSUpgradePolicy(args: Endofunction[com.pulumi.azurenative.batch.inputs.AutomaticOSUpgradePolicyArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.UpgradePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.AutomaticOSUpgradePolicyArgs.builder
      builder.automaticOSUpgradePolicy(args(argsBuilder).build)

    /**
     * @param rollingUpgradePolicy The configuration parameters used while performing a rolling upgrade.
     * @return builder
     */
    inline def rollingUpgradePolicy(args: Endofunction[com.pulumi.azurenative.batch.inputs.RollingUpgradePolicyArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.UpgradePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.RollingUpgradePolicyArgs.builder
      builder.rollingUpgradePolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.UserAccountArgs.Builder)
    /**
     * @param linuxUserConfiguration This property is ignored if specified on a Windows pool. If not specified, the user is created with the default options.
     * @return builder
     */
    inline def linuxUserConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.LinuxUserConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.UserAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.LinuxUserConfigurationArgs.builder
      builder.linuxUserConfiguration(args(argsBuilder).build)

    /**
     * @param windowsUserConfiguration This property can only be specified if the user is on a Windows pool. If not specified and on a Windows pool, the user is created with the default options.
     * @return builder
     */
    inline def windowsUserConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.WindowsUserConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.UserAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.WindowsUserConfigurationArgs.builder
      builder.windowsUserConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.UserIdentityArgs.Builder)
    /**
     * @param autoUser The userName and autoUser properties are mutually exclusive; you must specify one but not both.
     * @return builder
     */
    inline def autoUser(args: Endofunction[com.pulumi.azurenative.batch.inputs.AutoUserSpecificationArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.UserIdentityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.AutoUserSpecificationArgs.builder
      builder.autoUser(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.batch.inputs.VirtualMachineConfigurationArgs.Builder)
    /**
     * @param containerConfiguration If specified, setup is performed on each node in the pool to allow tasks to run in containers. All regular tasks and job manager tasks run on this pool must specify the containerSettings property, and all other tasks may specify it.
     * @return builder
     */
    inline def containerConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.ContainerConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.VirtualMachineConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.ContainerConfigurationArgs.builder
      builder.containerConfiguration(args(argsBuilder).build)

    /**
     * @param dataDisks This property must be specified if the compute nodes in the pool need to have empty data disks attached to them.
     * @return builder
     */
    inline def dataDisks(args: Endofunction[com.pulumi.azurenative.batch.inputs.DataDiskArgs.Builder]*):
        com.pulumi.azurenative.batch.inputs.VirtualMachineConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.batch.inputs.DataDiskArgs.builder
      builder.dataDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param diskEncryptionConfiguration If specified, encryption is performed on each node in the pool during node provisioning.
     * @return builder
     */
    inline def diskEncryptionConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.DiskEncryptionConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.VirtualMachineConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.DiskEncryptionConfigurationArgs.builder
      builder.diskEncryptionConfiguration(args(argsBuilder).build)

    /**
     * @param extensions If specified, the extensions mentioned in this configuration will be installed on each node.
     * @return builder
     */
    inline def extensions(args: Endofunction[com.pulumi.azurenative.batch.inputs.VMExtensionArgs.Builder]*):
        com.pulumi.azurenative.batch.inputs.VirtualMachineConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.batch.inputs.VMExtensionArgs.builder
      builder.extensions(args.map(_(argsBuilder).build)*)

    /**
     * @param imageReference A reference to an Azure Virtual Machines Marketplace image or the Azure Image resource of a custom Virtual Machine. To get the list of all imageReferences verified by Azure Batch, see the &#39;List supported node agent SKUs&#39; operation.
     * @return builder
     */
    inline def imageReference(args: Endofunction[com.pulumi.azurenative.batch.inputs.ImageReferenceArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.VirtualMachineConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.ImageReferenceArgs.builder
      builder.imageReference(args(argsBuilder).build)

    /**
     * @param nodePlacementConfiguration This configuration will specify rules on how nodes in the pool will be physically allocated.
     * @return builder
     */
    inline def nodePlacementConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.NodePlacementConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.VirtualMachineConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.NodePlacementConfigurationArgs.builder
      builder.nodePlacementConfiguration(args(argsBuilder).build)

    /**
     * @param osDisk Contains configuration for ephemeral OSDisk settings.
     * @return builder
     */
    inline def osDisk(args: Endofunction[com.pulumi.azurenative.batch.inputs.OSDiskArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.VirtualMachineConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.OSDiskArgs.builder
      builder.osDisk(args(argsBuilder).build)

    /**
     * @param securityProfile Specifies the security profile settings for the virtual machine or virtual machine scale set.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.batch.inputs.SecurityProfileArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.VirtualMachineConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.SecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param serviceArtifactReference The service artifact reference id in the form of /subscriptions/{subscriptionId}/resourceGroups/{resourceGroup}/providers/Microsoft.Compute/galleries/{galleryName}/serviceArtifacts/{serviceArtifactName}/vmArtifactsProfiles/{vmArtifactsProfilesName}
     * @return builder
     */
    inline def serviceArtifactReference(args: Endofunction[com.pulumi.azurenative.batch.inputs.ServiceArtifactReferenceArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.VirtualMachineConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.ServiceArtifactReferenceArgs.builder
      builder.serviceArtifactReference(args(argsBuilder).build)

    /**
     * @param windowsConfiguration This property must not be specified if the imageReference specifies a Linux OS image.
     * @return builder
     */
    inline def windowsConfiguration(args: Endofunction[com.pulumi.azurenative.batch.inputs.WindowsConfigurationArgs.Builder]):
        com.pulumi.azurenative.batch.inputs.VirtualMachineConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.WindowsConfigurationArgs.builder
      builder.windowsConfiguration(args(argsBuilder).build)
