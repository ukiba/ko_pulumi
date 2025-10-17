package org.ukiba.ko_pulumi
package gcp

object apihub_ext:
  extension (builder: com.pulumi.gcp.apihub.AddonArgs.Builder)
    /**
     * @param config The configuration of the addon.
     * Structure is documented below.
     * @return builder
     */
    inline def config(args: Endofunction[com.pulumi.gcp.apihub.inputs.AddonConfigArgs.Builder]):
        com.pulumi.gcp.apihub.AddonArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.AddonConfigArgs.builder
      builder.config(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.ApiHubInstanceArgs.Builder)
    /**
     * @param config Available configurations to provision an ApiHub Instance.
     * Structure is documented below.
     * @return builder
     */
    inline def config(args: Endofunction[com.pulumi.gcp.apihub.inputs.ApiHubInstanceConfigArgs.Builder]):
        com.pulumi.gcp.apihub.ApiHubInstanceArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.ApiHubInstanceConfigArgs.builder
      builder.config(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.CurationArgs.Builder)
    /**
     * @param endpoint The endpoint to be triggered for curation.
     * The endpoint will be invoked with a request payload containing
     * ApiMetadata.
     * Response should contain curated data in the form of
     * ApiMetadata.
     * Structure is documented below.
     * @return builder
     */
    inline def endpoint(args: Endofunction[com.pulumi.gcp.apihub.inputs.CurationEndpointArgs.Builder]):
        com.pulumi.gcp.apihub.CurationArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.CurationEndpointArgs.builder
      builder.endpoint(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.PluginArgs.Builder)
    /**
     * @param actionsConfigs The configuration of actions supported by the plugin.
     * Structure is documented below.
     * @return builder
     */
    inline def actionsConfigs(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginActionsConfigArgs.Builder]*):
        com.pulumi.gcp.apihub.PluginArgs.Builder =
      def argsBuilder = com.pulumi.gcp.apihub.inputs.PluginActionsConfigArgs.builder
      builder.actionsConfigs(args.map(_(argsBuilder).build)*)

    /**
     * @param configTemplate ConfigTemplate represents the configuration template for a plugin.
     * Structure is documented below.
     * @return builder
     */
    inline def configTemplate(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginConfigTemplateArgs.Builder]):
        com.pulumi.gcp.apihub.PluginArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginConfigTemplateArgs.builder
      builder.configTemplate(args(argsBuilder).build)

    /**
     * @param documentation Documentation details.
     * Structure is documented below.
     * @return builder
     */
    inline def documentation(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginDocumentationArgs.Builder]):
        com.pulumi.gcp.apihub.PluginArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginDocumentationArgs.builder
      builder.documentation(args(argsBuilder).build)

    /**
     * @param hostingService The information related to the service implemented by the plugin
     * developer, used to invoke the plugin&#39;s functionality.
     * Structure is documented below.
     * @return builder
     */
    inline def hostingService(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginHostingServiceArgs.Builder]):
        com.pulumi.gcp.apihub.PluginArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginHostingServiceArgs.builder
      builder.hostingService(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.PluginInstanceArgs.Builder)
    /**
     * @param actions The action status for the plugin instance.
     * Structure is documented below.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceActionArgs.Builder]*):
        com.pulumi.gcp.apihub.PluginInstanceArgs.Builder =
      def argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceActionArgs.builder
      builder.actions(args.map(_(argsBuilder).build)*)

    /**
     * @param authConfig AuthConfig represents the authentication information.
     * Structure is documented below.
     * @return builder
     */
    inline def authConfig(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigArgs.Builder]):
        com.pulumi.gcp.apihub.PluginInstanceArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigArgs.builder
      builder.authConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.AddonConfigArgs.Builder)
    /**
     * @param allDataAddonConfig Configuration for addons which act on all data in the API hub.
     * Structure is documented below.
     * @return builder
     */
    inline def allDataAddonConfig(args: Endofunction[com.pulumi.gcp.apihub.inputs.AddonConfigAllDataAddonConfigArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.AddonConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.AddonConfigAllDataAddonConfigArgs.builder
      builder.allDataAddonConfig(args(argsBuilder).build)

    /**
     * @param gatewayPluginAddonConfig Configuration for gateway plugin addons.
     * Structure is documented below.
     * @return builder
     */
    inline def gatewayPluginAddonConfig(args: Endofunction[com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.AddonConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigArgs.builder
      builder.gatewayPluginAddonConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigArgs.Builder)
    /**
     * @param gatewayPluginConfigs The list of gateway plugin configs for which the addon is enabled.
     * Structure is documented below.
     * @return builder
     */
    inline def gatewayPluginConfigs(args: Endofunction[com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigArgs.Builder]*):
        com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigArgs.Builder =
      def argsBuilder = com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigArgs.builder
      builder.gatewayPluginConfigs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeEdgeConfigArgs.Builder)
    /**
     * @param environmentFilter The filter to apply on the resources managed by the gateway plugin instance.
     * Structure is documented below.
     * @return builder
     */
    inline def environmentFilter(args: Endofunction[com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeEdgeConfigEnvironmentFilterArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeEdgeConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeEdgeConfigEnvironmentFilterArgs.builder
      builder.environmentFilter(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeOpdkConfigArgs.Builder)
    /**
     * @param environmentFilter The filter to apply on the resources managed by the gateway plugin instance.
     * Structure is documented below.
     * @return builder
     */
    inline def environmentFilter(args: Endofunction[com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeOpdkConfigEnvironmentFilterArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeOpdkConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeOpdkConfigEnvironmentFilterArgs.builder
      builder.environmentFilter(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeXHybridConfigArgs.Builder)
    /**
     * @param environmentFilter The filter to apply on the resources managed by the gateway plugin instance.
     * Structure is documented below.
     * @return builder
     */
    inline def environmentFilter(args: Endofunction[com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeXHybridConfigEnvironmentFilterArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeXHybridConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeXHybridConfigEnvironmentFilterArgs.builder
      builder.environmentFilter(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigArgs.Builder)
    /**
     * @param apigeeEdgeConfig Configuration for Apigee Edge gateways.
     * Structure is documented below.
     * @return builder
     */
    inline def apigeeEdgeConfig(args: Endofunction[com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeEdgeConfigArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeEdgeConfigArgs.builder
      builder.apigeeEdgeConfig(args(argsBuilder).build)

    /**
     * @param apigeeOpdkConfig Configuration for Apigee OPDK gateways.
     * Structure is documented below.
     * @return builder
     */
    inline def apigeeOpdkConfig(args: Endofunction[com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeOpdkConfigArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeOpdkConfigArgs.builder
      builder.apigeeOpdkConfig(args(argsBuilder).build)

    /**
     * @param apigeeXHybridConfig Configuration for Apigee X and Apigee Hybrid gateways.
     * Structure is documented below.
     * @return builder
     */
    inline def apigeeXHybridConfig(args: Endofunction[com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeXHybridConfigArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.AddonConfigGatewayPluginAddonConfigGatewayPluginConfigApigeeXHybridConfigArgs.builder
      builder.apigeeXHybridConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.AddonState.Builder)
    /**
     * @param config The configuration of the addon.
     * Structure is documented below.
     * @return builder
     */
    inline def config(args: Endofunction[com.pulumi.gcp.apihub.inputs.AddonConfigArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.AddonState.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.AddonConfigArgs.builder
      builder.config(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.ApiHubInstanceState.Builder)
    /**
     * @param config Available configurations to provision an ApiHub Instance.
     * Structure is documented below.
     * @return builder
     */
    inline def config(args: Endofunction[com.pulumi.gcp.apihub.inputs.ApiHubInstanceConfigArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.ApiHubInstanceState.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.ApiHubInstanceConfigArgs.builder
      builder.config(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.CurationEndpointArgs.Builder)
    /**
     * @param applicationIntegrationEndpointDetails The details of the Application Integration endpoint to be triggered for
     * curation.
     * Structure is documented below.
     * @return builder
     */
    inline def applicationIntegrationEndpointDetails(args: Endofunction[com.pulumi.gcp.apihub.inputs.CurationEndpointApplicationIntegrationEndpointDetailsArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.CurationEndpointArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.CurationEndpointApplicationIntegrationEndpointDetailsArgs.builder
      builder.applicationIntegrationEndpointDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.CurationState.Builder)
    /**
     * @param endpoint The endpoint to be triggered for curation.
     * The endpoint will be invoked with a request payload containing
     * ApiMetadata.
     * Response should contain curated data in the form of
     * ApiMetadata.
     * Structure is documented below.
     * @return builder
     */
    inline def endpoint(args: Endofunction[com.pulumi.gcp.apihub.inputs.CurationEndpointArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.CurationState.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.CurationEndpointArgs.builder
      builder.endpoint(args(argsBuilder).build)

    /**
     * @param pluginInstanceActions The plugin instances and associated actions that are using the curation.
     * Note: A particular curation could be used by multiple plugin instances or
     * multiple actions in a plugin instance.
     * Structure is documented below.
     * @return builder
     */
    inline def pluginInstanceActions(args: Endofunction[com.pulumi.gcp.apihub.inputs.CurationPluginInstanceActionArgs.Builder]*):
        com.pulumi.gcp.apihub.inputs.CurationState.Builder =
      def argsBuilder = com.pulumi.gcp.apihub.inputs.CurationPluginInstanceActionArgs.builder
      builder.pluginInstanceActions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAdditionalConfigTemplateArgs.Builder)
    /**
     * @param enumOptions Enum options. To be populated if `ValueType` is `ENUM`.
     * Structure is documented below.
     * @return builder
     */
    inline def enumOptions(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAdditionalConfigTemplateEnumOptionArgs.Builder]*):
        com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAdditionalConfigTemplateArgs.Builder =
      def argsBuilder = com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAdditionalConfigTemplateEnumOptionArgs.builder
      builder.enumOptions(args.map(_(argsBuilder).build)*)

    /**
     * @param multiSelectOptions Multi select options. To be populated if `ValueType` is `MULTI_SELECT`.
     * Structure is documented below.
     * @return builder
     */
    inline def multiSelectOptions(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAdditionalConfigTemplateMultiSelectOptionArgs.Builder]*):
        com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAdditionalConfigTemplateArgs.Builder =
      def argsBuilder = com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAdditionalConfigTemplateMultiSelectOptionArgs.builder
      builder.multiSelectOptions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.apihub.inputs.PluginConfigTemplateArgs.Builder)
    /**
     * @param additionalConfigTemplates The list of additional configuration variables for the plugin&#39;s
     * configuration.
     * Structure is documented below.
     * @return builder
     */
    inline def additionalConfigTemplates(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAdditionalConfigTemplateArgs.Builder]*):
        com.pulumi.gcp.apihub.inputs.PluginConfigTemplateArgs.Builder =
      def argsBuilder = com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAdditionalConfigTemplateArgs.builder
      builder.additionalConfigTemplates(args.map(_(argsBuilder).build)*)

    /**
     * @param authConfigTemplate AuthConfigTemplate represents the authentication template for a plugin.
     * Structure is documented below.
     * @return builder
     */
    inline def authConfigTemplate(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAuthConfigTemplateArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginConfigTemplateArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAuthConfigTemplateArgs.builder
      builder.authConfigTemplate(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAuthConfigTemplateArgs.Builder)
    /**
     * @param serviceAccount Config for Google service account authentication.
     * Structure is documented below.
     * @return builder
     */
    inline def serviceAccount(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAuthConfigTemplateServiceAccountArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAuthConfigTemplateArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginConfigTemplateAuthConfigTemplateServiceAccountArgs.builder
      builder.serviceAccount(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.PluginInstanceActionArgs.Builder)
    /**
     * @param curationConfig The curation information for this plugin instance.
     * Structure is documented below.
     * @return builder
     */
    inline def curationConfig(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceActionCurationConfigArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginInstanceActionArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceActionCurationConfigArgs.builder
      builder.curationConfig(args(argsBuilder).build)

    /**
     * @param hubInstanceActions (Output)
     * The execution status for the plugin instance.
     * Structure is documented below.
     * @return builder
     */
    inline def hubInstanceActions(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceActionHubInstanceActionArgs.Builder]*):
        com.pulumi.gcp.apihub.inputs.PluginInstanceActionArgs.Builder =
      def argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceActionHubInstanceActionArgs.builder
      builder.hubInstanceActions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.apihub.inputs.PluginInstanceActionCurationConfigArgs.Builder)
    /**
     * @param customCuration Custom curation information for this plugin instance.
     * Structure is documented below.
     * @return builder
     */
    inline def customCuration(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceActionCurationConfigCustomCurationArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginInstanceActionCurationConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceActionCurationConfigCustomCurationArgs.builder
      builder.customCuration(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.PluginInstanceActionHubInstanceActionArgs.Builder)
    /**
     * @param lastExecutions The result of the last execution of the plugin instance.
     * @return builder
     */
    inline def lastExecutions(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceActionHubInstanceActionLastExecutionArgs.Builder]*):
        com.pulumi.gcp.apihub.inputs.PluginInstanceActionHubInstanceActionArgs.Builder =
      def argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceActionHubInstanceActionLastExecutionArgs.builder
      builder.lastExecutions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigApiKeyConfigArgs.Builder)
    /**
     * @param apiKey Secret provides a reference to entries in Secret Manager.
     * Structure is documented below.
     * @return builder
     */
    inline def apiKey(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigApiKeyConfigApiKeyArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigApiKeyConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigApiKeyConfigApiKeyArgs.builder
      builder.apiKey(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigArgs.Builder)
    /**
     * @param apiKeyConfig Config for authentication with API key.
     * Structure is documented below.
     * @return builder
     */
    inline def apiKeyConfig(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigApiKeyConfigArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigApiKeyConfigArgs.builder
      builder.apiKeyConfig(args(argsBuilder).build)

    /**
     * @param googleServiceAccountConfig Config for Google service account authentication.
     * Structure is documented below.
     * @return builder
     */
    inline def googleServiceAccountConfig(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigGoogleServiceAccountConfigArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigGoogleServiceAccountConfigArgs.builder
      builder.googleServiceAccountConfig(args(argsBuilder).build)

    /**
     * @param oauth2ClientCredentialsConfig Parameters to support Oauth 2.0 client credentials grant authentication.
     * See https://tools.ietf.org/html/rfc6749#section-1.3.4 for more details.
     * Structure is documented below.
     * @return builder
     */
    inline def oauth2ClientCredentialsConfig(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigOauth2ClientCredentialsConfigArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigOauth2ClientCredentialsConfigArgs.builder
      builder.oauth2ClientCredentialsConfig(args(argsBuilder).build)

    /**
     * @param userPasswordConfig Parameters to support Username and Password Authentication.
     * Structure is documented below.
     * @return builder
     */
    inline def userPasswordConfig(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigUserPasswordConfigArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigUserPasswordConfigArgs.builder
      builder.userPasswordConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigOauth2ClientCredentialsConfigArgs.Builder)
    /**
     * @param clientSecret Secret provides a reference to entries in Secret Manager.
     * @return builder
     */
    inline def clientSecret(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigOauth2ClientCredentialsConfigClientSecretArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigOauth2ClientCredentialsConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigOauth2ClientCredentialsConfigClientSecretArgs.builder
      builder.clientSecret(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigUserPasswordConfigArgs.Builder)
    /**
     * @param password Secret provides a reference to entries in Secret Manager.
     * Structure is documented below.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigUserPasswordConfigPasswordArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigUserPasswordConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigUserPasswordConfigPasswordArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.PluginInstanceState.Builder)
    /**
     * @param actions The action status for the plugin instance.
     * Structure is documented below.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceActionArgs.Builder]*):
        com.pulumi.gcp.apihub.inputs.PluginInstanceState.Builder =
      def argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceActionArgs.builder
      builder.actions(args.map(_(argsBuilder).build)*)

    /**
     * @param authConfig AuthConfig represents the authentication information.
     * Structure is documented below.
     * @return builder
     */
    inline def authConfig(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginInstanceState.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginInstanceAuthConfigArgs.builder
      builder.authConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.apihub.inputs.PluginState.Builder)
    /**
     * @param actionsConfigs The configuration of actions supported by the plugin.
     * Structure is documented below.
     * @return builder
     */
    inline def actionsConfigs(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginActionsConfigArgs.Builder]*):
        com.pulumi.gcp.apihub.inputs.PluginState.Builder =
      def argsBuilder = com.pulumi.gcp.apihub.inputs.PluginActionsConfigArgs.builder
      builder.actionsConfigs(args.map(_(argsBuilder).build)*)

    /**
     * @param configTemplate ConfigTemplate represents the configuration template for a plugin.
     * Structure is documented below.
     * @return builder
     */
    inline def configTemplate(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginConfigTemplateArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginState.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginConfigTemplateArgs.builder
      builder.configTemplate(args(argsBuilder).build)

    /**
     * @param documentation Documentation details.
     * Structure is documented below.
     * @return builder
     */
    inline def documentation(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginDocumentationArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginState.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginDocumentationArgs.builder
      builder.documentation(args(argsBuilder).build)

    /**
     * @param hostingService The information related to the service implemented by the plugin
     * developer, used to invoke the plugin&#39;s functionality.
     * Structure is documented below.
     * @return builder
     */
    inline def hostingService(args: Endofunction[com.pulumi.gcp.apihub.inputs.PluginHostingServiceArgs.Builder]):
        com.pulumi.gcp.apihub.inputs.PluginState.Builder =
      val argsBuilder = com.pulumi.gcp.apihub.inputs.PluginHostingServiceArgs.builder
      builder.hostingService(args(argsBuilder).build)
