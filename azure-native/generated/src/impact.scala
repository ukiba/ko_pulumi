package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object impact:
  /**
   * A connector is a resource that can be used to proactively report impacts against workloads in Azure to Microsoft.
   * 
   * Uses Azure REST API version 2024-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-05-01-preview.
   * 
   * Other available API versions: 2025-01-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native impact [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Connector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.impact.ConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.impact.ConnectorArgs.builder
    com.pulumi.azurenative.impact.Connector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ImpactFunctions:
    /**
     * Get a Connector
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     * 
     * Other available API versions: 2025-01-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native impact [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnector(args: Endofunction[com.pulumi.azurenative.impact.inputs.GetConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.impact.outputs.GetConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.GetConnectorArgs.builder
      com.pulumi.azurenative.impact.ImpactFunctions.getConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Connector
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     * 
     * Other available API versions: 2025-01-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native impact [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectorPlain(args: Endofunction[com.pulumi.azurenative.impact.inputs.GetConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.impact.outputs.GetConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.GetConnectorPlainArgs.builder
      com.pulumi.azurenative.impact.ImpactFunctions.getConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Insight resources by workloadImpactName and insightName
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     * 
     * Other available API versions: 2025-01-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native impact [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInsight(args: Endofunction[com.pulumi.azurenative.impact.inputs.GetInsightArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.impact.outputs.GetInsightResult] =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.GetInsightArgs.builder
      com.pulumi.azurenative.impact.ImpactFunctions.getInsight(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Insight resources by workloadImpactName and insightName
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     * 
     * Other available API versions: 2025-01-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native impact [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInsightPlain(args: Endofunction[com.pulumi.azurenative.impact.inputs.GetInsightPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.impact.outputs.GetInsightResult] =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.GetInsightPlainArgs.builder
      com.pulumi.azurenative.impact.ImpactFunctions.getInsightPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Only for select HPC customers at this time, who can use this POST endpoint to trigger an action, where the UserRP/AzImpactRP service creates and returns a user-delegate SAS token for the storage account/container unique to the customer (identified by subscription ID).
     * 
     * Uses Azure REST API version 2026-01-01-preview.
     * 
     * Other available API versions: 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native impact [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUploadServiceUploadToken(args: Endofunction[com.pulumi.azurenative.impact.inputs.GetUploadServiceUploadTokenArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.impact.outputs.GetUploadServiceUploadTokenResult] =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.GetUploadServiceUploadTokenArgs.builder
      com.pulumi.azurenative.impact.ImpactFunctions.getUploadServiceUploadToken(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Only for select HPC customers at this time, who can use this POST endpoint to trigger an action, where the UserRP/AzImpactRP service creates and returns a user-delegate SAS token for the storage account/container unique to the customer (identified by subscription ID).
     * 
     * Uses Azure REST API version 2026-01-01-preview.
     * 
     * Other available API versions: 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native impact [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUploadServiceUploadTokenPlain(args: Endofunction[com.pulumi.azurenative.impact.inputs.GetUploadServiceUploadTokenPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.impact.outputs.GetUploadServiceUploadTokenResult] =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.GetUploadServiceUploadTokenPlainArgs.builder
      com.pulumi.azurenative.impact.ImpactFunctions.getUploadServiceUploadTokenPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a WorkloadImpact
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     * 
     * Other available API versions: 2025-01-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native impact [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadImpact(args: Endofunction[com.pulumi.azurenative.impact.inputs.GetWorkloadImpactArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.impact.outputs.GetWorkloadImpactResult] =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.GetWorkloadImpactArgs.builder
      com.pulumi.azurenative.impact.ImpactFunctions.getWorkloadImpact(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a WorkloadImpact
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     * 
     * Other available API versions: 2025-01-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native impact [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadImpactPlain(args: Endofunction[com.pulumi.azurenative.impact.inputs.GetWorkloadImpactPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.impact.outputs.GetWorkloadImpactResult] =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.GetWorkloadImpactPlainArgs.builder
      com.pulumi.azurenative.impact.ImpactFunctions.getWorkloadImpactPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Insight resource
   * 
   * Uses Azure REST API version 2024-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-05-01-preview.
   * 
   * Other available API versions: 2025-01-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native impact [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Insight(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.impact.InsightArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.impact.InsightArgs.builder
    com.pulumi.azurenative.impact.Insight(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workload Impact properties
   * 
   * Uses Azure REST API version 2024-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-05-01-preview.
   * 
   * Other available API versions: 2025-01-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native impact [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkloadImpact(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.impact.WorkloadImpactArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.impact.WorkloadImpactArgs.builder
    com.pulumi.azurenative.impact.WorkloadImpact(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
