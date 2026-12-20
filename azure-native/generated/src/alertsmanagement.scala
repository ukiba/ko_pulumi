package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object alertsmanagement:
  /**
   * Action rule object containing target scope, conditions and suppression logic
   * 
   * Uses Azure REST API version 2019-05-05-preview. In version 2.x of the Azure Native provider, it used API version 2019-05-05-preview.
   */
  inline def ActionRuleByName(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.alertsmanagement.ActionRuleByNameArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.alertsmanagement.ActionRuleByNameArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.alertsmanagement.ActionRuleByName(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Alert processing rule object containing target scopes, conditions and scheduling logic.
   * 
   * Uses Azure REST API version 2021-08-08. In version 2.x of the Azure Native provider, it used API version 2021-08-08.
   * 
   * Other available API versions: 2021-08-08-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native alertsmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AlertProcessingRuleByName(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.alertsmanagement.AlertProcessingRuleByNameArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.alertsmanagement.AlertProcessingRuleByNameArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.alertsmanagement.AlertProcessingRuleByName(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object AlertsmanagementFunctions:
    /**
     * Get a specific action rule
     * 
     * Uses Azure REST API version 2019-05-05-preview.
     */
    inline def getActionRuleByName(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.GetActionRuleByNameArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.alertsmanagement.outputs.GetActionRuleByNameResult] =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.GetActionRuleByNameArgs.builder
      com.pulumi.azurenative.alertsmanagement.AlertsmanagementFunctions.getActionRuleByName(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific action rule
     * 
     * Uses Azure REST API version 2019-05-05-preview.
     */
    inline def getActionRuleByNamePlain(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.GetActionRuleByNamePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.alertsmanagement.outputs.GetActionRuleByNameResult] =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.GetActionRuleByNamePlainArgs.builder
      com.pulumi.azurenative.alertsmanagement.AlertsmanagementFunctions.getActionRuleByNamePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an alert processing rule by name.
     * 
     * Uses Azure REST API version 2021-08-08.
     * 
     * Other available API versions: 2021-08-08-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native alertsmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAlertProcessingRuleByName(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.GetAlertProcessingRuleByNameArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.alertsmanagement.outputs.GetAlertProcessingRuleByNameResult] =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.GetAlertProcessingRuleByNameArgs.builder
      com.pulumi.azurenative.alertsmanagement.AlertsmanagementFunctions.getAlertProcessingRuleByName(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an alert processing rule by name.
     * 
     * Uses Azure REST API version 2021-08-08.
     * 
     * Other available API versions: 2021-08-08-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native alertsmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAlertProcessingRuleByNamePlain(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.GetAlertProcessingRuleByNamePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.alertsmanagement.outputs.GetAlertProcessingRuleByNameResult] =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.GetAlertProcessingRuleByNamePlainArgs.builder
      com.pulumi.azurenative.alertsmanagement.AlertsmanagementFunctions.getAlertProcessingRuleByNamePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get issue properties
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     */
    inline def getIssue(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.GetIssueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.alertsmanagement.outputs.GetIssueResult] =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.GetIssueArgs.builder
      com.pulumi.azurenative.alertsmanagement.AlertsmanagementFunctions.getIssue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get issue properties
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     */
    inline def getIssuePlain(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.GetIssuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.alertsmanagement.outputs.GetIssueResult] =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.GetIssuePlainArgs.builder
      com.pulumi.azurenative.alertsmanagement.AlertsmanagementFunctions.getIssuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve a Prometheus rule group definition.
     * 
     * Uses Azure REST API version 2023-03-01.
     * 
     * Other available API versions: 2021-07-22-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native alertsmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrometheusRuleGroup(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.GetPrometheusRuleGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.alertsmanagement.outputs.GetPrometheusRuleGroupResult] =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.GetPrometheusRuleGroupArgs.builder
      com.pulumi.azurenative.alertsmanagement.AlertsmanagementFunctions.getPrometheusRuleGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve a Prometheus rule group definition.
     * 
     * Uses Azure REST API version 2023-03-01.
     * 
     * Other available API versions: 2021-07-22-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native alertsmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrometheusRuleGroupPlain(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.GetPrometheusRuleGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.alertsmanagement.outputs.GetPrometheusRuleGroupResult] =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.GetPrometheusRuleGroupPlainArgs.builder
      com.pulumi.azurenative.alertsmanagement.AlertsmanagementFunctions.getPrometheusRuleGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific Smart Detector alert rule.
     * 
     * Uses Azure REST API version 2021-04-01.
     * 
     * Other available API versions: 2019-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native alertsmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSmartDetectorAlertRule(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.GetSmartDetectorAlertRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.alertsmanagement.outputs.GetSmartDetectorAlertRuleResult] =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.GetSmartDetectorAlertRuleArgs.builder
      com.pulumi.azurenative.alertsmanagement.AlertsmanagementFunctions.getSmartDetectorAlertRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific Smart Detector alert rule.
     * 
     * Uses Azure REST API version 2021-04-01.
     * 
     * Other available API versions: 2019-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native alertsmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSmartDetectorAlertRulePlain(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.GetSmartDetectorAlertRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.alertsmanagement.outputs.GetSmartDetectorAlertRuleResult] =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.GetSmartDetectorAlertRulePlainArgs.builder
      com.pulumi.azurenative.alertsmanagement.AlertsmanagementFunctions.getSmartDetectorAlertRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List all alerts in the issue - this method uses pagination to return all alerts
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     */
    inline def listIssueAlerts(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ListIssueAlertsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.alertsmanagement.outputs.ListIssueAlertsResult] =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ListIssueAlertsArgs.builder
      com.pulumi.azurenative.alertsmanagement.AlertsmanagementFunctions.listIssueAlerts(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List all alerts in the issue - this method uses pagination to return all alerts
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     */
    inline def listIssueAlertsPlain(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ListIssueAlertsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.alertsmanagement.outputs.ListIssueAlertsResult] =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ListIssueAlertsPlainArgs.builder
      com.pulumi.azurenative.alertsmanagement.AlertsmanagementFunctions.listIssueAlertsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List all resources in the issue - this method uses pagination to return all resources
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     */
    inline def listIssueResources(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ListIssueResourcesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.alertsmanagement.outputs.ListIssueResourcesResult] =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ListIssueResourcesArgs.builder
      com.pulumi.azurenative.alertsmanagement.AlertsmanagementFunctions.listIssueResources(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List all resources in the issue - this method uses pagination to return all resources
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     */
    inline def listIssueResourcesPlain(args: Endofunction[com.pulumi.azurenative.alertsmanagement.inputs.ListIssueResourcesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.alertsmanagement.outputs.ListIssueResourcesResult] =
      val argsBuilder = com.pulumi.azurenative.alertsmanagement.inputs.ListIssueResourcesPlainArgs.builder
      com.pulumi.azurenative.alertsmanagement.AlertsmanagementFunctions.listIssueResourcesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The Issue resource
   * 
   * Uses Azure REST API version 2025-03-01-preview.
   */
  inline def Issue(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.alertsmanagement.IssueArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.alertsmanagement.IssueArgs.builder
    com.pulumi.azurenative.alertsmanagement.Issue(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Prometheus rule group resource.
   * 
   * Uses Azure REST API version 2023-03-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01.
   * 
   * Other available API versions: 2021-07-22-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native alertsmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrometheusRuleGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.alertsmanagement.PrometheusRuleGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.alertsmanagement.PrometheusRuleGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.alertsmanagement.PrometheusRuleGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The alert rule information
   * 
   * Uses Azure REST API version 2021-04-01. In version 2.x of the Azure Native provider, it used API version 2021-04-01.
   * 
   * Other available API versions: 2019-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native alertsmanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SmartDetectorAlertRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.alertsmanagement.SmartDetectorAlertRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.alertsmanagement.SmartDetectorAlertRuleArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.alertsmanagement.SmartDetectorAlertRule(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
