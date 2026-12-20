package org.ukiba.ko_pulumi
package azurenative

object operationalinsights_ext:
  extension (builder: com.pulumi.azurenative.operationalinsights.ClusterArgs.Builder)
    /**
     * @param identity Resource&#39;s identity.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.operationalinsights.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param keyVaultProperties The associated key properties.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.operationalinsights.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

    /**
     * @param sku The sku properties.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.ClusterSkuArgs.Builder]):
        com.pulumi.azurenative.operationalinsights.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.ClusterSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.operationalinsights.MachineGroupArgs.Builder)
    /**
     * @param machines References of the machines in this group. The hints within each reference do not represent the current value of the corresponding fields. They are a snapshot created during the last time the machine group was updated.
     * @return builder
     */
    inline def machines(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.MachineReferenceWithHintsArgs.Builder]*):
        com.pulumi.azurenative.operationalinsights.MachineGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.MachineReferenceWithHintsArgs.builder
      builder.machines(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.operationalinsights.QueryArgs.Builder)
    /**
     * @param related The related metadata items for the function.
     * @return builder
     */
    inline def related(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.LogAnalyticsQueryPackQueryPropertiesRelatedArgs.Builder]):
        com.pulumi.azurenative.operationalinsights.QueryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.LogAnalyticsQueryPackQueryPropertiesRelatedArgs.builder
      builder.related(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.operationalinsights.SavedSearchArgs.Builder)
    /**
     * @param tags The tags attached to the saved search.
     * @return builder
     */
    inline def tags(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.TagArgs.Builder]*):
        com.pulumi.azurenative.operationalinsights.SavedSearchArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.TagArgs.builder
      builder.tags(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.operationalinsights.StorageInsightConfigArgs.Builder)
    /**
     * @param storageAccount The storage account connection details
     * @return builder
     */
    inline def storageAccount(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.StorageAccountArgs.Builder]):
        com.pulumi.azurenative.operationalinsights.StorageInsightConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.StorageAccountArgs.builder
      builder.storageAccount(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.operationalinsights.SummaryLogArgs.Builder)
    /**
     * @param ruleDefinition Rule definition parameters.
     * @return builder
     */
    inline def ruleDefinition(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.RuleDefinitionArgs.Builder]):
        com.pulumi.azurenative.operationalinsights.SummaryLogArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.RuleDefinitionArgs.builder
      builder.ruleDefinition(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.operationalinsights.TableArgs.Builder)
    /**
     * @param restoredLogs Parameters of the restore operation that initiated this table.
     * @return builder
     */
    inline def restoredLogs(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.RestoredLogsArgs.Builder]):
        com.pulumi.azurenative.operationalinsights.TableArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.RestoredLogsArgs.builder
      builder.restoredLogs(args(argsBuilder).build)

    /**
     * @param schema Table schema.
     * @return builder
     */
    inline def schema(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.SchemaArgs.Builder]):
        com.pulumi.azurenative.operationalinsights.TableArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.SchemaArgs.builder
      builder.schema(args(argsBuilder).build)

    /**
     * @param searchResults Parameters of the search job that initiated this table.
     * @return builder
     */
    inline def searchResults(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.SearchResultsArgs.Builder]):
        com.pulumi.azurenative.operationalinsights.TableArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.SearchResultsArgs.builder
      builder.searchResults(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.operationalinsights.WorkspaceArgs.Builder)
    /**
     * @param features Workspace features.
     * @return builder
     */
    inline def features(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.WorkspaceFeaturesArgs.Builder]):
        com.pulumi.azurenative.operationalinsights.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.WorkspaceFeaturesArgs.builder
      builder.features(args(argsBuilder).build)

    /**
     * @param identity The identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.operationalinsights.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku The SKU of the workspace.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.WorkspaceSkuArgs.Builder]):
        com.pulumi.azurenative.operationalinsights.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.WorkspaceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param workspaceCapping The daily volume cap for ingestion.
     * @return builder
     */
    inline def workspaceCapping(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.WorkspaceCappingArgs.Builder]):
        com.pulumi.azurenative.operationalinsights.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.WorkspaceCappingArgs.builder
      builder.workspaceCapping(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.operationalinsights.inputs.SchemaArgs.Builder)
    /**
     * @param columns A list of table custom columns.
     * @return builder
     */
    inline def columns(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.ColumnArgs.Builder]*):
        com.pulumi.azurenative.operationalinsights.inputs.SchemaArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.ColumnArgs.builder
      builder.columns(args.map(_(argsBuilder).build)*)
