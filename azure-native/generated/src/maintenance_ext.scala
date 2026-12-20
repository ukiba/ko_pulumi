package org.ukiba.ko_pulumi
package azurenative

object maintenance_ext:
  extension (builder: com.pulumi.azurenative.maintenance.ConfigurationAssignmentArgs.Builder)
    /**
     * @param filter Properties of the configuration assignment
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.ConfigurationAssignmentFilterPropertiesArgs.Builder]):
        com.pulumi.azurenative.maintenance.ConfigurationAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.ConfigurationAssignmentFilterPropertiesArgs.builder
      builder.filter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.maintenance.ConfigurationAssignmentParentArgs.Builder)
    /**
     * @param filter Properties of the configuration assignment
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.ConfigurationAssignmentFilterPropertiesArgs.Builder]):
        com.pulumi.azurenative.maintenance.ConfigurationAssignmentParentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.ConfigurationAssignmentFilterPropertiesArgs.builder
      builder.filter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.maintenance.ConfigurationAssignmentsForResourceGroupArgs.Builder)
    /**
     * @param filter Properties of the configuration assignment
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.ConfigurationAssignmentFilterPropertiesArgs.Builder]):
        com.pulumi.azurenative.maintenance.ConfigurationAssignmentsForResourceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.ConfigurationAssignmentFilterPropertiesArgs.builder
      builder.filter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.maintenance.ConfigurationAssignmentsForSubscriptionArgs.Builder)
    /**
     * @param filter Properties of the configuration assignment
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.ConfigurationAssignmentFilterPropertiesArgs.Builder]):
        com.pulumi.azurenative.maintenance.ConfigurationAssignmentsForSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.ConfigurationAssignmentFilterPropertiesArgs.builder
      builder.filter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.maintenance.MaintenanceConfigurationArgs.Builder)
    /**
     * @param installPatches The input parameters to be passed to the patch run operation.
     * @return builder
     */
    inline def installPatches(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.InputPatchConfigurationArgs.Builder]):
        com.pulumi.azurenative.maintenance.MaintenanceConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.InputPatchConfigurationArgs.builder
      builder.installPatches(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.maintenance.inputs.ConfigurationAssignmentFilterPropertiesArgs.Builder)
    /**
     * @param tagSettings Tag settings for the VM.
     * @return builder
     */
    inline def tagSettings(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.TagSettingsPropertiesArgs.Builder]):
        com.pulumi.azurenative.maintenance.inputs.ConfigurationAssignmentFilterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.TagSettingsPropertiesArgs.builder
      builder.tagSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.maintenance.inputs.InputPatchConfigurationArgs.Builder)
    /**
     * @param linuxParameters Input parameters specific to patching Linux machine. For Windows machines, do not pass this property.
     * @return builder
     */
    inline def linuxParameters(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.InputLinuxParametersArgs.Builder]):
        com.pulumi.azurenative.maintenance.inputs.InputPatchConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.InputLinuxParametersArgs.builder
      builder.linuxParameters(args(argsBuilder).build)

    /**
     * @param windowsParameters Input parameters specific to patching a Windows machine. For Linux machines, do not pass this property.
     * @return builder
     */
    inline def windowsParameters(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.InputWindowsParametersArgs.Builder]):
        com.pulumi.azurenative.maintenance.inputs.InputPatchConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.InputWindowsParametersArgs.builder
      builder.windowsParameters(args(argsBuilder).build)
