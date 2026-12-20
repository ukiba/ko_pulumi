package org.ukiba.ko_pulumi
package azurenative

object computebulkactions_ext:
  extension (builder: com.pulumi.azurenative.computebulkactions.BulkActionArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.BulkActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param plan Details of the resource plan.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.BulkActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.LaunchBulkInstancesOperationPropertiesArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.BulkActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.LaunchBulkInstancesOperationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.ApplicationProfileArgs.Builder)
    /**
     * @param galleryApplications Specifies the gallery applications that should be made available to the VM
     * @return builder
     */
    inline def galleryApplications(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VMGalleryApplicationArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.ApplicationProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VMGalleryApplicationArgs.builder
      builder.galleryApplications(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.CapacityReservationProfileArgs.Builder)
    /**
     * @param capacityReservationGroup Specifies the capacity reservation group resource id that should be used for allocating the virtual machine provided enough capacity has been reserved. Please refer to https://aka.ms/CapacityReservation for more details.
     * @return builder
     */
    inline def capacityReservationGroup(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.CapacityReservationProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.builder
      builder.capacityReservationGroup(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.ComputeProfileArgs.Builder)
    /**
     * @param extensions Virtual Machine Extensions Array to be specified according to &#34;specification/compute/resource-manager/Microsoft.Compute/ComputeRP/stable/{computeApiVersion}/virtualMachine.json#/definitions/VirtualMachineExtension&#34;
     * @return builder
     */
    inline def extensions(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineExtensionArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.ComputeProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineExtensionArgs.builder
      builder.extensions(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualMachineProfile Base Virtual Machine Profile Properties to be specified according to &#34;specification/compute/resource-manager/Microsoft.Compute/ComputeRP/stable/{computeApiVersion}/virtualMachine.json#/definitions/VirtualMachineProperties&#34;
     * @return builder
     */
    inline def virtualMachineProfile(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineProfileArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.ComputeProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineProfileArgs.builder
      builder.virtualMachineProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.DataDiskArgs.Builder)
    /**
     * @param image The source user image virtual hard disk. The virtual hard disk will be copied before being attached to the virtual machine. If SourceImage is provided, the destination virtual hard drive must not exist.
     * @return builder
     */
    inline def image(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualHardDiskArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.DataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualHardDiskArgs.builder
      builder.image(args(argsBuilder).build)

    /**
     * @param managedDisk The managed disk parameters.
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.ManagedDiskParametersArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.DataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.ManagedDiskParametersArgs.builder
      builder.managedDisk(args(argsBuilder).build)

    /**
     * @param sourceResource The source resource identifier. It can be a snapshot, or disk restore point from which to create a disk.
     * @return builder
     */
    inline def sourceResource(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.ApiEntityReferenceArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.DataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.ApiEntityReferenceArgs.builder
      builder.sourceResource(args(argsBuilder).build)

    /**
     * @param vhd The virtual hard disk.
     * @return builder
     */
    inline def vhd(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualHardDiskArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.DataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualHardDiskArgs.builder
      builder.vhd(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.DiagnosticsProfileArgs.Builder)
    /**
     * @param bootDiagnostics Boot Diagnostics is a debugging feature which allows you to view Console Output and Screenshot to diagnose VM status. **NOTE**: If storageUri is being specified then ensure that the storage account is in the same region and subscription as the VM. You can easily view the output of your console log. Azure also enables you to see a screenshot of the VM from the hypervisor.
     * @return builder
     */
    inline def bootDiagnostics(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.BootDiagnosticsArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.DiagnosticsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.BootDiagnosticsArgs.builder
      builder.bootDiagnostics(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.DiskEncryptionSettingsArgs.Builder)
    /**
     * @param diskEncryptionKey Specifies the location of the disk encryption key, which is a Key Vault Secret.
     * @return builder
     */
    inline def diskEncryptionKey(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.KeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.DiskEncryptionSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.KeyVaultSecretReferenceArgs.builder
      builder.diskEncryptionKey(args(argsBuilder).build)

    /**
     * @param keyEncryptionKey Specifies the location of the key encryption key in Key Vault.
     * @return builder
     */
    inline def keyEncryptionKey(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.KeyVaultKeyReferenceArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.DiskEncryptionSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.KeyVaultKeyReferenceArgs.builder
      builder.keyEncryptionKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.KeyVaultKeyReferenceArgs.Builder)
    /**
     * @param sourceVault The relative URL of the Key Vault containing the key.
     * @return builder
     */
    inline def sourceVault(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.KeyVaultKeyReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.builder
      builder.sourceVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.KeyVaultSecretReferenceArgs.Builder)
    /**
     * @param sourceVault The relative URL of the Key Vault containing the secret.
     * @return builder
     */
    inline def sourceVault(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.KeyVaultSecretReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.builder
      builder.sourceVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.LaunchBulkInstancesOperationPropertiesArgs.Builder)
    /**
     * @param computeProfile Compute Profile to configure the Virtual Machines.
     * @return builder
     */
    inline def computeProfile(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.ComputeProfileArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.LaunchBulkInstancesOperationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.ComputeProfileArgs.builder
      builder.computeProfile(args(argsBuilder).build)

    /**
     * @param priorityProfile Configuration Options for Regular or Spot instances in LaunchBulkInstancesOperation.
     * @return builder
     */
    inline def priorityProfile(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.PriorityProfileArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.LaunchBulkInstancesOperationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.PriorityProfileArgs.builder
      builder.priorityProfile(args(argsBuilder).build)

    /**
     * @param retryPolicy Retry policy the user can pass
     * @return builder
     */
    inline def retryPolicy(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.RetryPolicyArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.LaunchBulkInstancesOperationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.RetryPolicyArgs.builder
      builder.retryPolicy(args(argsBuilder).build)

    /**
     * @param vmAttributes Attributes to launch instances.
     * @return builder
     */
    inline def vmAttributes(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VMAttributesArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.LaunchBulkInstancesOperationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VMAttributesArgs.builder
      builder.vmAttributes(args(argsBuilder).build)

    /**
     * @param vmSizesProfile List of VM sizes supported for LaunchBulkInstancesOperation
     * @return builder
     */
    inline def vmSizesProfile(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VmSizeProfileArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.LaunchBulkInstancesOperationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VmSizeProfileArgs.builder
      builder.vmSizesProfile(args.map(_(argsBuilder).build)*)

    /**
     * @param zoneAllocationPolicy Zone Allocation Policy for launching instances.
     * @return builder
     */
    inline def zoneAllocationPolicy(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.ZoneAllocationPolicyArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.LaunchBulkInstancesOperationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.ZoneAllocationPolicyArgs.builder
      builder.zoneAllocationPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.LinuxConfigurationArgs.Builder)
    /**
     * @param patchSettings [Preview Feature] Specifies settings related to VM Guest Patching on Linux.
     * @return builder
     */
    inline def patchSettings(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.LinuxPatchSettingsArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.LinuxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.LinuxPatchSettingsArgs.builder
      builder.patchSettings(args(argsBuilder).build)

    /**
     * @param ssh Specifies the ssh key configuration for a Linux OS.
     * @return builder
     */
    inline def ssh(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.SshConfigurationArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.LinuxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.SshConfigurationArgs.builder
      builder.ssh(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.LinuxPatchSettingsArgs.Builder)
    /**
     * @param automaticByPlatformSettings Specifies additional settings for patch mode AutomaticByPlatform in VM Guest Patching on Linux.
     * @return builder
     */
    inline def automaticByPlatformSettings(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.LinuxVMGuestPatchAutomaticByPlatformSettingsArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.LinuxPatchSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.LinuxVMGuestPatchAutomaticByPlatformSettingsArgs.builder
      builder.automaticByPlatformSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.ManagedDiskParametersArgs.Builder)
    /**
     * @param diskEncryptionSet Specifies the customer managed disk encryption set resource id for the managed disk.
     * @return builder
     */
    inline def diskEncryptionSet(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.DiskEncryptionSetParametersArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.ManagedDiskParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.DiskEncryptionSetParametersArgs.builder
      builder.diskEncryptionSet(args(argsBuilder).build)

    /**
     * @param securityProfile Specifies the security profile for the managed disk.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VMDiskSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.ManagedDiskParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VMDiskSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.NetworkInterfaceReferenceArgs.Builder)
    /**
     * @param properties Describes a network interface reference properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.NetworkInterfaceReferencePropertiesArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.NetworkInterfaceReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.NetworkInterfaceReferencePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.NetworkProfileArgs.Builder)
    /**
     * @param networkInterfaceConfigurations Specifies the networking configurations that will be used to create the virtual machine networking resources.
     * @return builder
     */
    inline def networkInterfaceConfigurations(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceConfigurationArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.NetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceConfigurationArgs.builder
      builder.networkInterfaceConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param networkInterfaces Specifies the list of resource Ids for the network interfaces associated with the virtual machine.
     * @return builder
     */
    inline def networkInterfaces(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.NetworkInterfaceReferenceArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.NetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.NetworkInterfaceReferenceArgs.builder
      builder.networkInterfaces(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.OSDiskArgs.Builder)
    /**
     * @param diffDiskSettings Specifies the ephemeral Disk Settings for the operating system disk used by the virtual machine.
     * @return builder
     */
    inline def diffDiskSettings(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.DiffDiskSettingsArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.OSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.DiffDiskSettingsArgs.builder
      builder.diffDiskSettings(args(argsBuilder).build)

    /**
     * @param encryptionSettings Specifies the encryption settings for the OS Disk. Minimum compute api-version: 2015-06-15.
     * @return builder
     */
    inline def encryptionSettings(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.DiskEncryptionSettingsArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.OSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.DiskEncryptionSettingsArgs.builder
      builder.encryptionSettings(args(argsBuilder).build)

    /**
     * @param image The source user image virtual hard disk. The virtual hard disk will be copied before being attached to the virtual machine. If SourceImage is provided, the destination virtual hard drive must not exist.
     * @return builder
     */
    inline def image(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualHardDiskArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.OSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualHardDiskArgs.builder
      builder.image(args(argsBuilder).build)

    /**
     * @param managedDisk The managed disk parameters.
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.ManagedDiskParametersArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.OSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.ManagedDiskParametersArgs.builder
      builder.managedDisk(args(argsBuilder).build)

    /**
     * @param vhd The virtual hard disk.
     * @return builder
     */
    inline def vhd(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualHardDiskArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.OSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualHardDiskArgs.builder
      builder.vhd(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.OSProfileArgs.Builder)
    /**
     * @param linuxConfiguration Specifies the Linux operating system settings on the virtual machine. For a list of supported Linux distributions, see [Linux on Azure-Endorsed Distributions](https://docs.microsoft.com/azure/virtual-machines/linux/endorsed-distros).
     * @return builder
     */
    inline def linuxConfiguration(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.LinuxConfigurationArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.OSProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.LinuxConfigurationArgs.builder
      builder.linuxConfiguration(args(argsBuilder).build)

    /**
     * @param secrets Specifies set of certificates that should be installed onto the virtual machine. To install certificates on a virtual machine it is recommended to use the [Azure Key Vault virtual machine extension for Linux](https://docs.microsoft.com/azure/virtual-machines/extensions/key-vault-linux) or the [Azure Key Vault virtual machine extension for Windows](https://docs.microsoft.com/azure/virtual-machines/extensions/key-vault-windows).
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VaultSecretGroupArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.OSProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VaultSecretGroupArgs.builder
      builder.secrets(args.map(_(argsBuilder).build)*)

    /**
     * @param windowsConfiguration Specifies Windows operating system settings on the virtual machine.
     * @return builder
     */
    inline def windowsConfiguration(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.WindowsConfigurationArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.OSProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.WindowsConfigurationArgs.builder
      builder.windowsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.PatchSettingsArgs.Builder)
    /**
     * @param automaticByPlatformSettings Specifies additional settings for patch mode AutomaticByPlatform in VM Guest Patching on Windows.
     * @return builder
     */
    inline def automaticByPlatformSettings(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.WindowsVMGuestPatchAutomaticByPlatformSettingsArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.PatchSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.WindowsVMGuestPatchAutomaticByPlatformSettingsArgs.builder
      builder.automaticByPlatformSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.ProxyAgentSettingsArgs.Builder)
    /**
     * @param imds Specifies the IMDS endpoint settings while creating the virtual machine or virtual machine scale set. Minimum api-version: 2024-03-01.
     * @return builder
     */
    inline def imds(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.HostEndpointSettingsArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.ProxyAgentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.HostEndpointSettingsArgs.builder
      builder.imds(args(argsBuilder).build)

    /**
     * @param wireServer Specifies the Wire Server endpoint settings while creating the virtual machine or virtual machine scale set. Minimum api-version: 2024-03-01.
     * @return builder
     */
    inline def wireServer(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.HostEndpointSettingsArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.ProxyAgentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.HostEndpointSettingsArgs.builder
      builder.wireServer(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsAdditionalPublishingTargetsArgs.Builder)
    /**
     * @param eventGridAndResourceGraph The configuration parameters used while creating eventGridAndResourceGraph Scheduled Event setting.
     * @return builder
     */
    inline def eventGridAndResourceGraph(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.EventGridAndResourceGraphArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsAdditionalPublishingTargetsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.EventGridAndResourceGraphArgs.builder
      builder.eventGridAndResourceGraph(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsPolicyArgs.Builder)
    /**
     * @param allInstancesDown The configuration parameters used while creating AllInstancesDown scheduled event setting creation.
     * @return builder
     */
    inline def allInstancesDown(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.AllInstancesDownArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.AllInstancesDownArgs.builder
      builder.allInstancesDown(args(argsBuilder).build)

    /**
     * @param scheduledEventsAdditionalPublishingTargets The configuration parameters used while publishing scheduledEventsAdditionalPublishingTargets.
     * @return builder
     */
    inline def scheduledEventsAdditionalPublishingTargets(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsAdditionalPublishingTargetsArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsAdditionalPublishingTargetsArgs.builder
      builder.scheduledEventsAdditionalPublishingTargets(args(argsBuilder).build)

    /**
     * @param userInitiatedReboot The configuration parameters used while creating userInitiatedReboot scheduled event setting creation.
     * @return builder
     */
    inline def userInitiatedReboot(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.UserInitiatedRebootArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.UserInitiatedRebootArgs.builder
      builder.userInitiatedReboot(args(argsBuilder).build)

    /**
     * @param userInitiatedRedeploy The configuration parameters used while creating userInitiatedRedeploy scheduled event setting creation.
     * @return builder
     */
    inline def userInitiatedRedeploy(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.UserInitiatedRedeployArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.UserInitiatedRedeployArgs.builder
      builder.userInitiatedRedeploy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsProfileArgs.Builder)
    /**
     * @param osImageNotificationProfile Specifies OS Image Scheduled Event related configurations.
     * @return builder
     */
    inline def osImageNotificationProfile(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.OSImageNotificationProfileArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.OSImageNotificationProfileArgs.builder
      builder.osImageNotificationProfile(args(argsBuilder).build)

    /**
     * @param terminateNotificationProfile Specifies Terminate Scheduled Event related configurations.
     * @return builder
     */
    inline def terminateNotificationProfile(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.TerminateNotificationProfileArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.TerminateNotificationProfileArgs.builder
      builder.terminateNotificationProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.SecurityProfileArgs.Builder)
    /**
     * @param encryptionIdentity Specifies the Managed Identity used by ADE to get access token for keyvault operations.
     * @return builder
     */
    inline def encryptionIdentity(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.EncryptionIdentityArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.SecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.EncryptionIdentityArgs.builder
      builder.encryptionIdentity(args(argsBuilder).build)

    /**
     * @param proxyAgentSettings Specifies ProxyAgent settings while creating the virtual machine. Minimum compute api-version: 2023-09-01.
     * @return builder
     */
    inline def proxyAgentSettings(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.ProxyAgentSettingsArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.SecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.ProxyAgentSettingsArgs.builder
      builder.proxyAgentSettings(args(argsBuilder).build)

    /**
     * @param uefiSettings Specifies the security settings like secure boot and vTPM used while creating the virtual machine. Minimum compute api-version: 2020-12-01.
     * @return builder
     */
    inline def uefiSettings(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.UefiSettingsArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.SecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.UefiSettingsArgs.builder
      builder.uefiSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.SshConfigurationArgs.Builder)
    /**
     * @param publicKeys The list of SSH public keys used to authenticate with linux based VMs.
     * @return builder
     */
    inline def publicKeys(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.SshPublicKeyArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.SshConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.SshPublicKeyArgs.builder
      builder.publicKeys(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.StorageProfileArgs.Builder)
    /**
     * @param dataDisks Specifies the parameters that are used to add a data disk to a virtual machine. For more information about disks, see [About disks and VHDs for Azure virtual machines](https://docs.microsoft.com/azure/virtual-machines/managed-disks-overview).
     * @return builder
     */
    inline def dataDisks(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.DataDiskArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.StorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.DataDiskArgs.builder
      builder.dataDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param imageReference Specifies information about the image to use. You can specify information about platform images, marketplace images, or virtual machine images. This element is required when you want to use a platform image, marketplace image, or virtual machine image, but is not used in other creation operations.
     * @return builder
     */
    inline def imageReference(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.ImageReferenceArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.StorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.ImageReferenceArgs.builder
      builder.imageReference(args(argsBuilder).build)

    /**
     * @param osDisk Specifies information about the operating system disk used by the virtual machine. For more information about disks, see [About disks and VHDs for Azure virtual machines](https://docs.microsoft.com/azure/virtual-machines/managed-disks-overview).
     * @return builder
     */
    inline def osDisk(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.OSDiskArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.StorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.OSDiskArgs.builder
      builder.osDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.VMAttributesArgs.Builder)
    /**
     * @param acceleratorCount The range of accelerator count specified from min to max. Optional parameter. Either Min or Max is required if specified.
     * acceleratorSupport should be set to &#34;Included&#34; or &#34;Required&#34; to use this VMAttribute.
     * If acceleratorSupport is &#34;Excluded&#34;, this VMAttribute can not be used.
     * @return builder
     */
    inline def acceleratorCount(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxIntegerArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxIntegerArgs.builder
      builder.acceleratorCount(args(argsBuilder).build)

    /**
     * @param dataDiskCount The range of data disk count specified from Min to Max. Optional parameter. Either Min or Max is required if specified.
     * @return builder
     */
    inline def dataDiskCount(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxIntegerArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxIntegerArgs.builder
      builder.dataDiskCount(args(argsBuilder).build)

    /**
     * @param localStorageInGiB LocalStorageSupport should be set to &#34;Included&#34; or &#34;Required&#34; to use this VMAttribute.
     * If localStorageSupport is &#34;Excluded&#34;, this VMAttribute can not be used.
     * @return builder
     */
    inline def localStorageInGiB(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxDoubleArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxDoubleArgs.builder
      builder.localStorageInGiB(args(argsBuilder).build)

    /**
     * @param memoryInGiB The range of memory specified from Min to Max. Must be specified if VMAttributes are specified, either Min or Max is required if specified.
     * @return builder
     */
    inline def memoryInGiB(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxDoubleArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxDoubleArgs.builder
      builder.memoryInGiB(args(argsBuilder).build)

    /**
     * @param memoryInGiBPerVCpu The range of memory in GiB per vCPU specified from min to max. Optional parameter. Either Min or Max is required if specified.
     * @return builder
     */
    inline def memoryInGiBPerVCpu(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxDoubleArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxDoubleArgs.builder
      builder.memoryInGiBPerVCpu(args(argsBuilder).build)

    /**
     * @param networkBandwidthInMbps The range of network bandwidth in Mbps specified from Min to Max. Optional parameter. Either Min or Max is required if specified.
     * @return builder
     */
    inline def networkBandwidthInMbps(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxDoubleArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxDoubleArgs.builder
      builder.networkBandwidthInMbps(args(argsBuilder).build)

    /**
     * @param networkInterfaceCount The range of network interface count specified from Min to Max. Optional parameter. Either Min or Max is required if specified.
     * @return builder
     */
    inline def networkInterfaceCount(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxIntegerArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxIntegerArgs.builder
      builder.networkInterfaceCount(args(argsBuilder).build)

    /**
     * @param rdmaNetworkInterfaceCount The range of RDMA (Remote Direct Memory Access) network interface count specified from Min to Max. Optional parameter. Either Min or Max is required if specified.
     * rdmaSupport should be set to &#34;Included&#34; or &#34;Required&#34; to use this VMAttribute.
     * If rdmaSupport is &#34;Excluded&#34;, this VMAttribute can not be used.
     * @return builder
     */
    inline def rdmaNetworkInterfaceCount(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxIntegerArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxIntegerArgs.builder
      builder.rdmaNetworkInterfaceCount(args(argsBuilder).build)

    /**
     * @param vCpuCount The range of vCpuCount specified from Min to Max. Must be specified if VMAttributes are specified, either Min or Max is required if specified.
     * @return builder
     */
    inline def vCpuCount(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxIntegerArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VMAttributeMinMaxIntegerArgs.builder
      builder.vCpuCount(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.VMDiskSecurityProfileArgs.Builder)
    /**
     * @param diskEncryptionSet Specifies the customer managed disk encryption set resource id for the managed disk that is used for Customer Managed Key encrypted ConfidentialVM OS Disk and VMGuest blob.
     * @return builder
     */
    inline def diskEncryptionSet(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.DiskEncryptionSetParametersArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VMDiskSecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.DiskEncryptionSetParametersArgs.builder
      builder.diskEncryptionSet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.VaultSecretGroupArgs.Builder)
    /**
     * @param sourceVault The relative URL of the Key Vault containing all of the certificates in VaultCertificates.
     * @return builder
     */
    inline def sourceVault(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VaultSecretGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.builder
      builder.sourceVault(args(argsBuilder).build)

    /**
     * @param vaultCertificates The list of key vault references in SourceVault which contain certificates.
     * @return builder
     */
    inline def vaultCertificates(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VaultCertificateArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.VaultSecretGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VaultCertificateArgs.builder
      builder.vaultCertificates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineExtensionArgs.Builder)
    /**
     * @param properties Properties of the virtual machine extension.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineExtensionPropertiesArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineExtensionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineExtensionPropertiesArgs.Builder)
    /**
     * @param protectedSettingsFromKeyVault The extensions protected settings that are passed by reference, and consumed from key vault
     * @return builder
     */
    inline def protectedSettingsFromKeyVault(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.KeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineExtensionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.KeyVaultSecretReferenceArgs.builder
      builder.protectedSettingsFromKeyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceConfigurationArgs.Builder)
    /**
     * @param properties Describes a virtual machine network profile&#39;s IP configuration.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceConfigurationPropertiesArgs.Builder)
    /**
     * @param dnsSettings The dns settings to be applied on the network interfaces.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceDnsSettingsConfigurationArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceDnsSettingsConfigurationArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param dscpConfiguration The DSCP configuration for the network interface.
     * @return builder
     */
    inline def dscpConfiguration(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.builder
      builder.dscpConfiguration(args(argsBuilder).build)

    /**
     * @param ipConfigurations Specifies the IP configurations of the network interface.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceIPConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param networkSecurityGroup The network security group.
     * @return builder
     */
    inline def networkSecurityGroup(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.builder
      builder.networkSecurityGroup(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceIPConfigurationArgs.Builder)
    /**
     * @param properties Describes a virtual machine network interface IP configuration properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceIPConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceIPConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceIPConfigurationPropertiesArgs.Builder)
    /**
     * @param applicationGatewayBackendAddressPools Specifies an array of references to backend address pools of application gateways. A virtual machine can reference backend address pools of multiple application gateways. Multiple virtual machines cannot use the same application gateway.
     * @return builder
     */
    inline def applicationGatewayBackendAddressPools(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceIPConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.builder
      builder.applicationGatewayBackendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param applicationSecurityGroups Specifies an array of references to application security group.
     * @return builder
     */
    inline def applicationSecurityGroups(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceIPConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.builder
      builder.applicationSecurityGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancerBackendAddressPools Specifies an array of references to backend address pools of load balancers. A virtual machine can reference backend address pools of one public and one internal load balancer. [Multiple virtual machines cannot use the same basic sku load balancer].
     * @return builder
     */
    inline def loadBalancerBackendAddressPools(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceIPConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.builder
      builder.loadBalancerBackendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIPAddressConfiguration The publicIPAddressConfiguration.
     * @return builder
     */
    inline def publicIPAddressConfiguration(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualMachinePublicIPAddressConfigurationArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceIPConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualMachinePublicIPAddressConfigurationArgs.builder
      builder.publicIPAddressConfiguration(args(argsBuilder).build)

    /**
     * @param subnet Specifies the identifier of the subnet.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineNetworkInterfaceIPConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineProfileArgs.Builder)
    /**
     * @param additionalCapabilities Specifies additional capabilities enabled or disabled on the virtual machine.
     * @return builder
     */
    inline def additionalCapabilities(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.AdditionalCapabilitiesArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.AdditionalCapabilitiesArgs.builder
      builder.additionalCapabilities(args(argsBuilder).build)

    /**
     * @param applicationProfile Specifies the gallery applications that should be made available to the VM.
     * @return builder
     */
    inline def applicationProfile(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.ApplicationProfileArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.ApplicationProfileArgs.builder
      builder.applicationProfile(args(argsBuilder).build)

    /**
     * @param capacityReservation Specifies information about the capacity reservation that is used to allocate virtual machine. Minimum compute api-version: 2021-04-01.
     * @return builder
     */
    inline def capacityReservation(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.CapacityReservationProfileArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.CapacityReservationProfileArgs.builder
      builder.capacityReservation(args(argsBuilder).build)

    /**
     * @param diagnosticsProfile Specifies the boot diagnostic settings state. Minimum compute api-version: 2015-06-15.
     * @return builder
     */
    inline def diagnosticsProfile(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.DiagnosticsProfileArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.DiagnosticsProfileArgs.builder
      builder.diagnosticsProfile(args(argsBuilder).build)

    /**
     * @param networkProfile Specifies the network interfaces of the virtual machine.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param osProfile Specifies the operating system settings used while creating the virtual machine. Some of the settings cannot be changed once VM is provisioned.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.OSProfileArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.OSProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param scheduledEventsPolicy Specifies Redeploy, Reboot and ScheduledEventsAdditionalPublishingTargets Scheduled Event related configurations for the virtual machine.
     * @return builder
     */
    inline def scheduledEventsPolicy(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsPolicyArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsPolicyArgs.builder
      builder.scheduledEventsPolicy(args(argsBuilder).build)

    /**
     * @param scheduledEventsProfile Specifies Scheduled Event related configurations.
     * @return builder
     */
    inline def scheduledEventsProfile(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsProfileArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.ScheduledEventsProfileArgs.builder
      builder.scheduledEventsProfile(args(argsBuilder).build)

    /**
     * @param securityProfile Specifies the Security related profile settings for the virtual machine.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.SecurityProfileArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.SecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param storageProfile Specifies the storage settings for the virtual machine disks.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.VirtualMachinePublicIPAddressConfigurationArgs.Builder)
    /**
     * @param properties Describes a virtual machines IP Configuration&#39;s PublicIPAddress configuration
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualMachinePublicIPAddressConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachinePublicIPAddressConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualMachinePublicIPAddressConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Describes the public IP Sku. It can only be set with OrchestrationMode as Flexible.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.PublicIPAddressSkuArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachinePublicIPAddressConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.PublicIPAddressSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.VirtualMachinePublicIPAddressConfigurationPropertiesArgs.Builder)
    /**
     * @param dnsSettings The dns settings to be applied on the publicIP addresses .
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualMachinePublicIPAddressDnsSettingsConfigurationArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachinePublicIPAddressConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualMachinePublicIPAddressDnsSettingsConfigurationArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param ipTags The list of IP tags associated with the public IP address.
     * @return builder
     */
    inline def ipTags(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineIpTagArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachinePublicIPAddressConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.VirtualMachineIpTagArgs.builder
      builder.ipTags(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIPPrefix The PublicIPPrefix from which to allocate publicIP addresses.
     * @return builder
     */
    inline def publicIPPrefix(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.VirtualMachinePublicIPAddressConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.SubResourceArgs.builder
      builder.publicIPPrefix(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.WinRMConfigurationArgs.Builder)
    /**
     * @param listeners The list of Windows Remote Management listeners
     * @return builder
     */
    inline def listeners(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.WinRMListenerArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.WinRMConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.WinRMListenerArgs.builder
      builder.listeners(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.WindowsConfigurationArgs.Builder)
    /**
     * @param additionalUnattendContent Specifies additional base-64 encoded XML formatted information that can be included in the Unattend.xml file, which is used by Windows Setup.
     * @return builder
     */
    inline def additionalUnattendContent(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.AdditionalUnattendContentArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.WindowsConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.AdditionalUnattendContentArgs.builder
      builder.additionalUnattendContent(args.map(_(argsBuilder).build)*)

    /**
     * @param patchSettings [Preview Feature] Specifies settings related to VM Guest Patching on Windows.
     * @return builder
     */
    inline def patchSettings(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.PatchSettingsArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.WindowsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.PatchSettingsArgs.builder
      builder.patchSettings(args(argsBuilder).build)

    /**
     * @param winRM Specifies the Windows Remote Management listeners. This enables remote Windows PowerShell.
     * @return builder
     */
    inline def winRM(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.WinRMConfigurationArgs.Builder]):
        com.pulumi.azurenative.computebulkactions.inputs.WindowsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.WinRMConfigurationArgs.builder
      builder.winRM(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computebulkactions.inputs.ZoneAllocationPolicyArgs.Builder)
    /**
     * @param zonePreferences Zone preferences, required when zone distribution strategy is Prioritized.
     * @return builder
     */
    inline def zonePreferences(args: Endofunction[com.pulumi.azurenative.computebulkactions.inputs.ZonePreferenceArgs.Builder]*):
        com.pulumi.azurenative.computebulkactions.inputs.ZoneAllocationPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computebulkactions.inputs.ZonePreferenceArgs.builder
      builder.zonePreferences(args.map(_(argsBuilder).build)*)
