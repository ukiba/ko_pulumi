package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object elastic:
  object ElasticFunctions:
    /**
     * Marketplace Subscription and Organization details to which resource gets billed into.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBillingInfo(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetBillingInfoArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.GetBillingInfoResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetBillingInfoArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getBillingInfo(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Marketplace Subscription and Organization details to which resource gets billed into.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBillingInfoPlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetBillingInfoPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.GetBillingInfoResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetBillingInfoPlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getBillingInfoPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Monitor resource.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitor(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetMonitorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.GetMonitorResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetMonitorArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getMonitor(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Monitor resource.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitorPlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetMonitorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.GetMonitorResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetMonitorPlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getMonitorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The request to update subscriptions needed to be monitored by the Elastic monitor resource.
     * 
     * Uses Azure REST API version 2025-01-15-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitoredSubscription(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetMonitoredSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.GetMonitoredSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetMonitoredSubscriptionArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getMonitoredSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The request to update subscriptions needed to be monitored by the Elastic monitor resource.
     * 
     * Uses Azure REST API version 2025-01-15-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitoredSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetMonitoredSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.GetMonitoredSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetMonitoredSubscriptionPlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getMonitoredSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Capture properties of Open AI resource Integration.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOpenAI(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetOpenAIArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.GetOpenAIResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetOpenAIArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getOpenAI(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Capture properties of Open AI resource Integration.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOpenAIPlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetOpenAIPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.GetOpenAIResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetOpenAIPlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getOpenAIPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Status of the OpenAI Integration
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOpenAIStatus(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetOpenAIStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.GetOpenAIStatusResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetOpenAIStatusArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getOpenAIStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Status of the OpenAI Integration
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOpenAIStatusPlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetOpenAIStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.GetOpenAIStatusResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetOpenAIStatusPlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getOpenAIStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Fetch User API Key from internal database, if it was generated and stored while creating the Elasticsearch Organization.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrganizationApiKey(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetOrganizationApiKeyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.GetOrganizationApiKeyResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetOrganizationApiKeyArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getOrganizationApiKey(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Fetch User API Key from internal database, if it was generated and stored while creating the Elasticsearch Organization.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrganizationApiKeyPlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetOrganizationApiKeyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.GetOrganizationApiKeyResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetOrganizationApiKeyPlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getOrganizationApiKeyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Elastic Organization To Azure Subscription Mapping details for the logged-in user.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrganizationElasticToAzureSubscriptionMapping(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetOrganizationElasticToAzureSubscriptionMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.GetOrganizationElasticToAzureSubscriptionMappingResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetOrganizationElasticToAzureSubscriptionMappingArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getOrganizationElasticToAzureSubscriptionMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Elastic Organization To Azure Subscription Mapping details for the logged-in user.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrganizationElasticToAzureSubscriptionMappingPlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetOrganizationElasticToAzureSubscriptionMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.GetOrganizationElasticToAzureSubscriptionMappingResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetOrganizationElasticToAzureSubscriptionMappingPlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getOrganizationElasticToAzureSubscriptionMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Capture logs and metrics of Azure resources based on ARM tags.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagRule(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetTagRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.GetTagRuleResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetTagRuleArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getTagRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Capture logs and metrics of Azure resources based on ARM tags.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagRulePlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.GetTagRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.GetTagRuleResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.GetTagRulePlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.getTagRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List of elastic traffic filters in the account
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAllTrafficFilter(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ListAllTrafficFilterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.ListAllTrafficFilterResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ListAllTrafficFilterArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.listAllTrafficFilter(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List of elastic traffic filters in the account
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAllTrafficFilterPlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ListAllTrafficFilterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.ListAllTrafficFilterResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ListAllTrafficFilterPlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.listAllTrafficFilterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List of all active elastic deployments.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listConnectedPartnerResource(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ListConnectedPartnerResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.ListConnectedPartnerResourceResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ListConnectedPartnerResourceArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.listConnectedPartnerResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List of all active elastic deployments.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listConnectedPartnerResourcePlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ListConnectedPartnerResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.ListConnectedPartnerResourceResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ListConnectedPartnerResourcePlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.listConnectedPartnerResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The properties of deployment in Elastic cloud corresponding to the Elastic monitor resource.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDeploymentInfo(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ListDeploymentInfoArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.ListDeploymentInfoResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ListDeploymentInfoArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.listDeploymentInfo(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The properties of deployment in Elastic cloud corresponding to the Elastic monitor resource.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDeploymentInfoPlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ListDeploymentInfoPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.ListDeploymentInfoResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ListDeploymentInfoPlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.listDeploymentInfoPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List of elastic traffic filters in the account
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listListAssociatedTrafficFilter(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ListListAssociatedTrafficFilterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.ListListAssociatedTrafficFilterResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ListListAssociatedTrafficFilterArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.listListAssociatedTrafficFilter(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List of elastic traffic filters in the account
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listListAssociatedTrafficFilterPlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ListListAssociatedTrafficFilterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.ListListAssociatedTrafficFilterResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ListListAssociatedTrafficFilterPlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.listListAssociatedTrafficFilterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Response of a list operation.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listMonitoredResource(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ListMonitoredResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.ListMonitoredResourceResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ListMonitoredResourceArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.listMonitoredResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Response of a list operation.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listMonitoredResourcePlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ListMonitoredResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.ListMonitoredResourceResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ListMonitoredResourcePlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.listMonitoredResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Stack Versions that this version can upgrade to
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listUpgradableVersionDetails(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ListUpgradableVersionDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.ListUpgradableVersionDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ListUpgradableVersionDetailsArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.listUpgradableVersionDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Stack Versions that this version can upgrade to
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listUpgradableVersionDetailsPlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ListUpgradableVersionDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.ListUpgradableVersionDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ListUpgradableVersionDetailsPlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.listUpgradableVersionDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Response of a list operation.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listVMHost(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ListVMHostArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elastic.outputs.ListVMHostResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ListVMHostArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.listVMHost(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Response of a list operation.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listVMHostPlain(args: Endofunction[com.pulumi.azurenative.elastic.inputs.ListVMHostPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elastic.outputs.ListVMHostResult] =
      val argsBuilder = com.pulumi.azurenative.elastic.inputs.ListVMHostPlainArgs.builder
      com.pulumi.azurenative.elastic.ElasticFunctions.listVMHostPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Monitor resource.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2023-06-01.
   * 
   * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Monitor(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.elastic.MonitorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.elastic.MonitorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.elastic.Monitor(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The request to update subscriptions needed to be monitored by the Elastic monitor resource.
   * 
   * Uses Azure REST API version 2025-01-15-preview. In version 2.x of the Azure Native provider, it used API version 2024-05-01-preview.
   * 
   * Other available API versions: 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MonitoredSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.elastic.MonitoredSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.elastic.MonitoredSubscriptionArgs.builder
    com.pulumi.azurenative.elastic.MonitoredSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Capture properties of Open AI resource Integration.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2024-03-01.
   * 
   * Other available API versions: 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def OpenAI(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.elastic.OpenAIArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.elastic.OpenAIArgs.builder
    com.pulumi.azurenative.elastic.OpenAI(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Capture logs and metrics of Azure resources based on ARM tags.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2023-06-01.
   * 
   * Other available API versions: 2023-06-01, 2023-06-15-preview, 2023-07-01-preview, 2023-10-01-preview, 2023-11-01-preview, 2024-01-01-preview, 2024-05-01-preview, 2024-06-15-preview, 2024-10-01-preview, 2025-01-15-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elastic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TagRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.elastic.TagRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.elastic.TagRuleArgs.builder
    com.pulumi.azurenative.elastic.TagRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
