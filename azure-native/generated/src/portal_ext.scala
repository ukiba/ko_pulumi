package org.ukiba.ko_pulumi
package azurenative

object portal_ext:
  extension (builder: com.pulumi.azurenative.portal.ConsoleArgs.Builder)
    /**
     * @param properties Cloud shell properties for creating a console.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.portal.inputs.ConsoleCreatePropertiesArgs.Builder]):
        com.pulumi.azurenative.portal.ConsoleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.ConsoleCreatePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.portal.DashboardArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.portal.inputs.DashboardPropertiesWithProvisioningStateArgs.Builder]):
        com.pulumi.azurenative.portal.DashboardArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.DashboardPropertiesWithProvisioningStateArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.portal.TenantConfigurationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.portal.inputs.ConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.portal.TenantConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.ConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.portal.UserSettingsArgs.Builder)
    /**
     * @param properties The cloud shell user settings properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.portal.inputs.UserPropertiesArgs.Builder]):
        com.pulumi.azurenative.portal.UserSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.UserPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.portal.UserSettingsWithLocationArgs.Builder)
    /**
     * @param properties The cloud shell user settings properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.portal.inputs.UserPropertiesArgs.Builder]):
        com.pulumi.azurenative.portal.UserSettingsWithLocationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.UserPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.portal.inputs.DashboardLensArgs.Builder)
    /**
     * @param parts The dashboard parts.
     * @return builder
     */
    inline def parts(args: Endofunction[com.pulumi.azurenative.portal.inputs.DashboardPartsArgs.Builder]*):
        com.pulumi.azurenative.portal.inputs.DashboardLensArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.portal.inputs.DashboardPartsArgs.builder
      builder.parts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.portal.inputs.DashboardPartsArgs.Builder)
    /**
     * @param metadata The dashboard&#39;s part metadata.
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.portal.inputs.DashboardPartMetadataArgs.Builder]):
        com.pulumi.azurenative.portal.inputs.DashboardPartsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.DashboardPartMetadataArgs.builder
      builder.metadata(args(argsBuilder).build)

    /**
     * @param position The dashboard&#39;s part position.
     * @return builder
     */
    inline def position(args: Endofunction[com.pulumi.azurenative.portal.inputs.DashboardPartsPositionArgs.Builder]):
        com.pulumi.azurenative.portal.inputs.DashboardPartsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.DashboardPartsPositionArgs.builder
      builder.position(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.portal.inputs.DashboardPropertiesWithProvisioningStateArgs.Builder)
    /**
     * @param lenses The dashboard lenses.
     * @return builder
     */
    inline def lenses(args: Endofunction[com.pulumi.azurenative.portal.inputs.DashboardLensArgs.Builder]*):
        com.pulumi.azurenative.portal.inputs.DashboardPropertiesWithProvisioningStateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.portal.inputs.DashboardLensArgs.builder
      builder.lenses(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.portal.inputs.UserPropertiesArgs.Builder)
    /**
     * @param storageProfile The storage profile of the user settings.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.portal.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.portal.inputs.UserPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

    /**
     * @param terminalSettings Settings for terminal appearance.
     * @return builder
     */
    inline def terminalSettings(args: Endofunction[com.pulumi.azurenative.portal.inputs.TerminalSettingsArgs.Builder]):
        com.pulumi.azurenative.portal.inputs.UserPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.portal.inputs.TerminalSettingsArgs.builder
      builder.terminalSettings(args(argsBuilder).build)
