package org.ukiba.ko_pulumi
package azurenative

object automanage_ext:
  extension (builder: com.pulumi.azurenative.automanage.ConfigurationProfileArgs.Builder)
    /**
     * @param properties Properties of the configuration profile.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.automanage.inputs.ConfigurationProfilePropertiesArgs.Builder]):
        com.pulumi.azurenative.automanage.ConfigurationProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.ConfigurationProfilePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automanage.ConfigurationProfileAssignmentArgs.Builder)
    /**
     * @param properties Properties of the configuration profile assignment.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.automanage.inputs.ConfigurationProfileAssignmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.automanage.ConfigurationProfileAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.ConfigurationProfileAssignmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automanage.ConfigurationProfileHCIAssignmentArgs.Builder)
    /**
     * @param properties Properties of the configuration profile assignment.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.automanage.inputs.ConfigurationProfileAssignmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.automanage.ConfigurationProfileHCIAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.ConfigurationProfileAssignmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automanage.ConfigurationProfileHCRPAssignmentArgs.Builder)
    /**
     * @param properties Properties of the configuration profile assignment.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.automanage.inputs.ConfigurationProfileAssignmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.automanage.ConfigurationProfileHCRPAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.ConfigurationProfileAssignmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automanage.ConfigurationProfilesVersionArgs.Builder)
    /**
     * @param properties Properties of the configuration profile.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.automanage.inputs.ConfigurationProfilePropertiesArgs.Builder]):
        com.pulumi.azurenative.automanage.ConfigurationProfilesVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.ConfigurationProfilePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)
