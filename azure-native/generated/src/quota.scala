package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object quota:
  /**
   * Properties and filters for ShareQuota. The request parameter is optional, if there are no filters specified.
   * 
   * Uses Azure REST API version 2025-03-01. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-06-01-preview, 2024-10-15-preview, 2024-12-18-preview, 2025-03-15-preview, 2025-07-15, 2025-09-01, 2026-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native quota [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GroupQuota(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.quota.GroupQuotaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.quota.GroupQuotaArgs.builder
    com.pulumi.azurenative.quota.GroupQuota(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * This represents a Azure subscriptionId that is associated with a GroupQuotasEntity.
   * 
   * Uses Azure REST API version 2025-03-01. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-06-01-preview, 2024-10-15-preview, 2024-12-18-preview, 2025-03-15-preview, 2025-07-15, 2025-09-01, 2026-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native quota [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GroupQuotaSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.quota.GroupQuotaSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.quota.GroupQuotaSubscriptionArgs.builder
    com.pulumi.azurenative.quota.GroupQuotaSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object QuotaFunctions:
    /**
     * Gets the GroupQuotas for the name passed. It will return the GroupQuotas properties only. The details on group quota can be access from the group quota APIs.
     * 
     * Uses Azure REST API version 2025-03-01.
     * 
     * Other available API versions: 2023-06-01-preview, 2024-10-15-preview, 2024-12-18-preview, 2025-03-15-preview, 2025-07-15, 2025-09-01, 2026-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native quota [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGroupQuota(args: Endofunction[com.pulumi.azurenative.quota.inputs.GetGroupQuotaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.quota.outputs.GetGroupQuotaResult] =
      val argsBuilder = com.pulumi.azurenative.quota.inputs.GetGroupQuotaArgs.builder
      com.pulumi.azurenative.quota.QuotaFunctions.getGroupQuota(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the GroupQuotas for the name passed. It will return the GroupQuotas properties only. The details on group quota can be access from the group quota APIs.
     * 
     * Uses Azure REST API version 2025-03-01.
     * 
     * Other available API versions: 2023-06-01-preview, 2024-10-15-preview, 2024-12-18-preview, 2025-03-15-preview, 2025-07-15, 2025-09-01, 2026-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native quota [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGroupQuotaPlain(args: Endofunction[com.pulumi.azurenative.quota.inputs.GetGroupQuotaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.quota.outputs.GetGroupQuotaResult] =
      val argsBuilder = com.pulumi.azurenative.quota.inputs.GetGroupQuotaPlainArgs.builder
      com.pulumi.azurenative.quota.QuotaFunctions.getGroupQuotaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the subscriptionIds along with its provisioning state for being associated with the GroupQuota. If the subscription is not a member of GroupQuota, it will return 404, else 200.
     * 
     * Uses Azure REST API version 2025-03-01.
     * 
     * Other available API versions: 2023-06-01-preview, 2024-10-15-preview, 2024-12-18-preview, 2025-03-15-preview, 2025-07-15, 2025-09-01, 2026-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native quota [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGroupQuotaSubscription(args: Endofunction[com.pulumi.azurenative.quota.inputs.GetGroupQuotaSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.quota.outputs.GetGroupQuotaSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.quota.inputs.GetGroupQuotaSubscriptionArgs.builder
      com.pulumi.azurenative.quota.QuotaFunctions.getGroupQuotaSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the subscriptionIds along with its provisioning state for being associated with the GroupQuota. If the subscription is not a member of GroupQuota, it will return 404, else 200.
     * 
     * Uses Azure REST API version 2025-03-01.
     * 
     * Other available API versions: 2023-06-01-preview, 2024-10-15-preview, 2024-12-18-preview, 2025-03-15-preview, 2025-07-15, 2025-09-01, 2026-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native quota [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGroupQuotaSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.quota.inputs.GetGroupQuotaSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.quota.outputs.GetGroupQuotaSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.quota.inputs.GetGroupQuotaSubscriptionPlainArgs.builder
      com.pulumi.azurenative.quota.QuotaFunctions.getGroupQuotaSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
