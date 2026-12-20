package org.ukiba.ko_pulumi
package azurenative

object integrationspaces_ext:
  extension (builder: com.pulumi.azurenative.integrationspaces.ApplicationArgs.Builder)
    /**
     * @param trackingDataStores The tracking data stores.
     * @return builder
     */
    inline def trackingDataStores(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.integrationspaces.inputs.TrackingDataStoreArgs.Builder, com.pulumi.azurenative.integrationspaces.inputs.TrackingDataStoreArgs]]):
        com.pulumi.azurenative.integrationspaces.ApplicationArgs.Builder =
      builder.trackingDataStores(entries(MapEntries.empty(args => args(com.pulumi.azurenative.integrationspaces.inputs.TrackingDataStoreArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.integrationspaces.BusinessProcessArgs.Builder)
    /**
     * @param businessProcessMapping The business process mapping.
     * @return builder
     */
    inline def businessProcessMapping(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.integrationspaces.inputs.BusinessProcessMappingItemArgs.Builder, com.pulumi.azurenative.integrationspaces.inputs.BusinessProcessMappingItemArgs]]):
        com.pulumi.azurenative.integrationspaces.BusinessProcessArgs.Builder =
      builder.businessProcessMapping(entries(MapEntries.empty(args => args(com.pulumi.azurenative.integrationspaces.inputs.BusinessProcessMappingItemArgs.builder).build)).asJava)

    /**
     * @param businessProcessStages The business process stages.
     * @return builder
     */
    inline def businessProcessStages(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.integrationspaces.inputs.BusinessProcessStageArgs.Builder, com.pulumi.azurenative.integrationspaces.inputs.BusinessProcessStageArgs]]):
        com.pulumi.azurenative.integrationspaces.BusinessProcessArgs.Builder =
      builder.businessProcessStages(entries(MapEntries.empty(args => args(com.pulumi.azurenative.integrationspaces.inputs.BusinessProcessStageArgs.builder).build)).asJava)

    /**
     * @param identifier The business process identifier.
     * @return builder
     */
    inline def identifier(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.BusinessProcessIdentifierArgs.Builder]):
        com.pulumi.azurenative.integrationspaces.BusinessProcessArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.BusinessProcessIdentifierArgs.builder
      builder.identifier(args(argsBuilder).build)
