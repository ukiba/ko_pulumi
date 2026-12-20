package org.ukiba.ko_pulumi
package azurenative

object guestconfiguration_ext:
  extension (builder: com.pulumi.azurenative.guestconfiguration.GuestConfigurationAssignmentArgs.Builder)
    /**
     * @param properties Properties of the Guest configuration assignment.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationAssignmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.guestconfiguration.GuestConfigurationAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationAssignmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.guestconfiguration.GuestConfigurationAssignmentsVMSSArgs.Builder)
    /**
     * @param properties Properties of the Guest configuration assignment.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationAssignmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.guestconfiguration.GuestConfigurationAssignmentsVMSSArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationAssignmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.guestconfiguration.GuestConfigurationConnectedVMwarevSphereAssignmentArgs.Builder)
    /**
     * @param properties Properties of the Guest configuration assignment.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationAssignmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.guestconfiguration.GuestConfigurationConnectedVMwarevSphereAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationAssignmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.guestconfiguration.GuestConfigurationHCRPAssignmentArgs.Builder)
    /**
     * @param properties Properties of the Guest configuration assignment.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationAssignmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.guestconfiguration.GuestConfigurationHCRPAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationAssignmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationAssignmentPropertiesArgs.Builder)
    /**
     * @param guestConfiguration The guest configuration to assign.
     * @return builder
     */
    inline def guestConfiguration(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationNavigationArgs.Builder]):
        com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationAssignmentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationNavigationArgs.builder
      builder.guestConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationNavigationArgs.Builder)
    /**
     * @param configurationParameter The configuration parameters for the guest configuration.
     * @return builder
     */
    inline def configurationParameter(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.ConfigurationParameterArgs.Builder]*):
        com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationNavigationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.ConfigurationParameterArgs.builder
      builder.configurationParameter(args.map(_(argsBuilder).build)*)

    /**
     * @param configurationProtectedParameter The protected configuration parameters for the guest configuration.
     * @return builder
     */
    inline def configurationProtectedParameter(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.ConfigurationParameterArgs.Builder]*):
        com.pulumi.azurenative.guestconfiguration.inputs.GuestConfigurationNavigationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.ConfigurationParameterArgs.builder
      builder.configurationProtectedParameter(args.map(_(argsBuilder).build)*)
