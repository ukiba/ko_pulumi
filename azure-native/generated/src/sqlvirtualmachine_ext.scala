package org.ukiba.ko_pulumi
package azurenative

object sqlvirtualmachine_ext:
  extension (builder: com.pulumi.azurenative.sqlvirtualmachine.AvailabilityGroupListenerArgs.Builder)
    /**
     * @param availabilityGroupConfiguration Availability Group configuration.
     * @return builder
     */
    inline def availabilityGroupConfiguration(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.AgConfigurationArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.AvailabilityGroupListenerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.AgConfigurationArgs.builder
      builder.availabilityGroupConfiguration(args(argsBuilder).build)

    /**
     * @param loadBalancerConfigurations List of load balancer configurations for an availability group listener.
     * @return builder
     */
    inline def loadBalancerConfigurations(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.LoadBalancerConfigurationArgs.Builder]*):
        com.pulumi.azurenative.sqlvirtualmachine.AvailabilityGroupListenerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.LoadBalancerConfigurationArgs.builder
      builder.loadBalancerConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param multiSubnetIpConfigurations List of multi subnet IP configurations for an AG listener.
     * @return builder
     */
    inline def multiSubnetIpConfigurations(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.MultiSubnetIpConfigurationArgs.Builder]*):
        com.pulumi.azurenative.sqlvirtualmachine.AvailabilityGroupListenerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.MultiSubnetIpConfigurationArgs.builder
      builder.multiSubnetIpConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineArgs.Builder)
    /**
     * @param assessmentSettings SQL best practices Assessment Settings.
     * @return builder
     */
    inline def assessmentSettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.AssessmentSettingsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.AssessmentSettingsArgs.builder
      builder.assessmentSettings(args(argsBuilder).build)

    /**
     * @param autoBackupSettings Auto backup settings for SQL Server.
     * @return builder
     */
    inline def autoBackupSettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.AutoBackupSettingsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.AutoBackupSettingsArgs.builder
      builder.autoBackupSettings(args(argsBuilder).build)

    /**
     * @param autoPatchingSettings Auto patching settings for applying critical security updates to SQL virtual machine.
     * @return builder
     */
    inline def autoPatchingSettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.AutoPatchingSettingsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.AutoPatchingSettingsArgs.builder
      builder.autoPatchingSettings(args(argsBuilder).build)

    /**
     * @param identity DO NOT USE. This value will be deprecated. Azure Active Directory identity of the server.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.ResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.ResourceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param keyVaultCredentialSettings Key vault credential settings.
     * @return builder
     */
    inline def keyVaultCredentialSettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.KeyVaultCredentialSettingsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.KeyVaultCredentialSettingsArgs.builder
      builder.keyVaultCredentialSettings(args(argsBuilder).build)

    /**
     * @param serverConfigurationsManagementSettings SQL Server configuration management settings.
     * @return builder
     */
    inline def serverConfigurationsManagementSettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.ServerConfigurationsManagementSettingsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.ServerConfigurationsManagementSettingsArgs.builder
      builder.serverConfigurationsManagementSettings(args(argsBuilder).build)

    /**
     * @param storageConfigurationSettings Storage Configuration Settings.
     * @return builder
     */
    inline def storageConfigurationSettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.StorageConfigurationSettingsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.StorageConfigurationSettingsArgs.builder
      builder.storageConfigurationSettings(args(argsBuilder).build)

    /**
     * @param virtualMachineIdentitySettings Virtual Machine Identity details used for Sql IaaS extension configurations.
     * @return builder
     */
    inline def virtualMachineIdentitySettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.VirtualMachineIdentityArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.VirtualMachineIdentityArgs.builder
      builder.virtualMachineIdentitySettings(args(argsBuilder).build)

    /**
     * @param wsfcDomainCredentials Domain credentials for setting up Windows Server Failover Cluster for SQL availability group.
     * @return builder
     */
    inline def wsfcDomainCredentials(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.WsfcDomainCredentialsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.WsfcDomainCredentialsArgs.builder
      builder.wsfcDomainCredentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineGroupArgs.Builder)
    /**
     * @param wsfcDomainProfile Cluster Active Directory domain profile.
     * @return builder
     */
    inline def wsfcDomainProfile(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.WsfcDomainProfileArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.WsfcDomainProfileArgs.builder
      builder.wsfcDomainProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sqlvirtualmachine.inputs.AgConfigurationArgs.Builder)
    /**
     * @param replicas Replica configurations.
     * @return builder
     */
    inline def replicas(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.AgReplicaArgs.Builder]*):
        com.pulumi.azurenative.sqlvirtualmachine.inputs.AgConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.AgReplicaArgs.builder
      builder.replicas(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.sqlvirtualmachine.inputs.AssessmentSettingsArgs.Builder)
    /**
     * @param schedule Schedule for SQL best practices Assessment.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.ScheduleArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.inputs.AssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.ScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sqlvirtualmachine.inputs.LoadBalancerConfigurationArgs.Builder)
    /**
     * @param privateIpAddress Private IP address.
     * @return builder
     */
    inline def privateIpAddress(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.PrivateIPAddressArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.inputs.LoadBalancerConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.PrivateIPAddressArgs.builder
      builder.privateIpAddress(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sqlvirtualmachine.inputs.MultiSubnetIpConfigurationArgs.Builder)
    /**
     * @param privateIpAddress Private IP address.
     * @return builder
     */
    inline def privateIpAddress(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.PrivateIPAddressArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.inputs.MultiSubnetIpConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.PrivateIPAddressArgs.builder
      builder.privateIpAddress(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sqlvirtualmachine.inputs.ServerConfigurationsManagementSettingsArgs.Builder)
    /**
     * @param additionalFeaturesServerConfigurations Additional SQL feature settings.
     * @return builder
     */
    inline def additionalFeaturesServerConfigurations(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.AdditionalFeaturesServerConfigurationsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.inputs.ServerConfigurationsManagementSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.AdditionalFeaturesServerConfigurationsArgs.builder
      builder.additionalFeaturesServerConfigurations(args(argsBuilder).build)

    /**
     * @param azureAdAuthenticationSettings Azure AD authentication Settings.
     * @return builder
     */
    inline def azureAdAuthenticationSettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.AADAuthenticationSettingsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.inputs.ServerConfigurationsManagementSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.AADAuthenticationSettingsArgs.builder
      builder.azureAdAuthenticationSettings(args(argsBuilder).build)

    /**
     * @param sqlConnectivityUpdateSettings SQL connectivity type settings.
     * @return builder
     */
    inline def sqlConnectivityUpdateSettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.SqlConnectivityUpdateSettingsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.inputs.ServerConfigurationsManagementSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.SqlConnectivityUpdateSettingsArgs.builder
      builder.sqlConnectivityUpdateSettings(args(argsBuilder).build)

    /**
     * @param sqlInstanceSettings SQL Instance settings.
     * @return builder
     */
    inline def sqlInstanceSettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.SQLInstanceSettingsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.inputs.ServerConfigurationsManagementSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.SQLInstanceSettingsArgs.builder
      builder.sqlInstanceSettings(args(argsBuilder).build)

    /**
     * @param sqlStorageUpdateSettings SQL storage update settings.
     * @return builder
     */
    inline def sqlStorageUpdateSettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.SqlStorageUpdateSettingsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.inputs.ServerConfigurationsManagementSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.SqlStorageUpdateSettingsArgs.builder
      builder.sqlStorageUpdateSettings(args(argsBuilder).build)

    /**
     * @param sqlWorkloadTypeUpdateSettings SQL workload type settings.
     * @return builder
     */
    inline def sqlWorkloadTypeUpdateSettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.SqlWorkloadTypeUpdateSettingsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.inputs.ServerConfigurationsManagementSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.SqlWorkloadTypeUpdateSettingsArgs.builder
      builder.sqlWorkloadTypeUpdateSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sqlvirtualmachine.inputs.StorageConfigurationSettingsArgs.Builder)
    /**
     * @param sqlDataSettings SQL Server Data Storage Settings.
     * @return builder
     */
    inline def sqlDataSettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.SQLStorageSettingsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.inputs.StorageConfigurationSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.SQLStorageSettingsArgs.builder
      builder.sqlDataSettings(args(argsBuilder).build)

    /**
     * @param sqlLogSettings SQL Server Log Storage Settings.
     * @return builder
     */
    inline def sqlLogSettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.SQLStorageSettingsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.inputs.StorageConfigurationSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.SQLStorageSettingsArgs.builder
      builder.sqlLogSettings(args(argsBuilder).build)

    /**
     * @param sqlTempDbSettings SQL Server TempDb Storage Settings.
     * @return builder
     */
    inline def sqlTempDbSettings(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.SQLTempDbSettingsArgs.Builder]):
        com.pulumi.azurenative.sqlvirtualmachine.inputs.StorageConfigurationSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.SQLTempDbSettingsArgs.builder
      builder.sqlTempDbSettings(args(argsBuilder).build)
