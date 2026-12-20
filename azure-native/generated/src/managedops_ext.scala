package org.ukiba.ko_pulumi
package azurenative

object managedops_ext:
  extension (builder: com.pulumi.azurenative.managedops.ManagedOpArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.managedops.inputs.ManagedOpsPropertiesArgs.Builder]):
        com.pulumi.azurenative.managedops.ManagedOpArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managedops.inputs.ManagedOpsPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managedops.inputs.DesiredConfigurationArgs.Builder)
    /**
     * @param azureMonitorInsights Configuration for the Azure Monitor Insights service.
     * @return builder
     */
    inline def azureMonitorInsights(args: Endofunction[com.pulumi.azurenative.managedops.inputs.AzureMonitorConfigurationArgs.Builder]):
        com.pulumi.azurenative.managedops.inputs.DesiredConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managedops.inputs.AzureMonitorConfigurationArgs.builder
      builder.azureMonitorInsights(args(argsBuilder).build)

    /**
     * @param changeTrackingAndInventory Configuration for the Change Tracking and Inventory service.
     * @return builder
     */
    inline def changeTrackingAndInventory(args: Endofunction[com.pulumi.azurenative.managedops.inputs.ChangeTrackingConfigurationArgs.Builder]):
        com.pulumi.azurenative.managedops.inputs.DesiredConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managedops.inputs.ChangeTrackingConfigurationArgs.builder
      builder.changeTrackingAndInventory(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managedops.inputs.ManagedOpsPropertiesArgs.Builder)
    /**
     * @param desiredConfiguration Desired configuration input by the user.
     * @return builder
     */
    inline def desiredConfiguration(args: Endofunction[com.pulumi.azurenative.managedops.inputs.DesiredConfigurationArgs.Builder]):
        com.pulumi.azurenative.managedops.inputs.ManagedOpsPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managedops.inputs.DesiredConfigurationArgs.builder
      builder.desiredConfiguration(args(argsBuilder).build)
