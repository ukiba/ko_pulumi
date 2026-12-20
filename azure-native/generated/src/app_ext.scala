package org.ukiba.ko_pulumi
package azurenative

object app_ext:
  extension (builder: com.pulumi.azurenative.app.AgentArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.app.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.app.AgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.app.inputs.AgentPropertiesArgs.Builder]):
        com.pulumi.azurenative.app.AgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AgentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.AgentSpaceArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.app.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.app.AgentSpaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.app.inputs.AgentSpacePropertiesArgs.Builder]):
        com.pulumi.azurenative.app.AgentSpaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AgentSpacePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.AgentSpacesConnectorArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.app.inputs.AgentSpaceConnectorPropertiesArgs.Builder]):
        com.pulumi.azurenative.app.AgentSpacesConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AgentSpaceConnectorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.AgentsConnectorArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.app.inputs.AgentConnectorPropertiesArgs.Builder]):
        com.pulumi.azurenative.app.AgentsConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AgentConnectorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.AppResiliencyArgs.Builder)
    /**
     * @param circuitBreakerPolicy Policy that defines circuit breaker conditions
     * @return builder
     */
    inline def circuitBreakerPolicy(args: Endofunction[com.pulumi.azurenative.app.inputs.CircuitBreakerPolicyArgs.Builder]):
        com.pulumi.azurenative.app.AppResiliencyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.CircuitBreakerPolicyArgs.builder
      builder.circuitBreakerPolicy(args(argsBuilder).build)

    /**
     * @param httpConnectionPool Defines parameters for http connection pooling
     * @return builder
     */
    inline def httpConnectionPool(args: Endofunction[com.pulumi.azurenative.app.inputs.HttpConnectionPoolArgs.Builder]):
        com.pulumi.azurenative.app.AppResiliencyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.HttpConnectionPoolArgs.builder
      builder.httpConnectionPool(args(argsBuilder).build)

    /**
     * @param httpRetryPolicy Policy that defines http request retry conditions
     * @return builder
     */
    inline def httpRetryPolicy(args: Endofunction[com.pulumi.azurenative.app.inputs.HttpRetryPolicyArgs.Builder]):
        com.pulumi.azurenative.app.AppResiliencyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.HttpRetryPolicyArgs.builder
      builder.httpRetryPolicy(args(argsBuilder).build)

    /**
     * @param tcpConnectionPool Defines parameters for tcp connection pooling
     * @return builder
     */
    inline def tcpConnectionPool(args: Endofunction[com.pulumi.azurenative.app.inputs.TcpConnectionPoolArgs.Builder]):
        com.pulumi.azurenative.app.AppResiliencyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.TcpConnectionPoolArgs.builder
      builder.tcpConnectionPool(args(argsBuilder).build)

    /**
     * @param tcpRetryPolicy Policy that defines tcp request retry conditions
     * @return builder
     */
    inline def tcpRetryPolicy(args: Endofunction[com.pulumi.azurenative.app.inputs.TcpRetryPolicyArgs.Builder]):
        com.pulumi.azurenative.app.AppResiliencyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.TcpRetryPolicyArgs.builder
      builder.tcpRetryPolicy(args(argsBuilder).build)

    /**
     * @param timeoutPolicy Policy to set request timeouts
     * @return builder
     */
    inline def timeoutPolicy(args: Endofunction[com.pulumi.azurenative.app.inputs.TimeoutPolicyArgs.Builder]):
        com.pulumi.azurenative.app.AppResiliencyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.TimeoutPolicyArgs.builder
      builder.timeoutPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.BuildArgs.Builder)
    /**
     * @param configuration Configuration of the build.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.app.inputs.BuildConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.BuildArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.BuildConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

    /**
     * @param destinationContainerRegistry Container registry that the final image will be uploaded to.
     * @return builder
     */
    inline def destinationContainerRegistry(args: Endofunction[com.pulumi.azurenative.app.inputs.ContainerRegistryWithCustomImageArgs.Builder]):
        com.pulumi.azurenative.app.BuildArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ContainerRegistryWithCustomImageArgs.builder
      builder.destinationContainerRegistry(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.BuilderArgs.Builder)
    /**
     * @param containerRegistries List of mappings of container registries and the managed identity used to connect to it.
     * @return builder
     */
    inline def containerRegistries(args: Endofunction[com.pulumi.azurenative.app.inputs.ContainerRegistryArgs.Builder]*):
        com.pulumi.azurenative.app.BuilderArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ContainerRegistryArgs.builder
      builder.containerRegistries(args.map(_(argsBuilder).build)*)

    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.app.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.app.BuilderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.CertificateArgs.Builder)
    /**
     * @param properties Certificate resource specific properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.app.inputs.CertificatePropertiesArgs.Builder]):
        com.pulumi.azurenative.app.CertificateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.CertificatePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.ConnectedEnvironmentArgs.Builder)
    /**
     * @param customDomainConfiguration Custom domain configuration for the environment
     * @return builder
     */
    inline def customDomainConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.CustomDomainConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ConnectedEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.CustomDomainConfigurationArgs.builder
      builder.customDomainConfiguration(args(argsBuilder).build)

    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.app.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.app.ConnectedEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.ConnectedEnvironmentsCertificateArgs.Builder)
    /**
     * @param properties Certificate resource specific properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.app.inputs.CertificatePropertiesArgs.Builder]):
        com.pulumi.azurenative.app.ConnectedEnvironmentsCertificateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.CertificatePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.ConnectedEnvironmentsDaprComponentArgs.Builder)
    /**
     * @param metadata Component metadata
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprMetadataArgs.Builder]*):
        com.pulumi.azurenative.app.ConnectedEnvironmentsDaprComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.DaprMetadataArgs.builder
      builder.metadata(args.map(_(argsBuilder).build)*)

    /**
     * @param secrets Collection of secrets used by a Dapr component
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.app.inputs.SecretArgs.Builder]*):
        com.pulumi.azurenative.app.ConnectedEnvironmentsDaprComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.SecretArgs.builder
      builder.secrets(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceComponentBind List of container app services that are bound to the Dapr component
     * @return builder
     */
    inline def serviceComponentBind(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprComponentServiceBindingArgs.Builder]*):
        com.pulumi.azurenative.app.ConnectedEnvironmentsDaprComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.DaprComponentServiceBindingArgs.builder
      builder.serviceComponentBind(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.ConnectedEnvironmentsStorageArgs.Builder)
    /**
     * @param properties Storage properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.app.inputs.ConnectedEnvironmentStoragePropertiesArgs.Builder]):
        com.pulumi.azurenative.app.ConnectedEnvironmentsStorageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ConnectedEnvironmentStoragePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.ContainerAppArgs.Builder)
    /**
     * @param configuration Non versioned Container App configuration properties.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.app.inputs.ConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.app.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param identity managed identities for the Container App to interact with other Azure services without maintaining any secrets or credentials in code.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.app.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param patchingConfiguration Container App auto patch configuration.
     * @return builder
     */
    inline def patchingConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.ContainerAppPatchingConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ContainerAppPatchingConfigurationArgs.builder
      builder.patchingConfiguration(args(argsBuilder).build)

    /**
     * @param template Container App versioned application definition.
     * @return builder
     */
    inline def template(args: Endofunction[com.pulumi.azurenative.app.inputs.TemplateArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.TemplateArgs.builder
      builder.template(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.ContainerAppsAuthConfigArgs.Builder)
    /**
     * @param encryptionSettings The configuration settings of the secrets references of encryption key and signing key for ContainerApp Service Authentication/Authorization.
     * @return builder
     */
    inline def encryptionSettings(args: Endofunction[com.pulumi.azurenative.app.inputs.EncryptionSettingsArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppsAuthConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.EncryptionSettingsArgs.builder
      builder.encryptionSettings(args(argsBuilder).build)

    /**
     * @param globalValidation The configuration settings that determines the validation flow of users using  Service Authentication/Authorization.
     * @return builder
     */
    inline def globalValidation(args: Endofunction[com.pulumi.azurenative.app.inputs.GlobalValidationArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppsAuthConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GlobalValidationArgs.builder
      builder.globalValidation(args(argsBuilder).build)

    /**
     * @param httpSettings The configuration settings of the HTTP requests for authentication and authorization requests made against ContainerApp Service Authentication/Authorization.
     * @return builder
     */
    inline def httpSettings(args: Endofunction[com.pulumi.azurenative.app.inputs.HttpSettingsArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppsAuthConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.HttpSettingsArgs.builder
      builder.httpSettings(args(argsBuilder).build)

    /**
     * @param identityProviders The configuration settings of each of the identity providers used to configure ContainerApp Service Authentication/Authorization.
     * @return builder
     */
    inline def identityProviders(args: Endofunction[com.pulumi.azurenative.app.inputs.IdentityProvidersArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppsAuthConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.IdentityProvidersArgs.builder
      builder.identityProviders(args(argsBuilder).build)

    /**
     * @param login The configuration settings of the login flow of users using ContainerApp Service Authentication/Authorization.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.app.inputs.LoginArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppsAuthConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.LoginArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param platform The configuration settings of the platform of ContainerApp Service Authentication/Authorization.
     * @return builder
     */
    inline def platform(args: Endofunction[com.pulumi.azurenative.app.inputs.AuthPlatformArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppsAuthConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AuthPlatformArgs.builder
      builder.platform(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.ContainerAppsSessionPoolArgs.Builder)
    /**
     * @param customContainerTemplate The custom container configuration if the containerType is CustomContainer.
     * @return builder
     */
    inline def customContainerTemplate(args: Endofunction[com.pulumi.azurenative.app.inputs.CustomContainerTemplateArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppsSessionPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.CustomContainerTemplateArgs.builder
      builder.customContainerTemplate(args(argsBuilder).build)

    /**
     * @param dynamicPoolConfiguration The pool configuration if the poolManagementType is dynamic.
     * @return builder
     */
    inline def dynamicPoolConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.DynamicPoolConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppsSessionPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DynamicPoolConfigurationArgs.builder
      builder.dynamicPoolConfiguration(args(argsBuilder).build)

    /**
     * @param identity Managed identities needed by a session pool to interact with other Azure services to not maintain any secrets or credentials in code.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.app.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppsSessionPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param managedIdentitySettings Optional settings for a Managed Identity that is assigned to the Session pool.
     * @return builder
     */
    inline def managedIdentitySettings(args: Endofunction[com.pulumi.azurenative.app.inputs.ManagedIdentitySettingArgs.Builder]*):
        com.pulumi.azurenative.app.ContainerAppsSessionPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ManagedIdentitySettingArgs.builder
      builder.managedIdentitySettings(args.map(_(argsBuilder).build)*)

    /**
     * @param scaleConfiguration The scale configuration of the session pool.
     * @return builder
     */
    inline def scaleConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.ScaleConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppsSessionPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ScaleConfigurationArgs.builder
      builder.scaleConfiguration(args(argsBuilder).build)

    /**
     * @param secrets The secrets of the session pool.
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.app.inputs.SessionPoolSecretArgs.Builder]*):
        com.pulumi.azurenative.app.ContainerAppsSessionPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.SessionPoolSecretArgs.builder
      builder.secrets(args.map(_(argsBuilder).build)*)

    /**
     * @param sessionNetworkConfiguration The network configuration of the sessions in the session pool.
     * @return builder
     */
    inline def sessionNetworkConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.SessionNetworkConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppsSessionPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.SessionNetworkConfigurationArgs.builder
      builder.sessionNetworkConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.ContainerAppsSourceControlArgs.Builder)
    /**
     * @param githubActionConfiguration Container App Revision Template with all possible settings and the
     * defaults if user did not provide them. The defaults are populated
     * as they were at the creation time
     * @return builder
     */
    inline def githubActionConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.GithubActionConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ContainerAppsSourceControlArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GithubActionConfigurationArgs.builder
      builder.githubActionConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.DaprComponentArgs.Builder)
    /**
     * @param metadata Component metadata
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprMetadataArgs.Builder]*):
        com.pulumi.azurenative.app.DaprComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.DaprMetadataArgs.builder
      builder.metadata(args.map(_(argsBuilder).build)*)

    /**
     * @param secrets Collection of secrets used by a Dapr component
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.app.inputs.SecretArgs.Builder]*):
        com.pulumi.azurenative.app.DaprComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.SecretArgs.builder
      builder.secrets(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceComponentBind List of container app services that are bound to the Dapr component
     * @return builder
     */
    inline def serviceComponentBind(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprComponentServiceBindingArgs.Builder]*):
        com.pulumi.azurenative.app.DaprComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.DaprComponentServiceBindingArgs.builder
      builder.serviceComponentBind(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.DaprComponentResiliencyPolicyArgs.Builder)
    /**
     * @param inboundPolicy The optional inbound component resiliency policy configuration
     * @return builder
     */
    inline def inboundPolicy(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.DaprComponentResiliencyPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyConfigurationArgs.builder
      builder.inboundPolicy(args(argsBuilder).build)

    /**
     * @param outboundPolicy The optional outbound component resiliency policy configuration
     * @return builder
     */
    inline def outboundPolicy(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.DaprComponentResiliencyPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyConfigurationArgs.builder
      builder.outboundPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.DaprSubscriptionArgs.Builder)
    /**
     * @param bulkSubscribe Bulk subscription options
     * @return builder
     */
    inline def bulkSubscribe(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprSubscriptionBulkSubscribeOptionsArgs.Builder]):
        com.pulumi.azurenative.app.DaprSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DaprSubscriptionBulkSubscribeOptionsArgs.builder
      builder.bulkSubscribe(args(argsBuilder).build)

    /**
     * @param routes Subscription routes
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprSubscriptionRoutesArgs.Builder]):
        com.pulumi.azurenative.app.DaprSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DaprSubscriptionRoutesArgs.builder
      builder.routes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.DotNetComponentArgs.Builder)
    /**
     * @param configurations List of .NET Components configuration properties
     * @return builder
     */
    inline def configurations(args: Endofunction[com.pulumi.azurenative.app.inputs.DotNetComponentConfigurationPropertyArgs.Builder]*):
        com.pulumi.azurenative.app.DotNetComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.DotNetComponentConfigurationPropertyArgs.builder
      builder.configurations(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceBinds List of .NET Components that are bound to the .NET component
     * @return builder
     */
    inline def serviceBinds(args: Endofunction[com.pulumi.azurenative.app.inputs.DotNetComponentServiceBindArgs.Builder]*):
        com.pulumi.azurenative.app.DotNetComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.DotNetComponentServiceBindArgs.builder
      builder.serviceBinds(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.HttpRouteConfigArgs.Builder)
    /**
     * @param properties Http Route Config properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.app.inputs.HttpRouteConfigPropertiesArgs.Builder]):
        com.pulumi.azurenative.app.HttpRouteConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.HttpRouteConfigPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.JobArgs.Builder)
    /**
     * @param configuration Container Apps Job configuration properties.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.app.inputs.JobConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.JobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.JobConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.app.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.app.JobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param identity Managed identities needed by a container app job to interact with other Azure services to not maintain any secrets or credentials in code.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.app.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.app.JobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param template Container Apps job definition.
     * @return builder
     */
    inline def template(args: Endofunction[com.pulumi.azurenative.app.inputs.JobTemplateArgs.Builder]):
        com.pulumi.azurenative.app.JobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.JobTemplateArgs.builder
      builder.template(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.MaintenanceConfigurationArgs.Builder)
    /**
     * @param scheduledEntries List of maintenance schedules for a managed environment.
     * @return builder
     */
    inline def scheduledEntries(args: Endofunction[com.pulumi.azurenative.app.inputs.ScheduledEntryArgs.Builder]*):
        com.pulumi.azurenative.app.MaintenanceConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ScheduledEntryArgs.builder
      builder.scheduledEntries(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.ManagedCertificateArgs.Builder)
    /**
     * @param properties Certificate resource specific properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.app.inputs.ManagedCertificatePropertiesArgs.Builder]):
        com.pulumi.azurenative.app.ManagedCertificateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ManagedCertificatePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.ManagedEnvironmentArgs.Builder)
    /**
     * @param appInsightsConfiguration Environment level Application Insights configuration
     * @return builder
     */
    inline def appInsightsConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.AppInsightsConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ManagedEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AppInsightsConfigurationArgs.builder
      builder.appInsightsConfiguration(args(argsBuilder).build)

    /**
     * @param appLogsConfiguration Cluster configuration which enables the log daemon to export app logs to configured destination
     * @return builder
     */
    inline def appLogsConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.AppLogsConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ManagedEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AppLogsConfigurationArgs.builder
      builder.appLogsConfiguration(args(argsBuilder).build)

    /**
     * @param customDomainConfiguration Custom domain configuration for the environment
     * @return builder
     */
    inline def customDomainConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.CustomDomainConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ManagedEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.CustomDomainConfigurationArgs.builder
      builder.customDomainConfiguration(args(argsBuilder).build)

    /**
     * @param diskEncryptionConfiguration Disk encryption configuration for the Managed Environment.
     * @return builder
     */
    inline def diskEncryptionConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.DiskEncryptionConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ManagedEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DiskEncryptionConfigurationArgs.builder
      builder.diskEncryptionConfiguration(args(argsBuilder).build)

    /**
     * @param identity Managed identities for the Managed Environment to interact with other Azure services without maintaining any secrets or credentials in code.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.app.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.app.ManagedEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param ingressConfiguration Ingress configuration for the Managed Environment.
     * @return builder
     */
    inline def ingressConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.IngressConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ManagedEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.IngressConfigurationArgs.builder
      builder.ingressConfiguration(args(argsBuilder).build)

    /**
     * @param openTelemetryConfiguration Environment Open Telemetry configuration
     * @return builder
     */
    inline def openTelemetryConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.OpenTelemetryConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ManagedEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.OpenTelemetryConfigurationArgs.builder
      builder.openTelemetryConfiguration(args(argsBuilder).build)

    /**
     * @param peerAuthentication Peer authentication settings for the Managed Environment
     * @return builder
     */
    inline def peerAuthentication(args: Endofunction[com.pulumi.azurenative.app.inputs.ManagedEnvironmentPeerAuthenticationArgs.Builder]):
        com.pulumi.azurenative.app.ManagedEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ManagedEnvironmentPeerAuthenticationArgs.builder
      builder.peerAuthentication(args(argsBuilder).build)

    /**
     * @param peerTrafficConfiguration Peer traffic settings for the Managed Environment
     * @return builder
     */
    inline def peerTrafficConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.ManagedEnvironmentPeerTrafficConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ManagedEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ManagedEnvironmentPeerTrafficConfigurationArgs.builder
      builder.peerTrafficConfiguration(args(argsBuilder).build)

    /**
     * @param vnetConfiguration Vnet configuration for the environment
     * @return builder
     */
    inline def vnetConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.VnetConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.ManagedEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.VnetConfigurationArgs.builder
      builder.vnetConfiguration(args(argsBuilder).build)

    /**
     * @param workloadProfiles Workload profiles configured for the Managed Environment.
     * @return builder
     */
    inline def workloadProfiles(args: Endofunction[com.pulumi.azurenative.app.inputs.WorkloadProfileArgs.Builder]*):
        com.pulumi.azurenative.app.ManagedEnvironmentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.WorkloadProfileArgs.builder
      builder.workloadProfiles(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.ManagedEnvironmentPrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.app.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.app.ManagedEnvironmentPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.ManagedEnvironmentsStorageArgs.Builder)
    /**
     * @param properties Storage properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.app.inputs.ManagedEnvironmentStoragePropertiesArgs.Builder]):
        com.pulumi.azurenative.app.ManagedEnvironmentsStorageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ManagedEnvironmentStoragePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.AgentPropertiesArgs.Builder)
    /**
     * @param actionConfiguration Configuration for action
     * @return builder
     */
    inline def actionConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.ActionConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AgentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ActionConfigurationArgs.builder
      builder.actionConfiguration(args(argsBuilder).build)

    /**
     * @param agentIdentity Agent identity configuration for accessing resources
     * @return builder
     */
    inline def agentIdentity(args: Endofunction[com.pulumi.azurenative.app.inputs.AgentIdentityArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AgentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AgentIdentityArgs.builder
      builder.agentIdentity(args(argsBuilder).build)

    /**
     * @param defaultModel Default AI model configuration for the agent
     * @return builder
     */
    inline def defaultModel(args: Endofunction[com.pulumi.azurenative.app.inputs.DefaultModelArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AgentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DefaultModelArgs.builder
      builder.defaultModel(args(argsBuilder).build)

    /**
     * @param incidentManagementConfiguration Incident management configurations
     * @return builder
     */
    inline def incidentManagementConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.IncidentManagementConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AgentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.IncidentManagementConfigurationArgs.builder
      builder.incidentManagementConfiguration(args(argsBuilder).build)

    /**
     * @param knowledgeGraphConfiguration Knowledge graph configuration for agent
     * @return builder
     */
    inline def knowledgeGraphConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.KnowledgeGraphConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AgentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.KnowledgeGraphConfigurationArgs.builder
      builder.knowledgeGraphConfiguration(args(argsBuilder).build)

    /**
     * @param logConfiguration Log configurations
     * @return builder
     */
    inline def logConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.LogConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AgentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.LogConfigurationArgs.builder
      builder.logConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.AgentSpacePoliciesArgs.Builder)
    /**
     * @param genevaActionsConfiguration Configuration for Geneva Actions policy
     * @return builder
     */
    inline def genevaActionsConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.GenevaActionsPolicyArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AgentSpacePoliciesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GenevaActionsPolicyArgs.builder
      builder.genevaActionsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.AgentSpacePropertiesArgs.Builder)
    /**
     * @param policies Policy configurations for the Agent Space
     * @return builder
     */
    inline def policies(args: Endofunction[com.pulumi.azurenative.app.inputs.AgentSpacePoliciesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AgentSpacePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AgentSpacePoliciesArgs.builder
      builder.policies(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.AppLogsConfigurationArgs.Builder)
    /**
     * @param logAnalyticsConfiguration Log Analytics configuration, must only be provided when destination is configured as &#39;log-analytics&#39;
     * @return builder
     */
    inline def logAnalyticsConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.LogAnalyticsConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AppLogsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.LogAnalyticsConfigurationArgs.builder
      builder.logAnalyticsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.AppleArgs.Builder)
    /**
     * @param login The configuration settings of the login flow.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.app.inputs.LoginScopesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AppleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.LoginScopesArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param registration The configuration settings of the Apple registration.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.app.inputs.AppleRegistrationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AppleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AppleRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.AzureActiveDirectoryArgs.Builder)
    /**
     * @param login The configuration settings of the Azure Active Directory login flow.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.app.inputs.AzureActiveDirectoryLoginArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AzureActiveDirectoryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AzureActiveDirectoryLoginArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param registration The configuration settings of the Azure Active Directory app registration.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.app.inputs.AzureActiveDirectoryRegistrationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AzureActiveDirectoryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AzureActiveDirectoryRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

    /**
     * @param validation The configuration settings of the Azure Active Directory token validation flow.
     * @return builder
     */
    inline def validation(args: Endofunction[com.pulumi.azurenative.app.inputs.AzureActiveDirectoryValidationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AzureActiveDirectoryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AzureActiveDirectoryValidationArgs.builder
      builder.validation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.AzureActiveDirectoryValidationArgs.Builder)
    /**
     * @param defaultAuthorizationPolicy The configuration settings of the default authorization policy.
     * @return builder
     */
    inline def defaultAuthorizationPolicy(args: Endofunction[com.pulumi.azurenative.app.inputs.DefaultAuthorizationPolicyArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AzureActiveDirectoryValidationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DefaultAuthorizationPolicyArgs.builder
      builder.defaultAuthorizationPolicy(args(argsBuilder).build)

    /**
     * @param jwtClaimChecks The configuration settings of the checks that should be made while validating the JWT Claims.
     * @return builder
     */
    inline def jwtClaimChecks(args: Endofunction[com.pulumi.azurenative.app.inputs.JwtClaimChecksArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AzureActiveDirectoryValidationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.JwtClaimChecksArgs.builder
      builder.jwtClaimChecks(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.AzureFilePropertiesArgs.Builder)
    /**
     * @param accountKeyVaultProperties Storage account key stored as an Azure Key Vault secret.
     * @return builder
     */
    inline def accountKeyVaultProperties(args: Endofunction[com.pulumi.azurenative.app.inputs.SecretKeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AzureFilePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.SecretKeyVaultPropertiesArgs.builder
      builder.accountKeyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.AzureStaticWebAppsArgs.Builder)
    /**
     * @param registration The configuration settings of the Azure Static Web Apps registration.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.app.inputs.AzureStaticWebAppsRegistrationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.AzureStaticWebAppsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AzureStaticWebAppsRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.BuildConfigurationArgs.Builder)
    /**
     * @param environmentVariables List of environment variables to be passed to the build, secrets should not be used in environment variable.
     * @return builder
     */
    inline def environmentVariables(args: Endofunction[com.pulumi.azurenative.app.inputs.EnvironmentVariableArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.BuildConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.EnvironmentVariableArgs.builder
      builder.environmentVariables(args.map(_(argsBuilder).build)*)

    /**
     * @param preBuildSteps List of steps to perform before the build.
     * @return builder
     */
    inline def preBuildSteps(args: Endofunction[com.pulumi.azurenative.app.inputs.PreBuildStepArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.BuildConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.PreBuildStepArgs.builder
      builder.preBuildSteps(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.CertificatePropertiesArgs.Builder)
    /**
     * @param certificateKeyVaultProperties Properties for a certificate stored in a Key Vault.
     * @return builder
     */
    inline def certificateKeyVaultProperties(args: Endofunction[com.pulumi.azurenative.app.inputs.CertificateKeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.CertificatePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.CertificateKeyVaultPropertiesArgs.builder
      builder.certificateKeyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.ConfigurationArgs.Builder)
    /**
     * @param dapr Dapr configuration for the Container App.
     * @return builder
     */
    inline def dapr(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DaprArgs.builder
      builder.dapr(args(argsBuilder).build)

    /**
     * @param identitySettings Optional settings for Managed Identities that are assigned to the Container App. If a Managed Identity is not specified here, default settings will be used.
     * @return builder
     */
    inline def identitySettings(args: Endofunction[com.pulumi.azurenative.app.inputs.IdentitySettingsArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.ConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.IdentitySettingsArgs.builder
      builder.identitySettings(args.map(_(argsBuilder).build)*)

    /**
     * @param ingress Ingress configurations.
     * @return builder
     */
    inline def ingress(args: Endofunction[com.pulumi.azurenative.app.inputs.IngressArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.IngressArgs.builder
      builder.ingress(args(argsBuilder).build)

    /**
     * @param registries Collection of private container registry credentials for containers used by the Container app
     * @return builder
     */
    inline def registries(args: Endofunction[com.pulumi.azurenative.app.inputs.RegistryCredentialsArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.ConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.RegistryCredentialsArgs.builder
      builder.registries(args.map(_(argsBuilder).build)*)

    /**
     * @param runtime App runtime configuration for the Container App.
     * @return builder
     */
    inline def runtime(args: Endofunction[com.pulumi.azurenative.app.inputs.RuntimeArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.RuntimeArgs.builder
      builder.runtime(args(argsBuilder).build)

    /**
     * @param secrets Collection of secrets used by a Container app
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.app.inputs.SecretArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.ConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.SecretArgs.builder
      builder.secrets(args.map(_(argsBuilder).build)*)

    /**
     * @param service Container App to be a dev Container App Service
     * @return builder
     */
    inline def service(args: Endofunction[com.pulumi.azurenative.app.inputs.ServiceArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ServiceArgs.builder
      builder.service(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.ConnectedEnvironmentStoragePropertiesArgs.Builder)
    /**
     * @param azureFile Azure file properties
     * @return builder
     */
    inline def azureFile(args: Endofunction[com.pulumi.azurenative.app.inputs.AzureFilePropertiesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ConnectedEnvironmentStoragePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AzureFilePropertiesArgs.builder
      builder.azureFile(args(argsBuilder).build)

    /**
     * @param smb SMB storage properties
     * @return builder
     */
    inline def smb(args: Endofunction[com.pulumi.azurenative.app.inputs.SmbStorageArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ConnectedEnvironmentStoragePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.SmbStorageArgs.builder
      builder.smb(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.ContainerAppProbeArgs.Builder)
    /**
     * @param httpGet HTTPGet specifies the http request to perform.
     * @return builder
     */
    inline def httpGet(args: Endofunction[com.pulumi.azurenative.app.inputs.ContainerAppProbeHttpGetArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ContainerAppProbeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ContainerAppProbeHttpGetArgs.builder
      builder.httpGet(args(argsBuilder).build)

    /**
     * @param tcpSocket TCPSocket specifies an action involving a TCP port. TCP hooks not yet supported.
     * @return builder
     */
    inline def tcpSocket(args: Endofunction[com.pulumi.azurenative.app.inputs.ContainerAppProbeTcpSocketArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ContainerAppProbeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ContainerAppProbeTcpSocketArgs.builder
      builder.tcpSocket(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.ContainerAppProbeHttpGetArgs.Builder)
    /**
     * @param httpHeaders Custom headers to set in the request. HTTP allows repeated headers.
     * @return builder
     */
    inline def httpHeaders(args: Endofunction[com.pulumi.azurenative.app.inputs.ContainerAppProbeHttpHeadersArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.ContainerAppProbeHttpGetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ContainerAppProbeHttpHeadersArgs.builder
      builder.httpHeaders(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.ContainerArgs.Builder)
    /**
     * @param env Container environment variables.
     * @return builder
     */
    inline def env(args: Endofunction[com.pulumi.azurenative.app.inputs.EnvironmentVarArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.ContainerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.EnvironmentVarArgs.builder
      builder.env(args.map(_(argsBuilder).build)*)

    /**
     * @param probes List of probes for the container.
     * @return builder
     */
    inline def probes(args: Endofunction[com.pulumi.azurenative.app.inputs.ContainerAppProbeArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.ContainerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ContainerAppProbeArgs.builder
      builder.probes(args.map(_(argsBuilder).build)*)

    /**
     * @param resources Container resource requirements.
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.app.inputs.ContainerResourcesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ContainerResourcesArgs.builder
      builder.resources(args(argsBuilder).build)

    /**
     * @param volumeMounts Container volume mounts.
     * @return builder
     */
    inline def volumeMounts(args: Endofunction[com.pulumi.azurenative.app.inputs.VolumeMountArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.ContainerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.VolumeMountArgs.builder
      builder.volumeMounts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.CustomContainerTemplateArgs.Builder)
    /**
     * @param containers List of container definitions for the sessions of the session pool.
     * @return builder
     */
    inline def containers(args: Endofunction[com.pulumi.azurenative.app.inputs.SessionContainerArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.CustomContainerTemplateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.SessionContainerArgs.builder
      builder.containers(args.map(_(argsBuilder).build)*)

    /**
     * @param ingress Session pool ingress configuration.
     * @return builder
     */
    inline def ingress(args: Endofunction[com.pulumi.azurenative.app.inputs.SessionIngressArgs.Builder]):
        com.pulumi.azurenative.app.inputs.CustomContainerTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.SessionIngressArgs.builder
      builder.ingress(args(argsBuilder).build)

    /**
     * @param registryCredentials Private container registry credentials for containers used by the sessions of the session pool.
     * @return builder
     */
    inline def registryCredentials(args: Endofunction[com.pulumi.azurenative.app.inputs.SessionRegistryCredentialsArgs.Builder]):
        com.pulumi.azurenative.app.inputs.CustomContainerTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.SessionRegistryCredentialsArgs.builder
      builder.registryCredentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.CustomDomainConfigurationArgs.Builder)
    /**
     * @param certificateKeyVaultProperties Certificate stored in Azure Key Vault.
     * @return builder
     */
    inline def certificateKeyVaultProperties(args: Endofunction[com.pulumi.azurenative.app.inputs.CertificateKeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.CustomDomainConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.CertificateKeyVaultPropertiesArgs.builder
      builder.certificateKeyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.CustomOpenIdConnectProviderArgs.Builder)
    /**
     * @param login The configuration settings of the login flow of the custom Open ID Connect provider.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.app.inputs.OpenIdConnectLoginArgs.Builder]):
        com.pulumi.azurenative.app.inputs.CustomOpenIdConnectProviderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.OpenIdConnectLoginArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param registration The configuration settings of the app registration for the custom Open ID Connect provider.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.app.inputs.OpenIdConnectRegistrationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.CustomOpenIdConnectProviderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.OpenIdConnectRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.CustomScaleRuleArgs.Builder)
    /**
     * @param auth Authentication secrets for the custom scale rule.
     * @return builder
     */
    inline def auth(args: Endofunction[com.pulumi.azurenative.app.inputs.ScaleRuleAuthArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.CustomScaleRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ScaleRuleAuthArgs.builder
      builder.auth(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.DaprArgs.Builder)
    /**
     * @param appHealth Dapr application health check configuration
     * @return builder
     */
    inline def appHealth(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprAppHealthArgs.Builder]):
        com.pulumi.azurenative.app.inputs.DaprArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DaprAppHealthArgs.builder
      builder.appHealth(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyConfigurationArgs.Builder)
    /**
     * @param circuitBreakerPolicy The optional circuit breaker policy configuration
     * @return builder
     */
    inline def circuitBreakerPolicy(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyCircuitBreakerPolicyConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyCircuitBreakerPolicyConfigurationArgs.builder
      builder.circuitBreakerPolicy(args(argsBuilder).build)

    /**
     * @param httpRetryPolicy The optional HTTP retry policy configuration
     * @return builder
     */
    inline def httpRetryPolicy(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyHttpRetryPolicyConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyHttpRetryPolicyConfigurationArgs.builder
      builder.httpRetryPolicy(args(argsBuilder).build)

    /**
     * @param timeoutPolicy The optional timeout policy configuration
     * @return builder
     */
    inline def timeoutPolicy(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyTimeoutPolicyConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyTimeoutPolicyConfigurationArgs.builder
      builder.timeoutPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyHttpRetryPolicyConfigurationArgs.Builder)
    /**
     * @param retryBackOff The optional retry backoff configuration
     * @return builder
     */
    inline def retryBackOff(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyHttpRetryBackOffConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyHttpRetryPolicyConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DaprComponentResiliencyPolicyHttpRetryBackOffConfigurationArgs.builder
      builder.retryBackOff(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.DaprComponentServiceBindingArgs.Builder)
    /**
     * @param metadata Service bind metadata
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprServiceBindMetadataArgs.Builder]):
        com.pulumi.azurenative.app.inputs.DaprComponentServiceBindingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DaprServiceBindMetadataArgs.builder
      builder.metadata(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.DaprSubscriptionRoutesArgs.Builder)
    /**
     * @param rules The list of Dapr PubSub Event Subscription Route Rules.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.app.inputs.DaprSubscriptionRouteRuleArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.DaprSubscriptionRoutesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.DaprSubscriptionRouteRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.DefaultAuthorizationPolicyArgs.Builder)
    /**
     * @param allowedPrincipals The configuration settings of the Azure Active Directory allowed principals.
     * @return builder
     */
    inline def allowedPrincipals(args: Endofunction[com.pulumi.azurenative.app.inputs.AllowedPrincipalsArgs.Builder]):
        com.pulumi.azurenative.app.inputs.DefaultAuthorizationPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AllowedPrincipalsArgs.builder
      builder.allowedPrincipals(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.DestinationsConfigurationArgs.Builder)
    /**
     * @param dataDogConfiguration Open telemetry datadog destination configuration
     * @return builder
     */
    inline def dataDogConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.DataDogConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.DestinationsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DataDogConfigurationArgs.builder
      builder.dataDogConfiguration(args(argsBuilder).build)

    /**
     * @param otlpConfigurations Open telemetry otlp configurations
     * @return builder
     */
    inline def otlpConfigurations(args: Endofunction[com.pulumi.azurenative.app.inputs.OtlpConfigurationArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.DestinationsConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.OtlpConfigurationArgs.builder
      builder.otlpConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.DiskEncryptionConfigurationArgs.Builder)
    /**
     * @param keyVaultConfiguration The Key Vault that contains your key to use for disk encryption. The Key Vault must be in the same region as the Managed Environment.
     * @return builder
     */
    inline def keyVaultConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.DiskEncryptionConfigurationKeyVaultConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.DiskEncryptionConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DiskEncryptionConfigurationKeyVaultConfigurationArgs.builder
      builder.keyVaultConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.DiskEncryptionConfigurationKeyVaultConfigurationArgs.Builder)
    /**
     * @param auth Configuration properties for the authentication to the Key Vault
     * @return builder
     */
    inline def auth(args: Endofunction[com.pulumi.azurenative.app.inputs.DiskEncryptionConfigurationAuthArgs.Builder]):
        com.pulumi.azurenative.app.inputs.DiskEncryptionConfigurationKeyVaultConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DiskEncryptionConfigurationAuthArgs.builder
      builder.auth(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.DynamicPoolConfigurationArgs.Builder)
    /**
     * @param lifecycleConfiguration The lifecycle configuration of a session in the dynamic session pool
     * @return builder
     */
    inline def lifecycleConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.LifecycleConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.DynamicPoolConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.LifecycleConfigurationArgs.builder
      builder.lifecycleConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.FacebookArgs.Builder)
    /**
     * @param login The configuration settings of the login flow.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.app.inputs.LoginScopesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.FacebookArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.LoginScopesArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param registration The configuration settings of the app registration for the Facebook provider.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.app.inputs.AppRegistrationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.FacebookArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AppRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.GenevaActionConfigArgs.Builder)
    /**
     * @param actionParameters Parameters for the Geneva action
     * @return builder
     */
    inline def actionParameters(args: Endofunction[com.pulumi.azurenative.app.inputs.GenevaActionParameterArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.GenevaActionConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.GenevaActionParameterArgs.builder
      builder.actionParameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.GenevaActionsPolicyArgs.Builder)
    /**
     * @param allowedActions Collection of allowed Geneva actions
     * @return builder
     */
    inline def allowedActions(args: Endofunction[com.pulumi.azurenative.app.inputs.GenevaActionConfigArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.GenevaActionsPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.GenevaActionConfigArgs.builder
      builder.allowedActions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.GitHubArgs.Builder)
    /**
     * @param login The configuration settings of the login flow.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.app.inputs.LoginScopesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.GitHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.LoginScopesArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param registration The configuration settings of the app registration for the GitHub provider.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.app.inputs.ClientRegistrationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.GitHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ClientRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.GithubActionConfigurationArgs.Builder)
    /**
     * @param azureCredentials AzureCredentials configurations.
     * @return builder
     */
    inline def azureCredentials(args: Endofunction[com.pulumi.azurenative.app.inputs.AzureCredentialsArgs.Builder]):
        com.pulumi.azurenative.app.inputs.GithubActionConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AzureCredentialsArgs.builder
      builder.azureCredentials(args(argsBuilder).build)

    /**
     * @param buildEnvironmentVariables List of environment variables to be passed to the build.
     * @return builder
     */
    inline def buildEnvironmentVariables(args: Endofunction[com.pulumi.azurenative.app.inputs.EnvironmentVariableArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.GithubActionConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.EnvironmentVariableArgs.builder
      builder.buildEnvironmentVariables(args.map(_(argsBuilder).build)*)

    /**
     * @param registryInfo Registry configurations.
     * @return builder
     */
    inline def registryInfo(args: Endofunction[com.pulumi.azurenative.app.inputs.RegistryInfoArgs.Builder]):
        com.pulumi.azurenative.app.inputs.GithubActionConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.RegistryInfoArgs.builder
      builder.registryInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.GoogleArgs.Builder)
    /**
     * @param login The configuration settings of the login flow.
     * @return builder
     */
    inline def login(args: Endofunction[com.pulumi.azurenative.app.inputs.LoginScopesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.GoogleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.LoginScopesArgs.builder
      builder.login(args(argsBuilder).build)

    /**
     * @param registration The configuration settings of the app registration for the Google provider.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.app.inputs.ClientRegistrationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.GoogleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ClientRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

    /**
     * @param validation The configuration settings of the Azure Active Directory token validation flow.
     * @return builder
     */
    inline def validation(args: Endofunction[com.pulumi.azurenative.app.inputs.AllowedAudiencesValidationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.GoogleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AllowedAudiencesValidationArgs.builder
      builder.validation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.HttpRetryPolicyArgs.Builder)
    /**
     * @param headers Headers that must be present for a request to be retried
     * @return builder
     */
    inline def headers(args: Endofunction[com.pulumi.azurenative.app.inputs.HeaderMatchArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.HttpRetryPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.HeaderMatchArgs.builder
      builder.headers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.HttpRouteArgs.Builder)
    /**
     * @param action Once route is matched, what is the desired action
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.app.inputs.HttpRouteActionArgs.Builder]):
        com.pulumi.azurenative.app.inputs.HttpRouteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.HttpRouteActionArgs.builder
      builder.action(args(argsBuilder).build)

    /**
     * @param match Conditions route will match on
     * @return builder
     */
    inline def `match`(args: Endofunction[com.pulumi.azurenative.app.inputs.HttpRouteMatchArgs.Builder]):
        com.pulumi.azurenative.app.inputs.HttpRouteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.HttpRouteMatchArgs.builder
      builder.`match`(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.HttpRouteConfigPropertiesArgs.Builder)
    /**
     * @param customDomains Custom domain bindings for http Routes&#39; hostnames.
     * @return builder
     */
    inline def customDomains(args: Endofunction[com.pulumi.azurenative.app.inputs.CustomDomainArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.HttpRouteConfigPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.CustomDomainArgs.builder
      builder.customDomains(args.map(_(argsBuilder).build)*)

    /**
     * @param rules Routing Rules for http route resource.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.app.inputs.HttpRouteRuleArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.HttpRouteConfigPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.HttpRouteRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.HttpRouteRuleArgs.Builder)
    /**
     * @param routes Routing configuration that will allow matches on specific paths/headers.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.app.inputs.HttpRouteArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.HttpRouteRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.HttpRouteArgs.builder
      builder.routes(args.map(_(argsBuilder).build)*)

    /**
     * @param targets Targets- container apps, revisions, labels
     * @return builder
     */
    inline def targets(args: Endofunction[com.pulumi.azurenative.app.inputs.HttpRouteTargetArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.HttpRouteRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.HttpRouteTargetArgs.builder
      builder.targets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.HttpScaleRuleArgs.Builder)
    /**
     * @param auth Authentication secrets for the custom scale rule.
     * @return builder
     */
    inline def auth(args: Endofunction[com.pulumi.azurenative.app.inputs.ScaleRuleAuthArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.HttpScaleRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ScaleRuleAuthArgs.builder
      builder.auth(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.HttpSettingsArgs.Builder)
    /**
     * @param forwardProxy The configuration settings of a forward proxy used to make the requests.
     * @return builder
     */
    inline def forwardProxy(args: Endofunction[com.pulumi.azurenative.app.inputs.ForwardProxyArgs.Builder]):
        com.pulumi.azurenative.app.inputs.HttpSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ForwardProxyArgs.builder
      builder.forwardProxy(args(argsBuilder).build)

    /**
     * @param routes The configuration settings of the paths HTTP requests.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.app.inputs.HttpSettingsRoutesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.HttpSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.HttpSettingsRoutesArgs.builder
      builder.routes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.IdentityProvidersArgs.Builder)
    /**
     * @param apple The configuration settings of the Apple provider.
     * @return builder
     */
    inline def apple(args: Endofunction[com.pulumi.azurenative.app.inputs.AppleArgs.Builder]):
        com.pulumi.azurenative.app.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AppleArgs.builder
      builder.apple(args(argsBuilder).build)

    /**
     * @param azureActiveDirectory The configuration settings of the Azure Active directory provider.
     * @return builder
     */
    inline def azureActiveDirectory(args: Endofunction[com.pulumi.azurenative.app.inputs.AzureActiveDirectoryArgs.Builder]):
        com.pulumi.azurenative.app.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AzureActiveDirectoryArgs.builder
      builder.azureActiveDirectory(args(argsBuilder).build)

    /**
     * @param azureStaticWebApps The configuration settings of the Azure Static Web Apps provider.
     * @return builder
     */
    inline def azureStaticWebApps(args: Endofunction[com.pulumi.azurenative.app.inputs.AzureStaticWebAppsArgs.Builder]):
        com.pulumi.azurenative.app.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AzureStaticWebAppsArgs.builder
      builder.azureStaticWebApps(args(argsBuilder).build)

    /**
     * @param customOpenIdConnectProviders The map of the name of the alias of each custom Open ID Connect provider to the
     * configuration settings of the custom Open ID Connect provider.
     * @return builder
     */
    inline def customOpenIdConnectProviders(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.app.inputs.CustomOpenIdConnectProviderArgs.Builder, com.pulumi.azurenative.app.inputs.CustomOpenIdConnectProviderArgs]]):
        com.pulumi.azurenative.app.inputs.IdentityProvidersArgs.Builder =
      builder.customOpenIdConnectProviders(entries(MapEntries.empty(args => args(com.pulumi.azurenative.app.inputs.CustomOpenIdConnectProviderArgs.builder).build)).asJava)

    /**
     * @param facebook The configuration settings of the Facebook provider.
     * @return builder
     */
    inline def facebook(args: Endofunction[com.pulumi.azurenative.app.inputs.FacebookArgs.Builder]):
        com.pulumi.azurenative.app.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.FacebookArgs.builder
      builder.facebook(args(argsBuilder).build)

    /**
     * @param gitHub The configuration settings of the GitHub provider.
     * @return builder
     */
    inline def gitHub(args: Endofunction[com.pulumi.azurenative.app.inputs.GitHubArgs.Builder]):
        com.pulumi.azurenative.app.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GitHubArgs.builder
      builder.gitHub(args(argsBuilder).build)

    /**
     * @param google The configuration settings of the Google provider.
     * @return builder
     */
    inline def google(args: Endofunction[com.pulumi.azurenative.app.inputs.GoogleArgs.Builder]):
        com.pulumi.azurenative.app.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GoogleArgs.builder
      builder.google(args(argsBuilder).build)

    /**
     * @param twitter The configuration settings of the Twitter provider.
     * @return builder
     */
    inline def twitter(args: Endofunction[com.pulumi.azurenative.app.inputs.TwitterArgs.Builder]):
        com.pulumi.azurenative.app.inputs.IdentityProvidersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.TwitterArgs.builder
      builder.twitter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.IngressArgs.Builder)
    /**
     * @param additionalPortMappings Settings to expose additional ports on container app
     * @return builder
     */
    inline def additionalPortMappings(args: Endofunction[com.pulumi.azurenative.app.inputs.IngressPortMappingArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.IngressArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.IngressPortMappingArgs.builder
      builder.additionalPortMappings(args.map(_(argsBuilder).build)*)

    /**
     * @param corsPolicy CORS policy for container app
     * @return builder
     */
    inline def corsPolicy(args: Endofunction[com.pulumi.azurenative.app.inputs.CorsPolicyArgs.Builder]):
        com.pulumi.azurenative.app.inputs.IngressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.CorsPolicyArgs.builder
      builder.corsPolicy(args(argsBuilder).build)

    /**
     * @param customDomains custom domain bindings for Container Apps&#39; hostnames.
     * @return builder
     */
    inline def customDomains(args: Endofunction[com.pulumi.azurenative.app.inputs.CustomDomainArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.IngressArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.CustomDomainArgs.builder
      builder.customDomains(args.map(_(argsBuilder).build)*)

    /**
     * @param ipSecurityRestrictions Rules to restrict incoming IP address.
     * @return builder
     */
    inline def ipSecurityRestrictions(args: Endofunction[com.pulumi.azurenative.app.inputs.IpSecurityRestrictionRuleArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.IngressArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.IpSecurityRestrictionRuleArgs.builder
      builder.ipSecurityRestrictions(args.map(_(argsBuilder).build)*)

    /**
     * @param stickySessions Sticky Sessions for Single Revision Mode
     * @return builder
     */
    inline def stickySessions(args: Endofunction[com.pulumi.azurenative.app.inputs.IngressStickySessionsArgs.Builder]):
        com.pulumi.azurenative.app.inputs.IngressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.IngressStickySessionsArgs.builder
      builder.stickySessions(args(argsBuilder).build)

    /**
     * @param traffic Traffic weights for app&#39;s revisions
     * @return builder
     */
    inline def traffic(args: Endofunction[com.pulumi.azurenative.app.inputs.TrafficWeightArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.IngressArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.TrafficWeightArgs.builder
      builder.traffic(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.IngressConfigurationArgs.Builder)
    /**
     * @param scale Scaling configuration for the ingress component. Required.
     * @return builder
     */
    inline def scale(args: Endofunction[com.pulumi.azurenative.app.inputs.IngressConfigurationScaleArgs.Builder]):
        com.pulumi.azurenative.app.inputs.IngressConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.IngressConfigurationScaleArgs.builder
      builder.scale(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.InitContainerArgs.Builder)
    /**
     * @param env Container environment variables.
     * @return builder
     */
    inline def env(args: Endofunction[com.pulumi.azurenative.app.inputs.EnvironmentVarArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.InitContainerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.EnvironmentVarArgs.builder
      builder.env(args.map(_(argsBuilder).build)*)

    /**
     * @param resources Container resource requirements.
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.app.inputs.ContainerResourcesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.InitContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ContainerResourcesArgs.builder
      builder.resources(args(argsBuilder).build)

    /**
     * @param volumeMounts Container volume mounts.
     * @return builder
     */
    inline def volumeMounts(args: Endofunction[com.pulumi.azurenative.app.inputs.VolumeMountArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.InitContainerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.VolumeMountArgs.builder
      builder.volumeMounts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.JobConfigurationArgs.Builder)
    /**
     * @param eventTriggerConfig Trigger configuration of an event driven job.
     * @return builder
     */
    inline def eventTriggerConfig(args: Endofunction[com.pulumi.azurenative.app.inputs.JobConfigurationEventTriggerConfigArgs.Builder]):
        com.pulumi.azurenative.app.inputs.JobConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.JobConfigurationEventTriggerConfigArgs.builder
      builder.eventTriggerConfig(args(argsBuilder).build)

    /**
     * @param identitySettings Optional settings for Managed Identities that are assigned to the Container App Job. If a Managed Identity is not specified here, default settings will be used.
     * @return builder
     */
    inline def identitySettings(args: Endofunction[com.pulumi.azurenative.app.inputs.IdentitySettingsArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.JobConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.IdentitySettingsArgs.builder
      builder.identitySettings(args.map(_(argsBuilder).build)*)

    /**
     * @param manualTriggerConfig Manual trigger configuration for a single execution job. Properties replicaCompletionCount and parallelism would be set to 1 by default
     * @return builder
     */
    inline def manualTriggerConfig(args: Endofunction[com.pulumi.azurenative.app.inputs.JobConfigurationManualTriggerConfigArgs.Builder]):
        com.pulumi.azurenative.app.inputs.JobConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.JobConfigurationManualTriggerConfigArgs.builder
      builder.manualTriggerConfig(args(argsBuilder).build)

    /**
     * @param registries Collection of private container registry credentials used by a Container apps job
     * @return builder
     */
    inline def registries(args: Endofunction[com.pulumi.azurenative.app.inputs.RegistryCredentialsArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.JobConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.RegistryCredentialsArgs.builder
      builder.registries(args.map(_(argsBuilder).build)*)

    /**
     * @param scheduleTriggerConfig Cron formatted repeating trigger schedule (&#34;* * * * *&#34;) for cronjobs. Properties completions and parallelism would be set to 1 by default
     * @return builder
     */
    inline def scheduleTriggerConfig(args: Endofunction[com.pulumi.azurenative.app.inputs.JobConfigurationScheduleTriggerConfigArgs.Builder]):
        com.pulumi.azurenative.app.inputs.JobConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.JobConfigurationScheduleTriggerConfigArgs.builder
      builder.scheduleTriggerConfig(args(argsBuilder).build)

    /**
     * @param secrets Collection of secrets used by a Container Apps Job
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.app.inputs.SecretArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.JobConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.SecretArgs.builder
      builder.secrets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.JobConfigurationEventTriggerConfigArgs.Builder)
    /**
     * @param scale Scaling configurations for event driven jobs.
     * @return builder
     */
    inline def scale(args: Endofunction[com.pulumi.azurenative.app.inputs.JobScaleArgs.Builder]):
        com.pulumi.azurenative.app.inputs.JobConfigurationEventTriggerConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.JobScaleArgs.builder
      builder.scale(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.JobScaleArgs.Builder)
    /**
     * @param rules Scaling rules.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.app.inputs.JobScaleRuleArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.JobScaleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.JobScaleRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.JobScaleRuleArgs.Builder)
    /**
     * @param auth Authentication secrets for the scale rule.
     * @return builder
     */
    inline def auth(args: Endofunction[com.pulumi.azurenative.app.inputs.ScaleRuleAuthArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.JobScaleRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ScaleRuleAuthArgs.builder
      builder.auth(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.JobTemplateArgs.Builder)
    /**
     * @param containers List of container definitions for the Container App.
     * @return builder
     */
    inline def containers(args: Endofunction[com.pulumi.azurenative.app.inputs.ContainerArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.JobTemplateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ContainerArgs.builder
      builder.containers(args.map(_(argsBuilder).build)*)

    /**
     * @param initContainers List of specialized containers that run before app containers.
     * @return builder
     */
    inline def initContainers(args: Endofunction[com.pulumi.azurenative.app.inputs.InitContainerArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.JobTemplateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.InitContainerArgs.builder
      builder.initContainers(args.map(_(argsBuilder).build)*)

    /**
     * @param volumes List of volume definitions for the Container App.
     * @return builder
     */
    inline def volumes(args: Endofunction[com.pulumi.azurenative.app.inputs.VolumeArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.JobTemplateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.VolumeArgs.builder
      builder.volumes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.LogConfigurationArgs.Builder)
    /**
     * @param applicationInsightsConfiguration Application Insights Configuration
     * @return builder
     */
    inline def applicationInsightsConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.ApplicationInsightsConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.LogConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ApplicationInsightsConfigurationArgs.builder
      builder.applicationInsightsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.LoginArgs.Builder)
    /**
     * @param cookieExpiration The configuration settings of the session cookie&#39;s expiration.
     * @return builder
     */
    inline def cookieExpiration(args: Endofunction[com.pulumi.azurenative.app.inputs.CookieExpirationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.LoginArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.CookieExpirationArgs.builder
      builder.cookieExpiration(args(argsBuilder).build)

    /**
     * @param nonce The configuration settings of the nonce used in the login flow.
     * @return builder
     */
    inline def nonce(args: Endofunction[com.pulumi.azurenative.app.inputs.NonceArgs.Builder]):
        com.pulumi.azurenative.app.inputs.LoginArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.NonceArgs.builder
      builder.nonce(args(argsBuilder).build)

    /**
     * @param routes The routes that specify the endpoints used for login and logout requests.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.app.inputs.LoginRoutesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.LoginArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.LoginRoutesArgs.builder
      builder.routes(args(argsBuilder).build)

    /**
     * @param tokenStore The configuration settings of the token store.
     * @return builder
     */
    inline def tokenStore(args: Endofunction[com.pulumi.azurenative.app.inputs.TokenStoreArgs.Builder]):
        com.pulumi.azurenative.app.inputs.LoginArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.TokenStoreArgs.builder
      builder.tokenStore(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.ManagedEnvironmentPeerAuthenticationArgs.Builder)
    /**
     * @param mtls Mutual TLS authentication settings for the Managed Environment
     * @return builder
     */
    inline def mtls(args: Endofunction[com.pulumi.azurenative.app.inputs.MtlsArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ManagedEnvironmentPeerAuthenticationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.MtlsArgs.builder
      builder.mtls(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.ManagedEnvironmentPeerTrafficConfigurationArgs.Builder)
    /**
     * @param encryption Peer traffic encryption settings for the Managed Environment
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.app.inputs.ManagedEnvironmentEncryptionArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ManagedEnvironmentPeerTrafficConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ManagedEnvironmentEncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.ManagedEnvironmentStoragePropertiesArgs.Builder)
    /**
     * @param azureFile Azure file properties
     * @return builder
     */
    inline def azureFile(args: Endofunction[com.pulumi.azurenative.app.inputs.AzureFilePropertiesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ManagedEnvironmentStoragePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.AzureFilePropertiesArgs.builder
      builder.azureFile(args(argsBuilder).build)

    /**
     * @param nfsAzureFile NFS Azure file properties
     * @return builder
     */
    inline def nfsAzureFile(args: Endofunction[com.pulumi.azurenative.app.inputs.NfsAzureFilePropertiesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ManagedEnvironmentStoragePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.NfsAzureFilePropertiesArgs.builder
      builder.nfsAzureFile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.NacosComponentArgs.Builder)
    /**
     * @param configurations List of Java Components configuration properties
     * @return builder
     */
    inline def configurations(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentConfigurationPropertyArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.NacosComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentConfigurationPropertyArgs.builder
      builder.configurations(args.map(_(argsBuilder).build)*)

    /**
     * @param scale Java component scaling configurations
     * @return builder
     */
    inline def scale(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentPropertiesScaleArgs.Builder]):
        com.pulumi.azurenative.app.inputs.NacosComponentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentPropertiesScaleArgs.builder
      builder.scale(args(argsBuilder).build)

    /**
     * @param serviceBinds List of Java Components that are bound to the Java component
     * @return builder
     */
    inline def serviceBinds(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentServiceBindArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.NacosComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentServiceBindArgs.builder
      builder.serviceBinds(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.OpenIdConnectRegistrationArgs.Builder)
    /**
     * @param clientCredential The authentication credentials of the custom Open ID Connect provider.
     * @return builder
     */
    inline def clientCredential(args: Endofunction[com.pulumi.azurenative.app.inputs.OpenIdConnectClientCredentialArgs.Builder]):
        com.pulumi.azurenative.app.inputs.OpenIdConnectRegistrationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.OpenIdConnectClientCredentialArgs.builder
      builder.clientCredential(args(argsBuilder).build)

    /**
     * @param openIdConnectConfiguration The configuration settings of the endpoints used for the custom Open ID Connect provider.
     * @return builder
     */
    inline def openIdConnectConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.OpenIdConnectConfigArgs.Builder]):
        com.pulumi.azurenative.app.inputs.OpenIdConnectRegistrationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.OpenIdConnectConfigArgs.builder
      builder.openIdConnectConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.OpenTelemetryConfigurationArgs.Builder)
    /**
     * @param destinationsConfiguration Open telemetry destinations configuration
     * @return builder
     */
    inline def destinationsConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.DestinationsConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.OpenTelemetryConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.DestinationsConfigurationArgs.builder
      builder.destinationsConfiguration(args(argsBuilder).build)

    /**
     * @param logsConfiguration Open telemetry logs configuration
     * @return builder
     */
    inline def logsConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.LogsConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.OpenTelemetryConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.LogsConfigurationArgs.builder
      builder.logsConfiguration(args(argsBuilder).build)

    /**
     * @param metricsConfiguration Open telemetry metrics configuration
     * @return builder
     */
    inline def metricsConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.MetricsConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.OpenTelemetryConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.MetricsConfigurationArgs.builder
      builder.metricsConfiguration(args(argsBuilder).build)

    /**
     * @param tracesConfiguration Open telemetry trace configuration
     * @return builder
     */
    inline def tracesConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.TracesConfigurationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.OpenTelemetryConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.TracesConfigurationArgs.builder
      builder.tracesConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.OtlpConfigurationArgs.Builder)
    /**
     * @param headers Headers of otlp configurations
     * @return builder
     */
    inline def headers(args: Endofunction[com.pulumi.azurenative.app.inputs.HeaderArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.OtlpConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.HeaderArgs.builder
      builder.headers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.PreBuildStepArgs.Builder)
    /**
     * @param httpGet Http get request to send before the build.
     * @return builder
     */
    inline def httpGet(args: Endofunction[com.pulumi.azurenative.app.inputs.HttpGetArgs.Builder]):
        com.pulumi.azurenative.app.inputs.PreBuildStepArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.HttpGetArgs.builder
      builder.httpGet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.QueueScaleRuleArgs.Builder)
    /**
     * @param auth Authentication secrets for the queue scale rule.
     * @return builder
     */
    inline def auth(args: Endofunction[com.pulumi.azurenative.app.inputs.ScaleRuleAuthArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.QueueScaleRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ScaleRuleAuthArgs.builder
      builder.auth(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.RuntimeArgs.Builder)
    /**
     * @param dotnet .NET app configuration
     * @return builder
     */
    inline def dotnet(args: Endofunction[com.pulumi.azurenative.app.inputs.RuntimeDotnetArgs.Builder]):
        com.pulumi.azurenative.app.inputs.RuntimeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.RuntimeDotnetArgs.builder
      builder.dotnet(args(argsBuilder).build)

    /**
     * @param java Java app configuration
     * @return builder
     */
    inline def java(args: Endofunction[com.pulumi.azurenative.app.inputs.RuntimeJavaArgs.Builder]):
        com.pulumi.azurenative.app.inputs.RuntimeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.RuntimeJavaArgs.builder
      builder.java(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.RuntimeJavaAgentArgs.Builder)
    /**
     * @param logging Capabilities on the java logging scenario.
     * @return builder
     */
    inline def logging(args: Endofunction[com.pulumi.azurenative.app.inputs.RuntimeLoggingArgs.Builder]):
        com.pulumi.azurenative.app.inputs.RuntimeJavaAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.RuntimeLoggingArgs.builder
      builder.logging(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.RuntimeJavaArgs.Builder)
    /**
     * @param javaAgent Diagnostic capabilities achieved by java agent
     * @return builder
     */
    inline def javaAgent(args: Endofunction[com.pulumi.azurenative.app.inputs.RuntimeJavaAgentArgs.Builder]):
        com.pulumi.azurenative.app.inputs.RuntimeJavaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.RuntimeJavaAgentArgs.builder
      builder.javaAgent(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.RuntimeLoggingArgs.Builder)
    /**
     * @param loggerSettings Settings of the logger for the java app.
     * @return builder
     */
    inline def loggerSettings(args: Endofunction[com.pulumi.azurenative.app.inputs.LoggerSettingArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.RuntimeLoggingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.LoggerSettingArgs.builder
      builder.loggerSettings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.ScaleArgs.Builder)
    /**
     * @param rules Scaling rules.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.app.inputs.ScaleRuleArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.ScaleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ScaleRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.ScaleRuleArgs.Builder)
    /**
     * @param azureQueue Azure Queue based scaling.
     * @return builder
     */
    inline def azureQueue(args: Endofunction[com.pulumi.azurenative.app.inputs.QueueScaleRuleArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ScaleRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.QueueScaleRuleArgs.builder
      builder.azureQueue(args(argsBuilder).build)

    /**
     * @param custom Custom scale rule.
     * @return builder
     */
    inline def custom(args: Endofunction[com.pulumi.azurenative.app.inputs.CustomScaleRuleArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ScaleRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.CustomScaleRuleArgs.builder
      builder.custom(args(argsBuilder).build)

    /**
     * @param http HTTP requests based scaling.
     * @return builder
     */
    inline def http(args: Endofunction[com.pulumi.azurenative.app.inputs.HttpScaleRuleArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ScaleRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.HttpScaleRuleArgs.builder
      builder.http(args(argsBuilder).build)

    /**
     * @param tcp Tcp requests based scaling.
     * @return builder
     */
    inline def tcp(args: Endofunction[com.pulumi.azurenative.app.inputs.TcpScaleRuleArgs.Builder]):
        com.pulumi.azurenative.app.inputs.ScaleRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.TcpScaleRuleArgs.builder
      builder.tcp(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.SessionContainerArgs.Builder)
    /**
     * @param env Container environment variables.
     * @return builder
     */
    inline def env(args: Endofunction[com.pulumi.azurenative.app.inputs.EnvironmentVarArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.SessionContainerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.EnvironmentVarArgs.builder
      builder.env(args.map(_(argsBuilder).build)*)

    /**
     * @param probes List of probes for the container.
     * @return builder
     */
    inline def probes(args: Endofunction[com.pulumi.azurenative.app.inputs.SessionProbeArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.SessionContainerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.SessionProbeArgs.builder
      builder.probes(args.map(_(argsBuilder).build)*)

    /**
     * @param resources Container resource requirements.
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.app.inputs.SessionContainerResourcesArgs.Builder]):
        com.pulumi.azurenative.app.inputs.SessionContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.SessionContainerResourcesArgs.builder
      builder.resources(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.SessionProbeArgs.Builder)
    /**
     * @param httpGet HTTPGet specifies the http request to perform.
     * @return builder
     */
    inline def httpGet(args: Endofunction[com.pulumi.azurenative.app.inputs.SessionProbeHttpGetArgs.Builder]):
        com.pulumi.azurenative.app.inputs.SessionProbeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.SessionProbeHttpGetArgs.builder
      builder.httpGet(args(argsBuilder).build)

    /**
     * @param tcpSocket TCPSocket specifies an action involving a TCP port. TCP hooks not yet supported.
     * @return builder
     */
    inline def tcpSocket(args: Endofunction[com.pulumi.azurenative.app.inputs.SessionProbeTcpSocketArgs.Builder]):
        com.pulumi.azurenative.app.inputs.SessionProbeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.SessionProbeTcpSocketArgs.builder
      builder.tcpSocket(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.SessionProbeHttpGetArgs.Builder)
    /**
     * @param httpHeaders Custom headers to set in the request. HTTP allows repeated headers.
     * @return builder
     */
    inline def httpHeaders(args: Endofunction[com.pulumi.azurenative.app.inputs.SessionProbeHttpHeadersArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.SessionProbeHttpGetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.SessionProbeHttpHeadersArgs.builder
      builder.httpHeaders(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.SpringBootAdminComponentArgs.Builder)
    /**
     * @param configurations List of Java Components configuration properties
     * @return builder
     */
    inline def configurations(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentConfigurationPropertyArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.SpringBootAdminComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentConfigurationPropertyArgs.builder
      builder.configurations(args.map(_(argsBuilder).build)*)

    /**
     * @param scale Java component scaling configurations
     * @return builder
     */
    inline def scale(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentPropertiesScaleArgs.Builder]):
        com.pulumi.azurenative.app.inputs.SpringBootAdminComponentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentPropertiesScaleArgs.builder
      builder.scale(args(argsBuilder).build)

    /**
     * @param serviceBinds List of Java Components that are bound to the Java component
     * @return builder
     */
    inline def serviceBinds(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentServiceBindArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.SpringBootAdminComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentServiceBindArgs.builder
      builder.serviceBinds(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.SpringCloudConfigComponentArgs.Builder)
    /**
     * @param configurations List of Java Components configuration properties
     * @return builder
     */
    inline def configurations(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentConfigurationPropertyArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.SpringCloudConfigComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentConfigurationPropertyArgs.builder
      builder.configurations(args.map(_(argsBuilder).build)*)

    /**
     * @param scale Java component scaling configurations
     * @return builder
     */
    inline def scale(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentPropertiesScaleArgs.Builder]):
        com.pulumi.azurenative.app.inputs.SpringCloudConfigComponentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentPropertiesScaleArgs.builder
      builder.scale(args(argsBuilder).build)

    /**
     * @param serviceBinds List of Java Components that are bound to the Java component
     * @return builder
     */
    inline def serviceBinds(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentServiceBindArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.SpringCloudConfigComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentServiceBindArgs.builder
      builder.serviceBinds(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.SpringCloudEurekaComponentArgs.Builder)
    /**
     * @param configurations List of Java Components configuration properties
     * @return builder
     */
    inline def configurations(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentConfigurationPropertyArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.SpringCloudEurekaComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentConfigurationPropertyArgs.builder
      builder.configurations(args.map(_(argsBuilder).build)*)

    /**
     * @param scale Java component scaling configurations
     * @return builder
     */
    inline def scale(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentPropertiesScaleArgs.Builder]):
        com.pulumi.azurenative.app.inputs.SpringCloudEurekaComponentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentPropertiesScaleArgs.builder
      builder.scale(args(argsBuilder).build)

    /**
     * @param serviceBinds List of Java Components that are bound to the Java component
     * @return builder
     */
    inline def serviceBinds(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentServiceBindArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.SpringCloudEurekaComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentServiceBindArgs.builder
      builder.serviceBinds(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.SpringCloudGatewayComponentArgs.Builder)
    /**
     * @param configurations List of Java Components configuration properties
     * @return builder
     */
    inline def configurations(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentConfigurationPropertyArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.SpringCloudGatewayComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentConfigurationPropertyArgs.builder
      builder.configurations(args.map(_(argsBuilder).build)*)

    /**
     * @param scale Java component scaling configurations
     * @return builder
     */
    inline def scale(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentPropertiesScaleArgs.Builder]):
        com.pulumi.azurenative.app.inputs.SpringCloudGatewayComponentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentPropertiesScaleArgs.builder
      builder.scale(args(argsBuilder).build)

    /**
     * @param serviceBinds List of Java Components that are bound to the Java component
     * @return builder
     */
    inline def serviceBinds(args: Endofunction[com.pulumi.azurenative.app.inputs.JavaComponentServiceBindArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.SpringCloudGatewayComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.JavaComponentServiceBindArgs.builder
      builder.serviceBinds(args.map(_(argsBuilder).build)*)

    /**
     * @param springCloudGatewayRoutes Gateway route definition
     * @return builder
     */
    inline def springCloudGatewayRoutes(args: Endofunction[com.pulumi.azurenative.app.inputs.ScgRouteArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.SpringCloudGatewayComponentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ScgRouteArgs.builder
      builder.springCloudGatewayRoutes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.TcpScaleRuleArgs.Builder)
    /**
     * @param auth Authentication secrets for the tcp scale rule.
     * @return builder
     */
    inline def auth(args: Endofunction[com.pulumi.azurenative.app.inputs.ScaleRuleAuthArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.TcpScaleRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ScaleRuleAuthArgs.builder
      builder.auth(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.TemplateArgs.Builder)
    /**
     * @param containers List of container definitions for the Container App.
     * @return builder
     */
    inline def containers(args: Endofunction[com.pulumi.azurenative.app.inputs.ContainerArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.TemplateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ContainerArgs.builder
      builder.containers(args.map(_(argsBuilder).build)*)

    /**
     * @param initContainers List of specialized containers that run before app containers.
     * @return builder
     */
    inline def initContainers(args: Endofunction[com.pulumi.azurenative.app.inputs.InitContainerArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.TemplateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.InitContainerArgs.builder
      builder.initContainers(args.map(_(argsBuilder).build)*)

    /**
     * @param scale Scaling properties for the Container App.
     * @return builder
     */
    inline def scale(args: Endofunction[com.pulumi.azurenative.app.inputs.ScaleArgs.Builder]):
        com.pulumi.azurenative.app.inputs.TemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ScaleArgs.builder
      builder.scale(args(argsBuilder).build)

    /**
     * @param serviceBinds List of container app services bound to the app
     * @return builder
     */
    inline def serviceBinds(args: Endofunction[com.pulumi.azurenative.app.inputs.ServiceBindArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.TemplateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.ServiceBindArgs.builder
      builder.serviceBinds(args.map(_(argsBuilder).build)*)

    /**
     * @param volumes List of volume definitions for the Container App.
     * @return builder
     */
    inline def volumes(args: Endofunction[com.pulumi.azurenative.app.inputs.VolumeArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.TemplateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.VolumeArgs.builder
      builder.volumes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.app.inputs.TokenStoreArgs.Builder)
    /**
     * @param azureBlobStorage The configuration settings of the storage of the tokens if blob storage is used.
     * @return builder
     */
    inline def azureBlobStorage(args: Endofunction[com.pulumi.azurenative.app.inputs.BlobStorageTokenStoreArgs.Builder]):
        com.pulumi.azurenative.app.inputs.TokenStoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.BlobStorageTokenStoreArgs.builder
      builder.azureBlobStorage(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.TwitterArgs.Builder)
    /**
     * @param registration The configuration settings of the app registration for the Twitter provider.
     * @return builder
     */
    inline def registration(args: Endofunction[com.pulumi.azurenative.app.inputs.TwitterRegistrationArgs.Builder]):
        com.pulumi.azurenative.app.inputs.TwitterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.app.inputs.TwitterRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.app.inputs.VolumeArgs.Builder)
    /**
     * @param secrets List of secrets to be added in volume. If no secrets are provided, all secrets in collection will be added to volume.
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.app.inputs.SecretVolumeItemArgs.Builder]*):
        com.pulumi.azurenative.app.inputs.VolumeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.app.inputs.SecretVolumeItemArgs.builder
      builder.secrets(args.map(_(argsBuilder).build)*)
