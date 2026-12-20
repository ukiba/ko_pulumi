package org.ukiba.ko_pulumi
package azurenative

object azurestackhci_ext:
  extension (builder: com.pulumi.azurenative.azurestackhci.ArcSettingArgs.Builder)
    /**
     * @param connectivityProperties contains connectivity related configuration for ARC resources
     * @return builder
     */
    inline def connectivityProperties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ArcConnectivityPropertiesArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.ArcSettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ArcConnectivityPropertiesArgs.builder
      builder.connectivityProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.ClusterArgs.Builder)
    /**
     * @param desiredProperties Desired properties of the cluster.
     * @return builder
     */
    inline def desiredProperties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ClusterDesiredPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ClusterDesiredPropertiesArgs.builder
      builder.desiredProperties(args(argsBuilder).build)

    /**
     * @param softwareAssuranceProperties Software Assurance properties of the cluster.
     * @return builder
     */
    inline def softwareAssuranceProperties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.SoftwareAssurancePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.SoftwareAssurancePropertiesArgs.builder
      builder.softwareAssuranceProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.DeploymentSettingArgs.Builder)
    /**
     * @param deploymentConfiguration Scale units will contains list of deployment data
     * @return builder
     */
    inline def deploymentConfiguration(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.DeploymentConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.DeploymentSettingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.DeploymentConfigurationArgs.builder
      builder.deploymentConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.DevicePoolArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.DevicePoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.DevicePoolPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.DevicePoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.DevicePoolPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.EdgeMachineArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.EdgeMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.EdgeMachinePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.EdgeMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.EdgeMachinePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.GalleryImageArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.GalleryImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param identifier This is the gallery image definition identifier.
     * @return builder
     */
    inline def identifier(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GalleryImageIdentifierArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.GalleryImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GalleryImageIdentifierArgs.builder
      builder.identifier(args(argsBuilder).build)

    /**
     * @param version Specifies information about the gallery image version that you want to create or update.
     * @return builder
     */
    inline def version(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GalleryImageVersionArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.GalleryImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GalleryImageVersionArgs.builder
      builder.version(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.GuestAgentArgs.Builder)
    /**
     * @param credentials Username / Password Credentials to provision guest agent.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GuestCredentialArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.GuestAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GuestCredentialArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.HciEdgeDeviceArgs.Builder)
    /**
     * @param properties properties for Arc-enabled edge device with HCI OS.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.HciEdgeDevicePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.HciEdgeDeviceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.HciEdgeDevicePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.InboundRuleArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.InboundRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.InboundRulePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.InboundRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.InboundRulePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.LoadBalancerArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.LoadBalancerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.LoadBalancerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.LogicalNetworkArgs.Builder)
    /**
     * @param dhcpOptions DhcpOptions contains an array of DNS servers available to VMs deployed in the logical network. Standard DHCP option for a subnet overrides logical network DHCP options.
     * @return builder
     */
    inline def dhcpOptions(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.LogicalNetworkPropertiesDhcpOptionsArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.LogicalNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.LogicalNetworkPropertiesDhcpOptionsArgs.builder
      builder.dhcpOptions(args(argsBuilder).build)

    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.LogicalNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param subnets Subnet - list of subnets under the logical network
     * @return builder
     */
    inline def subnets(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.SubnetArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.LogicalNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.SubnetArgs.builder
      builder.subnets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.MarketplaceGalleryImageArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.MarketplaceGalleryImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param identifier This is the gallery image definition identifier.
     * @return builder
     */
    inline def identifier(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GalleryImageIdentifierArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.MarketplaceGalleryImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GalleryImageIdentifierArgs.builder
      builder.identifier(args(argsBuilder).build)

    /**
     * @param version Specifies information about the gallery image version that you want to create or update.
     * @return builder
     */
    inline def version(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GalleryImageVersionArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.MarketplaceGalleryImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GalleryImageVersionArgs.builder
      builder.version(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.NatGatewayArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.NatGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.NatGatewayPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.NatGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.NatGatewayPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.NetworkInterfaceArgs.Builder)
    /**
     * @param dnsSettings DNS Settings for the interface
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.InterfaceDNSSettingsArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.NetworkInterfaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.InterfaceDNSSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.NetworkInterfaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param ipConfigurations IPConfigurations - A list of IPConfigurations of the network interface.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.IPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.NetworkInterfaceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.IPConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param networkSecurityGroup NetworkSecurityGroup - Network Security Group attached to the network interface.
     * @return builder
     */
    inline def networkSecurityGroup(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.NetworkSecurityGroupArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.NetworkInterfaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.NetworkSecurityGroupArmReferenceArgs.builder
      builder.networkSecurityGroup(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.NetworkSecurityGroupArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.NetworkSecurityGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.PublicIPAddressArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.PublicIPAddressPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.PublicIPAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.PublicIPAddressPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.SecurityRuleArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.SecurityRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.SnapshotArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.SnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.SnapshotPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.SnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.SnapshotPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.StorageContainerArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.StorageContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.UpdateArgs.Builder)
    /**
     * @param prerequisites If update State is HasPrerequisite, this property contains an array of objects describing prerequisite updates before installing this update. Otherwise, it is empty.
     * @return builder
     */
    inline def prerequisites(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.UpdatePrerequisiteArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.UpdateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.UpdatePrerequisiteArgs.builder
      builder.prerequisites(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.UpdateRunArgs.Builder)
    /**
     * @param steps Recursive model for child steps of this step.
     * @return builder
     */
    inline def steps(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.StepArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.UpdateRunArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.StepArgs.builder
      builder.steps(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.VirtualHardDiskArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualHardDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.VirtualMachineArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param hardwareProfile HardwareProfile - Specifies the hardware settings for the virtual machine.
     * @return builder
     */
    inline def hardwareProfile(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesHardwareProfileArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesHardwareProfileArgs.builder
      builder.hardwareProfile(args(argsBuilder).build)

    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkProfile NetworkProfile - describes the network configuration the virtual machine
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesNetworkProfileArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param osProfile OsProfile - describes the configuration of the operating system and sets login data
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesOsProfileArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesOsProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param securityProfile SecurityProfile - Specifies the security settings for the virtual machine.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param storageProfile StorageProfile - contains information about the disks and storage information for the virtual machine
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesStorageProfileArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesStorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.VirtualMachineInstanceArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param hardwareProfile HardwareProfile - Specifies the hardware settings for the virtual machine instance.
     * @return builder
     */
    inline def hardwareProfile(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesHardwareProfileArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesHardwareProfileArgs.builder
      builder.hardwareProfile(args(argsBuilder).build)

    /**
     * @param httpProxyConfig HTTP Proxy configuration for the VM.
     * @return builder
     */
    inline def httpProxyConfig(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.HttpProxyConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.HttpProxyConfigurationArgs.builder
      builder.httpProxyConfig(args(argsBuilder).build)

    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkProfile NetworkProfile - describes the network configuration the virtual machine instance
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesNetworkProfileArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param osProfile OsProfile - describes the configuration of the operating system and sets login data
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesOsProfileArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesOsProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param securityProfile SecurityProfile - Specifies the security settings for the virtual machine instance.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param storageProfile StorageProfile - contains information about the disks and storage information for the virtual machine instance
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesStorageProfileArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesStorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.VirtualNetworkArgs.Builder)
    /**
     * @param dhcpOptions DhcpOptions contains an array of DNS servers available to VMs deployed in the virtual network. Standard DHCP option for a subnet overrides VNET DHCP options.
     * @return builder
     */
    inline def dhcpOptions(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesDhcpOptionsArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesDhcpOptionsArgs.builder
      builder.dhcpOptions(args(argsBuilder).build)

    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param subnets Subnet - list of subnets under the virtual network
     * @return builder
     */
    inline def subnets(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesSubnetsArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.VirtualNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesSubnetsArgs.builder
      builder.subnets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.VirtualNetworkSubnetArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualNetworkSubnetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkSubnetPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.VirtualNetworkSubnetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkSubnetPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.ArcConnectivityPropertiesArgs.Builder)
    /**
     * @param serviceConfigurations Service configurations associated with the connectivity resource. They are only processed by the server if &#39;enabled&#39; property is set to &#39;true&#39;.
     * @return builder
     */
    inline def serviceConfigurations(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ServiceConfigurationArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.ArcConnectivityPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ServiceConfigurationArgs.builder
      builder.serviceConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.BackendAddressPoolArgs.Builder)
    /**
     * @param properties properties for the backend pool
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.BackendAddressPoolPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.BackendAddressPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.BackendAddressPoolPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.BackendAddressPoolPropertiesArgs.Builder)
    /**
     * @param loadBalancerBackendAddresses List of backend addresses for the backend pool
     * @return builder
     */
    inline def loadBalancerBackendAddresses(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerBackendAddressArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.BackendAddressPoolPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerBackendAddressArgs.builder
      builder.loadBalancerBackendAddresses(args.map(_(argsBuilder).build)*)

    /**
     * @param logicalNetwork Reference to the logical network for this backend pool. Mutually exclusive with virtualNetwork
     * @return builder
     */
    inline def logicalNetwork(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.LogicalNetworkArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.BackendAddressPoolPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.LogicalNetworkArmReferenceArgs.builder
      builder.logicalNetwork(args(argsBuilder).build)

    /**
     * @param virtualNetwork Reference to the virtual network for this backend pool. Mutually exclusive with logicalNetwork
     * @return builder
     */
    inline def virtualNetwork(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.BackendAddressPoolPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkArmReferenceArgs.builder
      builder.virtualNetwork(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.DeploymentConfigurationArgs.Builder)
    /**
     * @param scaleUnits Scale units will contains list of deployment data
     * @return builder
     */
    inline def scaleUnits(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ScaleUnitsArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.DeploymentConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ScaleUnitsArgs.builder
      builder.scaleUnits(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.DeploymentDataArgs.Builder)
    /**
     * @param cluster Observability config to deploy AzureStackHCI Cluster.
     * @return builder
     */
    inline def cluster(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.DeploymentClusterArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.DeploymentDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.DeploymentClusterArgs.builder
      builder.cluster(args(argsBuilder).build)

    /**
     * @param hostNetwork HostNetwork config to deploy AzureStackHCI Cluster.
     * @return builder
     */
    inline def hostNetwork(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.HostNetworkArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.DeploymentDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.HostNetworkArgs.builder
      builder.hostNetwork(args(argsBuilder).build)

    /**
     * @param infrastructureNetwork InfrastructureNetwork config to deploy AzureStackHCI Cluster.
     * @return builder
     */
    inline def infrastructureNetwork(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.InfrastructureNetworkArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.DeploymentDataArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.InfrastructureNetworkArgs.builder
      builder.infrastructureNetwork(args.map(_(argsBuilder).build)*)

    /**
     * @param observability Observability config to deploy AzureStackHCI Cluster.
     * @return builder
     */
    inline def observability(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ObservabilityArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.DeploymentDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ObservabilityArgs.builder
      builder.observability(args(argsBuilder).build)

    /**
     * @param optionalServices OptionalServices config to deploy AzureStackHCI Cluster.
     * @return builder
     */
    inline def optionalServices(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.OptionalServicesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.DeploymentDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.OptionalServicesArgs.builder
      builder.optionalServices(args(argsBuilder).build)

    /**
     * @param physicalNodes list of physical nodes config to deploy AzureStackHCI Cluster.
     * @return builder
     */
    inline def physicalNodes(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.PhysicalNodesArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.DeploymentDataArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.PhysicalNodesArgs.builder
      builder.physicalNodes(args.map(_(argsBuilder).build)*)

    /**
     * @param sdnIntegration SDN Integration config to deploy AzureStackHCI Cluster.
     * @return builder
     */
    inline def sdnIntegration(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.SdnIntegrationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.DeploymentDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.SdnIntegrationArgs.builder
      builder.sdnIntegration(args(argsBuilder).build)

    /**
     * @param secrets secrets used for cloud deployment.
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.EceDeploymentSecretsArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.DeploymentDataArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.EceDeploymentSecretsArgs.builder
      builder.secrets(args.map(_(argsBuilder).build)*)

    /**
     * @param securitySettings SecuritySettings to deploy AzureStackHCI Cluster.
     * @return builder
     */
    inline def securitySettings(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.DeploymentSecuritySettingsArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.DeploymentDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.DeploymentSecuritySettingsArgs.builder
      builder.securitySettings(args(argsBuilder).build)

    /**
     * @param storage Storage config to deploy AzureStackHCI Cluster.
     * @return builder
     */
    inline def storage(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.StorageArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.DeploymentDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.StorageArgs.builder
      builder.storage(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.DeviceConfigurationArgs.Builder)
    /**
     * @param nicDetails NIC Details of device
     * @return builder
     */
    inline def nicDetails(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.NicDetailArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.DeviceConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.NicDetailArgs.builder
      builder.nicDetails(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.DevicePoolPropertiesArgs.Builder)
    /**
     * @param devices List of machines in device pool.
     * @return builder
     */
    inline def devices(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.DeviceDetailArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.DevicePoolPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.DeviceDetailArgs.builder
      builder.devices(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.DownloadOsJobPropertiesArgs.Builder)
    /**
     * @param downloadRequest Download OS request.
     * @return builder
     */
    inline def downloadRequest(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.DownloadRequestArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.DownloadOsJobPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.DownloadRequestArgs.builder
      builder.downloadRequest(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.DownloadRequestArgs.Builder)
    /**
     * @param osProfile Operating system profile.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.DownloadOsProfileArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.DownloadRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.DownloadOsProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.EdgeMachinePropertiesArgs.Builder)
    /**
     * @param ownershipVoucherDetails Ownership voucher details for provisioned machine.
     * @return builder
     */
    inline def ownershipVoucherDetails(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.OwnershipVoucherDetailsArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.EdgeMachinePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.OwnershipVoucherDetailsArgs.builder
      builder.ownershipVoucherDetails(args(argsBuilder).build)

    /**
     * @param provisioningDetails Details for device provisioning.
     * @return builder
     */
    inline def provisioningDetails(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ProvisioningDetailsArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.EdgeMachinePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ProvisioningDetailsArgs.builder
      builder.provisioningDetails(args(argsBuilder).build)

    /**
     * @param siteDetails Service fetches common configuration from site.
     * @return builder
     */
    inline def siteDetails(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.SiteDetailsArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.EdgeMachinePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.SiteDetailsArgs.builder
      builder.siteDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.FrontendIPConfigurationArgs.Builder)
    /**
     * @param properties properties for this frontendIPConfiguration
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.FrontendIPConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.FrontendIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.FrontendIPConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.FrontendIPConfigurationPropertiesArgs.Builder)
    /**
     * @param publicIPAddress Public IP
     * @return builder
     */
    inline def publicIPAddress(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.PublicIPAddressArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.FrontendIPConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.PublicIPAddressArmReferenceArgs.builder
      builder.publicIPAddress(args(argsBuilder).build)

    /**
     * @param subnet subnet - the subnet from which to allocate the private IP
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkSubnetArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.FrontendIPConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkSubnetArmReferenceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.HciEdgeDevicePropertiesArgs.Builder)
    /**
     * @param deviceConfiguration Device Configuration
     * @return builder
     */
    inline def deviceConfiguration(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.DeviceConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.HciEdgeDevicePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.DeviceConfigurationArgs.builder
      builder.deviceConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.HostNetworkArgs.Builder)
    /**
     * @param intents The network intents assigned to the network reference pattern used for the deployment. Each intent will define its own name, traffic type, adapter names, and overrides as recommended by your OEM.
     * @return builder
     */
    inline def intents(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.IntentsArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.HostNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.IntentsArgs.builder
      builder.intents(args.map(_(argsBuilder).build)*)

    /**
     * @param storageNetworks List of StorageNetworks config to deploy AzureStackHCI Cluster.
     * @return builder
     */
    inline def storageNetworks(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.StorageNetworksArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.HostNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.StorageNetworksArgs.builder
      builder.storageNetworks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.IPConfigurationArgs.Builder)
    /**
     * @param properties InterfaceIPConfigurationPropertiesFormat properties of IP configuration.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.IPConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.IPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.IPConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.IPConfigurationPropertiesArgs.Builder)
    /**
     * @param subnet Subnet - Name of Subnet bound to the IP configuration.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.LogicalNetworkArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.IPConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.LogicalNetworkArmReferenceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.InboundNATRuleArgs.Builder)
    /**
     * @param properties properties of the inbound nat rule
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.InboundNATRulePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.InboundNATRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.InboundNATRulePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.InboundNATRulePropertiesArgs.Builder)
    /**
     * @param backendIPConfiguration IP configuration for the target backend.
     * @return builder
     */
    inline def backendIPConfiguration(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.IPConfigurationArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.InboundNATRulePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.IPConfigurationArmReferenceArgs.builder
      builder.backendIPConfiguration(args(argsBuilder).build)

    /**
     * @param publicIPAddress Public IP Address for this NAT rule
     * @return builder
     */
    inline def publicIPAddress(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.PublicIPAddressArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.InboundNATRulePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.PublicIPAddressArmReferenceArgs.builder
      builder.publicIPAddress(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.InboundRulePropertiesArgs.Builder)
    /**
     * @param backendIPConfiguration IP configuration for the target backend.
     * @return builder
     */
    inline def backendIPConfiguration(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.IPConfigurationArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.InboundRulePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.IPConfigurationArmReferenceArgs.builder
      builder.backendIPConfiguration(args(argsBuilder).build)

    /**
     * @param publicIPAddress Public IP Address for this NAT rule
     * @return builder
     */
    inline def publicIPAddress(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.PublicIPAddressArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.InboundRulePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.PublicIPAddressArmReferenceArgs.builder
      builder.publicIPAddress(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.InfrastructureNetworkArgs.Builder)
    /**
     * @param ipPools Range of IP addresses from which addresses are allocated for nodes within a subnet.
     * @return builder
     */
    inline def ipPools(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.IpPoolsArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.InfrastructureNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.IpPoolsArgs.builder
      builder.ipPools(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.IntentsArgs.Builder)
    /**
     * @param adapterPropertyOverrides Set Adapter PropertyOverrides for cluster.
     * @return builder
     */
    inline def adapterPropertyOverrides(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.AdapterPropertyOverridesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.IntentsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.AdapterPropertyOverridesArgs.builder
      builder.adapterPropertyOverrides(args(argsBuilder).build)

    /**
     * @param qosPolicyOverrides Set QoS PolicyOverrides for cluster.
     * @return builder
     */
    inline def qosPolicyOverrides(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.QosPolicyOverridesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.IntentsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.QosPolicyOverridesArgs.builder
      builder.qosPolicyOverrides(args(argsBuilder).build)

    /**
     * @param virtualSwitchConfigurationOverrides Set virtualSwitch ConfigurationOverrides for cluster.
     * @return builder
     */
    inline def virtualSwitchConfigurationOverrides(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualSwitchConfigurationOverridesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.IntentsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualSwitchConfigurationOverridesArgs.builder
      builder.virtualSwitchConfigurationOverrides(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerBackendAddressArgs.Builder)
    /**
     * @param properties backend address properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerBackendAddressPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerBackendAddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerBackendAddressPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerBackendAddressPropertiesArgs.Builder)
    /**
     * @param networkInterfaceIPConfiguration Nic Based backend-ip association
     * @return builder
     */
    inline def networkInterfaceIPConfiguration(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.IPConfigurationArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerBackendAddressPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.IPConfigurationArmReferenceArgs.builder
      builder.networkInterfaceIPConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerPropertiesArgs.Builder)
    /**
     * @param backendAddressPools backendAddressPools for the loadbalancer
     * @return builder
     */
    inline def backendAddressPools(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.BackendAddressPoolArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.BackendAddressPoolArgs.builder
      builder.backendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param frontendIPConfigurations Frontend IPs for the loadbalancer.
     * @return builder
     */
    inline def frontendIPConfigurations(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.FrontendIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.FrontendIPConfigurationArgs.builder
      builder.frontendIPConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancingRules load balancer rules
     * @return builder
     */
    inline def loadBalancingRules(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerRuleArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerRuleArgs.builder
      builder.loadBalancingRules(args.map(_(argsBuilder).build)*)

    /**
     * @param probes load balancer health probes
     * @return builder
     */
    inline def probes(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ProbeArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ProbeArgs.builder
      builder.probes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerRuleArgs.Builder)
    /**
     * @param properties load balancer rule properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerRulePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerRulePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerRulePropertiesArgs.Builder)
    /**
     * @param backendAddressPool arm reference to backend pool being used by ths pool
     * @return builder
     */
    inline def backendAddressPool(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerBackendAddressPoolReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerRulePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerBackendAddressPoolReferenceArgs.builder
      builder.backendAddressPool(args(argsBuilder).build)

    /**
     * @param frontendIPConfiguration arm reference to frontend IP being used by this LB
     * @return builder
     */
    inline def frontendIPConfiguration(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerFrontendIPConfigurationReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerRulePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerFrontendIPConfigurationReferenceArgs.builder
      builder.frontendIPConfiguration(args(argsBuilder).build)

    /**
     * @param probe Reference for the health probe for this connection
     * @return builder
     */
    inline def probe(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerProbeReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerRulePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.LoadBalancerProbeReferenceArgs.builder
      builder.probe(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.NatGatewayPropertiesArgs.Builder)
    /**
     * @param inboundNATRules List of inbound NAT rules. InboundNATRules can only be set after the NAT Gateway has been associated with a vnet. Removed in 2026-04-01-preview; use InboundRule Child resource instead.
     * @return builder
     */
    inline def inboundNATRules(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.InboundNATRuleArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.NatGatewayPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.InboundNATRuleArgs.builder
      builder.inboundNATRules(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIPAddresses List of public ip addresses that the gateway can use for NAT.
     * @return builder
     */
    inline def publicIPAddresses(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.PublicIPAddressArmReferenceArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.NatGatewayPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.PublicIPAddressArmReferenceArgs.builder
      builder.publicIPAddresses(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.NetworkAdapterArgs.Builder)
    /**
     * @param ipAddressRange IP address range.
     * @return builder
     */
    inline def ipAddressRange(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.IpAddressRangeArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.NetworkAdapterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.IpAddressRangeArgs.builder
      builder.ipAddressRange(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.NetworkConfigurationArgs.Builder)
    /**
     * @param networkAdapters List of network adapters.
     * @return builder
     */
    inline def networkAdapters(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.NetworkAdapterArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.NetworkConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.NetworkAdapterArgs.builder
      builder.networkAdapters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.ProbeArgs.Builder)
    /**
     * @param properties load balancer rule properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ProbePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.ProbeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ProbePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.ProvisionOsJobPropertiesArgs.Builder)
    /**
     * @param provisioningRequest Os Provisioning request.
     * @return builder
     */
    inline def provisioningRequest(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ProvisioningRequestArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.ProvisionOsJobPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ProvisioningRequestArgs.builder
      builder.provisioningRequest(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.ProvisioningDetailsArgs.Builder)
    /**
     * @param osProfile Operating system profile.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.OsProvisionProfileArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.ProvisioningDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.OsProvisionProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param userDetails User configuration.
     * @return builder
     */
    inline def userDetails(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.UserDetailsArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.ProvisioningDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.UserDetailsArgs.builder
      builder.userDetails(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.ProvisioningRequestArgs.Builder)
    /**
     * @param deviceConfiguration Device configuration.
     * @return builder
     */
    inline def deviceConfiguration(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.TargetDeviceConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.ProvisioningRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.TargetDeviceConfigurationArgs.builder
      builder.deviceConfiguration(args(argsBuilder).build)

    /**
     * @param onboardingConfiguration Onboarding configuration.
     * @return builder
     */
    inline def onboardingConfiguration(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.OnboardingConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.ProvisioningRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.OnboardingConfigurationArgs.builder
      builder.onboardingConfiguration(args(argsBuilder).build)

    /**
     * @param osProfile Operating system profile.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.OsProvisionProfileArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.ProvisioningRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.OsProvisionProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param userDetails User configuration.
     * @return builder
     */
    inline def userDetails(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.UserDetailsArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.ProvisioningRequestArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.UserDetailsArgs.builder
      builder.userDetails(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.RouteTableArgs.Builder)
    /**
     * @param routes Collection of routes contained within a route table.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.RouteArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.RouteTableArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.RouteArgs.builder
      builder.routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.SbePartnerInfoArgs.Builder)
    /**
     * @param credentialList SBE credentials list for AzureStackHCI cluster deployment.
     * @return builder
     */
    inline def credentialList(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.SbeCredentialsArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.SbePartnerInfoArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.SbeCredentialsArgs.builder
      builder.credentialList(args.map(_(argsBuilder).build)*)

    /**
     * @param partnerProperties List of SBE partner properties for AzureStackHCI cluster deployment.
     * @return builder
     */
    inline def partnerProperties(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.SbePartnerPropertiesArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.SbePartnerInfoArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.SbePartnerPropertiesArgs.builder
      builder.partnerProperties(args.map(_(argsBuilder).build)*)

    /**
     * @param sbeDeploymentInfo SBE package and manifest information for the solution Builder Extension staged for AzureStackHCI cluster deployment.
     * @return builder
     */
    inline def sbeDeploymentInfo(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.SbeDeploymentInfoArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.SbePartnerInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.SbeDeploymentInfoArgs.builder
      builder.sbeDeploymentInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.ScaleUnitsArgs.Builder)
    /**
     * @param deploymentData Deployment Data to deploy AzureStackHCI Cluster.
     * @return builder
     */
    inline def deploymentData(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.DeploymentDataArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.ScaleUnitsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.DeploymentDataArgs.builder
      builder.deploymentData(args(argsBuilder).build)

    /**
     * @param sbePartnerInfo Solution builder extension (SBE) partner properties
     * @return builder
     */
    inline def sbePartnerInfo(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.SbePartnerInfoArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.ScaleUnitsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.SbePartnerInfoArgs.builder
      builder.sbePartnerInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.SdnIntegrationArgs.Builder)
    /**
     * @param networkController network controller config for SDN Integration to deploy AzureStackHCI Cluster.
     * @return builder
     */
    inline def networkController(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.NetworkControllerArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.SdnIntegrationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.NetworkControllerArgs.builder
      builder.networkController(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.SiteDetailsArgs.Builder)
    /**
     * @param deviceConfiguration Edge Device configuration received from site common configuration.
     * @return builder
     */
    inline def deviceConfiguration(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.TargetDeviceConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.SiteDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.TargetDeviceConfigurationArgs.builder
      builder.deviceConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.SnapshotPropertiesArgs.Builder)
    /**
     * @param creationData Data used when creating a snapshot
     * @return builder
     */
    inline def creationData(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.CreationDataArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.SnapshotPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.CreationDataArgs.builder
      builder.creationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.SshConfigurationArgs.Builder)
    /**
     * @param publicKeys The list of SSH public keys used to authenticate with linux based VMs.
     * @return builder
     */
    inline def publicKeys(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.SshPublicKeyArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.SshConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.SshPublicKeyArgs.builder
      builder.publicKeys(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.StepArgs.Builder)
    /**
     * @param steps Recursive model for child steps of this step.
     * @return builder
     */
    inline def steps(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.StepArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.StepArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.StepArgs.builder
      builder.steps(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.StorageNetworksArgs.Builder)
    /**
     * @param storageAdapterIPInfo List of Storage adapter physical nodes config to deploy AzureStackHCI Cluster.
     * @return builder
     */
    inline def storageAdapterIPInfo(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.StorageAdapterIPInfoArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.StorageNetworksArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.StorageAdapterIPInfoArgs.builder
      builder.storageAdapterIPInfo(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.SubnetArgs.Builder)
    /**
     * @param ipConfigurationReferences IPConfigurationReferences - list of IPConfigurationReferences
     * @return builder
     */
    inline def ipConfigurationReferences(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.SubnetIpConfigurationReferenceArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.SubnetIpConfigurationReferenceArgs.builder
      builder.ipConfigurationReferences(args.map(_(argsBuilder).build)*)

    /**
     * @param ipPools network associated pool of IP Addresses
     * @return builder
     */
    inline def ipPools(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.IPPoolArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.SubnetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.IPPoolArgs.builder
      builder.ipPools(args.map(_(argsBuilder).build)*)

    /**
     * @param networkSecurityGroup NetworkSecurityGroup - Network Security Group attached to the logical network.
     * @return builder
     */
    inline def networkSecurityGroup(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.NetworkSecurityGroupArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.SubnetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.NetworkSecurityGroupArmReferenceArgs.builder
      builder.networkSecurityGroup(args(argsBuilder).build)

    /**
     * @param routeTable Route table resource.
     * @return builder
     */
    inline def routeTable(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.RouteTableArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.SubnetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.RouteTableArgs.builder
      builder.routeTable(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.TargetDeviceConfigurationArgs.Builder)
    /**
     * @param network Network configuration.
     * @return builder
     */
    inline def network(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.NetworkConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.TargetDeviceConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.NetworkConfigurationArgs.builder
      builder.network(args(argsBuilder).build)

    /**
     * @param storage Storage configuration.
     * @return builder
     */
    inline def storage(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.StorageConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.TargetDeviceConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.StorageConfigurationArgs.builder
      builder.storage(args(argsBuilder).build)

    /**
     * @param time Time configuration.
     * @return builder
     */
    inline def time(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.TimeConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.TargetDeviceConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.TimeConfigurationArgs.builder
      builder.time(args(argsBuilder).build)

    /**
     * @param webProxy Web proxy configuration.
     * @return builder
     */
    inline def webProxy(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.WebProxyConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.TargetDeviceConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.WebProxyConfigurationArgs.builder
      builder.webProxy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstanceManagedDiskParametersArgs.Builder)
    /**
     * @param securityProfile Specifies the security profile for the managed disk.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VMDiskSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstanceManagedDiskParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VMDiskSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesHardwareProfileArgs.Builder)
    /**
     * @param dynamicMemoryConfig Dynamic memory config
     * @return builder
     */
    inline def dynamicMemoryConfig(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesHardwareProfileDynamicMemoryConfigArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesHardwareProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesHardwareProfileDynamicMemoryConfigArgs.builder
      builder.dynamicMemoryConfig(args(argsBuilder).build)

    /**
     * @param virtualMachineGPUs virtualMachineGPUs - list of gpus to be attached to the virtual machine instance
     * @return builder
     */
    inline def virtualMachineGPUs(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesHardwareProfileVirtualMachineGPUArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesHardwareProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesHardwareProfileVirtualMachineGPUArgs.builder
      builder.virtualMachineGPUs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesNetworkProfileArgs.Builder)
    /**
     * @param networkInterfaces NetworkInterfaces - list of network interfaces to be attached to the virtual machine instance
     * @return builder
     */
    inline def networkInterfaces(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.NetworkInterfaceArmReferenceArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesNetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.NetworkInterfaceArmReferenceArgs.builder
      builder.networkInterfaces(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesOsProfileArgs.Builder)
    /**
     * @param linuxConfiguration LinuxConfiguration - linux specific configuration values for the virtual machine instance
     * @return builder
     */
    inline def linuxConfiguration(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesOsProfileLinuxConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesOsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesOsProfileLinuxConfigurationArgs.builder
      builder.linuxConfiguration(args(argsBuilder).build)

    /**
     * @param windowsConfiguration Windows Configuration for the virtual machine instance
     * @return builder
     */
    inline def windowsConfiguration(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesOsProfileWindowsConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesOsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesOsProfileWindowsConfigurationArgs.builder
      builder.windowsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesOsProfileLinuxConfigurationArgs.Builder)
    /**
     * @param ssh Specifies the ssh key configuration for a Linux OS.
     * @return builder
     */
    inline def ssh(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.SshConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesOsProfileLinuxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.SshConfigurationArgs.builder
      builder.ssh(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesOsProfileWindowsConfigurationArgs.Builder)
    /**
     * @param ssh Specifies the ssh key configuration for Windows OS.
     * @return builder
     */
    inline def ssh(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.SshConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesOsProfileWindowsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.SshConfigurationArgs.builder
      builder.ssh(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesSecurityProfileArgs.Builder)
    /**
     * @param uefiSettings Uefi settings of the virtual machine instance
     * @return builder
     */
    inline def uefiSettings(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesSecurityProfileUefiSettingsArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesSecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesSecurityProfileUefiSettingsArgs.builder
      builder.uefiSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesStorageProfileArgs.Builder)
    /**
     * @param dataDisks adds data disks to the virtual machine instance
     * @return builder
     */
    inline def dataDisks(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualHardDiskArmReferenceArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesStorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualHardDiskArmReferenceArgs.builder
      builder.dataDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param imageReference Which Image to use for the virtual machine instance
     * @return builder
     */
    inline def imageReference(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.ImageArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.ImageArmReferenceArgs.builder
      builder.imageReference(args(argsBuilder).build)

    /**
     * @param osDisk VHD to attach as OS disk
     * @return builder
     */
    inline def osDisk(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesStorageProfileOsDiskArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesStorageProfileOsDiskArgs.builder
      builder.osDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesStorageProfileOsDiskArgs.Builder)
    /**
     * @param managedDisk The managed disk parameters.
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstanceManagedDiskParametersArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstancePropertiesStorageProfileOsDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachineInstanceManagedDiskParametersArgs.builder
      builder.managedDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesHardwareProfileArgs.Builder)
    inline def dynamicMemoryConfig(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesDynamicMemoryConfigArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesHardwareProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesDynamicMemoryConfigArgs.builder
      builder.dynamicMemoryConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesLinuxConfigurationArgs.Builder)
    /**
     * @param ssh SSH - contains settings related to ssh configuration
     * @return builder
     */
    inline def ssh(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesSshArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesLinuxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesSshArgs.builder
      builder.ssh(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesNetworkProfileArgs.Builder)
    /**
     * @param networkInterfaces NetworkInterfaces - list of network interfaces to be attached to the virtual machine
     * @return builder
     */
    inline def networkInterfaces(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesNetworkInterfacesArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesNetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesNetworkInterfacesArgs.builder
      builder.networkInterfaces(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesOsProfileArgs.Builder)
    /**
     * @param linuxConfiguration LinuxConfiguration - linux specific configuration values for the virtual machine
     * @return builder
     */
    inline def linuxConfiguration(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesLinuxConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesOsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesLinuxConfigurationArgs.builder
      builder.linuxConfiguration(args(argsBuilder).build)

    /**
     * @param windowsConfiguration Windows Configuration for the virtual machine
     * @return builder
     */
    inline def windowsConfiguration(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesWindowsConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesOsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesWindowsConfigurationArgs.builder
      builder.windowsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesSecurityProfileArgs.Builder)
    inline def uefiSettings(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesUefiSettingsArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesSecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesUefiSettingsArgs.builder
      builder.uefiSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesSshArgs.Builder)
    /**
     * @param publicKeys PublicKeys - The list of SSH public keys used to authenticate with linux based VMs.
     * @return builder
     */
    inline def publicKeys(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesPublicKeysArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesSshArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesPublicKeysArgs.builder
      builder.publicKeys(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesStorageProfileArgs.Builder)
    /**
     * @param dataDisks adds data disks to the virtual machine
     * @return builder
     */
    inline def dataDisks(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesDataDisksArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesStorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesDataDisksArgs.builder
      builder.dataDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param imageReference Which Image to use for the virtual machine
     * @return builder
     */
    inline def imageReference(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesImageReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesImageReferenceArgs.builder
      builder.imageReference(args(argsBuilder).build)

    /**
     * @param osDisk VHD to attach as OS disk
     * @return builder
     */
    inline def osDisk(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesOsDiskArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesOsDiskArgs.builder
      builder.osDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesWindowsConfigurationArgs.Builder)
    /**
     * @param ssh SSH Configuration
     * @return builder
     */
    inline def ssh(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesSshArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesWindowsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualMachinePropertiesSshArgs.builder
      builder.ssh(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesRouteTableArgs.Builder)
    /**
     * @param routes Routes - Collection of routes contained within a route table.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesRoutesArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesRouteTableArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesRoutesArgs.builder
      builder.routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesSubnetsArgs.Builder)
    /**
     * @param ipConfigurationReferences IPConfigurationReferences - list of IPConfigurationReferences
     * @return builder
     */
    inline def ipConfigurationReferences(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesIpConfigurationReferencesArgs.Builder]*):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesSubnetsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesIpConfigurationReferencesArgs.builder
      builder.ipConfigurationReferences(args.map(_(argsBuilder).build)*)

    /**
     * @param routeTable RouteTable for the subnet
     * @return builder
     */
    inline def routeTable(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesRouteTableArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesSubnetsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkPropertiesRouteTableArgs.builder
      builder.routeTable(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkSubnetPropertiesArgs.Builder)
    /**
     * @param natGateway Nat Gateway attached to the subnet for non-vnet traffic.
     * @return builder
     */
    inline def natGateway(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.NatGatewayArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkSubnetPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.NatGatewayArmReferenceArgs.builder
      builder.natGateway(args(argsBuilder).build)

    /**
     * @param networkSecurityGroup Network Security Group attached to the subnet.
     * @return builder
     */
    inline def networkSecurityGroup(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.NetworkSecurityGroupArmReferenceArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkSubnetPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.NetworkSecurityGroupArmReferenceArgs.builder
      builder.networkSecurityGroup(args(argsBuilder).build)

    /**
     * @param routeTable RouteTable defining custom routes for the subnet.
     * @return builder
     */
    inline def routeTable(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.RouteTableArgs.Builder]):
        com.pulumi.azurenative.azurestackhci.inputs.VirtualNetworkSubnetPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.RouteTableArgs.builder
      builder.routeTable(args(argsBuilder).build)
