package org.ukiba.ko_pulumi
package azurenative

object migrate_ext:
  extension (builder: com.pulumi.azurenative.migrate.AksAssessmentOperationArgs.Builder)
    /**
     * @param scope Gets or sets scope parameters to identify inventory items for assessment.
     * @return builder
     */
    inline def scope(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AssessmentScopeParametersArgs.Builder]):
        com.pulumi.azurenative.migrate.AksAssessmentOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AssessmentScopeParametersArgs.builder
      builder.scope(args(argsBuilder).build)

    /**
     * @param settings Gets or sets AKS Assessment Settings.
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AKSAssessmentSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.AksAssessmentOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AKSAssessmentSettingsArgs.builder
      builder.settings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.AssessmentArgs.Builder)
    /**
     * @param properties Properties of the assessment.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AssessmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.AssessmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AssessmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.AssessmentsOperationArgs.Builder)
    /**
     * @param vmUptime Gets or sets the duration for which the VMs are up in the on-premises
     * environment.
     * @return builder
     */
    inline def vmUptime(args: Endofunction[com.pulumi.azurenative.migrate.inputs.VmUptimeArgs.Builder]):
        com.pulumi.azurenative.migrate.AssessmentsOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.VmUptimeArgs.builder
      builder.vmUptime(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.AvsAssessmentsV2OperationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AvsAssessmentPropertiesV2Args.Builder]):
        com.pulumi.azurenative.migrate.AvsAssessmentsV2OperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AvsAssessmentPropertiesV2Args.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.BusinessCaseOperationArgs.Builder)
    /**
     * @param settings Business case settings.
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.BusinessCaseOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SettingsArgs.builder
      builder.settings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.CompoundAssessmentOperationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.CompoundAssessmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.CompoundAssessmentOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.CompoundAssessmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.GroupArgs.Builder)
    /**
     * @param properties Properties of the group.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.GroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GroupPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.HeterogeneousAssessmentOperationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.HeterogeneousAssessmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.HeterogeneousAssessmentOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.HeterogeneousAssessmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.HyperVCollectorArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.CollectorPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.HyperVCollectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.CollectorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.HypervCollectorsOperationArgs.Builder)
    /**
     * @param agentProperties Gets or sets the collector agent properties.
     * @return builder
     */
    inline def agentProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesBaseArgs.Builder]):
        com.pulumi.azurenative.migrate.HypervCollectorsOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesBaseArgs.builder
      builder.agentProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.ImportCollectorArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ImportCollectorPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.ImportCollectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ImportCollectorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.ImportSqlCollectorOperationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ImportSqlCollectorPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.ImportSqlCollectorOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ImportSqlCollectorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.MachineAssessmentsV2OperationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.MachineAssessmentV2PropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.MachineAssessmentsV2OperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.MachineAssessmentV2PropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.MigrateAgentArgs.Builder)
    /**
     * @param properties MigrateAgent model properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.MigrateAgentModelPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.MigrateAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.MigrateAgentModelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.MigrateProjectArgs.Builder)
    /**
     * @param properties Gets or sets the nested properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.MigrateProjectPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.MigrateProjectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.MigrateProjectPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param tags Gets or sets the tags.
     * @return builder
     */
    inline def tags(args: Endofunction[com.pulumi.azurenative.migrate.inputs.MigrateProjectTagsArgs.Builder]):
        com.pulumi.azurenative.migrate.MigrateProjectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.MigrateProjectTagsArgs.builder
      builder.tags(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.MigrateProjectsControllerMigrateProjectArgs.Builder)
    /**
     * @param properties Properties of a migrate project.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.MigrateProjectPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.MigrateProjectsControllerMigrateProjectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.MigrateProjectPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.MigrationEntityArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.MigrationEntityPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.MigrationEntityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.MigrationEntityPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.MigrationEntityGroupArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.MigrationEntityGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.MigrationEntityGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.MigrationEntityGroupPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.ModernizeProjectArgs.Builder)
    inline def identity(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.migrate.ModernizeProjectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ResourceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties ModernizeProject properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ModernizeProjectModelPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.ModernizeProjectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ModernizeProjectModelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.MoveCollectionArgs.Builder)
    /**
     * @param identity Defines the MSI properties of the Move Collection.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.migrate.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.migrate.MoveCollectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Defines the move collection properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.MoveCollectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.MoveCollectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.MoveCollectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.MoveResourceArgs.Builder)
    /**
     * @param properties Defines the move resource properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.MoveResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.MoveResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.MoveResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties Properties of the private endpoint endpoint connection.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.PrivateEndpointConnectionControllerPrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties Properties of Connection state request.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ConnectionStateRequestBodyPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.PrivateEndpointConnectionControllerPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ConnectionStateRequestBodyPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.PrivateEndpointConnectionOperationArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.migrate.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.migrate.PrivateEndpointConnectionOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.ProjectArgs.Builder)
    /**
     * @param properties Properties of the project.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ProjectPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.ProjectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ProjectPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.ServerCollectorArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.CollectorPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.ServerCollectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.CollectorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.ServerCollectorsOperationArgs.Builder)
    /**
     * @param agentProperties Gets or sets the collector agent properties.
     * @return builder
     */
    inline def agentProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesBaseArgs.Builder]):
        com.pulumi.azurenative.migrate.ServerCollectorsOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesBaseArgs.builder
      builder.agentProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.SolutionArgs.Builder)
    /**
     * @param properties Gets or sets the properties of the solution.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SolutionPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.SolutionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SolutionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.SqlAssessmentV2OperationArgs.Builder)
    /**
     * @param azureSqlDatabaseSettings Gets or sets user configurable SQL database settings.
     * @return builder
     */
    inline def azureSqlDatabaseSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SqlDbSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.SqlAssessmentV2OperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SqlDbSettingsArgs.builder
      builder.azureSqlDatabaseSettings(args(argsBuilder).build)

    /**
     * @param azureSqlManagedInstanceSettings Gets or sets user configurable SQL managed instance settings.
     * @return builder
     */
    inline def azureSqlManagedInstanceSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SqlMiSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.SqlAssessmentV2OperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SqlMiSettingsArgs.builder
      builder.azureSqlManagedInstanceSettings(args(argsBuilder).build)

    /**
     * @param azureSqlVmSettings Gets or sets user configurable SQL VM settings.
     * @return builder
     */
    inline def azureSqlVmSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SqlVmSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.SqlAssessmentV2OperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SqlVmSettingsArgs.builder
      builder.azureSqlVmSettings(args(argsBuilder).build)

    /**
     * @param entityUptime Gets or sets the duration for which the entity (SQL, VMs) are up in the
     * on-premises environment.
     * @return builder
     */
    inline def entityUptime(args: Endofunction[com.pulumi.azurenative.migrate.inputs.EntityUptimeArgs.Builder]):
        com.pulumi.azurenative.migrate.SqlAssessmentV2OperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.EntityUptimeArgs.builder
      builder.entityUptime(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.SqlAssessmentV3OperationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SqlAssessmentV3PropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.SqlAssessmentV3OperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SqlAssessmentV3PropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.SqlCollectorOperationArgs.Builder)
    /**
     * @param agentProperties Gets or sets the collector agent properties.
     * @return builder
     */
    inline def agentProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesBaseArgs.Builder]):
        com.pulumi.azurenative.migrate.SqlCollectorOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesBaseArgs.builder
      builder.agentProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.TaskArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.TaskPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.TaskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.TaskPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.VMwareCollectorArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.CollectorPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.VMwareCollectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.CollectorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.VmwareCollectorsOperationArgs.Builder)
    /**
     * @param agentProperties Gets or sets the collector agent properties.
     * @return builder
     */
    inline def agentProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesBaseArgs.Builder]):
        com.pulumi.azurenative.migrate.VmwareCollectorsOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesBaseArgs.builder
      builder.agentProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.WaveArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WavePropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.WaveArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.WavePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.WebAppAssessmentV2OperationArgs.Builder)
    /**
     * @param appSvcContainerSettings Gets or sets user configurable app service container database settings.
     * @return builder
     */
    inline def appSvcContainerSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AppSvcContainerSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.WebAppAssessmentV2OperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AppSvcContainerSettingsArgs.builder
      builder.appSvcContainerSettings(args(argsBuilder).build)

    /**
     * @param appSvcNativeSettings Gets or sets user configurable app service native settings.
     * @return builder
     */
    inline def appSvcNativeSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AppSvcNativeSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.WebAppAssessmentV2OperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AppSvcNativeSettingsArgs.builder
      builder.appSvcNativeSettings(args(argsBuilder).build)

    /**
     * @param discoveredEntityLightSummary Gets or sets user configurable discovered entity settings.
     * @return builder
     */
    inline def discoveredEntityLightSummary(args: Endofunction[com.pulumi.azurenative.migrate.inputs.DiscoveredEntityLightSummaryArgs.Builder]):
        com.pulumi.azurenative.migrate.WebAppAssessmentV2OperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.DiscoveredEntityLightSummaryArgs.builder
      builder.discoveredEntityLightSummary(args(argsBuilder).build)

    /**
     * @param entityUptime Gets or sets the duration for which the entity (Web app, VMs) are up in the
     * on-premises environment.
     * @return builder
     */
    inline def entityUptime(args: Endofunction[com.pulumi.azurenative.migrate.inputs.EntityUptimeArgs.Builder]):
        com.pulumi.azurenative.migrate.WebAppAssessmentV2OperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.EntityUptimeArgs.builder
      builder.entityUptime(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.WebAppAssessmentV3OperationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WebAppAssessmentV3PropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.WebAppAssessmentV3OperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.WebAppAssessmentV3PropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.WebAppCollectorOperationArgs.Builder)
    /**
     * @param agentProperties Gets or sets the collector agent properties.
     * @return builder
     */
    inline def agentProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesBaseArgs.Builder]):
        com.pulumi.azurenative.migrate.WebAppCollectorOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesBaseArgs.builder
      builder.agentProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.WorkloadDeploymentArgs.Builder)
    /**
     * @param properties Workload deployment model properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WorkloadDeploymentModelPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.WorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.WorkloadDeploymentModelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.WorkloadInstanceArgs.Builder)
    /**
     * @param properties Workload instance model properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WorkloadInstanceModelPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.WorkloadInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.WorkloadInstanceModelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.AKSAssessmentSettingsArgs.Builder)
    /**
     * @param performanceData Gets or sets performance data settings.
     * @return builder
     */
    inline def performanceData(args: Endofunction[com.pulumi.azurenative.migrate.inputs.PerfDataSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.AKSAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.PerfDataSettingsArgs.builder
      builder.performanceData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentArgs.Builder)
    /**
     * @param automationArtifactProperties Class for automation artifact.
     * @return builder
     */
    inline def automationArtifactProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AutomationArtifactArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AutomationArtifactArgs.builder
      builder.automationArtifactProperties(args(argsBuilder).build)

    /**
     * @param bindings Gets or sets the bindings for the application.
     * @return builder
     */
    inline def bindings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.BindingArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.BindingArgs.builder
      builder.bindings(args.map(_(argsBuilder).build)*)

    /**
     * @param buildContainerImages Gets or sets the build container images.
     * @return builder
     */
    inline def buildContainerImages(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ContainerImagePropertiesArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.ContainerImagePropertiesArgs.builder
      builder.buildContainerImages(args.map(_(argsBuilder).build)*)

    /**
     * @param clusterProperties Class for AKSDeployment Properties.
     * @return builder
     */
    inline def clusterProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AKSDeploymentPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AKSDeploymentPropertiesArgs.builder
      builder.clusterProperties(args(argsBuilder).build)

    /**
     * @param configurations Gets or sets application configuration.
     * @return builder
     */
    inline def configurations(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WebApplicationConfigurationArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.WebApplicationConfigurationArgs.builder
      builder.configurations(args.map(_(argsBuilder).build)*)

    /**
     * @param containerImageProperties Class for container image properties.
     * @return builder
     */
    inline def containerImageProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ContainerImagePropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ContainerImagePropertiesArgs.builder
      builder.containerImageProperties(args(argsBuilder).build)

    /**
     * @param deploymentSpec AKS Deployment Specification.
     * @return builder
     */
    inline def deploymentSpec(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AKSDeploymentSpecificationArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AKSDeploymentSpecificationArgs.builder
      builder.deploymentSpec(args(argsBuilder).build)

    /**
     * @param directories Gets or sets application directories.
     * @return builder
     */
    inline def directories(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WebApplicationDirectoryArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.WebApplicationDirectoryArgs.builder
      builder.directories(args.map(_(argsBuilder).build)*)

    /**
     * @param limits Resource Requirements.
     * @return builder
     */
    inline def limits(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.builder
      builder.limits(args(argsBuilder).build)

    /**
     * @param monitoringProperties Class for app insight monitoring properties.
     * @return builder
     */
    inline def monitoringProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AppInsightMonitoringPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AppInsightMonitoringPropertiesArgs.builder
      builder.monitoringProperties(args(argsBuilder).build)

    /**
     * @param requests Resource Requirements.
     * @return builder
     */
    inline def requests(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.builder
      builder.requests(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentModelCustomPropertiesArgs.Builder)
    /**
     * @param apacheTomcatAksWorkloadDeploymentProperties ApacheTomcat web application.
     * @return builder
     */
    inline def apacheTomcatAksWorkloadDeploymentProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentModelCustomPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ApacheTomcatAKSWorkloadDeploymentArgs.builder
      builder.apacheTomcatAksWorkloadDeploymentProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.ApacheTomcatWebApplicationArgs.Builder)
    /**
     * @param bindings Gets or sets the bindings for the application.
     * @return builder
     */
    inline def bindings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.BindingArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatWebApplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.BindingArgs.builder
      builder.bindings(args.map(_(argsBuilder).build)*)

    /**
     * @param configurations Gets or sets application configuration.
     * @return builder
     */
    inline def configurations(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WebApplicationConfigurationArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatWebApplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.WebApplicationConfigurationArgs.builder
      builder.configurations(args.map(_(argsBuilder).build)*)

    /**
     * @param directories Gets or sets application directories.
     * @return builder
     */
    inline def directories(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WebApplicationDirectoryArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatWebApplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.WebApplicationDirectoryArgs.builder
      builder.directories(args.map(_(argsBuilder).build)*)

    /**
     * @param discoveredFrameworks Gets or sets the discovered frameworks of application.
     * @return builder
     */
    inline def discoveredFrameworks(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WebApplicationFrameworkArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatWebApplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.WebApplicationFrameworkArgs.builder
      builder.discoveredFrameworks(args.map(_(argsBuilder).build)*)

    /**
     * @param limits Resource Requirements.
     * @return builder
     */
    inline def limits(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatWebApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.builder
      builder.limits(args(argsBuilder).build)

    /**
     * @param path Second level entity for virtual directories.
     * @return builder
     */
    inline def path(args: Endofunction[com.pulumi.azurenative.migrate.inputs.DirectoryPathArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatWebApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.DirectoryPathArgs.builder
      builder.path(args(argsBuilder).build)

    /**
     * @param primaryFramework Framework specific data for a web application.
     * @return builder
     */
    inline def primaryFramework(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WebApplicationFrameworkArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatWebApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.WebApplicationFrameworkArgs.builder
      builder.primaryFramework(args(argsBuilder).build)

    /**
     * @param requests Resource Requirements.
     * @return builder
     */
    inline def requests(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatWebApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.builder
      builder.requests(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.ApacheTomcatWorkloadInstanceModelCustomPropertiesArgs.Builder)
    /**
     * @param apacheTomcatWebApplication ApacheTomcat web application.
     * @return builder
     */
    inline def apacheTomcatWebApplication(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ApacheTomcatWebApplicationArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ApacheTomcatWorkloadInstanceModelCustomPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ApacheTomcatWebApplicationArgs.builder
      builder.apacheTomcatWebApplication(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.AppInsightMonitoringPropertiesArgs.Builder)
    inline def secretStoreDetails(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SecretStoreDetailsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.AppInsightMonitoringPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SecretStoreDetailsArgs.builder
      builder.secretStoreDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.AssessmentPropertiesArgs.Builder)
    /**
     * @param vmUptime Specify the duration for which the VMs are up in the on-premises environment.
     * @return builder
     */
    inline def vmUptime(args: Endofunction[com.pulumi.azurenative.migrate.inputs.VmUptimeArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.AssessmentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.VmUptimeArgs.builder
      builder.vmUptime(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.AutomationArtifactArgs.Builder)
    /**
     * @param azureFileShareProfile Azure file share profile for hydration of application folders not mounted on
     * the container file system.
     * @return builder
     */
    inline def azureFileShareProfile(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AzureFileShareHydrationProfileArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.AutomationArtifactArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AzureFileShareHydrationProfileArgs.builder
      builder.azureFileShareProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.AvsAssessmentPropertiesV2Args.Builder)
    /**
     * @param scope Gets or sets the scope of assessment.
     * @return builder
     */
    inline def scope(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ScopeArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.AvsAssessmentPropertiesV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ScopeArgs.builder
      builder.scope(args(argsBuilder).build)

    /**
     * @param settings Gets or sets the settings for the assessment.
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AvsAssessmentSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.AvsAssessmentPropertiesV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AvsAssessmentSettingsArgs.builder
      builder.settings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.AvsAssessmentSettingsArgs.Builder)
    /**
     * @param billingSettings Gets or sets the billing settings.
     * @return builder
     */
    inline def billingSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.BillingSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.AvsAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.BillingSettingsArgs.builder
      builder.billingSettings(args(argsBuilder).build)

    /**
     * @param performanceData Gets or sets the performance data.
     * @return builder
     */
    inline def performanceData(args: Endofunction[com.pulumi.azurenative.migrate.inputs.PerformanceDataArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.AvsAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.PerformanceDataArgs.builder
      builder.performanceData(args(argsBuilder).build)

    /**
     * @param savingsSettings Gets or sets the savings settings.
     * @return builder
     */
    inline def savingsSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SavingsSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.AvsAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SavingsSettingsArgs.builder
      builder.savingsSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.AzureArcManagementSettingsArgs.Builder)
    /**
     * @param monitoringSettings Gets the azure arc monitoring settings.
     * @return builder
     */
    inline def monitoringSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AzureArcMonitoringSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.AzureArcManagementSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AzureArcMonitoringSettingsArgs.builder
      builder.monitoringSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.AzureArcSettingsArgs.Builder)
    /**
     * @param managementSettings Management settings.
     * @return builder
     */
    inline def managementSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AzureArcManagementSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.AzureArcSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AzureArcManagementSettingsArgs.builder
      builder.managementSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.BindingArgs.Builder)
    /**
     * @param cert WebApplication certificate.
     * @return builder
     */
    inline def cert(args: Endofunction[com.pulumi.azurenative.migrate.inputs.CertArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.BindingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.CertArgs.builder
      builder.cert(args(argsBuilder).build)

    /**
     * @param portMapping WebApplication port mapping.
     * @return builder
     */
    inline def portMapping(args: Endofunction[com.pulumi.azurenative.migrate.inputs.PortMappingArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.BindingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.PortMappingArgs.builder
      builder.portMapping(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesArgs.Builder)
    inline def spnDetails(args: Endofunction[com.pulumi.azurenative.migrate.inputs.CollectorBodyAgentSpnPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.CollectorBodyAgentSpnPropertiesArgs.builder
      builder.spnDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesBaseArgs.Builder)
    /**
     * @param spnDetails Gets or sets the SPN details.
     * @return builder
     */
    inline def spnDetails(args: Endofunction[com.pulumi.azurenative.migrate.inputs.CollectorAgentSpnPropertiesBaseArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesBaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.CollectorAgentSpnPropertiesBaseArgs.builder
      builder.spnDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.CollectorPropertiesArgs.Builder)
    inline def agentProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.CollectorPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.CollectorAgentPropertiesArgs.builder
      builder.agentProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.CompoundAssessmentPropertiesArgs.Builder)
    /**
     * @param targetAssessmentArmIds ARM IDs of the target assessments.
     * @return builder
     */
    inline def targetAssessmentArmIds(args: Endofunction[com.pulumi.azurenative.migrate.inputs.TargetAssessmentArmIdsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.CompoundAssessmentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.TargetAssessmentArmIdsArgs.builder
      builder.targetAssessmentArmIds(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.ComputeSettingsArgs.Builder)
    /**
     * @param rhelLinuxServerLicensing Linux Rhel Server licensing settings.
     * @return builder
     */
    inline def rhelLinuxServerLicensing(args: Endofunction[com.pulumi.azurenative.migrate.inputs.LinuxServerLicensingSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ComputeSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.LinuxServerLicensingSettingsArgs.builder
      builder.rhelLinuxServerLicensing(args(argsBuilder).build)

    /**
     * @param sqlServerLicensing SQL Server licensing settings.
     * @return builder
     */
    inline def sqlServerLicensing(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SqlServerLicensingSettingsArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.ComputeSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.SqlServerLicensingSettingsArgs.builder
      builder.sqlServerLicensing(args.map(_(argsBuilder).build)*)

    /**
     * @param suseLinuxServerLicensing Linux Suse Server licensing settings.
     * @return builder
     */
    inline def suseLinuxServerLicensing(args: Endofunction[com.pulumi.azurenative.migrate.inputs.LinuxServerLicensingSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ComputeSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.LinuxServerLicensingSettingsArgs.builder
      builder.suseLinuxServerLicensing(args(argsBuilder).build)

    /**
     * @param virtualizationSoftwareSettings Virtualization software settings.
     * @return builder
     */
    inline def virtualizationSoftwareSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.VirtualizationSoftwareSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ComputeSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.VirtualizationSoftwareSettingsArgs.builder
      builder.virtualizationSoftwareSettings(args(argsBuilder).build)

    /**
     * @param windowsServerLicensing Windows Server licensing settings.
     * @return builder
     */
    inline def windowsServerLicensing(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WindowsServerLicensingSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ComputeSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.WindowsServerLicensingSettingsArgs.builder
      builder.windowsServerLicensing(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.ConnectionStateRequestBodyPropertiesArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState Private endpoint connection state.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.migrate.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ConnectionStateRequestBodyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.ContainerImagePropertiesArgs.Builder)
    /**
     * @param registryProperties Class for ACR Properties.
     * @return builder
     */
    inline def registryProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ACRPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ContainerImagePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ACRPropertiesArgs.builder
      builder.registryProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.GmsaAuthenticationPropertiesArgs.Builder)
    inline def akvProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.KeyVaultSecretStorePropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.GmsaAuthenticationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.KeyVaultSecretStorePropertiesArgs.builder
      builder.akvProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.HypervVirtualizationManagementSettingsArgs.Builder)
    /**
     * @param licenseAndSupportList Licence and support list.
     * @return builder
     */
    inline def licenseAndSupportList(args: Endofunction[com.pulumi.azurenative.migrate.inputs.HypervLicenseArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.HypervVirtualizationManagementSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.HypervLicenseArgs.builder
      builder.licenseAndSupportList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.Builder)
    /**
     * @param authenticationProperties Class for GMSA authentication details to configure Active Directory connectivity.
     * @return builder
     */
    inline def authenticationProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GmsaAuthenticationPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GmsaAuthenticationPropertiesArgs.builder
      builder.authenticationProperties(args(argsBuilder).build)

    /**
     * @param automationArtifactProperties Class for automation artifact.
     * @return builder
     */
    inline def automationArtifactProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AutomationArtifactArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AutomationArtifactArgs.builder
      builder.automationArtifactProperties(args(argsBuilder).build)

    /**
     * @param bindings Gets or sets the bindings for the application.
     * @return builder
     */
    inline def bindings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.BindingArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.BindingArgs.builder
      builder.bindings(args.map(_(argsBuilder).build)*)

    /**
     * @param buildContainerImages Gets or sets the build container images.
     * @return builder
     */
    inline def buildContainerImages(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ContainerImagePropertiesArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.ContainerImagePropertiesArgs.builder
      builder.buildContainerImages(args.map(_(argsBuilder).build)*)

    /**
     * @param clusterProperties Class for AKSDeployment Properties.
     * @return builder
     */
    inline def clusterProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AKSDeploymentPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AKSDeploymentPropertiesArgs.builder
      builder.clusterProperties(args(argsBuilder).build)

    /**
     * @param configurations Gets or sets application configuration.
     * @return builder
     */
    inline def configurations(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WebApplicationConfigurationArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.WebApplicationConfigurationArgs.builder
      builder.configurations(args.map(_(argsBuilder).build)*)

    /**
     * @param containerImageProperties Class for container image properties.
     * @return builder
     */
    inline def containerImageProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ContainerImagePropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ContainerImagePropertiesArgs.builder
      builder.containerImageProperties(args(argsBuilder).build)

    /**
     * @param deploymentSpec AKS Deployment Specification.
     * @return builder
     */
    inline def deploymentSpec(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AKSDeploymentSpecificationArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AKSDeploymentSpecificationArgs.builder
      builder.deploymentSpec(args(argsBuilder).build)

    /**
     * @param directories Gets or sets application directories.
     * @return builder
     */
    inline def directories(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WebApplicationDirectoryArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.WebApplicationDirectoryArgs.builder
      builder.directories(args.map(_(argsBuilder).build)*)

    /**
     * @param limits Resource Requirements.
     * @return builder
     */
    inline def limits(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.builder
      builder.limits(args(argsBuilder).build)

    /**
     * @param monitoringProperties Class for app insight monitoring properties.
     * @return builder
     */
    inline def monitoringProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AppInsightMonitoringPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AppInsightMonitoringPropertiesArgs.builder
      builder.monitoringProperties(args(argsBuilder).build)

    /**
     * @param requests Resource Requirements.
     * @return builder
     */
    inline def requests(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.builder
      builder.requests(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentModelCustomPropertiesArgs.Builder)
    /**
     * @param iisAksWorkloadDeploymentProperties IIS AKS workload deployment.
     * @return builder
     */
    inline def iisAksWorkloadDeploymentProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentModelCustomPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.IISAKSWorkloadDeploymentArgs.builder
      builder.iisAksWorkloadDeploymentProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.IISApplicationDetailsArgs.Builder)
    /**
     * @param directories Gets or sets the list of directories.
     * @return builder
     */
    inline def directories(args: Endofunction[com.pulumi.azurenative.migrate.inputs.DirectoryPathArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.IISApplicationDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.DirectoryPathArgs.builder
      builder.directories(args.map(_(argsBuilder).build)*)

    /**
     * @param path Second level entity for virtual directories.
     * @return builder
     */
    inline def path(args: Endofunction[com.pulumi.azurenative.migrate.inputs.DirectoryPathArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISApplicationDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.DirectoryPathArgs.builder
      builder.path(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.IISVirtualApplicationDetailsArgs.Builder)
    /**
     * @param directories Gets or sets the list of directories.
     * @return builder
     */
    inline def directories(args: Endofunction[com.pulumi.azurenative.migrate.inputs.DirectoryPathArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.IISVirtualApplicationDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.DirectoryPathArgs.builder
      builder.directories(args.map(_(argsBuilder).build)*)

    /**
     * @param path Second level entity for virtual directories.
     * @return builder
     */
    inline def path(args: Endofunction[com.pulumi.azurenative.migrate.inputs.DirectoryPathArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISVirtualApplicationDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.DirectoryPathArgs.builder
      builder.path(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.IISWebApplicationArgs.Builder)
    /**
     * @param applications Gets or sets the list of applications for the IIS web site.
     * @return builder
     */
    inline def applications(args: Endofunction[com.pulumi.azurenative.migrate.inputs.IISApplicationDetailsArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.IISWebApplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.IISApplicationDetailsArgs.builder
      builder.applications(args.map(_(argsBuilder).build)*)

    /**
     * @param bindings Gets or sets the bindings for the application.
     * @return builder
     */
    inline def bindings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.BindingArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.IISWebApplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.BindingArgs.builder
      builder.bindings(args.map(_(argsBuilder).build)*)

    /**
     * @param configurations Gets or sets application configuration.
     * @return builder
     */
    inline def configurations(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WebApplicationConfigurationArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.IISWebApplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.WebApplicationConfigurationArgs.builder
      builder.configurations(args.map(_(argsBuilder).build)*)

    /**
     * @param directories Gets or sets application directories.
     * @return builder
     */
    inline def directories(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WebApplicationDirectoryArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.IISWebApplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.WebApplicationDirectoryArgs.builder
      builder.directories(args.map(_(argsBuilder).build)*)

    /**
     * @param discoveredFrameworks Gets or sets the discovered frameworks of application.
     * @return builder
     */
    inline def discoveredFrameworks(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WebApplicationFrameworkArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.IISWebApplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.WebApplicationFrameworkArgs.builder
      builder.discoveredFrameworks(args.map(_(argsBuilder).build)*)

    /**
     * @param iisWebServer IISWeb server.
     * @return builder
     */
    inline def iisWebServer(args: Endofunction[com.pulumi.azurenative.migrate.inputs.IISWebServerArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISWebApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.IISWebServerArgs.builder
      builder.iisWebServer(args(argsBuilder).build)

    /**
     * @param limits Resource Requirements.
     * @return builder
     */
    inline def limits(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISWebApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.builder
      builder.limits(args(argsBuilder).build)

    /**
     * @param path Second level entity for virtual directories.
     * @return builder
     */
    inline def path(args: Endofunction[com.pulumi.azurenative.migrate.inputs.DirectoryPathArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISWebApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.DirectoryPathArgs.builder
      builder.path(args(argsBuilder).build)

    /**
     * @param primaryFramework Framework specific data for a web application.
     * @return builder
     */
    inline def primaryFramework(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WebApplicationFrameworkArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISWebApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.WebApplicationFrameworkArgs.builder
      builder.primaryFramework(args(argsBuilder).build)

    /**
     * @param requests Resource Requirements.
     * @return builder
     */
    inline def requests(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISWebApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ResourceRequirementsArgs.builder
      builder.requests(args(argsBuilder).build)

    /**
     * @param virtualApplications Gets or sets the list of application units for the web site.
     * @return builder
     */
    inline def virtualApplications(args: Endofunction[com.pulumi.azurenative.migrate.inputs.IISVirtualApplicationDetailsArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.IISWebApplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.IISVirtualApplicationDetailsArgs.builder
      builder.virtualApplications(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.migrate.inputs.IISWebServerArgs.Builder)
    inline def operatingSystemDetails(args: Endofunction[com.pulumi.azurenative.migrate.inputs.OperatingSystemDetailsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISWebServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.OperatingSystemDetailsArgs.builder
      builder.operatingSystemDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.IISWorkloadInstanceModelCustomPropertiesArgs.Builder)
    /**
     * @param iisWebApplication IISWeb application.
     * @return builder
     */
    inline def iisWebApplication(args: Endofunction[com.pulumi.azurenative.migrate.inputs.IISWebApplicationArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.IISWorkloadInstanceModelCustomPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.IISWebApplicationArgs.builder
      builder.iisWebApplication(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.KeyVaultSecretStorePropertiesArgs.Builder)
    inline def managedIdentityProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ManagedIdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.KeyVaultSecretStorePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ManagedIdentityPropertiesArgs.builder
      builder.managedIdentityProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.LBFrontendIPConfigurationResourceSettingsArgs.Builder)
    /**
     * @param subnet Defines reference to subnet.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SubnetReferenceArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.LBFrontendIPConfigurationResourceSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SubnetReferenceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.LoadBalancerResourceSettingsArgs.Builder)
    /**
     * @param backendAddressPools Gets or sets the backend address pools of the load balancer.
     * @return builder
     */
    inline def backendAddressPools(args: Endofunction[com.pulumi.azurenative.migrate.inputs.LBBackendAddressPoolResourceSettingsArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.LoadBalancerResourceSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.LBBackendAddressPoolResourceSettingsArgs.builder
      builder.backendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param frontendIPConfigurations Gets or sets the frontend IP configurations of the load balancer.
     * @return builder
     */
    inline def frontendIPConfigurations(args: Endofunction[com.pulumi.azurenative.migrate.inputs.LBFrontendIPConfigurationResourceSettingsArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.LoadBalancerResourceSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.LBFrontendIPConfigurationResourceSettingsArgs.builder
      builder.frontendIPConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.migrate.inputs.MachineAssessmentSettingsArgs.Builder)
    /**
     * @param billingSettings Gets or sets the billing settings.
     * @return builder
     */
    inline def billingSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.BillingSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.MachineAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.BillingSettingsArgs.builder
      builder.billingSettings(args(argsBuilder).build)

    /**
     * @param performanceData Gets or sets the performance data.
     * @return builder
     */
    inline def performanceData(args: Endofunction[com.pulumi.azurenative.migrate.inputs.PerformanceDataArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.MachineAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.PerformanceDataArgs.builder
      builder.performanceData(args(argsBuilder).build)

    /**
     * @param savingsSettings Gets or sets the savings settings.
     * @return builder
     */
    inline def savingsSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SavingsSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.MachineAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SavingsSettingsArgs.builder
      builder.savingsSettings(args(argsBuilder).build)

    /**
     * @param vmUptime Gets or sets the duration for which the VMs are up in the on-premises
     * environment.
     * @return builder
     */
    inline def vmUptime(args: Endofunction[com.pulumi.azurenative.migrate.inputs.VmUptimeArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.MachineAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.VmUptimeArgs.builder
      builder.vmUptime(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.MachineAssessmentV2PropertiesArgs.Builder)
    /**
     * @param scope Gets or sets the scope of assessment.
     * @return builder
     */
    inline def scope(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ScopeArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.MachineAssessmentV2PropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ScopeArgs.builder
      builder.scope(args(argsBuilder).build)

    /**
     * @param settings Gets or sets the settings for the assessment.
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.MachineAssessmentSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.MachineAssessmentV2PropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.MachineAssessmentSettingsArgs.builder
      builder.settings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.ManagementSettingsArgs.Builder)
    /**
     * @param hypervVirtualizationManagementSettings HyperV Virtualization Management Settings.
     * @return builder
     */
    inline def hypervVirtualizationManagementSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.HypervVirtualizationManagementSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ManagementSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.HypervVirtualizationManagementSettingsArgs.builder
      builder.hypervVirtualizationManagementSettings(args(argsBuilder).build)

    /**
     * @param otherManagementCostsSettings Other Management Costs Settings.
     * @return builder
     */
    inline def otherManagementCostsSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.OtherManagementCostsSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ManagementSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.OtherManagementCostsSettingsArgs.builder
      builder.otherManagementCostsSettings(args(argsBuilder).build)

    /**
     * @param thirdPartyManagementSettings Third Party Management Settings.
     * @return builder
     */
    inline def thirdPartyManagementSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ThirdPartyManagementSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ManagementSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ThirdPartyManagementSettingsArgs.builder
      builder.thirdPartyManagementSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.MigrateAgentModelPropertiesArgs.Builder)
    /**
     * @param authenticationIdentity Identity model.
     * @return builder
     */
    inline def authenticationIdentity(args: Endofunction[com.pulumi.azurenative.migrate.inputs.IdentityModelArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.MigrateAgentModelPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.IdentityModelArgs.builder
      builder.authenticationIdentity(args(argsBuilder).build)

    /**
     * @param customProperties MigrateAgent model custom properties.
     * @return builder
     */
    inline def customProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.VMwareMigrateAgentModelCustomPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.MigrateAgentModelPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.VMwareMigrateAgentModelCustomPropertiesArgs.builder
      builder.customProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.MigrationEntityPropertiesArgs.Builder)
    /**
     * @param migrationSpecificProperties Migration specific properties for the entity.
     * @return builder
     */
    inline def migrationSpecificProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ServerMigrationSpecificPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.MigrationEntityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ServerMigrationSpecificPropertiesArgs.builder
      builder.migrationSpecificProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.ModernizeProjectModelPropertiesArgs.Builder)
    /**
     * @param migrationConfiguration MigrationConfiguration properties.
     * @return builder
     */
    inline def migrationConfiguration(args: Endofunction[com.pulumi.azurenative.migrate.inputs.MigrationConfigurationArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.ModernizeProjectModelPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.MigrationConfigurationArgs.builder
      builder.migrationConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.MoveResourcePropertiesArgs.Builder)
    /**
     * @param dependsOnOverrides Gets or sets the move resource dependencies overrides.
     * @return builder
     */
    inline def dependsOnOverrides(args: Endofunction[com.pulumi.azurenative.migrate.inputs.MoveResourceDependencyOverrideArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.MoveResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.MoveResourceDependencyOverrideArgs.builder
      builder.dependsOnOverrides(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.migrate.inputs.NetworkInterfaceResourceSettingsArgs.Builder)
    /**
     * @param ipConfigurations Gets or sets the IP configurations of the NIC.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.migrate.inputs.NicIpConfigurationResourceSettingsArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.NetworkInterfaceResourceSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.NicIpConfigurationResourceSettingsArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.migrate.inputs.NetworkSecurityGroupResourceSettingsArgs.Builder)
    /**
     * @param securityRules Gets or sets Security rules of network security group.
     * @return builder
     */
    inline def securityRules(args: Endofunction[com.pulumi.azurenative.migrate.inputs.NsgSecurityRuleArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.NetworkSecurityGroupResourceSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.NsgSecurityRuleArgs.builder
      builder.securityRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.migrate.inputs.NicIpConfigurationResourceSettingsArgs.Builder)
    /**
     * @param loadBalancerBackendAddressPools Gets or sets the references of the load balancer backend address pools.
     * @return builder
     */
    inline def loadBalancerBackendAddressPools(args: Endofunction[com.pulumi.azurenative.migrate.inputs.LoadBalancerBackendAddressPoolReferenceArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.NicIpConfigurationResourceSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.LoadBalancerBackendAddressPoolReferenceArgs.builder
      builder.loadBalancerBackendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancerNatRules Gets or sets the references of the load balancer NAT rules.
     * @return builder
     */
    inline def loadBalancerNatRules(args: Endofunction[com.pulumi.azurenative.migrate.inputs.LoadBalancerNatRuleReferenceArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.NicIpConfigurationResourceSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.LoadBalancerNatRuleReferenceArgs.builder
      builder.loadBalancerNatRules(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIp Defines reference to a public IP.
     * @return builder
     */
    inline def publicIp(args: Endofunction[com.pulumi.azurenative.migrate.inputs.PublicIpReferenceArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.NicIpConfigurationResourceSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.PublicIpReferenceArgs.builder
      builder.publicIp(args(argsBuilder).build)

    /**
     * @param subnet Defines reference to subnet.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SubnetReferenceArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.NicIpConfigurationResourceSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SubnetReferenceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.OnPremiseSettingsArgs.Builder)
    /**
     * @param computeSettings Compute settings.
     * @return builder
     */
    inline def computeSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ComputeSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.OnPremiseSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ComputeSettingsArgs.builder
      builder.computeSettings(args(argsBuilder).build)

    /**
     * @param facilitySettings Facility settings.
     * @return builder
     */
    inline def facilitySettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.FacilitySettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.OnPremiseSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.FacilitySettingsArgs.builder
      builder.facilitySettings(args(argsBuilder).build)

    /**
     * @param laborSettings Labour settings.
     * @return builder
     */
    inline def laborSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.LaborSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.OnPremiseSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.LaborSettingsArgs.builder
      builder.laborSettings(args(argsBuilder).build)

    /**
     * @param managementSettings Management settings.
     * @return builder
     */
    inline def managementSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ManagementSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.OnPremiseSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ManagementSettingsArgs.builder
      builder.managementSettings(args(argsBuilder).build)

    /**
     * @param networkSettings Network settings.
     * @return builder
     */
    inline def networkSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.NetworkSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.OnPremiseSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.NetworkSettingsArgs.builder
      builder.networkSettings(args(argsBuilder).build)

    /**
     * @param securitySettings Security settings.
     * @return builder
     */
    inline def securitySettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SecuritySettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.OnPremiseSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SecuritySettingsArgs.builder
      builder.securitySettings(args(argsBuilder).build)

    /**
     * @param storageSettings Storage settings.
     * @return builder
     */
    inline def storageSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.StorageSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.OnPremiseSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.StorageSettingsArgs.builder
      builder.storageSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.PrivateEndpointConnectionPropertiesArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState State of the private endpoint connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.migrate.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.PrivateEndpointConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.ResourceIdentityArgs.Builder)
    inline def userAssignedIdentities(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.migrate.inputs.UserAssignedIdentityArgs.Builder, com.pulumi.azurenative.migrate.inputs.UserAssignedIdentityArgs]]):
        com.pulumi.azurenative.migrate.inputs.ResourceIdentityArgs.Builder =
      builder.userAssignedIdentities(entries(MapEntries.empty(args => args(com.pulumi.azurenative.migrate.inputs.UserAssignedIdentityArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.migrate.inputs.SecretStoreDetailsArgs.Builder)
    inline def secretStoreProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SecretStorePropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.SecretStoreDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SecretStorePropertiesArgs.builder
      builder.secretStoreProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.SettingsArgs.Builder)
    /**
     * @param azureArcSettings Azure arc settings.
     * @return builder
     */
    inline def azureArcSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AzureArcSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.SettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AzureArcSettingsArgs.builder
      builder.azureArcSettings(args(argsBuilder).build)

    /**
     * @param azureSettings Azure settings for a business case.
     * @return builder
     */
    inline def azureSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AzureSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.SettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AzureSettingsArgs.builder
      builder.azureSettings(args(argsBuilder).build)

    /**
     * @param onPremiseSettings On-premise settings.
     * @return builder
     */
    inline def onPremiseSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.OnPremiseSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.SettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.OnPremiseSettingsArgs.builder
      builder.onPremiseSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.SolutionPropertiesArgs.Builder)
    /**
     * @param details Gets or sets the details of the solution.
     * @return builder
     */
    inline def details(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SolutionDetailsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.SolutionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SolutionDetailsArgs.builder
      builder.details(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.SqlAssessmentSettingsArgs.Builder)
    /**
     * @param azureSqlDatabaseSettings Gets or sets user configurable SQL database settings.
     * @return builder
     */
    inline def azureSqlDatabaseSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SqlDbSettingsV3Args.Builder]):
        com.pulumi.azurenative.migrate.inputs.SqlAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SqlDbSettingsV3Args.builder
      builder.azureSqlDatabaseSettings(args(argsBuilder).build)

    /**
     * @param azureSqlManagedInstanceSettings Gets or sets user configurable SQL managed instance settings.
     * @return builder
     */
    inline def azureSqlManagedInstanceSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SqlMiSettingsV3Args.Builder]):
        com.pulumi.azurenative.migrate.inputs.SqlAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SqlMiSettingsV3Args.builder
      builder.azureSqlManagedInstanceSettings(args(argsBuilder).build)

    /**
     * @param azureSqlVmSettings Gets or sets user configurable SQL VM settings.
     * @return builder
     */
    inline def azureSqlVmSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SqlVmSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.SqlAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SqlVmSettingsArgs.builder
      builder.azureSqlVmSettings(args(argsBuilder).build)

    /**
     * @param billingSettings Gets or sets the billing settings.
     * @return builder
     */
    inline def billingSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.BillingSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.SqlAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.BillingSettingsArgs.builder
      builder.billingSettings(args(argsBuilder).build)

    /**
     * @param entityUptime Gets or sets the duration for which the entity (SQL, VMs) are up in the
     * on-premises environment.
     * @return builder
     */
    inline def entityUptime(args: Endofunction[com.pulumi.azurenative.migrate.inputs.EntityUptimeArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.SqlAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.EntityUptimeArgs.builder
      builder.entityUptime(args(argsBuilder).build)

    /**
     * @param performanceData Gets or sets the performance data.
     * @return builder
     */
    inline def performanceData(args: Endofunction[com.pulumi.azurenative.migrate.inputs.PerformanceDataArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.SqlAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.PerformanceDataArgs.builder
      builder.performanceData(args(argsBuilder).build)

    /**
     * @param savingsSettings Gets or sets the savings settings.
     * @return builder
     */
    inline def savingsSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SavingsSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.SqlAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SavingsSettingsArgs.builder
      builder.savingsSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.SqlAssessmentV3PropertiesArgs.Builder)
    /**
     * @param scope Gets or sets the scope of assessment.
     * @return builder
     */
    inline def scope(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ScopeArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.SqlAssessmentV3PropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ScopeArgs.builder
      builder.scope(args(argsBuilder).build)

    /**
     * @param settings Gets or sets the settings for the assessment.
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SqlAssessmentSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.SqlAssessmentV3PropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SqlAssessmentSettingsArgs.builder
      builder.settings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.SubnetResourceSettingsArgs.Builder)
    /**
     * @param networkSecurityGroup Defines reference to NSG.
     * @return builder
     */
    inline def networkSecurityGroup(args: Endofunction[com.pulumi.azurenative.migrate.inputs.NsgReferenceArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.SubnetResourceSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.NsgReferenceArgs.builder
      builder.networkSecurityGroup(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.TargetStorageProfileArgs.Builder)
    /**
     * @param azureFileShareProfile Azure file share profile for hydration of application folders not mounted on
     * the container file system.
     * @return builder
     */
    inline def azureFileShareProfile(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AzureFileShareHydrationProfileArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.TargetStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AzureFileShareHydrationProfileArgs.builder
      builder.azureFileShareProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.VirtualNetworkResourceSettingsArgs.Builder)
    /**
     * @param subnets Gets or sets List of subnets in a VirtualNetwork.
     * @return builder
     */
    inline def subnets(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SubnetResourceSettingsArgs.Builder]*):
        com.pulumi.azurenative.migrate.inputs.VirtualNetworkResourceSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.migrate.inputs.SubnetResourceSettingsArgs.builder
      builder.subnets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.migrate.inputs.WavePropertiesArgs.Builder)
    /**
     * @param arg ARG query and other details to create workloads within a wave
     * @return builder
     */
    inline def arg(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ArgArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.WavePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ArgArgs.builder
      builder.arg(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.WebAppAssessmentSettingsArgs.Builder)
    /**
     * @param appSvcContainerSettings App Service container settings.
     * @return builder
     */
    inline def appSvcContainerSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AppSvcContainerSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.WebAppAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AppSvcContainerSettingsArgs.builder
      builder.appSvcContainerSettings(args(argsBuilder).build)

    /**
     * @param appSvcNativeSettings App Service native settings.
     * @return builder
     */
    inline def appSvcNativeSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.AppSvcNativeSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.WebAppAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.AppSvcNativeSettingsArgs.builder
      builder.appSvcNativeSettings(args(argsBuilder).build)

    /**
     * @param billingSettings Gets or sets the billing settings.
     * @return builder
     */
    inline def billingSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.BillingSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.WebAppAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.BillingSettingsArgs.builder
      builder.billingSettings(args(argsBuilder).build)

    /**
     * @param performanceData Gets or sets the performance data.
     * @return builder
     */
    inline def performanceData(args: Endofunction[com.pulumi.azurenative.migrate.inputs.PerformanceDataArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.WebAppAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.PerformanceDataArgs.builder
      builder.performanceData(args(argsBuilder).build)

    /**
     * @param savingsSettings Gets or sets the savings settings.
     * @return builder
     */
    inline def savingsSettings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SavingsSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.WebAppAssessmentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SavingsSettingsArgs.builder
      builder.savingsSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.WebAppAssessmentV3PropertiesArgs.Builder)
    /**
     * @param scope Gets or sets the scope of assessment.
     * @return builder
     */
    inline def scope(args: Endofunction[com.pulumi.azurenative.migrate.inputs.ScopeArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.WebAppAssessmentV3PropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.ScopeArgs.builder
      builder.scope(args(argsBuilder).build)

    /**
     * @param settings Gets or sets the settings for the assessment.
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WebAppAssessmentSettingsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.WebAppAssessmentV3PropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.WebAppAssessmentSettingsArgs.builder
      builder.settings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.WebApplicationConfigurationArgs.Builder)
    inline def secretStoreDetails(args: Endofunction[com.pulumi.azurenative.migrate.inputs.SecretStoreDetailsArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.WebApplicationConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.SecretStoreDetailsArgs.builder
      builder.secretStoreDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.WebApplicationDirectoryArgs.Builder)
    /**
     * @param storageProfile Storage profile for the directory on the target container.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.migrate.inputs.TargetStorageProfileArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.WebApplicationDirectoryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.TargetStorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.migrate.inputs.WorkloadDeploymentModelPropertiesArgs.Builder)
    /**
     * @param workloadInstanceProperties Workload instance model properties.
     * @return builder
     */
    inline def workloadInstanceProperties(args: Endofunction[com.pulumi.azurenative.migrate.inputs.WorkloadInstanceModelPropertiesArgs.Builder]):
        com.pulumi.azurenative.migrate.inputs.WorkloadDeploymentModelPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.WorkloadInstanceModelPropertiesArgs.builder
      builder.workloadInstanceProperties(args(argsBuilder).build)
