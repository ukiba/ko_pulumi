package org.ukiba.ko_pulumi
package azurenative

object sql_ext:
  extension (builder: com.pulumi.azurenative.sql.DatabaseArgs.Builder)
    /**
     * @param identity The Azure Active Directory identity of the database.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.sql.inputs.DatabaseIdentityArgs.Builder]):
        com.pulumi.azurenative.sql.DatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.DatabaseIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku The database SKU.
     * 
     * The list of SKUs may vary by region and support offer. To determine the SKUs (including the SKU name, tier/edition, family, and capacity) that are available to your subscription in an Azure region, use the `Capabilities_ListByLocation` REST API or one of the following commands:
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.sql.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.sql.DatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.DatabaseVulnerabilityAssessmentArgs.Builder)
    /**
     * @param recurringScans The recurring scans settings
     * @return builder
     */
    inline def recurringScans(args: Endofunction[com.pulumi.azurenative.sql.inputs.VulnerabilityAssessmentRecurringScansPropertiesArgs.Builder]):
        com.pulumi.azurenative.sql.DatabaseVulnerabilityAssessmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.VulnerabilityAssessmentRecurringScansPropertiesArgs.builder
      builder.recurringScans(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.DatabaseVulnerabilityAssessmentRuleBaselineArgs.Builder)
    /**
     * @param baselineResults The rule baseline result
     * @return builder
     */
    inline def baselineResults(args: Endofunction[com.pulumi.azurenative.sql.inputs.DatabaseVulnerabilityAssessmentRuleBaselineItemArgs.Builder]*):
        com.pulumi.azurenative.sql.DatabaseVulnerabilityAssessmentRuleBaselineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sql.inputs.DatabaseVulnerabilityAssessmentRuleBaselineItemArgs.builder
      builder.baselineResults(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.sql.DistributedAvailabilityGroupArgs.Builder)
    /**
     * @param databases Databases in the distributed availability group
     * @return builder
     */
    inline def databases(args: Endofunction[com.pulumi.azurenative.sql.inputs.DistributedAvailabilityGroupDatabaseArgs.Builder]*):
        com.pulumi.azurenative.sql.DistributedAvailabilityGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sql.inputs.DistributedAvailabilityGroupDatabaseArgs.builder
      builder.databases(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.sql.ElasticPoolArgs.Builder)
    /**
     * @param perDatabaseSettings The per database settings for the elastic pool.
     * @return builder
     */
    inline def perDatabaseSettings(args: Endofunction[com.pulumi.azurenative.sql.inputs.ElasticPoolPerDatabaseSettingsArgs.Builder]):
        com.pulumi.azurenative.sql.ElasticPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.ElasticPoolPerDatabaseSettingsArgs.builder
      builder.perDatabaseSettings(args(argsBuilder).build)

    /**
     * @param sku The elastic pool SKU.
     * 
     * The list of SKUs may vary by region and support offer. To determine the SKUs (including the SKU name, tier/edition, family, and capacity) that are available to your subscription in an Azure region, use the `Capabilities_ListByLocation` REST API or the following command:
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.sql.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.sql.ElasticPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.FailoverGroupArgs.Builder)
    /**
     * @param partnerServers List of partner server information for the failover group.
     * @return builder
     */
    inline def partnerServers(args: Endofunction[com.pulumi.azurenative.sql.inputs.PartnerInfoArgs.Builder]*):
        com.pulumi.azurenative.sql.FailoverGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sql.inputs.PartnerInfoArgs.builder
      builder.partnerServers(args.map(_(argsBuilder).build)*)

    /**
     * @param readOnlyEndpoint Read-only endpoint of the failover group instance.
     * @return builder
     */
    inline def readOnlyEndpoint(args: Endofunction[com.pulumi.azurenative.sql.inputs.FailoverGroupReadOnlyEndpointArgs.Builder]):
        com.pulumi.azurenative.sql.FailoverGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.FailoverGroupReadOnlyEndpointArgs.builder
      builder.readOnlyEndpoint(args(argsBuilder).build)

    /**
     * @param readWriteEndpoint Read-write endpoint of the failover group instance.
     * @return builder
     */
    inline def readWriteEndpoint(args: Endofunction[com.pulumi.azurenative.sql.inputs.FailoverGroupReadWriteEndpointArgs.Builder]):
        com.pulumi.azurenative.sql.FailoverGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.FailoverGroupReadWriteEndpointArgs.builder
      builder.readWriteEndpoint(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.InstanceFailoverGroupArgs.Builder)
    /**
     * @param managedInstancePairs List of managed instance pairs in the failover group.
     * @return builder
     */
    inline def managedInstancePairs(args: Endofunction[com.pulumi.azurenative.sql.inputs.ManagedInstancePairInfoArgs.Builder]*):
        com.pulumi.azurenative.sql.InstanceFailoverGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sql.inputs.ManagedInstancePairInfoArgs.builder
      builder.managedInstancePairs(args.map(_(argsBuilder).build)*)

    /**
     * @param partnerRegions Partner region information for the failover group.
     * @return builder
     */
    inline def partnerRegions(args: Endofunction[com.pulumi.azurenative.sql.inputs.PartnerRegionInfoArgs.Builder]*):
        com.pulumi.azurenative.sql.InstanceFailoverGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sql.inputs.PartnerRegionInfoArgs.builder
      builder.partnerRegions(args.map(_(argsBuilder).build)*)

    /**
     * @param readOnlyEndpoint Read-only endpoint of the failover group instance.
     * @return builder
     */
    inline def readOnlyEndpoint(args: Endofunction[com.pulumi.azurenative.sql.inputs.InstanceFailoverGroupReadOnlyEndpointArgs.Builder]):
        com.pulumi.azurenative.sql.InstanceFailoverGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.InstanceFailoverGroupReadOnlyEndpointArgs.builder
      builder.readOnlyEndpoint(args(argsBuilder).build)

    /**
     * @param readWriteEndpoint Read-write endpoint of the failover group instance.
     * @return builder
     */
    inline def readWriteEndpoint(args: Endofunction[com.pulumi.azurenative.sql.inputs.InstanceFailoverGroupReadWriteEndpointArgs.Builder]):
        com.pulumi.azurenative.sql.InstanceFailoverGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.InstanceFailoverGroupReadWriteEndpointArgs.builder
      builder.readWriteEndpoint(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.InstancePoolArgs.Builder)
    /**
     * @param sku The name and tier of the SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.sql.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.sql.InstancePoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.JobAgentArgs.Builder)
    /**
     * @param identity The identity of the job agent.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.sql.inputs.JobAgentIdentityArgs.Builder]):
        com.pulumi.azurenative.sql.JobAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.JobAgentIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku The name and tier of the SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.sql.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.sql.JobAgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.JobArgs.Builder)
    /**
     * @param schedule Schedule properties of the job.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.sql.inputs.JobScheduleArgs.Builder]):
        com.pulumi.azurenative.sql.JobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.JobScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.JobStepArgs.Builder)
    /**
     * @param action The action payload of the job step.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.sql.inputs.JobStepActionArgs.Builder]):
        com.pulumi.azurenative.sql.JobStepArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.JobStepActionArgs.builder
      builder.action(args(argsBuilder).build)

    /**
     * @param executionOptions Execution options for the job step.
     * @return builder
     */
    inline def executionOptions(args: Endofunction[com.pulumi.azurenative.sql.inputs.JobStepExecutionOptionsArgs.Builder]):
        com.pulumi.azurenative.sql.JobStepArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.JobStepExecutionOptionsArgs.builder
      builder.executionOptions(args(argsBuilder).build)

    /**
     * @param output Output destination properties of the job step.
     * @return builder
     */
    inline def output(args: Endofunction[com.pulumi.azurenative.sql.inputs.JobStepOutputArgs.Builder]):
        com.pulumi.azurenative.sql.JobStepArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.JobStepOutputArgs.builder
      builder.output(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.JobTargetGroupArgs.Builder)
    /**
     * @param members Members of the target group.
     * @return builder
     */
    inline def members(args: Endofunction[com.pulumi.azurenative.sql.inputs.JobTargetArgs.Builder]*):
        com.pulumi.azurenative.sql.JobTargetGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sql.inputs.JobTargetArgs.builder
      builder.members(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.sql.ManagedDatabaseVulnerabilityAssessmentArgs.Builder)
    /**
     * @param recurringScans The recurring scans settings
     * @return builder
     */
    inline def recurringScans(args: Endofunction[com.pulumi.azurenative.sql.inputs.VulnerabilityAssessmentRecurringScansPropertiesArgs.Builder]):
        com.pulumi.azurenative.sql.ManagedDatabaseVulnerabilityAssessmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.VulnerabilityAssessmentRecurringScansPropertiesArgs.builder
      builder.recurringScans(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.ManagedDatabaseVulnerabilityAssessmentRuleBaselineArgs.Builder)
    /**
     * @param baselineResults The rule baseline result
     * @return builder
     */
    inline def baselineResults(args: Endofunction[com.pulumi.azurenative.sql.inputs.DatabaseVulnerabilityAssessmentRuleBaselineItemArgs.Builder]*):
        com.pulumi.azurenative.sql.ManagedDatabaseVulnerabilityAssessmentRuleBaselineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sql.inputs.DatabaseVulnerabilityAssessmentRuleBaselineItemArgs.builder
      builder.baselineResults(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.sql.ManagedInstanceArgs.Builder)
    /**
     * @param administrators The Azure Active Directory administrator of the instance. This can only be used at instance create time. If used for instance update, it will be ignored or it will result in an error. For updates individual APIs will need to be used.
     * @return builder
     */
    inline def administrators(args: Endofunction[com.pulumi.azurenative.sql.inputs.ManagedInstanceExternalAdministratorArgs.Builder]):
        com.pulumi.azurenative.sql.ManagedInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.ManagedInstanceExternalAdministratorArgs.builder
      builder.administrators(args(argsBuilder).build)

    /**
     * @param identity The Azure Active Directory identity of the managed instance.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.sql.inputs.ResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.sql.ManagedInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.ResourceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param servicePrincipal The managed instance&#39;s service principal.
     * @return builder
     */
    inline def servicePrincipal(args: Endofunction[com.pulumi.azurenative.sql.inputs.ServicePrincipalArgs.Builder]):
        com.pulumi.azurenative.sql.ManagedInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.ServicePrincipalArgs.builder
      builder.servicePrincipal(args(argsBuilder).build)

    /**
     * @param sku Managed instance SKU. Allowed values for sku.name: GP_Gen5, GP_G8IM, GP_G8IH, BC_Gen5, BC_G8IM, BC_G8IH
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.sql.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.sql.ManagedInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.ManagedInstancePrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint Private endpoint which the connection belongs to.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.sql.inputs.ManagedInstancePrivateEndpointPropertyArgs.Builder]):
        com.pulumi.azurenative.sql.ManagedInstancePrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.ManagedInstancePrivateEndpointPropertyArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Connection State of the Private Endpoint Connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.sql.inputs.ManagedInstancePrivateLinkServiceConnectionStatePropertyArgs.Builder]):
        com.pulumi.azurenative.sql.ManagedInstancePrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.ManagedInstancePrivateLinkServiceConnectionStatePropertyArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.ManagedInstanceVulnerabilityAssessmentArgs.Builder)
    /**
     * @param recurringScans The recurring scans settings
     * @return builder
     */
    inline def recurringScans(args: Endofunction[com.pulumi.azurenative.sql.inputs.VulnerabilityAssessmentRecurringScansPropertiesArgs.Builder]):
        com.pulumi.azurenative.sql.ManagedInstanceVulnerabilityAssessmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.VulnerabilityAssessmentRecurringScansPropertiesArgs.builder
      builder.recurringScans(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint Private endpoint which the connection belongs to.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.sql.inputs.PrivateEndpointPropertyArgs.Builder]):
        com.pulumi.azurenative.sql.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.PrivateEndpointPropertyArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Connection state of the private endpoint connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.sql.inputs.PrivateLinkServiceConnectionStatePropertyArgs.Builder]):
        com.pulumi.azurenative.sql.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.PrivateLinkServiceConnectionStatePropertyArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.ServerArgs.Builder)
    /**
     * @param administrators The Azure Active Directory administrator of the server. This can only be used at server create time. If used for server update, it will be ignored or it will result in an error. For updates individual APIs will need to be used.
     * @return builder
     */
    inline def administrators(args: Endofunction[com.pulumi.azurenative.sql.inputs.ServerExternalAdministratorArgs.Builder]):
        com.pulumi.azurenative.sql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.ServerExternalAdministratorArgs.builder
      builder.administrators(args(argsBuilder).build)

    /**
     * @param identity The Azure Active Directory identity of the server.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.sql.inputs.ResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.sql.ServerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.ResourceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.ServerTrustGroupArgs.Builder)
    /**
     * @param groupMembers Group members information for the server trust group.
     * @return builder
     */
    inline def groupMembers(args: Endofunction[com.pulumi.azurenative.sql.inputs.ServerInfoArgs.Builder]*):
        com.pulumi.azurenative.sql.ServerTrustGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sql.inputs.ServerInfoArgs.builder
      builder.groupMembers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.sql.ServerVulnerabilityAssessmentArgs.Builder)
    /**
     * @param recurringScans The recurring scans settings
     * @return builder
     */
    inline def recurringScans(args: Endofunction[com.pulumi.azurenative.sql.inputs.VulnerabilityAssessmentRecurringScansPropertiesArgs.Builder]):
        com.pulumi.azurenative.sql.ServerVulnerabilityAssessmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.VulnerabilityAssessmentRecurringScansPropertiesArgs.builder
      builder.recurringScans(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.StartStopManagedInstanceScheduleArgs.Builder)
    /**
     * @param scheduleList Schedule list.
     * @return builder
     */
    inline def scheduleList(args: Endofunction[com.pulumi.azurenative.sql.inputs.ScheduleItemArgs.Builder]*):
        com.pulumi.azurenative.sql.StartStopManagedInstanceScheduleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sql.inputs.ScheduleItemArgs.builder
      builder.scheduleList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.sql.SyncGroupArgs.Builder)
    /**
     * @param schema Sync schema of the sync group.
     * @return builder
     */
    inline def schema(args: Endofunction[com.pulumi.azurenative.sql.inputs.SyncGroupSchemaArgs.Builder]):
        com.pulumi.azurenative.sql.SyncGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.SyncGroupSchemaArgs.builder
      builder.schema(args(argsBuilder).build)

    /**
     * @param sku The name and capacity of the SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.sql.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.sql.SyncGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sql.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sql.inputs.SyncGroupSchemaArgs.Builder)
    /**
     * @param tables List of tables in sync group schema.
     * @return builder
     */
    inline def tables(args: Endofunction[com.pulumi.azurenative.sql.inputs.SyncGroupSchemaTableArgs.Builder]*):
        com.pulumi.azurenative.sql.inputs.SyncGroupSchemaArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sql.inputs.SyncGroupSchemaTableArgs.builder
      builder.tables(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.sql.inputs.SyncGroupSchemaTableArgs.Builder)
    /**
     * @param columns List of columns in sync group schema.
     * @return builder
     */
    inline def columns(args: Endofunction[com.pulumi.azurenative.sql.inputs.SyncGroupSchemaTableColumnArgs.Builder]*):
        com.pulumi.azurenative.sql.inputs.SyncGroupSchemaTableArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sql.inputs.SyncGroupSchemaTableColumnArgs.builder
      builder.columns(args.map(_(argsBuilder).build)*)
