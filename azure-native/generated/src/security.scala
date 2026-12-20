package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object security:
  /**
   * An API collection as represented by Defender for APIs.
   * 
   * Uses Azure REST API version 2022-11-20-preview. In version 2.x of the Azure Native provider, it used API version 2022-11-20-preview.
   */
  inline def APICollection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.APICollectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.APICollectionArgs.builder
    com.pulumi.azurenative.security.APICollection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An API collection as represented by Microsoft Defender for APIs.
   * 
   * Uses Azure REST API version 2023-11-15. In version 2.x of the Azure Native provider, it used API version 2023-11-15.
   */
  inline def APICollectionByAzureApiManagementService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.APICollectionByAzureApiManagementServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.APICollectionByAzureApiManagementServiceArgs.builder
    com.pulumi.azurenative.security.APICollectionByAzureApiManagementService(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Advanced Threat Protection resource.
   * 
   * Uses Azure REST API version 2019-01-01. In version 2.x of the Azure Native provider, it used API version 2019-01-01.
   * 
   * Other available API versions: 2017-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AdvancedThreatProtection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.AdvancedThreatProtectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.AdvancedThreatProtectionArgs.builder
    com.pulumi.azurenative.security.AdvancedThreatProtection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes the suppression rule
   * 
   * Uses Azure REST API version 2019-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2019-01-01-preview.
   */
  inline def AlertsSuppressionRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.AlertsSuppressionRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.AlertsSuppressionRuleArgs.builder
    com.pulumi.azurenative.security.AlertsSuppressionRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Security Application over a given scope
   * 
   * Uses Azure REST API version 2022-07-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-07-01-preview.
   */
  inline def Application(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.ApplicationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.ApplicationArgs.builder
    com.pulumi.azurenative.security.Application(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Security assessment on a resource - response format
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2019-01-01-preview, 2020-01-01, 2025-05-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Assessment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.AssessmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.AssessmentArgs.builder
    com.pulumi.azurenative.security.Assessment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Security assessment metadata response
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2020-01-01, 2025-05-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AssessmentMetadataInSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.AssessmentMetadataInSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.AssessmentMetadataInSubscriptionArgs.builder
    com.pulumi.azurenative.security.AssessmentMetadataInSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Security assessment metadata
   * 
   * Uses Azure REST API version 2019-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2019-01-01-preview.
   */
  inline def AssessmentsMetadataSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.AssessmentsMetadataSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.AssessmentsMetadataSubscriptionArgs.builder
    com.pulumi.azurenative.security.AssessmentsMetadataSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Security Assignment on a resource group over a given scope
   * 
   * Uses Azure REST API version 2021-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-08-01-preview.
   */
  inline def Assignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.AssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.security.AssignmentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.security.Assignment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The security automation resource.
   * 
   * Uses Azure REST API version 2023-12-01-preview. In version 2.x of the Azure Native provider, it used API version 2019-01-01-preview.
   * 
   * Other available API versions: 2019-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Automation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.AutomationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.security.AutomationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.security.Automation(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A vulnerability assessments setting on Azure servers in the defined scope.
   * 
   * Uses Azure REST API version 2023-05-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   */
  inline def AzureServersSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.AzureServersSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.AzureServersSettingArgs.builder
    com.pulumi.azurenative.security.AzureServersSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Custom Recommendation
   * 
   * Uses Azure REST API version 2024-08-01. In version 2.x of the Azure Native provider, it used API version 2024-08-01.
   */
  inline def CustomRecommendation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.CustomRecommendationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.CustomRecommendationArgs.builder
    com.pulumi.azurenative.security.CustomRecommendation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The data scanner resource used by Defender for Storage to scan data for malware and sensitive data discovery.
   * 
   * Uses Azure REST API version 2026-08-01.
   */
  inline def DataScanner(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.DataScannerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.DataScannerArgs.builder
    com.pulumi.azurenative.security.DataScanner(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Defender for Storage resource.
   * 
   * Uses Azure REST API version 2024-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-12-01-preview.
   * 
   * Other available API versions: 2022-12-01-preview, 2024-08-01-preview, 2025-01-01, 2025-02-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DefenderForStorage(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.DefenderForStorageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.DefenderForStorageArgs.builder
    com.pulumi.azurenative.security.DefenderForStorage(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * DevOps Configuration resource.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-09-01-preview.
   * 
   * Other available API versions: 2023-09-01-preview, 2024-05-15-preview, 2025-03-01, 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DevOpsConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.DevOpsConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.DevOpsConfigurationArgs.builder
    com.pulumi.azurenative.security.DevOpsConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The device security group resource
   * 
   * Uses Azure REST API version 2019-08-01. In version 2.x of the Azure Native provider, it used API version 2019-08-01.
   * 
   * Other available API versions: 2017-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DeviceSecurityGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.DeviceSecurityGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.DeviceSecurityGroupArgs.builder
    com.pulumi.azurenative.security.DeviceSecurityGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Governance assignment over a given scope
   * 
   * Uses Azure REST API version 2022-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   */
  inline def GovernanceAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.GovernanceAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.GovernanceAssignmentArgs.builder
    com.pulumi.azurenative.security.GovernanceAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Governance rule over a given scope
   * 
   * Uses Azure REST API version 2022-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   */
  inline def GovernanceRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.GovernanceRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.GovernanceRuleArgs.builder
    com.pulumi.azurenative.security.GovernanceRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * IoT Security solution configuration and resource information.
   * 
   * Uses Azure REST API version 2019-08-01. In version 2.x of the Azure Native provider, it used API version 2019-08-01.
   * 
   * Other available API versions: 2017-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IotSecuritySolution(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.IotSecuritySolutionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.security.IotSecuritySolutionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.security.IotSecuritySolution(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2020-01-01. In version 2.x of the Azure Native provider, it used API version 2020-01-01.
   */
  inline def JitNetworkAccessPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.JitNetworkAccessPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.JitNetworkAccessPolicyArgs.builder
    com.pulumi.azurenative.security.JitNetworkAccessPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Microsoft Defender for Cloud is provided in two pricing tiers: free and standard. The standard tier offers advanced security capabilities, while the free tier offers basic security features.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2024-01-01.
   * 
   * Other available API versions: 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Pricing(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.PricingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.PricingArgs.builder
    com.pulumi.azurenative.security.Pricing(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The private endpoint connection resource.
   * 
   * Uses Azure REST API version 2025-09-01-preview.
   * 
   * Other available API versions: 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.security.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A private link resource that enables secure, private connectivity to Microsoft Defender for Cloud services. This resource manages the lifecycle of private endpoint connections and provides the necessary infrastructure for private connectivity.
   * 
   * Uses Azure REST API version 2025-09-01-preview.
   * 
   * Other available API versions: 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.PrivateLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.security.PrivateLinkArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.security.PrivateLink(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The security connector resource.
   * 
   * Uses Azure REST API version 2024-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-03-01-preview.
   * 
   * Other available API versions: 2021-07-01-preview, 2021-12-01-preview, 2022-05-01-preview, 2022-08-01-preview, 2023-03-01-preview, 2023-10-01-preview, 2024-03-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SecurityConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.SecurityConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.security.SecurityConnectorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.security.SecurityConnector(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Security Application over a given scope
   * 
   * Uses Azure REST API version 2022-07-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-07-01-preview.
   */
  inline def SecurityConnectorApplication(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.SecurityConnectorApplicationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.SecurityConnectorApplicationArgs.builder
    com.pulumi.azurenative.security.SecurityConnectorApplication(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Contact details and configurations for notifications coming from Microsoft Defender for Cloud.
   * 
   * Uses Azure REST API version 2023-12-01-preview. In version 2.x of the Azure Native provider, it used API version 2020-01-01-preview.
   * 
   * Other available API versions: 2017-08-01-preview, 2020-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SecurityContact(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.SecurityContactArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.SecurityContactArgs.builder
    com.pulumi.azurenative.security.SecurityContact(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object SecurityFunctions:
    /**
     * Gets an Azure API Management API if it has been onboarded to Defender for APIs. If an Azure API Management API is onboarded to Defender for APIs, the system will monitor the operations within the Azure API Management API for intrusive behaviors and provide alerts for attacks that have been detected.
     * 
     * Uses Azure REST API version 2022-11-20-preview.
     */
    inline def getAPICollection(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAPICollectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetAPICollectionResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAPICollectionArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAPICollection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an Azure API Management API if it has been onboarded to Defender for APIs. If an Azure API Management API is onboarded to Defender for APIs, the system will monitor the operations within the Azure API Management API for intrusive behaviors and provide alerts for attacks that have been detected.
     * 
     * Uses Azure REST API version 2022-11-20-preview.
     */
    inline def getAPICollectionPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAPICollectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetAPICollectionResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAPICollectionPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAPICollectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an Azure API Management API if it has been onboarded to Microsoft Defender for APIs. If an Azure API Management API is onboarded to Microsoft Defender for APIs, the system will monitor the operations within the Azure API Management API for intrusive behaviors and provide alerts for attacks that have been detected.
     * 
     * Uses Azure REST API version 2023-11-15.
     */
    inline def getAPICollectionByAzureApiManagementService(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAPICollectionByAzureApiManagementServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetAPICollectionByAzureApiManagementServiceResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAPICollectionByAzureApiManagementServiceArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAPICollectionByAzureApiManagementService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an Azure API Management API if it has been onboarded to Microsoft Defender for APIs. If an Azure API Management API is onboarded to Microsoft Defender for APIs, the system will monitor the operations within the Azure API Management API for intrusive behaviors and provide alerts for attacks that have been detected.
     * 
     * Uses Azure REST API version 2023-11-15.
     */
    inline def getAPICollectionByAzureApiManagementServicePlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAPICollectionByAzureApiManagementServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetAPICollectionByAzureApiManagementServiceResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAPICollectionByAzureApiManagementServicePlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAPICollectionByAzureApiManagementServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Advanced Threat Protection settings for the specified resource.
     * 
     * Uses Azure REST API version 2019-01-01.
     * 
     * Other available API versions: 2017-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAdvancedThreatProtection(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAdvancedThreatProtectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetAdvancedThreatProtectionResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAdvancedThreatProtectionArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAdvancedThreatProtection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Advanced Threat Protection settings for the specified resource.
     * 
     * Uses Azure REST API version 2019-01-01.
     * 
     * Other available API versions: 2017-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAdvancedThreatProtectionPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAdvancedThreatProtectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetAdvancedThreatProtectionResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAdvancedThreatProtectionPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAdvancedThreatProtectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get dismiss rule, with name: {alertsSuppressionRuleName}, for the given subscription
     * 
     * Uses Azure REST API version 2019-01-01-preview.
     */
    inline def getAlertsSuppressionRule(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAlertsSuppressionRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetAlertsSuppressionRuleResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAlertsSuppressionRuleArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAlertsSuppressionRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get dismiss rule, with name: {alertsSuppressionRuleName}, for the given subscription
     * 
     * Uses Azure REST API version 2019-01-01-preview.
     */
    inline def getAlertsSuppressionRulePlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAlertsSuppressionRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetAlertsSuppressionRuleResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAlertsSuppressionRulePlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAlertsSuppressionRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific application for the requested scope by applicationId
     * 
     * Uses Azure REST API version 2022-07-01-preview.
     */
    inline def getApplication(args: Endofunction[com.pulumi.azurenative.security.inputs.GetApplicationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetApplicationArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getApplication(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific application for the requested scope by applicationId
     * 
     * Uses Azure REST API version 2022-07-01-preview.
     */
    inline def getApplicationPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetApplicationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetApplicationPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getApplicationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a security assessment on your scanned resource
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2019-01-01-preview, 2020-01-01, 2025-05-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssessment(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAssessmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetAssessmentResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAssessmentArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAssessment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a security assessment on your scanned resource
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2019-01-01-preview, 2020-01-01, 2025-05-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssessmentPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAssessmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetAssessmentResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAssessmentPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAssessmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get metadata information on an assessment type in a specific subscription
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2020-01-01, 2025-05-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssessmentMetadataInSubscription(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAssessmentMetadataInSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetAssessmentMetadataInSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAssessmentMetadataInSubscriptionArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAssessmentMetadataInSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get metadata information on an assessment type in a specific subscription
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2020-01-01, 2025-05-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssessmentMetadataInSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAssessmentMetadataInSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetAssessmentMetadataInSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAssessmentMetadataInSubscriptionPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAssessmentMetadataInSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get metadata information on an assessment type in a specific subscription
     * 
     * Uses Azure REST API version 2019-01-01-preview.
     */
    inline def getAssessmentsMetadataSubscription(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAssessmentsMetadataSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetAssessmentsMetadataSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAssessmentsMetadataSubscriptionArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAssessmentsMetadataSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get metadata information on an assessment type in a specific subscription
     * 
     * Uses Azure REST API version 2019-01-01-preview.
     */
    inline def getAssessmentsMetadataSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAssessmentsMetadataSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetAssessmentsMetadataSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAssessmentsMetadataSubscriptionPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAssessmentsMetadataSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific standard assignment for the requested scope by resourceId
     * 
     * Uses Azure REST API version 2021-08-01-preview.
     */
    inline def getAssignment(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAssignmentArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific standard assignment for the requested scope by resourceId
     * 
     * Uses Azure REST API version 2021-08-01-preview.
     */
    inline def getAssignmentPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAssignmentPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves information about the model of a security automation.
     * 
     * Uses Azure REST API version 2023-12-01-preview.
     * 
     * Other available API versions: 2019-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAutomation(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAutomationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetAutomationResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAutomationArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAutomation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves information about the model of a security automation.
     * 
     * Uses Azure REST API version 2023-12-01-preview.
     * 
     * Other available API versions: 2019-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAutomationPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAutomationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetAutomationResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAutomationPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAutomationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a server vulnerability assessments setting of the requested kind, that is set on the subscription
     * 
     * Uses Azure REST API version 2023-05-01.
     */
    inline def getAzureServersSetting(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAzureServersSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetAzureServersSettingResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAzureServersSettingArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAzureServersSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a server vulnerability assessments setting of the requested kind, that is set on the subscription
     * 
     * Uses Azure REST API version 2023-05-01.
     */
    inline def getAzureServersSettingPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetAzureServersSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetAzureServersSettingResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetAzureServersSettingPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getAzureServersSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific custom recommendation for the requested scope by customRecommendationName
     * 
     * Uses Azure REST API version 2024-08-01.
     */
    inline def getCustomRecommendation(args: Endofunction[com.pulumi.azurenative.security.inputs.GetCustomRecommendationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetCustomRecommendationResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetCustomRecommendationArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getCustomRecommendation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific custom recommendation for the requested scope by customRecommendationName
     * 
     * Uses Azure REST API version 2024-08-01.
     */
    inline def getCustomRecommendationPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetCustomRecommendationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetCustomRecommendationResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetCustomRecommendationPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getCustomRecommendationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a data scanner resource for the specified scope.
     * 
     * Uses Azure REST API version 2026-08-01.
     */
    inline def getDataScanner(args: Endofunction[com.pulumi.azurenative.security.inputs.GetDataScannerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetDataScannerResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetDataScannerArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getDataScanner(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data scanner resource for the specified scope.
     * 
     * Uses Azure REST API version 2026-08-01.
     */
    inline def getDataScannerPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetDataScannerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetDataScannerResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetDataScannerPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getDataScannerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Defender for Storage settings for the specified storage account.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2022-12-01-preview, 2024-08-01-preview, 2025-01-01, 2025-02-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDefenderForStorage(args: Endofunction[com.pulumi.azurenative.security.inputs.GetDefenderForStorageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetDefenderForStorageResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetDefenderForStorageArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getDefenderForStorage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Defender for Storage settings for the specified storage account.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2022-12-01-preview, 2024-08-01-preview, 2025-01-01, 2025-02-01-preview, 2025-06-01, 2025-07-01-preview, 2025-09-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDefenderForStoragePlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetDefenderForStoragePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetDefenderForStorageResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetDefenderForStoragePlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getDefenderForStoragePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * DevOps Configuration resource.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-05-15-preview, 2025-03-01, 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevOpsConfiguration(args: Endofunction[com.pulumi.azurenative.security.inputs.GetDevOpsConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetDevOpsConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetDevOpsConfigurationArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getDevOpsConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * DevOps Configuration resource.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-05-15-preview, 2025-03-01, 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevOpsConfigurationPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetDevOpsConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetDevOpsConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetDevOpsConfigurationPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getDevOpsConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Use this method to get the device security group for the specified IoT Hub resource.
     * 
     * Uses Azure REST API version 2019-08-01.
     * 
     * Other available API versions: 2017-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeviceSecurityGroup(args: Endofunction[com.pulumi.azurenative.security.inputs.GetDeviceSecurityGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetDeviceSecurityGroupResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetDeviceSecurityGroupArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getDeviceSecurityGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Use this method to get the device security group for the specified IoT Hub resource.
     * 
     * Uses Azure REST API version 2019-08-01.
     * 
     * Other available API versions: 2017-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeviceSecurityGroupPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetDeviceSecurityGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetDeviceSecurityGroupResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetDeviceSecurityGroupPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getDeviceSecurityGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific governanceAssignment for the requested scope by AssignmentKey
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def getGovernanceAssignment(args: Endofunction[com.pulumi.azurenative.security.inputs.GetGovernanceAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetGovernanceAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetGovernanceAssignmentArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getGovernanceAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific governanceAssignment for the requested scope by AssignmentKey
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def getGovernanceAssignmentPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetGovernanceAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetGovernanceAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetGovernanceAssignmentPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getGovernanceAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific governance rule for the requested scope by ruleId
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def getGovernanceRule(args: Endofunction[com.pulumi.azurenative.security.inputs.GetGovernanceRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetGovernanceRuleResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetGovernanceRuleArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getGovernanceRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific governance rule for the requested scope by ruleId
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def getGovernanceRulePlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetGovernanceRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetGovernanceRuleResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetGovernanceRulePlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getGovernanceRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * User this method to get details of a specific IoT Security solution based on solution name
     * 
     * Uses Azure REST API version 2019-08-01.
     * 
     * Other available API versions: 2017-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIotSecuritySolution(args: Endofunction[com.pulumi.azurenative.security.inputs.GetIotSecuritySolutionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetIotSecuritySolutionResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetIotSecuritySolutionArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getIotSecuritySolution(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * User this method to get details of a specific IoT Security solution based on solution name
     * 
     * Uses Azure REST API version 2019-08-01.
     * 
     * Other available API versions: 2017-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIotSecuritySolutionPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetIotSecuritySolutionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetIotSecuritySolutionResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetIotSecuritySolutionPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getIotSecuritySolutionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Policies for protecting resources using Just-in-Time access control for the subscription, location
     * 
     * Uses Azure REST API version 2020-01-01.
     */
    inline def getJitNetworkAccessPolicy(args: Endofunction[com.pulumi.azurenative.security.inputs.GetJitNetworkAccessPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetJitNetworkAccessPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetJitNetworkAccessPolicyArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getJitNetworkAccessPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Policies for protecting resources using Just-in-Time access control for the subscription, location
     * 
     * Uses Azure REST API version 2020-01-01.
     */
    inline def getJitNetworkAccessPolicyPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetJitNetworkAccessPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetJitNetworkAccessPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetJitNetworkAccessPolicyPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getJitNetworkAccessPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Defender plans pricing configurations of the selected scope (valid scopes are resource id or a subscription id). At the resource level, supported resource types are &#39;VirtualMachines, VMSS and ARC Machines&#39;.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPricing(args: Endofunction[com.pulumi.azurenative.security.inputs.GetPricingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetPricingResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetPricingArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getPricing(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Defender plans pricing configurations of the selected scope (valid scopes are resource id or a subscription id). At the resource level, supported resource types are &#39;VirtualMachines, VMSS and ARC Machines&#39;.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPricingPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetPricingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetPricingResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetPricingPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getPricingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the private link. Returns the connection details, status, and configuration for a specific private endpoint.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.security.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the private link. Returns the connection details, status, and configuration for a specific private endpoint.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a private link resource. Returns the configuration and status of private endpoint connectivity for Microsoft Defender for Cloud services in the specified region.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateLink(args: Endofunction[com.pulumi.azurenative.security.inputs.GetPrivateLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetPrivateLinkResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetPrivateLinkArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getPrivateLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a private link resource. Returns the configuration and status of private endpoint connectivity for Microsoft Defender for Cloud services in the specified region.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateLinkPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetPrivateLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetPrivateLinkResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetPrivateLinkPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getPrivateLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves details of a specific security connector
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-07-01-preview, 2021-12-01-preview, 2022-05-01-preview, 2022-08-01-preview, 2023-03-01-preview, 2023-10-01-preview, 2024-03-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecurityConnector(args: Endofunction[com.pulumi.azurenative.security.inputs.GetSecurityConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetSecurityConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetSecurityConnectorArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getSecurityConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves details of a specific security connector
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-07-01-preview, 2021-12-01-preview, 2022-05-01-preview, 2022-08-01-preview, 2023-03-01-preview, 2023-10-01-preview, 2024-03-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecurityConnectorPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetSecurityConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetSecurityConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetSecurityConnectorPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getSecurityConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific application for the requested scope by applicationId
     * 
     * Uses Azure REST API version 2022-07-01-preview.
     */
    inline def getSecurityConnectorApplication(args: Endofunction[com.pulumi.azurenative.security.inputs.GetSecurityConnectorApplicationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetSecurityConnectorApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetSecurityConnectorApplicationArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getSecurityConnectorApplication(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific application for the requested scope by applicationId
     * 
     * Uses Azure REST API version 2022-07-01-preview.
     */
    inline def getSecurityConnectorApplicationPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetSecurityConnectorApplicationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetSecurityConnectorApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetSecurityConnectorApplicationPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getSecurityConnectorApplicationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Default Security contact configurations for the subscription
     * 
     * Uses Azure REST API version 2023-12-01-preview.
     * 
     * Other available API versions: 2017-08-01-preview, 2020-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecurityContact(args: Endofunction[com.pulumi.azurenative.security.inputs.GetSecurityContactArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetSecurityContactResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetSecurityContactArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getSecurityContact(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Default Security contact configurations for the subscription
     * 
     * Uses Azure REST API version 2023-12-01-preview.
     * 
     * Other available API versions: 2017-08-01-preview, 2020-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecurityContactPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetSecurityContactPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetSecurityContactResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetSecurityContactPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getSecurityContactPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific security operator for the requested scope.
     * 
     * Uses Azure REST API version 2023-01-01-preview.
     */
    inline def getSecurityOperator(args: Endofunction[com.pulumi.azurenative.security.inputs.GetSecurityOperatorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetSecurityOperatorResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetSecurityOperatorArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getSecurityOperator(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific security operator for the requested scope.
     * 
     * Uses Azure REST API version 2023-01-01-preview.
     */
    inline def getSecurityOperatorPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetSecurityOperatorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetSecurityOperatorResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetSecurityOperatorPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getSecurityOperatorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific security standard for the requested scope by standardId
     * 
     * Uses Azure REST API version 2024-08-01.
     */
    inline def getSecurityStandard(args: Endofunction[com.pulumi.azurenative.security.inputs.GetSecurityStandardArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetSecurityStandardResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetSecurityStandardArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getSecurityStandard(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific security standard for the requested scope by standardId
     * 
     * Uses Azure REST API version 2024-08-01.
     */
    inline def getSecurityStandardPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetSecurityStandardPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetSecurityStandardResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetSecurityStandardPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getSecurityStandardPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a server vulnerability assessment onboarding statuses on a given resource.
     * 
     * Uses Azure REST API version 2020-01-01.
     */
    inline def getServerVulnerabilityAssessment(args: Endofunction[com.pulumi.azurenative.security.inputs.GetServerVulnerabilityAssessmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetServerVulnerabilityAssessmentResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetServerVulnerabilityAssessmentArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getServerVulnerabilityAssessment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a server vulnerability assessment onboarding statuses on a given resource.
     * 
     * Uses Azure REST API version 2020-01-01.
     */
    inline def getServerVulnerabilityAssessmentPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetServerVulnerabilityAssessmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetServerVulnerabilityAssessmentResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetServerVulnerabilityAssessmentPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getServerVulnerabilityAssessmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Rule results.
     * 
     * Uses Azure REST API version 2023-02-01-preview.
     * 
     * Other available API versions: 2020-07-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlVulnerabilityAssessmentBaselineRule(args: Endofunction[com.pulumi.azurenative.security.inputs.GetSqlVulnerabilityAssessmentBaselineRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetSqlVulnerabilityAssessmentBaselineRuleResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetSqlVulnerabilityAssessmentBaselineRuleArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getSqlVulnerabilityAssessmentBaselineRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Rule results.
     * 
     * Uses Azure REST API version 2023-02-01-preview.
     * 
     * Other available API versions: 2020-07-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlVulnerabilityAssessmentBaselineRulePlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetSqlVulnerabilityAssessmentBaselineRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetSqlVulnerabilityAssessmentBaselineRuleResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetSqlVulnerabilityAssessmentBaselineRulePlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getSqlVulnerabilityAssessmentBaselineRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific security standard for the requested scope
     * 
     * Uses Azure REST API version 2021-08-01-preview.
     */
    inline def getStandard(args: Endofunction[com.pulumi.azurenative.security.inputs.GetStandardArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetStandardResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetStandardArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getStandard(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific security standard for the requested scope
     * 
     * Uses Azure REST API version 2021-08-01-preview.
     */
    inline def getStandardPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetStandardPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetStandardResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetStandardPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getStandardPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves a single standard assignment, given its name and the scope it was created at.
     * 
     * Uses Azure REST API version 2024-08-01.
     */
    inline def getStandardAssignment(args: Endofunction[com.pulumi.azurenative.security.inputs.GetStandardAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetStandardAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetStandardAssignmentArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getStandardAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves a single standard assignment, given its name and the scope it was created at.
     * 
     * Uses Azure REST API version 2024-08-01.
     */
    inline def getStandardAssignmentPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetStandardAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetStandardAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetStandardAssignmentPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getStandardAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Settings about where we should store your security data and logs. If the result is empty, it means that no custom-workspace configuration was set
     * 
     * Uses Azure REST API version 2017-08-01-preview.
     */
    inline def getWorkspaceSetting(args: Endofunction[com.pulumi.azurenative.security.inputs.GetWorkspaceSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.GetWorkspaceSettingResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetWorkspaceSettingArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getWorkspaceSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Settings about where we should store your security data and logs. If the result is empty, it means that no custom-workspace configuration was set
     * 
     * Uses Azure REST API version 2017-08-01-preview.
     */
    inline def getWorkspaceSettingPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.GetWorkspaceSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.GetWorkspaceSettingResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GetWorkspaceSettingPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.getWorkspaceSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List of RP resources which supports pagination.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-05-15-preview, 2025-03-01, 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAzureDevOpsOrgAvailable(args: Endofunction[com.pulumi.azurenative.security.inputs.ListAzureDevOpsOrgAvailableArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.ListAzureDevOpsOrgAvailableResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.ListAzureDevOpsOrgAvailableArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.listAzureDevOpsOrgAvailable(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List of RP resources which supports pagination.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-05-15-preview, 2025-03-01, 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAzureDevOpsOrgAvailablePlain(args: Endofunction[com.pulumi.azurenative.security.inputs.ListAzureDevOpsOrgAvailablePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.ListAzureDevOpsOrgAvailableResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.ListAzureDevOpsOrgAvailablePlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.listAzureDevOpsOrgAvailablePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List of RP resources which supports pagination.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-05-15-preview, 2025-03-01, 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGitHubOwnerAvailable(args: Endofunction[com.pulumi.azurenative.security.inputs.ListGitHubOwnerAvailableArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.ListGitHubOwnerAvailableResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.ListGitHubOwnerAvailableArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.listGitHubOwnerAvailable(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List of RP resources which supports pagination.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-05-15-preview, 2025-03-01, 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGitHubOwnerAvailablePlain(args: Endofunction[com.pulumi.azurenative.security.inputs.ListGitHubOwnerAvailablePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.ListGitHubOwnerAvailableResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.ListGitHubOwnerAvailablePlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.listGitHubOwnerAvailablePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List of RP resources which supports pagination.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-05-15-preview, 2025-03-01, 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGitLabGroupAvailable(args: Endofunction[com.pulumi.azurenative.security.inputs.ListGitLabGroupAvailableArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.ListGitLabGroupAvailableResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.ListGitLabGroupAvailableArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.listGitLabGroupAvailable(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List of RP resources which supports pagination.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-05-15-preview, 2025-03-01, 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGitLabGroupAvailablePlain(args: Endofunction[com.pulumi.azurenative.security.inputs.ListGitLabGroupAvailablePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.ListGitLabGroupAvailableResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.ListGitLabGroupAvailablePlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.listGitLabGroupAvailablePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List of RP resources which supports pagination.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-05-15-preview, 2025-03-01, 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGitLabSubgroup(args: Endofunction[com.pulumi.azurenative.security.inputs.ListGitLabSubgroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.security.outputs.ListGitLabSubgroupResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.ListGitLabSubgroupArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.listGitLabSubgroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List of RP resources which supports pagination.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-05-15-preview, 2025-03-01, 2025-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGitLabSubgroupPlain(args: Endofunction[com.pulumi.azurenative.security.inputs.ListGitLabSubgroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.security.outputs.ListGitLabSubgroupResult] =
      val argsBuilder = com.pulumi.azurenative.security.inputs.ListGitLabSubgroupPlainArgs.builder
      com.pulumi.azurenative.security.SecurityFunctions.listGitLabSubgroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Security operator under a given subscription and pricing
   * 
   * Uses Azure REST API version 2023-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-01-preview.
   */
  inline def SecurityOperator(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.SecurityOperatorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.SecurityOperatorArgs.builder
    com.pulumi.azurenative.security.SecurityOperator(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Security Standard on a resource
   * 
   * Uses Azure REST API version 2024-08-01. In version 2.x of the Azure Native provider, it used API version 2024-08-01.
   */
  inline def SecurityStandard(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.SecurityStandardArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.SecurityStandardArgs.builder
    com.pulumi.azurenative.security.SecurityStandard(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes the server vulnerability assessment details on a resource
   * 
   * Uses Azure REST API version 2020-01-01. In version 2.x of the Azure Native provider, it used API version 2020-01-01.
   */
  inline def ServerVulnerabilityAssessment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.ServerVulnerabilityAssessmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.ServerVulnerabilityAssessmentArgs.builder
    com.pulumi.azurenative.security.ServerVulnerabilityAssessment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Rule results.
   * 
   * Uses Azure REST API version 2023-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-02-01-preview.
   * 
   * Other available API versions: 2020-07-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native security [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlVulnerabilityAssessmentBaselineRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.SqlVulnerabilityAssessmentBaselineRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.SqlVulnerabilityAssessmentBaselineRuleArgs.builder
    com.pulumi.azurenative.security.SqlVulnerabilityAssessmentBaselineRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Security Standard on a resource
   * 
   * Uses Azure REST API version 2021-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-08-01-preview.
   */
  inline def Standard(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.StandardArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.security.StandardArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.security.Standard(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Security Assignment on a resource group over a given scope
   * 
   * Uses Azure REST API version 2024-08-01. In version 2.x of the Azure Native provider, it used API version 2024-08-01.
   */
  inline def StandardAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.StandardAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.StandardAssignmentArgs.builder
    com.pulumi.azurenative.security.StandardAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Configures where to store the OMS agent data for workspaces under a scope
   * 
   * Uses Azure REST API version 2017-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2017-08-01-preview.
   */
  inline def WorkspaceSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.security.WorkspaceSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.security.WorkspaceSettingArgs.builder
    com.pulumi.azurenative.security.WorkspaceSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
