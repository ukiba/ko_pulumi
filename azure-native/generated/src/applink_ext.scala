package org.ukiba.ko_pulumi
package azurenative

object applink_ext:
  extension (builder: com.pulumi.azurenative.applink.AppLinkArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.applink.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.applink.AppLinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applink.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.applink.AppLinkMemberArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.applink.inputs.AppLinkMemberPropertiesArgs.Builder]):
        com.pulumi.azurenative.applink.AppLinkMemberArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applink.inputs.AppLinkMemberPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.applink.inputs.AppLinkMemberPropertiesArgs.Builder)
    /**
     * @param connectivityProfile Connectivity profile.
     * @return builder
     */
    inline def connectivityProfile(args: Endofunction[com.pulumi.azurenative.applink.inputs.ConnectivityProfileArgs.Builder]):
        com.pulumi.azurenative.applink.inputs.AppLinkMemberPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applink.inputs.ConnectivityProfileArgs.builder
      builder.connectivityProfile(args(argsBuilder).build)

    /**
     * @param metadata AppLink Member Metadata
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.applink.inputs.MetadataArgs.Builder]):
        com.pulumi.azurenative.applink.inputs.AppLinkMemberPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applink.inputs.MetadataArgs.builder
      builder.metadata(args(argsBuilder).build)

    /**
     * @param upgradeProfile Upgrade profile.
     * @return builder
     */
    inline def upgradeProfile(args: Endofunction[com.pulumi.azurenative.applink.inputs.UpgradeProfileArgs.Builder]):
        com.pulumi.azurenative.applink.inputs.AppLinkMemberPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applink.inputs.UpgradeProfileArgs.builder
      builder.upgradeProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.applink.inputs.ConnectivityProfileArgs.Builder)
    /**
     * @param eastWestGateway East-West gateway profile.
     * @return builder
     */
    inline def eastWestGateway(args: Endofunction[com.pulumi.azurenative.applink.inputs.EastWestGatewayProfileArgs.Builder]):
        com.pulumi.azurenative.applink.inputs.ConnectivityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applink.inputs.EastWestGatewayProfileArgs.builder
      builder.eastWestGateway(args(argsBuilder).build)

    /**
     * @param privateConnect Private connect profile.
     * @return builder
     */
    inline def privateConnect(args: Endofunction[com.pulumi.azurenative.applink.inputs.PrivateConnectProfileArgs.Builder]):
        com.pulumi.azurenative.applink.inputs.ConnectivityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applink.inputs.PrivateConnectProfileArgs.builder
      builder.privateConnect(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.applink.inputs.UpgradeProfileArgs.Builder)
    /**
     * @param fullyManagedUpgradeProfile Fully managed upgrade profile.
     * @return builder
     */
    inline def fullyManagedUpgradeProfile(args: Endofunction[com.pulumi.azurenative.applink.inputs.FullyManagedUpgradeProfileArgs.Builder]):
        com.pulumi.azurenative.applink.inputs.UpgradeProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applink.inputs.FullyManagedUpgradeProfileArgs.builder
      builder.fullyManagedUpgradeProfile(args(argsBuilder).build)

    /**
     * @param selfManagedUpgradeProfile Self managed upgrade profile.
     * @return builder
     */
    inline def selfManagedUpgradeProfile(args: Endofunction[com.pulumi.azurenative.applink.inputs.SelfManagedUpgradeProfileArgs.Builder]):
        com.pulumi.azurenative.applink.inputs.UpgradeProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applink.inputs.SelfManagedUpgradeProfileArgs.builder
      builder.selfManagedUpgradeProfile(args(argsBuilder).build)
