package org.ukiba.ko_pulumi
package azurenative

object databasefleetmanager_ext:
  extension (builder: com.pulumi.azurenative.databasefleetmanager.FirewallRuleArgs.Builder)
    /**
     * @param properties A Firewall rule properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.FirewallRulePropertiesArgs.Builder]):
        com.pulumi.azurenative.databasefleetmanager.FirewallRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.FirewallRulePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databasefleetmanager.FleetArgs.Builder)
    /**
     * @param properties The fleet properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.FleetPropertiesArgs.Builder]):
        com.pulumi.azurenative.databasefleetmanager.FleetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.FleetPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databasefleetmanager.FleetDatabaseArgs.Builder)
    /**
     * @param properties Fleet database properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.FleetDatabasePropertiesArgs.Builder]):
        com.pulumi.azurenative.databasefleetmanager.FleetDatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.FleetDatabasePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databasefleetmanager.FleetTierArgs.Builder)
    /**
     * @param properties A Fleet tier properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.FleetTierPropertiesArgs.Builder]):
        com.pulumi.azurenative.databasefleetmanager.FleetTierArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.FleetTierPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databasefleetmanager.FleetspaceArgs.Builder)
    /**
     * @param properties A Fleetspace properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.FleetspacePropertiesArgs.Builder]):
        com.pulumi.azurenative.databasefleetmanager.FleetspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.FleetspacePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databasefleetmanager.inputs.FleetDatabasePropertiesArgs.Builder)
    /**
     * @param identity Identity property.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.databasefleetmanager.inputs.FleetDatabasePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param transparentDataEncryption Transparent Data Encryption properties
     * @return builder
     */
    inline def transparentDataEncryption(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.TransparentDataEncryptionArgs.Builder]):
        com.pulumi.azurenative.databasefleetmanager.inputs.FleetDatabasePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.TransparentDataEncryptionArgs.builder
      builder.transparentDataEncryption(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databasefleetmanager.inputs.FleetspacePropertiesArgs.Builder)
    /**
     * @param mainPrincipal Main Microsoft Entra ID principal that has admin access to all databases in the fleetspace.
     * @return builder
     */
    inline def mainPrincipal(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.MainPrincipalArgs.Builder]):
        com.pulumi.azurenative.databasefleetmanager.inputs.FleetspacePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.MainPrincipalArgs.builder
      builder.mainPrincipal(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databasefleetmanager.inputs.IdentityArgs.Builder)
    /**
     * @param userAssignedIdentities User identity ids
     * @return builder
     */
    inline def userAssignedIdentities(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.DatabaseIdentityArgs.Builder]*):
        com.pulumi.azurenative.databasefleetmanager.inputs.IdentityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.DatabaseIdentityArgs.builder
      builder.userAssignedIdentities(args.map(_(argsBuilder).build)*)
