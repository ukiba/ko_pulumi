package org.ukiba.ko_pulumi
package azurenative

object providerhub_ext:
  extension (builder: com.pulumi.azurenative.providerhub.AuthorizedApplicationArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.AuthorizedApplicationPropertiesArgs.Builder]):
        com.pulumi.azurenative.providerhub.AuthorizedApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.AuthorizedApplicationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.CustomRolloutArgs.Builder)
    /**
     * @param properties Properties of the rollout.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesArgs.Builder]):
        com.pulumi.azurenative.providerhub.CustomRolloutArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.DefaultRolloutArgs.Builder)
    /**
     * @param properties Properties of the rollout.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesArgs.Builder]):
        com.pulumi.azurenative.providerhub.DefaultRolloutArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.NotificationRegistrationArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.NotificationRegistrationPropertiesArgs.Builder]):
        com.pulumi.azurenative.providerhub.NotificationRegistrationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.NotificationRegistrationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.ProviderRegistrationArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder]):
        com.pulumi.azurenative.providerhub.ProviderRegistrationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.ResourceTypeRegistrationArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder]):
        com.pulumi.azurenative.providerhub.ResourceTypeRegistrationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.SkusArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SkuResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.providerhub.SkusArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.SkuResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.SkusNestedResourceTypeFirstArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SkuResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.providerhub.SkusNestedResourceTypeFirstArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.SkuResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.SkusNestedResourceTypeSecondArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SkuResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.providerhub.SkusNestedResourceTypeSecondArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.SkuResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.SkusNestedResourceTypeThirdArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SkuResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.providerhub.SkusNestedResourceTypeThirdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.SkuResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.AuthorizedApplicationPropertiesArgs.Builder)
    /**
     * @param dataAuthorizations The authorizations that determine the level of data access permissions on the specified resource types.
     * @return builder
     */
    inline def dataAuthorizations(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ApplicationDataAuthorizationArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.AuthorizedApplicationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ApplicationDataAuthorizationArgs.builder
      builder.dataAuthorizations(args.map(_(argsBuilder).build)*)

    inline def providerAuthorization(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ApplicationProviderAuthorizationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.AuthorizedApplicationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ApplicationProviderAuthorizationArgs.builder
      builder.providerAuthorization(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesArgs.Builder)
    /**
     * @param specification The specification.
     * @return builder
     */
    inline def specification(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesSpecificationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesSpecificationArgs.builder
      builder.specification(args(argsBuilder).build)

    /**
     * @param status The status.
     * @return builder
     */
    inline def status(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesStatusArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesStatusArgs.builder
      builder.status(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesSpecificationArgs.Builder)
    /**
     * @param autoProvisionConfig The auto provisioning configuration.
     * @return builder
     */
    inline def autoProvisionConfig(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.CustomRolloutSpecificationAutoProvisionConfigArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesSpecificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.CustomRolloutSpecificationAutoProvisionConfigArgs.builder
      builder.autoProvisionConfig(args(argsBuilder).build)

    /**
     * @param canary The canary region configuration.
     * @return builder
     */
    inline def canary(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.CustomRolloutSpecificationCanaryArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesSpecificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.CustomRolloutSpecificationCanaryArgs.builder
      builder.canary(args(argsBuilder).build)

    /**
     * @param providerRegistration The provider registration.
     * @return builder
     */
    inline def providerRegistration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.CustomRolloutSpecificationProviderRegistrationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesSpecificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.CustomRolloutSpecificationProviderRegistrationArgs.builder
      builder.providerRegistration(args(argsBuilder).build)

    /**
     * @param resourceTypeRegistrations The resource type registrations.
     * @return builder
     */
    inline def resourceTypeRegistrations(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesSpecificationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationArgs.builder
      builder.resourceTypeRegistrations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesStatusArgs.Builder)
    /**
     * @param failedOrSkippedRegions The failed or skipped regions.
     * @return builder
     */
    inline def failedOrSkippedRegions(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.providerhub.inputs.ExtendedErrorInfoArgs.Builder, com.pulumi.azurenative.providerhub.inputs.ExtendedErrorInfoArgs]]):
        com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesStatusArgs.Builder =
      builder.failedOrSkippedRegions(entries(MapEntries.empty(args => args(com.pulumi.azurenative.providerhub.inputs.ExtendedErrorInfoArgs.builder).build)).asJava)

    /**
     * @param manifestCheckinStatus The manifest checkin status.
     * @return builder
     */
    inline def manifestCheckinStatus(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.CustomRolloutStatusManifestCheckinStatusArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.CustomRolloutPropertiesStatusArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.CustomRolloutStatusManifestCheckinStatusArgs.builder
      builder.manifestCheckinStatus(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.CustomRolloutSpecificationProviderRegistrationArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.CustomRolloutSpecificationProviderRegistrationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesArgs.Builder)
    /**
     * @param specification The default rollout specification.
     * @return builder
     */
    inline def specification(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesSpecificationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesSpecificationArgs.builder
      builder.specification(args(argsBuilder).build)

    /**
     * @param status The default rollout status.
     * @return builder
     */
    inline def status(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesStatusArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesStatusArgs.builder
      builder.status(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesSpecificationArgs.Builder)
    /**
     * @param autoProvisionConfig The auto provisioning config.
     * @return builder
     */
    inline def autoProvisionConfig(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationAutoProvisionConfigArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesSpecificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationAutoProvisionConfigArgs.builder
      builder.autoProvisionConfig(args(argsBuilder).build)

    /**
     * @param canary The canary traffic region configuration.
     * @return builder
     */
    inline def canary(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationCanaryArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesSpecificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationCanaryArgs.builder
      builder.canary(args(argsBuilder).build)

    /**
     * @param expeditedRollout The expedited rollout definition.
     * @return builder
     */
    inline def expeditedRollout(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationExpeditedRolloutArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesSpecificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationExpeditedRolloutArgs.builder
      builder.expeditedRollout(args(argsBuilder).build)

    /**
     * @param highTraffic The high traffic region configuration.
     * @return builder
     */
    inline def highTraffic(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationHighTrafficArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesSpecificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationHighTrafficArgs.builder
      builder.highTraffic(args(argsBuilder).build)

    /**
     * @param lowTraffic The low traffic region configuration.
     * @return builder
     */
    inline def lowTraffic(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationLowTrafficArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesSpecificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationLowTrafficArgs.builder
      builder.lowTraffic(args(argsBuilder).build)

    /**
     * @param mediumTraffic The medium traffic region configuration.
     * @return builder
     */
    inline def mediumTraffic(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationMediumTrafficArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesSpecificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationMediumTrafficArgs.builder
      builder.mediumTraffic(args(argsBuilder).build)

    /**
     * @param providerRegistration The provider registration.
     * @return builder
     */
    inline def providerRegistration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationProviderRegistrationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesSpecificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationProviderRegistrationArgs.builder
      builder.providerRegistration(args(argsBuilder).build)

    /**
     * @param resourceTypeRegistrations The resource type registrations.
     * @return builder
     */
    inline def resourceTypeRegistrations(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesSpecificationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationArgs.builder
      builder.resourceTypeRegistrations(args.map(_(argsBuilder).build)*)

    /**
     * @param restOfTheWorldGroupOne The rest of the world group one region configuration.
     * @return builder
     */
    inline def restOfTheWorldGroupOne(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationRestOfTheWorldGroupOneArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesSpecificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationRestOfTheWorldGroupOneArgs.builder
      builder.restOfTheWorldGroupOne(args(argsBuilder).build)

    /**
     * @param restOfTheWorldGroupTwo The rest of the world group two region configuration.
     * @return builder
     */
    inline def restOfTheWorldGroupTwo(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationRestOfTheWorldGroupTwoArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesSpecificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationRestOfTheWorldGroupTwoArgs.builder
      builder.restOfTheWorldGroupTwo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesStatusArgs.Builder)
    /**
     * @param failedOrSkippedRegions The failed or skipped regions.
     * @return builder
     */
    inline def failedOrSkippedRegions(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.providerhub.inputs.ExtendedErrorInfoArgs.Builder, com.pulumi.azurenative.providerhub.inputs.ExtendedErrorInfoArgs]]):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesStatusArgs.Builder =
      builder.failedOrSkippedRegions(entries(MapEntries.empty(args => args(com.pulumi.azurenative.providerhub.inputs.ExtendedErrorInfoArgs.builder).build)).asJava)

    /**
     * @param manifestCheckinStatus The manifest checkin status.
     * @return builder
     */
    inline def manifestCheckinStatus(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.DefaultRolloutStatusManifestCheckinStatusArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutPropertiesStatusArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.DefaultRolloutStatusManifestCheckinStatusArgs.builder
      builder.manifestCheckinStatus(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationProviderRegistrationArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.DefaultRolloutSpecificationProviderRegistrationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ExtendedErrorInfoArgs.Builder)
    /**
     * @param additionalInfo The additional error information.
     * @return builder
     */
    inline def additionalInfo(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.TypedErrorInfoArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ExtendedErrorInfoArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.TypedErrorInfoArgs.builder
      builder.additionalInfo(args.map(_(argsBuilder).build)*)

    /**
     * @param details The error details.
     * @return builder
     */
    inline def details(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ExtendedErrorInfoArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ExtendedErrorInfoArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ExtendedErrorInfoArgs.builder
      builder.details(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.FanoutLinkedNotificationRuleArgs.Builder)
    /**
     * @param dstsConfiguration The dsts configuration.
     * @return builder
     */
    inline def dstsConfiguration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.FanoutLinkedNotificationRuleDstsConfigurationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.FanoutLinkedNotificationRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.FanoutLinkedNotificationRuleDstsConfigurationArgs.builder
      builder.dstsConfiguration(args(argsBuilder).build)

    /**
     * @param endpoints The endpoints.
     * @return builder
     */
    inline def endpoints(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderEndpointArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.FanoutLinkedNotificationRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderEndpointArgs.builder
      builder.endpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param tokenAuthConfiguration The token auth configuration.
     * @return builder
     */
    inline def tokenAuthConfiguration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.TokenAuthConfigurationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.FanoutLinkedNotificationRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.TokenAuthConfigurationArgs.builder
      builder.tokenAuthConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.FilterRuleArgs.Builder)
    /**
     * @param endpointInformation The endpoint information.
     * @return builder
     */
    inline def endpointInformation(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.EndpointInformationArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.FilterRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.EndpointInformationArgs.builder
      builder.endpointInformation(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.LoggingRuleArgs.Builder)
    /**
     * @param hiddenPropertyPaths The hidden property paths.
     * @return builder
     */
    inline def hiddenPropertyPaths(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.LoggingRuleHiddenPropertyPathsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.LoggingRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.LoggingRuleHiddenPropertyPathsArgs.builder
      builder.hiddenPropertyPaths(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.NotificationRegistrationPropertiesArgs.Builder)
    /**
     * @param notificationEndpoints The notification endpoints.
     * @return builder
     */
    inline def notificationEndpoints(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.NotificationEndpointArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.NotificationRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.NotificationEndpointArgs.builder
      builder.notificationEndpoints(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.OpenApiConfigurationArgs.Builder)
    /**
     * @param validation The open api validation.
     * @return builder
     */
    inline def validation(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.OpenApiValidationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.OpenApiConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.OpenApiValidationArgs.builder
      builder.validation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ProviderHubMetadataThirdPartyProviderAuthorizationArgs.Builder)
    /**
     * @param authorizations The authorizations.
     * @return builder
     */
    inline def authorizations(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.LightHouseAuthorizationArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ProviderHubMetadataThirdPartyProviderAuthorizationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.LightHouseAuthorizationArgs.builder
      builder.authorizations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder)
    /**
     * @param capabilities The capabilities.
     * @return builder
     */
    inline def capabilities(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderCapabilitiesArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderCapabilitiesArgs.builder
      builder.capabilities(args.map(_(argsBuilder).build)*)

    /**
     * @param dstsConfiguration The dsts configuration.
     * @return builder
     */
    inline def dstsConfiguration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesDstsConfigurationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesDstsConfigurationArgs.builder
      builder.dstsConfiguration(args(argsBuilder).build)

    /**
     * @param featuresRule The features rule.
     * @return builder
     */
    inline def featuresRule(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesFeaturesRuleArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesFeaturesRuleArgs.builder
      builder.featuresRule(args(argsBuilder).build)

    /**
     * @param globalNotificationEndpoints The global notification endpoints.
     * @return builder
     */
    inline def globalNotificationEndpoints(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderEndpointArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderEndpointArgs.builder
      builder.globalNotificationEndpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedNotificationRules The linked notification rules.
     * @return builder
     */
    inline def linkedNotificationRules(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.FanoutLinkedNotificationRuleArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.FanoutLinkedNotificationRuleArgs.builder
      builder.linkedNotificationRules(args.map(_(argsBuilder).build)*)

    /**
     * @param management The resource provider management.
     * @return builder
     */
    inline def management(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesManagementArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesManagementArgs.builder
      builder.management(args(argsBuilder).build)

    /**
     * @param managementGroupGlobalNotificationEndpoints Management groups global notification endpoints.
     * @return builder
     */
    inline def managementGroupGlobalNotificationEndpoints(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderEndpointArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderEndpointArgs.builder
      builder.managementGroupGlobalNotificationEndpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param notificationSettings Notification settings.
     * @return builder
     */
    inline def notificationSettings(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesNotificationSettingsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesNotificationSettingsArgs.builder
      builder.notificationSettings(args(argsBuilder).build)

    /**
     * @param notifications The notifications.
     * @return builder
     */
    inline def notifications(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.NotificationArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.NotificationArgs.builder
      builder.notifications(args.map(_(argsBuilder).build)*)

    /**
     * @param privateResourceProviderConfiguration The private resource provider configuration.
     * @return builder
     */
    inline def privateResourceProviderConfiguration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesPrivateResourceProviderConfigurationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesPrivateResourceProviderConfigurationArgs.builder
      builder.privateResourceProviderConfiguration(args(argsBuilder).build)

    /**
     * @param providerAuthentication The provider authentication.
     * @return builder
     */
    inline def providerAuthentication(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesProviderAuthenticationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesProviderAuthenticationArgs.builder
      builder.providerAuthentication(args(argsBuilder).build)

    /**
     * @param providerAuthorizations The provider authorizations.
     * @return builder
     */
    inline def providerAuthorizations(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationArgs.builder
      builder.providerAuthorizations(args.map(_(argsBuilder).build)*)

    /**
     * @param providerHubMetadata The provider hub metadata.
     * @return builder
     */
    inline def providerHubMetadata(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesProviderHubMetadataArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesProviderHubMetadataArgs.builder
      builder.providerHubMetadata(args(argsBuilder).build)

    /**
     * @param requestHeaderOptions The request header options.
     * @return builder
     */
    inline def requestHeaderOptions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesRequestHeaderOptionsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesRequestHeaderOptionsArgs.builder
      builder.requestHeaderOptions(args(argsBuilder).build)

    /**
     * @param resourceGroupLockOptionDuringMove Resource group lock option during move.
     * @return builder
     */
    inline def resourceGroupLockOptionDuringMove(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesResourceGroupLockOptionDuringMoveArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesResourceGroupLockOptionDuringMoveArgs.builder
      builder.resourceGroupLockOptionDuringMove(args(argsBuilder).build)

    /**
     * @param resourceHydrationAccounts resource hydration accounts
     * @return builder
     */
    inline def resourceHydrationAccounts(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceHydrationAccountArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceHydrationAccountArgs.builder
      builder.resourceHydrationAccounts(args.map(_(argsBuilder).build)*)

    /**
     * @param resourceProviderAuthorizationRules The resource provider authorization rules.
     * @return builder
     */
    inline def resourceProviderAuthorizationRules(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationRulesArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationRulesArgs.builder
      builder.resourceProviderAuthorizationRules(args(argsBuilder).build)

    /**
     * @param responseOptions Response options.
     * @return builder
     */
    inline def responseOptions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesResponseOptionsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesResponseOptionsArgs.builder
      builder.responseOptions(args(argsBuilder).build)

    /**
     * @param services The services.
     * @return builder
     */
    inline def services(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderServiceArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderServiceArgs.builder
      builder.services(args.map(_(argsBuilder).build)*)

    /**
     * @param subscriptionLifecycleNotificationSpecifications The subscription lifecycle notification specifications.
     * @return builder
     */
    inline def subscriptionLifecycleNotificationSpecifications(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesSubscriptionLifecycleNotificationSpecificationsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesSubscriptionLifecycleNotificationSpecificationsArgs.builder
      builder.subscriptionLifecycleNotificationSpecifications(args(argsBuilder).build)

    /**
     * @param templateDeploymentOptions The template deployment options.
     * @return builder
     */
    inline def templateDeploymentOptions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesTemplateDeploymentOptionsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesTemplateDeploymentOptionsArgs.builder
      builder.templateDeploymentOptions(args(argsBuilder).build)

    /**
     * @param tokenAuthConfiguration The token auth configuration.
     * @return builder
     */
    inline def tokenAuthConfiguration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.TokenAuthConfigurationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.TokenAuthConfigurationArgs.builder
      builder.tokenAuthConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesProviderHubMetadataArgs.Builder)
    /**
     * @param providerAuthentication The provider authentication.
     * @return builder
     */
    inline def providerAuthentication(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ProviderHubMetadataProviderAuthenticationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesProviderHubMetadataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ProviderHubMetadataProviderAuthenticationArgs.builder
      builder.providerAuthentication(args(argsBuilder).build)

    /**
     * @param providerAuthorizations The provider authorizations.
     * @return builder
     */
    inline def providerAuthorizations(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesProviderHubMetadataArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationArgs.builder
      builder.providerAuthorizations(args.map(_(argsBuilder).build)*)

    /**
     * @param thirdPartyProviderAuthorization The third party provider authorization.
     * @return builder
     */
    inline def thirdPartyProviderAuthorization(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ProviderHubMetadataThirdPartyProviderAuthorizationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesProviderHubMetadataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ProviderHubMetadataThirdPartyProviderAuthorizationArgs.builder
      builder.thirdPartyProviderAuthorization(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesSubscriptionLifecycleNotificationSpecificationsArgs.Builder)
    /**
     * @param subscriptionStateOverrideActions The subscription state override actions.
     * @return builder
     */
    inline def subscriptionStateOverrideActions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SubscriptionStateOverrideActionArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ProviderRegistrationPropertiesSubscriptionLifecycleNotificationSpecificationsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.SubscriptionStateOverrideActionArgs.builder
      builder.subscriptionStateOverrideActions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.QuotaRuleArgs.Builder)
    /**
     * @param locationRules The location rules.
     * @return builder
     */
    inline def locationRules(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.LocationQuotaRuleArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.QuotaRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.LocationQuotaRuleArgs.builder
      builder.locationRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationArgs.Builder)
    /**
     * @param allowedThirdPartyExtensions The allowed third party extensions.
     * @return builder
     */
    inline def allowedThirdPartyExtensions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ThirdPartyExtensionArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ThirdPartyExtensionArgs.builder
      builder.allowedThirdPartyExtensions(args.map(_(argsBuilder).build)*)

    /**
     * @param managedByAuthorization Managed by authorization.
     * @return builder
     */
    inline def managedByAuthorization(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationManagedByAuthorizationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationManagedByAuthorizationArgs.builder
      builder.managedByAuthorization(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationManagedByAuthorizationArgs.Builder)
    inline def additionalAuthorizations(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.AdditionalAuthorizationArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationManagedByAuthorizationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.AdditionalAuthorizationArgs.builder
      builder.additionalAuthorizations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationRulesArgs.Builder)
    /**
     * @param asyncOperationPollingRules The async operation polling rules.
     * @return builder
     */
    inline def asyncOperationPollingRules(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.AsyncOperationPollingRulesArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationRulesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.AsyncOperationPollingRulesArgs.builder
      builder.asyncOperationPollingRules(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ResourceProviderEndpointArgs.Builder)
    /**
     * @param featuresRule The feature rules.
     * @return builder
     */
    inline def featuresRule(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderEndpointFeaturesRuleArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceProviderEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderEndpointFeaturesRuleArgs.builder
      builder.featuresRule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesManagementArgs.Builder)
    /**
     * @param errorResponseMessageOptions Options for error response messages.
     * @return builder
     */
    inline def errorResponseMessageOptions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderManagementErrorResponseMessageOptionsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesManagementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderManagementErrorResponseMessageOptionsArgs.builder
      builder.errorResponseMessageOptions(args(argsBuilder).build)

    /**
     * @param expeditedRolloutMetadata Metadata for expedited rollout.
     * @return builder
     */
    inline def expeditedRolloutMetadata(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderManagementExpeditedRolloutMetadataArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesManagementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderManagementExpeditedRolloutMetadataArgs.builder
      builder.expeditedRolloutMetadata(args(argsBuilder).build)

    /**
     * @param resourceAccessRoles The resource access roles.
     * @return builder
     */
    inline def resourceAccessRoles(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceAccessRoleArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesManagementArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceAccessRoleArgs.builder
      builder.resourceAccessRoles(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceTreeInfos The service tree infos.
     * @return builder
     */
    inline def serviceTreeInfos(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ServiceTreeInfoArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesManagementArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ServiceTreeInfoArgs.builder
      builder.serviceTreeInfos(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesNotificationSettingsArgs.Builder)
    inline def subscriberSettings(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SubscriberSettingArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceProviderManifestPropertiesNotificationSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.SubscriberSettingArgs.builder
      builder.subscriberSettings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ResourceTypeEndpointArgs.Builder)
    /**
     * @param dstsConfiguration The dsts configuration.
     * @return builder
     */
    inline def dstsConfiguration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeEndpointDstsConfigurationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeEndpointDstsConfigurationArgs.builder
      builder.dstsConfiguration(args(argsBuilder).build)

    /**
     * @param extensions The extensions.
     * @return builder
     */
    inline def extensions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeExtensionArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeExtensionArgs.builder
      builder.extensions(args.map(_(argsBuilder).build)*)

    /**
     * @param featuresRule The features rule.
     * @return builder
     */
    inline def featuresRule(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeEndpointFeaturesRuleArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeEndpointFeaturesRuleArgs.builder
      builder.featuresRule(args(argsBuilder).build)

    /**
     * @param tokenAuthConfiguration The token auth configuration.
     * @return builder
     */
    inline def tokenAuthConfiguration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.TokenAuthConfigurationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.TokenAuthConfigurationArgs.builder
      builder.tokenAuthConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder)
    /**
     * @param allowedResourceNames The allowed resource names.
     * @return builder
     */
    inline def allowedResourceNames(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.AllowedResourceNameArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.AllowedResourceNameArgs.builder
      builder.allowedResourceNames(args.map(_(argsBuilder).build)*)

    /**
     * @param allowedUnauthorizedActionsExtensions The allowed unauthorized actions extensions.
     * @return builder
     */
    inline def allowedUnauthorizedActionsExtensions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.AllowedUnauthorizedActionsExtensionArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.AllowedUnauthorizedActionsExtensionArgs.builder
      builder.allowedUnauthorizedActionsExtensions(args.map(_(argsBuilder).build)*)

    /**
     * @param apiProfiles The api profiles.
     * @return builder
     */
    inline def apiProfiles(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ApiProfileArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ApiProfileArgs.builder
      builder.apiProfiles(args.map(_(argsBuilder).build)*)

    /**
     * @param asyncTimeoutRules Async timeout rules
     * @return builder
     */
    inline def asyncTimeoutRules(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.AsyncTimeoutRuleArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.AsyncTimeoutRuleArgs.builder
      builder.asyncTimeoutRules(args.map(_(argsBuilder).build)*)

    /**
     * @param authorizationActionMappings The authorization action mappings
     * @return builder
     */
    inline def authorizationActionMappings(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.AuthorizationActionMappingArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.AuthorizationActionMappingArgs.builder
      builder.authorizationActionMappings(args.map(_(argsBuilder).build)*)

    /**
     * @param availabilityZoneRule The availability zone rule.
     * @return builder
     */
    inline def availabilityZoneRule(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesAvailabilityZoneRuleArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesAvailabilityZoneRuleArgs.builder
      builder.availabilityZoneRule(args(argsBuilder).build)

    /**
     * @param capacityRule Capacity rule.
     * @return builder
     */
    inline def capacityRule(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesCapacityRuleArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesCapacityRuleArgs.builder
      builder.capacityRule(args(argsBuilder).build)

    /**
     * @param checkNameAvailabilitySpecifications The check name availability specifications.
     * @return builder
     */
    inline def checkNameAvailabilitySpecifications(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesCheckNameAvailabilitySpecificationsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesCheckNameAvailabilitySpecificationsArgs.builder
      builder.checkNameAvailabilitySpecifications(args(argsBuilder).build)

    /**
     * @param dstsConfiguration The dsts configuration.
     * @return builder
     */
    inline def dstsConfiguration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesDstsConfigurationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesDstsConfigurationArgs.builder
      builder.dstsConfiguration(args(argsBuilder).build)

    /**
     * @param endpoints The extensions.
     * @return builder
     */
    inline def endpoints(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeEndpointArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeEndpointArgs.builder
      builder.endpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param extendedLocations The extended locations.
     * @return builder
     */
    inline def extendedLocations(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ExtendedLocationOptionsArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ExtendedLocationOptionsArgs.builder
      builder.extendedLocations(args.map(_(argsBuilder).build)*)

    /**
     * @param extensionOptions The extension options.
     * @return builder
     */
    inline def extensionOptions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesExtensionOptionsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesExtensionOptionsArgs.builder
      builder.extensionOptions(args(argsBuilder).build)

    /**
     * @param featuresRule The features rule.
     * @return builder
     */
    inline def featuresRule(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesFeaturesRuleArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesFeaturesRuleArgs.builder
      builder.featuresRule(args(argsBuilder).build)

    /**
     * @param identityManagement The identity management.
     * @return builder
     */
    inline def identityManagement(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesIdentityManagementArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesIdentityManagementArgs.builder
      builder.identityManagement(args(argsBuilder).build)

    /**
     * @param legacyPolicy The legacy policy.
     * @return builder
     */
    inline def legacyPolicy(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesLegacyPolicyArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesLegacyPolicyArgs.builder
      builder.legacyPolicy(args(argsBuilder).build)

    /**
     * @param linkedAccessChecks The linked access checks.
     * @return builder
     */
    inline def linkedAccessChecks(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.LinkedAccessCheckArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.LinkedAccessCheckArgs.builder
      builder.linkedAccessChecks(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedNotificationRules The linked notification rules.
     * @return builder
     */
    inline def linkedNotificationRules(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.LinkedNotificationRuleArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.LinkedNotificationRuleArgs.builder
      builder.linkedNotificationRules(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedOperationRules The linked operation rules.
     * @return builder
     */
    inline def linkedOperationRules(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.LinkedOperationRuleArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.LinkedOperationRuleArgs.builder
      builder.linkedOperationRules(args.map(_(argsBuilder).build)*)

    /**
     * @param loggingRules The logging rules.
     * @return builder
     */
    inline def loggingRules(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.LoggingRuleArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.LoggingRuleArgs.builder
      builder.loggingRules(args.map(_(argsBuilder).build)*)

    /**
     * @param management The resource provider management.
     * @return builder
     */
    inline def management(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesManagementArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesManagementArgs.builder
      builder.management(args(argsBuilder).build)

    /**
     * @param marketplaceOptions Marketplace options.
     * @return builder
     */
    inline def marketplaceOptions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesMarketplaceOptionsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesMarketplaceOptionsArgs.builder
      builder.marketplaceOptions(args(argsBuilder).build)

    /**
     * @param notifications The notifications.
     * @return builder
     */
    inline def notifications(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.NotificationArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.NotificationArgs.builder
      builder.notifications(args.map(_(argsBuilder).build)*)

    /**
     * @param onBehalfOfTokens The on behalf of tokens.
     * @return builder
     */
    inline def onBehalfOfTokens(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeOnBehalfOfTokenArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeOnBehalfOfTokenArgs.builder
      builder.onBehalfOfTokens(args(argsBuilder).build)

    /**
     * @param openApiConfiguration The open api configuration.
     * @return builder
     */
    inline def openApiConfiguration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.OpenApiConfigurationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.OpenApiConfigurationArgs.builder
      builder.openApiConfiguration(args(argsBuilder).build)

    /**
     * @param quotaRule The quota rule.
     * @return builder
     */
    inline def quotaRule(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.QuotaRuleArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.QuotaRuleArgs.builder
      builder.quotaRule(args(argsBuilder).build)

    /**
     * @param requestHeaderOptions The request header options.
     * @return builder
     */
    inline def requestHeaderOptions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesRequestHeaderOptionsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesRequestHeaderOptionsArgs.builder
      builder.requestHeaderOptions(args(argsBuilder).build)

    /**
     * @param resourceCache Resource cache options.
     * @return builder
     */
    inline def resourceCache(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceCacheArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceCacheArgs.builder
      builder.resourceCache(args(argsBuilder).build)

    /**
     * @param resourceConcurrencyControlOptions The resource concurrency control options.
     * @return builder
     */
    inline def resourceConcurrencyControlOptions(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.providerhub.inputs.ResourceConcurrencyControlOptionArgs.Builder, com.pulumi.azurenative.providerhub.inputs.ResourceConcurrencyControlOptionArgs]]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      builder.resourceConcurrencyControlOptions(entries(MapEntries.empty(args => args(com.pulumi.azurenative.providerhub.inputs.ResourceConcurrencyControlOptionArgs.builder).build)).asJava)

    /**
     * @param resourceGraphConfiguration The resource graph configuration.
     * @return builder
     */
    inline def resourceGraphConfiguration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceGraphConfigurationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceGraphConfigurationArgs.builder
      builder.resourceGraphConfiguration(args(argsBuilder).build)

    /**
     * @param resourceManagementOptions Resource management options.
     * @return builder
     */
    inline def resourceManagementOptions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceManagementOptionsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceManagementOptionsArgs.builder
      builder.resourceManagementOptions(args(argsBuilder).build)

    /**
     * @param resourceMovePolicy The resource move policy.
     * @return builder
     */
    inline def resourceMovePolicy(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceMovePolicyArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceMovePolicyArgs.builder
      builder.resourceMovePolicy(args(argsBuilder).build)

    /**
     * @param resourceProviderAuthorizationRules The resource provider authorization rules.
     * @return builder
     */
    inline def resourceProviderAuthorizationRules(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationRulesArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderAuthorizationRulesArgs.builder
      builder.resourceProviderAuthorizationRules(args(argsBuilder).build)

    /**
     * @param resourceQueryManagement Resource query management options.
     * @return builder
     */
    inline def resourceQueryManagement(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceQueryManagementArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceQueryManagementArgs.builder
      builder.resourceQueryManagement(args(argsBuilder).build)

    /**
     * @param resourceTypeCommonAttributeManagement Resource type common attribute management.
     * @return builder
     */
    inline def resourceTypeCommonAttributeManagement(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceTypeCommonAttributeManagementArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceTypeCommonAttributeManagementArgs.builder
      builder.resourceTypeCommonAttributeManagement(args(argsBuilder).build)

    /**
     * @param routingRule Routing rule.
     * @return builder
     */
    inline def routingRule(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesRoutingRuleArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesRoutingRuleArgs.builder
      builder.routingRule(args(argsBuilder).build)

    /**
     * @param serviceTreeInfos The service tree infos.
     * @return builder
     */
    inline def serviceTreeInfos(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ServiceTreeInfoArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ServiceTreeInfoArgs.builder
      builder.serviceTreeInfos(args.map(_(argsBuilder).build)*)

    /**
     * @param subscriptionLifecycleNotificationSpecifications The subscription lifecycle notification specifications.
     * @return builder
     */
    inline def subscriptionLifecycleNotificationSpecifications(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesSubscriptionLifecycleNotificationSpecificationsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesSubscriptionLifecycleNotificationSpecificationsArgs.builder
      builder.subscriptionLifecycleNotificationSpecifications(args(argsBuilder).build)

    /**
     * @param subscriptionStateRules The subscription state rules.
     * @return builder
     */
    inline def subscriptionStateRules(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SubscriptionStateRuleArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.SubscriptionStateRuleArgs.builder
      builder.subscriptionStateRules(args.map(_(argsBuilder).build)*)

    /**
     * @param swaggerSpecifications The swagger specifications.
     * @return builder
     */
    inline def swaggerSpecifications(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SwaggerSpecificationArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.SwaggerSpecificationArgs.builder
      builder.swaggerSpecifications(args.map(_(argsBuilder).build)*)

    /**
     * @param templateDeploymentOptions The template deployment options.
     * @return builder
     */
    inline def templateDeploymentOptions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesTemplateDeploymentOptionsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesTemplateDeploymentOptionsArgs.builder
      builder.templateDeploymentOptions(args(argsBuilder).build)

    /**
     * @param templateDeploymentPolicy The template deployment policy.
     * @return builder
     */
    inline def templateDeploymentPolicy(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesTemplateDeploymentPolicyArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesTemplateDeploymentPolicyArgs.builder
      builder.templateDeploymentPolicy(args(argsBuilder).build)

    /**
     * @param throttlingRules The throttling rules.
     * @return builder
     */
    inline def throttlingRules(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ThrottlingRuleArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ThrottlingRuleArgs.builder
      builder.throttlingRules(args.map(_(argsBuilder).build)*)

    /**
     * @param tokenAuthConfiguration The token auth configuration.
     * @return builder
     */
    inline def tokenAuthConfiguration(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.TokenAuthConfigurationArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.TokenAuthConfigurationArgs.builder
      builder.tokenAuthConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesExtensionOptionsArgs.Builder)
    /**
     * @param resourceCreationBegin Resource creation begin.
     * @return builder
     */
    inline def resourceCreationBegin(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeExtensionOptionsResourceCreationBeginArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesExtensionOptionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeExtensionOptionsResourceCreationBeginArgs.builder
      builder.resourceCreationBegin(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesLegacyPolicyArgs.Builder)
    inline def disallowedConditions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.LegacyDisallowedConditionArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesLegacyPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.LegacyDisallowedConditionArgs.builder
      builder.disallowedConditions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesManagementArgs.Builder)
    /**
     * @param errorResponseMessageOptions Options for error response messages.
     * @return builder
     */
    inline def errorResponseMessageOptions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderManagementErrorResponseMessageOptionsArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesManagementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderManagementErrorResponseMessageOptionsArgs.builder
      builder.errorResponseMessageOptions(args(argsBuilder).build)

    /**
     * @param expeditedRolloutMetadata Metadata for expedited rollout.
     * @return builder
     */
    inline def expeditedRolloutMetadata(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceProviderManagementExpeditedRolloutMetadataArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesManagementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceProviderManagementExpeditedRolloutMetadataArgs.builder
      builder.expeditedRolloutMetadata(args(argsBuilder).build)

    /**
     * @param resourceAccessRoles The resource access roles.
     * @return builder
     */
    inline def resourceAccessRoles(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceAccessRoleArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesManagementArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceAccessRoleArgs.builder
      builder.resourceAccessRoles(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceTreeInfos The service tree infos.
     * @return builder
     */
    inline def serviceTreeInfos(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ServiceTreeInfoArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesManagementArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ServiceTreeInfoArgs.builder
      builder.serviceTreeInfos(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceManagementOptionsArgs.Builder)
    /**
     * @param batchProvisioningSupport Batch provisioning support.
     * @return builder
     */
    inline def batchProvisioningSupport(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceManagementOptionsBatchProvisioningSupportArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceManagementOptionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceManagementOptionsBatchProvisioningSupportArgs.builder
      builder.batchProvisioningSupport(args(argsBuilder).build)

    /**
     * @param deleteDependencies Delete dependencies.
     * @return builder
     */
    inline def deleteDependencies(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.DeleteDependencyArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceManagementOptionsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.DeleteDependencyArgs.builder
      builder.deleteDependencies(args.map(_(argsBuilder).build)*)

    /**
     * @param nestedProvisioningSupport Nested provisioning support.
     * @return builder
     */
    inline def nestedProvisioningSupport(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceManagementOptionsNestedProvisioningSupportArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceManagementOptionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesResourceManagementOptionsNestedProvisioningSupportArgs.builder
      builder.nestedProvisioningSupport(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesSubscriptionLifecycleNotificationSpecificationsArgs.Builder)
    /**
     * @param subscriptionStateOverrideActions The subscription state override actions.
     * @return builder
     */
    inline def subscriptionStateOverrideActions(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SubscriptionStateOverrideActionArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ResourceTypeRegistrationPropertiesSubscriptionLifecycleNotificationSpecificationsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.SubscriptionStateOverrideActionArgs.builder
      builder.subscriptionStateOverrideActions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.SkuLocationInfoArgs.Builder)
    /**
     * @param zoneDetails The zone details.
     * @return builder
     */
    inline def zoneDetails(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SkuZoneDetailArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.SkuLocationInfoArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.SkuZoneDetailArgs.builder
      builder.zoneDetails(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.SkuResourcePropertiesArgs.Builder)
    /**
     * @param skuSettings The sku settings.
     * @return builder
     */
    inline def skuSettings(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SkuSettingArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.SkuResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.SkuSettingArgs.builder
      builder.skuSettings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.SkuSettingArgs.Builder)
    /**
     * @param capabilities The capabilities.
     * @return builder
     */
    inline def capabilities(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SkuCapabilityArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.SkuSettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.SkuCapabilityArgs.builder
      builder.capabilities(args.map(_(argsBuilder).build)*)

    /**
     * @param capacity The capacity.
     * @return builder
     */
    inline def capacity(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SkuSettingCapacityArgs.Builder]):
        com.pulumi.azurenative.providerhub.inputs.SkuSettingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.providerhub.inputs.SkuSettingCapacityArgs.builder
      builder.capacity(args(argsBuilder).build)

    /**
     * @param costs The costs.
     * @return builder
     */
    inline def costs(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SkuCostArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.SkuSettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.SkuCostArgs.builder
      builder.costs(args.map(_(argsBuilder).build)*)

    /**
     * @param locationInfo The location info.
     * @return builder
     */
    inline def locationInfo(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SkuLocationInfoArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.SkuSettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.SkuLocationInfoArgs.builder
      builder.locationInfo(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.SkuZoneDetailArgs.Builder)
    /**
     * @param capabilities The capabilities.
     * @return builder
     */
    inline def capabilities(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.SkuCapabilityArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.SkuZoneDetailArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.SkuCapabilityArgs.builder
      builder.capabilities(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.SubscriberSettingArgs.Builder)
    /**
     * @param filterRules The filter rules.
     * @return builder
     */
    inline def filterRules(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.FilterRuleArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.SubscriberSettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.FilterRuleArgs.builder
      builder.filterRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.providerhub.inputs.ThrottlingRuleArgs.Builder)
    /**
     * @param metrics The metrics.
     * @return builder
     */
    inline def metrics(args: Endofunction[com.pulumi.azurenative.providerhub.inputs.ThrottlingMetricArgs.Builder]*):
        com.pulumi.azurenative.providerhub.inputs.ThrottlingRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.providerhub.inputs.ThrottlingMetricArgs.builder
      builder.metrics(args.map(_(argsBuilder).build)*)
