package org.ukiba.ko_pulumi
package azurenative

object labservices_ext:
  extension (builder: com.pulumi.azurenative.labservices.LabArgs.Builder)
    /**
     * @param autoShutdownProfile The resource auto shutdown configuration for the lab. This controls whether actions are taken on resources that are sitting idle.
     * @return builder
     */
    inline def autoShutdownProfile(args: Endofunction[com.pulumi.azurenative.labservices.inputs.AutoShutdownProfileArgs.Builder]):
        com.pulumi.azurenative.labservices.LabArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.AutoShutdownProfileArgs.builder
      builder.autoShutdownProfile(args(argsBuilder).build)

    /**
     * @param connectionProfile The connection profile for the lab. This controls settings such as web access to lab resources or whether RDP or SSH ports are open.
     * @return builder
     */
    inline def connectionProfile(args: Endofunction[com.pulumi.azurenative.labservices.inputs.ConnectionProfileArgs.Builder]):
        com.pulumi.azurenative.labservices.LabArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.ConnectionProfileArgs.builder
      builder.connectionProfile(args(argsBuilder).build)

    /**
     * @param networkProfile The network profile for the lab, typically applied via a lab plan. This profile cannot be modified once a lab has been created.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.labservices.inputs.LabNetworkProfileArgs.Builder]):
        com.pulumi.azurenative.labservices.LabArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.LabNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param rosterProfile The lab user list management profile.
     * @return builder
     */
    inline def rosterProfile(args: Endofunction[com.pulumi.azurenative.labservices.inputs.RosterProfileArgs.Builder]):
        com.pulumi.azurenative.labservices.LabArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.RosterProfileArgs.builder
      builder.rosterProfile(args(argsBuilder).build)

    /**
     * @param securityProfile The lab security profile.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.labservices.inputs.SecurityProfileArgs.Builder]):
        com.pulumi.azurenative.labservices.LabArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.SecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param virtualMachineProfile The profile used for creating lab virtual machines.
     * @return builder
     */
    inline def virtualMachineProfile(args: Endofunction[com.pulumi.azurenative.labservices.inputs.VirtualMachineProfileArgs.Builder]):
        com.pulumi.azurenative.labservices.LabArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.VirtualMachineProfileArgs.builder
      builder.virtualMachineProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.labservices.LabPlanArgs.Builder)
    /**
     * @param defaultAutoShutdownProfile The default lab shutdown profile. This can be changed on a lab resource and only provides a default profile.
     * @return builder
     */
    inline def defaultAutoShutdownProfile(args: Endofunction[com.pulumi.azurenative.labservices.inputs.AutoShutdownProfileArgs.Builder]):
        com.pulumi.azurenative.labservices.LabPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.AutoShutdownProfileArgs.builder
      builder.defaultAutoShutdownProfile(args(argsBuilder).build)

    /**
     * @param defaultConnectionProfile The default lab connection profile. This can be changed on a lab resource and only provides a default profile.
     * @return builder
     */
    inline def defaultConnectionProfile(args: Endofunction[com.pulumi.azurenative.labservices.inputs.ConnectionProfileArgs.Builder]):
        com.pulumi.azurenative.labservices.LabPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.ConnectionProfileArgs.builder
      builder.defaultConnectionProfile(args(argsBuilder).build)

    /**
     * @param defaultNetworkProfile The lab plan network profile. To enforce lab network policies they must be defined here and cannot be changed when there are existing labs associated with this lab plan.
     * @return builder
     */
    inline def defaultNetworkProfile(args: Endofunction[com.pulumi.azurenative.labservices.inputs.LabPlanNetworkProfileArgs.Builder]):
        com.pulumi.azurenative.labservices.LabPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.LabPlanNetworkProfileArgs.builder
      builder.defaultNetworkProfile(args(argsBuilder).build)

    /**
     * @param identity Managed Identity Information
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.labservices.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.labservices.LabPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param supportInfo Support contact information and instructions for users of the lab plan. This information is displayed to lab owners and virtual machine users for all labs in the lab plan.
     * @return builder
     */
    inline def supportInfo(args: Endofunction[com.pulumi.azurenative.labservices.inputs.SupportInfoArgs.Builder]):
        com.pulumi.azurenative.labservices.LabPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.SupportInfoArgs.builder
      builder.supportInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.labservices.ScheduleArgs.Builder)
    /**
     * @param recurrencePattern The recurrence pattern of the scheduled actions.
     * @return builder
     */
    inline def recurrencePattern(args: Endofunction[com.pulumi.azurenative.labservices.inputs.RecurrencePatternArgs.Builder]):
        com.pulumi.azurenative.labservices.ScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.RecurrencePatternArgs.builder
      builder.recurrencePattern(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.labservices.inputs.VirtualMachineProfileArgs.Builder)
    /**
     * @param additionalCapabilities Additional VM capabilities.
     * @return builder
     */
    inline def additionalCapabilities(args: Endofunction[com.pulumi.azurenative.labservices.inputs.VirtualMachineAdditionalCapabilitiesArgs.Builder]):
        com.pulumi.azurenative.labservices.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.VirtualMachineAdditionalCapabilitiesArgs.builder
      builder.additionalCapabilities(args(argsBuilder).build)

    /**
     * @param adminUser Credentials for the admin user on the VM.
     * @return builder
     */
    inline def adminUser(args: Endofunction[com.pulumi.azurenative.labservices.inputs.CredentialsArgs.Builder]):
        com.pulumi.azurenative.labservices.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.CredentialsArgs.builder
      builder.adminUser(args(argsBuilder).build)

    /**
     * @param imageReference The image configuration for lab virtual machines.
     * @return builder
     */
    inline def imageReference(args: Endofunction[com.pulumi.azurenative.labservices.inputs.ImageReferenceArgs.Builder]):
        com.pulumi.azurenative.labservices.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.ImageReferenceArgs.builder
      builder.imageReference(args(argsBuilder).build)

    /**
     * @param nonAdminUser Credentials for the non-admin user on the VM, if one exists.
     * @return builder
     */
    inline def nonAdminUser(args: Endofunction[com.pulumi.azurenative.labservices.inputs.CredentialsArgs.Builder]):
        com.pulumi.azurenative.labservices.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.CredentialsArgs.builder
      builder.nonAdminUser(args(argsBuilder).build)

    /**
     * @param sku The SKU for the lab. Defines the type of virtual machines used in the lab.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.labservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.labservices.inputs.VirtualMachineProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.labservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)
