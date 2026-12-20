package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object kusto:
  /**
   * Class representing an attached database configuration.
   * 
   * Uses Azure REST API version 2024-04-13. In version 2.x of the Azure Native provider, it used API version 2022-12-29.
   * 
   * Other available API versions: 2019-09-07, 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AttachedDatabaseConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.AttachedDatabaseConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kusto.AttachedDatabaseConfigurationArgs.builder
    com.pulumi.azurenative.kusto.AttachedDatabaseConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a Kusto cluster.
   * 
   * Uses Azure REST API version 2024-04-13. In version 2.x of the Azure Native provider, it used API version 2022-12-29.
   * 
   * Other available API versions: 2018-09-07-preview, 2019-01-21, 2019-05-15, 2019-09-07, 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Cluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.ClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.kusto.ClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.kusto.Cluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a cluster principal assignment.
   * 
   * Uses Azure REST API version 2024-04-13. In version 2.x of the Azure Native provider, it used API version 2022-12-29.
   * 
   * Other available API versions: 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ClusterPrincipalAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.ClusterPrincipalAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kusto.ClusterPrincipalAssignmentArgs.builder
    com.pulumi.azurenative.kusto.ClusterPrincipalAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a CosmosDb data connection.
   * 
   * Uses Azure REST API version 2024-04-13. In version 2.x of the Azure Native provider, it used API version 2022-12-29.
   */
  inline def CosmosDbDataConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.CosmosDbDataConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kusto.CosmosDbDataConnectionArgs.builder
    com.pulumi.azurenative.kusto.CosmosDbDataConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a database principal assignment.
   * 
   * Uses Azure REST API version 2024-04-13. In version 2.x of the Azure Native provider, it used API version 2022-12-29.
   * 
   * Other available API versions: 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DatabasePrincipalAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.DatabasePrincipalAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kusto.DatabasePrincipalAssignmentArgs.builder
    com.pulumi.azurenative.kusto.DatabasePrincipalAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing an Event Grid data connection.
   * 
   * Uses Azure REST API version 2024-04-13. In version 2.x of the Azure Native provider, it used API version 2022-12-29.
   */
  inline def EventGridDataConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.EventGridDataConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kusto.EventGridDataConnectionArgs.builder
    com.pulumi.azurenative.kusto.EventGridDataConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing an event hub connection.
   * 
   * Uses Azure REST API version 2018-09-07-preview. In version 2.x of the Azure Native provider, it used API version 2018-09-07-preview.
   */
  inline def EventHubConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.EventHubConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kusto.EventHubConnectionArgs.builder
    com.pulumi.azurenative.kusto.EventHubConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing an event hub data connection.
   * 
   * Uses Azure REST API version 2024-04-13. In version 2.x of the Azure Native provider, it used API version 2022-12-29.
   */
  inline def EventHubDataConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.EventHubDataConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kusto.EventHubDataConnectionArgs.builder
    com.pulumi.azurenative.kusto.EventHubDataConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing an iot hub data connection.
   * 
   * Uses Azure REST API version 2024-04-13. In version 2.x of the Azure Native provider, it used API version 2022-12-29.
   */
  inline def IotHubDataConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.IotHubDataConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kusto.IotHubDataConnectionArgs.builder
    com.pulumi.azurenative.kusto.IotHubDataConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object KustoFunctions:
    /**
     * Returns an attached database configuration.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2019-09-07, 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAttachedDatabaseConfiguration(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetAttachedDatabaseConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetAttachedDatabaseConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetAttachedDatabaseConfigurationArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getAttachedDatabaseConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns an attached database configuration.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2019-09-07, 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAttachedDatabaseConfigurationPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetAttachedDatabaseConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetAttachedDatabaseConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetAttachedDatabaseConfigurationPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getAttachedDatabaseConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Kusto cluster.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2018-09-07-preview, 2019-01-21, 2019-05-15, 2019-09-07, 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCluster(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetClusterArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Kusto cluster.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2018-09-07-preview, 2019-01-21, 2019-05-15, 2019-09-07, 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetClusterPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Kusto cluster principalAssignment.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterPrincipalAssignment(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetClusterPrincipalAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetClusterPrincipalAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetClusterPrincipalAssignmentArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getClusterPrincipalAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Kusto cluster principalAssignment.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterPrincipalAssignmentPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetClusterPrincipalAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetClusterPrincipalAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetClusterPrincipalAssignmentPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getClusterPrincipalAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a data connection.
     * 
     * Uses Azure REST API version 2024-04-13.
     */
    inline def getCosmosDbDataConnection(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetCosmosDbDataConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetCosmosDbDataConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetCosmosDbDataConnectionArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getCosmosDbDataConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a data connection.
     * 
     * Uses Azure REST API version 2024-04-13.
     */
    inline def getCosmosDbDataConnectionPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetCosmosDbDataConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetCosmosDbDataConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetCosmosDbDataConnectionPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getCosmosDbDataConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Kusto cluster database principalAssignment.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabasePrincipalAssignment(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetDatabasePrincipalAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetDatabasePrincipalAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetDatabasePrincipalAssignmentArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getDatabasePrincipalAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Kusto cluster database principalAssignment.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabasePrincipalAssignmentPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetDatabasePrincipalAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetDatabasePrincipalAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetDatabasePrincipalAssignmentPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getDatabasePrincipalAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a data connection.
     * 
     * Uses Azure REST API version 2024-04-13.
     */
    inline def getEventGridDataConnection(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetEventGridDataConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetEventGridDataConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetEventGridDataConnectionArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getEventGridDataConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a data connection.
     * 
     * Uses Azure REST API version 2024-04-13.
     */
    inline def getEventGridDataConnectionPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetEventGridDataConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetEventGridDataConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetEventGridDataConnectionPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getEventGridDataConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns an Event Hub connection.
     * 
     * Uses Azure REST API version 2018-09-07-preview.
     */
    inline def getEventHubConnection(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetEventHubConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetEventHubConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetEventHubConnectionArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getEventHubConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns an Event Hub connection.
     * 
     * Uses Azure REST API version 2018-09-07-preview.
     */
    inline def getEventHubConnectionPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetEventHubConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetEventHubConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetEventHubConnectionPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getEventHubConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a data connection.
     * 
     * Uses Azure REST API version 2024-04-13.
     */
    inline def getEventHubDataConnection(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetEventHubDataConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetEventHubDataConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetEventHubDataConnectionArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getEventHubDataConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a data connection.
     * 
     * Uses Azure REST API version 2024-04-13.
     */
    inline def getEventHubDataConnectionPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetEventHubDataConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetEventHubDataConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetEventHubDataConnectionPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getEventHubDataConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a data connection.
     * 
     * Uses Azure REST API version 2024-04-13.
     */
    inline def getIotHubDataConnection(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetIotHubDataConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetIotHubDataConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetIotHubDataConnectionArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getIotHubDataConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a data connection.
     * 
     * Uses Azure REST API version 2024-04-13.
     */
    inline def getIotHubDataConnectionPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetIotHubDataConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetIotHubDataConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetIotHubDataConnectionPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getIotHubDataConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a managed private endpoint.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedPrivateEndpoint(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetManagedPrivateEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetManagedPrivateEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetManagedPrivateEndpointArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getManagedPrivateEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a managed private endpoint.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedPrivateEndpointPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetManagedPrivateEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetManagedPrivateEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetManagedPrivateEndpointPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getManagedPrivateEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a database.
     * 
     * Uses Azure REST API version 2024-04-13.
     */
    inline def getReadOnlyFollowingDatabase(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetReadOnlyFollowingDatabaseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetReadOnlyFollowingDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetReadOnlyFollowingDatabaseArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getReadOnlyFollowingDatabase(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a database.
     * 
     * Uses Azure REST API version 2024-04-13.
     */
    inline def getReadOnlyFollowingDatabasePlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetReadOnlyFollowingDatabasePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetReadOnlyFollowingDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetReadOnlyFollowingDatabasePlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getReadOnlyFollowingDatabasePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a database.
     * 
     * Uses Azure REST API version 2024-04-13.
     */
    inline def getReadWriteDatabase(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetReadWriteDatabaseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetReadWriteDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetReadWriteDatabaseArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getReadWriteDatabase(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a database.
     * 
     * Uses Azure REST API version 2024-04-13.
     */
    inline def getReadWriteDatabasePlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetReadWriteDatabasePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetReadWriteDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetReadWriteDatabasePlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getReadWriteDatabasePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a sandbox custom image
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSandboxCustomImage(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetSandboxCustomImageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetSandboxCustomImageResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetSandboxCustomImageArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getSandboxCustomImage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a sandbox custom image
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSandboxCustomImagePlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetSandboxCustomImagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetSandboxCustomImageResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetSandboxCustomImagePlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getSandboxCustomImagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Kusto cluster database script.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScript(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetScriptArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.GetScriptResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetScriptArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getScript(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Kusto cluster database script.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScriptPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.GetScriptPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.GetScriptResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.GetScriptPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.getScriptPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the allowed callout policies for the specified service.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listClusterCalloutPolicies(args: Endofunction[com.pulumi.azurenative.kusto.inputs.ListClusterCalloutPoliciesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.ListClusterCalloutPoliciesResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.ListClusterCalloutPoliciesArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.listClusterCalloutPolicies(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the allowed callout policies for the specified service.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listClusterCalloutPoliciesPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.ListClusterCalloutPoliciesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.ListClusterCalloutPoliciesResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.ListClusterCalloutPoliciesPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.listClusterCalloutPoliciesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a list of databases that are owned by this cluster and were followed by another cluster.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2019-09-07, 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listClusterFollowerDatabases(args: Endofunction[com.pulumi.azurenative.kusto.inputs.ListClusterFollowerDatabasesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.ListClusterFollowerDatabasesResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.ListClusterFollowerDatabasesArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.listClusterFollowerDatabases(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a list of databases that are owned by this cluster and were followed by another cluster.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2019-09-07, 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listClusterFollowerDatabasesPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.ListClusterFollowerDatabasesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.ListClusterFollowerDatabasesResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.ListClusterFollowerDatabasesPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.listClusterFollowerDatabasesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a list of language extensions that can run within KQL queries.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listClusterLanguageExtensions(args: Endofunction[com.pulumi.azurenative.kusto.inputs.ListClusterLanguageExtensionsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.ListClusterLanguageExtensionsResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.ListClusterLanguageExtensionsArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.listClusterLanguageExtensions(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a list of language extensions that can run within KQL queries.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listClusterLanguageExtensionsPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.ListClusterLanguageExtensionsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.ListClusterLanguageExtensionsResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.ListClusterLanguageExtensionsPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.listClusterLanguageExtensionsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a list of database principals of the given Kusto cluster and database.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2018-09-07-preview, 2019-01-21, 2019-05-15, 2019-09-07, 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDatabasePrincipals(args: Endofunction[com.pulumi.azurenative.kusto.inputs.ListDatabasePrincipalsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kusto.outputs.ListDatabasePrincipalsResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.ListDatabasePrincipalsArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.listDatabasePrincipals(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a list of database principals of the given Kusto cluster and database.
     * 
     * Uses Azure REST API version 2024-04-13.
     * 
     * Other available API versions: 2018-09-07-preview, 2019-01-21, 2019-05-15, 2019-09-07, 2019-11-09, 2020-02-15, 2020-06-14, 2020-09-18, 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDatabasePrincipalsPlain(args: Endofunction[com.pulumi.azurenative.kusto.inputs.ListDatabasePrincipalsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kusto.outputs.ListDatabasePrincipalsResult] =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.ListDatabasePrincipalsPlainArgs.builder
      com.pulumi.azurenative.kusto.KustoFunctions.listDatabasePrincipalsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Class representing a managed private endpoint.
   * 
   * Uses Azure REST API version 2024-04-13. In version 2.x of the Azure Native provider, it used API version 2022-12-29.
   * 
   * Other available API versions: 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagedPrivateEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.ManagedPrivateEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kusto.ManagedPrivateEndpointArgs.builder
    com.pulumi.azurenative.kusto.ManagedPrivateEndpoint(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A private endpoint connection
   * 
   * Uses Azure REST API version 2024-04-13. In version 2.x of the Azure Native provider, it used API version 2022-12-29.
   * 
   * Other available API versions: 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kusto.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.kusto.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a read only following database.
   * 
   * Uses Azure REST API version 2024-04-13. In version 2.x of the Azure Native provider, it used API version 2022-12-29.
   */
  inline def ReadOnlyFollowingDatabase(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.ReadOnlyFollowingDatabaseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kusto.ReadOnlyFollowingDatabaseArgs.builder
    com.pulumi.azurenative.kusto.ReadOnlyFollowingDatabase(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a read write database.
   * 
   * Uses Azure REST API version 2024-04-13. In version 2.x of the Azure Native provider, it used API version 2022-12-29.
   */
  inline def ReadWriteDatabase(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.ReadWriteDatabaseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kusto.ReadWriteDatabaseArgs.builder
    com.pulumi.azurenative.kusto.ReadWriteDatabase(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a Kusto sandbox custom image.
   * 
   * Uses Azure REST API version 2024-04-13. In version 2.x of the Azure Native provider, it used API version 2023-08-15.
   * 
   * Other available API versions: 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SandboxCustomImage(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.SandboxCustomImageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kusto.SandboxCustomImageArgs.builder
    com.pulumi.azurenative.kusto.SandboxCustomImage(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a database script.
   * 
   * Uses Azure REST API version 2024-04-13. In version 2.x of the Azure Native provider, it used API version 2022-12-29.
   * 
   * Other available API versions: 2021-01-01, 2021-08-27, 2022-02-01, 2022-07-07, 2022-11-11, 2022-12-29, 2023-05-02, 2023-08-15, 2025-02-14. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kusto [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Script(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kusto.ScriptArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kusto.ScriptArgs.builder
    com.pulumi.azurenative.kusto.Script(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
