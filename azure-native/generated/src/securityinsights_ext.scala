package org.ukiba.ko_pulumi
package azurenative

object securityinsights_ext:
  extension (builder: com.pulumi.azurenative.securityinsights.AADDataConnectorArgs.Builder)
    /**
     * @param dataTypes The available data types for the connector.
     * @return builder
     */
    inline def dataTypes(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AlertsDataTypeOfDataConnectorArgs.Builder]):
        com.pulumi.azurenative.securityinsights.AADDataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AlertsDataTypeOfDataConnectorArgs.builder
      builder.dataTypes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.AATPDataConnectorArgs.Builder)
    /**
     * @param dataTypes The available data types for the connector.
     * @return builder
     */
    inline def dataTypes(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AlertsDataTypeOfDataConnectorArgs.Builder]):
        com.pulumi.azurenative.securityinsights.AATPDataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AlertsDataTypeOfDataConnectorArgs.builder
      builder.dataTypes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.ASCDataConnectorArgs.Builder)
    /**
     * @param dataTypes The available data types for the connector.
     * @return builder
     */
    inline def dataTypes(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AlertsDataTypeOfDataConnectorArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ASCDataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AlertsDataTypeOfDataConnectorArgs.builder
      builder.dataTypes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.ActivityCustomEntityQueryArgs.Builder)
    /**
     * @param queryDefinitions The Activity query definitions
     * @return builder
     */
    inline def queryDefinitions(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ActivityEntityQueriesPropertiesQueryDefinitionsArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ActivityCustomEntityQueryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ActivityEntityQueriesPropertiesQueryDefinitionsArgs.builder
      builder.queryDefinitions(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.AnomalySecurityMLAnalyticsSettingsArgs.Builder)
    /**
     * @param requiredDataConnectors The required data sources for this SecurityMLAnalyticsSettings
     * @return builder
     */
    inline def requiredDataConnectors(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.SecurityMLAnalyticsSettingsDataSourceArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.AnomalySecurityMLAnalyticsSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.SecurityMLAnalyticsSettingsDataSourceArgs.builder
      builder.requiredDataConnectors(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.securityinsights.AutomationRuleArgs.Builder)
    /**
     * @param triggeringLogic Describes automation rule triggering logic.
     * @return builder
     */
    inline def triggeringLogic(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AutomationRuleTriggeringLogicArgs.Builder]):
        com.pulumi.azurenative.securityinsights.AutomationRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AutomationRuleTriggeringLogicArgs.builder
      builder.triggeringLogic(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.AwsCloudTrailDataConnectorArgs.Builder)
    /**
     * @param dataTypes The available data types for the connector.
     * @return builder
     */
    inline def dataTypes(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AwsCloudTrailDataConnectorDataTypesArgs.Builder]):
        com.pulumi.azurenative.securityinsights.AwsCloudTrailDataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AwsCloudTrailDataConnectorDataTypesArgs.builder
      builder.dataTypes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.BookmarkArgs.Builder)
    /**
     * @param createdBy Describes a user that created the bookmark
     * @return builder
     */
    inline def createdBy(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.UserInfoArgs.Builder]):
        com.pulumi.azurenative.securityinsights.BookmarkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.UserInfoArgs.builder
      builder.createdBy(args(argsBuilder).build)

    /**
     * @param incidentInfo Describes an incident that relates to bookmark
     * @return builder
     */
    inline def incidentInfo(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.IncidentInfoArgs.Builder]):
        com.pulumi.azurenative.securityinsights.BookmarkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.IncidentInfoArgs.builder
      builder.incidentInfo(args(argsBuilder).build)

    /**
     * @param updatedBy Describes a user that updated the bookmark
     * @return builder
     */
    inline def updatedBy(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.UserInfoArgs.Builder]):
        com.pulumi.azurenative.securityinsights.BookmarkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.UserInfoArgs.builder
      builder.updatedBy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.ContentPackageArgs.Builder)
    /**
     * @param author The author of the package
     * @return builder
     */
    inline def author(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataAuthorArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ContentPackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataAuthorArgs.builder
      builder.author(args(argsBuilder).build)

    /**
     * @param categories The categories of the package
     * @return builder
     */
    inline def categories(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataCategoriesArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ContentPackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataCategoriesArgs.builder
      builder.categories(args(argsBuilder).build)

    /**
     * @param dependencies The support tier of the package
     * @return builder
     */
    inline def dependencies(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataDependenciesArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ContentPackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataDependenciesArgs.builder
      builder.dependencies(args(argsBuilder).build)

    /**
     * @param source The source of the package
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataSourceArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ContentPackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataSourceArgs.builder
      builder.source(args(argsBuilder).build)

    /**
     * @param support The support tier of the package
     * @return builder
     */
    inline def support(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataSupportArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ContentPackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataSupportArgs.builder
      builder.support(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.ContentTemplateArgs.Builder)
    /**
     * @param author The creator of the content item.
     * @return builder
     */
    inline def author(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataAuthorArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ContentTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataAuthorArgs.builder
      builder.author(args(argsBuilder).build)

    /**
     * @param categories Categories for the item
     * @return builder
     */
    inline def categories(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataCategoriesArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ContentTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataCategoriesArgs.builder
      builder.categories(args(argsBuilder).build)

    /**
     * @param dependencies Dependencies for the content item, what other content items it requires to work.  Can describe more complex dependencies using a recursive/nested structure. For a single dependency an id/kind/version can be supplied or operator/criteria for complex formats.
     * @return builder
     */
    inline def dependencies(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataDependenciesArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ContentTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataDependenciesArgs.builder
      builder.dependencies(args(argsBuilder).build)

    /**
     * @param source Source of the content.  This is where/how it was created.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataSourceArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ContentTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataSourceArgs.builder
      builder.source(args(argsBuilder).build)

    /**
     * @param support Support information for the template - type, name, contact information
     * @return builder
     */
    inline def support(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataSupportArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ContentTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataSupportArgs.builder
      builder.support(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.CustomizableConnectorDefinitionArgs.Builder)
    /**
     * @param connectionsConfig The UiConfig for &#39;Customizable&#39; connector definition kind.
     * @return builder
     */
    inline def connectionsConfig(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.CustomizableConnectionsConfigArgs.Builder]):
        com.pulumi.azurenative.securityinsights.CustomizableConnectorDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.CustomizableConnectionsConfigArgs.builder
      builder.connectionsConfig(args(argsBuilder).build)

    /**
     * @param connectorUiConfig The UiConfig for &#39;Customizable&#39; connector definition kind.
     * @return builder
     */
    inline def connectorUiConfig(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.CustomizableConnectorUiConfigArgs.Builder]):
        com.pulumi.azurenative.securityinsights.CustomizableConnectorDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.CustomizableConnectorUiConfigArgs.builder
      builder.connectorUiConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.FileImportArgs.Builder)
    /**
     * @param importFile Represents the imported file.
     * @return builder
     */
    inline def importFile(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.FileMetadataArgs.Builder]):
        com.pulumi.azurenative.securityinsights.FileImportArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.FileMetadataArgs.builder
      builder.importFile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.HuntArgs.Builder)
    /**
     * @param owner Describes a user that the hunt is assigned to
     * @return builder
     */
    inline def owner(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.HuntOwnerArgs.Builder]):
        com.pulumi.azurenative.securityinsights.HuntArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.HuntOwnerArgs.builder
      builder.owner(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.IncidentArgs.Builder)
    /**
     * @param labels List of labels relevant to this incident
     * @return builder
     */
    inline def labels(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.IncidentLabelArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.IncidentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.IncidentLabelArgs.builder
      builder.labels(args.map(_(argsBuilder).build)*)

    /**
     * @param owner Describes a user that the incident is assigned to
     * @return builder
     */
    inline def owner(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.IncidentOwnerInfoArgs.Builder]):
        com.pulumi.azurenative.securityinsights.IncidentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.IncidentOwnerInfoArgs.builder
      builder.owner(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.IncidentTaskArgs.Builder)
    /**
     * @param createdBy Information on the client (user or application) that made some action
     * @return builder
     */
    inline def createdBy(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ClientInfoArgs.Builder]):
        com.pulumi.azurenative.securityinsights.IncidentTaskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ClientInfoArgs.builder
      builder.createdBy(args(argsBuilder).build)

    /**
     * @param lastModifiedBy Information on the client (user or application) that made some action
     * @return builder
     */
    inline def lastModifiedBy(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ClientInfoArgs.Builder]):
        com.pulumi.azurenative.securityinsights.IncidentTaskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ClientInfoArgs.builder
      builder.lastModifiedBy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.MCASDataConnectorArgs.Builder)
    /**
     * @param dataTypes The available data types for the connector.
     * @return builder
     */
    inline def dataTypes(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MCASDataConnectorDataTypesArgs.Builder]):
        com.pulumi.azurenative.securityinsights.MCASDataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MCASDataConnectorDataTypesArgs.builder
      builder.dataTypes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.MDATPDataConnectorArgs.Builder)
    /**
     * @param dataTypes The available data types for the connector.
     * @return builder
     */
    inline def dataTypes(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AlertsDataTypeOfDataConnectorArgs.Builder]):
        com.pulumi.azurenative.securityinsights.MDATPDataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AlertsDataTypeOfDataConnectorArgs.builder
      builder.dataTypes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.MSTIDataConnectorArgs.Builder)
    /**
     * @param dataTypes The available data types for the connector.
     * @return builder
     */
    inline def dataTypes(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MSTIDataConnectorDataTypesArgs.Builder]):
        com.pulumi.azurenative.securityinsights.MSTIDataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MSTIDataConnectorDataTypesArgs.builder
      builder.dataTypes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.MetadataArgs.Builder)
    /**
     * @param author The creator of the content item.
     * @return builder
     */
    inline def author(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataAuthorArgs.Builder]):
        com.pulumi.azurenative.securityinsights.MetadataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataAuthorArgs.builder
      builder.author(args(argsBuilder).build)

    /**
     * @param categories Categories for the solution content item
     * @return builder
     */
    inline def categories(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataCategoriesArgs.Builder]):
        com.pulumi.azurenative.securityinsights.MetadataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataCategoriesArgs.builder
      builder.categories(args(argsBuilder).build)

    /**
     * @param dependencies Dependencies for the content item, what other content items it requires to work.  Can describe more complex dependencies using a recursive/nested structure. For a single dependency an id/kind/version can be supplied or operator/criteria for complex formats.
     * @return builder
     */
    inline def dependencies(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataDependenciesArgs.Builder]):
        com.pulumi.azurenative.securityinsights.MetadataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataDependenciesArgs.builder
      builder.dependencies(args(argsBuilder).build)

    /**
     * @param source Source of the content.  This is where/how it was created.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataSourceArgs.Builder]):
        com.pulumi.azurenative.securityinsights.MetadataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataSourceArgs.builder
      builder.source(args(argsBuilder).build)

    /**
     * @param support Support information for the metadata - type, name, contact information
     * @return builder
     */
    inline def support(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataSupportArgs.Builder]):
        com.pulumi.azurenative.securityinsights.MetadataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataSupportArgs.builder
      builder.support(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.OfficeDataConnectorArgs.Builder)
    /**
     * @param dataTypes The available data types for the connector.
     * @return builder
     */
    inline def dataTypes(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.OfficeDataConnectorDataTypesArgs.Builder]):
        com.pulumi.azurenative.securityinsights.OfficeDataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.OfficeDataConnectorDataTypesArgs.builder
      builder.dataTypes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.PremiumMicrosoftDefenderForThreatIntelligenceArgs.Builder)
    /**
     * @param dataTypes The available data types for the connector.
     * @return builder
     */
    inline def dataTypes(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.PremiumMdtiDataConnectorDataTypesArgs.Builder]):
        com.pulumi.azurenative.securityinsights.PremiumMicrosoftDefenderForThreatIntelligenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.PremiumMdtiDataConnectorDataTypesArgs.builder
      builder.dataTypes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.RestApiPollerDataConnectorArgs.Builder)
    /**
     * @param dcrConfig The DCR related properties.
     * @return builder
     */
    inline def dcrConfig(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.DCRConfigurationArgs.Builder]):
        com.pulumi.azurenative.securityinsights.RestApiPollerDataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.DCRConfigurationArgs.builder
      builder.dcrConfig(args(argsBuilder).build)

    /**
     * @param paging The paging configuration.
     * @return builder
     */
    inline def paging(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.RestApiPollerRequestPagingConfigArgs.Builder]):
        com.pulumi.azurenative.securityinsights.RestApiPollerDataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.RestApiPollerRequestPagingConfigArgs.builder
      builder.paging(args(argsBuilder).build)

    /**
     * @param request The request configuration.
     * @return builder
     */
    inline def request(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.RestApiPollerRequestConfigArgs.Builder]):
        com.pulumi.azurenative.securityinsights.RestApiPollerDataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.RestApiPollerRequestConfigArgs.builder
      builder.request(args(argsBuilder).build)

    /**
     * @param response The response configuration.
     * @return builder
     */
    inline def response(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.CcpResponseConfigArgs.Builder]):
        com.pulumi.azurenative.securityinsights.RestApiPollerDataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.CcpResponseConfigArgs.builder
      builder.response(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.ScheduledAlertRuleArgs.Builder)
    /**
     * @param alertDetailsOverride The alert details override settings
     * @return builder
     */
    inline def alertDetailsOverride(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AlertDetailsOverrideArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ScheduledAlertRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AlertDetailsOverrideArgs.builder
      builder.alertDetailsOverride(args(argsBuilder).build)

    /**
     * @param entityMappings Array of the entity mappings of the alert rule
     * @return builder
     */
    inline def entityMappings(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.EntityMappingArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.ScheduledAlertRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.EntityMappingArgs.builder
      builder.entityMappings(args.map(_(argsBuilder).build)*)

    /**
     * @param eventGroupingSettings The event grouping settings.
     * @return builder
     */
    inline def eventGroupingSettings(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.EventGroupingSettingsArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ScheduledAlertRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.EventGroupingSettingsArgs.builder
      builder.eventGroupingSettings(args(argsBuilder).build)

    /**
     * @param incidentConfiguration The settings of the incidents that created from alerts triggered by this analytics rule
     * @return builder
     */
    inline def incidentConfiguration(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.IncidentConfigurationArgs.Builder]):
        com.pulumi.azurenative.securityinsights.ScheduledAlertRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.IncidentConfigurationArgs.builder
      builder.incidentConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.SourceControlArgs.Builder)
    /**
     * @param repository Repository metadata.
     * @return builder
     */
    inline def repository(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.RepositoryArgs.Builder]):
        com.pulumi.azurenative.securityinsights.SourceControlArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.RepositoryArgs.builder
      builder.repository(args(argsBuilder).build)

    /**
     * @param repositoryAccess Repository access credentials. This is write-only object and it never returns back to a user.
     * @return builder
     */
    inline def repositoryAccess(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.RepositoryAccessArgs.Builder]):
        com.pulumi.azurenative.securityinsights.SourceControlArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.RepositoryAccessArgs.builder
      builder.repositoryAccess(args(argsBuilder).build)

    /**
     * @param repositoryResourceInfo Information regarding the resources created in user&#39;s repository.
     * @return builder
     */
    inline def repositoryResourceInfo(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.RepositoryResourceInfoArgs.Builder]):
        com.pulumi.azurenative.securityinsights.SourceControlArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.RepositoryResourceInfoArgs.builder
      builder.repositoryResourceInfo(args(argsBuilder).build)

    /**
     * @param servicePrincipal Service principal metadata.
     * @return builder
     */
    inline def servicePrincipal(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ServicePrincipalArgs.Builder]):
        com.pulumi.azurenative.securityinsights.SourceControlArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ServicePrincipalArgs.builder
      builder.servicePrincipal(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.TIDataConnectorArgs.Builder)
    /**
     * @param dataTypes The available data types for the connector.
     * @return builder
     */
    inline def dataTypes(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.TIDataConnectorDataTypesArgs.Builder]):
        com.pulumi.azurenative.securityinsights.TIDataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.TIDataConnectorDataTypesArgs.builder
      builder.dataTypes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.ThreatIntelligenceIndicatorArgs.Builder)
    /**
     * @param externalReferences External References
     * @return builder
     */
    inline def externalReferences(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ThreatIntelligenceExternalReferenceArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.ThreatIntelligenceIndicatorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ThreatIntelligenceExternalReferenceArgs.builder
      builder.externalReferences(args.map(_(argsBuilder).build)*)

    /**
     * @param granularMarkings Granular Markings
     * @return builder
     */
    inline def granularMarkings(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ThreatIntelligenceGranularMarkingModelArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.ThreatIntelligenceIndicatorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ThreatIntelligenceGranularMarkingModelArgs.builder
      builder.granularMarkings(args.map(_(argsBuilder).build)*)

    /**
     * @param killChainPhases Kill chain phases
     * @return builder
     */
    inline def killChainPhases(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ThreatIntelligenceKillChainPhaseArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.ThreatIntelligenceIndicatorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ThreatIntelligenceKillChainPhaseArgs.builder
      builder.killChainPhases(args.map(_(argsBuilder).build)*)

    /**
     * @param parsedPattern Parsed patterns
     * @return builder
     */
    inline def parsedPattern(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ThreatIntelligenceParsedPatternArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.ThreatIntelligenceIndicatorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ThreatIntelligenceParsedPatternArgs.builder
      builder.parsedPattern(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.securityinsights.WatchlistArgs.Builder)
    /**
     * @param createdBy Describes a user that created the watchlist
     * @return builder
     */
    inline def createdBy(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.WatchlistUserInfoArgs.Builder]):
        com.pulumi.azurenative.securityinsights.WatchlistArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.WatchlistUserInfoArgs.builder
      builder.createdBy(args(argsBuilder).build)

    /**
     * @param updatedBy Describes a user that updated the watchlist
     * @return builder
     */
    inline def updatedBy(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.WatchlistUserInfoArgs.Builder]):
        com.pulumi.azurenative.securityinsights.WatchlistArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.WatchlistUserInfoArgs.builder
      builder.updatedBy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.WatchlistItemArgs.Builder)
    /**
     * @param createdBy Describes a user that created the watchlist item
     * @return builder
     */
    inline def createdBy(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.WatchlistUserInfoArgs.Builder]):
        com.pulumi.azurenative.securityinsights.WatchlistItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.WatchlistUserInfoArgs.builder
      builder.createdBy(args(argsBuilder).build)

    /**
     * @param updatedBy Describes a user that updated the watchlist item
     * @return builder
     */
    inline def updatedBy(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.WatchlistUserInfoArgs.Builder]):
        com.pulumi.azurenative.securityinsights.WatchlistItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.WatchlistUserInfoArgs.builder
      builder.updatedBy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.WorkspaceManagerAssignmentArgs.Builder)
    /**
     * @param items List of resources included in this workspace manager assignment
     * @return builder
     */
    inline def items(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AssignmentItemArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.WorkspaceManagerAssignmentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AssignmentItemArgs.builder
      builder.items(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.AlertDetailsOverrideArgs.Builder)
    /**
     * @param alertDynamicProperties List of additional dynamic properties to override
     * @return builder
     */
    inline def alertDynamicProperties(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AlertPropertyMappingArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.inputs.AlertDetailsOverrideArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AlertPropertyMappingArgs.builder
      builder.alertDynamicProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.AlertsDataTypeOfDataConnectorArgs.Builder)
    /**
     * @param alerts Alerts data type connection.
     * @return builder
     */
    inline def alerts(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.DataConnectorDataTypeCommonArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.AlertsDataTypeOfDataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.DataConnectorDataTypeCommonArgs.builder
      builder.alerts(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.AutomationRuleAddIncidentTaskActionArgs.Builder)
    /**
     * @param actionConfiguration Describes an automation rule action to add a task to an incident.
     * @return builder
     */
    inline def actionConfiguration(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AddIncidentTaskActionPropertiesArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.AutomationRuleAddIncidentTaskActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AddIncidentTaskActionPropertiesArgs.builder
      builder.actionConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.AutomationRuleModifyPropertiesActionArgs.Builder)
    inline def actionConfiguration(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.IncidentPropertiesActionArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.AutomationRuleModifyPropertiesActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.IncidentPropertiesActionArgs.builder
      builder.actionConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.AutomationRuleRunPlaybookActionArgs.Builder)
    inline def actionConfiguration(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.PlaybookActionPropertiesArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.AutomationRuleRunPlaybookActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.PlaybookActionPropertiesArgs.builder
      builder.actionConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.AwsCloudTrailDataConnectorDataTypesArgs.Builder)
    /**
     * @param logs Logs data type.
     * @return builder
     */
    inline def logs(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AwsCloudTrailDataConnectorDataTypesLogsArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.AwsCloudTrailDataConnectorDataTypesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AwsCloudTrailDataConnectorDataTypesLogsArgs.builder
      builder.logs(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.BooleanConditionPropertiesArgs.Builder)
    /**
     * @param conditionProperties Describes an automation rule condition with boolean operators.
     * @return builder
     */
    inline def conditionProperties(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AutomationRuleBooleanConditionArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.BooleanConditionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AutomationRuleBooleanConditionArgs.builder
      builder.conditionProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.ConnectorDefinitionsPermissionsArgs.Builder)
    /**
     * @param customs Gets or sets the customs permissions required for the user to create connections.
     * @return builder
     */
    inline def customs(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.CustomPermissionDetailsArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.inputs.ConnectorDefinitionsPermissionsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.CustomPermissionDetailsArgs.builder
      builder.customs(args.map(_(argsBuilder).build)*)

    /**
     * @param resourceProvider Gets or sets the resource provider permissions required for the user to create connections.
     * @return builder
     */
    inline def resourceProvider(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ConnectorDefinitionsResourceProviderArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.inputs.ConnectorDefinitionsPermissionsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ConnectorDefinitionsResourceProviderArgs.builder
      builder.resourceProvider(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.ConnectorDefinitionsResourceProviderArgs.Builder)
    /**
     * @param requiredPermissions Required permissions for the connector resource provider that define in ResourceProviders.
     * For more information about the permissions see &lt;see href=&#34;https://docs.microsoft.com/en-us/azure/role-based-access-control/role-definitions#actions-format&#34;&gt;here&lt;/see&gt;.
     * @return builder
     */
    inline def requiredPermissions(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ResourceProviderRequiredPermissionsArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.ConnectorDefinitionsResourceProviderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ResourceProviderRequiredPermissionsArgs.builder
      builder.requiredPermissions(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.CustomizableConnectorUiConfigArgs.Builder)
    /**
     * @param availability The exposure status of the connector to the customers.
     * @return builder
     */
    inline def availability(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ConnectorDefinitionsAvailabilityArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.CustomizableConnectorUiConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ConnectorDefinitionsAvailabilityArgs.builder
      builder.availability(args(argsBuilder).build)

    /**
     * @param connectivityCriteria Gets or sets the way the connector checks whether the connector is connected.
     * @return builder
     */
    inline def connectivityCriteria(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ConnectivityCriterionArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.inputs.CustomizableConnectorUiConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ConnectivityCriterionArgs.builder
      builder.connectivityCriteria(args.map(_(argsBuilder).build)*)

    /**
     * @param dataTypes Gets or sets the data types to check for last data received.
     * @return builder
     */
    inline def dataTypes(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ConnectorDataTypeArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.inputs.CustomizableConnectorUiConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ConnectorDataTypeArgs.builder
      builder.dataTypes(args.map(_(argsBuilder).build)*)

    /**
     * @param graphQueries Gets or sets the graph queries to show the current data volume over time.
     * @return builder
     */
    inline def graphQueries(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GraphQueryArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.inputs.CustomizableConnectorUiConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GraphQueryArgs.builder
      builder.graphQueries(args.map(_(argsBuilder).build)*)

    /**
     * @param instructionSteps Gets or sets the instruction steps to enable the connector.
     * @return builder
     */
    inline def instructionSteps(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.InstructionStepArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.inputs.CustomizableConnectorUiConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.InstructionStepArgs.builder
      builder.instructionSteps(args.map(_(argsBuilder).build)*)

    /**
     * @param permissions The required Permissions for the connector.
     * @return builder
     */
    inline def permissions(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ConnectorDefinitionsPermissionsArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.CustomizableConnectorUiConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ConnectorDefinitionsPermissionsArgs.builder
      builder.permissions(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.EntityMappingArgs.Builder)
    /**
     * @param fieldMappings array of field mappings for the given entity mapping
     * @return builder
     */
    inline def fieldMappings(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.FieldMappingArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.inputs.EntityMappingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.FieldMappingArgs.builder
      builder.fieldMappings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.IncidentConfigurationArgs.Builder)
    /**
     * @param groupingConfiguration Set how the alerts that are triggered by this analytics rule, are grouped into incidents
     * @return builder
     */
    inline def groupingConfiguration(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GroupingConfigurationArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.IncidentConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GroupingConfigurationArgs.builder
      builder.groupingConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.IncidentPropertiesActionArgs.Builder)
    /**
     * @param labels List of labels to add to the incident.
     * @return builder
     */
    inline def labels(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.IncidentLabelArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.inputs.IncidentPropertiesActionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.IncidentLabelArgs.builder
      builder.labels(args.map(_(argsBuilder).build)*)

    /**
     * @param owner Information on the user an incident is assigned to
     * @return builder
     */
    inline def owner(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.IncidentOwnerInfoArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.IncidentPropertiesActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.IncidentOwnerInfoArgs.builder
      builder.owner(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.InstructionStepArgs.Builder)
    /**
     * @param innerSteps Gets or sets the inner instruction steps details.
     * For Example: instruction step 1 might contain inner instruction steps: [instruction step 1.1, instruction step 1.2].
     * @return builder
     */
    inline def innerSteps(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.InstructionStepArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.inputs.InstructionStepArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.InstructionStepArgs.builder
      builder.innerSteps(args.map(_(argsBuilder).build)*)

    /**
     * @param instructions Gets or sets the instruction step details.
     * @return builder
     */
    inline def instructions(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.InstructionStepDetailsArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.inputs.InstructionStepArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.InstructionStepDetailsArgs.builder
      builder.instructions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.MCASDataConnectorDataTypesArgs.Builder)
    /**
     * @param alerts Alerts data type connection.
     * @return builder
     */
    inline def alerts(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.DataConnectorDataTypeCommonArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.MCASDataConnectorDataTypesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.DataConnectorDataTypeCommonArgs.builder
      builder.alerts(args(argsBuilder).build)

    /**
     * @param discoveryLogs Discovery log data type connection.
     * @return builder
     */
    inline def discoveryLogs(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.DataConnectorDataTypeCommonArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.MCASDataConnectorDataTypesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.DataConnectorDataTypeCommonArgs.builder
      builder.discoveryLogs(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.MSTIDataConnectorDataTypesArgs.Builder)
    /**
     * @param microsoftEmergingThreatFeed Data type for Microsoft Threat Intelligence data connector.
     * @return builder
     */
    inline def microsoftEmergingThreatFeed(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MSTIDataConnectorDataTypesMicrosoftEmergingThreatFeedArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.MSTIDataConnectorDataTypesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MSTIDataConnectorDataTypesMicrosoftEmergingThreatFeedArgs.builder
      builder.microsoftEmergingThreatFeed(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.MetadataDependenciesArgs.Builder)
    /**
     * @param criteria This is the list of dependencies we must fulfill, according to the AND/OR operator
     * @return builder
     */
    inline def criteria(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.MetadataDependenciesArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.inputs.MetadataDependenciesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.MetadataDependenciesArgs.builder
      builder.criteria(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.OfficeDataConnectorDataTypesArgs.Builder)
    /**
     * @param exchange Exchange data type connection.
     * @return builder
     */
    inline def exchange(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.OfficeDataConnectorDataTypesExchangeArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.OfficeDataConnectorDataTypesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.OfficeDataConnectorDataTypesExchangeArgs.builder
      builder.exchange(args(argsBuilder).build)

    /**
     * @param sharePoint SharePoint data type connection.
     * @return builder
     */
    inline def sharePoint(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.OfficeDataConnectorDataTypesSharePointArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.OfficeDataConnectorDataTypesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.OfficeDataConnectorDataTypesSharePointArgs.builder
      builder.sharePoint(args(argsBuilder).build)

    /**
     * @param teams Teams data type connection.
     * @return builder
     */
    inline def teams(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.OfficeDataConnectorDataTypesTeamsArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.OfficeDataConnectorDataTypesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.OfficeDataConnectorDataTypesTeamsArgs.builder
      builder.teams(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.PremiumMdtiDataConnectorDataTypesArgs.Builder)
    /**
     * @param connector Data type for Microsoft Defender for Threat Intelligence Premium data connector.
     * @return builder
     */
    inline def connector(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.PremiumMdtiDataConnectorDataTypesConnectorArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.PremiumMdtiDataConnectorDataTypesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.PremiumMdtiDataConnectorDataTypesConnectorArgs.builder
      builder.connector(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.PropertyArrayChangedConditionPropertiesArgs.Builder)
    inline def conditionProperties(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AutomationRulePropertyArrayChangedValuesConditionArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.PropertyArrayChangedConditionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AutomationRulePropertyArrayChangedValuesConditionArgs.builder
      builder.conditionProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.PropertyArrayConditionPropertiesArgs.Builder)
    /**
     * @param conditionProperties Describes an automation rule condition on array properties.
     * @return builder
     */
    inline def conditionProperties(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AutomationRulePropertyArrayValuesConditionArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.PropertyArrayConditionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AutomationRulePropertyArrayValuesConditionArgs.builder
      builder.conditionProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.PropertyChangedConditionPropertiesArgs.Builder)
    inline def conditionProperties(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AutomationRulePropertyValuesChangedConditionArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.PropertyChangedConditionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AutomationRulePropertyValuesChangedConditionArgs.builder
      builder.conditionProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.PropertyConditionPropertiesArgs.Builder)
    inline def conditionProperties(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.AutomationRulePropertyValuesConditionArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.PropertyConditionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.AutomationRulePropertyValuesConditionArgs.builder
      builder.conditionProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.RepositoryResourceInfoArgs.Builder)
    /**
     * @param webhook The webhook object created for the source-control.
     * @return builder
     */
    inline def webhook(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.WebhookArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.RepositoryResourceInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.WebhookArgs.builder
      builder.webhook(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.TIDataConnectorDataTypesArgs.Builder)
    /**
     * @param indicators Data type for indicators connection.
     * @return builder
     */
    inline def indicators(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.TIDataConnectorDataTypesIndicatorsArgs.Builder]):
        com.pulumi.azurenative.securityinsights.inputs.TIDataConnectorDataTypesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.TIDataConnectorDataTypesIndicatorsArgs.builder
      builder.indicators(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.securityinsights.inputs.ThreatIntelligenceParsedPatternArgs.Builder)
    /**
     * @param patternTypeValues Pattern type keys
     * @return builder
     */
    inline def patternTypeValues(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ThreatIntelligenceParsedPatternTypeValueArgs.Builder]*):
        com.pulumi.azurenative.securityinsights.inputs.ThreatIntelligenceParsedPatternArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ThreatIntelligenceParsedPatternTypeValueArgs.builder
      builder.patternTypeValues(args.map(_(argsBuilder).build)*)
