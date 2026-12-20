package org.ukiba.ko_pulumi
package azurenative

object devtestlab_ext:
  extension (builder: com.pulumi.azurenative.devtestlab.CustomImageArgs.Builder)
    /**
     * @param customImagePlan Storage information about the plan related to this custom image
     * @return builder
     */
    inline def customImagePlan(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.CustomImagePropertiesFromPlanArgs.Builder]):
        com.pulumi.azurenative.devtestlab.CustomImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.CustomImagePropertiesFromPlanArgs.builder
      builder.customImagePlan(args(argsBuilder).build)

    /**
     * @param dataDiskStorageInfo Storage information about the data disks present in the custom image
     * @return builder
     */
    inline def dataDiskStorageInfo(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.DataDiskStorageTypeInfoArgs.Builder]*):
        com.pulumi.azurenative.devtestlab.CustomImageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devtestlab.inputs.DataDiskStorageTypeInfoArgs.builder
      builder.dataDiskStorageInfo(args.map(_(argsBuilder).build)*)

    /**
     * @param vhd The VHD from which the image is to be created.
     * @return builder
     */
    inline def vhd(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.CustomImagePropertiesCustomArgs.Builder]):
        com.pulumi.azurenative.devtestlab.CustomImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.CustomImagePropertiesCustomArgs.builder
      builder.vhd(args(argsBuilder).build)

    /**
     * @param vm The virtual machine from which the image is to be created.
     * @return builder
     */
    inline def vm(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.CustomImagePropertiesFromVmArgs.Builder]):
        com.pulumi.azurenative.devtestlab.CustomImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.CustomImagePropertiesFromVmArgs.builder
      builder.vm(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.EnvironmentArgs.Builder)
    /**
     * @param deploymentProperties The deployment properties of the environment.
     * @return builder
     */
    inline def deploymentProperties(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.EnvironmentDeploymentPropertiesArgs.Builder]):
        com.pulumi.azurenative.devtestlab.EnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.EnvironmentDeploymentPropertiesArgs.builder
      builder.deploymentProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.FormulaArgs.Builder)
    /**
     * @param formulaContent The content of the formula.
     * @return builder
     */
    inline def formulaContent(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.LabVirtualMachineCreationParameterArgs.Builder]):
        com.pulumi.azurenative.devtestlab.FormulaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.LabVirtualMachineCreationParameterArgs.builder
      builder.formulaContent(args(argsBuilder).build)

    /**
     * @param vm Information about a VM from which a formula is to be created.
     * @return builder
     */
    inline def vm(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.FormulaPropertiesFromVmArgs.Builder]):
        com.pulumi.azurenative.devtestlab.FormulaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.FormulaPropertiesFromVmArgs.builder
      builder.vm(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.GlobalScheduleArgs.Builder)
    /**
     * @param dailyRecurrence If the schedule will occur once each day of the week, specify the daily recurrence.
     * @return builder
     */
    inline def dailyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.DayDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.GlobalScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.DayDetailsArgs.builder
      builder.dailyRecurrence(args(argsBuilder).build)

    /**
     * @param hourlyRecurrence If the schedule will occur multiple times a day, specify the hourly recurrence.
     * @return builder
     */
    inline def hourlyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.HourDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.GlobalScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.HourDetailsArgs.builder
      builder.hourlyRecurrence(args(argsBuilder).build)

    /**
     * @param notificationSettings Notification settings.
     * @return builder
     */
    inline def notificationSettings(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.NotificationSettingsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.GlobalScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.NotificationSettingsArgs.builder
      builder.notificationSettings(args(argsBuilder).build)

    /**
     * @param weeklyRecurrence If the schedule will occur only some days of the week, specify the weekly recurrence.
     * @return builder
     */
    inline def weeklyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.WeekDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.GlobalScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.WeekDetailsArgs.builder
      builder.weeklyRecurrence(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.LabArgs.Builder)
    /**
     * @param announcement The properties of any lab announcement associated with this lab
     * @return builder
     */
    inline def announcement(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.LabAnnouncementPropertiesArgs.Builder]):
        com.pulumi.azurenative.devtestlab.LabArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.LabAnnouncementPropertiesArgs.builder
      builder.announcement(args(argsBuilder).build)

    /**
     * @param support The properties of any lab support message associated with this lab
     * @return builder
     */
    inline def support(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.LabSupportPropertiesArgs.Builder]):
        com.pulumi.azurenative.devtestlab.LabArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.LabSupportPropertiesArgs.builder
      builder.support(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.NotificationChannelArgs.Builder)
    /**
     * @param events The list of event for which this notification is enabled.
     * @return builder
     */
    inline def events(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.EventArgs.Builder]*):
        com.pulumi.azurenative.devtestlab.NotificationChannelArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devtestlab.inputs.EventArgs.builder
      builder.events(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.devtestlab.ScheduleArgs.Builder)
    /**
     * @param dailyRecurrence If the schedule will occur once each day of the week, specify the daily recurrence.
     * @return builder
     */
    inline def dailyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.DayDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.ScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.DayDetailsArgs.builder
      builder.dailyRecurrence(args(argsBuilder).build)

    /**
     * @param hourlyRecurrence If the schedule will occur multiple times a day, specify the hourly recurrence.
     * @return builder
     */
    inline def hourlyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.HourDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.ScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.HourDetailsArgs.builder
      builder.hourlyRecurrence(args(argsBuilder).build)

    /**
     * @param notificationSettings Notification settings.
     * @return builder
     */
    inline def notificationSettings(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.NotificationSettingsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.ScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.NotificationSettingsArgs.builder
      builder.notificationSettings(args(argsBuilder).build)

    /**
     * @param weeklyRecurrence If the schedule will occur only some days of the week, specify the weekly recurrence.
     * @return builder
     */
    inline def weeklyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.WeekDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.ScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.WeekDetailsArgs.builder
      builder.weeklyRecurrence(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.ServiceFabricScheduleArgs.Builder)
    /**
     * @param dailyRecurrence If the schedule will occur once each day of the week, specify the daily recurrence.
     * @return builder
     */
    inline def dailyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.DayDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.ServiceFabricScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.DayDetailsArgs.builder
      builder.dailyRecurrence(args(argsBuilder).build)

    /**
     * @param hourlyRecurrence If the schedule will occur multiple times a day, specify the hourly recurrence.
     * @return builder
     */
    inline def hourlyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.HourDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.ServiceFabricScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.HourDetailsArgs.builder
      builder.hourlyRecurrence(args(argsBuilder).build)

    /**
     * @param notificationSettings Notification settings.
     * @return builder
     */
    inline def notificationSettings(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.NotificationSettingsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.ServiceFabricScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.NotificationSettingsArgs.builder
      builder.notificationSettings(args(argsBuilder).build)

    /**
     * @param weeklyRecurrence If the schedule will occur only some days of the week, specify the weekly recurrence.
     * @return builder
     */
    inline def weeklyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.WeekDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.ServiceFabricScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.WeekDetailsArgs.builder
      builder.weeklyRecurrence(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.ServiceRunnerArgs.Builder)
    /**
     * @param identity The identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.IdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.devtestlab.ServiceRunnerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.IdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.UserArgs.Builder)
    /**
     * @param identity The identity of the user.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.UserIdentityArgs.Builder]):
        com.pulumi.azurenative.devtestlab.UserArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.UserIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param secretStore The secret store of the user.
     * @return builder
     */
    inline def secretStore(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.UserSecretStoreArgs.Builder]):
        com.pulumi.azurenative.devtestlab.UserArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.UserSecretStoreArgs.builder
      builder.secretStore(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.VirtualMachineArgs.Builder)
    /**
     * @param artifacts The artifacts to be installed on the virtual machine.
     * @return builder
     */
    inline def artifacts(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.ArtifactInstallPropertiesArgs.Builder]*):
        com.pulumi.azurenative.devtestlab.VirtualMachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devtestlab.inputs.ArtifactInstallPropertiesArgs.builder
      builder.artifacts(args.map(_(argsBuilder).build)*)

    /**
     * @param dataDiskParameters New or existing data disks to attach to the virtual machine after creation
     * @return builder
     */
    inline def dataDiskParameters(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.DataDiskPropertiesArgs.Builder]*):
        com.pulumi.azurenative.devtestlab.VirtualMachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devtestlab.inputs.DataDiskPropertiesArgs.builder
      builder.dataDiskParameters(args.map(_(argsBuilder).build)*)

    /**
     * @param galleryImageReference The Microsoft Azure Marketplace image reference of the virtual machine.
     * @return builder
     */
    inline def galleryImageReference(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GalleryImageReferenceArgs.Builder]):
        com.pulumi.azurenative.devtestlab.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GalleryImageReferenceArgs.builder
      builder.galleryImageReference(args(argsBuilder).build)

    /**
     * @param networkInterface The network interface properties.
     * @return builder
     */
    inline def networkInterface(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.NetworkInterfacePropertiesArgs.Builder]):
        com.pulumi.azurenative.devtestlab.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.NetworkInterfacePropertiesArgs.builder
      builder.networkInterface(args(argsBuilder).build)

    /**
     * @param scheduleParameters Virtual Machine schedules to be created
     * @return builder
     */
    inline def scheduleParameters(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.ScheduleCreationParameterArgs.Builder]*):
        com.pulumi.azurenative.devtestlab.VirtualMachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devtestlab.inputs.ScheduleCreationParameterArgs.builder
      builder.scheduleParameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.devtestlab.VirtualMachineScheduleArgs.Builder)
    /**
     * @param dailyRecurrence If the schedule will occur once each day of the week, specify the daily recurrence.
     * @return builder
     */
    inline def dailyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.DayDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.VirtualMachineScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.DayDetailsArgs.builder
      builder.dailyRecurrence(args(argsBuilder).build)

    /**
     * @param hourlyRecurrence If the schedule will occur multiple times a day, specify the hourly recurrence.
     * @return builder
     */
    inline def hourlyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.HourDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.VirtualMachineScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.HourDetailsArgs.builder
      builder.hourlyRecurrence(args(argsBuilder).build)

    /**
     * @param notificationSettings Notification settings.
     * @return builder
     */
    inline def notificationSettings(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.NotificationSettingsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.VirtualMachineScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.NotificationSettingsArgs.builder
      builder.notificationSettings(args(argsBuilder).build)

    /**
     * @param weeklyRecurrence If the schedule will occur only some days of the week, specify the weekly recurrence.
     * @return builder
     */
    inline def weeklyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.WeekDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.VirtualMachineScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.WeekDetailsArgs.builder
      builder.weeklyRecurrence(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.VirtualNetworkArgs.Builder)
    /**
     * @param allowedSubnets The allowed subnets of the virtual network.
     * @return builder
     */
    inline def allowedSubnets(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.SubnetArgs.Builder]*):
        com.pulumi.azurenative.devtestlab.VirtualNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devtestlab.inputs.SubnetArgs.builder
      builder.allowedSubnets(args.map(_(argsBuilder).build)*)

    /**
     * @param subnetOverrides The subnet overrides of the virtual network.
     * @return builder
     */
    inline def subnetOverrides(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.SubnetOverrideArgs.Builder]*):
        com.pulumi.azurenative.devtestlab.VirtualNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devtestlab.inputs.SubnetOverrideArgs.builder
      builder.subnetOverrides(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.devtestlab.inputs.ArtifactInstallPropertiesArgs.Builder)
    /**
     * @param parameters The parameters of the artifact.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.ArtifactParameterPropertiesArgs.Builder]*):
        com.pulumi.azurenative.devtestlab.inputs.ArtifactInstallPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devtestlab.inputs.ArtifactParameterPropertiesArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.devtestlab.inputs.CustomImagePropertiesFromVmArgs.Builder)
    /**
     * @param linuxOsInfo The Linux OS information of the VM.
     * @return builder
     */
    inline def linuxOsInfo(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.LinuxOsInfoArgs.Builder]):
        com.pulumi.azurenative.devtestlab.inputs.CustomImagePropertiesFromVmArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.LinuxOsInfoArgs.builder
      builder.linuxOsInfo(args(argsBuilder).build)

    /**
     * @param windowsOsInfo The Windows OS information of the VM.
     * @return builder
     */
    inline def windowsOsInfo(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.WindowsOsInfoArgs.Builder]):
        com.pulumi.azurenative.devtestlab.inputs.CustomImagePropertiesFromVmArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.WindowsOsInfoArgs.builder
      builder.windowsOsInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.inputs.DataDiskPropertiesArgs.Builder)
    /**
     * @param attachNewDataDiskOptions Specifies options to attach a new disk to the virtual machine.
     * @return builder
     */
    inline def attachNewDataDiskOptions(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.AttachNewDataDiskOptionsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.inputs.DataDiskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.AttachNewDataDiskOptionsArgs.builder
      builder.attachNewDataDiskOptions(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.inputs.EnvironmentDeploymentPropertiesArgs.Builder)
    /**
     * @param parameters The parameters of the Azure Resource Manager template.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.ArmTemplateParameterPropertiesArgs.Builder]*):
        com.pulumi.azurenative.devtestlab.inputs.EnvironmentDeploymentPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devtestlab.inputs.ArmTemplateParameterPropertiesArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.devtestlab.inputs.LabVirtualMachineCreationParameterArgs.Builder)
    /**
     * @param artifacts The artifacts to be installed on the virtual machine.
     * @return builder
     */
    inline def artifacts(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.ArtifactInstallPropertiesArgs.Builder]*):
        com.pulumi.azurenative.devtestlab.inputs.LabVirtualMachineCreationParameterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devtestlab.inputs.ArtifactInstallPropertiesArgs.builder
      builder.artifacts(args.map(_(argsBuilder).build)*)

    /**
     * @param bulkCreationParameters The number of virtual machine instances to create.
     * @return builder
     */
    inline def bulkCreationParameters(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.BulkCreationParametersArgs.Builder]):
        com.pulumi.azurenative.devtestlab.inputs.LabVirtualMachineCreationParameterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.BulkCreationParametersArgs.builder
      builder.bulkCreationParameters(args(argsBuilder).build)

    /**
     * @param dataDiskParameters New or existing data disks to attach to the virtual machine after creation
     * @return builder
     */
    inline def dataDiskParameters(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.DataDiskPropertiesArgs.Builder]*):
        com.pulumi.azurenative.devtestlab.inputs.LabVirtualMachineCreationParameterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devtestlab.inputs.DataDiskPropertiesArgs.builder
      builder.dataDiskParameters(args.map(_(argsBuilder).build)*)

    /**
     * @param galleryImageReference The Microsoft Azure Marketplace image reference of the virtual machine.
     * @return builder
     */
    inline def galleryImageReference(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GalleryImageReferenceArgs.Builder]):
        com.pulumi.azurenative.devtestlab.inputs.LabVirtualMachineCreationParameterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GalleryImageReferenceArgs.builder
      builder.galleryImageReference(args(argsBuilder).build)

    /**
     * @param networkInterface The network interface properties.
     * @return builder
     */
    inline def networkInterface(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.NetworkInterfacePropertiesArgs.Builder]):
        com.pulumi.azurenative.devtestlab.inputs.LabVirtualMachineCreationParameterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.NetworkInterfacePropertiesArgs.builder
      builder.networkInterface(args(argsBuilder).build)

    /**
     * @param scheduleParameters Virtual Machine schedules to be created
     * @return builder
     */
    inline def scheduleParameters(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.ScheduleCreationParameterArgs.Builder]*):
        com.pulumi.azurenative.devtestlab.inputs.LabVirtualMachineCreationParameterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devtestlab.inputs.ScheduleCreationParameterArgs.builder
      builder.scheduleParameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.devtestlab.inputs.NetworkInterfacePropertiesArgs.Builder)
    /**
     * @param sharedPublicIpAddressConfiguration The configuration for sharing a public IP address across multiple virtual machines.
     * @return builder
     */
    inline def sharedPublicIpAddressConfiguration(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.SharedPublicIpAddressConfigurationArgs.Builder]):
        com.pulumi.azurenative.devtestlab.inputs.NetworkInterfacePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.SharedPublicIpAddressConfigurationArgs.builder
      builder.sharedPublicIpAddressConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.inputs.ScheduleCreationParameterArgs.Builder)
    /**
     * @param dailyRecurrence If the schedule will occur once each day of the week, specify the daily recurrence.
     * @return builder
     */
    inline def dailyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.DayDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.inputs.ScheduleCreationParameterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.DayDetailsArgs.builder
      builder.dailyRecurrence(args(argsBuilder).build)

    /**
     * @param hourlyRecurrence If the schedule will occur multiple times a day, specify the hourly recurrence.
     * @return builder
     */
    inline def hourlyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.HourDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.inputs.ScheduleCreationParameterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.HourDetailsArgs.builder
      builder.hourlyRecurrence(args(argsBuilder).build)

    /**
     * @param notificationSettings Notification settings.
     * @return builder
     */
    inline def notificationSettings(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.NotificationSettingsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.inputs.ScheduleCreationParameterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.NotificationSettingsArgs.builder
      builder.notificationSettings(args(argsBuilder).build)

    /**
     * @param weeklyRecurrence If the schedule will occur only some days of the week, specify the weekly recurrence.
     * @return builder
     */
    inline def weeklyRecurrence(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.WeekDetailsArgs.Builder]):
        com.pulumi.azurenative.devtestlab.inputs.ScheduleCreationParameterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.WeekDetailsArgs.builder
      builder.weeklyRecurrence(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.inputs.SharedPublicIpAddressConfigurationArgs.Builder)
    /**
     * @param inboundNatRules The incoming NAT rules
     * @return builder
     */
    inline def inboundNatRules(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.InboundNatRuleArgs.Builder]*):
        com.pulumi.azurenative.devtestlab.inputs.SharedPublicIpAddressConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devtestlab.inputs.InboundNatRuleArgs.builder
      builder.inboundNatRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.devtestlab.inputs.SubnetOverrideArgs.Builder)
    /**
     * @param sharedPublicIpAddressConfiguration Properties that virtual machines on this subnet will share.
     * @return builder
     */
    inline def sharedPublicIpAddressConfiguration(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.SubnetSharedPublicIpAddressConfigurationArgs.Builder]):
        com.pulumi.azurenative.devtestlab.inputs.SubnetOverrideArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.SubnetSharedPublicIpAddressConfigurationArgs.builder
      builder.sharedPublicIpAddressConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devtestlab.inputs.SubnetSharedPublicIpAddressConfigurationArgs.Builder)
    /**
     * @param allowedPorts Backend ports that virtual machines on this subnet are allowed to expose
     * @return builder
     */
    inline def allowedPorts(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.PortArgs.Builder]*):
        com.pulumi.azurenative.devtestlab.inputs.SubnetSharedPublicIpAddressConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devtestlab.inputs.PortArgs.builder
      builder.allowedPorts(args.map(_(argsBuilder).build)*)
