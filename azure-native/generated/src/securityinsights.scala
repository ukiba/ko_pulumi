package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object securityinsights:
  /**
   * Represents Microsoft Entra ID data connector.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def AADDataConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.AADDataConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.AADDataConnectorArgs.builder
    com.pulumi.azurenative.securityinsights.AADDataConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents AATP (Azure Advanced Threat Protection) data connector.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def AATPDataConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.AATPDataConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.AATPDataConnectorArgs.builder
    com.pulumi.azurenative.securityinsights.AATPDataConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents ASC (Azure Security Center) data connector.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def ASCDataConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.ASCDataConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.ASCDataConnectorArgs.builder
    com.pulumi.azurenative.securityinsights.ASCDataConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Action for alert rule.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Action(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.ActionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.ActionArgs.builder
    com.pulumi.azurenative.securityinsights.Action(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents Activity entity query.
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   */
  inline def ActivityCustomEntityQuery(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.ActivityCustomEntityQueryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.ActivityCustomEntityQueryArgs.builder
    com.pulumi.azurenative.securityinsights.ActivityCustomEntityQuery(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Settings with single toggle.
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   */
  inline def Anomalies(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.AnomaliesArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.AnomaliesArgs.builder
    com.pulumi.azurenative.securityinsights.Anomalies(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents Anomaly Security ML Analytics Settings
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def AnomalySecurityMLAnalyticsSettings(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.AnomalySecurityMLAnalyticsSettingsArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.AnomalySecurityMLAnalyticsSettingsArgs.builder
    com.pulumi.azurenative.securityinsights.AnomalySecurityMLAnalyticsSettings(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AutomationRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.AutomationRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.AutomationRuleArgs.builder
    com.pulumi.azurenative.securityinsights.AutomationRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents Amazon Web Services CloudTrail data connector.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def AwsCloudTrailDataConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.AwsCloudTrailDataConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.AwsCloudTrailDataConnectorArgs.builder
    com.pulumi.azurenative.securityinsights.AwsCloudTrailDataConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a bookmark in Azure Security Insights.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Bookmark(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.BookmarkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.BookmarkArgs.builder
    com.pulumi.azurenative.securityinsights.Bookmark(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a relation between two resources
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BookmarkRelation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.BookmarkRelationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.BookmarkRelationArgs.builder
    com.pulumi.azurenative.securityinsights.BookmarkRelation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Package in Azure Security Insights.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ContentPackage(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.ContentPackageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.ContentPackageArgs.builder
    com.pulumi.azurenative.securityinsights.ContentPackage(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Template resource definition.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ContentTemplate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.ContentTemplateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.ContentTemplateArgs.builder
    com.pulumi.azurenative.securityinsights.ContentTemplate(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Connector definition for kind &#39;Customizable&#39;.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-07-01-preview.
   */
  inline def CustomizableConnectorDefinition(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.CustomizableConnectorDefinitionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.CustomizableConnectorDefinitionArgs.builder
    com.pulumi.azurenative.securityinsights.CustomizableConnectorDefinition(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Settings with single toggle.
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   */
  inline def EntityAnalytics(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.EntityAnalyticsArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.EntityAnalyticsArgs.builder
    com.pulumi.azurenative.securityinsights.EntityAnalytics(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Settings with single toggle.
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   */
  inline def EyesOn(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.EyesOnArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.EyesOnArgs.builder
    com.pulumi.azurenative.securityinsights.EyesOn(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a file import in Azure Security Insights.
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FileImport(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.FileImportArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.FileImportArgs.builder
    com.pulumi.azurenative.securityinsights.FileImport(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents Fusion alert rule.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def FusionAlertRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.FusionAlertRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.FusionAlertRuleArgs.builder
    com.pulumi.azurenative.securityinsights.FusionAlertRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Hunt in Azure Security Insights.
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Hunt(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.HuntArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.HuntArgs.builder
    com.pulumi.azurenative.securityinsights.Hunt(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Hunt Comment in Azure Security Insights
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HuntComment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.HuntCommentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.HuntCommentArgs.builder
    com.pulumi.azurenative.securityinsights.HuntComment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Hunt Relation in Azure Security Insights.
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HuntRelation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.HuntRelationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.HuntRelationArgs.builder
    com.pulumi.azurenative.securityinsights.HuntRelation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents an incident in Azure Security Insights.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Incident(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.IncidentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.IncidentArgs.builder
    com.pulumi.azurenative.securityinsights.Incident(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents an incident comment
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IncidentComment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.IncidentCommentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.IncidentCommentArgs.builder
    com.pulumi.azurenative.securityinsights.IncidentComment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a relation between two resources
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IncidentRelation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.IncidentRelationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.IncidentRelationArgs.builder
    com.pulumi.azurenative.securityinsights.IncidentRelation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes incident task properties
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IncidentTask(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.IncidentTaskArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.IncidentTaskArgs.builder
    com.pulumi.azurenative.securityinsights.IncidentTask(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents MCAS (Microsoft Cloud App Security) data connector.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def MCASDataConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.MCASDataConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.MCASDataConnectorArgs.builder
    com.pulumi.azurenative.securityinsights.MCASDataConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents MDATP (Microsoft Defender Advanced Threat Protection) data connector.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def MDATPDataConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.MDATPDataConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.MDATPDataConnectorArgs.builder
    com.pulumi.azurenative.securityinsights.MDATPDataConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents Microsoft Threat Intelligence data connector.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def MSTIDataConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.MSTIDataConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.MSTIDataConnectorArgs.builder
    com.pulumi.azurenative.securityinsights.MSTIDataConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Metadata resource definition.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Metadata(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.MetadataArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.MetadataArgs.builder
    com.pulumi.azurenative.securityinsights.Metadata(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents MicrosoftSecurityIncidentCreation rule.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def MicrosoftSecurityIncidentCreationAlertRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.MicrosoftSecurityIncidentCreationAlertRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.MicrosoftSecurityIncidentCreationAlertRuleArgs.builder
    com.pulumi.azurenative.securityinsights.MicrosoftSecurityIncidentCreationAlertRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents office data connector.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def OfficeDataConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.OfficeDataConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.OfficeDataConnectorArgs.builder
    com.pulumi.azurenative.securityinsights.OfficeDataConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents Microsoft Defender for Threat Intelligence Premium data connector.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def PremiumMicrosoftDefenderForThreatIntelligence(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.PremiumMicrosoftDefenderForThreatIntelligenceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.PremiumMicrosoftDefenderForThreatIntelligenceArgs.builder
    com.pulumi.azurenative.securityinsights.PremiumMicrosoftDefenderForThreatIntelligence(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents Rest Api Poller data connector.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def RestApiPollerDataConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.RestApiPollerDataConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.RestApiPollerDataConnectorArgs.builder
    com.pulumi.azurenative.securityinsights.RestApiPollerDataConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents scheduled alert rule.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def ScheduledAlertRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.ScheduledAlertRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.ScheduledAlertRuleArgs.builder
    com.pulumi.azurenative.securityinsights.ScheduledAlertRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object SecurityinsightsFunctions:
    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getAADDataConnector(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetAADDataConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetAADDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetAADDataConnectorArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getAADDataConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getAADDataConnectorPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetAADDataConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetAADDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetAADDataConnectorPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getAADDataConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getAATPDataConnector(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetAATPDataConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetAATPDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetAATPDataConnectorArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getAATPDataConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getAATPDataConnectorPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetAATPDataConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetAATPDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetAATPDataConnectorPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getAATPDataConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getASCDataConnector(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetASCDataConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetASCDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetASCDataConnectorArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getASCDataConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getASCDataConnectorPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetASCDataConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetASCDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetASCDataConnectorPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getASCDataConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the action of alert rule.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAction(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetActionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetActionResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetActionArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getAction(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the action of alert rule.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getActionPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetActionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetActionResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetActionPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getActionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an entity query.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     */
    inline def getActivityCustomEntityQuery(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetActivityCustomEntityQueryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetActivityCustomEntityQueryResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetActivityCustomEntityQueryArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getActivityCustomEntityQuery(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an entity query.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     */
    inline def getActivityCustomEntityQueryPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetActivityCustomEntityQueryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetActivityCustomEntityQueryResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetActivityCustomEntityQueryPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getActivityCustomEntityQueryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a setting.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     */
    inline def getAnomalies(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetAnomaliesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetAnomaliesResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetAnomaliesArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getAnomalies(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a setting.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     */
    inline def getAnomaliesPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetAnomaliesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetAnomaliesResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetAnomaliesPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getAnomaliesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Security ML Analytics Settings.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getAnomalySecurityMLAnalyticsSettings(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetAnomalySecurityMLAnalyticsSettingsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetAnomalySecurityMLAnalyticsSettingsResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetAnomalySecurityMLAnalyticsSettingsArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getAnomalySecurityMLAnalyticsSettings(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Security ML Analytics Settings.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getAnomalySecurityMLAnalyticsSettingsPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetAnomalySecurityMLAnalyticsSettingsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetAnomalySecurityMLAnalyticsSettingsResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetAnomalySecurityMLAnalyticsSettingsPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getAnomalySecurityMLAnalyticsSettingsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the automation rule.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAutomationRule(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetAutomationRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetAutomationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetAutomationRuleArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getAutomationRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the automation rule.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAutomationRulePlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetAutomationRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetAutomationRuleResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetAutomationRulePlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getAutomationRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getAwsCloudTrailDataConnector(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetAwsCloudTrailDataConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetAwsCloudTrailDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetAwsCloudTrailDataConnectorArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getAwsCloudTrailDataConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getAwsCloudTrailDataConnectorPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetAwsCloudTrailDataConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetAwsCloudTrailDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetAwsCloudTrailDataConnectorPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getAwsCloudTrailDataConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a bookmark.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBookmark(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetBookmarkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetBookmarkResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetBookmarkArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getBookmark(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a bookmark.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBookmarkPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetBookmarkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetBookmarkResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetBookmarkPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getBookmarkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a bookmark relation.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBookmarkRelation(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetBookmarkRelationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetBookmarkRelationResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetBookmarkRelationArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getBookmarkRelation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a bookmark relation.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBookmarkRelationPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetBookmarkRelationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetBookmarkRelationResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetBookmarkRelationPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getBookmarkRelationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an installed packages by its id.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContentPackage(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetContentPackageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetContentPackageResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetContentPackageArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getContentPackage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an installed packages by its id.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContentPackagePlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetContentPackagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetContentPackageResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetContentPackagePlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getContentPackagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a template byt its identifier.
     * Expandable properties:
     * - properties/mainTemplate
     * - properties/dependantTemplates
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContentTemplate(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetContentTemplateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetContentTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetContentTemplateArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getContentTemplate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a template byt its identifier.
     * Expandable properties:
     * - properties/mainTemplate
     * - properties/dependantTemplates
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContentTemplatePlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetContentTemplatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetContentTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetContentTemplatePlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getContentTemplatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a data connector definition.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getCustomizableConnectorDefinition(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetCustomizableConnectorDefinitionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetCustomizableConnectorDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetCustomizableConnectorDefinitionArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getCustomizableConnectorDefinition(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data connector definition.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getCustomizableConnectorDefinitionPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetCustomizableConnectorDefinitionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetCustomizableConnectorDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetCustomizableConnectorDefinitionPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getCustomizableConnectorDefinitionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Timeline for an entity.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEntitiesGetTimeline(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetEntitiesGetTimelineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetEntitiesGetTimelineResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetEntitiesGetTimelineArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getEntitiesGetTimeline(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Timeline for an entity.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEntitiesGetTimelinePlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetEntitiesGetTimelinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetEntitiesGetTimelineResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetEntitiesGetTimelinePlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getEntitiesGetTimelinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a setting.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     */
    inline def getEntityAnalytics(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetEntityAnalyticsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetEntityAnalyticsResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetEntityAnalyticsArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getEntityAnalytics(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a setting.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     */
    inline def getEntityAnalyticsPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetEntityAnalyticsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetEntityAnalyticsResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetEntityAnalyticsPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getEntityAnalyticsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Execute Insights for an entity.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEntityInsights(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetEntityInsightsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetEntityInsightsResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetEntityInsightsArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getEntityInsights(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Execute Insights for an entity.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEntityInsightsPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetEntityInsightsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetEntityInsightsResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetEntityInsightsPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getEntityInsightsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a setting.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     */
    inline def getEyesOn(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetEyesOnArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetEyesOnResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetEyesOnArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getEyesOn(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a setting.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     */
    inline def getEyesOnPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetEyesOnPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetEyesOnResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetEyesOnPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getEyesOnPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a file import.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileImport(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetFileImportArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetFileImportResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetFileImportArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getFileImport(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a file import.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileImportPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetFileImportPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetFileImportResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetFileImportPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getFileImportPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the alert rule.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getFusionAlertRule(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetFusionAlertRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetFusionAlertRuleResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetFusionAlertRuleArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getFusionAlertRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the alert rule.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getFusionAlertRulePlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetFusionAlertRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetFusionAlertRuleResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetFusionAlertRulePlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getFusionAlertRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a hunt, without relations and comments.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHunt(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetHuntArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetHuntResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetHuntArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getHunt(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a hunt, without relations and comments.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHuntPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetHuntPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetHuntResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetHuntPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getHuntPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a hunt comment
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHuntComment(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetHuntCommentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetHuntCommentResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetHuntCommentArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getHuntComment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a hunt comment
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHuntCommentPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetHuntCommentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetHuntCommentResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetHuntCommentPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getHuntCommentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a hunt relation
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHuntRelation(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetHuntRelationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetHuntRelationResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetHuntRelationArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getHuntRelation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a hunt relation
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHuntRelationPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetHuntRelationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetHuntRelationResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetHuntRelationPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getHuntRelationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a given incident.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIncident(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetIncidentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetIncidentResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetIncidentArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getIncident(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a given incident.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIncidentPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetIncidentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetIncidentResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetIncidentPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getIncidentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a comment for a given incident.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIncidentComment(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetIncidentCommentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetIncidentCommentResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetIncidentCommentArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getIncidentComment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a comment for a given incident.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIncidentCommentPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetIncidentCommentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetIncidentCommentResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetIncidentCommentPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getIncidentCommentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a relation for a given incident.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIncidentRelation(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetIncidentRelationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetIncidentRelationResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetIncidentRelationArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getIncidentRelation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a relation for a given incident.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIncidentRelationPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetIncidentRelationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetIncidentRelationResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetIncidentRelationPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getIncidentRelationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an incident task.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIncidentTask(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetIncidentTaskArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetIncidentTaskResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetIncidentTaskArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getIncidentTask(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an incident task.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIncidentTaskPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetIncidentTaskPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetIncidentTaskResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetIncidentTaskPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getIncidentTaskPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getMCASDataConnector(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetMCASDataConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetMCASDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetMCASDataConnectorArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getMCASDataConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getMCASDataConnectorPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetMCASDataConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetMCASDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetMCASDataConnectorPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getMCASDataConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getMDATPDataConnector(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetMDATPDataConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetMDATPDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetMDATPDataConnectorArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getMDATPDataConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getMDATPDataConnectorPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetMDATPDataConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetMDATPDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetMDATPDataConnectorPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getMDATPDataConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getMSTIDataConnector(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetMSTIDataConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetMSTIDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetMSTIDataConnectorArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getMSTIDataConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getMSTIDataConnectorPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetMSTIDataConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetMSTIDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetMSTIDataConnectorPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getMSTIDataConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Metadata.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMetadata(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetMetadataArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetMetadataResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetMetadataArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getMetadata(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Metadata.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMetadataPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetMetadataPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetMetadataResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetMetadataPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getMetadataPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the alert rule.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getMicrosoftSecurityIncidentCreationAlertRule(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetMicrosoftSecurityIncidentCreationAlertRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetMicrosoftSecurityIncidentCreationAlertRuleResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetMicrosoftSecurityIncidentCreationAlertRuleArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getMicrosoftSecurityIncidentCreationAlertRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the alert rule.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getMicrosoftSecurityIncidentCreationAlertRulePlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetMicrosoftSecurityIncidentCreationAlertRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetMicrosoftSecurityIncidentCreationAlertRuleResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetMicrosoftSecurityIncidentCreationAlertRulePlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getMicrosoftSecurityIncidentCreationAlertRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getOfficeDataConnector(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetOfficeDataConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetOfficeDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetOfficeDataConnectorArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getOfficeDataConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getOfficeDataConnectorPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetOfficeDataConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetOfficeDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetOfficeDataConnectorPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getOfficeDataConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getPremiumMicrosoftDefenderForThreatIntelligence(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetPremiumMicrosoftDefenderForThreatIntelligenceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetPremiumMicrosoftDefenderForThreatIntelligenceResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetPremiumMicrosoftDefenderForThreatIntelligenceArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getPremiumMicrosoftDefenderForThreatIntelligence(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getPremiumMicrosoftDefenderForThreatIntelligencePlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetPremiumMicrosoftDefenderForThreatIntelligencePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetPremiumMicrosoftDefenderForThreatIntelligenceResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetPremiumMicrosoftDefenderForThreatIntelligencePlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getPremiumMicrosoftDefenderForThreatIntelligencePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getRestApiPollerDataConnector(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetRestApiPollerDataConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetRestApiPollerDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetRestApiPollerDataConnectorArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getRestApiPollerDataConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getRestApiPollerDataConnectorPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetRestApiPollerDataConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetRestApiPollerDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetRestApiPollerDataConnectorPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getRestApiPollerDataConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the alert rule.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getScheduledAlertRule(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetScheduledAlertRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetScheduledAlertRuleResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetScheduledAlertRuleArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getScheduledAlertRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the alert rule.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getScheduledAlertRulePlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetScheduledAlertRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetScheduledAlertRuleResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetScheduledAlertRulePlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getScheduledAlertRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Sentinel onboarding state
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSentinelOnboardingState(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetSentinelOnboardingStateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetSentinelOnboardingStateResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetSentinelOnboardingStateArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getSentinelOnboardingState(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Sentinel onboarding state
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSentinelOnboardingStatePlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetSentinelOnboardingStatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetSentinelOnboardingStateResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetSentinelOnboardingStatePlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getSentinelOnboardingStatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a source control byt its identifier.
     * 
     * Uses Azure REST API version 2025-09-01.
     * 
     * Other available API versions: 2025-06-01, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSourceControl(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetSourceControlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetSourceControlResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetSourceControlArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getSourceControl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a source control byt its identifier.
     * 
     * Uses Azure REST API version 2025-09-01.
     * 
     * Other available API versions: 2025-06-01, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSourceControlPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetSourceControlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetSourceControlResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetSourceControlPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getSourceControlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getTIDataConnector(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetTIDataConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetTIDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetTIDataConnectorArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getTIDataConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data connector.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getTIDataConnectorPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetTIDataConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetTIDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetTIDataConnectorPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getTIDataConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * View a threat intelligence indicator by name.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getThreatIntelligenceIndicator(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetThreatIntelligenceIndicatorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetThreatIntelligenceIndicatorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetThreatIntelligenceIndicatorArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getThreatIntelligenceIndicator(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * View a threat intelligence indicator by name.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getThreatIntelligenceIndicatorPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetThreatIntelligenceIndicatorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetThreatIntelligenceIndicatorResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetThreatIntelligenceIndicatorPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getThreatIntelligenceIndicatorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a setting.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     */
    inline def getUeba(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetUebaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetUebaResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetUebaArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getUeba(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a setting.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     */
    inline def getUebaPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetUebaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetUebaResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetUebaPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getUebaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a watchlist, without its watchlist items.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWatchlist(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetWatchlistArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetWatchlistResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetWatchlistArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getWatchlist(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a watchlist, without its watchlist items.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWatchlistPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetWatchlistPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetWatchlistResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetWatchlistPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getWatchlistPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a watchlist item.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWatchlistItem(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetWatchlistItemArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetWatchlistItemResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetWatchlistItemArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getWatchlistItem(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a watchlist item.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWatchlistItemPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetWatchlistItemPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetWatchlistItemResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetWatchlistItemPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getWatchlistItemPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a workspace manager assignment
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceManagerAssignment(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetWorkspaceManagerAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerAssignmentArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getWorkspaceManagerAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a workspace manager assignment
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceManagerAssignmentPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetWorkspaceManagerAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerAssignmentPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getWorkspaceManagerAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a workspace manager configuration
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceManagerConfiguration(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetWorkspaceManagerConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerConfigurationArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getWorkspaceManagerConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a workspace manager configuration
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceManagerConfigurationPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetWorkspaceManagerConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerConfigurationPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getWorkspaceManagerConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a workspace manager group
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceManagerGroup(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetWorkspaceManagerGroupResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerGroupArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getWorkspaceManagerGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a workspace manager group
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceManagerGroupPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetWorkspaceManagerGroupResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerGroupPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getWorkspaceManagerGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a workspace manager member
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceManagerMember(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerMemberArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.GetWorkspaceManagerMemberResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerMemberArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getWorkspaceManagerMember(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a workspace manager member
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceManagerMemberPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerMemberPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.GetWorkspaceManagerMemberResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.GetWorkspaceManagerMemberPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.getWorkspaceManagerMemberPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get geodata for a single IP address
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGeodataByIp(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ListGeodataByIpArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.ListGeodataByIpResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ListGeodataByIpArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.listGeodataByIp(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get geodata for a single IP address
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGeodataByIpPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ListGeodataByIpPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.ListGeodataByIpResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ListGeodataByIpPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.listGeodataByIpPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a list of repositories metadata.
     * 
     * Uses Azure REST API version 2025-09-01.
     * 
     * Other available API versions: 2025-06-01, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSourceControlRepositories(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ListSourceControlRepositoriesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.ListSourceControlRepositoriesResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ListSourceControlRepositoriesArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.listSourceControlRepositories(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a list of repositories metadata.
     * 
     * Uses Azure REST API version 2025-09-01.
     * 
     * Other available API versions: 2025-06-01, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSourceControlRepositoriesPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ListSourceControlRepositoriesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.ListSourceControlRepositoriesResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ListSourceControlRepositoriesPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.listSourceControlRepositoriesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get whois information for a single domain name
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWhoisByDomain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ListWhoisByDomainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityinsights.outputs.ListWhoisByDomainResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ListWhoisByDomainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.listWhoisByDomain(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get whois information for a single domain name
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWhoisByDomainPlain(args: Endofunction[com.pulumi.azurenative.securityinsights.inputs.ListWhoisByDomainPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityinsights.outputs.ListWhoisByDomainResult] =
      val argsBuilder = com.pulumi.azurenative.securityinsights.inputs.ListWhoisByDomainPlainArgs.builder
      com.pulumi.azurenative.securityinsights.SecurityinsightsFunctions.listWhoisByDomainPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Sentinel onboarding state
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SentinelOnboardingState(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.SentinelOnboardingStateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.SentinelOnboardingStateArgs.builder
    com.pulumi.azurenative.securityinsights.SentinelOnboardingState(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a SourceControl in Azure Security Insights.
   * 
   * Uses Azure REST API version 2025-09-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2025-06-01, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SourceControl(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.SourceControlArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.SourceControlArgs.builder
    com.pulumi.azurenative.securityinsights.SourceControl(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents threat intelligence data connector.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   */
  inline def TIDataConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.TIDataConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.TIDataConnectorArgs.builder
    com.pulumi.azurenative.securityinsights.TIDataConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Threat intelligence information object.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ThreatIntelligenceIndicator(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.ThreatIntelligenceIndicatorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.securityinsights.ThreatIntelligenceIndicatorArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.securityinsights.ThreatIntelligenceIndicator(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Settings with single toggle.
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   */
  inline def Ueba(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.UebaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.UebaArgs.builder
    com.pulumi.azurenative.securityinsights.Ueba(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Watchlist in Azure Security Insights.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Watchlist(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.WatchlistArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.WatchlistArgs.builder
    com.pulumi.azurenative.securityinsights.Watchlist(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Watchlist Item in Azure Security Insights.
   * 
   * Uses Azure REST API version 2024-09-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-11-01, 2023-12-01-preview, 2024-01-01-preview, 2024-03-01, 2024-04-01-preview, 2024-10-01-preview, 2025-01-01-preview, 2025-03-01, 2025-04-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WatchlistItem(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.WatchlistItemArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.WatchlistItemArgs.builder
    com.pulumi.azurenative.securityinsights.WatchlistItem(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The workspace manager assignment
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceManagerAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.WorkspaceManagerAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.WorkspaceManagerAssignmentArgs.builder
    com.pulumi.azurenative.securityinsights.WorkspaceManagerAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The workspace manager configuration
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceManagerConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.WorkspaceManagerConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.WorkspaceManagerConfigurationArgs.builder
    com.pulumi.azurenative.securityinsights.WorkspaceManagerConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The workspace manager group
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceManagerGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.WorkspaceManagerGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.WorkspaceManagerGroupArgs.builder
    com.pulumi.azurenative.securityinsights.WorkspaceManagerGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The workspace manager member
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-06-01-preview, 2023-07-01-preview, 2023-08-01-preview, 2023-09-01-preview, 2023-10-01-preview, 2023-12-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native securityinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceManagerMember(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityinsights.WorkspaceManagerMemberArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityinsights.WorkspaceManagerMemberArgs.builder
    com.pulumi.azurenative.securityinsights.WorkspaceManagerMember(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
