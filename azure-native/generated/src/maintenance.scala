package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object maintenance:
  /**
   * Configuration Assignment
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-11-01-preview.
   * 
   * Other available API versions: 2022-11-01-preview, 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigurationAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.maintenance.ConfigurationAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.maintenance.ConfigurationAssignmentArgs.builder
    com.pulumi.azurenative.maintenance.ConfigurationAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Configuration Assignment
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-11-01-preview.
   * 
   * Other available API versions: 2022-11-01-preview, 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigurationAssignmentParent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.maintenance.ConfigurationAssignmentParentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.maintenance.ConfigurationAssignmentParentArgs.builder
    com.pulumi.azurenative.maintenance.ConfigurationAssignmentParent(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Configuration Assignment
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigurationAssignmentsForResourceGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.maintenance.ConfigurationAssignmentsForResourceGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.maintenance.ConfigurationAssignmentsForResourceGroupArgs.builder
    com.pulumi.azurenative.maintenance.ConfigurationAssignmentsForResourceGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Configuration Assignment
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigurationAssignmentsForSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.maintenance.ConfigurationAssignmentsForSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.maintenance.ConfigurationAssignmentsForSubscriptionArgs.builder
    com.pulumi.azurenative.maintenance.ConfigurationAssignmentsForSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Maintenance configuration record type
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-11-01-preview.
   * 
   * Other available API versions: 2022-11-01-preview, 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MaintenanceConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.maintenance.MaintenanceConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.maintenance.MaintenanceConfigurationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.maintenance.MaintenanceConfiguration(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object MaintenanceFunctions:
    /**
     * Get configuration assignment for resource..
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationAssignment(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.maintenance.outputs.GetConfigurationAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentArgs.builder
      com.pulumi.azurenative.maintenance.MaintenanceFunctions.getConfigurationAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get configuration assignment for resource..
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationAssignmentPlain(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.maintenance.outputs.GetConfigurationAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentPlainArgs.builder
      com.pulumi.azurenative.maintenance.MaintenanceFunctions.getConfigurationAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get configuration assignment for resource..
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationAssignmentParent(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentParentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.maintenance.outputs.GetConfigurationAssignmentParentResult] =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentParentArgs.builder
      com.pulumi.azurenative.maintenance.MaintenanceFunctions.getConfigurationAssignmentParent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get configuration assignment for resource..
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationAssignmentParentPlain(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentParentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.maintenance.outputs.GetConfigurationAssignmentParentResult] =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentParentPlainArgs.builder
      com.pulumi.azurenative.maintenance.MaintenanceFunctions.getConfigurationAssignmentParentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get configuration assignment for resource..
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationAssignmentsForResourceGroup(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentsForResourceGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.maintenance.outputs.GetConfigurationAssignmentsForResourceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentsForResourceGroupArgs.builder
      com.pulumi.azurenative.maintenance.MaintenanceFunctions.getConfigurationAssignmentsForResourceGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get configuration assignment for resource..
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationAssignmentsForResourceGroupPlain(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentsForResourceGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.maintenance.outputs.GetConfigurationAssignmentsForResourceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentsForResourceGroupPlainArgs.builder
      com.pulumi.azurenative.maintenance.MaintenanceFunctions.getConfigurationAssignmentsForResourceGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get configuration assignment for resource.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationAssignmentsForSubscription(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentsForSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.maintenance.outputs.GetConfigurationAssignmentsForSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentsForSubscriptionArgs.builder
      com.pulumi.azurenative.maintenance.MaintenanceFunctions.getConfigurationAssignmentsForSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get configuration assignment for resource.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationAssignmentsForSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentsForSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.maintenance.outputs.GetConfigurationAssignmentsForSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.GetConfigurationAssignmentsForSubscriptionPlainArgs.builder
      com.pulumi.azurenative.maintenance.MaintenanceFunctions.getConfigurationAssignmentsForSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Configuration record
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMaintenanceConfiguration(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.GetMaintenanceConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.maintenance.outputs.GetMaintenanceConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.GetMaintenanceConfigurationArgs.builder
      com.pulumi.azurenative.maintenance.MaintenanceFunctions.getMaintenanceConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Configuration record
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01, 2023-09-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native maintenance [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMaintenanceConfigurationPlain(args: Endofunction[com.pulumi.azurenative.maintenance.inputs.GetMaintenanceConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.maintenance.outputs.GetMaintenanceConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.maintenance.inputs.GetMaintenanceConfigurationPlainArgs.builder
      com.pulumi.azurenative.maintenance.MaintenanceFunctions.getMaintenanceConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
