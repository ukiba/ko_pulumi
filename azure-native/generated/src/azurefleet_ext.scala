package org.ukiba.ko_pulumi
package azurenative

object azurefleet_ext:
  extension (builder: com.pulumi.azurenative.azurefleet.FleetArgs.Builder)
    /**
     * @param additionalLocationsProfile Represents the configuration for additional locations where Fleet resources may be deployed.
     * @return builder
     */
    inline def additionalLocationsProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.AdditionalLocationsProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.FleetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.AdditionalLocationsProfileArgs.builder
      builder.additionalLocationsProfile(args(argsBuilder).build)

    /**
     * @param computeProfile Compute Profile to use for running user&#39;s workloads.
     * @return builder
     */
    inline def computeProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.ComputeProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.FleetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.ComputeProfileArgs.builder
      builder.computeProfile(args(argsBuilder).build)

    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.azurefleet.FleetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param plan Details of the resource plan.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.azurefleet.FleetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param regularPriorityProfile Configuration Options for Regular instances in Compute Fleet.
     * @return builder
     */
    inline def regularPriorityProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.RegularPriorityProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.FleetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.RegularPriorityProfileArgs.builder
      builder.regularPriorityProfile(args(argsBuilder).build)

    /**
     * @param spotPriorityProfile Configuration Options for Spot instances in Compute Fleet.
     * @return builder
     */
    inline def spotPriorityProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.SpotPriorityProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.FleetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.SpotPriorityProfileArgs.builder
      builder.spotPriorityProfile(args(argsBuilder).build)

    /**
     * @param vmAttributes Attribute based Fleet.
     * @return builder
     */
    inline def vmAttributes(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VMAttributesArgs.Builder]):
        com.pulumi.azurenative.azurefleet.FleetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VMAttributesArgs.builder
      builder.vmAttributes(args(argsBuilder).build)

    /**
     * @param vmSizesProfile List of VM sizes supported for Compute Fleet
     * @return builder
     */
    inline def vmSizesProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VmSizeProfileArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.FleetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VmSizeProfileArgs.builder
      builder.vmSizesProfile(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.AdditionalLocationsProfileArgs.Builder)
    /**
     * @param locationProfiles The list of location profiles.
     * @return builder
     */
    inline def locationProfiles(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.LocationProfileArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.AdditionalLocationsProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.LocationProfileArgs.builder
      builder.locationProfiles(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.ApplicationProfileArgs.Builder)
    /**
     * @param galleryApplications Specifies the gallery applications that should be made available to the VM/VMSS
     * @return builder
     */
    inline def galleryApplications(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VMGalleryApplicationArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.ApplicationProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VMGalleryApplicationArgs.builder
      builder.galleryApplications(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder)
    /**
     * @param applicationProfile Specifies the gallery applications that should be made available to the VM/VMSS
     * @return builder
     */
    inline def applicationProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.ApplicationProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.ApplicationProfileArgs.builder
      builder.applicationProfile(args(argsBuilder).build)

    /**
     * @param capacityReservation Specifies the capacity reservation related details of a scale set. Minimum
     * api-version: 2021-04-01.
     * @return builder
     */
    inline def capacityReservation(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.CapacityReservationProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.CapacityReservationProfileArgs.builder
      builder.capacityReservation(args(argsBuilder).build)

    /**
     * @param diagnosticsProfile Specifies the boot diagnostic settings state.
     * @return builder
     */
    inline def diagnosticsProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.DiagnosticsProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.DiagnosticsProfileArgs.builder
      builder.diagnosticsProfile(args(argsBuilder).build)

    /**
     * @param extensionProfile Specifies a collection of settings for extensions installed on virtual machines
     * in the scale set.
     * @return builder
     */
    inline def extensionProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetExtensionProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetExtensionProfileArgs.builder
      builder.extensionProfile(args(argsBuilder).build)

    /**
     * @param hardwareProfile Specifies the hardware profile related details of a scale set. Minimum
     * api-version: 2021-11-01.
     * @return builder
     */
    inline def hardwareProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetHardwareProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetHardwareProfileArgs.builder
      builder.hardwareProfile(args(argsBuilder).build)

    /**
     * @param networkProfile Specifies properties of the network interfaces of the virtual machines in the
     * scale set.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param osProfile Specifies the operating system settings for the virtual machines in the scale
     * set.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetOSProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetOSProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param scheduledEventsProfile Specifies Scheduled Event related configurations.
     * @return builder
     */
    inline def scheduledEventsProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.ScheduledEventsProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.ScheduledEventsProfileArgs.builder
      builder.scheduledEventsProfile(args(argsBuilder).build)

    /**
     * @param securityPostureReference Specifies the security posture to be used for all virtual machines in the scale
     * set. Minimum api-version: 2023-03-01
     * @return builder
     */
    inline def securityPostureReference(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.SecurityPostureReferenceArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.SecurityPostureReferenceArgs.builder
      builder.securityPostureReference(args(argsBuilder).build)

    /**
     * @param securityProfile Specifies the Security related profile settings for the virtual machines in the
     * scale set.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.SecurityProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.SecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param serviceArtifactReference Specifies the service artifact reference id used to set same image version for
     * all virtual machines in the scale set when using &#39;latest&#39; image version.
     * Minimum api-version: 2022-11-01
     * @return builder
     */
    inline def serviceArtifactReference(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.ServiceArtifactReferenceArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.ServiceArtifactReferenceArgs.builder
      builder.serviceArtifactReference(args(argsBuilder).build)

    /**
     * @param storageProfile Specifies the storage settings for the virtual machine disks.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetStorageProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetStorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.CapacityReservationProfileArgs.Builder)
    /**
     * @param capacityReservationGroup Specifies the capacity reservation group resource id that should be used for
     * allocating the virtual machine or scaleset vm instances provided enough
     * capacity has been reserved. Please refer to https://aka.ms/CapacityReservation
     * for more details.
     * @return builder
     */
    inline def capacityReservationGroup(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.CapacityReservationProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.builder
      builder.capacityReservationGroup(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.ComputeProfileArgs.Builder)
    /**
     * @param additionalVirtualMachineCapabilities Specifies VMSS and VM API entity models support two additional capabilities as of today: ultraSSDEnabled and hibernationEnabled.
     * ultraSSDEnabled: Enables UltraSSD_LRS storage account type on the VMSS VMs.
     * hibernationEnabled: Enables the hibernation capability on the VMSS VMs.
     * Default value is null if not specified. This property cannot be updated once set.
     * @return builder
     */
    inline def additionalVirtualMachineCapabilities(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.AdditionalCapabilitiesArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.ComputeProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.AdditionalCapabilitiesArgs.builder
      builder.additionalVirtualMachineCapabilities(args(argsBuilder).build)

    /**
     * @param baseVirtualMachineProfile Base Virtual Machine Profile Properties to be specified according to &#34;specification/compute/resource-manager/Microsoft.Compute/ComputeRP/stable/{computeApiVersion}/virtualMachineScaleSet.json#/definitions/VirtualMachineScaleSetVMProfile&#34;
     * @return builder
     */
    inline def baseVirtualMachineProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.ComputeProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.builder
      builder.baseVirtualMachineProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.DiagnosticsProfileArgs.Builder)
    /**
     * @param bootDiagnostics Boot Diagnostics is a debugging feature which allows you to view Console Output
     * and Screenshot to diagnose VM status. **NOTE**: If storageUri is being
     * specified then ensure that the storage account is in the same region and
     * subscription as the VM. You can easily view the output of your console log.
     * Azure also enables you to see a screenshot of the VM from the hypervisor.
     * @return builder
     */
    inline def bootDiagnostics(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.BootDiagnosticsArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.DiagnosticsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.BootDiagnosticsArgs.builder
      builder.bootDiagnostics(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.KeyVaultSecretReferenceArgs.Builder)
    /**
     * @param sourceVault The relative URL of the Key Vault containing the secret.
     * @return builder
     */
    inline def sourceVault(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.KeyVaultSecretReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.builder
      builder.sourceVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.LinuxConfigurationArgs.Builder)
    /**
     * @param patchSettings [Preview Feature] Specifies settings related to VM Guest Patching on Linux.
     * @return builder
     */
    inline def patchSettings(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.LinuxPatchSettingsArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.LinuxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.LinuxPatchSettingsArgs.builder
      builder.patchSettings(args(argsBuilder).build)

    /**
     * @param ssh Specifies the ssh key configuration for a Linux OS.
     * @return builder
     */
    inline def ssh(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.SshConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.LinuxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.SshConfigurationArgs.builder
      builder.ssh(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.LinuxPatchSettingsArgs.Builder)
    /**
     * @param automaticByPlatformSettings Specifies additional settings for patch mode AutomaticByPlatform in VM Guest
     * Patching on Linux.
     * @return builder
     */
    inline def automaticByPlatformSettings(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.LinuxVMGuestPatchAutomaticByPlatformSettingsArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.LinuxPatchSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.LinuxVMGuestPatchAutomaticByPlatformSettingsArgs.builder
      builder.automaticByPlatformSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.LocationProfileArgs.Builder)
    /**
     * @param virtualMachineProfileOverride An override for computeProfile.baseVirtualMachineProfile specific to this region.
     * This override is merged with the base virtual machine profile to define the final virtual machine profile for the resources deployed in this location.
     * @return builder
     */
    inline def virtualMachineProfileOverride(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.LocationProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.BaseVirtualMachineProfileArgs.builder
      builder.virtualMachineProfileOverride(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.PatchSettingsArgs.Builder)
    /**
     * @param automaticByPlatformSettings Specifies additional settings for patch mode AutomaticByPlatform in VM Guest
     * Patching on Windows.
     * @return builder
     */
    inline def automaticByPlatformSettings(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.WindowsVMGuestPatchAutomaticByPlatformSettingsArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.PatchSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.WindowsVMGuestPatchAutomaticByPlatformSettingsArgs.builder
      builder.automaticByPlatformSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.ScheduledEventsProfileArgs.Builder)
    /**
     * @param osImageNotificationProfile Specifies OS Image Scheduled Event related configurations.
     * @return builder
     */
    inline def osImageNotificationProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.OSImageNotificationProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.ScheduledEventsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.OSImageNotificationProfileArgs.builder
      builder.osImageNotificationProfile(args(argsBuilder).build)

    /**
     * @param terminateNotificationProfile Specifies Terminate Scheduled Event related configurations.
     * @return builder
     */
    inline def terminateNotificationProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.TerminateNotificationProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.ScheduledEventsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.TerminateNotificationProfileArgs.builder
      builder.terminateNotificationProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.SecurityProfileArgs.Builder)
    /**
     * @param encryptionIdentity Specifies the Managed Identity used by ADE to get access token for keyvault
     * operations.
     * @return builder
     */
    inline def encryptionIdentity(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.EncryptionIdentityArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.SecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.EncryptionIdentityArgs.builder
      builder.encryptionIdentity(args(argsBuilder).build)

    /**
     * @param proxyAgentSettings Specifies ProxyAgent settings while creating the virtual machine. Minimum
     * api-version: 2023-09-01.
     * @return builder
     */
    inline def proxyAgentSettings(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.ProxyAgentSettingsArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.SecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.ProxyAgentSettingsArgs.builder
      builder.proxyAgentSettings(args(argsBuilder).build)

    /**
     * @param uefiSettings Specifies the security settings like secure boot and vTPM used while creating
     * the virtual machine. Minimum api-version: 2020-12-01.
     * @return builder
     */
    inline def uefiSettings(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.UefiSettingsArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.SecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.UefiSettingsArgs.builder
      builder.uefiSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.SshConfigurationArgs.Builder)
    /**
     * @param publicKeys The list of SSH public keys used to authenticate with linux based VMs.
     * @return builder
     */
    inline def publicKeys(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.SshPublicKeyArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.SshConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.SshPublicKeyArgs.builder
      builder.publicKeys(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VMAttributesArgs.Builder)
    /**
     * @param acceleratorCount The range of accelerator count specified from min to max. Optional parameter. Either Min or Max is required if specified.
     * acceleratorSupport should be set to &#34;Included&#34; or &#34;Required&#34; to use this VMAttribute.
     * If acceleratorSupport is &#34;Excluded&#34;, this VMAttribute can not be used.
     * @return builder
     */
    inline def acceleratorCount(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxIntegerArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxIntegerArgs.builder
      builder.acceleratorCount(args(argsBuilder).build)

    /**
     * @param dataDiskCount The range of data disk count specified from Min to Max. Optional parameter. Either Min or Max is required if specified.
     * @return builder
     */
    inline def dataDiskCount(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxIntegerArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxIntegerArgs.builder
      builder.dataDiskCount(args(argsBuilder).build)

    /**
     * @param localStorageInGiB LocalStorageSupport should be set to &#34;Included&#34; or &#34;Required&#34; to use this VMAttribute.
     * If localStorageSupport is &#34;Excluded&#34;, this VMAttribute can not be used.
     * @return builder
     */
    inline def localStorageInGiB(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxDoubleArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxDoubleArgs.builder
      builder.localStorageInGiB(args(argsBuilder).build)

    /**
     * @param memoryInGiB The range of memory specified from Min to Max. Must be specified if VMAttributes are specified, either Min or Max is required if specified.
     * @return builder
     */
    inline def memoryInGiB(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxDoubleArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxDoubleArgs.builder
      builder.memoryInGiB(args(argsBuilder).build)

    /**
     * @param memoryInGiBPerVCpu The range of memory in GiB per vCPU specified from min to max. Optional parameter. Either Min or Max is required if specified.
     * @return builder
     */
    inline def memoryInGiBPerVCpu(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxDoubleArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxDoubleArgs.builder
      builder.memoryInGiBPerVCpu(args(argsBuilder).build)

    /**
     * @param networkBandwidthInMbps The range of network bandwidth in Mbps specified from Min to Max. Optional parameter. Either Min or Max is required if specified.
     * @return builder
     */
    inline def networkBandwidthInMbps(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxDoubleArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxDoubleArgs.builder
      builder.networkBandwidthInMbps(args(argsBuilder).build)

    /**
     * @param networkInterfaceCount The range of network interface count specified from Min to Max. Optional parameter. Either Min or Max is required if specified.
     * @return builder
     */
    inline def networkInterfaceCount(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxIntegerArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxIntegerArgs.builder
      builder.networkInterfaceCount(args(argsBuilder).build)

    /**
     * @param rdmaNetworkInterfaceCount The range of RDMA (Remote Direct Memory Access) network interface count specified from Min to Max. Optional parameter. Either Min or Max is required if specified.
     * rdmaSupport should be set to &#34;Included&#34; or &#34;Required&#34; to use this VMAttribute.
     * If rdmaSupport is &#34;Excluded&#34;, this VMAttribute can not be used.
     * @return builder
     */
    inline def rdmaNetworkInterfaceCount(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxIntegerArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxIntegerArgs.builder
      builder.rdmaNetworkInterfaceCount(args(argsBuilder).build)

    /**
     * @param vCpuCount The range of vCpuCount specified from Min to Max. Must be specified if VMAttributes are specified, either Min or Max is required if specified.
     * @return builder
     */
    inline def vCpuCount(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxIntegerArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VMAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VMAttributeMinMaxIntegerArgs.builder
      builder.vCpuCount(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VMDiskSecurityProfileArgs.Builder)
    /**
     * @param diskEncryptionSet Specifies the customer managed disk encryption set resource id for the managed
     * disk that is used for Customer Managed Key encrypted ConfidentialVM OS Disk and
     * VMGuest blob.
     * @return builder
     */
    inline def diskEncryptionSet(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.DiskEncryptionSetParametersArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VMDiskSecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.DiskEncryptionSetParametersArgs.builder
      builder.diskEncryptionSet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VaultSecretGroupArgs.Builder)
    /**
     * @param sourceVault The relative URL of the Key Vault containing all of the certificates in
     * VaultCertificates.
     * @return builder
     */
    inline def sourceVault(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VaultSecretGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.builder
      builder.sourceVault(args(argsBuilder).build)

    /**
     * @param vaultCertificates The list of key vault references in SourceVault which contain certificates.
     * @return builder
     */
    inline def vaultCertificates(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VaultCertificateArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.VaultSecretGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VaultCertificateArgs.builder
      builder.vaultCertificates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetDataDiskArgs.Builder)
    /**
     * @param managedDisk The managed disk parameters.
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetManagedDiskParametersArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetDataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetManagedDiskParametersArgs.builder
      builder.managedDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetExtensionArgs.Builder)
    /**
     * @param properties Describes the properties of a Virtual Machine Scale Set Extension.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetExtensionPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetExtensionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetExtensionProfileArgs.Builder)
    /**
     * @param extensions The virtual machine scale set child extension resources.
     * @return builder
     */
    inline def extensions(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetExtensionArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetExtensionProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetExtensionArgs.builder
      builder.extensions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetExtensionPropertiesArgs.Builder)
    /**
     * @param protectedSettingsFromKeyVault The extensions protected settings that are passed by reference, and consumed
     * from key vault
     * @return builder
     */
    inline def protectedSettingsFromKeyVault(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.KeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetExtensionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.KeyVaultSecretReferenceArgs.builder
      builder.protectedSettingsFromKeyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetHardwareProfileArgs.Builder)
    /**
     * @param vmSizeProperties Specifies the properties for customizing the size of the virtual machine.
     * Minimum api-version: 2021-11-01. Please follow the instructions in [VM
     * Customization](https://aka.ms/vmcustomization) for more details.
     * @return builder
     */
    inline def vmSizeProperties(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VMSizePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetHardwareProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VMSizePropertiesArgs.builder
      builder.vmSizeProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIPConfigurationArgs.Builder)
    /**
     * @param properties Describes a virtual machine scale set network profile&#39;s IP configuration
     * properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIPConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIPConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIPConfigurationPropertiesArgs.Builder)
    /**
     * @param applicationGatewayBackendAddressPools Specifies an array of references to backend address pools of application
     * gateways. A scale set can reference backend address pools of multiple
     * application gateways. Multiple scale sets cannot use the same application
     * gateway.
     * @return builder
     */
    inline def applicationGatewayBackendAddressPools(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIPConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.builder
      builder.applicationGatewayBackendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param applicationSecurityGroups Specifies an array of references to application security group.
     * @return builder
     */
    inline def applicationSecurityGroups(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIPConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.builder
      builder.applicationSecurityGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancerBackendAddressPools Specifies an array of references to backend address pools of load balancers. A
     * scale set can reference backend address pools of one public and one internal
     * load balancer. Multiple scale sets cannot use the same basic sku load balancer.
     * @return builder
     */
    inline def loadBalancerBackendAddressPools(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIPConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.builder
      builder.loadBalancerBackendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancerInboundNatPools Specifies an array of references to inbound Nat pools of the load balancers. A
     * scale set can reference inbound nat pools of one public and one internal load
     * balancer. Multiple scale sets cannot use the same basic sku load balancer.
     * @return builder
     */
    inline def loadBalancerInboundNatPools(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIPConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.builder
      builder.loadBalancerInboundNatPools(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIPAddressConfiguration The publicIPAddressConfiguration.
     * @return builder
     */
    inline def publicIPAddressConfiguration(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIPConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationArgs.builder
      builder.publicIPAddressConfiguration(args(argsBuilder).build)

    /**
     * @param subnet Specifies the identifier of the subnet.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.ApiEntityReferenceArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIPConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.ApiEntityReferenceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetManagedDiskParametersArgs.Builder)
    /**
     * @param diskEncryptionSet Specifies the customer managed disk encryption set resource id for the managed
     * disk.
     * @return builder
     */
    inline def diskEncryptionSet(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.DiskEncryptionSetParametersArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetManagedDiskParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.DiskEncryptionSetParametersArgs.builder
      builder.diskEncryptionSet(args(argsBuilder).build)

    /**
     * @param securityProfile Specifies the security profile for the managed disk.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VMDiskSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetManagedDiskParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VMDiskSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkConfigurationArgs.Builder)
    /**
     * @param properties Describes a virtual machine scale set network profile&#39;s IP configuration.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkConfigurationPropertiesArgs.Builder)
    /**
     * @param dnsSettings The dns settings to be applied on the network interfaces.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkConfigurationDnsSettingsArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkConfigurationDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param ipConfigurations Specifies the IP configurations of the network interface.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIPConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param networkSecurityGroup The network security group.
     * @return builder
     */
    inline def networkSecurityGroup(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.builder
      builder.networkSecurityGroup(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkProfileArgs.Builder)
    /**
     * @param healthProbe A reference to a load balancer probe used to determine the health of an
     * instance in the virtual machine scale set. The reference will be in the form:
     * &#39;/subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Network/loadBalancers/{loadBalancerName}/probes/{probeName}&#39;.
     * @return builder
     */
    inline def healthProbe(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.ApiEntityReferenceArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.ApiEntityReferenceArgs.builder
      builder.healthProbe(args(argsBuilder).build)

    /**
     * @param networkInterfaceConfigurations The list of network configurations.
     * @return builder
     */
    inline def networkInterfaceConfigurations(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkConfigurationArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetNetworkConfigurationArgs.builder
      builder.networkInterfaceConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetOSDiskArgs.Builder)
    /**
     * @param diffDiskSettings Specifies the ephemeral disk Settings for the operating system disk used by the
     * virtual machine scale set.
     * @return builder
     */
    inline def diffDiskSettings(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.DiffDiskSettingsArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetOSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.DiffDiskSettingsArgs.builder
      builder.diffDiskSettings(args(argsBuilder).build)

    /**
     * @param image Specifies information about the unmanaged user image to base the scale set on.
     * @return builder
     */
    inline def image(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualHardDiskArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetOSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualHardDiskArgs.builder
      builder.image(args(argsBuilder).build)

    /**
     * @param managedDisk The managed disk parameters.
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetManagedDiskParametersArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetOSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetManagedDiskParametersArgs.builder
      builder.managedDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetOSProfileArgs.Builder)
    /**
     * @param linuxConfiguration Specifies the Linux operating system settings on the virtual machine. For a
     * list of supported Linux distributions, see [Linux on Azure-Endorsed
     * Distributions](https://learn.microsoft.com/azure/virtual-machines/linux/endorsed-distros).
     * @return builder
     */
    inline def linuxConfiguration(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.LinuxConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetOSProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.LinuxConfigurationArgs.builder
      builder.linuxConfiguration(args(argsBuilder).build)

    /**
     * @param secrets Specifies set of certificates that should be installed onto the virtual
     * machines in the scale set. To install certificates on a virtual machine it is
     * recommended to use the [Azure Key Vault virtual machine extension for
     * Linux](https://learn.microsoft.com/azure/virtual-machines/extensions/key-vault-linux)
     * or the [Azure Key Vault virtual machine extension for
     * Windows](https://learn.microsoft.com/azure/virtual-machines/extensions/key-vault-windows).
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VaultSecretGroupArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetOSProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VaultSecretGroupArgs.builder
      builder.secrets(args.map(_(argsBuilder).build)*)

    /**
     * @param windowsConfiguration Specifies Windows operating system settings on the virtual machine.
     * @return builder
     */
    inline def windowsConfiguration(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.WindowsConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetOSProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.WindowsConfigurationArgs.builder
      builder.windowsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationArgs.Builder)
    /**
     * @param properties Describes a virtual machines scale set IP Configuration&#39;s PublicIPAddress
     * configuration
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Describes the public IP Sku. It can only be set with OrchestrationMode as
     * Flexible.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.PublicIPAddressSkuArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.PublicIPAddressSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationPropertiesArgs.Builder)
    /**
     * @param dnsSettings The dns settings to be applied on the publicIP addresses .
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationDnsSettingsArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param ipTags The list of IP tags associated with the public IP address.
     * @return builder
     */
    inline def ipTags(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIpTagArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetIpTagArgs.builder
      builder.ipTags(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIPPrefix The PublicIPPrefix from which to allocate publicIP addresses.
     * @return builder
     */
    inline def publicIPPrefix(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.SubResourceArgs.builder
      builder.publicIPPrefix(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetStorageProfileArgs.Builder)
    /**
     * @param dataDisks Specifies the parameters that are used to add data disks to the virtual
     * machines in the scale set. For more information about disks, see [About disks
     * and VHDs for Azure virtual
     * machines](https://learn.microsoft.com/azure/virtual-machines/managed-disks-overview).
     * @return builder
     */
    inline def dataDisks(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetDataDiskArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetStorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetDataDiskArgs.builder
      builder.dataDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param imageReference Specifies information about the image to use. You can specify information about
     * platform images, marketplace images, or virtual machine images. This element is
     * required when you want to use a platform image, marketplace image, or virtual
     * machine image, but is not used in other creation operations.
     * @return builder
     */
    inline def imageReference(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.ImageReferenceArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.ImageReferenceArgs.builder
      builder.imageReference(args(argsBuilder).build)

    /**
     * @param osDisk Specifies information about the operating system disk used by the virtual
     * machines in the scale set. For more information about disks, see [About disks
     * and VHDs for Azure virtual
     * machines](https://learn.microsoft.com/azure/virtual-machines/managed-disks-overview).
     * @return builder
     */
    inline def osDisk(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetOSDiskArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.VirtualMachineScaleSetOSDiskArgs.builder
      builder.osDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.WinRMConfigurationArgs.Builder)
    /**
     * @param listeners The list of Windows Remote Management listeners
     * @return builder
     */
    inline def listeners(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.WinRMListenerArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.WinRMConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.WinRMListenerArgs.builder
      builder.listeners(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurefleet.inputs.WindowsConfigurationArgs.Builder)
    /**
     * @param additionalUnattendContent Specifies additional base-64 encoded XML formatted information that can be
     * included in the Unattend.xml file, which is used by Windows Setup.
     * @return builder
     */
    inline def additionalUnattendContent(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.AdditionalUnattendContentArgs.Builder]*):
        com.pulumi.azurenative.azurefleet.inputs.WindowsConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurefleet.inputs.AdditionalUnattendContentArgs.builder
      builder.additionalUnattendContent(args.map(_(argsBuilder).build)*)

    /**
     * @param patchSettings [Preview Feature] Specifies settings related to VM Guest Patching on Windows.
     * @return builder
     */
    inline def patchSettings(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.PatchSettingsArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.WindowsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.PatchSettingsArgs.builder
      builder.patchSettings(args(argsBuilder).build)

    /**
     * @param winRM Specifies the Windows Remote Management listeners. This enables remote Windows
     * PowerShell.
     * @return builder
     */
    inline def winRM(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.WinRMConfigurationArgs.Builder]):
        com.pulumi.azurenative.azurefleet.inputs.WindowsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.WinRMConfigurationArgs.builder
      builder.winRM(args(argsBuilder).build)
