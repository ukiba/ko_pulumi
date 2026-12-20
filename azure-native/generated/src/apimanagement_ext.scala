package org.ukiba.ko_pulumi
package azurenative

object apimanagement_ext:
  extension (builder: com.pulumi.azurenative.apimanagement.ApiArgs.Builder)
    /**
     * @param apiVersionSet Version set details
     * @return builder
     */
    inline def apiVersionSet(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ApiVersionSetContractDetailsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ApiVersionSetContractDetailsArgs.builder
      builder.apiVersionSet(args(argsBuilder).build)

    /**
     * @param authenticationSettings Collection of authentication settings included into this API.
     * @return builder
     */
    inline def authenticationSettings(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.AuthenticationSettingsContractArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.AuthenticationSettingsContractArgs.builder
      builder.authenticationSettings(args(argsBuilder).build)

    /**
     * @param contact Contact information for the API.
     * @return builder
     */
    inline def contact(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ApiContactInformationArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ApiContactInformationArgs.builder
      builder.contact(args(argsBuilder).build)

    /**
     * @param license License information for the API.
     * @return builder
     */
    inline def license(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ApiLicenseInformationArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ApiLicenseInformationArgs.builder
      builder.license(args(argsBuilder).build)

    /**
     * @param subscriptionKeyParameterNames Protocols over which API is made available.
     * @return builder
     */
    inline def subscriptionKeyParameterNames(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.SubscriptionKeyParameterNamesContractArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.SubscriptionKeyParameterNamesContractArgs.builder
      builder.subscriptionKeyParameterNames(args(argsBuilder).build)

    /**
     * @param wsdlSelector Criteria to limit import of WSDL to a subset of the document.
     * @return builder
     */
    inline def wsdlSelector(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ApiCreateOrUpdatePropertiesWsdlSelectorArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ApiCreateOrUpdatePropertiesWsdlSelectorArgs.builder
      builder.wsdlSelector(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.ApiDiagnosticArgs.Builder)
    /**
     * @param backend Diagnostic settings for incoming/outgoing HTTP messages to the Backend
     * @return builder
     */
    inline def backend(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiDiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.builder
      builder.backend(args(argsBuilder).build)

    /**
     * @param frontend Diagnostic settings for incoming/outgoing HTTP messages to the Gateway.
     * @return builder
     */
    inline def frontend(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiDiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.builder
      builder.frontend(args(argsBuilder).build)

    /**
     * @param sampling Sampling settings for Diagnostic.
     * @return builder
     */
    inline def sampling(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.SamplingSettingsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiDiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.SamplingSettingsArgs.builder
      builder.sampling(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.ApiGatewayArgs.Builder)
    /**
     * @param backend Information regarding how the gateway should integrate with backend systems.
     * @return builder
     */
    inline def backend(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendConfigurationArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendConfigurationArgs.builder
      builder.backend(args(argsBuilder).build)

    /**
     * @param sku SKU properties of the API Management gateway.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ApiManagementGatewaySkuPropertiesArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiGatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ApiManagementGatewaySkuPropertiesArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.ApiGatewayHostnameBindingArgs.Builder)
    /**
     * @param keyVault The link to the API Management service workspace.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GatewayHostnameBindingKeyVaultArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiGatewayHostnameBindingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GatewayHostnameBindingKeyVaultArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.ApiManagementServiceArgs.Builder)
    /**
     * @param additionalLocations Additional datacenter locations of the API Management service.
     * @return builder
     */
    inline def additionalLocations(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.AdditionalLocationArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.ApiManagementServiceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.AdditionalLocationArgs.builder
      builder.additionalLocations(args.map(_(argsBuilder).build)*)

    /**
     * @param apiVersionConstraint Control Plane Apis version constraint for the API Management service.
     * @return builder
     */
    inline def apiVersionConstraint(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ApiVersionConstraintArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiManagementServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ApiVersionConstraintArgs.builder
      builder.apiVersionConstraint(args(argsBuilder).build)

    /**
     * @param certificates List of Certificates that need to be installed in the API Management service. Max supported certificates that can be installed is 10.
     * @return builder
     */
    inline def certificates(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.CertificateConfigurationArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.ApiManagementServiceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.CertificateConfigurationArgs.builder
      builder.certificates(args.map(_(argsBuilder).build)*)

    /**
     * @param configurationApi Configuration API configuration of the API Management service.
     * @return builder
     */
    inline def configurationApi(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ConfigurationApiArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiManagementServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ConfigurationApiArgs.builder
      builder.configurationApi(args(argsBuilder).build)

    /**
     * @param hostnameConfigurations Custom hostname configuration of the API Management service.
     * @return builder
     */
    inline def hostnameConfigurations(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.HostnameConfigurationArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.ApiManagementServiceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.HostnameConfigurationArgs.builder
      builder.hostnameConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param identity Managed service identity of the Api Management service.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ApiManagementServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiManagementServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ApiManagementServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param privateEndpointConnections List of Private Endpoint Connections of this service.
     * @return builder
     */
    inline def privateEndpointConnections(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.RemotePrivateEndpointConnectionWrapperArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.ApiManagementServiceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.RemotePrivateEndpointConnectionWrapperArgs.builder
      builder.privateEndpointConnections(args.map(_(argsBuilder).build)*)

    /**
     * @param sku SKU properties of the API Management service.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ApiManagementServiceSkuPropertiesArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiManagementServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ApiManagementServiceSkuPropertiesArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param virtualNetworkConfiguration Virtual network configuration of the API Management service.
     * @return builder
     */
    inline def virtualNetworkConfiguration(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.VirtualNetworkConfigurationArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiManagementServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.VirtualNetworkConfigurationArgs.builder
      builder.virtualNetworkConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.ApiOperationArgs.Builder)
    /**
     * @param request An entity containing request details.
     * @return builder
     */
    inline def request(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.RequestContractArgs.Builder]):
        com.pulumi.azurenative.apimanagement.ApiOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.RequestContractArgs.builder
      builder.request(args(argsBuilder).build)

    /**
     * @param responses Array of Operation responses.
     * @return builder
     */
    inline def responses(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ResponseContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.ApiOperationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ResponseContractArgs.builder
      builder.responses(args.map(_(argsBuilder).build)*)

    /**
     * @param templateParameters Collection of URL template parameters.
     * @return builder
     */
    inline def templateParameters(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ParameterContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.ApiOperationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ParameterContractArgs.builder
      builder.templateParameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.ApiWikiArgs.Builder)
    /**
     * @param documents Collection wiki documents included into this wiki.
     * @return builder
     */
    inline def documents(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.WikiDocumentationContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.ApiWikiArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.WikiDocumentationContractArgs.builder
      builder.documents(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.AuthorizationArgs.Builder)
    /**
     * @param error Authorization error details.
     * @return builder
     */
    inline def error(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.AuthorizationErrorArgs.Builder]):
        com.pulumi.azurenative.apimanagement.AuthorizationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.AuthorizationErrorArgs.builder
      builder.error(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.AuthorizationProviderArgs.Builder)
    /**
     * @param oauth2 OAuth2 settings
     * @return builder
     */
    inline def oauth2(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.AuthorizationProviderOAuth2SettingsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.AuthorizationProviderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.AuthorizationProviderOAuth2SettingsArgs.builder
      builder.oauth2(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.AuthorizationServerArgs.Builder)
    /**
     * @param tokenBodyParameters Additional parameters required by the token endpoint of this authorization server represented as an array of JSON objects with name and value string properties, i.e. {&#34;name&#34; : &#34;name value&#34;, &#34;value&#34;: &#34;a value&#34;}.
     * @return builder
     */
    inline def tokenBodyParameters(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.TokenBodyParameterContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.AuthorizationServerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.TokenBodyParameterContractArgs.builder
      builder.tokenBodyParameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.BackendArgs.Builder)
    /**
     * @param circuitBreaker Backend Circuit Breaker Configuration
     * @return builder
     */
    inline def circuitBreaker(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendCircuitBreakerArgs.Builder]):
        com.pulumi.azurenative.apimanagement.BackendArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendCircuitBreakerArgs.builder
      builder.circuitBreaker(args(argsBuilder).build)

    /**
     * @param credentials Backend Credentials Contract Properties
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendCredentialsContractArgs.Builder]):
        com.pulumi.azurenative.apimanagement.BackendArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendCredentialsContractArgs.builder
      builder.credentials(args(argsBuilder).build)

    inline def pool(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendBaseParametersPoolArgs.Builder]):
        com.pulumi.azurenative.apimanagement.BackendArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendBaseParametersPoolArgs.builder
      builder.pool(args(argsBuilder).build)

    /**
     * @param properties Backend Properties contract
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendPropertiesArgs.Builder]):
        com.pulumi.azurenative.apimanagement.BackendArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param proxy Backend gateway Contract Properties
     * @return builder
     */
    inline def proxy(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendProxyContractArgs.Builder]):
        com.pulumi.azurenative.apimanagement.BackendArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendProxyContractArgs.builder
      builder.proxy(args(argsBuilder).build)

    /**
     * @param tls Backend TLS Properties
     * @return builder
     */
    inline def tls(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendTlsPropertiesArgs.Builder]):
        com.pulumi.azurenative.apimanagement.BackendArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendTlsPropertiesArgs.builder
      builder.tls(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.CertificateArgs.Builder)
    /**
     * @param keyVault KeyVault location details of the certificate.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.KeyVaultContractCreatePropertiesArgs.Builder]):
        com.pulumi.azurenative.apimanagement.CertificateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.KeyVaultContractCreatePropertiesArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.DiagnosticArgs.Builder)
    /**
     * @param backend Diagnostic settings for incoming/outgoing HTTP messages to the Backend
     * @return builder
     */
    inline def backend(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.DiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.builder
      builder.backend(args(argsBuilder).build)

    /**
     * @param frontend Diagnostic settings for incoming/outgoing HTTP messages to the Gateway.
     * @return builder
     */
    inline def frontend(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.DiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.builder
      builder.frontend(args(argsBuilder).build)

    /**
     * @param sampling Sampling settings for Diagnostic.
     * @return builder
     */
    inline def sampling(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.SamplingSettingsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.DiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.SamplingSettingsArgs.builder
      builder.sampling(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.EmailTemplateArgs.Builder)
    /**
     * @param parameters Email Template Parameter values.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.EmailTemplateParametersContractPropertiesArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.EmailTemplateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.EmailTemplateParametersContractPropertiesArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.GatewayArgs.Builder)
    /**
     * @param locationData Gateway location.
     * @return builder
     */
    inline def locationData(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ResourceLocationDataContractArgs.Builder]):
        com.pulumi.azurenative.apimanagement.GatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ResourceLocationDataContractArgs.builder
      builder.locationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.NamedValueArgs.Builder)
    /**
     * @param keyVault KeyVault location details of the namedValue.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.KeyVaultContractCreatePropertiesArgs.Builder]):
        com.pulumi.azurenative.apimanagement.NamedValueArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.KeyVaultContractCreatePropertiesArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.PrivateEndpointConnectionByNameArgs.Builder)
    /**
     * @param properties The connection state of the private endpoint connection.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.PrivateEndpointConnectionRequestPropertiesArgs.Builder]):
        com.pulumi.azurenative.apimanagement.PrivateEndpointConnectionByNameArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.PrivateEndpointConnectionRequestPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.ProductWikiArgs.Builder)
    /**
     * @param documents Collection wiki documents included into this wiki.
     * @return builder
     */
    inline def documents(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.WikiDocumentationContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.ProductWikiArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.WikiDocumentationContractArgs.builder
      builder.documents(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.UserArgs.Builder)
    /**
     * @param identities Collection of user identities.
     * @return builder
     */
    inline def identities(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.UserIdentityContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.UserArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.UserIdentityContractArgs.builder
      builder.identities(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.WorkspaceApiArgs.Builder)
    /**
     * @param apiVersionSet Version set details
     * @return builder
     */
    inline def apiVersionSet(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ApiVersionSetContractDetailsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ApiVersionSetContractDetailsArgs.builder
      builder.apiVersionSet(args(argsBuilder).build)

    /**
     * @param authenticationSettings Collection of authentication settings included into this API.
     * @return builder
     */
    inline def authenticationSettings(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.AuthenticationSettingsContractArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.AuthenticationSettingsContractArgs.builder
      builder.authenticationSettings(args(argsBuilder).build)

    /**
     * @param contact Contact information for the API.
     * @return builder
     */
    inline def contact(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ApiContactInformationArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ApiContactInformationArgs.builder
      builder.contact(args(argsBuilder).build)

    /**
     * @param license License information for the API.
     * @return builder
     */
    inline def license(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ApiLicenseInformationArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ApiLicenseInformationArgs.builder
      builder.license(args(argsBuilder).build)

    /**
     * @param subscriptionKeyParameterNames Protocols over which API is made available.
     * @return builder
     */
    inline def subscriptionKeyParameterNames(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.SubscriptionKeyParameterNamesContractArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.SubscriptionKeyParameterNamesContractArgs.builder
      builder.subscriptionKeyParameterNames(args(argsBuilder).build)

    /**
     * @param wsdlSelector Criteria to limit import of WSDL to a subset of the document.
     * @return builder
     */
    inline def wsdlSelector(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ApiCreateOrUpdatePropertiesWsdlSelectorArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ApiCreateOrUpdatePropertiesWsdlSelectorArgs.builder
      builder.wsdlSelector(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.WorkspaceApiDiagnosticArgs.Builder)
    /**
     * @param backend Diagnostic settings for incoming/outgoing HTTP messages to the Backend
     * @return builder
     */
    inline def backend(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceApiDiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.builder
      builder.backend(args(argsBuilder).build)

    /**
     * @param frontend Diagnostic settings for incoming/outgoing HTTP messages to the Gateway.
     * @return builder
     */
    inline def frontend(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceApiDiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.builder
      builder.frontend(args(argsBuilder).build)

    /**
     * @param sampling Sampling settings for Diagnostic.
     * @return builder
     */
    inline def sampling(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.SamplingSettingsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceApiDiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.SamplingSettingsArgs.builder
      builder.sampling(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.WorkspaceApiOperationArgs.Builder)
    /**
     * @param request An entity containing request details.
     * @return builder
     */
    inline def request(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.RequestContractArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceApiOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.RequestContractArgs.builder
      builder.request(args(argsBuilder).build)

    /**
     * @param responses Array of Operation responses.
     * @return builder
     */
    inline def responses(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ResponseContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.WorkspaceApiOperationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ResponseContractArgs.builder
      builder.responses(args.map(_(argsBuilder).build)*)

    /**
     * @param templateParameters Collection of URL template parameters.
     * @return builder
     */
    inline def templateParameters(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ParameterContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.WorkspaceApiOperationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ParameterContractArgs.builder
      builder.templateParameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.WorkspaceBackendArgs.Builder)
    /**
     * @param circuitBreaker Backend Circuit Breaker Configuration
     * @return builder
     */
    inline def circuitBreaker(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendCircuitBreakerArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceBackendArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendCircuitBreakerArgs.builder
      builder.circuitBreaker(args(argsBuilder).build)

    /**
     * @param credentials Backend Credentials Contract Properties
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendCredentialsContractArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceBackendArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendCredentialsContractArgs.builder
      builder.credentials(args(argsBuilder).build)

    inline def pool(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendBaseParametersPoolArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceBackendArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendBaseParametersPoolArgs.builder
      builder.pool(args(argsBuilder).build)

    /**
     * @param properties Backend Properties contract
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendPropertiesArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceBackendArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param proxy Backend gateway Contract Properties
     * @return builder
     */
    inline def proxy(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendProxyContractArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceBackendArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendProxyContractArgs.builder
      builder.proxy(args(argsBuilder).build)

    /**
     * @param tls Backend TLS Properties
     * @return builder
     */
    inline def tls(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendTlsPropertiesArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceBackendArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendTlsPropertiesArgs.builder
      builder.tls(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.WorkspaceCertificateArgs.Builder)
    /**
     * @param keyVault KeyVault location details of the certificate.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.KeyVaultContractCreatePropertiesArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceCertificateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.KeyVaultContractCreatePropertiesArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.WorkspaceDiagnosticArgs.Builder)
    /**
     * @param backend Diagnostic settings for incoming/outgoing HTTP messages to the Backend
     * @return builder
     */
    inline def backend(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceDiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.builder
      builder.backend(args(argsBuilder).build)

    /**
     * @param frontend Diagnostic settings for incoming/outgoing HTTP messages to the Gateway.
     * @return builder
     */
    inline def frontend(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceDiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.builder
      builder.frontend(args(argsBuilder).build)

    /**
     * @param sampling Sampling settings for Diagnostic.
     * @return builder
     */
    inline def sampling(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.SamplingSettingsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceDiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.SamplingSettingsArgs.builder
      builder.sampling(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.WorkspaceNamedValueArgs.Builder)
    /**
     * @param keyVault KeyVault location details of the namedValue.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.KeyVaultContractCreatePropertiesArgs.Builder]):
        com.pulumi.azurenative.apimanagement.WorkspaceNamedValueArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.KeyVaultContractCreatePropertiesArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.AdditionalLocationArgs.Builder)
    /**
     * @param sku SKU properties of the API Management service.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ApiManagementServiceSkuPropertiesArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.AdditionalLocationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ApiManagementServiceSkuPropertiesArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param virtualNetworkConfiguration Virtual network configuration for the location.
     * @return builder
     */
    inline def virtualNetworkConfiguration(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.VirtualNetworkConfigurationArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.AdditionalLocationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.VirtualNetworkConfigurationArgs.builder
      builder.virtualNetworkConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.ApiManagementServiceIdentityArgs.Builder)
    /**
     * @param userAssignedIdentities The list of user identities associated with the resource. The user identity
     * dictionary key references will be ARM resource ids in the form:
     * &#39;/subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/
     *     providers/Microsoft.ManagedIdentity/userAssignedIdentities/{identityName}&#39;.
     * @return builder
     */
    inline def userAssignedIdentities(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.apimanagement.inputs.UserIdentityPropertiesArgs.Builder, com.pulumi.azurenative.apimanagement.inputs.UserIdentityPropertiesArgs]]):
        com.pulumi.azurenative.apimanagement.inputs.ApiManagementServiceIdentityArgs.Builder =
      builder.userAssignedIdentities(entries(MapEntries.empty(args => args(com.pulumi.azurenative.apimanagement.inputs.UserIdentityPropertiesArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.AuthenticationSettingsContractArgs.Builder)
    /**
     * @param oAuth2 OAuth2 Authentication settings
     * @return builder
     */
    inline def oAuth2(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.OAuth2AuthenticationSettingsContractArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.AuthenticationSettingsContractArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.OAuth2AuthenticationSettingsContractArgs.builder
      builder.oAuth2(args(argsBuilder).build)

    /**
     * @param oAuth2AuthenticationSettings Collection of OAuth2 authentication settings included into this API.
     * @return builder
     */
    inline def oAuth2AuthenticationSettings(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.OAuth2AuthenticationSettingsContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.inputs.AuthenticationSettingsContractArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.OAuth2AuthenticationSettingsContractArgs.builder
      builder.oAuth2AuthenticationSettings(args.map(_(argsBuilder).build)*)

    /**
     * @param openid OpenID Connect Authentication Settings
     * @return builder
     */
    inline def openid(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.OpenIdAuthenticationSettingsContractArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.AuthenticationSettingsContractArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.OpenIdAuthenticationSettingsContractArgs.builder
      builder.openid(args(argsBuilder).build)

    /**
     * @param openidAuthenticationSettings Collection of Open ID Connect authentication settings included into this API.
     * @return builder
     */
    inline def openidAuthenticationSettings(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.OpenIdAuthenticationSettingsContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.inputs.AuthenticationSettingsContractArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.OpenIdAuthenticationSettingsContractArgs.builder
      builder.openidAuthenticationSettings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.AuthorizationProviderOAuth2SettingsArgs.Builder)
    /**
     * @param grantTypes OAuth2 settings
     * @return builder
     */
    inline def grantTypes(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.AuthorizationProviderOAuth2GrantTypesArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.AuthorizationProviderOAuth2SettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.AuthorizationProviderOAuth2GrantTypesArgs.builder
      builder.grantTypes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.BackendBaseParametersPoolArgs.Builder)
    /**
     * @param services The list of backend entities belonging to a pool.
     * @return builder
     */
    inline def services(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendPoolItemArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.inputs.BackendBaseParametersPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendPoolItemArgs.builder
      builder.services(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.BackendCircuitBreakerArgs.Builder)
    /**
     * @param rules The rules for tripping the backend.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.CircuitBreakerRuleArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.inputs.BackendCircuitBreakerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.CircuitBreakerRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.BackendConfigurationArgs.Builder)
    /**
     * @param subnet The default hostname of the data-plane gateway to which requests can be sent.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendSubnetConfigurationArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.BackendConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendSubnetConfigurationArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.BackendCredentialsContractArgs.Builder)
    /**
     * @param authorization Authorization header authentication
     * @return builder
     */
    inline def authorization(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendAuthorizationHeaderCredentialsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.BackendCredentialsContractArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendAuthorizationHeaderCredentialsArgs.builder
      builder.authorization(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.BackendPropertiesArgs.Builder)
    /**
     * @param serviceFabricCluster Backend Service Fabric Cluster Properties
     * @return builder
     */
    inline def serviceFabricCluster(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BackendServiceFabricClusterPropertiesArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.BackendPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BackendServiceFabricClusterPropertiesArgs.builder
      builder.serviceFabricCluster(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.BackendServiceFabricClusterPropertiesArgs.Builder)
    /**
     * @param serverX509Names Server X509 Certificate Names Collection
     * @return builder
     */
    inline def serverX509Names(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.X509CertificateNameArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.inputs.BackendServiceFabricClusterPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.X509CertificateNameArgs.builder
      builder.serverX509Names(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.CertificateConfigurationArgs.Builder)
    /**
     * @param certificate Certificate information.
     * @return builder
     */
    inline def certificate(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.CertificateInformationArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.CertificateConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.CertificateInformationArgs.builder
      builder.certificate(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.CircuitBreakerFailureConditionArgs.Builder)
    /**
     * @param statusCodeRanges The status code ranges which are considered as failure.
     * @return builder
     */
    inline def statusCodeRanges(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.FailureStatusCodeRangeArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.inputs.CircuitBreakerFailureConditionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.FailureStatusCodeRangeArgs.builder
      builder.statusCodeRanges(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.CircuitBreakerRuleArgs.Builder)
    /**
     * @param failureCondition The conditions for tripping the circuit breaker.
     * @return builder
     */
    inline def failureCondition(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.CircuitBreakerFailureConditionArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.CircuitBreakerRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.CircuitBreakerFailureConditionArgs.builder
      builder.failureCondition(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.DataMaskingArgs.Builder)
    /**
     * @param headers Masking settings for headers
     * @return builder
     */
    inline def headers(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.DataMaskingEntityArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.inputs.DataMaskingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.DataMaskingEntityArgs.builder
      builder.headers(args.map(_(argsBuilder).build)*)

    /**
     * @param queryParams Masking settings for Url query parameters
     * @return builder
     */
    inline def queryParams(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.DataMaskingEntityArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.inputs.DataMaskingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.DataMaskingEntityArgs.builder
      builder.queryParams(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.HostnameConfigurationArgs.Builder)
    /**
     * @param certificate Certificate information.
     * @return builder
     */
    inline def certificate(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.CertificateInformationArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.HostnameConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.CertificateInformationArgs.builder
      builder.certificate(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.HttpMessageDiagnosticArgs.Builder)
    /**
     * @param body Body logging settings.
     * @return builder
     */
    inline def body(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.BodyDiagnosticSettingsArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.HttpMessageDiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.BodyDiagnosticSettingsArgs.builder
      builder.body(args(argsBuilder).build)

    /**
     * @param dataMasking Data masking settings.
     * @return builder
     */
    inline def dataMasking(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.DataMaskingArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.HttpMessageDiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.DataMaskingArgs.builder
      builder.dataMasking(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.ParameterContractArgs.Builder)
    /**
     * @param examples Exampled defined for the parameter.
     * @return builder
     */
    inline def examples(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.apimanagement.inputs.ParameterExampleContractArgs.Builder, com.pulumi.azurenative.apimanagement.inputs.ParameterExampleContractArgs]]):
        com.pulumi.azurenative.apimanagement.inputs.ParameterContractArgs.Builder =
      builder.examples(entries(MapEntries.empty(args => args(com.pulumi.azurenative.apimanagement.inputs.ParameterExampleContractArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.Builder)
    /**
     * @param request Diagnostic settings for request.
     * @return builder
     */
    inline def request(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.HttpMessageDiagnosticArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.HttpMessageDiagnosticArgs.builder
      builder.request(args(argsBuilder).build)

    /**
     * @param response Diagnostic settings for response.
     * @return builder
     */
    inline def response(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.HttpMessageDiagnosticArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.PipelineDiagnosticSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.HttpMessageDiagnosticArgs.builder
      builder.response(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.PrivateEndpointConnectionRequestPropertiesArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.PrivateEndpointConnectionRequestPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.RemotePrivateEndpointConnectionWrapperArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.apimanagement.inputs.RemotePrivateEndpointConnectionWrapperArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.RepresentationContractArgs.Builder)
    /**
     * @param examples Exampled defined for the representation.
     * @return builder
     */
    inline def examples(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.apimanagement.inputs.ParameterExampleContractArgs.Builder, com.pulumi.azurenative.apimanagement.inputs.ParameterExampleContractArgs]]):
        com.pulumi.azurenative.apimanagement.inputs.RepresentationContractArgs.Builder =
      builder.examples(entries(MapEntries.empty(args => args(com.pulumi.azurenative.apimanagement.inputs.ParameterExampleContractArgs.builder).build)).asJava)

    /**
     * @param formParameters Collection of form parameters. Required if &#39;contentType&#39; value is either &#39;application/x-www-form-urlencoded&#39; or &#39;multipart/form-data&#39;..
     * @return builder
     */
    inline def formParameters(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ParameterContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.inputs.RepresentationContractArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ParameterContractArgs.builder
      builder.formParameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.RequestContractArgs.Builder)
    /**
     * @param headers Collection of operation request headers.
     * @return builder
     */
    inline def headers(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ParameterContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.inputs.RequestContractArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ParameterContractArgs.builder
      builder.headers(args.map(_(argsBuilder).build)*)

    /**
     * @param queryParameters Collection of operation request query parameters.
     * @return builder
     */
    inline def queryParameters(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ParameterContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.inputs.RequestContractArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ParameterContractArgs.builder
      builder.queryParameters(args.map(_(argsBuilder).build)*)

    /**
     * @param representations Collection of operation request representations.
     * @return builder
     */
    inline def representations(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.RepresentationContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.inputs.RequestContractArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.RepresentationContractArgs.builder
      builder.representations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apimanagement.inputs.ResponseContractArgs.Builder)
    /**
     * @param headers Collection of operation response headers.
     * @return builder
     */
    inline def headers(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ParameterContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.inputs.ResponseContractArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ParameterContractArgs.builder
      builder.headers(args.map(_(argsBuilder).build)*)

    /**
     * @param representations Collection of operation response representations.
     * @return builder
     */
    inline def representations(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.RepresentationContractArgs.Builder]*):
        com.pulumi.azurenative.apimanagement.inputs.ResponseContractArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apimanagement.inputs.RepresentationContractArgs.builder
      builder.representations(args.map(_(argsBuilder).build)*)
