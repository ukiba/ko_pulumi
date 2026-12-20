package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object hdinsight:
  /**
   * The HDInsight cluster application
   * 
   * Uses Azure REST API version 2024-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Application(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hdinsight.ApplicationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hdinsight.ApplicationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hdinsight.Application(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The HDInsight cluster.
   * 
   * Uses Azure REST API version 2024-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Cluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hdinsight.ClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hdinsight.ClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hdinsight.Cluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The cluster monitoring status response.
   * 
   * Uses Azure REST API version 2024-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Extension(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hdinsight.ExtensionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.hdinsight.ExtensionArgs.builder
    com.pulumi.azurenative.hdinsight.Extension(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The azure monitor status response.
   * 
   * Uses Azure REST API version 2024-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-08-01-preview.
   * 
   * Other available API versions: 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ExtensionAzureMonitorAgentStatus(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hdinsight.ExtensionAzureMonitorAgentStatusArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.hdinsight.ExtensionAzureMonitorAgentStatusArgs.builder
    com.pulumi.azurenative.hdinsight.ExtensionAzureMonitorAgentStatus(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The azure monitor status response.
   * 
   * Uses Azure REST API version 2024-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ExtensionAzureMonitorStatus(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hdinsight.ExtensionAzureMonitorStatusArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.hdinsight.ExtensionAzureMonitorStatusArgs.builder
    com.pulumi.azurenative.hdinsight.ExtensionAzureMonitorStatus(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The cluster monitoring status response.
   * 
   * Uses Azure REST API version 2024-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ExtensionMonitoringStatus(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hdinsight.ExtensionMonitoringStatusArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.hdinsight.ExtensionMonitoringStatusArgs.builder
    com.pulumi.azurenative.hdinsight.ExtensionMonitoringStatus(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object HdinsightFunctions:
    /**
     * Gets properties of the specified application.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplication(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetApplicationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hdinsight.outputs.GetApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetApplicationArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getApplication(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of the specified application.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplicationPlain(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetApplicationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hdinsight.outputs.GetApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetApplicationPlainArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getApplicationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified cluster.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCluster(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hdinsight.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetClusterArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified cluster.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterPlain(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hdinsight.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetClusterPlainArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the gateway settings for the specified cluster.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterGatewaySettings(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetClusterGatewaySettingsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hdinsight.outputs.GetClusterGatewaySettingsResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetClusterGatewaySettingsArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getClusterGatewaySettings(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the gateway settings for the specified cluster.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterGatewaySettingsPlain(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetClusterGatewaySettingsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hdinsight.outputs.GetClusterGatewaySettingsResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetClusterGatewaySettingsPlainArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getClusterGatewaySettingsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the extension properties for the specified HDInsight cluster extension.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExtension(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetExtensionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hdinsight.outputs.GetExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetExtensionArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getExtension(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the extension properties for the specified HDInsight cluster extension.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExtensionPlain(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetExtensionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hdinsight.outputs.GetExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetExtensionPlainArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getExtensionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the status of Azure Monitor Agent on the HDInsight cluster.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExtensionAzureMonitorAgentStatus(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetExtensionAzureMonitorAgentStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hdinsight.outputs.GetExtensionAzureMonitorAgentStatusResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetExtensionAzureMonitorAgentStatusArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getExtensionAzureMonitorAgentStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the status of Azure Monitor Agent on the HDInsight cluster.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExtensionAzureMonitorAgentStatusPlain(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetExtensionAzureMonitorAgentStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hdinsight.outputs.GetExtensionAzureMonitorAgentStatusResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetExtensionAzureMonitorAgentStatusPlainArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getExtensionAzureMonitorAgentStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the status of Azure Monitor on the HDInsight cluster.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExtensionAzureMonitorStatus(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetExtensionAzureMonitorStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hdinsight.outputs.GetExtensionAzureMonitorStatusResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetExtensionAzureMonitorStatusArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getExtensionAzureMonitorStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the status of Azure Monitor on the HDInsight cluster.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExtensionAzureMonitorStatusPlain(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetExtensionAzureMonitorStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hdinsight.outputs.GetExtensionAzureMonitorStatusResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetExtensionAzureMonitorStatusPlainArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getExtensionAzureMonitorStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the status of Operations Management Suite (OMS) on the HDInsight cluster.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExtensionMonitoringStatus(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetExtensionMonitoringStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hdinsight.outputs.GetExtensionMonitoringStatusResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetExtensionMonitoringStatusArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getExtensionMonitoringStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the status of Operations Management Suite (OMS) on the HDInsight cluster.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExtensionMonitoringStatusPlain(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetExtensionMonitoringStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hdinsight.outputs.GetExtensionMonitoringStatusResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetExtensionMonitoringStatusPlainArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getExtensionMonitoringStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specific private endpoint connection.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hdinsight.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specific private endpoint connection.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.hdinsight.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hdinsight.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.hdinsight.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.hdinsight.HdinsightFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The private endpoint connection.
   * 
   * Uses Azure REST API version 2024-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-06-01, 2023-04-15-preview, 2023-08-15-preview, 2025-01-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hdinsight [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hdinsight.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.hdinsight.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.hdinsight.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
