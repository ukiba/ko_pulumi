package org.ukiba.ko_pulumi
package azurenative

object appplatform_ext:
  extension (builder: com.pulumi.azurenative.appplatform.ApiPortalArgs.Builder)
    /**
     * @param properties API portal properties payload
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ApiPortalPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.ApiPortalArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ApiPortalPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Sku of the API portal resource
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.appplatform.ApiPortalArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.ApiPortalCustomDomainArgs.Builder)
    /**
     * @param properties The properties of custom domain for API portal
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ApiPortalCustomDomainPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.ApiPortalCustomDomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ApiPortalCustomDomainPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.ApmArgs.Builder)
    /**
     * @param properties Properties of an APM
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ApmPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.ApmArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ApmPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.AppArgs.Builder)
    /**
     * @param identity The Managed Identity type of the app resource
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ManagedIdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.AppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ManagedIdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Properties of the App resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.AppResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.AppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.AppResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.ApplicationAcceleratorArgs.Builder)
    /**
     * @param sku Sku of the application accelerator resource
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.appplatform.ApplicationAcceleratorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.BindingArgs.Builder)
    /**
     * @param properties Properties of the Binding resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.BindingResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.BindingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.BindingResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.BuildServiceAgentPoolArgs.Builder)
    /**
     * @param properties build service agent pool properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.BuildServiceAgentPoolPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.BuildServiceAgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.BuildServiceAgentPoolPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.BuildServiceBuildArgs.Builder)
    /**
     * @param properties Properties of the build resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.BuildPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.BuildServiceBuildArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.BuildPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.BuildServiceBuilderArgs.Builder)
    /**
     * @param properties Property of the Builder resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.BuilderPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.BuildServiceBuilderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.BuilderPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.BuildpackBindingArgs.Builder)
    /**
     * @param properties Properties of a buildpack binding
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.BuildpackBindingPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.BuildpackBindingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.BuildpackBindingPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.ConfigServerArgs.Builder)
    /**
     * @param properties Properties of the Config Server resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ConfigServerPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.ConfigServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ConfigServerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.ConfigurationServiceArgs.Builder)
    /**
     * @param properties Application Configuration Service properties payload
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ConfigurationServicePropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.ConfigurationServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ConfigurationServicePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.ContainerRegistryArgs.Builder)
    /**
     * @param properties Properties of the container registry resource payload.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ContainerRegistryPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.ContainerRegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ContainerRegistryPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.CustomDomainArgs.Builder)
    /**
     * @param properties Properties of the custom domain resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.CustomDomainPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.CustomDomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.CustomDomainPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.CustomizedAcceleratorArgs.Builder)
    /**
     * @param properties Customized accelerator properties payload
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.CustomizedAcceleratorPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.CustomizedAcceleratorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.CustomizedAcceleratorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Sku of the customized accelerator resource
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.appplatform.CustomizedAcceleratorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.DeploymentArgs.Builder)
    /**
     * @param properties Properties of the Deployment resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.DeploymentResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.DeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.DeploymentResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Sku of the Deployment resource
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.appplatform.DeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.DevToolPortalArgs.Builder)
    /**
     * @param properties Dev Tool Portal properties payload
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.DevToolPortalPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.DevToolPortalArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.DevToolPortalPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.GatewayArgs.Builder)
    /**
     * @param properties Spring Cloud Gateway properties payload
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GatewayPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.GatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GatewayPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Sku of the Spring Cloud Gateway resource
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.appplatform.GatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.GatewayCustomDomainArgs.Builder)
    /**
     * @param properties The properties of custom domain for Spring Cloud Gateway
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GatewayCustomDomainPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.GatewayCustomDomainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GatewayCustomDomainPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.GatewayRouteConfigArgs.Builder)
    /**
     * @param properties API route config of the Spring Cloud Gateway
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GatewayRouteConfigPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.GatewayRouteConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GatewayRouteConfigPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.JobArgs.Builder)
    /**
     * @param properties Properties of the Job resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.JobResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.JobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.JobResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.MonitoringSettingArgs.Builder)
    /**
     * @param properties Properties of the Monitoring Setting resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.MonitoringSettingPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.MonitoringSettingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.MonitoringSettingPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.ServiceArgs.Builder)
    /**
     * @param properties Properties of the Service resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ClusterResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.ServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ClusterResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Sku of the Service resource
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.appplatform.ServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.StorageArgs.Builder)
    /**
     * @param properties Properties of the storage resource payload.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.StorageAccountArgs.Builder]):
        com.pulumi.azurenative.appplatform.StorageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.StorageAccountArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.ApiPortalPropertiesArgs.Builder)
    /**
     * @param ssoProperties Single sign-on related configuration
     * @return builder
     */
    inline def ssoProperties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.SsoPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ApiPortalPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.SsoPropertiesArgs.builder
      builder.ssoProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.AppResourcePropertiesArgs.Builder)
    /**
     * @param customPersistentDisks List of custom persistent disks
     * @return builder
     */
    inline def customPersistentDisks(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.CustomPersistentDiskResourceArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.AppResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.CustomPersistentDiskResourceArgs.builder
      builder.customPersistentDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param ingressSettings App ingress settings payload.
     * @return builder
     */
    inline def ingressSettings(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.IngressSettingsArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.AppResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.IngressSettingsArgs.builder
      builder.ingressSettings(args(argsBuilder).build)

    /**
     * @param loadedCertificates Collection of loaded certificates
     * @return builder
     */
    inline def loadedCertificates(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.LoadedCertificateArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.AppResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.LoadedCertificateArgs.builder
      builder.loadedCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param persistentDisk Persistent disk settings
     * @return builder
     */
    inline def persistentDisk(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.PersistentDiskArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.AppResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.PersistentDiskArgs.builder
      builder.persistentDisk(args(argsBuilder).build)

    /**
     * @param secrets Collection of auth secrets
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.SecretArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.AppResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.SecretArgs.builder
      builder.secrets(args.map(_(argsBuilder).build)*)

    /**
     * @param temporaryDisk Temporary disk settings
     * @return builder
     */
    inline def temporaryDisk(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.TemporaryDiskArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.AppResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.TemporaryDiskArgs.builder
      builder.temporaryDisk(args(argsBuilder).build)

    /**
     * @param vnetAddons Additional App settings in vnet injection instance
     * @return builder
     */
    inline def vnetAddons(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.AppVNetAddonsArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.AppResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.AppVNetAddonsArgs.builder
      builder.vnetAddons(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.BuildPropertiesArgs.Builder)
    /**
     * @param apms The APMs for this build
     * @return builder
     */
    inline def apms(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ApmReferenceArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.BuildPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.ApmReferenceArgs.builder
      builder.apms(args.map(_(argsBuilder).build)*)

    /**
     * @param certificates The CA Certificates for this build
     * @return builder
     */
    inline def certificates(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.CertificateReferenceArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.BuildPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.CertificateReferenceArgs.builder
      builder.certificates(args.map(_(argsBuilder).build)*)

    /**
     * @param resourceRequests The customized build resource for this build
     * @return builder
     */
    inline def resourceRequests(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.BuildResourceRequestsArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.BuildPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.BuildResourceRequestsArgs.builder
      builder.resourceRequests(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.BuildServiceAgentPoolPropertiesArgs.Builder)
    /**
     * @param poolSize build service agent pool size properties
     * @return builder
     */
    inline def poolSize(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.BuildServiceAgentPoolSizePropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.BuildServiceAgentPoolPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.BuildServiceAgentPoolSizePropertiesArgs.builder
      builder.poolSize(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.BuilderPropertiesArgs.Builder)
    /**
     * @param buildpackGroups Builder buildpack groups.
     * @return builder
     */
    inline def buildpackGroups(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.BuildpacksGroupPropertiesArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.BuilderPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.BuildpacksGroupPropertiesArgs.builder
      builder.buildpackGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param stack Builder cluster stack property.
     * @return builder
     */
    inline def stack(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.StackPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.BuilderPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.StackPropertiesArgs.builder
      builder.stack(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.BuildpackBindingPropertiesArgs.Builder)
    /**
     * @param launchProperties The object describes the buildpack binding launch properties
     * @return builder
     */
    inline def launchProperties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.BuildpackBindingLaunchPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.BuildpackBindingPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.BuildpackBindingLaunchPropertiesArgs.builder
      builder.launchProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.BuildpacksGroupPropertiesArgs.Builder)
    /**
     * @param buildpacks Buildpacks in the buildpack group
     * @return builder
     */
    inline def buildpacks(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.BuildpackPropertiesArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.BuildpacksGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.BuildpackPropertiesArgs.builder
      builder.buildpacks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.ClusterResourcePropertiesArgs.Builder)
    /**
     * @param maintenanceScheduleConfiguration Additional Service settings for planned maintenance
     * @return builder
     */
    inline def maintenanceScheduleConfiguration(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.WeeklyMaintenanceScheduleConfigurationArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ClusterResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.WeeklyMaintenanceScheduleConfigurationArgs.builder
      builder.maintenanceScheduleConfiguration(args(argsBuilder).build)

    /**
     * @param marketplaceResource Purchasing 3rd party product of the Service resource.
     * @return builder
     */
    inline def marketplaceResource(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.MarketplaceResourceArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ClusterResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.MarketplaceResourceArgs.builder
      builder.marketplaceResource(args(argsBuilder).build)

    /**
     * @param networkProfile Network profile of the Service
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ClusterResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param vnetAddons Additional Service settings in vnet injection instance
     * @return builder
     */
    inline def vnetAddons(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ServiceVNetAddonsArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ClusterResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ServiceVNetAddonsArgs.builder
      builder.vnetAddons(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.ConfigServerGitPropertyArgs.Builder)
    /**
     * @param repositories Repositories of git.
     * @return builder
     */
    inline def repositories(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GitPatternRepositoryArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.ConfigServerGitPropertyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.GitPatternRepositoryArgs.builder
      builder.repositories(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.ConfigServerPropertiesArgs.Builder)
    /**
     * @param configServer Settings of config server.
     * @return builder
     */
    inline def configServer(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ConfigServerSettingsArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ConfigServerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ConfigServerSettingsArgs.builder
      builder.configServer(args(argsBuilder).build)

    /**
     * @param error Error when apply config server settings.
     * @return builder
     */
    inline def error(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ErrorArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ConfigServerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ErrorArgs.builder
      builder.error(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.ConfigServerSettingsArgs.Builder)
    /**
     * @param gitProperty Property of git environment.
     * @return builder
     */
    inline def gitProperty(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ConfigServerGitPropertyArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ConfigServerSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ConfigServerGitPropertyArgs.builder
      builder.gitProperty(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.ConfigurationServiceGitPropertyArgs.Builder)
    /**
     * @param repositories Repositories of Application Configuration Service git property.
     * @return builder
     */
    inline def repositories(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ConfigurationServiceGitRepositoryArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.ConfigurationServiceGitPropertyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.ConfigurationServiceGitRepositoryArgs.builder
      builder.repositories(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.ConfigurationServicePropertiesArgs.Builder)
    /**
     * @param settings The settings of Application Configuration Service.
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ConfigurationServiceSettingsArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ConfigurationServicePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ConfigurationServiceSettingsArgs.builder
      builder.settings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.ConfigurationServiceSettingsArgs.Builder)
    /**
     * @param gitProperty Property of git environment.
     * @return builder
     */
    inline def gitProperty(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ConfigurationServiceGitPropertyArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ConfigurationServiceSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ConfigurationServiceGitPropertyArgs.builder
      builder.gitProperty(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.ContainerRegistryPropertiesArgs.Builder)
    /**
     * @param credentials The credentials of the container registry resource.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ContainerRegistryBasicCredentialsArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ContainerRegistryPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ContainerRegistryBasicCredentialsArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.CustomContainerArgs.Builder)
    /**
     * @param imageRegistryCredential Credential of the image registry
     * @return builder
     */
    inline def imageRegistryCredential(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ImageRegistryCredentialArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.CustomContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ImageRegistryCredentialArgs.builder
      builder.imageRegistryCredential(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.CustomContainerUserSourceInfoArgs.Builder)
    /**
     * @param customContainer Custom container payload
     * @return builder
     */
    inline def customContainer(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.CustomContainerArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.CustomContainerUserSourceInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.CustomContainerArgs.builder
      builder.customContainer(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.CustomPersistentDiskResourceArgs.Builder)
    /**
     * @param customPersistentDiskProperties Properties of the custom persistent disk resource payload.
     * @return builder
     */
    inline def customPersistentDiskProperties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.AzureFileVolumeArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.CustomPersistentDiskResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.AzureFileVolumeArgs.builder
      builder.customPersistentDiskProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.CustomScaleRuleArgs.Builder)
    /**
     * @param auth Authentication secrets for the custom scale rule.
     * @return builder
     */
    inline def auth(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ScaleRuleAuthArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.CustomScaleRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.ScaleRuleAuthArgs.builder
      builder.auth(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.CustomizedAcceleratorPropertiesArgs.Builder)
    inline def gitRepository(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.AcceleratorGitRepositoryArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.CustomizedAcceleratorPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.AcceleratorGitRepositoryArgs.builder
      builder.gitRepository(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.DeploymentResourcePropertiesArgs.Builder)
    /**
     * @param deploymentSettings Deployment settings of the Deployment
     * @return builder
     */
    inline def deploymentSettings(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.DeploymentSettingsArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.DeploymentResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.DeploymentSettingsArgs.builder
      builder.deploymentSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.DeploymentSettingsArgs.Builder)
    /**
     * @param apms Collection of ApmReferences
     * @return builder
     */
    inline def apms(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ApmReferenceArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.DeploymentSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.ApmReferenceArgs.builder
      builder.apms(args.map(_(argsBuilder).build)*)

    /**
     * @param containerProbeSettings Container liveness and readiness probe settings
     * @return builder
     */
    inline def containerProbeSettings(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ContainerProbeSettingsArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.DeploymentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ContainerProbeSettingsArgs.builder
      builder.containerProbeSettings(args(argsBuilder).build)

    /**
     * @param livenessProbe Periodic probe of App Instance liveness. App Instance will be restarted if the probe fails. More info: https://kubernetes.io/docs/concepts/workloads/pods/pod-lifecycle#container-probes
     * @return builder
     */
    inline def livenessProbe(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ProbeArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.DeploymentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ProbeArgs.builder
      builder.livenessProbe(args(argsBuilder).build)

    /**
     * @param readinessProbe Periodic probe of App Instance service readiness. App Instance will be removed from service endpoints if the probe fails. More info: https://kubernetes.io/docs/concepts/workloads/pods/pod-lifecycle#container-probes
     * @return builder
     */
    inline def readinessProbe(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ProbeArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.DeploymentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ProbeArgs.builder
      builder.readinessProbe(args(argsBuilder).build)

    /**
     * @param resourceRequests The requested resource quantity for required CPU and Memory. It is recommended that using this field to represent the required CPU and Memory, the old field cpu and memoryInGB will be deprecated later.
     * @return builder
     */
    inline def resourceRequests(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ResourceRequestsArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.DeploymentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ResourceRequestsArgs.builder
      builder.resourceRequests(args(argsBuilder).build)

    /**
     * @param scale Scaling properties for the Azure Spring Apps App Instance.
     * @return builder
     */
    inline def scale(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ScaleArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.DeploymentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ScaleArgs.builder
      builder.scale(args(argsBuilder).build)

    /**
     * @param startupProbe StartupProbe indicates that the App Instance has successfully initialized. If specified, no other probes are executed until this completes successfully. If this probe fails, the Pod will be restarted, just as if the livenessProbe failed. This can be used to provide different probe parameters at the beginning of a App Instance&#39;s lifecycle, when it might take a long time to load data or warm a cache, than during steady-state operation. This cannot be updated. More info: https://kubernetes.io/docs/concepts/workloads/pods/pod-lifecycle#container-probes
     * @return builder
     */
    inline def startupProbe(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ProbeArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.DeploymentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ProbeArgs.builder
      builder.startupProbe(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.DevToolPortalFeatureSettingsArgs.Builder)
    /**
     * @param applicationAccelerator Detail of Accelerator plugin
     * @return builder
     */
    inline def applicationAccelerator(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.DevToolPortalFeatureDetailArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.DevToolPortalFeatureSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.DevToolPortalFeatureDetailArgs.builder
      builder.applicationAccelerator(args(argsBuilder).build)

    /**
     * @param applicationLiveView Detail of App Live View plugin
     * @return builder
     */
    inline def applicationLiveView(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.DevToolPortalFeatureDetailArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.DevToolPortalFeatureSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.DevToolPortalFeatureDetailArgs.builder
      builder.applicationLiveView(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.DevToolPortalPropertiesArgs.Builder)
    /**
     * @param features Settings for Dev Tool Portal
     * @return builder
     */
    inline def features(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.DevToolPortalFeatureSettingsArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.DevToolPortalPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.DevToolPortalFeatureSettingsArgs.builder
      builder.features(args(argsBuilder).build)

    /**
     * @param ssoProperties Single sign-on related configuration
     * @return builder
     */
    inline def ssoProperties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.DevToolPortalSsoPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.DevToolPortalPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.DevToolPortalSsoPropertiesArgs.builder
      builder.ssoProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.GatewayPropertiesArgs.Builder)
    /**
     * @param apiMetadataProperties API metadata property for Spring Cloud Gateway
     * @return builder
     */
    inline def apiMetadataProperties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GatewayApiMetadataPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.GatewayPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GatewayApiMetadataPropertiesArgs.builder
      builder.apiMetadataProperties(args(argsBuilder).build)

    /**
     * @param apms Collection of ApmReferences in service level
     * @return builder
     */
    inline def apms(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ApmReferenceArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.GatewayPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.ApmReferenceArgs.builder
      builder.apms(args.map(_(argsBuilder).build)*)

    /**
     * @param clientAuth Client-Certification Authentication.
     * @return builder
     */
    inline def clientAuth(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GatewayPropertiesClientAuthArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.GatewayPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GatewayPropertiesClientAuthArgs.builder
      builder.clientAuth(args(argsBuilder).build)

    /**
     * @param corsProperties Cross-Origin Resource Sharing property
     * @return builder
     */
    inline def corsProperties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GatewayCorsPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.GatewayPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GatewayCorsPropertiesArgs.builder
      builder.corsProperties(args(argsBuilder).build)

    /**
     * @param environmentVariables Environment variables of Spring Cloud Gateway
     * @return builder
     */
    inline def environmentVariables(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GatewayPropertiesEnvironmentVariablesArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.GatewayPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GatewayPropertiesEnvironmentVariablesArgs.builder
      builder.environmentVariables(args(argsBuilder).build)

    /**
     * @param resourceRequests The requested resource quantity for required CPU and Memory.
     * @return builder
     */
    inline def resourceRequests(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GatewayResourceRequestsArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.GatewayPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GatewayResourceRequestsArgs.builder
      builder.resourceRequests(args(argsBuilder).build)

    /**
     * @param ssoProperties Single sign-on related configuration
     * @return builder
     */
    inline def ssoProperties(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.SsoPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.GatewayPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.SsoPropertiesArgs.builder
      builder.ssoProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.GatewayRouteConfigPropertiesArgs.Builder)
    /**
     * @param openApi OpenAPI properties of Spring Cloud Gateway route config.
     * @return builder
     */
    inline def openApi(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GatewayRouteConfigOpenApiPropertiesArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.GatewayRouteConfigPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GatewayRouteConfigOpenApiPropertiesArgs.builder
      builder.openApi(args(argsBuilder).build)

    /**
     * @param routes Array of API routes, each route contains properties such as `title`, `uri`, `ssoEnabled`, `predicates`, `filters`.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GatewayApiRouteArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.GatewayRouteConfigPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.GatewayApiRouteArgs.builder
      builder.routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.HttpScaleRuleArgs.Builder)
    /**
     * @param auth Authentication secrets for the custom scale rule.
     * @return builder
     */
    inline def auth(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ScaleRuleAuthArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.HttpScaleRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.ScaleRuleAuthArgs.builder
      builder.auth(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.IngressSettingsArgs.Builder)
    /**
     * @param clientAuth Client-Certification Authentication.
     * @return builder
     */
    inline def clientAuth(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.IngressSettingsClientAuthArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.IngressSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.IngressSettingsClientAuthArgs.builder
      builder.clientAuth(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.JobExecutionTemplateArgs.Builder)
    /**
     * @param environmentVariables Environment variables of Job execution
     * @return builder
     */
    inline def environmentVariables(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.EnvVarArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.JobExecutionTemplateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.EnvVarArgs.builder
      builder.environmentVariables(args.map(_(argsBuilder).build)*)

    /**
     * @param resourceRequests The requested resource quantity for required CPU and Memory.
     * @return builder
     */
    inline def resourceRequests(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.JobResourceRequestsArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.JobExecutionTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.JobResourceRequestsArgs.builder
      builder.resourceRequests(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.JobResourcePropertiesArgs.Builder)
    /**
     * @param managedComponentReferences Referenced managed components collection
     * @return builder
     */
    inline def managedComponentReferences(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ManagedComponentReferenceArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.JobResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.ManagedComponentReferenceArgs.builder
      builder.managedComponentReferences(args.map(_(argsBuilder).build)*)

    /**
     * @param template The template which is applied for all executions of the Job.
     * @return builder
     */
    inline def template(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.JobExecutionTemplateArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.JobResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.JobExecutionTemplateArgs.builder
      builder.template(args(argsBuilder).build)

    /**
     * @param triggerConfig The Job trigger related configuration.
     * @return builder
     */
    inline def triggerConfig(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ManualJobTriggerConfigArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.JobResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ManualJobTriggerConfigArgs.builder
      builder.triggerConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.MonitoringSettingPropertiesArgs.Builder)
    /**
     * @param error Error when apply Monitoring Setting changes.
     * @return builder
     */
    inline def error(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ErrorArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.MonitoringSettingPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ErrorArgs.builder
      builder.error(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.NetworkProfileArgs.Builder)
    /**
     * @param ingressConfig Ingress configuration payload for Azure Spring Apps resource.
     * @return builder
     */
    inline def ingressConfig(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.IngressConfigArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.NetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.IngressConfigArgs.builder
      builder.ingressConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.QueueScaleRuleArgs.Builder)
    /**
     * @param auth Authentication secrets for the queue scale rule.
     * @return builder
     */
    inline def auth(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ScaleRuleAuthArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.QueueScaleRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.ScaleRuleAuthArgs.builder
      builder.auth(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.ScaleArgs.Builder)
    /**
     * @param rules Scaling rules.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ScaleRuleArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.ScaleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.ScaleRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.ScaleRuleArgs.Builder)
    /**
     * @param azureQueue Azure Queue based scaling.
     * @return builder
     */
    inline def azureQueue(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.QueueScaleRuleArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ScaleRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.QueueScaleRuleArgs.builder
      builder.azureQueue(args(argsBuilder).build)

    /**
     * @param custom Custom scale rule.
     * @return builder
     */
    inline def custom(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.CustomScaleRuleArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ScaleRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.CustomScaleRuleArgs.builder
      builder.custom(args(argsBuilder).build)

    /**
     * @param http HTTP requests based scaling.
     * @return builder
     */
    inline def http(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.HttpScaleRuleArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ScaleRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.HttpScaleRuleArgs.builder
      builder.http(args(argsBuilder).build)

    /**
     * @param tcp Tcp requests based scaling.
     * @return builder
     */
    inline def tcp(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.TcpScaleRuleArgs.Builder]):
        com.pulumi.azurenative.appplatform.inputs.ScaleRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.TcpScaleRuleArgs.builder
      builder.tcp(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appplatform.inputs.TcpScaleRuleArgs.Builder)
    /**
     * @param auth Authentication secrets for the tcp scale rule.
     * @return builder
     */
    inline def auth(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ScaleRuleAuthArgs.Builder]*):
        com.pulumi.azurenative.appplatform.inputs.TcpScaleRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appplatform.inputs.ScaleRuleAuthArgs.builder
      builder.auth(args.map(_(argsBuilder).build)*)
