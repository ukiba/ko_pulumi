package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object dashboard:
  /**
   * The managed dashboard resource type.
   * 
   * Uses Azure REST API version 2024-11-01-preview.
   * 
   * Other available API versions: 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Dashboard(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dashboard.DashboardArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dashboard.DashboardArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dashboard.Dashboard(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The dashboard definition resource type.
   * 
   * Uses Azure REST API version 2025-09-01-preview.
   */
  inline def DashboardDefinition(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dashboard.DashboardDefinitionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dashboard.DashboardDefinitionArgs.builder
    com.pulumi.azurenative.dashboard.DashboardDefinition(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DashboardFunctions:
    /**
     * Get the properties of a specific dashboard for grafana resource.
     * 
     * Uses Azure REST API version 2024-11-01-preview.
     * 
     * Other available API versions: 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDashboard(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.GetDashboardArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dashboard.outputs.GetDashboardResult] =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.GetDashboardArgs.builder
      com.pulumi.azurenative.dashboard.DashboardFunctions.getDashboard(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the properties of a specific dashboard for grafana resource.
     * 
     * Uses Azure REST API version 2024-11-01-preview.
     * 
     * Other available API versions: 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDashboardPlain(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.GetDashboardPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dashboard.outputs.GetDashboardResult] =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.GetDashboardPlainArgs.builder
      com.pulumi.azurenative.dashboard.DashboardFunctions.getDashboardPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the properties of a specific dashboard definition.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     */
    inline def getDashboardDefinition(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.GetDashboardDefinitionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dashboard.outputs.GetDashboardDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.GetDashboardDefinitionArgs.builder
      com.pulumi.azurenative.dashboard.DashboardFunctions.getDashboardDefinition(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the properties of a specific dashboard definition.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     */
    inline def getDashboardDefinitionPlain(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.GetDashboardDefinitionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dashboard.outputs.GetDashboardDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.GetDashboardDefinitionPlainArgs.builder
      com.pulumi.azurenative.dashboard.DashboardFunctions.getDashboardDefinitionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The grafana resource type.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2022-08-01, 2022-10-01-preview, 2023-09-01, 2023-10-01-preview, 2024-11-01-preview, 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGrafana(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.GetGrafanaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dashboard.outputs.GetGrafanaResult] =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.GetGrafanaArgs.builder
      com.pulumi.azurenative.dashboard.DashboardFunctions.getGrafana(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The grafana resource type.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2022-08-01, 2022-10-01-preview, 2023-09-01, 2023-10-01-preview, 2024-11-01-preview, 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGrafanaPlain(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.GetGrafanaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dashboard.outputs.GetGrafanaResult] =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.GetGrafanaPlainArgs.builder
      com.pulumi.azurenative.dashboard.DashboardFunctions.getGrafanaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The integration fabric resource type.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2023-10-01-preview, 2024-11-01-preview, 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationFabric(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.GetIntegrationFabricArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dashboard.outputs.GetIntegrationFabricResult] =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.GetIntegrationFabricArgs.builder
      com.pulumi.azurenative.dashboard.DashboardFunctions.getIntegrationFabric(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The integration fabric resource type.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2023-10-01-preview, 2024-11-01-preview, 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationFabricPlain(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.GetIntegrationFabricPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dashboard.outputs.GetIntegrationFabricResult] =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.GetIntegrationFabricPlainArgs.builder
      com.pulumi.azurenative.dashboard.DashboardFunctions.getIntegrationFabricPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The managed private endpoint resource type.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2022-10-01-preview, 2023-09-01, 2023-10-01-preview, 2024-11-01-preview, 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedPrivateEndpoint(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.GetManagedPrivateEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dashboard.outputs.GetManagedPrivateEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.GetManagedPrivateEndpointArgs.builder
      com.pulumi.azurenative.dashboard.DashboardFunctions.getManagedPrivateEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The managed private endpoint resource type.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2022-10-01-preview, 2023-09-01, 2023-10-01-preview, 2024-11-01-preview, 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedPrivateEndpointPlain(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.GetManagedPrivateEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dashboard.outputs.GetManagedPrivateEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.GetManagedPrivateEndpointPlainArgs.builder
      com.pulumi.azurenative.dashboard.DashboardFunctions.getManagedPrivateEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The Private Endpoint Connection resource.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2022-08-01, 2022-10-01-preview, 2023-09-01, 2023-10-01-preview, 2024-11-01-preview, 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dashboard.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.dashboard.DashboardFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The Private Endpoint Connection resource.
     * 
     * Uses Azure REST API version 2024-10-01.
     * 
     * Other available API versions: 2022-08-01, 2022-10-01-preview, 2023-09-01, 2023-10-01-preview, 2024-11-01-preview, 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dashboard.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.dashboard.DashboardFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The grafana resource type.
   * 
   * Uses Azure REST API version 2024-10-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2022-08-01, 2022-10-01-preview, 2023-09-01, 2023-10-01-preview, 2024-11-01-preview, 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:dashboard:Grafana myWorkspace /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Dashboard/grafana/{workspaceName}
   * ```
   */
  inline def Grafana(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dashboard.GrafanaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dashboard.GrafanaArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dashboard.Grafana(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The integration fabric resource type.
   * 
   * Uses Azure REST API version 2024-10-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2023-10-01-preview, 2024-11-01-preview, 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IntegrationFabric(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dashboard.IntegrationFabricArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dashboard.IntegrationFabricArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dashboard.IntegrationFabric(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The managed private endpoint resource type.
   * 
   * Uses Azure REST API version 2024-10-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01-preview.
   * 
   * Other available API versions: 2022-10-01-preview, 2023-09-01, 2023-10-01-preview, 2024-11-01-preview, 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagedPrivateEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dashboard.ManagedPrivateEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dashboard.ManagedPrivateEndpointArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dashboard.ManagedPrivateEndpoint(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2024-10-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2022-08-01, 2022-10-01-preview, 2023-09-01, 2023-10-01-preview, 2024-11-01-preview, 2025-08-01, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dashboard [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dashboard.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dashboard.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.dashboard.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
