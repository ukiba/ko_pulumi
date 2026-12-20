package org.ukiba.ko_pulumi
package azurenative

object web_ext:
  extension (builder: com.pulumi.azurenative.web.AppServiceEnvironmentArgs.Builder)
    /**
     * @param clusterSettings Custom settings for changing the behavior of the App Service Environment.
     * @return builder
     */
    inline def clusterSettings(args: Endofunction[com.pulumi.azurenative.web.inputs.NameValuePairArgs.Builder]*):
        com.pulumi.azurenative.web.AppServiceEnvironmentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.NameValuePairArgs.builder
      builder.clusterSettings(args.map(_(argsBuilder).build)*)

    /**
     * @param customDnsSuffixConfiguration Full view of the custom domain suffix configuration for ASEv3.
     * @return builder
     */
    inline def customDnsSuffixConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.CustomDnsSuffixConfigurationArgs.Builder]):
        com.pulumi.azurenative.web.AppServiceEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.CustomDnsSuffixConfigurationArgs.builder
      builder.customDnsSuffixConfiguration(args(argsBuilder).build)

    /**
     * @param networkingConfiguration Full view of networking configuration for an ASE.
     * @return builder
     */
    inline def networkingConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.AseV3NetworkingConfigurationArgs.Builder]):
        com.pulumi.azurenative.web.AppServiceEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AseV3NetworkingConfigurationArgs.builder
      builder.networkingConfiguration(args(argsBuilder).build)

    /**
     * @param virtualNetwork Description of the Virtual Network.
     * @return builder
     */
    inline def virtualNetwork(args: Endofunction[com.pulumi.azurenative.web.inputs.VirtualNetworkProfileArgs.Builder]):
        com.pulumi.azurenative.web.AppServiceEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.VirtualNetworkProfileArgs.builder
      builder.virtualNetwork(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.AppServiceEnvironmentPrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState The state of a private link connection
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.web.inputs.PrivateLinkConnectionStateArgs.Builder]):
        com.pulumi.azurenative.web.AppServiceEnvironmentPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.PrivateLinkConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.AppServicePlanArgs.Builder)
    /**
     * @param extendedLocation Extended Location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.web.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.web.AppServicePlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param hostingEnvironmentProfile Specification for the App Service Environment to use for the App Service plan.
     * @return builder
     */
    inline def hostingEnvironmentProfile(args: Endofunction[com.pulumi.azurenative.web.inputs.HostingEnvironmentProfileArgs.Builder]):
        com.pulumi.azurenative.web.AppServicePlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.HostingEnvironmentProfileArgs.builder
      builder.hostingEnvironmentProfile(args(argsBuilder).build)

    /**
     * @param identity Managed service identity.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.web.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.web.AppServicePlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param installScripts Install scripts associated with this App Service plan.
     * @return builder
     */
    inline def installScripts(args: Endofunction[com.pulumi.azurenative.web.inputs.InstallScriptArgs.Builder]*):
        com.pulumi.azurenative.web.AppServicePlanArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.InstallScriptArgs.builder
      builder.installScripts(args.map(_(argsBuilder).build)*)

    /**
     * @param kubeEnvironmentProfile Specification for the Kubernetes Environment to use for the App Service plan.
     * @return builder
     */
    inline def kubeEnvironmentProfile(args: Endofunction[com.pulumi.azurenative.web.inputs.KubeEnvironmentProfileArgs.Builder]):
        com.pulumi.azurenative.web.AppServicePlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.KubeEnvironmentProfileArgs.builder
      builder.kubeEnvironmentProfile(args(argsBuilder).build)

    /**
     * @param network All network settings for the server farm.
     * @return builder
     */
    inline def network(args: Endofunction[com.pulumi.azurenative.web.inputs.ServerFarmNetworkSettingsArgs.Builder]):
        com.pulumi.azurenative.web.AppServicePlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ServerFarmNetworkSettingsArgs.builder
      builder.network(args(argsBuilder).build)

    /**
     * @param planDefaultIdentity Identity to use by platform for various features and integrations using managed identity.
     * @return builder
     */
    inline def planDefaultIdentity(args: Endofunction[com.pulumi.azurenative.web.inputs.DefaultIdentityArgs.Builder]):
        com.pulumi.azurenative.web.AppServicePlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.DefaultIdentityArgs.builder
      builder.planDefaultIdentity(args(argsBuilder).build)

    /**
     * @param registryAdapters Registry adapters associated with this App Service plan.
     * @return builder
     */
    inline def registryAdapters(args: Endofunction[com.pulumi.azurenative.web.inputs.RegistryAdapterArgs.Builder]*):
        com.pulumi.azurenative.web.AppServicePlanArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.RegistryAdapterArgs.builder
      builder.registryAdapters(args.map(_(argsBuilder).build)*)

    /**
     * @param sku Description of a SKU for a scalable resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.web.inputs.SkuDescriptionArgs.Builder]):
        com.pulumi.azurenative.web.AppServicePlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.SkuDescriptionArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param storageMounts Storage mounts associated with this App Service plan.
     * @return builder
     */
    inline def storageMounts(args: Endofunction[com.pulumi.azurenative.web.inputs.StorageMountArgs.Builder]*):
        com.pulumi.azurenative.web.AppServicePlanArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.StorageMountArgs.builder
      builder.storageMounts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.ConnectionArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.web.inputs.ApiConnectionDefinitionPropertiesArgs.Builder]):
        com.pulumi.azurenative.web.ConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ApiConnectionDefinitionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.ConnectionGatewayArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.web.inputs.ConnectionGatewayDefinitionPropertiesArgs.Builder]):
        com.pulumi.azurenative.web.ConnectionGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ConnectionGatewayDefinitionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.CustomApiArgs.Builder)
    /**
     * @param properties Custom API properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.web.inputs.CustomApiPropertiesDefinitionArgs.Builder]):
        com.pulumi.azurenative.web.CustomApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.CustomApiPropertiesDefinitionArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.KubeEnvironmentArgs.Builder)
    /**
     * @param appLogsConfiguration Cluster configuration which enables the log daemon to export
     * app logs to a destination. Currently only &#34;log-analytics&#34; is
     * supported
     * @return builder
     */
    inline def appLogsConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.AppLogsConfigurationArgs.Builder]):
        com.pulumi.azurenative.web.KubeEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AppLogsConfigurationArgs.builder
      builder.appLogsConfiguration(args(argsBuilder).build)

    /**
     * @param arcConfiguration Cluster configuration which determines the ARC cluster
     * components types. Eg: Choosing between BuildService kind,
     * FrontEnd Service ArtifactsStorageType etc.
     * @return builder
     */
    inline def arcConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.ArcConfigurationArgs.Builder]):
        com.pulumi.azurenative.web.KubeEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ArcConfigurationArgs.builder
      builder.arcConfiguration(args(argsBuilder).build)

    /**
     * @param containerAppsConfiguration Cluster configuration for Container Apps Environments to configure Dapr Instrumentation Key and VNET Configuration
     * @return builder
     */
    inline def containerAppsConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.ContainerAppsConfigurationArgs.Builder]):
        com.pulumi.azurenative.web.KubeEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ContainerAppsConfigurationArgs.builder
      builder.containerAppsConfiguration(args(argsBuilder).build)

    /**
     * @param extendedLocation Extended Location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.web.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.web.KubeEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.StaticSiteArgs.Builder)
    /**
     * @param buildProperties Build properties to configure on the repository.
     * @return builder
     */
    inline def buildProperties(args: Endofunction[com.pulumi.azurenative.web.inputs.StaticSiteBuildPropertiesArgs.Builder]):
        com.pulumi.azurenative.web.StaticSiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.StaticSiteBuildPropertiesArgs.builder
      builder.buildProperties(args(argsBuilder).build)

    /**
     * @param identity Managed service identity.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.web.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.web.StaticSiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku Description of a SKU for a scalable resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.web.inputs.SkuDescriptionArgs.Builder]):
        com.pulumi.azurenative.web.StaticSiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.SkuDescriptionArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param templateProperties Template options for generating a new repository.
     * @return builder
     */
    inline def templateProperties(args: Endofunction[com.pulumi.azurenative.web.inputs.StaticSiteTemplateOptionsArgs.Builder]):
        com.pulumi.azurenative.web.StaticSiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.StaticSiteTemplateOptionsArgs.builder
      builder.templateProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.StaticSitePrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState The state of a private link connection
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.web.inputs.PrivateLinkConnectionStateArgs.Builder]):
        com.pulumi.azurenative.web.StaticSitePrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.PrivateLinkConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.WebAppArgs.Builder)
    /**
     * @param cloningInfo If specified during app creation, the app is cloned from a source app.
     * @return builder
     */
    inline def cloningInfo(args: Endofunction[com.pulumi.azurenative.web.inputs.CloningInfoArgs.Builder]):
        com.pulumi.azurenative.web.WebAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.CloningInfoArgs.builder
      builder.cloningInfo(args(argsBuilder).build)

    /**
     * @param daprConfig Dapr configuration of the app.
     * @return builder
     */
    inline def daprConfig(args: Endofunction[com.pulumi.azurenative.web.inputs.DaprConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.DaprConfigArgs.builder
      builder.daprConfig(args(argsBuilder).build)

    /**
     * @param dnsConfiguration Property to configure various DNS related settings for a site.
     * @return builder
     */
    inline def dnsConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.SiteDnsConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.SiteDnsConfigArgs.builder
      builder.dnsConfiguration(args(argsBuilder).build)

    /**
     * @param extendedLocation Extended Location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.web.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.web.WebAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param functionAppConfig Configuration specific of the Azure Function app.
     * @return builder
     */
    inline def functionAppConfig(args: Endofunction[com.pulumi.azurenative.web.inputs.FunctionAppConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FunctionAppConfigArgs.builder
      builder.functionAppConfig(args(argsBuilder).build)

    /**
     * @param hostNameSslStates Hostname SSL states are used to manage the SSL bindings for app&#39;s hostnames.
     * @return builder
     */
    inline def hostNameSslStates(args: Endofunction[com.pulumi.azurenative.web.inputs.HostNameSslStateArgs.Builder]*):
        com.pulumi.azurenative.web.WebAppArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.HostNameSslStateArgs.builder
      builder.hostNameSslStates(args.map(_(argsBuilder).build)*)

    /**
     * @param hostingEnvironmentProfile App Service Environment to use for the app.
     * @return builder
     */
    inline def hostingEnvironmentProfile(args: Endofunction[com.pulumi.azurenative.web.inputs.HostingEnvironmentProfileArgs.Builder]):
        com.pulumi.azurenative.web.WebAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.HostingEnvironmentProfileArgs.builder
      builder.hostingEnvironmentProfile(args(argsBuilder).build)

    /**
     * @param identity Managed service identity.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.web.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.web.WebAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param outboundVnetRouting Property to configure various outbound traffic routing options over virtual network for a site
     * @return builder
     */
    inline def outboundVnetRouting(args: Endofunction[com.pulumi.azurenative.web.inputs.OutboundVnetRoutingArgs.Builder]):
        com.pulumi.azurenative.web.WebAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.OutboundVnetRoutingArgs.builder
      builder.outboundVnetRouting(args(argsBuilder).build)

    /**
     * @param resourceConfig Function app resource requirements.
     * @return builder
     */
    inline def resourceConfig(args: Endofunction[com.pulumi.azurenative.web.inputs.ResourceConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ResourceConfigArgs.builder
      builder.resourceConfig(args(argsBuilder).build)

    /**
     * @param siteConfig Configuration of an App Service app. This property is not returned in response to normal create and read requests since it may contain sensitive information.
     * @return builder
     */
    inline def siteConfig(args: Endofunction[com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.SiteConfigArgs.builder
      builder.siteConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.WebAppAuthSettingsV2Args.Builder)
    /**
     * @param globalValidation The configuration settings that determines the validation flow of users using App Service Authentication/Authorization.
     * @return builder
     */
    inline def globalValidation(args: Endofunction[com.pulumi.azurenative.web.inputs.GlobalValidationArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.GlobalValidationArgs.builder
      builder.globalValidation(args(argsBuilder).build)

    /**
     * @param httpSettings The configuration settings of the HTTP requests for authentication and authorization requests made against App Service Authentication/Authorization.
     * @return builder
     */
    inline def httpSettings(args: Endofunction[com.pulumi.azurenative.web.inputs.HttpSettingsArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.HttpSettingsArgs.builder
      builder.httpSettings(args(argsBuilder).build)

    /**
     * @param identityProviders The configuration settings of each of the identity providers used to configure App Service Authentication/Authorization.
     * @return builder
     */
    inline def identityProviders(args: Endofunction[com.pulumi.azurenative.web.inputs.IdentityProvidersArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.IdentityProvidersArgs.builder
      builder.identityProviders(args(argsBuilder).build)

    /**
     * @param login The configuration settings of the login flow of users using App Service Authentication/Authorization.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.web.inputs.LoginArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.LoginArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param platform The configuration settings of the platform of App Service Authentication/Authorization.
     * @return builder
     */
    inline def platform(args: Endofunction[com.pulumi.azurenative.web.inputs.AuthPlatformArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AuthPlatformArgs.builder
      builder.platform(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.WebAppAuthSettingsV2SlotArgs.Builder)
    /**
     * @param globalValidation The configuration settings that determines the validation flow of users using App Service Authentication/Authorization.
     * @return builder
     */
    inline def globalValidation(args: Endofunction[com.pulumi.azurenative.web.inputs.GlobalValidationArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2SlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.GlobalValidationArgs.builder
      builder.globalValidation(args(argsBuilder).build)

    /**
     * @param httpSettings The configuration settings of the HTTP requests for authentication and authorization requests made against App Service Authentication/Authorization.
     * @return builder
     */
    inline def httpSettings(args: Endofunction[com.pulumi.azurenative.web.inputs.HttpSettingsArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2SlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.HttpSettingsArgs.builder
      builder.httpSettings(args(argsBuilder).build)

    /**
     * @param identityProviders The configuration settings of each of the identity providers used to configure App Service Authentication/Authorization.
     * @return builder
     */
    inline def identityProviders(args: Endofunction[com.pulumi.azurenative.web.inputs.IdentityProvidersArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2SlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.IdentityProvidersArgs.builder
      builder.identityProviders(args(argsBuilder).build)

    /**
     * @param login The configuration settings of the login flow of users using App Service Authentication/Authorization.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.web.inputs.LoginArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2SlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.LoginArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param platform The configuration settings of the platform of App Service Authentication/Authorization.
     * @return builder
     */
    inline def platform(args: Endofunction[com.pulumi.azurenative.web.inputs.AuthPlatformArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2SlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AuthPlatformArgs.builder
      builder.platform(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.WebAppAuthSettingsV2WithoutSecretsArgs.Builder)
    /**
     * @param globalValidation The configuration settings that determines the validation flow of users using App Service Authentication/Authorization.
     * @return builder
     */
    inline def globalValidation(args: Endofunction[com.pulumi.azurenative.web.inputs.GlobalValidationArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2WithoutSecretsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.GlobalValidationArgs.builder
      builder.globalValidation(args(argsBuilder).build)

    /**
     * @param httpSettings The configuration settings of the HTTP requests for authentication and authorization requests made against App Service Authentication/Authorization.
     * @return builder
     */
    inline def httpSettings(args: Endofunction[com.pulumi.azurenative.web.inputs.HttpSettingsArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2WithoutSecretsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.HttpSettingsArgs.builder
      builder.httpSettings(args(argsBuilder).build)

    /**
     * @param identityProviders The configuration settings of each of the identity providers used to configure App Service Authentication/Authorization.
     * @return builder
     */
    inline def identityProviders(args: Endofunction[com.pulumi.azurenative.web.inputs.IdentityProvidersV1Args.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2WithoutSecretsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.IdentityProvidersV1Args.builder
      builder.identityProviders(args(argsBuilder).build)

    /**
     * @param login The configuration settings of the login flow of users using App Service Authentication/Authorization.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.web.inputs.LoginArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2WithoutSecretsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.LoginArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param platform The configuration settings of the platform of App Service Authentication/Authorization.
     * @return builder
     */
    inline def platform(args: Endofunction[com.pulumi.azurenative.web.inputs.AuthPlatformArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2WithoutSecretsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AuthPlatformArgs.builder
      builder.platform(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.WebAppAuthSettingsV2WithoutSecretsSlotArgs.Builder)
    /**
     * @param globalValidation The configuration settings that determines the validation flow of users using App Service Authentication/Authorization.
     * @return builder
     */
    inline def globalValidation(args: Endofunction[com.pulumi.azurenative.web.inputs.GlobalValidationArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2WithoutSecretsSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.GlobalValidationArgs.builder
      builder.globalValidation(args(argsBuilder).build)

    /**
     * @param httpSettings The configuration settings of the HTTP requests for authentication and authorization requests made against App Service Authentication/Authorization.
     * @return builder
     */
    inline def httpSettings(args: Endofunction[com.pulumi.azurenative.web.inputs.HttpSettingsArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2WithoutSecretsSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.HttpSettingsArgs.builder
      builder.httpSettings(args(argsBuilder).build)

    /**
     * @param identityProviders The configuration settings of each of the identity providers used to configure App Service Authentication/Authorization.
     * @return builder
     */
    inline def identityProviders(args: Endofunction[com.pulumi.azurenative.web.inputs.IdentityProvidersV1Args.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2WithoutSecretsSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.IdentityProvidersV1Args.builder
      builder.identityProviders(args(argsBuilder).build)

    /**
     * @param login The configuration settings of the login flow of users using App Service Authentication/Authorization.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.web.inputs.LoginArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2WithoutSecretsSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.LoginArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param platform The configuration settings of the platform of App Service Authentication/Authorization.
     * @return builder
     */
    inline def platform(args: Endofunction[com.pulumi.azurenative.web.inputs.AuthPlatformArgs.Builder]):
        com.pulumi.azurenative.web.WebAppAuthSettingsV2WithoutSecretsSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AuthPlatformArgs.builder
      builder.platform(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.WebAppAzureStorageAccountsArgs.Builder)
    /**
     * @param properties Azure storage accounts.
     * @return builder
     */
    inline def properties(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.web.inputs.AzureStorageInfoValueArgs.Builder, com.pulumi.azurenative.web.inputs.AzureStorageInfoValueArgs]]):
        com.pulumi.azurenative.web.WebAppAzureStorageAccountsArgs.Builder =
      builder.properties(entries(MapEntries.empty(args => args(com.pulumi.azurenative.web.inputs.AzureStorageInfoValueArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.web.WebAppAzureStorageAccountsSlotArgs.Builder)
    /**
     * @param properties Azure storage accounts.
     * @return builder
     */
    inline def properties(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.web.inputs.AzureStorageInfoValueArgs.Builder, com.pulumi.azurenative.web.inputs.AzureStorageInfoValueArgs]]):
        com.pulumi.azurenative.web.WebAppAzureStorageAccountsSlotArgs.Builder =
      builder.properties(entries(MapEntries.empty(args => args(com.pulumi.azurenative.web.inputs.AzureStorageInfoValueArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.web.WebAppBackupConfigurationArgs.Builder)
    /**
     * @param backupSchedule Schedule for the backup if it is executed periodically.
     * @return builder
     */
    inline def backupSchedule(args: Endofunction[com.pulumi.azurenative.web.inputs.BackupScheduleArgs.Builder]):
        com.pulumi.azurenative.web.WebAppBackupConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.BackupScheduleArgs.builder
      builder.backupSchedule(args(argsBuilder).build)

    /**
     * @param databases Databases included in the backup.
     * @return builder
     */
    inline def databases(args: Endofunction[com.pulumi.azurenative.web.inputs.DatabaseBackupSettingArgs.Builder]*):
        com.pulumi.azurenative.web.WebAppBackupConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.DatabaseBackupSettingArgs.builder
      builder.databases(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.WebAppBackupConfigurationSlotArgs.Builder)
    /**
     * @param backupSchedule Schedule for the backup if it is executed periodically.
     * @return builder
     */
    inline def backupSchedule(args: Endofunction[com.pulumi.azurenative.web.inputs.BackupScheduleArgs.Builder]):
        com.pulumi.azurenative.web.WebAppBackupConfigurationSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.BackupScheduleArgs.builder
      builder.backupSchedule(args(argsBuilder).build)

    /**
     * @param databases Databases included in the backup.
     * @return builder
     */
    inline def databases(args: Endofunction[com.pulumi.azurenative.web.inputs.DatabaseBackupSettingArgs.Builder]*):
        com.pulumi.azurenative.web.WebAppBackupConfigurationSlotArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.DatabaseBackupSettingArgs.builder
      builder.databases(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.WebAppConnectionStringsArgs.Builder)
    /**
     * @param properties Connection strings.
     * @return builder
     */
    inline def properties(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.web.inputs.ConnStringValueTypePairArgs.Builder, com.pulumi.azurenative.web.inputs.ConnStringValueTypePairArgs]]):
        com.pulumi.azurenative.web.WebAppConnectionStringsArgs.Builder =
      builder.properties(entries(MapEntries.empty(args => args(com.pulumi.azurenative.web.inputs.ConnStringValueTypePairArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.web.WebAppConnectionStringsSlotArgs.Builder)
    /**
     * @param properties Connection strings.
     * @return builder
     */
    inline def properties(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.web.inputs.ConnStringValueTypePairArgs.Builder, com.pulumi.azurenative.web.inputs.ConnStringValueTypePairArgs]]):
        com.pulumi.azurenative.web.WebAppConnectionStringsSlotArgs.Builder =
      builder.properties(entries(MapEntries.empty(args => args(com.pulumi.azurenative.web.inputs.ConnStringValueTypePairArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.web.WebAppDiagnosticLogsConfigurationArgs.Builder)
    /**
     * @param applicationLogs Application logs configuration.
     * @return builder
     */
    inline def applicationLogs(args: Endofunction[com.pulumi.azurenative.web.inputs.ApplicationLogsConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppDiagnosticLogsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ApplicationLogsConfigArgs.builder
      builder.applicationLogs(args(argsBuilder).build)

    /**
     * @param detailedErrorMessages Detailed error messages configuration.
     * @return builder
     */
    inline def detailedErrorMessages(args: Endofunction[com.pulumi.azurenative.web.inputs.EnabledConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppDiagnosticLogsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.EnabledConfigArgs.builder
      builder.detailedErrorMessages(args(argsBuilder).build)

    /**
     * @param failedRequestsTracing Failed requests tracing configuration.
     * @return builder
     */
    inline def failedRequestsTracing(args: Endofunction[com.pulumi.azurenative.web.inputs.EnabledConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppDiagnosticLogsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.EnabledConfigArgs.builder
      builder.failedRequestsTracing(args(argsBuilder).build)

    /**
     * @param httpLogs HTTP logs configuration.
     * @return builder
     */
    inline def httpLogs(args: Endofunction[com.pulumi.azurenative.web.inputs.HttpLogsConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppDiagnosticLogsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.HttpLogsConfigArgs.builder
      builder.httpLogs(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.WebAppDiagnosticLogsConfigurationSlotArgs.Builder)
    /**
     * @param applicationLogs Application logs configuration.
     * @return builder
     */
    inline def applicationLogs(args: Endofunction[com.pulumi.azurenative.web.inputs.ApplicationLogsConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppDiagnosticLogsConfigurationSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ApplicationLogsConfigArgs.builder
      builder.applicationLogs(args(argsBuilder).build)

    /**
     * @param detailedErrorMessages Detailed error messages configuration.
     * @return builder
     */
    inline def detailedErrorMessages(args: Endofunction[com.pulumi.azurenative.web.inputs.EnabledConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppDiagnosticLogsConfigurationSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.EnabledConfigArgs.builder
      builder.detailedErrorMessages(args(argsBuilder).build)

    /**
     * @param failedRequestsTracing Failed requests tracing configuration.
     * @return builder
     */
    inline def failedRequestsTracing(args: Endofunction[com.pulumi.azurenative.web.inputs.EnabledConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppDiagnosticLogsConfigurationSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.EnabledConfigArgs.builder
      builder.failedRequestsTracing(args(argsBuilder).build)

    /**
     * @param httpLogs HTTP logs configuration.
     * @return builder
     */
    inline def httpLogs(args: Endofunction[com.pulumi.azurenative.web.inputs.HttpLogsConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppDiagnosticLogsConfigurationSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.HttpLogsConfigArgs.builder
      builder.httpLogs(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.WebAppPrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState The state of a private link connection
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.web.inputs.PrivateLinkConnectionStateArgs.Builder]):
        com.pulumi.azurenative.web.WebAppPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.PrivateLinkConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.WebAppPrivateEndpointConnectionSlotArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState The state of a private link connection
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.web.inputs.PrivateLinkConnectionStateArgs.Builder]):
        com.pulumi.azurenative.web.WebAppPrivateEndpointConnectionSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.PrivateLinkConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.WebAppSiteContainerArgs.Builder)
    /**
     * @param environmentVariables List of environment variables
     * @return builder
     */
    inline def environmentVariables(args: Endofunction[com.pulumi.azurenative.web.inputs.EnvironmentVariableArgs.Builder]*):
        com.pulumi.azurenative.web.WebAppSiteContainerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.EnvironmentVariableArgs.builder
      builder.environmentVariables(args.map(_(argsBuilder).build)*)

    /**
     * @param volumeMounts List of volume mounts
     * @return builder
     */
    inline def volumeMounts(args: Endofunction[com.pulumi.azurenative.web.inputs.VolumeMountArgs.Builder]*):
        com.pulumi.azurenative.web.WebAppSiteContainerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.VolumeMountArgs.builder
      builder.volumeMounts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.WebAppSiteContainerSlotArgs.Builder)
    /**
     * @param environmentVariables List of environment variables
     * @return builder
     */
    inline def environmentVariables(args: Endofunction[com.pulumi.azurenative.web.inputs.EnvironmentVariableArgs.Builder]*):
        com.pulumi.azurenative.web.WebAppSiteContainerSlotArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.EnvironmentVariableArgs.builder
      builder.environmentVariables(args.map(_(argsBuilder).build)*)

    /**
     * @param volumeMounts List of volume mounts
     * @return builder
     */
    inline def volumeMounts(args: Endofunction[com.pulumi.azurenative.web.inputs.VolumeMountArgs.Builder]*):
        com.pulumi.azurenative.web.WebAppSiteContainerSlotArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.VolumeMountArgs.builder
      builder.volumeMounts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.WebAppSlotArgs.Builder)
    /**
     * @param cloningInfo If specified during app creation, the app is cloned from a source app.
     * @return builder
     */
    inline def cloningInfo(args: Endofunction[com.pulumi.azurenative.web.inputs.CloningInfoArgs.Builder]):
        com.pulumi.azurenative.web.WebAppSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.CloningInfoArgs.builder
      builder.cloningInfo(args(argsBuilder).build)

    /**
     * @param daprConfig Dapr configuration of the app.
     * @return builder
     */
    inline def daprConfig(args: Endofunction[com.pulumi.azurenative.web.inputs.DaprConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.DaprConfigArgs.builder
      builder.daprConfig(args(argsBuilder).build)

    /**
     * @param dnsConfiguration Property to configure various DNS related settings for a site.
     * @return builder
     */
    inline def dnsConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.SiteDnsConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.SiteDnsConfigArgs.builder
      builder.dnsConfiguration(args(argsBuilder).build)

    /**
     * @param extendedLocation Extended Location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.web.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.web.WebAppSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param functionAppConfig Configuration specific of the Azure Function app.
     * @return builder
     */
    inline def functionAppConfig(args: Endofunction[com.pulumi.azurenative.web.inputs.FunctionAppConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FunctionAppConfigArgs.builder
      builder.functionAppConfig(args(argsBuilder).build)

    /**
     * @param hostNameSslStates Hostname SSL states are used to manage the SSL bindings for app&#39;s hostnames.
     * @return builder
     */
    inline def hostNameSslStates(args: Endofunction[com.pulumi.azurenative.web.inputs.HostNameSslStateArgs.Builder]*):
        com.pulumi.azurenative.web.WebAppSlotArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.HostNameSslStateArgs.builder
      builder.hostNameSslStates(args.map(_(argsBuilder).build)*)

    /**
     * @param hostingEnvironmentProfile App Service Environment to use for the app.
     * @return builder
     */
    inline def hostingEnvironmentProfile(args: Endofunction[com.pulumi.azurenative.web.inputs.HostingEnvironmentProfileArgs.Builder]):
        com.pulumi.azurenative.web.WebAppSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.HostingEnvironmentProfileArgs.builder
      builder.hostingEnvironmentProfile(args(argsBuilder).build)

    /**
     * @param identity Managed service identity.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.web.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.web.WebAppSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param outboundVnetRouting Property to configure various outbound traffic routing options over virtual network for a site
     * @return builder
     */
    inline def outboundVnetRouting(args: Endofunction[com.pulumi.azurenative.web.inputs.OutboundVnetRoutingArgs.Builder]):
        com.pulumi.azurenative.web.WebAppSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.OutboundVnetRoutingArgs.builder
      builder.outboundVnetRouting(args(argsBuilder).build)

    /**
     * @param resourceConfig Function app resource requirements.
     * @return builder
     */
    inline def resourceConfig(args: Endofunction[com.pulumi.azurenative.web.inputs.ResourceConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ResourceConfigArgs.builder
      builder.resourceConfig(args(argsBuilder).build)

    /**
     * @param siteConfig Configuration of an App Service app. This property is not returned in response to normal create and read requests since it may contain sensitive information.
     * @return builder
     */
    inline def siteConfig(args: Endofunction[com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder]):
        com.pulumi.azurenative.web.WebAppSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.SiteConfigArgs.builder
      builder.siteConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.WebAppSourceControlArgs.Builder)
    /**
     * @param gitHubActionConfiguration If GitHub Action is selected, than the associated configuration.
     * @return builder
     */
    inline def gitHubActionConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.GitHubActionConfigurationArgs.Builder]):
        com.pulumi.azurenative.web.WebAppSourceControlArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.GitHubActionConfigurationArgs.builder
      builder.gitHubActionConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.WebAppSourceControlSlotArgs.Builder)
    /**
     * @param gitHubActionConfiguration If GitHub Action is selected, than the associated configuration.
     * @return builder
     */
    inline def gitHubActionConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.GitHubActionConfigurationArgs.Builder]):
        com.pulumi.azurenative.web.WebAppSourceControlSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.GitHubActionConfigurationArgs.builder
      builder.gitHubActionConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.ApiConnectionDefinitionPropertiesArgs.Builder)
    inline def api(args: Endofunction[com.pulumi.azurenative.web.inputs.ApiReferenceArgs.Builder]):
        com.pulumi.azurenative.web.inputs.ApiConnectionDefinitionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ApiReferenceArgs.builder
      builder.api(args(argsBuilder).build)

    /**
     * @param statuses Status of the connection
     * @return builder
     */
    inline def statuses(args: Endofunction[com.pulumi.azurenative.web.inputs.ConnectionStatusDefinitionArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.ApiConnectionDefinitionPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.ConnectionStatusDefinitionArgs.builder
      builder.statuses(args.map(_(argsBuilder).build)*)

    /**
     * @param testLinks Links to test the API connection
     * @return builder
     */
    inline def testLinks(args: Endofunction[com.pulumi.azurenative.web.inputs.ApiConnectionTestLinkArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.ApiConnectionDefinitionPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.ApiConnectionTestLinkArgs.builder
      builder.testLinks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.inputs.ApiOAuthSettingsArgs.Builder)
    /**
     * @param customParameters OAuth parameters key is the name of parameter
     * @return builder
     */
    inline def customParameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.web.inputs.ApiOAuthSettingsParameterArgs.Builder, com.pulumi.azurenative.web.inputs.ApiOAuthSettingsParameterArgs]]):
        com.pulumi.azurenative.web.inputs.ApiOAuthSettingsArgs.Builder =
      builder.customParameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.web.inputs.ApiOAuthSettingsParameterArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.web.inputs.AppLogsConfigurationArgs.Builder)
    inline def logAnalyticsConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.LogAnalyticsConfigurationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.AppLogsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.LogAnalyticsConfigurationArgs.builder
      builder.logAnalyticsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.AppleArgs.Builder)
    /**
     * @param login The configuration settings of the login flow.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.web.inputs.LoginScopesArgs.Builder]):
        com.pulumi.azurenative.web.inputs.AppleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.LoginScopesArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param registration The configuration settings of the Apple registration.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.web.inputs.AppleRegistrationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.AppleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AppleRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.ApplicationLogsConfigArgs.Builder)
    /**
     * @param azureBlobStorage Application logs to blob storage configuration.
     * @return builder
     */
    inline def azureBlobStorage(args: Endofunction[com.pulumi.azurenative.web.inputs.AzureBlobStorageApplicationLogsConfigArgs.Builder]):
        com.pulumi.azurenative.web.inputs.ApplicationLogsConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AzureBlobStorageApplicationLogsConfigArgs.builder
      builder.azureBlobStorage(args(argsBuilder).build)

    /**
     * @param azureTableStorage Application logs to azure table storage configuration.
     * @return builder
     */
    inline def azureTableStorage(args: Endofunction[com.pulumi.azurenative.web.inputs.AzureTableStorageApplicationLogsConfigArgs.Builder]):
        com.pulumi.azurenative.web.inputs.ApplicationLogsConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AzureTableStorageApplicationLogsConfigArgs.builder
      builder.azureTableStorage(args(argsBuilder).build)

    /**
     * @param fileSystem Application logs to file system configuration.
     * @return builder
     */
    inline def fileSystem(args: Endofunction[com.pulumi.azurenative.web.inputs.FileSystemApplicationLogsConfigArgs.Builder]):
        com.pulumi.azurenative.web.inputs.ApplicationLogsConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FileSystemApplicationLogsConfigArgs.builder
      builder.fileSystem(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.ArcConfigurationArgs.Builder)
    inline def frontEndServiceConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.FrontEndConfigurationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.ArcConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FrontEndConfigurationArgs.builder
      builder.frontEndServiceConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.AutoHealActionsArgs.Builder)
    /**
     * @param customAction Custom action to be taken.
     * @return builder
     */
    inline def customAction(args: Endofunction[com.pulumi.azurenative.web.inputs.AutoHealCustomActionArgs.Builder]):
        com.pulumi.azurenative.web.inputs.AutoHealActionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AutoHealCustomActionArgs.builder
      builder.customAction(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.AutoHealRulesArgs.Builder)
    /**
     * @param actions Actions to be executed when a rule is triggered.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.azurenative.web.inputs.AutoHealActionsArgs.Builder]):
        com.pulumi.azurenative.web.inputs.AutoHealRulesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AutoHealActionsArgs.builder
      builder.actions(args(argsBuilder).build)

    /**
     * @param triggers Conditions that describe when to execute the auto-heal actions.
     * @return builder
     */
    inline def triggers(args: Endofunction[com.pulumi.azurenative.web.inputs.AutoHealTriggersArgs.Builder]):
        com.pulumi.azurenative.web.inputs.AutoHealRulesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AutoHealTriggersArgs.builder
      builder.triggers(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.AutoHealTriggersArgs.Builder)
    /**
     * @param requests A rule based on total requests.
     * @return builder
     */
    inline def requests(args: Endofunction[com.pulumi.azurenative.web.inputs.RequestsBasedTriggerArgs.Builder]):
        com.pulumi.azurenative.web.inputs.AutoHealTriggersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.RequestsBasedTriggerArgs.builder
      builder.requests(args(argsBuilder).build)

    /**
     * @param slowRequests A rule based on request execution time.
     * @return builder
     */
    inline def slowRequests(args: Endofunction[com.pulumi.azurenative.web.inputs.SlowRequestsBasedTriggerArgs.Builder]):
        com.pulumi.azurenative.web.inputs.AutoHealTriggersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.SlowRequestsBasedTriggerArgs.builder
      builder.slowRequests(args(argsBuilder).build)

    /**
     * @param slowRequestsWithPath A rule based on multiple Slow Requests Rule with path
     * @return builder
     */
    inline def slowRequestsWithPath(args: Endofunction[com.pulumi.azurenative.web.inputs.SlowRequestsBasedTriggerArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.AutoHealTriggersArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.SlowRequestsBasedTriggerArgs.builder
      builder.slowRequestsWithPath(args.map(_(argsBuilder).build)*)

    /**
     * @param statusCodes A rule based on status codes.
     * @return builder
     */
    inline def statusCodes(args: Endofunction[com.pulumi.azurenative.web.inputs.StatusCodesBasedTriggerArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.AutoHealTriggersArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.StatusCodesBasedTriggerArgs.builder
      builder.statusCodes(args.map(_(argsBuilder).build)*)

    /**
     * @param statusCodesRange A rule based on status codes ranges.
     * @return builder
     */
    inline def statusCodesRange(args: Endofunction[com.pulumi.azurenative.web.inputs.StatusCodesRangeBasedTriggerArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.AutoHealTriggersArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.StatusCodesRangeBasedTriggerArgs.builder
      builder.statusCodesRange(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.inputs.AzureActiveDirectoryArgs.Builder)
    /**
     * @param login The configuration settings of the Azure Active Directory login flow.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.web.inputs.AzureActiveDirectoryLoginArgs.Builder]):
        com.pulumi.azurenative.web.inputs.AzureActiveDirectoryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AzureActiveDirectoryLoginArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param registration The configuration settings of the Azure Active Directory app registration.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.web.inputs.AzureActiveDirectoryRegistrationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.AzureActiveDirectoryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AzureActiveDirectoryRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

    /**
     * @param validation The configuration settings of the Azure Active Directory token validation flow.
     * @return builder
     */
    inline def validation(args: Endofunction[com.pulumi.azurenative.web.inputs.AzureActiveDirectoryValidationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.AzureActiveDirectoryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AzureActiveDirectoryValidationArgs.builder
      builder.validation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.AzureActiveDirectoryValidationArgs.Builder)
    /**
     * @param defaultAuthorizationPolicy The configuration settings of the default authorization policy.
     * @return builder
     */
    inline def defaultAuthorizationPolicy(args: Endofunction[com.pulumi.azurenative.web.inputs.DefaultAuthorizationPolicyArgs.Builder]):
        com.pulumi.azurenative.web.inputs.AzureActiveDirectoryValidationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.DefaultAuthorizationPolicyArgs.builder
      builder.defaultAuthorizationPolicy(args(argsBuilder).build)

    /**
     * @param jwtClaimChecks The configuration settings of the checks that should be made while validating the JWT Claims.
     * @return builder
     */
    inline def jwtClaimChecks(args: Endofunction[com.pulumi.azurenative.web.inputs.JwtClaimChecksArgs.Builder]):
        com.pulumi.azurenative.web.inputs.AzureActiveDirectoryValidationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.JwtClaimChecksArgs.builder
      builder.jwtClaimChecks(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.AzureStaticWebAppsArgs.Builder)
    /**
     * @param registration The configuration settings of the Azure Static Web Apps registration.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.web.inputs.AzureStaticWebAppsRegistrationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.AzureStaticWebAppsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AzureStaticWebAppsRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.ConnectionGatewayDefinitionPropertiesArgs.Builder)
    /**
     * @param connectionGatewayInstallation The gateway installation reference
     * @return builder
     */
    inline def connectionGatewayInstallation(args: Endofunction[com.pulumi.azurenative.web.inputs.ConnectionGatewayReferenceArgs.Builder]):
        com.pulumi.azurenative.web.inputs.ConnectionGatewayDefinitionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ConnectionGatewayReferenceArgs.builder
      builder.connectionGatewayInstallation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.ConnectionParameterArgs.Builder)
    /**
     * @param oAuthSettings OAuth settings for the connection provider
     * @return builder
     */
    inline def oAuthSettings(args: Endofunction[com.pulumi.azurenative.web.inputs.ApiOAuthSettingsArgs.Builder]):
        com.pulumi.azurenative.web.inputs.ConnectionParameterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ApiOAuthSettingsArgs.builder
      builder.oAuthSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.ConnectionStatusDefinitionArgs.Builder)
    /**
     * @param error Connection error
     * @return builder
     */
    inline def error(args: Endofunction[com.pulumi.azurenative.web.inputs.ConnectionErrorArgs.Builder]):
        com.pulumi.azurenative.web.inputs.ConnectionStatusDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ConnectionErrorArgs.builder
      builder.error(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.CustomApiPropertiesDefinitionArgs.Builder)
    /**
     * @param apiDefinitions API Definitions
     * @return builder
     */
    inline def apiDefinitions(args: Endofunction[com.pulumi.azurenative.web.inputs.ApiResourceDefinitionsArgs.Builder]):
        com.pulumi.azurenative.web.inputs.CustomApiPropertiesDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ApiResourceDefinitionsArgs.builder
      builder.apiDefinitions(args(argsBuilder).build)

    /**
     * @param backendService The API backend service
     * @return builder
     */
    inline def backendService(args: Endofunction[com.pulumi.azurenative.web.inputs.ApiResourceBackendServiceArgs.Builder]):
        com.pulumi.azurenative.web.inputs.CustomApiPropertiesDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ApiResourceBackendServiceArgs.builder
      builder.backendService(args(argsBuilder).build)

    /**
     * @param connectionParameters Connection parameters
     * @return builder
     */
    inline def connectionParameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.web.inputs.ConnectionParameterArgs.Builder, com.pulumi.azurenative.web.inputs.ConnectionParameterArgs]]):
        com.pulumi.azurenative.web.inputs.CustomApiPropertiesDefinitionArgs.Builder =
      builder.connectionParameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.web.inputs.ConnectionParameterArgs.builder).build)).asJava)

    /**
     * @param wsdlDefinition The WSDL definition
     * @return builder
     */
    inline def wsdlDefinition(args: Endofunction[com.pulumi.azurenative.web.inputs.WsdlDefinitionArgs.Builder]):
        com.pulumi.azurenative.web.inputs.CustomApiPropertiesDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.WsdlDefinitionArgs.builder
      builder.wsdlDefinition(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.CustomOpenIdConnectProviderArgs.Builder)
    /**
     * @param login The configuration settings of the login flow of the custom Open ID Connect provider.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.web.inputs.OpenIdConnectLoginArgs.Builder]):
        com.pulumi.azurenative.web.inputs.CustomOpenIdConnectProviderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.OpenIdConnectLoginArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param registration The configuration settings of the app registration for the custom Open ID Connect provider.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.web.inputs.OpenIdConnectRegistrationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.CustomOpenIdConnectProviderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.OpenIdConnectRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.CustomOpenIdConnectProviderV1Args.Builder)
    /**
     * @param login The configuration settings of the login flow of the custom Open ID Connect provider.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.web.inputs.OpenIdConnectLoginArgs.Builder]):
        com.pulumi.azurenative.web.inputs.CustomOpenIdConnectProviderV1Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.OpenIdConnectLoginArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param registration The configuration settings of the app registration for the custom Open ID Connect provider.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.web.inputs.OpenIdConnectRegistrationV1Args.Builder]):
        com.pulumi.azurenative.web.inputs.CustomOpenIdConnectProviderV1Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.OpenIdConnectRegistrationV1Args.builder
      builder.registration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.DefaultAuthorizationPolicyArgs.Builder)
    /**
     * @param allowedPrincipals The configuration settings of the Azure Active Directory allowed principals.
     * @return builder
     */
    inline def allowedPrincipals(args: Endofunction[com.pulumi.azurenative.web.inputs.AllowedPrincipalsArgs.Builder]):
        com.pulumi.azurenative.web.inputs.DefaultAuthorizationPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AllowedPrincipalsArgs.builder
      builder.allowedPrincipals(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.ExperimentsArgs.Builder)
    /**
     * @param rampUpRules List of ramp-up rules.
     * @return builder
     */
    inline def rampUpRules(args: Endofunction[com.pulumi.azurenative.web.inputs.RampUpRuleArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.ExperimentsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.RampUpRuleArgs.builder
      builder.rampUpRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.inputs.FacebookArgs.Builder)
    /**
     * @param login The configuration settings of the login flow.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.web.inputs.LoginScopesArgs.Builder]):
        com.pulumi.azurenative.web.inputs.FacebookArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.LoginScopesArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param registration The configuration settings of the app registration for the Facebook provider.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.web.inputs.AppRegistrationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.FacebookArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AppRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.FunctionAppConfigArgs.Builder)
    /**
     * @param deployment Function app deployment configuration.
     * @return builder
     */
    inline def deployment(args: Endofunction[com.pulumi.azurenative.web.inputs.FunctionsDeploymentArgs.Builder]):
        com.pulumi.azurenative.web.inputs.FunctionAppConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FunctionsDeploymentArgs.builder
      builder.deployment(args(argsBuilder).build)

    /**
     * @param runtime Function app runtime settings.
     * @return builder
     */
    inline def runtime(args: Endofunction[com.pulumi.azurenative.web.inputs.FunctionsRuntimeArgs.Builder]):
        com.pulumi.azurenative.web.inputs.FunctionAppConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FunctionsRuntimeArgs.builder
      builder.runtime(args(argsBuilder).build)

    /**
     * @param scaleAndConcurrency Function app scale and concurrency settings.
     * @return builder
     */
    inline def scaleAndConcurrency(args: Endofunction[com.pulumi.azurenative.web.inputs.FunctionsScaleAndConcurrencyArgs.Builder]):
        com.pulumi.azurenative.web.inputs.FunctionAppConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FunctionsScaleAndConcurrencyArgs.builder
      builder.scaleAndConcurrency(args(argsBuilder).build)

    /**
     * @param siteUpdateStrategy Function app site update strategy configuration.
     * @return builder
     */
    inline def siteUpdateStrategy(args: Endofunction[com.pulumi.azurenative.web.inputs.FunctionsSiteUpdateStrategyArgs.Builder]):
        com.pulumi.azurenative.web.inputs.FunctionAppConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FunctionsSiteUpdateStrategyArgs.builder
      builder.siteUpdateStrategy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.FunctionsDeploymentArgs.Builder)
    /**
     * @param storage Storage for deployed package used by the function app.
     * @return builder
     */
    inline def storage(args: Endofunction[com.pulumi.azurenative.web.inputs.FunctionsDeploymentStorageArgs.Builder]):
        com.pulumi.azurenative.web.inputs.FunctionsDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FunctionsDeploymentStorageArgs.builder
      builder.storage(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.FunctionsDeploymentStorageArgs.Builder)
    /**
     * @param authentication Authentication method to access the storage account for deployment.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.web.inputs.FunctionsDeploymentStorageAuthenticationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.FunctionsDeploymentStorageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FunctionsDeploymentStorageAuthenticationArgs.builder
      builder.authentication(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.FunctionsScaleAndConcurrencyArgs.Builder)
    /**
     * @param alwaysReady &#39;Always Ready&#39; configuration for the function app.
     * @return builder
     */
    inline def alwaysReady(args: Endofunction[com.pulumi.azurenative.web.inputs.FunctionsAlwaysReadyConfigArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.FunctionsScaleAndConcurrencyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.FunctionsAlwaysReadyConfigArgs.builder
      builder.alwaysReady(args.map(_(argsBuilder).build)*)

    /**
     * @param triggers Scale and concurrency settings for the function app triggers.
     * @return builder
     */
    inline def triggers(args: Endofunction[com.pulumi.azurenative.web.inputs.FunctionsScaleAndConcurrencyTriggersArgs.Builder]):
        com.pulumi.azurenative.web.inputs.FunctionsScaleAndConcurrencyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FunctionsScaleAndConcurrencyTriggersArgs.builder
      builder.triggers(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.FunctionsScaleAndConcurrencyTriggersArgs.Builder)
    /**
     * @param http Scale and concurrency settings for the HTTP trigger.
     * @return builder
     */
    inline def http(args: Endofunction[com.pulumi.azurenative.web.inputs.FunctionsScaleAndConcurrencyTriggersHttpArgs.Builder]):
        com.pulumi.azurenative.web.inputs.FunctionsScaleAndConcurrencyTriggersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FunctionsScaleAndConcurrencyTriggersHttpArgs.builder
      builder.http(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.GitHubActionConfigurationArgs.Builder)
    /**
     * @param codeConfiguration GitHub Action code configuration.
     * @return builder
     */
    inline def codeConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.GitHubActionCodeConfigurationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.GitHubActionConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.GitHubActionCodeConfigurationArgs.builder
      builder.codeConfiguration(args(argsBuilder).build)

    /**
     * @param containerConfiguration GitHub Action container configuration.
     * @return builder
     */
    inline def containerConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.GitHubActionContainerConfigurationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.GitHubActionConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.GitHubActionContainerConfigurationArgs.builder
      builder.containerConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.GitHubArgs.Builder)
    /**
     * @param login The configuration settings of the login flow.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.web.inputs.LoginScopesArgs.Builder]):
        com.pulumi.azurenative.web.inputs.GitHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.LoginScopesArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param registration The configuration settings of the app registration for the GitHub provider.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.web.inputs.ClientRegistrationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.GitHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ClientRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.GoogleArgs.Builder)
    /**
     * @param login The configuration settings of the login flow.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.web.inputs.LoginScopesArgs.Builder]):
        com.pulumi.azurenative.web.inputs.GoogleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.LoginScopesArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param registration The configuration settings of the app registration for the Google provider.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.web.inputs.ClientRegistrationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.GoogleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ClientRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

    /**
     * @param validation The configuration settings of the Azure Active Directory token validation flow.
     * @return builder
     */
    inline def validation(args: Endofunction[com.pulumi.azurenative.web.inputs.AllowedAudiencesValidationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.GoogleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AllowedAudiencesValidationArgs.builder
      builder.validation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.HttpLogsConfigArgs.Builder)
    /**
     * @param azureBlobStorage Http logs to azure blob storage configuration.
     * @return builder
     */
    inline def azureBlobStorage(args: Endofunction[com.pulumi.azurenative.web.inputs.AzureBlobStorageHttpLogsConfigArgs.Builder]):
        com.pulumi.azurenative.web.inputs.HttpLogsConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AzureBlobStorageHttpLogsConfigArgs.builder
      builder.azureBlobStorage(args(argsBuilder).build)

    /**
     * @param fileSystem Http logs to file system configuration.
     * @return builder
     */
    inline def fileSystem(args: Endofunction[com.pulumi.azurenative.web.inputs.FileSystemHttpLogsConfigArgs.Builder]):
        com.pulumi.azurenative.web.inputs.HttpLogsConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FileSystemHttpLogsConfigArgs.builder
      builder.fileSystem(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.HttpSettingsArgs.Builder)
    /**
     * @param forwardProxy The configuration settings of a forward proxy used to make the requests.
     * @return builder
     */
    inline def forwardProxy(args: Endofunction[com.pulumi.azurenative.web.inputs.ForwardProxyArgs.Builder]):
        com.pulumi.azurenative.web.inputs.HttpSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ForwardProxyArgs.builder
      builder.forwardProxy(args(argsBuilder).build)

    /**
     * @param routes The configuration settings of the paths HTTP requests.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.web.inputs.HttpSettingsRoutesArgs.Builder]):
        com.pulumi.azurenative.web.inputs.HttpSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.HttpSettingsRoutesArgs.builder
      builder.routes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.IdentityProvidersArgs.Builder)
    /**
     * @param apple The configuration settings of the Apple provider.
     * @return builder
     */
    inline def apple(args: Endofunction[com.pulumi.azurenative.web.inputs.AppleArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AppleArgs.builder
      builder.apple(args(argsBuilder).build)

    /**
     * @param azureActiveDirectory The configuration settings of the Azure Active directory provider.
     * @return builder
     */
    inline def azureActiveDirectory(args: Endofunction[com.pulumi.azurenative.web.inputs.AzureActiveDirectoryArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AzureActiveDirectoryArgs.builder
      builder.azureActiveDirectory(args(argsBuilder).build)

    /**
     * @param azureStaticWebApps The configuration settings of the Azure Static Web Apps provider.
     * @return builder
     */
    inline def azureStaticWebApps(args: Endofunction[com.pulumi.azurenative.web.inputs.AzureStaticWebAppsArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AzureStaticWebAppsArgs.builder
      builder.azureStaticWebApps(args(argsBuilder).build)

    /**
     * @param customOpenIdConnectProviders The map of the name of the alias of each custom Open ID Connect provider to the
     * configuration settings of the custom Open ID Connect provider.
     * @return builder
     */
    inline def customOpenIdConnectProviders(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.web.inputs.CustomOpenIdConnectProviderArgs.Builder, com.pulumi.azurenative.web.inputs.CustomOpenIdConnectProviderArgs]]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersArgs.Builder =
      builder.customOpenIdConnectProviders(entries(MapEntries.empty(args => args(com.pulumi.azurenative.web.inputs.CustomOpenIdConnectProviderArgs.builder).build)).asJava)

    /**
     * @param facebook The configuration settings of the Facebook provider.
     * @return builder
     */
    inline def facebook(args: Endofunction[com.pulumi.azurenative.web.inputs.FacebookArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FacebookArgs.builder
      builder.facebook(args(argsBuilder).build)

    /**
     * @param gitHub The configuration settings of the GitHub provider.
     * @return builder
     */
    inline def gitHub(args: Endofunction[com.pulumi.azurenative.web.inputs.GitHubArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.GitHubArgs.builder
      builder.gitHub(args(argsBuilder).build)

    /**
     * @param google The configuration settings of the Google provider.
     * @return builder
     */
    inline def google(args: Endofunction[com.pulumi.azurenative.web.inputs.GoogleArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.GoogleArgs.builder
      builder.google(args(argsBuilder).build)

    /**
     * @param legacyMicrosoftAccount The configuration settings of the legacy Microsoft Account provider.
     * @return builder
     */
    inline def legacyMicrosoftAccount(args: Endofunction[com.pulumi.azurenative.web.inputs.LegacyMicrosoftAccountArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.LegacyMicrosoftAccountArgs.builder
      builder.legacyMicrosoftAccount(args(argsBuilder).build)

    /**
     * @param twitter The configuration settings of the Twitter provider.
     * @return builder
     */
    inline def twitter(args: Endofunction[com.pulumi.azurenative.web.inputs.TwitterArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.TwitterArgs.builder
      builder.twitter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.IdentityProvidersV1Args.Builder)
    /**
     * @param apple The configuration settings of the Apple provider.
     * @return builder
     */
    inline def apple(args: Endofunction[com.pulumi.azurenative.web.inputs.AppleArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersV1Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AppleArgs.builder
      builder.apple(args(argsBuilder).build)

    /**
     * @param azureActiveDirectory The configuration settings of the Azure Active directory provider.
     * @return builder
     */
    inline def azureActiveDirectory(args: Endofunction[com.pulumi.azurenative.web.inputs.AzureActiveDirectoryArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersV1Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AzureActiveDirectoryArgs.builder
      builder.azureActiveDirectory(args(argsBuilder).build)

    /**
     * @param azureStaticWebApps The configuration settings of the Azure Static Web Apps provider.
     * @return builder
     */
    inline def azureStaticWebApps(args: Endofunction[com.pulumi.azurenative.web.inputs.AzureStaticWebAppsArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersV1Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AzureStaticWebAppsArgs.builder
      builder.azureStaticWebApps(args(argsBuilder).build)

    /**
     * @param customOpenIdConnectProviders The map of the name of the alias of each custom Open ID Connect provider to the
     * configuration settings of the custom Open ID Connect provider.
     * @return builder
     */
    inline def customOpenIdConnectProviders(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.web.inputs.CustomOpenIdConnectProviderV1Args.Builder, com.pulumi.azurenative.web.inputs.CustomOpenIdConnectProviderV1Args]]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersV1Args.Builder =
      builder.customOpenIdConnectProviders(entries(MapEntries.empty(args => args(com.pulumi.azurenative.web.inputs.CustomOpenIdConnectProviderV1Args.builder).build)).asJava)

    /**
     * @param facebook The configuration settings of the Facebook provider.
     * @return builder
     */
    inline def facebook(args: Endofunction[com.pulumi.azurenative.web.inputs.FacebookArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersV1Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FacebookArgs.builder
      builder.facebook(args(argsBuilder).build)

    /**
     * @param gitHub The configuration settings of the GitHub provider.
     * @return builder
     */
    inline def gitHub(args: Endofunction[com.pulumi.azurenative.web.inputs.GitHubArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersV1Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.GitHubArgs.builder
      builder.gitHub(args(argsBuilder).build)

    /**
     * @param google The configuration settings of the Google provider.
     * @return builder
     */
    inline def google(args: Endofunction[com.pulumi.azurenative.web.inputs.GoogleArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersV1Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.GoogleArgs.builder
      builder.google(args(argsBuilder).build)

    /**
     * @param legacyMicrosoftAccount The configuration settings of the legacy Microsoft Account provider.
     * @return builder
     */
    inline def legacyMicrosoftAccount(args: Endofunction[com.pulumi.azurenative.web.inputs.LegacyMicrosoftAccountArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersV1Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.LegacyMicrosoftAccountArgs.builder
      builder.legacyMicrosoftAccount(args(argsBuilder).build)

    /**
     * @param twitter The configuration settings of the Twitter provider.
     * @return builder
     */
    inline def twitter(args: Endofunction[com.pulumi.azurenative.web.inputs.TwitterArgs.Builder]):
        com.pulumi.azurenative.web.inputs.IdentityProvidersV1Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.TwitterArgs.builder
      builder.twitter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.InstallScriptArgs.Builder)
    /**
     * @param source Source of the install script.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.web.inputs.InstallScriptSourceArgs.Builder]):
        com.pulumi.azurenative.web.inputs.InstallScriptArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.InstallScriptSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.LegacyMicrosoftAccountArgs.Builder)
    /**
     * @param login The configuration settings of the login flow.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.web.inputs.LoginScopesArgs.Builder]):
        com.pulumi.azurenative.web.inputs.LegacyMicrosoftAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.LoginScopesArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param registration The configuration settings of the app registration for the legacy Microsoft Account provider.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.web.inputs.ClientRegistrationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.LegacyMicrosoftAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ClientRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

    /**
     * @param validation The configuration settings of the legacy Microsoft Account provider token validation flow.
     * @return builder
     */
    inline def validation(args: Endofunction[com.pulumi.azurenative.web.inputs.AllowedAudiencesValidationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.LegacyMicrosoftAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AllowedAudiencesValidationArgs.builder
      builder.validation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.ListConnectionConsentLinksArgs.Builder)
    /**
     * @param parameters Collection of resources
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.web.inputs.ConsentLinkParameterDefinitionArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.ListConnectionConsentLinksArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.ConsentLinkParameterDefinitionArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.inputs.ListConnectionConsentLinksPlainArgs.Builder)
    /**
     * @param parameters Collection of resources
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.web.inputs.ConsentLinkParameterDefinition.Builder]*):
        com.pulumi.azurenative.web.inputs.ListConnectionConsentLinksPlainArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.ConsentLinkParameterDefinition.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.inputs.ListCustomApiWsdlInterfacesArgs.Builder)
    /**
     * @param service The service with name and endpoint names
     * @return builder
     */
    inline def service(args: Endofunction[com.pulumi.azurenative.web.inputs.WsdlServiceArgs.Builder]):
        com.pulumi.azurenative.web.inputs.ListCustomApiWsdlInterfacesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.WsdlServiceArgs.builder
      builder.service(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.ListCustomApiWsdlInterfacesPlainArgs.Builder)
    /**
     * @param service The service with name and endpoint names
     * @return builder
     */
    inline def service(args: Endofunction[com.pulumi.azurenative.web.inputs.WsdlService.Builder]):
        com.pulumi.azurenative.web.inputs.ListCustomApiWsdlInterfacesPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.WsdlService.builder
      builder.service(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.ListWebAppBackupStatusSecretsArgs.Builder)
    /**
     * @param backupSchedule Schedule for the backup if it is executed periodically.
     * @return builder
     */
    inline def backupSchedule(args: Endofunction[com.pulumi.azurenative.web.inputs.BackupScheduleArgs.Builder]):
        com.pulumi.azurenative.web.inputs.ListWebAppBackupStatusSecretsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.BackupScheduleArgs.builder
      builder.backupSchedule(args(argsBuilder).build)

    /**
     * @param databases Databases included in the backup.
     * @return builder
     */
    inline def databases(args: Endofunction[com.pulumi.azurenative.web.inputs.DatabaseBackupSettingArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.ListWebAppBackupStatusSecretsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.DatabaseBackupSettingArgs.builder
      builder.databases(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.inputs.ListWebAppBackupStatusSecretsPlainArgs.Builder)
    /**
     * @param backupSchedule Schedule for the backup if it is executed periodically.
     * @return builder
     */
    inline def backupSchedule(args: Endofunction[com.pulumi.azurenative.web.inputs.BackupSchedule.Builder]):
        com.pulumi.azurenative.web.inputs.ListWebAppBackupStatusSecretsPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.BackupSchedule.builder
      builder.backupSchedule(args(argsBuilder).build)

    /**
     * @param databases Databases included in the backup.
     * @return builder
     */
    inline def databases(args: Endofunction[com.pulumi.azurenative.web.inputs.DatabaseBackupSetting.Builder]*):
        com.pulumi.azurenative.web.inputs.ListWebAppBackupStatusSecretsPlainArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.DatabaseBackupSetting.builder
      builder.databases(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.inputs.ListWebAppBackupStatusSecretsSlotArgs.Builder)
    /**
     * @param backupSchedule Schedule for the backup if it is executed periodically.
     * @return builder
     */
    inline def backupSchedule(args: Endofunction[com.pulumi.azurenative.web.inputs.BackupScheduleArgs.Builder]):
        com.pulumi.azurenative.web.inputs.ListWebAppBackupStatusSecretsSlotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.BackupScheduleArgs.builder
      builder.backupSchedule(args(argsBuilder).build)

    /**
     * @param databases Databases included in the backup.
     * @return builder
     */
    inline def databases(args: Endofunction[com.pulumi.azurenative.web.inputs.DatabaseBackupSettingArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.ListWebAppBackupStatusSecretsSlotArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.DatabaseBackupSettingArgs.builder
      builder.databases(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.inputs.ListWebAppBackupStatusSecretsSlotPlainArgs.Builder)
    /**
     * @param backupSchedule Schedule for the backup if it is executed periodically.
     * @return builder
     */
    inline def backupSchedule(args: Endofunction[com.pulumi.azurenative.web.inputs.BackupSchedule.Builder]):
        com.pulumi.azurenative.web.inputs.ListWebAppBackupStatusSecretsSlotPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.BackupSchedule.builder
      builder.backupSchedule(args(argsBuilder).build)

    /**
     * @param databases Databases included in the backup.
     * @return builder
     */
    inline def databases(args: Endofunction[com.pulumi.azurenative.web.inputs.DatabaseBackupSetting.Builder]*):
        com.pulumi.azurenative.web.inputs.ListWebAppBackupStatusSecretsSlotPlainArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.DatabaseBackupSetting.builder
      builder.databases(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.inputs.LoginArgs.Builder)
    /**
     * @param cookieExpiration The configuration settings of the session cookie&#39;s expiration.
     * @return builder
     */
    inline def cookieExpiration(args: Endofunction[com.pulumi.azurenative.web.inputs.CookieExpirationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.LoginArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.CookieExpirationArgs.builder
      builder.cookieExpiration(args(argsBuilder).build)

    /**
     * @param nonce The configuration settings of the nonce used in the login flow.
     * @return builder
     */
    inline def nonce(args: Endofunction[com.pulumi.azurenative.web.inputs.NonceArgs.Builder]):
        com.pulumi.azurenative.web.inputs.LoginArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.NonceArgs.builder
      builder.nonce(args(argsBuilder).build)

    /**
     * @param routes The routes that specify the endpoints used for login and logout requests.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.web.inputs.LoginRoutesArgs.Builder]):
        com.pulumi.azurenative.web.inputs.LoginArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.LoginRoutesArgs.builder
      builder.routes(args(argsBuilder).build)

    /**
     * @param tokenStore The configuration settings of the token store.
     * @return builder
     */
    inline def tokenStore(args: Endofunction[com.pulumi.azurenative.web.inputs.TokenStoreArgs.Builder]):
        com.pulumi.azurenative.web.inputs.LoginArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.TokenStoreArgs.builder
      builder.tokenStore(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.OpenIdConnectRegistrationArgs.Builder)
    /**
     * @param clientCredential The authentication credentials of the custom Open ID Connect provider.
     * @return builder
     */
    inline def clientCredential(args: Endofunction[com.pulumi.azurenative.web.inputs.OpenIdConnectClientCredentialArgs.Builder]):
        com.pulumi.azurenative.web.inputs.OpenIdConnectRegistrationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.OpenIdConnectClientCredentialArgs.builder
      builder.clientCredential(args(argsBuilder).build)

    /**
     * @param openIdConnectConfiguration The configuration settings of the endpoints used for the custom Open ID Connect provider.
     * @return builder
     */
    inline def openIdConnectConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.OpenIdConnectConfigArgs.Builder]):
        com.pulumi.azurenative.web.inputs.OpenIdConnectRegistrationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.OpenIdConnectConfigArgs.builder
      builder.openIdConnectConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.OpenIdConnectRegistrationV1Args.Builder)
    /**
     * @param clientCredential The authentication credentials of the custom Open ID Connect provider.
     * @return builder
     */
    inline def clientCredential(args: Endofunction[com.pulumi.azurenative.web.inputs.OpenIdConnectClientCredentialV1Args.Builder]):
        com.pulumi.azurenative.web.inputs.OpenIdConnectRegistrationV1Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.OpenIdConnectClientCredentialV1Args.builder
      builder.clientCredential(args(argsBuilder).build)

    /**
     * @param openIdConnectConfiguration The configuration settings of the endpoints used for the custom Open ID Connect provider.
     * @return builder
     */
    inline def openIdConnectConfiguration(args: Endofunction[com.pulumi.azurenative.web.inputs.OpenIdConnectConfigArgs.Builder]):
        com.pulumi.azurenative.web.inputs.OpenIdConnectRegistrationV1Args.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.OpenIdConnectConfigArgs.builder
      builder.openIdConnectConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.RegistryAdapterArgs.Builder)
    /**
     * @param keyVaultSecretReference Key vault reference to the value that will be placed in the registry location
     * @return builder
     */
    inline def keyVaultSecretReference(args: Endofunction[com.pulumi.azurenative.web.inputs.KeyVaultReferenceWithStatusArgs.Builder]):
        com.pulumi.azurenative.web.inputs.RegistryAdapterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.KeyVaultReferenceWithStatusArgs.builder
      builder.keyVaultSecretReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder)
    /**
     * @param apiDefinition Information about the formal API definition for the app.
     * @return builder
     */
    inline def apiDefinition(args: Endofunction[com.pulumi.azurenative.web.inputs.ApiDefinitionInfoArgs.Builder]):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ApiDefinitionInfoArgs.builder
      builder.apiDefinition(args(argsBuilder).build)

    /**
     * @param apiManagementConfig Azure API management settings linked to the app.
     * @return builder
     */
    inline def apiManagementConfig(args: Endofunction[com.pulumi.azurenative.web.inputs.ApiManagementConfigArgs.Builder]):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ApiManagementConfigArgs.builder
      builder.apiManagementConfig(args(argsBuilder).build)

    /**
     * @param appSettings Application settings. This property is not returned in response to normal create and read requests since it may contain sensitive information.
     * @return builder
     */
    inline def appSettings(args: Endofunction[com.pulumi.azurenative.web.inputs.NameValuePairArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.NameValuePairArgs.builder
      builder.appSettings(args.map(_(argsBuilder).build)*)

    /**
     * @param autoHealRules Auto Heal rules.
     * @return builder
     */
    inline def autoHealRules(args: Endofunction[com.pulumi.azurenative.web.inputs.AutoHealRulesArgs.Builder]):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.AutoHealRulesArgs.builder
      builder.autoHealRules(args(argsBuilder).build)

    /**
     * @param azureStorageAccounts List of Azure Storage Accounts.
     * @return builder
     */
    inline def azureStorageAccounts(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.web.inputs.AzureStorageInfoValueArgs.Builder, com.pulumi.azurenative.web.inputs.AzureStorageInfoValueArgs]]):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      builder.azureStorageAccounts(entries(MapEntries.empty(args => args(com.pulumi.azurenative.web.inputs.AzureStorageInfoValueArgs.builder).build)).asJava)

    /**
     * @param connectionStrings Connection strings. This property is not returned in response to normal create and read requests since it may contain sensitive information.
     * @return builder
     */
    inline def connectionStrings(args: Endofunction[com.pulumi.azurenative.web.inputs.ConnStringInfoArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.ConnStringInfoArgs.builder
      builder.connectionStrings(args.map(_(argsBuilder).build)*)

    /**
     * @param cors Cross-Origin Resource Sharing (CORS) settings.
     * @return builder
     */
    inline def cors(args: Endofunction[com.pulumi.azurenative.web.inputs.CorsSettingsArgs.Builder]):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.CorsSettingsArgs.builder
      builder.cors(args(argsBuilder).build)

    /**
     * @param experiments This is work around for polymorphic types.
     * @return builder
     */
    inline def experiments(args: Endofunction[com.pulumi.azurenative.web.inputs.ExperimentsArgs.Builder]):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.ExperimentsArgs.builder
      builder.experiments(args(argsBuilder).build)

    /**
     * @param handlerMappings Handler mappings.
     * @return builder
     */
    inline def handlerMappings(args: Endofunction[com.pulumi.azurenative.web.inputs.HandlerMappingArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.HandlerMappingArgs.builder
      builder.handlerMappings(args.map(_(argsBuilder).build)*)

    /**
     * @param ipSecurityRestrictions IP security restrictions for main.
     * @return builder
     */
    inline def ipSecurityRestrictions(args: Endofunction[com.pulumi.azurenative.web.inputs.IpSecurityRestrictionArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.IpSecurityRestrictionArgs.builder
      builder.ipSecurityRestrictions(args.map(_(argsBuilder).build)*)

    /**
     * @param limits Site limits.
     * @return builder
     */
    inline def limits(args: Endofunction[com.pulumi.azurenative.web.inputs.SiteLimitsArgs.Builder]):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.SiteLimitsArgs.builder
      builder.limits(args(argsBuilder).build)

    /**
     * @param metadata Application metadata. This property cannot be retrieved, since it may contain secrets.
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.web.inputs.NameValuePairArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.NameValuePairArgs.builder
      builder.metadata(args.map(_(argsBuilder).build)*)

    /**
     * @param push Push endpoint settings.
     * @return builder
     */
    inline def push(args: Endofunction[com.pulumi.azurenative.web.inputs.PushSettingsArgs.Builder]):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.PushSettingsArgs.builder
      builder.push(args(argsBuilder).build)

    /**
     * @param scmIpSecurityRestrictions IP security restrictions for scm.
     * @return builder
     */
    inline def scmIpSecurityRestrictions(args: Endofunction[com.pulumi.azurenative.web.inputs.IpSecurityRestrictionArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.IpSecurityRestrictionArgs.builder
      builder.scmIpSecurityRestrictions(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualApplications Virtual applications.
     * @return builder
     */
    inline def virtualApplications(args: Endofunction[com.pulumi.azurenative.web.inputs.VirtualApplicationArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.SiteConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.VirtualApplicationArgs.builder
      builder.virtualApplications(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.inputs.SkuDescriptionArgs.Builder)
    /**
     * @param capabilities Capabilities of the SKU, e.g., is traffic manager enabled?
     * @return builder
     */
    inline def capabilities(args: Endofunction[com.pulumi.azurenative.web.inputs.CapabilityArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.SkuDescriptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.CapabilityArgs.builder
      builder.capabilities(args.map(_(argsBuilder).build)*)

    /**
     * @param skuCapacity Min, max, and default scale values of the SKU.
     * @return builder
     */
    inline def skuCapacity(args: Endofunction[com.pulumi.azurenative.web.inputs.SkuCapacityArgs.Builder]):
        com.pulumi.azurenative.web.inputs.SkuDescriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.SkuCapacityArgs.builder
      builder.skuCapacity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.StorageMountArgs.Builder)
    /**
     * @param credentialsKeyVaultReference KV reference to the credentials to connect to the share.
     * @return builder
     */
    inline def credentialsKeyVaultReference(args: Endofunction[com.pulumi.azurenative.web.inputs.KeyVaultReferenceWithStatusArgs.Builder]):
        com.pulumi.azurenative.web.inputs.StorageMountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.KeyVaultReferenceWithStatusArgs.builder
      builder.credentialsKeyVaultReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.TokenStoreArgs.Builder)
    /**
     * @param azureBlobStorage The configuration settings of the storage of the tokens if blob storage is used.
     * @return builder
     */
    inline def azureBlobStorage(args: Endofunction[com.pulumi.azurenative.web.inputs.BlobStorageTokenStoreArgs.Builder]):
        com.pulumi.azurenative.web.inputs.TokenStoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.BlobStorageTokenStoreArgs.builder
      builder.azureBlobStorage(args(argsBuilder).build)

    /**
     * @param fileSystem The configuration settings of the storage of the tokens if a file system is used.
     * @return builder
     */
    inline def fileSystem(args: Endofunction[com.pulumi.azurenative.web.inputs.FileSystemTokenStoreArgs.Builder]):
        com.pulumi.azurenative.web.inputs.TokenStoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.FileSystemTokenStoreArgs.builder
      builder.fileSystem(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.TwitterArgs.Builder)
    /**
     * @param registration The configuration settings of the app registration for the Twitter provider.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.web.inputs.TwitterRegistrationArgs.Builder]):
        com.pulumi.azurenative.web.inputs.TwitterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.TwitterRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.web.inputs.VirtualApplicationArgs.Builder)
    /**
     * @param virtualDirectories Virtual directories for virtual application.
     * @return builder
     */
    inline def virtualDirectories(args: Endofunction[com.pulumi.azurenative.web.inputs.VirtualDirectoryArgs.Builder]*):
        com.pulumi.azurenative.web.inputs.VirtualApplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.web.inputs.VirtualDirectoryArgs.builder
      builder.virtualDirectories(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.web.inputs.WsdlDefinitionArgs.Builder)
    /**
     * @param service The service with name and endpoint names
     * @return builder
     */
    inline def service(args: Endofunction[com.pulumi.azurenative.web.inputs.WsdlServiceArgs.Builder]):
        com.pulumi.azurenative.web.inputs.WsdlDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.web.inputs.WsdlServiceArgs.builder
      builder.service(args(argsBuilder).build)
