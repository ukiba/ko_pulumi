package org.ukiba.ko_pulumi
package azurenative

object workloads_ext:
  extension (builder: com.pulumi.azurenative.workloads.AlertArgs.Builder)
    /**
     * @param alertRuleProperties Describes the properties of an alert.
     * @return builder
     */
    inline def alertRuleProperties(args: Endofunction[com.pulumi.azurenative.workloads.inputs.AlertRulePropertiesArgs.Builder]):
        com.pulumi.azurenative.workloads.AlertArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.AlertRulePropertiesArgs.builder
      builder.alertRuleProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.ConnectorArgs.Builder)
    /**
     * @param identity Managed service identity (user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.workloads.inputs.UserAssignedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.workloads.ConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.UserAssignedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param managedResourceGroupConfiguration Managed resource group configuration
     * @return builder
     */
    inline def managedResourceGroupConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.ManagedRGConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.ConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.ManagedRGConfigurationArgs.builder
      builder.managedResourceGroupConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.MonitorArgs.Builder)
    /**
     * @param appServicePlanConfiguration App service plan configuration
     * @return builder
     */
    inline def appServicePlanConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.AppServicePlanConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.MonitorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.AppServicePlanConfigurationArgs.builder
      builder.appServicePlanConfiguration(args(argsBuilder).build)

    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.workloads.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.workloads.MonitorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param managedResourceGroupConfiguration Managed resource group configuration
     * @return builder
     */
    inline def managedResourceGroupConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.ManagedResourceGroupConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.MonitorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.ManagedResourceGroupConfigurationArgs.builder
      builder.managedResourceGroupConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.SapDiscoverySiteArgs.Builder)
    /**
     * @param extendedLocation The extended location definition.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.workloads.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.workloads.SapDiscoverySiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.SapLandscapeMonitorArgs.Builder)
    /**
     * @param grouping Gets or sets the SID groupings by landscape and Environment.
     * @return builder
     */
    inline def grouping(args: Endofunction[com.pulumi.azurenative.workloads.inputs.SapLandscapeMonitorPropertiesGroupingArgs.Builder]):
        com.pulumi.azurenative.workloads.SapLandscapeMonitorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.SapLandscapeMonitorPropertiesGroupingArgs.builder
      builder.grouping(args(argsBuilder).build)

    /**
     * @param topMetricsThresholds Gets or sets the list Top Metric Thresholds for SAP Landscape Monitor Dashboard
     * @return builder
     */
    inline def topMetricsThresholds(args: Endofunction[com.pulumi.azurenative.workloads.inputs.SapLandscapeMonitorMetricThresholdsArgs.Builder]*):
        com.pulumi.azurenative.workloads.SapLandscapeMonitorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.workloads.inputs.SapLandscapeMonitorMetricThresholdsArgs.builder
      builder.topMetricsThresholds(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.workloads.SapVirtualInstanceArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.workloads.inputs.SAPVirtualInstanceIdentityArgs.Builder]):
        com.pulumi.azurenative.workloads.SapVirtualInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.SAPVirtualInstanceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param managedResourceGroupConfiguration Managed resource group configuration
     * @return builder
     */
    inline def managedResourceGroupConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.ManagedRGConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.SapVirtualInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.ManagedRGConfigurationArgs.builder
      builder.managedResourceGroupConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.AlertRulePropertiesArgs.Builder)
    /**
     * @param alertQueryParameters The alert query parameters.
     * @return builder
     */
    inline def alertQueryParameters(args: Endofunction[com.pulumi.azurenative.workloads.inputs.AlertQueryParameterArgs.Builder]*):
        com.pulumi.azurenative.workloads.inputs.AlertRulePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.workloads.inputs.AlertQueryParameterArgs.builder
      builder.alertQueryParameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.workloads.inputs.ApplicationServerConfigurationArgs.Builder)
    /**
     * @param virtualMachineConfiguration Gets or sets the virtual machine configuration.
     * @return builder
     */
    inline def virtualMachineConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.VirtualMachineConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.ApplicationServerConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.VirtualMachineConfigurationArgs.builder
      builder.virtualMachineConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.ApplicationServerFullResourceNamesArgs.Builder)
    /**
     * @param virtualMachines The list of virtual machine naming details.
     * @return builder
     */
    inline def virtualMachines(args: Endofunction[com.pulumi.azurenative.workloads.inputs.VirtualMachineResourceNamesArgs.Builder]*):
        com.pulumi.azurenative.workloads.inputs.ApplicationServerFullResourceNamesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.workloads.inputs.VirtualMachineResourceNamesArgs.builder
      builder.virtualMachines(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.workloads.inputs.CentralServerConfigurationArgs.Builder)
    /**
     * @param virtualMachineConfiguration Gets or sets the virtual machine configuration.
     * @return builder
     */
    inline def virtualMachineConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.VirtualMachineConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.CentralServerConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.VirtualMachineConfigurationArgs.builder
      builder.virtualMachineConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.CentralServerFullResourceNamesArgs.Builder)
    /**
     * @param loadBalancer The resource names object for load balancer and related resources.
     * @return builder
     */
    inline def loadBalancer(args: Endofunction[com.pulumi.azurenative.workloads.inputs.LoadBalancerResourceNamesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.CentralServerFullResourceNamesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.LoadBalancerResourceNamesArgs.builder
      builder.loadBalancer(args(argsBuilder).build)

    /**
     * @param virtualMachines The list of names for all ASCS virtual machines to be deployed. The number of entries in this list should be equal to the number VMs to be created for ASCS layer. At maximum, there can be two virtual machines at this layer: ASCS and ERS.
     * @return builder
     */
    inline def virtualMachines(args: Endofunction[com.pulumi.azurenative.workloads.inputs.VirtualMachineResourceNamesArgs.Builder]*):
        com.pulumi.azurenative.workloads.inputs.CentralServerFullResourceNamesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.workloads.inputs.VirtualMachineResourceNamesArgs.builder
      builder.virtualMachines(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.workloads.inputs.DBBackupPolicyPropertiesArgs.Builder)
    /**
     * @param settings Common settings for the backup management
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.workloads.inputs.SettingsArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.DBBackupPolicyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.SettingsArgs.builder
      builder.settings(args(argsBuilder).build)

    /**
     * @param subProtectionPolicy List of sub-protection policies which includes schedule and retention
     * @return builder
     */
    inline def subProtectionPolicy(args: Endofunction[com.pulumi.azurenative.workloads.inputs.SubProtectionPolicyArgs.Builder]*):
        com.pulumi.azurenative.workloads.inputs.DBBackupPolicyPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.workloads.inputs.SubProtectionPolicyArgs.builder
      builder.subProtectionPolicy(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.workloads.inputs.DailyRetentionFormatArgs.Builder)
    /**
     * @param daysOfTheMonth List of days of the month.
     * @return builder
     */
    inline def daysOfTheMonth(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DayArgs.Builder]*):
        com.pulumi.azurenative.workloads.inputs.DailyRetentionFormatArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.workloads.inputs.DayArgs.builder
      builder.daysOfTheMonth(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.workloads.inputs.DailyRetentionScheduleArgs.Builder)
    /**
     * @param retentionDuration Retention duration of retention Policy.
     * @return builder
     */
    inline def retentionDuration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.RetentionDurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.DailyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.RetentionDurationArgs.builder
      builder.retentionDuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.DatabaseConfigurationArgs.Builder)
    /**
     * @param diskConfiguration Gets or sets the disk configuration.
     * @return builder
     */
    inline def diskConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DiskConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.DatabaseConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.DiskConfigurationArgs.builder
      builder.diskConfiguration(args(argsBuilder).build)

    /**
     * @param virtualMachineConfiguration Gets or sets the virtual machine configuration.
     * @return builder
     */
    inline def virtualMachineConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.VirtualMachineConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.DatabaseConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.VirtualMachineConfigurationArgs.builder
      builder.virtualMachineConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.DatabaseServerFullResourceNamesArgs.Builder)
    /**
     * @param loadBalancer The resource names object for load balancer and related resources.
     * @return builder
     */
    inline def loadBalancer(args: Endofunction[com.pulumi.azurenative.workloads.inputs.LoadBalancerResourceNamesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.DatabaseServerFullResourceNamesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.LoadBalancerResourceNamesArgs.builder
      builder.loadBalancer(args(argsBuilder).build)

    /**
     * @param virtualMachines The list of virtual machine naming details.
     * @return builder
     */
    inline def virtualMachines(args: Endofunction[com.pulumi.azurenative.workloads.inputs.VirtualMachineResourceNamesArgs.Builder]*):
        com.pulumi.azurenative.workloads.inputs.DatabaseServerFullResourceNamesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.workloads.inputs.VirtualMachineResourceNamesArgs.builder
      builder.virtualMachines(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.workloads.inputs.DeploymentWithOSConfigurationArgs.Builder)
    /**
     * @param osSapConfiguration The OS and SAP configuration.
     * @return builder
     */
    inline def osSapConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.OsSapConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.DeploymentWithOSConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.OsSapConfigurationArgs.builder
      builder.osSapConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.DiskConfigurationArgs.Builder)
    /**
     * @param diskVolumeConfigurations The disk configuration for the db volume. For HANA, Required volumes are: [&#39;hana/data&#39;, &#39;hana/log&#39;, hana/shared&#39;, &#39;usr/sap&#39;, &#39;os&#39;], Optional volume : [&#39;backup&#39;].
     * @return builder
     */
    inline def diskVolumeConfigurations(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.workloads.inputs.DiskVolumeConfigurationArgs.Builder, com.pulumi.azurenative.workloads.inputs.DiskVolumeConfigurationArgs]]):
        com.pulumi.azurenative.workloads.inputs.DiskConfigurationArgs.Builder =
      builder.diskVolumeConfigurations(entries(MapEntries.empty(args => args(com.pulumi.azurenative.workloads.inputs.DiskVolumeConfigurationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.workloads.inputs.DiskVolumeConfigurationArgs.Builder)
    /**
     * @param sku The disk SKU details.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DiskSkuArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.DiskVolumeConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.DiskSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.HanaBackupDataArgs.Builder)
    /**
     * @param backupPolicy Defines the policy properties for database backup.
     * @return builder
     */
    inline def backupPolicy(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DBBackupPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.HanaBackupDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.DBBackupPolicyPropertiesArgs.builder
      builder.backupPolicy(args(argsBuilder).build)

    /**
     * @param dbInstanceSnapshotBackupPolicy Defines the policy properties for database backup.
     * @return builder
     */
    inline def dbInstanceSnapshotBackupPolicy(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DBBackupPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.HanaBackupDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.DBBackupPolicyPropertiesArgs.builder
      builder.dbInstanceSnapshotBackupPolicy(args(argsBuilder).build)

    /**
     * @param sslConfiguration Path of the SSL key store.
     * @return builder
     */
    inline def sslConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.SSLConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.HanaBackupDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.SSLConfigurationArgs.builder
      builder.sslConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.LinuxConfigurationArgs.Builder)
    /**
     * @param ssh Specifies the ssh key configuration for a Linux OS. (This property is deprecated, please use &#39;sshKeyPair&#39; instead)
     * @return builder
     */
    inline def ssh(args: Endofunction[com.pulumi.azurenative.workloads.inputs.SshConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.LinuxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.SshConfigurationArgs.builder
      builder.ssh(args(argsBuilder).build)

    /**
     * @param sshKeyPair The SSH Key-pair used to authenticate with the VM&#39;s.
     * @return builder
     */
    inline def sshKeyPair(args: Endofunction[com.pulumi.azurenative.workloads.inputs.SshKeyPairArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.LinuxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.SshKeyPairArgs.builder
      builder.sshKeyPair(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.LongTermRetentionPolicyArgs.Builder)
    /**
     * @param dailySchedule Daily retention schedule of the protection policy.
     * @return builder
     */
    inline def dailySchedule(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DailyRetentionScheduleArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.LongTermRetentionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.DailyRetentionScheduleArgs.builder
      builder.dailySchedule(args(argsBuilder).build)

    /**
     * @param monthlySchedule Monthly retention schedule of the protection policy.
     * @return builder
     */
    inline def monthlySchedule(args: Endofunction[com.pulumi.azurenative.workloads.inputs.MonthlyRetentionScheduleArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.LongTermRetentionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.MonthlyRetentionScheduleArgs.builder
      builder.monthlySchedule(args(argsBuilder).build)

    /**
     * @param weeklySchedule Weekly retention schedule of the protection policy.
     * @return builder
     */
    inline def weeklySchedule(args: Endofunction[com.pulumi.azurenative.workloads.inputs.WeeklyRetentionScheduleArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.LongTermRetentionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.WeeklyRetentionScheduleArgs.builder
      builder.weeklySchedule(args(argsBuilder).build)

    /**
     * @param yearlySchedule Yearly retention schedule of the protection policy.
     * @return builder
     */
    inline def yearlySchedule(args: Endofunction[com.pulumi.azurenative.workloads.inputs.YearlyRetentionScheduleArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.LongTermRetentionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.YearlyRetentionScheduleArgs.builder
      builder.yearlySchedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.MonthlyRetentionScheduleArgs.Builder)
    /**
     * @param retentionDuration Retention duration of retention Policy.
     * @return builder
     */
    inline def retentionDuration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.RetentionDurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.MonthlyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.RetentionDurationArgs.builder
      builder.retentionDuration(args(argsBuilder).build)

    /**
     * @param retentionScheduleDaily Daily retention format for monthly retention policy.
     * @return builder
     */
    inline def retentionScheduleDaily(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DailyRetentionFormatArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.MonthlyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.DailyRetentionFormatArgs.builder
      builder.retentionScheduleDaily(args(argsBuilder).build)

    /**
     * @param retentionScheduleWeekly Weekly retention format for monthly retention policy.
     * @return builder
     */
    inline def retentionScheduleWeekly(args: Endofunction[com.pulumi.azurenative.workloads.inputs.WeeklyRetentionFormatArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.MonthlyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.WeeklyRetentionFormatArgs.builder
      builder.retentionScheduleWeekly(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.OsSapConfigurationArgs.Builder)
    /**
     * @param deployerVmPackages The url and storage account ID where deployer VM packages are uploaded
     * @return builder
     */
    inline def deployerVmPackages(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DeployerVmPackagesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.OsSapConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.DeployerVmPackagesArgs.builder
      builder.deployerVmPackages(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.SAPInstallWithoutOSConfigSoftwareConfigurationArgs.Builder)
    /**
     * @param highAvailabilitySoftwareConfiguration Gets or sets the HA software configuration.
     * @return builder
     */
    inline def highAvailabilitySoftwareConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.HighAvailabilitySoftwareConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.SAPInstallWithoutOSConfigSoftwareConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.HighAvailabilitySoftwareConfigurationArgs.builder
      builder.highAvailabilitySoftwareConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.SapLandscapeMonitorPropertiesGroupingArgs.Builder)
    /**
     * @param landscape Gets or sets the list of landscape to SID mappings.
     * @return builder
     */
    inline def landscape(args: Endofunction[com.pulumi.azurenative.workloads.inputs.SapLandscapeMonitorSidMappingArgs.Builder]*):
        com.pulumi.azurenative.workloads.inputs.SapLandscapeMonitorPropertiesGroupingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.workloads.inputs.SapLandscapeMonitorSidMappingArgs.builder
      builder.landscape(args.map(_(argsBuilder).build)*)

    /**
     * @param sapApplication Gets or sets the list of Sap Applications to SID mappings.
     * @return builder
     */
    inline def sapApplication(args: Endofunction[com.pulumi.azurenative.workloads.inputs.SapLandscapeMonitorSidMappingArgs.Builder]*):
        com.pulumi.azurenative.workloads.inputs.SapLandscapeMonitorPropertiesGroupingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.workloads.inputs.SapLandscapeMonitorSidMappingArgs.builder
      builder.sapApplication(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.workloads.inputs.ServiceInitiatedSoftwareConfigurationArgs.Builder)
    /**
     * @param highAvailabilitySoftwareConfiguration Gets or sets the HA software configuration.
     * @return builder
     */
    inline def highAvailabilitySoftwareConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.HighAvailabilitySoftwareConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.ServiceInitiatedSoftwareConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.HighAvailabilitySoftwareConfigurationArgs.builder
      builder.highAvailabilitySoftwareConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.SimpleRetentionPolicyArgs.Builder)
    /**
     * @param retentionDuration Retention duration of the protection policy.
     * @return builder
     */
    inline def retentionDuration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.RetentionDurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.SimpleRetentionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.RetentionDurationArgs.builder
      builder.retentionDuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.SimpleSchedulePolicyArgs.Builder)
    /**
     * @param hourlySchedule Hourly Schedule of this Policy
     * @return builder
     */
    inline def hourlySchedule(args: Endofunction[com.pulumi.azurenative.workloads.inputs.HourlyScheduleArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.SimpleSchedulePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.HourlyScheduleArgs.builder
      builder.hourlySchedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.SimpleSchedulePolicyV2Args.Builder)
    /**
     * @param dailySchedule Daily schedule of this policy
     * @return builder
     */
    inline def dailySchedule(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DailyScheduleArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.SimpleSchedulePolicyV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.DailyScheduleArgs.builder
      builder.dailySchedule(args(argsBuilder).build)

    /**
     * @param hourlySchedule hourly schedule of this policy
     * @return builder
     */
    inline def hourlySchedule(args: Endofunction[com.pulumi.azurenative.workloads.inputs.HourlyScheduleArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.SimpleSchedulePolicyV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.HourlyScheduleArgs.builder
      builder.hourlySchedule(args(argsBuilder).build)

    /**
     * @param weeklySchedule Weekly schedule of this policy
     * @return builder
     */
    inline def weeklySchedule(args: Endofunction[com.pulumi.azurenative.workloads.inputs.WeeklyScheduleArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.SimpleSchedulePolicyV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.WeeklyScheduleArgs.builder
      builder.weeklySchedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.SingleServerConfigurationArgs.Builder)
    /**
     * @param customResourceNames The set of custom names to be used for underlying azure resources that are part of the SAP system.
     * @return builder
     */
    inline def customResourceNames(args: Endofunction[com.pulumi.azurenative.workloads.inputs.SingleServerFullResourceNamesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.SingleServerConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.SingleServerFullResourceNamesArgs.builder
      builder.customResourceNames(args(argsBuilder).build)

    /**
     * @param dbDiskConfiguration Gets or sets the disk configuration.
     * @return builder
     */
    inline def dbDiskConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DiskConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.SingleServerConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.DiskConfigurationArgs.builder
      builder.dbDiskConfiguration(args(argsBuilder).build)

    /**
     * @param networkConfiguration Network configuration for the server
     * @return builder
     */
    inline def networkConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.NetworkConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.SingleServerConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.NetworkConfigurationArgs.builder
      builder.networkConfiguration(args(argsBuilder).build)

    /**
     * @param virtualMachineConfiguration Gets or sets the virtual machine configuration.
     * @return builder
     */
    inline def virtualMachineConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.VirtualMachineConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.SingleServerConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.VirtualMachineConfigurationArgs.builder
      builder.virtualMachineConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.SingleServerFullResourceNamesArgs.Builder)
    /**
     * @param virtualMachine The resource names object for virtual machine and related resources.
     * @return builder
     */
    inline def virtualMachine(args: Endofunction[com.pulumi.azurenative.workloads.inputs.VirtualMachineResourceNamesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.SingleServerFullResourceNamesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.VirtualMachineResourceNamesArgs.builder
      builder.virtualMachine(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.SnapshotBackupAdditionalDetailsArgs.Builder)
    /**
     * @param userAssignedManagedIdentityDetails User Assigned managed identity details used for snapshot policy.
     * @return builder
     */
    inline def userAssignedManagedIdentityDetails(args: Endofunction[com.pulumi.azurenative.workloads.inputs.UserAssignedManagedIdentityDetailsArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.SnapshotBackupAdditionalDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.UserAssignedManagedIdentityDetailsArgs.builder
      builder.userAssignedManagedIdentityDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.SqlBackupDataArgs.Builder)
    /**
     * @param backupPolicy Defines the policy properties for database backup.
     * @return builder
     */
    inline def backupPolicy(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DBBackupPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.SqlBackupDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.DBBackupPolicyPropertiesArgs.builder
      builder.backupPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.SshConfigurationArgs.Builder)
    /**
     * @param publicKeys The list of SSH public keys used to authenticate with linux based VMs.
     * @return builder
     */
    inline def publicKeys(args: Endofunction[com.pulumi.azurenative.workloads.inputs.SshPublicKeyArgs.Builder]*):
        com.pulumi.azurenative.workloads.inputs.SshConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.workloads.inputs.SshPublicKeyArgs.builder
      builder.publicKeys(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.workloads.inputs.SubProtectionPolicyArgs.Builder)
    /**
     * @param snapshotBackupAdditionalDetails Hana DB instance snapshot backup additional details.
     * @return builder
     */
    inline def snapshotBackupAdditionalDetails(args: Endofunction[com.pulumi.azurenative.workloads.inputs.SnapshotBackupAdditionalDetailsArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.SubProtectionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.SnapshotBackupAdditionalDetailsArgs.builder
      builder.snapshotBackupAdditionalDetails(args(argsBuilder).build)

    /**
     * @param tieringPolicy Tiering policy to automatically move RPs to another tier.
     * Key is Target Tier, defined in RecoveryPointTierType enum.
     * Tiering policy specifies the criteria to move RP to the target tier.
     * @return builder
     */
    inline def tieringPolicy(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.workloads.inputs.TieringPolicyArgs.Builder, com.pulumi.azurenative.workloads.inputs.TieringPolicyArgs]]):
        com.pulumi.azurenative.workloads.inputs.SubProtectionPolicyArgs.Builder =
      builder.tieringPolicy(entries(MapEntries.empty(args => args(com.pulumi.azurenative.workloads.inputs.TieringPolicyArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.workloads.inputs.ThreeTierConfigurationArgs.Builder)
    /**
     * @param applicationServer The application server configuration.
     * @return builder
     */
    inline def applicationServer(args: Endofunction[com.pulumi.azurenative.workloads.inputs.ApplicationServerConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.ThreeTierConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.ApplicationServerConfigurationArgs.builder
      builder.applicationServer(args(argsBuilder).build)

    /**
     * @param centralServer The central server configuration.
     * @return builder
     */
    inline def centralServer(args: Endofunction[com.pulumi.azurenative.workloads.inputs.CentralServerConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.ThreeTierConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.CentralServerConfigurationArgs.builder
      builder.centralServer(args(argsBuilder).build)

    /**
     * @param customResourceNames The set of custom names to be used for underlying azure resources that are part of the SAP system.
     * @return builder
     */
    inline def customResourceNames(args: Endofunction[com.pulumi.azurenative.workloads.inputs.ThreeTierFullResourceNamesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.ThreeTierConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.ThreeTierFullResourceNamesArgs.builder
      builder.customResourceNames(args(argsBuilder).build)

    /**
     * @param databaseServer The database configuration.
     * @return builder
     */
    inline def databaseServer(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DatabaseConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.ThreeTierConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.DatabaseConfigurationArgs.builder
      builder.databaseServer(args(argsBuilder).build)

    /**
     * @param highAvailabilityConfig The high availability configuration.
     * @return builder
     */
    inline def highAvailabilityConfig(args: Endofunction[com.pulumi.azurenative.workloads.inputs.HighAvailabilityConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.ThreeTierConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.HighAvailabilityConfigurationArgs.builder
      builder.highAvailabilityConfig(args(argsBuilder).build)

    /**
     * @param networkConfiguration Network configuration common to all servers
     * @return builder
     */
    inline def networkConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.NetworkConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.ThreeTierConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.NetworkConfigurationArgs.builder
      builder.networkConfiguration(args(argsBuilder).build)

    /**
     * @param storageConfiguration The storage configuration.
     * @return builder
     */
    inline def storageConfiguration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.StorageConfigurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.ThreeTierConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.StorageConfigurationArgs.builder
      builder.storageConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.ThreeTierFullResourceNamesArgs.Builder)
    /**
     * @param applicationServer The full resource names object for application layer resources. The number of entries in this list should be equal to the number VMs to be created for application layer.
     * @return builder
     */
    inline def applicationServer(args: Endofunction[com.pulumi.azurenative.workloads.inputs.ApplicationServerFullResourceNamesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.ThreeTierFullResourceNamesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.ApplicationServerFullResourceNamesArgs.builder
      builder.applicationServer(args(argsBuilder).build)

    /**
     * @param centralServer The full resource names object for central server layer resources.
     * @return builder
     */
    inline def centralServer(args: Endofunction[com.pulumi.azurenative.workloads.inputs.CentralServerFullResourceNamesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.ThreeTierFullResourceNamesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.CentralServerFullResourceNamesArgs.builder
      builder.centralServer(args(argsBuilder).build)

    /**
     * @param databaseServer The full resource names object for database layer resources. The number of entries in this list should be equal to the number VMs to be created for database layer.
     * @return builder
     */
    inline def databaseServer(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DatabaseServerFullResourceNamesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.ThreeTierFullResourceNamesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.DatabaseServerFullResourceNamesArgs.builder
      builder.databaseServer(args(argsBuilder).build)

    /**
     * @param sharedStorage The resource names object for shared storage.
     * @return builder
     */
    inline def sharedStorage(args: Endofunction[com.pulumi.azurenative.workloads.inputs.SharedStorageResourceNamesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.ThreeTierFullResourceNamesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.SharedStorageResourceNamesArgs.builder
      builder.sharedStorage(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.UserAssignedManagedIdentityDetailsArgs.Builder)
    /**
     * @param userAssignedIdentityProperties User assigned managed identity properties.
     * @return builder
     */
    inline def userAssignedIdentityProperties(args: Endofunction[com.pulumi.azurenative.workloads.inputs.UserAssignedIdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.UserAssignedManagedIdentityDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.UserAssignedIdentityPropertiesArgs.builder
      builder.userAssignedIdentityProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.VMBackupDataArgs.Builder)
    /**
     * @param backupPolicy Defines the policy properties for virtual machine backup.
     * @return builder
     */
    inline def backupPolicy(args: Endofunction[com.pulumi.azurenative.workloads.inputs.VMBackupPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.VMBackupDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.VMBackupPolicyPropertiesArgs.builder
      builder.backupPolicy(args(argsBuilder).build)

    /**
     * @param diskExclusionProperties Defines the disk exclusion properties for virtual machine backup.
     * @return builder
     */
    inline def diskExclusionProperties(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DiskExclusionPropertiesArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.VMBackupDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.DiskExclusionPropertiesArgs.builder
      builder.diskExclusionProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.VMBackupPolicyPropertiesArgs.Builder)
    /**
     * @param instantRPDetails Instant recovery point additional details.
     * @return builder
     */
    inline def instantRPDetails(args: Endofunction[com.pulumi.azurenative.workloads.inputs.InstantRPAdditionalDetailsArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.VMBackupPolicyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.InstantRPAdditionalDetailsArgs.builder
      builder.instantRPDetails(args(argsBuilder).build)

    /**
     * @param tieringPolicy Tiering policy to automatically move RPs to another tier
     * Key is Target Tier, defined in RecoveryPointTierType enum.
     * Tiering policy specifies the criteria to move RP to the target tier.
     * @return builder
     */
    inline def tieringPolicy(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.workloads.inputs.TieringPolicyArgs.Builder, com.pulumi.azurenative.workloads.inputs.TieringPolicyArgs]]):
        com.pulumi.azurenative.workloads.inputs.VMBackupPolicyPropertiesArgs.Builder =
      builder.tieringPolicy(entries(MapEntries.empty(args => args(com.pulumi.azurenative.workloads.inputs.TieringPolicyArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.workloads.inputs.VirtualMachineConfigurationArgs.Builder)
    /**
     * @param imageReference The image reference.
     * @return builder
     */
    inline def imageReference(args: Endofunction[com.pulumi.azurenative.workloads.inputs.ImageReferenceArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.VirtualMachineConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.ImageReferenceArgs.builder
      builder.imageReference(args(argsBuilder).build)

    /**
     * @param osProfile The OS profile.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.workloads.inputs.OSProfileArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.VirtualMachineConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.OSProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.VirtualMachineResourceNamesArgs.Builder)
    /**
     * @param networkInterfaces The list of network interface name objects for the selected virtual machine. Currently, only one network interface is supported per virtual machine.
     * @return builder
     */
    inline def networkInterfaces(args: Endofunction[com.pulumi.azurenative.workloads.inputs.NetworkInterfaceResourceNamesArgs.Builder]*):
        com.pulumi.azurenative.workloads.inputs.VirtualMachineResourceNamesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.workloads.inputs.NetworkInterfaceResourceNamesArgs.builder
      builder.networkInterfaces(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.workloads.inputs.WeeklyRetentionScheduleArgs.Builder)
    /**
     * @param retentionDuration Retention duration of retention Policy.
     * @return builder
     */
    inline def retentionDuration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.RetentionDurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.WeeklyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.RetentionDurationArgs.builder
      builder.retentionDuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.workloads.inputs.YearlyRetentionScheduleArgs.Builder)
    /**
     * @param retentionDuration Retention duration of retention Policy.
     * @return builder
     */
    inline def retentionDuration(args: Endofunction[com.pulumi.azurenative.workloads.inputs.RetentionDurationArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.YearlyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.RetentionDurationArgs.builder
      builder.retentionDuration(args(argsBuilder).build)

    /**
     * @param retentionScheduleDaily Daily retention format for yearly retention policy.
     * @return builder
     */
    inline def retentionScheduleDaily(args: Endofunction[com.pulumi.azurenative.workloads.inputs.DailyRetentionFormatArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.YearlyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.DailyRetentionFormatArgs.builder
      builder.retentionScheduleDaily(args(argsBuilder).build)

    /**
     * @param retentionScheduleWeekly Weekly retention format for yearly retention policy.
     * @return builder
     */
    inline def retentionScheduleWeekly(args: Endofunction[com.pulumi.azurenative.workloads.inputs.WeeklyRetentionFormatArgs.Builder]):
        com.pulumi.azurenative.workloads.inputs.YearlyRetentionScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.WeeklyRetentionFormatArgs.builder
      builder.retentionScheduleWeekly(args(argsBuilder).build)
