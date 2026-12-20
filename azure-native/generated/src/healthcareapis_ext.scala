package org.ukiba.ko_pulumi
package azurenative

object healthcareapis_ext:
  extension (builder: com.pulumi.azurenative.healthcareapis.AnalyticsConnectorArgs.Builder)
    /**
     * @param dataDestinationConfiguration Data destination configuration for Analytics Connector.
     * @return builder
     */
    inline def dataDestinationConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.AnalyticsConnectorDataLakeDataDestinationArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.AnalyticsConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.AnalyticsConnectorDataLakeDataDestinationArgs.builder
      builder.dataDestinationConfiguration(args(argsBuilder).build)

    /**
     * @param dataMappingConfiguration Data mapping configuration for Analytics Connector.
     * @return builder
     */
    inline def dataMappingConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.AnalyticsConnectorFhirToParquetMappingArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.AnalyticsConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.AnalyticsConnectorFhirToParquetMappingArgs.builder
      builder.dataMappingConfiguration(args(argsBuilder).build)

    /**
     * @param dataSourceConfiguration Data source for Analytics Connector.
     * @return builder
     */
    inline def dataSourceConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.AnalyticsConnectorFhirServiceDataSourceArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.AnalyticsConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.AnalyticsConnectorFhirServiceDataSourceArgs.builder
      builder.dataSourceConfiguration(args(argsBuilder).build)

    /**
     * @param identity Setting indicating whether the service has a managed identity associated with it.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServiceManagedIdentityIdentityArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.AnalyticsConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServiceManagedIdentityIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.healthcareapis.DicomServiceArgs.Builder)
    /**
     * @param corsConfiguration Dicom Service Cors configuration.
     * @return builder
     */
    inline def corsConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.CorsConfigurationArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.DicomServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.CorsConfigurationArgs.builder
      builder.corsConfiguration(args(argsBuilder).build)

    /**
     * @param encryption The encryption settings of the DICOM service
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.DicomServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.EncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity Setting indicating whether the service has a managed identity associated with it.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServiceManagedIdentityIdentityArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.DicomServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServiceManagedIdentityIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param storageConfiguration The configuration of external storage account
     * @return builder
     */
    inline def storageConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.StorageConfigurationArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.DicomServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.StorageConfigurationArgs.builder
      builder.storageConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.healthcareapis.FhirServiceArgs.Builder)
    /**
     * @param acrConfiguration Fhir Service Azure container registry configuration.
     * @return builder
     */
    inline def acrConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.FhirServiceAcrConfigurationArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.FhirServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.FhirServiceAcrConfigurationArgs.builder
      builder.acrConfiguration(args(argsBuilder).build)

    /**
     * @param authenticationConfiguration Fhir Service authentication configuration.
     * @return builder
     */
    inline def authenticationConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.FhirServiceAuthenticationConfigurationArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.FhirServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.FhirServiceAuthenticationConfigurationArgs.builder
      builder.authenticationConfiguration(args(argsBuilder).build)

    /**
     * @param corsConfiguration Fhir Service Cors configuration.
     * @return builder
     */
    inline def corsConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.FhirServiceCorsConfigurationArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.FhirServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.FhirServiceCorsConfigurationArgs.builder
      builder.corsConfiguration(args(argsBuilder).build)

    /**
     * @param encryption The encryption settings of the FHIR service
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.FhirServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.EncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param exportConfiguration Fhir Service export configuration.
     * @return builder
     */
    inline def exportConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.FhirServiceExportConfigurationArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.FhirServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.FhirServiceExportConfigurationArgs.builder
      builder.exportConfiguration(args(argsBuilder).build)

    /**
     * @param identity Setting indicating whether the service has a managed identity associated with it.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServiceManagedIdentityIdentityArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.FhirServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServiceManagedIdentityIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param implementationGuidesConfiguration Implementation Guides configuration.
     * @return builder
     */
    inline def implementationGuidesConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ImplementationGuidesConfigurationArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.FhirServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ImplementationGuidesConfigurationArgs.builder
      builder.implementationGuidesConfiguration(args(argsBuilder).build)

    /**
     * @param importConfiguration Fhir Service import configuration.
     * @return builder
     */
    inline def importConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.FhirServiceImportConfigurationArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.FhirServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.FhirServiceImportConfigurationArgs.builder
      builder.importConfiguration(args(argsBuilder).build)

    /**
     * @param resourceVersionPolicyConfiguration Determines tracking of history for resources.
     * @return builder
     */
    inline def resourceVersionPolicyConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ResourceVersionPolicyConfigurationArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.FhirServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ResourceVersionPolicyConfigurationArgs.builder
      builder.resourceVersionPolicyConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.healthcareapis.IotConnectorArgs.Builder)
    /**
     * @param deviceMapping Device Mappings.
     * @return builder
     */
    inline def deviceMapping(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.IotMappingPropertiesArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.IotConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.IotMappingPropertiesArgs.builder
      builder.deviceMapping(args(argsBuilder).build)

    /**
     * @param identity Setting indicating whether the service has a managed identity associated with it.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServiceManagedIdentityIdentityArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.IotConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServiceManagedIdentityIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param ingestionEndpointConfiguration Source configuration.
     * @return builder
     */
    inline def ingestionEndpointConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.IotEventHubIngestionEndpointConfigurationArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.IotConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.IotEventHubIngestionEndpointConfigurationArgs.builder
      builder.ingestionEndpointConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.healthcareapis.IotConnectorFhirDestinationArgs.Builder)
    /**
     * @param fhirMapping FHIR Mappings
     * @return builder
     */
    inline def fhirMapping(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.IotMappingPropertiesArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.IotConnectorFhirDestinationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.IotMappingPropertiesArgs.builder
      builder.fhirMapping(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.healthcareapis.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.healthcareapis.ServiceArgs.Builder)
    /**
     * @param identity Setting indicating whether the service has a managed identity associated with it.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServicesResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.ServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServicesResourceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The common properties of a service.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServicesPropertiesArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.ServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServicesPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.healthcareapis.WorkspacePrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.WorkspacePrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.healthcareapis.inputs.EncryptionArgs.Builder)
    /**
     * @param customerManagedKeyEncryption The encryption settings for the customer-managed key
     * @return builder
     */
    inline def customerManagedKeyEncryption(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.EncryptionCustomerManagedKeyEncryptionArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.inputs.EncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.EncryptionCustomerManagedKeyEncryptionArgs.builder
      builder.customerManagedKeyEncryption(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.healthcareapis.inputs.FhirServiceAcrConfigurationArgs.Builder)
    /**
     * @param ociArtifacts The list of Open Container Initiative (OCI) artifacts.
     * @return builder
     */
    inline def ociArtifacts(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServiceOciArtifactEntryArgs.Builder]*):
        com.pulumi.azurenative.healthcareapis.inputs.FhirServiceAcrConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServiceOciArtifactEntryArgs.builder
      builder.ociArtifacts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.healthcareapis.inputs.FhirServiceAuthenticationConfigurationArgs.Builder)
    /**
     * @param smartIdentityProviders The array of identity provider configurations for SMART on FHIR authentication.
     * @return builder
     */
    inline def smartIdentityProviders(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.SmartIdentityProviderConfigurationArgs.Builder]*):
        com.pulumi.azurenative.healthcareapis.inputs.FhirServiceAuthenticationConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.SmartIdentityProviderConfigurationArgs.builder
      builder.smartIdentityProviders(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.healthcareapis.inputs.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.healthcareapis.inputs.ServiceAcrConfigurationInfoArgs.Builder)
    /**
     * @param ociArtifacts The list of Open Container Initiative (OCI) artifacts.
     * @return builder
     */
    inline def ociArtifacts(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServiceOciArtifactEntryArgs.Builder]*):
        com.pulumi.azurenative.healthcareapis.inputs.ServiceAcrConfigurationInfoArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServiceOciArtifactEntryArgs.builder
      builder.ociArtifacts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.healthcareapis.inputs.ServicesPropertiesArgs.Builder)
    /**
     * @param accessPolicies The access policies of the service instance.
     * @return builder
     */
    inline def accessPolicies(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServiceAccessPolicyEntryArgs.Builder]*):
        com.pulumi.azurenative.healthcareapis.inputs.ServicesPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServiceAccessPolicyEntryArgs.builder
      builder.accessPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param acrConfiguration The azure container registry settings used for convert data operation of the service instance.
     * @return builder
     */
    inline def acrConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServiceAcrConfigurationInfoArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.inputs.ServicesPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServiceAcrConfigurationInfoArgs.builder
      builder.acrConfiguration(args(argsBuilder).build)

    /**
     * @param authenticationConfiguration The authentication configuration for the service instance.
     * @return builder
     */
    inline def authenticationConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServiceAuthenticationConfigurationInfoArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.inputs.ServicesPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServiceAuthenticationConfigurationInfoArgs.builder
      builder.authenticationConfiguration(args(argsBuilder).build)

    /**
     * @param corsConfiguration The settings for the CORS configuration of the service instance.
     * @return builder
     */
    inline def corsConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServiceCorsConfigurationInfoArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.inputs.ServicesPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServiceCorsConfigurationInfoArgs.builder
      builder.corsConfiguration(args(argsBuilder).build)

    /**
     * @param cosmosDbConfiguration The settings for the Cosmos DB database backing the service.
     * @return builder
     */
    inline def cosmosDbConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServiceCosmosDbConfigurationInfoArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.inputs.ServicesPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServiceCosmosDbConfigurationInfoArgs.builder
      builder.cosmosDbConfiguration(args(argsBuilder).build)

    /**
     * @param exportConfiguration The settings for the export operation of the service instance.
     * @return builder
     */
    inline def exportConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServiceExportConfigurationInfoArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.inputs.ServicesPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServiceExportConfigurationInfoArgs.builder
      builder.exportConfiguration(args(argsBuilder).build)

    /**
     * @param importConfiguration The settings for the import operation of the service instance.
     * @return builder
     */
    inline def importConfiguration(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.ServiceImportConfigurationInfoArgs.Builder]):
        com.pulumi.azurenative.healthcareapis.inputs.ServicesPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.ServiceImportConfigurationInfoArgs.builder
      builder.importConfiguration(args(argsBuilder).build)

    /**
     * @param privateEndpointConnections The list of private endpoint connections that are set up for this resource.
     * @return builder
     */
    inline def privateEndpointConnections(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.PrivateEndpointConnectionArgs.Builder]*):
        com.pulumi.azurenative.healthcareapis.inputs.ServicesPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.PrivateEndpointConnectionArgs.builder
      builder.privateEndpointConnections(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.healthcareapis.inputs.SmartIdentityProviderConfigurationArgs.Builder)
    /**
     * @param applications The array of identity provider applications for SMART on FHIR authentication.
     * @return builder
     */
    inline def applications(args: Endofunction[com.pulumi.azurenative.healthcareapis.inputs.SmartIdentityProviderApplicationArgs.Builder]*):
        com.pulumi.azurenative.healthcareapis.inputs.SmartIdentityProviderConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.healthcareapis.inputs.SmartIdentityProviderApplicationArgs.builder
      builder.applications(args.map(_(argsBuilder).build)*)
