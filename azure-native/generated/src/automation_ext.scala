package org.ukiba.ko_pulumi
package azurenative

object automation_ext:
  extension (builder: com.pulumi.azurenative.automation.AutomationAccountArgs.Builder)
    /**
     * @param encryption Set the encryption properties for the automation account
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.automation.inputs.EncryptionPropertiesArgs.Builder]):
        com.pulumi.azurenative.automation.AutomationAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.EncryptionPropertiesArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity Sets the identity property for automation account
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.automation.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.automation.AutomationAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku Gets or sets account SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.automation.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.automation.AutomationAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.ConnectionArgs.Builder)
    /**
     * @param connectionType Gets or sets the connectionType of the connection.
     * @return builder
     */
    inline def connectionType(args: Endofunction[com.pulumi.azurenative.automation.inputs.ConnectionTypeAssociationPropertyArgs.Builder]):
        com.pulumi.azurenative.automation.ConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ConnectionTypeAssociationPropertyArgs.builder
      builder.connectionType(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.ConnectionTypeArgs.Builder)
    /**
     * @param fieldDefinitions Gets or sets the field definitions of the connection type.
     * @return builder
     */
    inline def fieldDefinitions(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.automation.inputs.FieldDefinitionArgs.Builder, com.pulumi.azurenative.automation.inputs.FieldDefinitionArgs]]):
        com.pulumi.azurenative.automation.ConnectionTypeArgs.Builder =
      builder.fieldDefinitions(entries(MapEntries.empty(args => args(com.pulumi.azurenative.automation.inputs.FieldDefinitionArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.automation.DscConfigurationArgs.Builder)
    /**
     * @param parameters Gets or sets the configuration parameters.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.automation.inputs.DscConfigurationParameterArgs.Builder, com.pulumi.azurenative.automation.inputs.DscConfigurationParameterArgs]]):
        com.pulumi.azurenative.automation.DscConfigurationArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.automation.inputs.DscConfigurationParameterArgs.builder).build)).asJava)

    /**
     * @param source Gets or sets the source.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.automation.inputs.ContentSourceArgs.Builder]):
        com.pulumi.azurenative.automation.DscConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ContentSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.DscNodeConfigurationArgs.Builder)
    /**
     * @param configuration Gets or sets the configuration of the node.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.automation.inputs.DscConfigurationAssociationPropertyArgs.Builder]):
        com.pulumi.azurenative.automation.DscNodeConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.DscConfigurationAssociationPropertyArgs.builder
      builder.configuration(args(argsBuilder).build)

    /**
     * @param source Gets or sets the source.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.automation.inputs.ContentSourceArgs.Builder]):
        com.pulumi.azurenative.automation.DscNodeConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ContentSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.HybridRunbookWorkerGroupArgs.Builder)
    /**
     * @param credential Sets the credential of a worker group.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.automation.inputs.RunAsCredentialAssociationPropertyArgs.Builder]):
        com.pulumi.azurenative.automation.HybridRunbookWorkerGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.RunAsCredentialAssociationPropertyArgs.builder
      builder.credential(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.JobScheduleArgs.Builder)
    /**
     * @param runbook Gets or sets the runbook.
     * @return builder
     */
    inline def runbook(args: Endofunction[com.pulumi.azurenative.automation.inputs.RunbookAssociationPropertyArgs.Builder]):
        com.pulumi.azurenative.automation.JobScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.RunbookAssociationPropertyArgs.builder
      builder.runbook(args(argsBuilder).build)

    /**
     * @param schedule Gets or sets the schedule.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.automation.inputs.ScheduleAssociationPropertyArgs.Builder]):
        com.pulumi.azurenative.automation.JobScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ScheduleAssociationPropertyArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.ModuleArgs.Builder)
    /**
     * @param contentLink Gets or sets the module content link.
     * @return builder
     */
    inline def contentLink(args: Endofunction[com.pulumi.azurenative.automation.inputs.ContentLinkArgs.Builder]):
        com.pulumi.azurenative.automation.ModuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ContentLinkArgs.builder
      builder.contentLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.PackageArgs.Builder)
    /**
     * @param allOf The resource model definition for an Azure Resource Manager tracked top level resource which has &#39;tags&#39; and a &#39;location&#39;
     * @return builder
     */
    inline def allOf(args: Endofunction[com.pulumi.azurenative.automation.inputs.TrackedResourceArgs.Builder]):
        com.pulumi.azurenative.automation.PackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.TrackedResourceArgs.builder
      builder.allOf(args(argsBuilder).build)

    /**
     * @param contentLink Gets or sets the package content link.
     * @return builder
     */
    inline def contentLink(args: Endofunction[com.pulumi.azurenative.automation.inputs.ContentLinkArgs.Builder]):
        com.pulumi.azurenative.automation.PackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ContentLinkArgs.builder
      builder.contentLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.PowerShell72ModuleArgs.Builder)
    /**
     * @param contentLink Sets the hash.
     * @return builder
     */
    inline def contentLink(args: Endofunction[com.pulumi.azurenative.automation.inputs.ContentLinkArgs.Builder]):
        com.pulumi.azurenative.automation.PowerShell72ModuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ContentLinkArgs.builder
      builder.contentLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint Private endpoint which the connection belongs to.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.automation.inputs.PrivateEndpointPropertyArgs.Builder]):
        com.pulumi.azurenative.automation.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.PrivateEndpointPropertyArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Connection State of the Private Endpoint Connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.automation.inputs.PrivateLinkServiceConnectionStatePropertyArgs.Builder]):
        com.pulumi.azurenative.automation.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.PrivateLinkServiceConnectionStatePropertyArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.Python2PackageArgs.Builder)
    /**
     * @param contentLink Gets or sets the module content link.
     * @return builder
     */
    inline def contentLink(args: Endofunction[com.pulumi.azurenative.automation.inputs.ContentLinkArgs.Builder]):
        com.pulumi.azurenative.automation.Python2PackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ContentLinkArgs.builder
      builder.contentLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.Python3PackageArgs.Builder)
    /**
     * @param contentLink Gets or sets the module content link.
     * @return builder
     */
    inline def contentLink(args: Endofunction[com.pulumi.azurenative.automation.inputs.ContentLinkArgs.Builder]):
        com.pulumi.azurenative.automation.Python3PackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ContentLinkArgs.builder
      builder.contentLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.RunbookArgs.Builder)
    /**
     * @param draft Gets or sets the draft runbook properties.
     * @return builder
     */
    inline def draft(args: Endofunction[com.pulumi.azurenative.automation.inputs.RunbookDraftArgs.Builder]):
        com.pulumi.azurenative.automation.RunbookArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.RunbookDraftArgs.builder
      builder.draft(args(argsBuilder).build)

    /**
     * @param publishContentLink Gets or sets the published runbook content link.
     * @return builder
     */
    inline def publishContentLink(args: Endofunction[com.pulumi.azurenative.automation.inputs.ContentLinkArgs.Builder]):
        com.pulumi.azurenative.automation.RunbookArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ContentLinkArgs.builder
      builder.publishContentLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.ScheduleArgs.Builder)
    /**
     * @param advancedSchedule Gets or sets the AdvancedSchedule.
     * @return builder
     */
    inline def advancedSchedule(args: Endofunction[com.pulumi.azurenative.automation.inputs.AdvancedScheduleArgs.Builder]):
        com.pulumi.azurenative.automation.ScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.AdvancedScheduleArgs.builder
      builder.advancedSchedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.SoftwareUpdateConfigurationByNameArgs.Builder)
    /**
     * @param error Details of provisioning error
     * @return builder
     */
    inline def error(args: Endofunction[com.pulumi.azurenative.automation.inputs.AutomationErrorResponseArgs.Builder]):
        com.pulumi.azurenative.automation.SoftwareUpdateConfigurationByNameArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.AutomationErrorResponseArgs.builder
      builder.error(args(argsBuilder).build)

    /**
     * @param scheduleInfo Schedule information for the Software update configuration
     * @return builder
     */
    inline def scheduleInfo(args: Endofunction[com.pulumi.azurenative.automation.inputs.SUCSchedulePropertiesArgs.Builder]):
        com.pulumi.azurenative.automation.SoftwareUpdateConfigurationByNameArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.SUCSchedulePropertiesArgs.builder
      builder.scheduleInfo(args(argsBuilder).build)

    /**
     * @param tasks Tasks information for the Software update configuration.
     * @return builder
     */
    inline def tasks(args: Endofunction[com.pulumi.azurenative.automation.inputs.SoftwareUpdateConfigurationTasksArgs.Builder]):
        com.pulumi.azurenative.automation.SoftwareUpdateConfigurationByNameArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.SoftwareUpdateConfigurationTasksArgs.builder
      builder.tasks(args(argsBuilder).build)

    /**
     * @param updateConfiguration update specific properties for the Software update configuration
     * @return builder
     */
    inline def updateConfiguration(args: Endofunction[com.pulumi.azurenative.automation.inputs.UpdateConfigurationArgs.Builder]):
        com.pulumi.azurenative.automation.SoftwareUpdateConfigurationByNameArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.UpdateConfigurationArgs.builder
      builder.updateConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.SourceControlArgs.Builder)
    /**
     * @param securityToken The authorization token for the repo of the source control.
     * @return builder
     */
    inline def securityToken(args: Endofunction[com.pulumi.azurenative.automation.inputs.SourceControlSecurityTokenPropertiesArgs.Builder]):
        com.pulumi.azurenative.automation.SourceControlArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.SourceControlSecurityTokenPropertiesArgs.builder
      builder.securityToken(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.WebhookArgs.Builder)
    /**
     * @param runbook Gets or sets the runbook.
     * @return builder
     */
    inline def runbook(args: Endofunction[com.pulumi.azurenative.automation.inputs.RunbookAssociationPropertyArgs.Builder]):
        com.pulumi.azurenative.automation.WebhookArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.RunbookAssociationPropertyArgs.builder
      builder.runbook(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.inputs.AdvancedScheduleArgs.Builder)
    /**
     * @param monthlyOccurrences Occurrences of days within a month.
     * @return builder
     */
    inline def monthlyOccurrences(args: Endofunction[com.pulumi.azurenative.automation.inputs.AdvancedScheduleMonthlyOccurrenceArgs.Builder]*):
        com.pulumi.azurenative.automation.inputs.AdvancedScheduleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.automation.inputs.AdvancedScheduleMonthlyOccurrenceArgs.builder
      builder.monthlyOccurrences(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.automation.inputs.AzureQueryPropertiesArgs.Builder)
    /**
     * @param tagSettings Tag settings for the VM.
     * @return builder
     */
    inline def tagSettings(args: Endofunction[com.pulumi.azurenative.automation.inputs.TagSettingsPropertiesArgs.Builder]):
        com.pulumi.azurenative.automation.inputs.AzureQueryPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.TagSettingsPropertiesArgs.builder
      builder.tagSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.inputs.ContentLinkArgs.Builder)
    /**
     * @param contentHash Gets or sets the hash.
     * @return builder
     */
    inline def contentHash(args: Endofunction[com.pulumi.azurenative.automation.inputs.ContentHashArgs.Builder]):
        com.pulumi.azurenative.automation.inputs.ContentLinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ContentHashArgs.builder
      builder.contentHash(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.inputs.ContentSourceArgs.Builder)
    /**
     * @param hash Gets or sets the hash.
     * @return builder
     */
    inline def hash(args: Endofunction[com.pulumi.azurenative.automation.inputs.ContentHashArgs.Builder]):
        com.pulumi.azurenative.automation.inputs.ContentSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ContentHashArgs.builder
      builder.hash(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.inputs.EncryptionPropertiesArgs.Builder)
    /**
     * @param identity User identity used for CMK.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.automation.inputs.EncryptionPropertiesIdentityArgs.Builder]):
        com.pulumi.azurenative.automation.inputs.EncryptionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.EncryptionPropertiesIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param keyVaultProperties Key vault properties.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.automation.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.automation.inputs.EncryptionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.inputs.RunbookDraftArgs.Builder)
    /**
     * @param draftContentLink Gets or sets the draft runbook content link.
     * @return builder
     */
    inline def draftContentLink(args: Endofunction[com.pulumi.azurenative.automation.inputs.ContentLinkArgs.Builder]):
        com.pulumi.azurenative.automation.inputs.RunbookDraftArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ContentLinkArgs.builder
      builder.draftContentLink(args(argsBuilder).build)

    /**
     * @param parameters Gets or sets the runbook draft parameters.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.automation.inputs.RunbookParameterArgs.Builder, com.pulumi.azurenative.automation.inputs.RunbookParameterArgs]]):
        com.pulumi.azurenative.automation.inputs.RunbookDraftArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.automation.inputs.RunbookParameterArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.automation.inputs.SUCSchedulePropertiesArgs.Builder)
    /**
     * @param advancedSchedule Gets or sets the advanced schedule.
     * @return builder
     */
    inline def advancedSchedule(args: Endofunction[com.pulumi.azurenative.automation.inputs.AdvancedScheduleArgs.Builder]):
        com.pulumi.azurenative.automation.inputs.SUCSchedulePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.AdvancedScheduleArgs.builder
      builder.advancedSchedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.inputs.SoftwareUpdateConfigurationTasksArgs.Builder)
    /**
     * @param postTask Post task properties.
     * @return builder
     */
    inline def postTask(args: Endofunction[com.pulumi.azurenative.automation.inputs.TaskPropertiesArgs.Builder]):
        com.pulumi.azurenative.automation.inputs.SoftwareUpdateConfigurationTasksArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.TaskPropertiesArgs.builder
      builder.postTask(args(argsBuilder).build)

    /**
     * @param preTask Pre task properties.
     * @return builder
     */
    inline def preTask(args: Endofunction[com.pulumi.azurenative.automation.inputs.TaskPropertiesArgs.Builder]):
        com.pulumi.azurenative.automation.inputs.SoftwareUpdateConfigurationTasksArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.TaskPropertiesArgs.builder
      builder.preTask(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.automation.inputs.TargetPropertiesArgs.Builder)
    /**
     * @param azureQueries List of Azure queries in the software update configuration.
     * @return builder
     */
    inline def azureQueries(args: Endofunction[com.pulumi.azurenative.automation.inputs.AzureQueryPropertiesArgs.Builder]*):
        com.pulumi.azurenative.automation.inputs.TargetPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.automation.inputs.AzureQueryPropertiesArgs.builder
      builder.azureQueries(args.map(_(argsBuilder).build)*)

    /**
     * @param nonAzureQueries List of non Azure queries in the software update configuration.
     * @return builder
     */
    inline def nonAzureQueries(args: Endofunction[com.pulumi.azurenative.automation.inputs.NonAzureQueryPropertiesArgs.Builder]*):
        com.pulumi.azurenative.automation.inputs.TargetPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.automation.inputs.NonAzureQueryPropertiesArgs.builder
      builder.nonAzureQueries(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.automation.inputs.UpdateConfigurationArgs.Builder)
    /**
     * @param linux Linux specific update configuration.
     * @return builder
     */
    inline def linux(args: Endofunction[com.pulumi.azurenative.automation.inputs.LinuxPropertiesArgs.Builder]):
        com.pulumi.azurenative.automation.inputs.UpdateConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.LinuxPropertiesArgs.builder
      builder.linux(args(argsBuilder).build)

    /**
     * @param targets Group targets for the software update configuration.
     * @return builder
     */
    inline def targets(args: Endofunction[com.pulumi.azurenative.automation.inputs.TargetPropertiesArgs.Builder]):
        com.pulumi.azurenative.automation.inputs.UpdateConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.TargetPropertiesArgs.builder
      builder.targets(args(argsBuilder).build)

    /**
     * @param windows Windows specific update configuration.
     * @return builder
     */
    inline def windows(args: Endofunction[com.pulumi.azurenative.automation.inputs.WindowsPropertiesArgs.Builder]):
        com.pulumi.azurenative.automation.inputs.UpdateConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.WindowsPropertiesArgs.builder
      builder.windows(args(argsBuilder).build)
