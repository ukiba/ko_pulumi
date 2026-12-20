package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object monitor:
  /**
   * An action group resource.
   * 
   * Uses Azure REST API version 2024-10-01-preview.
   * 
   * Other available API versions: 2018-03-01, 2022-06-01, 2023-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:monitor:ActionGroup SampleActionGroup /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Insights/actionGroups/{actionGroupName}
   * ```
   */
  inline def ActionGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.ActionGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.ActionGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.monitor.ActionGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Activity Log Alert rule resource.
   * 
   * Uses Azure REST API version 2020-10-01.
   * 
   * Other available API versions: 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ActivityLogAlert(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.ActivityLogAlertArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.ActivityLogAlertArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.monitor.ActivityLogAlert(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An authentication setting in a health model
   * 
   * Uses Azure REST API version 2025-05-03-preview.
   */
  inline def AuthenticationSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.AuthenticationSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.monitor.AuthenticationSettingArgs.builder
    com.pulumi.azurenative.monitor.AuthenticationSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The autoscale setting resource.
   * 
   * Uses Azure REST API version 2021-05-01-preview.
   */
  inline def AutoscaleSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.AutoscaleSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.AutoscaleSettingArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.monitor.AutoscaleSetting(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Azure Monitor Workspace definition
   * 
   * Uses Azure REST API version 2023-04-03. In version 2.x of the Azure Native provider, it used API version 2023-04-03.
   * 
   * Other available API versions: 2023-10-01-preview, 2025-05-03-preview, 2025-10-03, 2025-10-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AzureMonitorWorkspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.AzureMonitorWorkspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.AzureMonitorWorkspaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.monitor.AzureMonitorWorkspace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of ARM tracked top level resource.
   * 
   * Uses Azure REST API version 2022-06-01.
   * 
   * Other available API versions: 2024-03-11. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DataCollectionEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.DataCollectionEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.DataCollectionEndpointArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.monitor.DataCollectionEndpoint(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of ARM tracked top level resource.
   * 
   * Uses Azure REST API version 2022-06-01.
   * 
   * Other available API versions: 2024-03-11. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DataCollectionRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.DataCollectionRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.DataCollectionRuleArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.monitor.DataCollectionRule(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of generic ARM proxy resource.
   * 
   * Uses Azure REST API version 2022-06-01.
   * 
   * Other available API versions: 2024-03-11. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DataCollectionRuleAssociation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.DataCollectionRuleAssociationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.monitor.DataCollectionRuleAssociationArgs.builder
    com.pulumi.azurenative.monitor.DataCollectionRuleAssociation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The diagnostic setting resource.
   * 
   * Uses Azure REST API version 2021-05-01-preview.
   */
  inline def DiagnosticSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.DiagnosticSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.DiagnosticSettingArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.monitor.DiagnosticSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A discovery rule which automatically finds entities and relationships in a health model based on an Azure Resource Graph query
   * 
   * Uses Azure REST API version 2025-05-03-preview.
   */
  inline def DiscoveryRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.DiscoveryRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.monitor.DiscoveryRuleArgs.builder
    com.pulumi.azurenative.monitor.DiscoveryRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An entity (aka node) of a health model
   * 
   * Uses Azure REST API version 2025-05-03-preview.
   */
  inline def Entity(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.EntityArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.monitor.EntityArgs.builder
    com.pulumi.azurenative.monitor.Entity(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A HealthModel resource
   * 
   * Uses Azure REST API version 2025-05-03-preview.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:monitor:HealthModel model1 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Monitor/accounts/{azureMonitorWorkspaceName}/healthmodels/{healthModelName}
   * ```
   */
  inline def HealthModel(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.HealthModelArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.HealthModelArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.monitor.HealthModel(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Issue resource
   * 
   * Uses Azure REST API version 2025-05-03-preview.
   * 
   * Other available API versions: 2025-10-03, 2025-10-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Issue(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.IssueArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.monitor.IssueArgs.builder
    com.pulumi.azurenative.monitor.Issue(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The management group diagnostic setting resource.
   * 
   * Uses Azure REST API version 2021-05-01-preview.
   */
  inline def ManagementGroupDiagnosticSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.ManagementGroupDiagnosticSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.ManagementGroupDiagnosticSettingArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.monitor.ManagementGroupDiagnosticSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The metric alert resource.
   * 
   * Uses Azure REST API version 2018-03-01.
   * 
   * Other available API versions: 2024-03-01-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MetricAlert(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.MetricAlertArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.MetricAlertArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.monitor.MetricAlert(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object MonitorFunctions:
    /**
     * Get an action group.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2018-03-01, 2022-06-01, 2023-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getActionGroup(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetActionGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetActionGroupResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetActionGroupArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getActionGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an action group.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2018-03-01, 2022-06-01, 2023-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getActionGroupPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetActionGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetActionGroupResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetActionGroupPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getActionGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an Activity Log Alert rule.
     * 
     * Uses Azure REST API version 2020-10-01.
     * 
     * Other available API versions: 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getActivityLogAlert(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetActivityLogAlertArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetActivityLogAlertResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetActivityLogAlertArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getActivityLogAlert(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an Activity Log Alert rule.
     * 
     * Uses Azure REST API version 2020-10-01.
     * 
     * Other available API versions: 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getActivityLogAlertPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetActivityLogAlertPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetActivityLogAlertResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetActivityLogAlertPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getActivityLogAlertPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a AuthenticationSetting
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     */
    inline def getAuthenticationSetting(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetAuthenticationSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetAuthenticationSettingResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetAuthenticationSettingArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getAuthenticationSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AuthenticationSetting
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     */
    inline def getAuthenticationSettingPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetAuthenticationSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetAuthenticationSettingResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetAuthenticationSettingPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getAuthenticationSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an autoscale setting
     * 
     * Uses Azure REST API version 2021-05-01-preview.
     */
    inline def getAutoscaleSetting(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetAutoscaleSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetAutoscaleSettingResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetAutoscaleSettingArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getAutoscaleSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an autoscale setting
     * 
     * Uses Azure REST API version 2021-05-01-preview.
     */
    inline def getAutoscaleSettingPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetAutoscaleSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetAutoscaleSettingResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetAutoscaleSettingPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getAutoscaleSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the specified Azure Monitor Workspace
     * 
     * Uses Azure REST API version 2023-04-03.
     * 
     * Other available API versions: 2023-10-01-preview, 2025-05-03-preview, 2025-10-03, 2025-10-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAzureMonitorWorkspace(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetAzureMonitorWorkspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetAzureMonitorWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetAzureMonitorWorkspaceArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getAzureMonitorWorkspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the specified Azure Monitor Workspace
     * 
     * Uses Azure REST API version 2023-04-03.
     * 
     * Other available API versions: 2023-10-01-preview, 2025-05-03-preview, 2025-10-03, 2025-10-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAzureMonitorWorkspacePlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetAzureMonitorWorkspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetAzureMonitorWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetAzureMonitorWorkspacePlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getAzureMonitorWorkspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Definition of ARM tracked top level resource.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2024-03-11. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataCollectionEndpoint(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetDataCollectionEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetDataCollectionEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetDataCollectionEndpointArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getDataCollectionEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Definition of ARM tracked top level resource.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2024-03-11. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataCollectionEndpointPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetDataCollectionEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetDataCollectionEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetDataCollectionEndpointPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getDataCollectionEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Definition of ARM tracked top level resource.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2024-03-11. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataCollectionRule(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetDataCollectionRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetDataCollectionRuleResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetDataCollectionRuleArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getDataCollectionRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Definition of ARM tracked top level resource.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2024-03-11. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataCollectionRulePlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetDataCollectionRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetDataCollectionRuleResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetDataCollectionRulePlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getDataCollectionRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Definition of generic ARM proxy resource.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2024-03-11. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataCollectionRuleAssociation(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetDataCollectionRuleAssociationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetDataCollectionRuleAssociationResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetDataCollectionRuleAssociationArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getDataCollectionRuleAssociation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Definition of generic ARM proxy resource.
     * 
     * Uses Azure REST API version 2022-06-01.
     * 
     * Other available API versions: 2024-03-11. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataCollectionRuleAssociationPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetDataCollectionRuleAssociationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetDataCollectionRuleAssociationResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetDataCollectionRuleAssociationPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getDataCollectionRuleAssociationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the active diagnostic settings for the specified resource.
     * 
     * Uses Azure REST API version 2021-05-01-preview.
     */
    inline def getDiagnosticSetting(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetDiagnosticSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetDiagnosticSettingResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetDiagnosticSettingArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getDiagnosticSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the active diagnostic settings for the specified resource.
     * 
     * Uses Azure REST API version 2021-05-01-preview.
     */
    inline def getDiagnosticSettingPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetDiagnosticSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetDiagnosticSettingResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetDiagnosticSettingPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getDiagnosticSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DiscoveryRule
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     */
    inline def getDiscoveryRule(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetDiscoveryRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetDiscoveryRuleResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetDiscoveryRuleArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getDiscoveryRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DiscoveryRule
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     */
    inline def getDiscoveryRulePlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetDiscoveryRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetDiscoveryRuleResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetDiscoveryRulePlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getDiscoveryRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Entity
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     */
    inline def getEntity(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetEntityArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetEntityResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetEntityArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getEntity(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Entity
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     */
    inline def getEntityPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetEntityPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetEntityResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetEntityPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getEntityPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a HealthModel
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     */
    inline def getHealthModel(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetHealthModelArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetHealthModelResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetHealthModelArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getHealthModel(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a HealthModel
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     */
    inline def getHealthModelPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetHealthModelPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetHealthModelResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetHealthModelPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getHealthModelPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get issue properties
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     * 
     * Other available API versions: 2025-10-03, 2025-10-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIssue(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetIssueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetIssueResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetIssueArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getIssue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get issue properties
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     * 
     * Other available API versions: 2025-10-03, 2025-10-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIssuePlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetIssuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetIssueResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetIssuePlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getIssuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the active management group diagnostic settings for the specified resource.
     * 
     * Uses Azure REST API version 2021-05-01-preview.
     */
    inline def getManagementGroupDiagnosticSetting(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetManagementGroupDiagnosticSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetManagementGroupDiagnosticSettingResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetManagementGroupDiagnosticSettingArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getManagementGroupDiagnosticSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the active management group diagnostic settings for the specified resource.
     * 
     * Uses Azure REST API version 2021-05-01-preview.
     */
    inline def getManagementGroupDiagnosticSettingPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetManagementGroupDiagnosticSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetManagementGroupDiagnosticSettingResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetManagementGroupDiagnosticSettingPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getManagementGroupDiagnosticSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve an alert rule definition.
     * 
     * Uses Azure REST API version 2018-03-01.
     * 
     * Other available API versions: 2024-03-01-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMetricAlert(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetMetricAlertArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetMetricAlertResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetMetricAlertArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getMetricAlert(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve an alert rule definition.
     * 
     * Uses Azure REST API version 2018-03-01.
     * 
     * Other available API versions: 2024-03-01-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMetricAlertPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetMetricAlertPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetMetricAlertResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetMetricAlertPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getMetricAlertPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the specific pipeline group instance.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2023-10-01-preview, 2025-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPipelineGroup(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetPipelineGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetPipelineGroupResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetPipelineGroupArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getPipelineGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the specific pipeline group instance.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2023-10-01-preview, 2025-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPipelineGroupPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetPipelineGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetPipelineGroupResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetPipelineGroupPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getPipelineGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     * 
     * Other available API versions: 2021-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     * 
     * Other available API versions: 2021-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a Azure Monitor PrivateLinkScope.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     * 
     * Other available API versions: 2021-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateLinkScope(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetPrivateLinkScopeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetPrivateLinkScopeResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetPrivateLinkScopeArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getPrivateLinkScope(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a Azure Monitor PrivateLinkScope.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     * 
     * Other available API versions: 2021-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateLinkScopePlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetPrivateLinkScopePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetPrivateLinkScopeResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetPrivateLinkScopePlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getPrivateLinkScopePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a scoped resource in a private link scope.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     * 
     * Other available API versions: 2021-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateLinkScopedResource(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetPrivateLinkScopedResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetPrivateLinkScopedResourceResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetPrivateLinkScopedResourceArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getPrivateLinkScopedResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a scoped resource in a private link scope.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     * 
     * Other available API versions: 2021-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateLinkScopedResourcePlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetPrivateLinkScopedResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetPrivateLinkScopedResourceResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetPrivateLinkScopedResourcePlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getPrivateLinkScopedResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Relationship
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     */
    inline def getRelationship(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetRelationshipArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetRelationshipResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetRelationshipArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getRelationship(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Relationship
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     */
    inline def getRelationshipPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetRelationshipPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetRelationshipResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetRelationshipPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getRelationshipPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve an scheduled query rule definition.
     * 
     * Uses Azure REST API version 2026-03-01.
     * 
     * Other available API versions: 2023-12-01, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScheduledQueryRule(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetScheduledQueryRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetScheduledQueryRuleResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetScheduledQueryRuleArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getScheduledQueryRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve an scheduled query rule definition.
     * 
     * Uses Azure REST API version 2026-03-01.
     * 
     * Other available API versions: 2023-12-01, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScheduledQueryRulePlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetScheduledQueryRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetScheduledQueryRuleResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetScheduledQueryRulePlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getScheduledQueryRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SignalDefinition
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     */
    inline def getSignalDefinition(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetSignalDefinitionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetSignalDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetSignalDefinitionArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getSignalDefinition(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SignalDefinition
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     */
    inline def getSignalDefinitionPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetSignalDefinitionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetSignalDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetSignalDefinitionPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getSignalDefinitionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an SLI resource.
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     */
    inline def getSli(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetSliArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetSliResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetSliArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getSli(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an SLI resource.
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     */
    inline def getSliPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetSliPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetSliResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetSliPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getSliPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the active subscription diagnostic settings for the specified resource.
     * 
     * Uses Azure REST API version 2021-05-01-preview.
     */
    inline def getSubscriptionDiagnosticSetting(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetSubscriptionDiagnosticSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetSubscriptionDiagnosticSettingResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetSubscriptionDiagnosticSettingArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getSubscriptionDiagnosticSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the active subscription diagnostic settings for the specified resource.
     * 
     * Uses Azure REST API version 2021-05-01-preview.
     */
    inline def getSubscriptionDiagnosticSettingPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetSubscriptionDiagnosticSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetSubscriptionDiagnosticSettingResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetSubscriptionDiagnosticSettingPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getSubscriptionDiagnosticSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a tenant action group.
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     */
    inline def getTenantActionGroup(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetTenantActionGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.GetTenantActionGroupResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetTenantActionGroupArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getTenantActionGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a tenant action group.
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     */
    inline def getTenantActionGroupPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.GetTenantActionGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.GetTenantActionGroupResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.GetTenantActionGroupPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.getTenantActionGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists the diagnostic settings categories for the specified resource.
     * 
     * Uses Azure REST API version 2021-05-01-preview.
     */
    inline def listDiagnosticSettingsCategory(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ListDiagnosticSettingsCategoryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.ListDiagnosticSettingsCategoryResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ListDiagnosticSettingsCategoryArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.listDiagnosticSettingsCategory(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists the diagnostic settings categories for the specified resource.
     * 
     * Uses Azure REST API version 2021-05-01-preview.
     */
    inline def listDiagnosticSettingsCategoryPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ListDiagnosticSettingsCategoryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.ListDiagnosticSettingsCategoryResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ListDiagnosticSettingsCategoryPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.listDiagnosticSettingsCategoryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List all alerts in the issue - this method uses pagination to return all alerts
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     * 
     * Other available API versions: 2025-10-03, 2025-10-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIssueAlerts(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ListIssueAlertsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.ListIssueAlertsResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ListIssueAlertsArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.listIssueAlerts(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List all alerts in the issue - this method uses pagination to return all alerts
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     * 
     * Other available API versions: 2025-10-03, 2025-10-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIssueAlertsPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ListIssueAlertsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.ListIssueAlertsResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ListIssueAlertsPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.listIssueAlertsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List all resources in the issue - this method uses pagination to return all resources
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     * 
     * Other available API versions: 2025-10-03, 2025-10-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIssueResources(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ListIssueResourcesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.monitor.outputs.ListIssueResourcesResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ListIssueResourcesArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.listIssueResources(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List all resources in the issue - this method uses pagination to return all resources
     * 
     * Uses Azure REST API version 2025-05-03-preview.
     * 
     * Other available API versions: 2025-10-03, 2025-10-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIssueResourcesPlain(args: Endofunction[com.pulumi.azurenative.monitor.inputs.ListIssueResourcesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.monitor.outputs.ListIssueResourcesResult] =
      val argsBuilder = com.pulumi.azurenative.monitor.inputs.ListIssueResourcesPlainArgs.builder
      com.pulumi.azurenative.monitor.MonitorFunctions.listIssueResourcesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A pipeline group definition.
   * 
   * Uses Azure REST API version 2024-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2023-10-01-preview, 2025-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PipelineGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.PipelineGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.PipelineGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.monitor.PipelineGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The private endpoint connection resource.
   * 
   * Uses Azure REST API version 2023-06-01-preview.
   * 
   * Other available API versions: 2021-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.monitor.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.monitor.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Azure Monitor PrivateLinkScope definition.
   * 
   * Uses Azure REST API version 2023-06-01-preview.
   * 
   * Other available API versions: 2021-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateLinkScope(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.PrivateLinkScopeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.PrivateLinkScopeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.monitor.PrivateLinkScope(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A private link scoped resource
   * 
   * Uses Azure REST API version 2023-06-01-preview.
   * 
   * Other available API versions: 2021-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateLinkScopedResource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.PrivateLinkScopedResourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.PrivateLinkScopedResourceArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.monitor.PrivateLinkScopedResource(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A relationship (aka edge) between two entities in a health model
   * 
   * Uses Azure REST API version 2025-05-03-preview.
   */
  inline def Relationship(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.RelationshipArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.monitor.RelationshipArgs.builder
    com.pulumi.azurenative.monitor.Relationship(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The scheduled query rule resource.
   * 
   * Uses Azure REST API version 2026-03-01.
   * 
   * Other available API versions: 2023-12-01, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native monitor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ScheduledQueryRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.ScheduledQueryRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.ScheduledQueryRuleArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.monitor.ScheduledQueryRule(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A signal definition in a health model
   * 
   * Uses Azure REST API version 2025-05-03-preview.
   */
  inline def SignalDefinition(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.SignalDefinitionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.monitor.SignalDefinitionArgs.builder
    com.pulumi.azurenative.monitor.SignalDefinition(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents an SLI resource within the ProviderHub.
   * 
   * Uses Azure REST API version 2025-03-01-preview.
   */
  inline def Sli(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.SliArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.monitor.SliArgs.builder
    com.pulumi.azurenative.monitor.Sli(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The subscription diagnostic setting resource.
   * 
   * Uses Azure REST API version 2021-05-01-preview.
   */
  inline def SubscriptionDiagnosticSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.SubscriptionDiagnosticSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.SubscriptionDiagnosticSettingArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.monitor.SubscriptionDiagnosticSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A tenant action group resource.
   * 
   * Uses Azure REST API version 2023-05-01-preview.
   */
  inline def TenantActionGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.monitor.TenantActionGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.monitor.TenantActionGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.monitor.TenantActionGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
