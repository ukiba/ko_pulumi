package org.ukiba.ko_pulumi
package azurenative

object hdinsight_ext:
  extension (builder: com.pulumi.azurenative.hdinsight.ApplicationArgs.Builder)
    /**
     * @param properties The properties of the application.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.ApplicationPropertiesArgs.Builder]):
        com.pulumi.azurenative.hdinsight.ApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.ApplicationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hdinsight.ClusterArgs.Builder)
    /**
     * @param identity The identity of the cluster, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.ClusterIdentityArgs.Builder]):
        com.pulumi.azurenative.hdinsight.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.ClusterIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The cluster create parameters.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.ClusterCreatePropertiesArgs.Builder]):
        com.pulumi.azurenative.hdinsight.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.ClusterCreatePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hdinsight.ExtensionAzureMonitorAgentStatusArgs.Builder)
    /**
     * @param selectedConfigurations The selected configurations.
     * @return builder
     */
    inline def selectedConfigurations(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.AzureMonitorSelectedConfigurationsArgs.Builder]):
        com.pulumi.azurenative.hdinsight.ExtensionAzureMonitorAgentStatusArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.AzureMonitorSelectedConfigurationsArgs.builder
      builder.selectedConfigurations(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hdinsight.ExtensionAzureMonitorStatusArgs.Builder)
    /**
     * @param selectedConfigurations The selected configurations.
     * @return builder
     */
    inline def selectedConfigurations(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.AzureMonitorSelectedConfigurationsArgs.Builder]):
        com.pulumi.azurenative.hdinsight.ExtensionAzureMonitorStatusArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.AzureMonitorSelectedConfigurationsArgs.builder
      builder.selectedConfigurations(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hdinsight.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState The private link service connection state.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.hdinsight.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.ApplicationPropertiesArgs.Builder)
    /**
     * @param computeProfile The list of roles in the cluster.
     * @return builder
     */
    inline def computeProfile(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.ComputeProfileArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.ApplicationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.ComputeProfileArgs.builder
      builder.computeProfile(args(argsBuilder).build)

    /**
     * @param errors The list of errors.
     * @return builder
     */
    inline def errors(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.ErrorsArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.ApplicationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.ErrorsArgs.builder
      builder.errors(args.map(_(argsBuilder).build)*)

    /**
     * @param httpsEndpoints The list of application HTTPS endpoints.
     * @return builder
     */
    inline def httpsEndpoints(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.ApplicationGetHttpsEndpointArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.ApplicationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.ApplicationGetHttpsEndpointArgs.builder
      builder.httpsEndpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param installScriptActions The list of install script actions.
     * @return builder
     */
    inline def installScriptActions(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.RuntimeScriptActionArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.ApplicationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.RuntimeScriptActionArgs.builder
      builder.installScriptActions(args.map(_(argsBuilder).build)*)

    /**
     * @param privateLinkConfigurations The private link configurations.
     * @return builder
     */
    inline def privateLinkConfigurations(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.PrivateLinkConfigurationArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.ApplicationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.PrivateLinkConfigurationArgs.builder
      builder.privateLinkConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param sshEndpoints The list of application SSH endpoints.
     * @return builder
     */
    inline def sshEndpoints(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.ApplicationGetEndpointArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.ApplicationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.ApplicationGetEndpointArgs.builder
      builder.sshEndpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param uninstallScriptActions The list of uninstall script actions.
     * @return builder
     */
    inline def uninstallScriptActions(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.RuntimeScriptActionArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.ApplicationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.RuntimeScriptActionArgs.builder
      builder.uninstallScriptActions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.AutoscaleArgs.Builder)
    /**
     * @param capacity Parameters for load-based autoscale
     * @return builder
     */
    inline def capacity(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.AutoscaleCapacityArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.AutoscaleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.AutoscaleCapacityArgs.builder
      builder.capacity(args(argsBuilder).build)

    /**
     * @param recurrence Parameters for schedule-based autoscale
     * @return builder
     */
    inline def recurrence(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.AutoscaleRecurrenceArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.AutoscaleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.AutoscaleRecurrenceArgs.builder
      builder.recurrence(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.AutoscaleRecurrenceArgs.Builder)
    /**
     * @param schedule Array of schedule-based autoscale rules
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.AutoscaleScheduleArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.AutoscaleRecurrenceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.AutoscaleScheduleArgs.builder
      builder.schedule(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.AutoscaleScheduleArgs.Builder)
    /**
     * @param timeAndCapacity Time and capacity for a schedule-based autoscale rule
     * @return builder
     */
    inline def timeAndCapacity(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.AutoscaleTimeAndCapacityArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.AutoscaleScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.AutoscaleTimeAndCapacityArgs.builder
      builder.timeAndCapacity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.AzureMonitorSelectedConfigurationsArgs.Builder)
    /**
     * @param tableList The table list.
     * @return builder
     */
    inline def tableList(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.AzureMonitorTableConfigurationArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.AzureMonitorSelectedConfigurationsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.AzureMonitorTableConfigurationArgs.builder
      builder.tableList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.ClusterCreatePropertiesArgs.Builder)
    /**
     * @param clusterDefinition The cluster definition.
     * @return builder
     */
    inline def clusterDefinition(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.ClusterDefinitionArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.ClusterCreatePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.ClusterDefinitionArgs.builder
      builder.clusterDefinition(args(argsBuilder).build)

    /**
     * @param computeIsolationProperties The compute isolation properties.
     * @return builder
     */
    inline def computeIsolationProperties(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.ComputeIsolationPropertiesArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.ClusterCreatePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.ComputeIsolationPropertiesArgs.builder
      builder.computeIsolationProperties(args(argsBuilder).build)

    /**
     * @param computeProfile The compute profile.
     * @return builder
     */
    inline def computeProfile(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.ComputeProfileArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.ClusterCreatePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.ComputeProfileArgs.builder
      builder.computeProfile(args(argsBuilder).build)

    /**
     * @param diskEncryptionProperties The disk encryption properties.
     * @return builder
     */
    inline def diskEncryptionProperties(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.DiskEncryptionPropertiesArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.ClusterCreatePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.DiskEncryptionPropertiesArgs.builder
      builder.diskEncryptionProperties(args(argsBuilder).build)

    /**
     * @param encryptionInTransitProperties The encryption-in-transit properties.
     * @return builder
     */
    inline def encryptionInTransitProperties(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.EncryptionInTransitPropertiesArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.ClusterCreatePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.EncryptionInTransitPropertiesArgs.builder
      builder.encryptionInTransitProperties(args(argsBuilder).build)

    /**
     * @param kafkaRestProperties The cluster kafka rest proxy configuration.
     * @return builder
     */
    inline def kafkaRestProperties(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.KafkaRestPropertiesArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.ClusterCreatePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.KafkaRestPropertiesArgs.builder
      builder.kafkaRestProperties(args(argsBuilder).build)

    /**
     * @param networkProperties The network properties.
     * @return builder
     */
    inline def networkProperties(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.NetworkPropertiesArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.ClusterCreatePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.NetworkPropertiesArgs.builder
      builder.networkProperties(args(argsBuilder).build)

    /**
     * @param privateLinkConfigurations The private link configurations.
     * @return builder
     */
    inline def privateLinkConfigurations(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.PrivateLinkConfigurationArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.ClusterCreatePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.PrivateLinkConfigurationArgs.builder
      builder.privateLinkConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param securityProfile The security profile.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.SecurityProfileArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.ClusterCreatePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.SecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param storageProfile The storage profile.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.ClusterCreatePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.ClusterIdentityArgs.Builder)
    /**
     * @param userAssignedIdentities The list of user identities associated with the cluster. The user identity dictionary key references will be ARM resource ids in the form: &#39;/subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.ManagedIdentity/userAssignedIdentities/{identityName}&#39;.
     * @return builder
     */
    inline def userAssignedIdentities(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.hdinsight.inputs.UserAssignedIdentityArgs.Builder, com.pulumi.azurenative.hdinsight.inputs.UserAssignedIdentityArgs]]):
        com.pulumi.azurenative.hdinsight.inputs.ClusterIdentityArgs.Builder =
      builder.userAssignedIdentities(entries(MapEntries.empty(args => args(com.pulumi.azurenative.hdinsight.inputs.UserAssignedIdentityArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.ComputeProfileArgs.Builder)
    /**
     * @param roles The list of roles in the cluster.
     * @return builder
     */
    inline def roles(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.RoleArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.ComputeProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.RoleArgs.builder
      builder.roles(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.IPConfigurationArgs.Builder)
    /**
     * @param subnet The subnet resource id.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.ResourceIdArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.IPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.ResourceIdArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.KafkaRestPropertiesArgs.Builder)
    /**
     * @param clientGroupInfo The information of AAD security group.
     * @return builder
     */
    inline def clientGroupInfo(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.ClientGroupInfoArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.KafkaRestPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.ClientGroupInfoArgs.builder
      builder.clientGroupInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.LinuxOperatingSystemProfileArgs.Builder)
    /**
     * @param sshProfile The SSH profile.
     * @return builder
     */
    inline def sshProfile(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.SshProfileArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.LinuxOperatingSystemProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.SshProfileArgs.builder
      builder.sshProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.NetworkPropertiesArgs.Builder)
    /**
     * @param publicIpTag Gets or sets the IP tag for the public IPs created along with the HDInsight Clusters.
     * @return builder
     */
    inline def publicIpTag(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.IpTagArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.NetworkPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.IpTagArgs.builder
      builder.publicIpTag(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.OsProfileArgs.Builder)
    /**
     * @param linuxOperatingSystemProfile The Linux OS profile.
     * @return builder
     */
    inline def linuxOperatingSystemProfile(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.LinuxOperatingSystemProfileArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.OsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.LinuxOperatingSystemProfileArgs.builder
      builder.linuxOperatingSystemProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.PrivateLinkConfigurationArgs.Builder)
    /**
     * @param ipConfigurations The IP configurations for the private link service.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.IPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.PrivateLinkConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.IPConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.RoleArgs.Builder)
    /**
     * @param autoscaleConfiguration The autoscale configurations.
     * @return builder
     */
    inline def autoscaleConfiguration(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.AutoscaleArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.RoleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.AutoscaleArgs.builder
      builder.autoscaleConfiguration(args(argsBuilder).build)

    /**
     * @param dataDisksGroups The data disks groups for the role.
     * @return builder
     */
    inline def dataDisksGroups(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.DataDisksGroupsArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.RoleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.DataDisksGroupsArgs.builder
      builder.dataDisksGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param hardwareProfile The hardware profile.
     * @return builder
     */
    inline def hardwareProfile(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.HardwareProfileArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.RoleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.HardwareProfileArgs.builder
      builder.hardwareProfile(args(argsBuilder).build)

    /**
     * @param osProfile The operating system profile.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.OsProfileArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.RoleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.OsProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param scriptActions The list of script actions on the role.
     * @return builder
     */
    inline def scriptActions(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.ScriptActionArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.RoleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.ScriptActionArgs.builder
      builder.scriptActions(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetworkProfile The virtual network profile.
     * @return builder
     */
    inline def virtualNetworkProfile(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.VirtualNetworkProfileArgs.Builder]):
        com.pulumi.azurenative.hdinsight.inputs.RoleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.VirtualNetworkProfileArgs.builder
      builder.virtualNetworkProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.SshProfileArgs.Builder)
    /**
     * @param publicKeys The list of SSH public keys.
     * @return builder
     */
    inline def publicKeys(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.SshPublicKeyArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.SshProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.SshPublicKeyArgs.builder
      builder.publicKeys(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hdinsight.inputs.StorageProfileArgs.Builder)
    /**
     * @param storageaccounts The list of storage accounts in the cluster.
     * @return builder
     */
    inline def storageaccounts(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.StorageAccountArgs.Builder]*):
        com.pulumi.azurenative.hdinsight.inputs.StorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hdinsight.inputs.StorageAccountArgs.builder
      builder.storageaccounts(args.map(_(argsBuilder).build)*)
