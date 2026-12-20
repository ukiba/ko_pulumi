package org.ukiba.ko_pulumi
package azurenative

object synapse_ext:
  extension (builder: com.pulumi.azurenative.synapse.BigDataPoolArgs.Builder)
    /**
     * @param autoPause Auto-pausing properties
     * @return builder
     */
    inline def autoPause(args: Endofunction[com.pulumi.azurenative.synapse.inputs.AutoPausePropertiesArgs.Builder]):
        com.pulumi.azurenative.synapse.BigDataPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.AutoPausePropertiesArgs.builder
      builder.autoPause(args(argsBuilder).build)

    /**
     * @param autoScale Auto-scaling properties
     * @return builder
     */
    inline def autoScale(args: Endofunction[com.pulumi.azurenative.synapse.inputs.AutoScalePropertiesArgs.Builder]):
        com.pulumi.azurenative.synapse.BigDataPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.AutoScalePropertiesArgs.builder
      builder.autoScale(args(argsBuilder).build)

    /**
     * @param customLibraries List of custom libraries/packages associated with the spark pool.
     * @return builder
     */
    inline def customLibraries(args: Endofunction[com.pulumi.azurenative.synapse.inputs.LibraryInfoArgs.Builder]*):
        com.pulumi.azurenative.synapse.BigDataPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.synapse.inputs.LibraryInfoArgs.builder
      builder.customLibraries(args.map(_(argsBuilder).build)*)

    /**
     * @param dynamicExecutorAllocation Dynamic Executor Allocation
     * @return builder
     */
    inline def dynamicExecutorAllocation(args: Endofunction[com.pulumi.azurenative.synapse.inputs.DynamicExecutorAllocationArgs.Builder]):
        com.pulumi.azurenative.synapse.BigDataPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.DynamicExecutorAllocationArgs.builder
      builder.dynamicExecutorAllocation(args(argsBuilder).build)

    /**
     * @param libraryRequirements Library version requirements
     * @return builder
     */
    inline def libraryRequirements(args: Endofunction[com.pulumi.azurenative.synapse.inputs.LibraryRequirementsArgs.Builder]):
        com.pulumi.azurenative.synapse.BigDataPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.LibraryRequirementsArgs.builder
      builder.libraryRequirements(args(argsBuilder).build)

    /**
     * @param sparkConfigProperties Spark configuration file to specify additional properties
     * @return builder
     */
    inline def sparkConfigProperties(args: Endofunction[com.pulumi.azurenative.synapse.inputs.SparkConfigPropertiesArgs.Builder]):
        com.pulumi.azurenative.synapse.BigDataPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.SparkConfigPropertiesArgs.builder
      builder.sparkConfigProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.KustoPoolArgs.Builder)
    /**
     * @param optimizedAutoscale Optimized auto scale definition.
     * @return builder
     */
    inline def optimizedAutoscale(args: Endofunction[com.pulumi.azurenative.synapse.inputs.OptimizedAutoscaleArgs.Builder]):
        com.pulumi.azurenative.synapse.KustoPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.OptimizedAutoscaleArgs.builder
      builder.optimizedAutoscale(args(argsBuilder).build)

    /**
     * @param sku The SKU of the kusto pool.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.synapse.inputs.AzureSkuArgs.Builder]):
        com.pulumi.azurenative.synapse.KustoPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.AzureSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.KustoPoolAttachedDatabaseConfigurationArgs.Builder)
    /**
     * @param tableLevelSharingProperties Table level sharing specifications
     * @return builder
     */
    inline def tableLevelSharingProperties(args: Endofunction[com.pulumi.azurenative.synapse.inputs.TableLevelSharingPropertiesArgs.Builder]):
        com.pulumi.azurenative.synapse.KustoPoolAttachedDatabaseConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.TableLevelSharingPropertiesArgs.builder
      builder.tableLevelSharingProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState Connection state of the private endpoint connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.synapse.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.synapse.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.SqlPoolArgs.Builder)
    /**
     * @param sku SQL pool SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.synapse.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.synapse.SqlPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.SqlPoolVulnerabilityAssessmentArgs.Builder)
    /**
     * @param recurringScans The recurring scans settings
     * @return builder
     */
    inline def recurringScans(args: Endofunction[com.pulumi.azurenative.synapse.inputs.VulnerabilityAssessmentRecurringScansPropertiesArgs.Builder]):
        com.pulumi.azurenative.synapse.SqlPoolVulnerabilityAssessmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.VulnerabilityAssessmentRecurringScansPropertiesArgs.builder
      builder.recurringScans(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.SqlPoolVulnerabilityAssessmentRuleBaselineArgs.Builder)
    /**
     * @param baselineResults The rule baseline result
     * @return builder
     */
    inline def baselineResults(args: Endofunction[com.pulumi.azurenative.synapse.inputs.SqlPoolVulnerabilityAssessmentRuleBaselineItemArgs.Builder]*):
        com.pulumi.azurenative.synapse.SqlPoolVulnerabilityAssessmentRuleBaselineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.synapse.inputs.SqlPoolVulnerabilityAssessmentRuleBaselineItemArgs.builder
      builder.baselineResults(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.synapse.WorkspaceArgs.Builder)
    /**
     * @param cspWorkspaceAdminProperties Initial workspace AAD admin properties for a CSP subscription
     * @return builder
     */
    inline def cspWorkspaceAdminProperties(args: Endofunction[com.pulumi.azurenative.synapse.inputs.CspWorkspaceAdminPropertiesArgs.Builder]):
        com.pulumi.azurenative.synapse.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.CspWorkspaceAdminPropertiesArgs.builder
      builder.cspWorkspaceAdminProperties(args(argsBuilder).build)

    /**
     * @param defaultDataLakeStorage Workspace default data lake storage account details
     * @return builder
     */
    inline def defaultDataLakeStorage(args: Endofunction[com.pulumi.azurenative.synapse.inputs.DataLakeStorageAccountDetailsArgs.Builder]):
        com.pulumi.azurenative.synapse.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.DataLakeStorageAccountDetailsArgs.builder
      builder.defaultDataLakeStorage(args(argsBuilder).build)

    /**
     * @param encryption The encryption details of the workspace
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.synapse.inputs.EncryptionDetailsArgs.Builder]):
        com.pulumi.azurenative.synapse.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.EncryptionDetailsArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity Identity of the workspace
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.synapse.inputs.ManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.synapse.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.ManagedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param managedVirtualNetworkSettings Managed Virtual Network Settings
     * @return builder
     */
    inline def managedVirtualNetworkSettings(args: Endofunction[com.pulumi.azurenative.synapse.inputs.ManagedVirtualNetworkSettingsArgs.Builder]):
        com.pulumi.azurenative.synapse.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.ManagedVirtualNetworkSettingsArgs.builder
      builder.managedVirtualNetworkSettings(args(argsBuilder).build)

    /**
     * @param privateEndpointConnections Private endpoint connections to the workspace
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def privateEndpointConnections(args: Endofunction[com.pulumi.azurenative.synapse.inputs.PrivateEndpointConnectionArgs.Builder]*):
        com.pulumi.azurenative.synapse.WorkspaceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.synapse.inputs.PrivateEndpointConnectionArgs.builder
      builder.privateEndpointConnections(args.map(_(argsBuilder).build)*)

    /**
     * @param purviewConfiguration Purview Configuration
     * @return builder
     */
    inline def purviewConfiguration(args: Endofunction[com.pulumi.azurenative.synapse.inputs.PurviewConfigurationArgs.Builder]):
        com.pulumi.azurenative.synapse.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.PurviewConfigurationArgs.builder
      builder.purviewConfiguration(args(argsBuilder).build)

    /**
     * @param virtualNetworkProfile Virtual Network profile
     * @return builder
     */
    inline def virtualNetworkProfile(args: Endofunction[com.pulumi.azurenative.synapse.inputs.VirtualNetworkProfileArgs.Builder]):
        com.pulumi.azurenative.synapse.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.VirtualNetworkProfileArgs.builder
      builder.virtualNetworkProfile(args(argsBuilder).build)

    /**
     * @param workspaceRepositoryConfiguration Git integration settings
     * @return builder
     */
    inline def workspaceRepositoryConfiguration(args: Endofunction[com.pulumi.azurenative.synapse.inputs.WorkspaceRepositoryConfigurationArgs.Builder]):
        com.pulumi.azurenative.synapse.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.WorkspaceRepositoryConfigurationArgs.builder
      builder.workspaceRepositoryConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.WorkspaceManagedSqlServerVulnerabilityAssessmentArgs.Builder)
    /**
     * @param recurringScans The recurring scans settings
     * @return builder
     */
    inline def recurringScans(args: Endofunction[com.pulumi.azurenative.synapse.inputs.VulnerabilityAssessmentRecurringScansPropertiesArgs.Builder]):
        com.pulumi.azurenative.synapse.WorkspaceManagedSqlServerVulnerabilityAssessmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.VulnerabilityAssessmentRecurringScansPropertiesArgs.builder
      builder.recurringScans(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.inputs.CmdkeySetupArgs.Builder)
    /**
     * @param password The password of data source access.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.synapse.inputs.SecureStringArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.CmdkeySetupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.SecureStringArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.inputs.ComponentSetupArgs.Builder)
    /**
     * @param licenseKey The license key to activate the component.
     * @return builder
     */
    inline def licenseKey(args: Endofunction[com.pulumi.azurenative.synapse.inputs.SecureStringArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.ComponentSetupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.SecureStringArgs.builder
      builder.licenseKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.inputs.CustomerManagedKeyDetailsArgs.Builder)
    /**
     * @param kekIdentity Key encryption key
     * @return builder
     */
    inline def kekIdentity(args: Endofunction[com.pulumi.azurenative.synapse.inputs.KekIdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.CustomerManagedKeyDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.KekIdentityPropertiesArgs.builder
      builder.kekIdentity(args(argsBuilder).build)

    /**
     * @param key The key object of the workspace
     * @return builder
     */
    inline def key(args: Endofunction[com.pulumi.azurenative.synapse.inputs.WorkspaceKeyDetailsArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.CustomerManagedKeyDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.WorkspaceKeyDetailsArgs.builder
      builder.key(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.inputs.EncryptionDetailsArgs.Builder)
    /**
     * @param cmk Customer Managed Key Details
     * @return builder
     */
    inline def cmk(args: Endofunction[com.pulumi.azurenative.synapse.inputs.CustomerManagedKeyDetailsArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.EncryptionDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.CustomerManagedKeyDetailsArgs.builder
      builder.cmk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeComputePropertiesArgs.Builder)
    /**
     * @param dataFlowProperties Data flow properties for managed integration runtime.
     * @return builder
     */
    inline def dataFlowProperties(args: Endofunction[com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeDataFlowPropertiesArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeComputePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeDataFlowPropertiesArgs.builder
      builder.dataFlowProperties(args(argsBuilder).build)

    /**
     * @param vNetProperties VNet properties for managed integration runtime.
     * @return builder
     */
    inline def vNetProperties(args: Endofunction[com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeVNetPropertiesArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeComputePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeVNetPropertiesArgs.builder
      builder.vNetProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeCustomSetupScriptPropertiesArgs.Builder)
    /**
     * @param sasToken The SAS token of the Azure blob container.
     * @return builder
     */
    inline def sasToken(args: Endofunction[com.pulumi.azurenative.synapse.inputs.SecureStringArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeCustomSetupScriptPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.SecureStringArgs.builder
      builder.sasToken(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeDataProxyPropertiesArgs.Builder)
    /**
     * @param connectVia The self-hosted integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.synapse.inputs.EntityReferenceArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeDataProxyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.EntityReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param stagingLinkedService The staging linked service reference.
     * @return builder
     */
    inline def stagingLinkedService(args: Endofunction[com.pulumi.azurenative.synapse.inputs.EntityReferenceArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeDataProxyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.EntityReferenceArgs.builder
      builder.stagingLinkedService(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeSsisCatalogInfoArgs.Builder)
    /**
     * @param catalogAdminPassword The password of the administrator user account of the catalog database.
     * @return builder
     */
    inline def catalogAdminPassword(args: Endofunction[com.pulumi.azurenative.synapse.inputs.SecureStringArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeSsisCatalogInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.SecureStringArgs.builder
      builder.catalogAdminPassword(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeSsisPropertiesArgs.Builder)
    /**
     * @param catalogInfo Catalog information for managed dedicated integration runtime.
     * @return builder
     */
    inline def catalogInfo(args: Endofunction[com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeSsisCatalogInfoArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeSsisPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeSsisCatalogInfoArgs.builder
      builder.catalogInfo(args(argsBuilder).build)

    /**
     * @param customSetupScriptProperties Custom setup script properties for a managed dedicated integration runtime.
     * @return builder
     */
    inline def customSetupScriptProperties(args: Endofunction[com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeCustomSetupScriptPropertiesArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeSsisPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeCustomSetupScriptPropertiesArgs.builder
      builder.customSetupScriptProperties(args(argsBuilder).build)

    /**
     * @param dataProxyProperties Data proxy properties for a managed dedicated integration runtime.
     * @return builder
     */
    inline def dataProxyProperties(args: Endofunction[com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeDataProxyPropertiesArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeSsisPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeDataProxyPropertiesArgs.builder
      builder.dataProxyProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.inputs.LinkedIntegrationRuntimeKeyAuthorizationArgs.Builder)
    /**
     * @param key The key used for authorization.
     * @return builder
     */
    inline def key(args: Endofunction[com.pulumi.azurenative.synapse.inputs.SecureStringArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.LinkedIntegrationRuntimeKeyAuthorizationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.SecureStringArgs.builder
      builder.key(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.inputs.ManagedIntegrationRuntimeArgs.Builder)
    /**
     * @param computeProperties The compute resource for managed integration runtime.
     * @return builder
     */
    inline def computeProperties(args: Endofunction[com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeComputePropertiesArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.ManagedIntegrationRuntimeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeComputePropertiesArgs.builder
      builder.computeProperties(args(argsBuilder).build)

    /**
     * @param customerVirtualNetwork The name of virtual network to which Azure-SSIS integration runtime will join
     * @return builder
     */
    inline def customerVirtualNetwork(args: Endofunction[com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeCustomerVirtualNetworkArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.ManagedIntegrationRuntimeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeCustomerVirtualNetworkArgs.builder
      builder.customerVirtualNetwork(args(argsBuilder).build)

    /**
     * @param ssisProperties SSIS properties for managed integration runtime.
     * @return builder
     */
    inline def ssisProperties(args: Endofunction[com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeSsisPropertiesArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.ManagedIntegrationRuntimeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.IntegrationRuntimeSsisPropertiesArgs.builder
      builder.ssisProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.synapse.inputs.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState Connection state of the private endpoint connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.synapse.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.synapse.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)
