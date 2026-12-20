package org.ukiba.ko_pulumi
package azurenative

object scvmm_ext:
  extension (builder: com.pulumi.azurenative.scvmm.AvailabilitySetArgs.Builder)
    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.scvmm.AvailabilitySetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scvmm.CloudArgs.Builder)
    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.scvmm.CloudArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scvmm.GuestAgentArgs.Builder)
    /**
     * @param credentials Username / Password Credentials to provision guest agent.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GuestCredentialArgs.Builder]):
        com.pulumi.azurenative.scvmm.GuestAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GuestCredentialArgs.builder
      builder.credentials(args(argsBuilder).build)

    /**
     * @param httpProxyConfig HTTP Proxy configuration for the VM.
     * @return builder
     */
    inline def httpProxyConfig(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.HttpProxyConfigurationArgs.Builder]):
        com.pulumi.azurenative.scvmm.GuestAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.HttpProxyConfigurationArgs.builder
      builder.httpProxyConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scvmm.VMInstanceGuestAgentArgs.Builder)
    /**
     * @param credentials Username / Password Credentials to provision guest agent.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GuestCredentialArgs.Builder]):
        com.pulumi.azurenative.scvmm.VMInstanceGuestAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GuestCredentialArgs.builder
      builder.credentials(args(argsBuilder).build)

    /**
     * @param httpProxyConfig HTTP Proxy configuration for the VM.
     * @return builder
     */
    inline def httpProxyConfig(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.HttpProxyConfigurationArgs.Builder]):
        com.pulumi.azurenative.scvmm.VMInstanceGuestAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.HttpProxyConfigurationArgs.builder
      builder.httpProxyConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scvmm.VirtualMachineArgs.Builder)
    /**
     * @param availabilitySets Availability Sets in vm.
     * @return builder
     */
    inline def availabilitySets(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.VirtualMachinePropertiesAvailabilitySetsArgs.Builder]*):
        com.pulumi.azurenative.scvmm.VirtualMachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.scvmm.inputs.VirtualMachinePropertiesAvailabilitySetsArgs.builder
      builder.availabilitySets(args.map(_(argsBuilder).build)*)

    /**
     * @param checkpoints Checkpoints in the vm.
     * @return builder
     */
    inline def checkpoints(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.CheckpointArgs.Builder]*):
        com.pulumi.azurenative.scvmm.VirtualMachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.scvmm.inputs.CheckpointArgs.builder
      builder.checkpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param guestAgentProfile Guest agent status properties.
     * @return builder
     */
    inline def guestAgentProfile(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GuestAgentProfileArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GuestAgentProfileArgs.builder
      builder.guestAgentProfile(args(argsBuilder).build)

    /**
     * @param hardwareProfile Hardware properties.
     * @return builder
     */
    inline def hardwareProfile(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.HardwareProfileArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.HardwareProfileArgs.builder
      builder.hardwareProfile(args(argsBuilder).build)

    /**
     * @param identity The identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkProfile Network properties.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param osProfile OS properties.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.OsProfileArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.OsProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param storageProfile Storage properties.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scvmm.VirtualMachineInstanceArgs.Builder)
    /**
     * @param availabilitySets Availability Sets in vm.
     * @return builder
     */
    inline def availabilitySets(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.VirtualMachineInstancePropertiesAvailabilitySetsArgs.Builder]*):
        com.pulumi.azurenative.scvmm.VirtualMachineInstanceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.scvmm.inputs.VirtualMachineInstancePropertiesAvailabilitySetsArgs.builder
      builder.availabilitySets(args.map(_(argsBuilder).build)*)

    /**
     * @param extendedLocation Gets or sets the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param hardwareProfile Hardware properties.
     * @return builder
     */
    inline def hardwareProfile(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.HardwareProfileArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.HardwareProfileArgs.builder
      builder.hardwareProfile(args(argsBuilder).build)

    /**
     * @param infrastructureProfile Gets the infrastructure profile.
     * @return builder
     */
    inline def infrastructureProfile(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.InfrastructureProfileArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.InfrastructureProfileArgs.builder
      builder.infrastructureProfile(args(argsBuilder).build)

    /**
     * @param networkProfile Network properties.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param osProfile OS properties.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.OsProfileForVMInstanceArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.OsProfileForVMInstanceArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param storageProfile Storage properties.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualMachineInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scvmm.VirtualMachineTemplateArgs.Builder)
    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualMachineTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scvmm.VirtualNetworkArgs.Builder)
    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.scvmm.VirtualNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scvmm.VmmServerArgs.Builder)
    /**
     * @param credentials Credentials to connect to VMMServer.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.VMMServerPropertiesCredentialsArgs.Builder]):
        com.pulumi.azurenative.scvmm.VmmServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.VMMServerPropertiesCredentialsArgs.builder
      builder.credentials(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.scvmm.VmmServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scvmm.inputs.InfrastructureProfileArgs.Builder)
    /**
     * @param checkpoints Checkpoints in the vm.
     * @return builder
     */
    inline def checkpoints(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.CheckpointArgs.Builder]*):
        com.pulumi.azurenative.scvmm.inputs.InfrastructureProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.scvmm.inputs.CheckpointArgs.builder
      builder.checkpoints(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.scvmm.inputs.NetworkProfileArgs.Builder)
    /**
     * @param networkInterfaces Gets or sets the list of network interfaces associated with the virtual machine.
     * @return builder
     */
    inline def networkInterfaces(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.NetworkInterfacesArgs.Builder]*):
        com.pulumi.azurenative.scvmm.inputs.NetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.scvmm.inputs.NetworkInterfacesArgs.builder
      builder.networkInterfaces(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.scvmm.inputs.StorageProfileArgs.Builder)
    /**
     * @param disks Gets or sets the list of virtual disks associated with the virtual machine.
     * @return builder
     */
    inline def disks(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.VirtualDiskArgs.Builder]*):
        com.pulumi.azurenative.scvmm.inputs.StorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.scvmm.inputs.VirtualDiskArgs.builder
      builder.disks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.scvmm.inputs.VirtualDiskArgs.Builder)
    /**
     * @param storageQoSPolicy The QoS policy for the disk.
     * @return builder
     */
    inline def storageQoSPolicy(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.StorageQoSPolicyDetailsArgs.Builder]):
        com.pulumi.azurenative.scvmm.inputs.VirtualDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.StorageQoSPolicyDetailsArgs.builder
      builder.storageQoSPolicy(args(argsBuilder).build)
