package org.ukiba.ko_pulumi
package azurenative

object connectedvmwarevsphere_ext:
  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.ClusterArgs.Builder)
    /**
     * @param extendedLocation Gets or sets the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.DatastoreArgs.Builder)
    /**
     * @param extendedLocation Gets or sets the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.DatastoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.GuestAgentArgs.Builder)
    /**
     * @param credentials Username / Password Credentials to provision guest agent.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GuestCredentialArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.GuestAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GuestCredentialArgs.builder
      builder.credentials(args(argsBuilder).build)

    /**
     * @param httpProxyConfig HTTP Proxy configuration for the VM.
     * @return builder
     */
    inline def httpProxyConfig(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.HttpProxyConfigurationArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.GuestAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.HttpProxyConfigurationArgs.builder
      builder.httpProxyConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.HostArgs.Builder)
    /**
     * @param extendedLocation Gets or sets the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.HostArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.ResourcePoolArgs.Builder)
    /**
     * @param extendedLocation Gets or sets the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.ResourcePoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.VCenterArgs.Builder)
    /**
     * @param credentials Username / Password Credentials to connect to vcenter.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.VICredentialArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VCenterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.VICredentialArgs.builder
      builder.credentials(args(argsBuilder).build)

    /**
     * @param extendedLocation Gets or sets the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VCenterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.VMInstanceGuestAgentArgs.Builder)
    /**
     * @param credentials Username / Password Credentials to provision guest agent.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GuestCredentialArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VMInstanceGuestAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GuestCredentialArgs.builder
      builder.credentials(args(argsBuilder).build)

    /**
     * @param httpProxyConfig HTTP Proxy configuration for the VM.
     * @return builder
     */
    inline def httpProxyConfig(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.HttpProxyConfigurationArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VMInstanceGuestAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.HttpProxyConfigurationArgs.builder
      builder.httpProxyConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineArgs.Builder)
    /**
     * @param extendedLocation Gets or sets the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param guestAgentProfile Guest agent status properties.
     * @return builder
     */
    inline def guestAgentProfile(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GuestAgentProfileArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GuestAgentProfileArgs.builder
      builder.guestAgentProfile(args(argsBuilder).build)

    /**
     * @param hardwareProfile Hardware properties.
     * @return builder
     */
    inline def hardwareProfile(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.HardwareProfileArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.HardwareProfileArgs.builder
      builder.hardwareProfile(args(argsBuilder).build)

    /**
     * @param identity The identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkProfile Network properties.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param osProfile OS properties.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.OsProfileArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.OsProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param placementProfile Placement properties.
     * @return builder
     */
    inline def placementProfile(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.PlacementProfileArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.PlacementProfileArgs.builder
      builder.placementProfile(args(argsBuilder).build)

    /**
     * @param securityProfile Gets the security profile.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.SecurityProfileArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.SecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param storageProfile Storage properties.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineInstanceArgs.Builder)
    /**
     * @param extendedLocation Gets or sets the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param hardwareProfile Hardware properties.
     * @return builder
     */
    inline def hardwareProfile(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.HardwareProfileArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.HardwareProfileArgs.builder
      builder.hardwareProfile(args(argsBuilder).build)

    /**
     * @param infrastructureProfile Gets the infrastructure profile.
     * @return builder
     */
    inline def infrastructureProfile(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.InfrastructureProfileArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.InfrastructureProfileArgs.builder
      builder.infrastructureProfile(args(argsBuilder).build)

    /**
     * @param networkProfile Network properties.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param osProfile OS properties.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.OsProfileForVMInstanceArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.OsProfileForVMInstanceArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param placementProfile Placement properties.
     * @return builder
     */
    inline def placementProfile(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.PlacementProfileArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.PlacementProfileArgs.builder
      builder.placementProfile(args(argsBuilder).build)

    /**
     * @param securityProfile Gets the security profile.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.SecurityProfileArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.SecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param storageProfile Storage properties.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineTemplateArgs.Builder)
    /**
     * @param extendedLocation Gets or sets the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.VirtualNetworkArgs.Builder)
    /**
     * @param extendedLocation Gets or sets the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.inputs.NetworkInterfaceArgs.Builder)
    /**
     * @param ipSettings Gets or sets the ipsettings.
     * @return builder
     */
    inline def ipSettings(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.NicIPSettingsArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.inputs.NetworkInterfaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.NicIPSettingsArgs.builder
      builder.ipSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.inputs.NetworkProfileArgs.Builder)
    /**
     * @param networkInterfaces Gets or sets the list of network interfaces associated with the virtual machine.
     * @return builder
     */
    inline def networkInterfaces(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.NetworkInterfaceArgs.Builder]*):
        com.pulumi.azurenative.connectedvmwarevsphere.inputs.NetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.NetworkInterfaceArgs.builder
      builder.networkInterfaces(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.inputs.OsProfileArgs.Builder)
    /**
     * @param linuxConfiguration Specifies the linux configuration for update management.
     * @return builder
     */
    inline def linuxConfiguration(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.OsProfileLinuxConfigurationArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.inputs.OsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.OsProfileLinuxConfigurationArgs.builder
      builder.linuxConfiguration(args(argsBuilder).build)

    /**
     * @param windowsConfiguration Specifies the windows configuration for update management.
     * @return builder
     */
    inline def windowsConfiguration(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.OsProfileWindowsConfigurationArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.inputs.OsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.OsProfileWindowsConfigurationArgs.builder
      builder.windowsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.inputs.OsProfileForVMInstanceArgs.Builder)
    /**
     * @param windowsConfiguration Windows Configuration.
     * @return builder
     */
    inline def windowsConfiguration(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.WindowsConfigurationArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.inputs.OsProfileForVMInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.WindowsConfigurationArgs.builder
      builder.windowsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.inputs.SecurityProfileArgs.Builder)
    /**
     * @param uefiSettings Specifies the security settings like secure boot used while creating the virtual machine.
     * @return builder
     */
    inline def uefiSettings(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.UefiSettingsArgs.Builder]):
        com.pulumi.azurenative.connectedvmwarevsphere.inputs.SecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.UefiSettingsArgs.builder
      builder.uefiSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedvmwarevsphere.inputs.StorageProfileArgs.Builder)
    /**
     * @param disks Gets or sets the list of virtual disks associated with the virtual machine.
     * @return builder
     */
    inline def disks(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.VirtualDiskArgs.Builder]*):
        com.pulumi.azurenative.connectedvmwarevsphere.inputs.StorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.VirtualDiskArgs.builder
      builder.disks(args.map(_(argsBuilder).build)*)
