package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object operationalinsights:
  /**
   * The top level Log Analytics cluster resource container.
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2019-08-01-preview, 2020-03-01-preview, 2020-08-01, 2020-10-01, 2021-06-01, 2022-10-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Cluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationalinsights.ClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.operationalinsights.ClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.operationalinsights.Cluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The top level data export resource container.
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2020-08-01.
   * 
   * Other available API versions: 2019-08-01-preview, 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DataExport(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationalinsights.DataExportArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.operationalinsights.DataExportArgs.builder
    com.pulumi.azurenative.operationalinsights.DataExport(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Datasources under OMS Workspace.
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2020-08-01.
   * 
   * Other available API versions: 2015-11-01-preview, 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DataSource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationalinsights.DataSourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.operationalinsights.DataSourceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.operationalinsights.DataSource(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The top level Linked service resource container.
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2020-08-01.
   * 
   * Other available API versions: 2015-11-01-preview, 2019-08-01-preview, 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def LinkedService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationalinsights.LinkedServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.operationalinsights.LinkedServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.operationalinsights.LinkedService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Linked storage accounts top level resource container.
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2020-08-01.
   * 
   * Other available API versions: 2019-08-01-preview, 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def LinkedStorageAccount(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationalinsights.LinkedStorageAccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.operationalinsights.LinkedStorageAccountArgs.builder
    com.pulumi.azurenative.operationalinsights.LinkedStorageAccount(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A user-defined logical grouping of machines.
   * 
   * Uses Azure REST API version 2015-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2015-11-01-preview.
   */
  inline def MachineGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationalinsights.MachineGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.operationalinsights.MachineGroupArgs.builder
    com.pulumi.azurenative.operationalinsights.MachineGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object OperationalinsightsFunctions:
    /**
     * Gets a Log Analytics cluster instance.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2019-08-01-preview, 2020-03-01-preview, 2020-08-01, 2020-10-01, 2021-06-01, 2022-10-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCluster(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetClusterArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Log Analytics cluster instance.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2019-08-01-preview, 2020-03-01-preview, 2020-08-01, 2020-10-01, 2021-06-01, 2022-10-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterPlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetClusterPlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a data export instance.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2019-08-01-preview, 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataExport(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetDataExportArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetDataExportResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetDataExportArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getDataExport(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data export instance.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2019-08-01-preview, 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataExportPlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetDataExportPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetDataExportResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetDataExportPlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getDataExportPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a datasource instance.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2015-11-01-preview, 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataSource(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetDataSourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetDataSourceResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetDataSourceArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getDataSource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a datasource instance.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2015-11-01-preview, 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataSourcePlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetDataSourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetDataSourceResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetDataSourcePlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getDataSourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a linked service instance.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2015-11-01-preview, 2019-08-01-preview, 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLinkedService(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetLinkedServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetLinkedServiceResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetLinkedServiceArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getLinkedService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a linked service instance.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2015-11-01-preview, 2019-08-01-preview, 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLinkedServicePlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetLinkedServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetLinkedServiceResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetLinkedServicePlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getLinkedServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets all linked storage account of a specific data source type associated with the specified workspace.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2019-08-01-preview, 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLinkedStorageAccount(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetLinkedStorageAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetLinkedStorageAccountResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetLinkedStorageAccountArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getLinkedStorageAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets all linked storage account of a specific data source type associated with the specified workspace.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2019-08-01-preview, 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLinkedStorageAccountPlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetLinkedStorageAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetLinkedStorageAccountResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetLinkedStorageAccountPlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getLinkedStorageAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the specified machine group as it existed during the specified time interval.
     * 
     * Uses Azure REST API version 2015-11-01-preview.
     */
    inline def getMachineGroup(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetMachineGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetMachineGroupResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetMachineGroupArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getMachineGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the specified machine group as it existed during the specified time interval.
     * 
     * Uses Azure REST API version 2015-11-01-preview.
     */
    inline def getMachineGroupPlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetMachineGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetMachineGroupResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetMachineGroupPlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getMachineGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a specific Log Analytics Query defined within a Log Analytics QueryPack.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2019-09-01, 2019-09-01-preview, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getQuery(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetQueryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetQueryResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetQueryArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getQuery(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a specific Log Analytics Query defined within a Log Analytics QueryPack.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2019-09-01, 2019-09-01-preview, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getQueryPlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetQueryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetQueryResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetQueryPlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getQueryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a Log Analytics QueryPack.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2019-09-01, 2019-09-01-preview, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getQueryPack(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetQueryPackArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetQueryPackResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetQueryPackArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getQueryPack(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a Log Analytics QueryPack.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2019-09-01, 2019-09-01-preview, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getQueryPackPlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetQueryPackPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetQueryPackResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetQueryPackPlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getQueryPackPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified saved search for a given workspace.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSavedSearch(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetSavedSearchArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetSavedSearchResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetSavedSearchArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getSavedSearch(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified saved search for a given workspace.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSavedSearchPlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetSavedSearchPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetSavedSearchResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetSavedSearchPlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getSavedSearchPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the shared keys for a workspace.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSharedKeys(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetSharedKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetSharedKeysResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetSharedKeysArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getSharedKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the shared keys for a workspace.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSharedKeysPlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetSharedKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetSharedKeysResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetSharedKeysPlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getSharedKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a storage insight instance.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageInsightConfig(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetStorageInsightConfigArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetStorageInsightConfigResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetStorageInsightConfigArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getStorageInsightConfig(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a storage insight instance.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageInsightConfigPlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetStorageInsightConfigPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetStorageInsightConfigResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetStorageInsightConfigPlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getStorageInsightConfigPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets Log Analytics workspace Summary rules.
     * 
     * Uses Azure REST API version 2025-07-01.
     * 
     * Other available API versions: 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSummaryLog(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetSummaryLogArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetSummaryLogResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetSummaryLogArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getSummaryLog(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets Log Analytics workspace Summary rules.
     * 
     * Uses Azure REST API version 2025-07-01.
     * 
     * Other available API versions: 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSummaryLogPlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetSummaryLogPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetSummaryLogResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetSummaryLogPlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getSummaryLogPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Log Analytics workspace table.
     * 
     * Uses Azure REST API version 2026-03-01.
     * 
     * Other available API versions: 2021-12-01-preview, 2022-10-01, 2023-09-01, 2025-02-01, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTable(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetTableArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetTableResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetTableArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getTable(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Log Analytics workspace table.
     * 
     * Uses Azure REST API version 2026-03-01.
     * 
     * Other available API versions: 2021-12-01-preview, 2022-10-01, 2023-09-01, 2025-02-01, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTablePlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetTablePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetTableResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetTablePlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getTablePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a workspace instance.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2015-11-01-preview, 2020-03-01-preview, 2020-08-01, 2020-10-01, 2021-06-01, 2021-12-01-preview, 2022-10-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspace(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetWorkspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetWorkspaceArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getWorkspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a workspace instance.
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2015-11-01-preview, 2020-03-01-preview, 2020-08-01, 2020-10-01, 2021-06-01, 2021-12-01-preview, 2022-10-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspacePlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetWorkspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetWorkspacePlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getWorkspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the shared keys for a workspace.
     * 
     * Uses Azure REST API version 2015-11-01-preview.
     */
    inline def getWorkspaceSharedKeys(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetWorkspaceSharedKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.operationalinsights.outputs.GetWorkspaceSharedKeysResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetWorkspaceSharedKeysArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getWorkspaceSharedKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the shared keys for a workspace.
     * 
     * Uses Azure REST API version 2015-11-01-preview.
     */
    inline def getWorkspaceSharedKeysPlain(args: Endofunction[com.pulumi.azurenative.operationalinsights.inputs.GetWorkspaceSharedKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.operationalinsights.outputs.GetWorkspaceSharedKeysResult] =
      val argsBuilder = com.pulumi.azurenative.operationalinsights.inputs.GetWorkspaceSharedKeysPlainArgs.builder
      com.pulumi.azurenative.operationalinsights.OperationalinsightsFunctions.getWorkspaceSharedKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A Log Analytics QueryPack-Query definition.
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2019-09-01.
   * 
   * Other available API versions: 2019-09-01, 2019-09-01-preview, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Query(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationalinsights.QueryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.operationalinsights.QueryArgs.builder
    com.pulumi.azurenative.operationalinsights.Query(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Log Analytics QueryPack definition.
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2019-09-01.
   * 
   * Other available API versions: 2019-09-01, 2019-09-01-preview, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def QueryPack(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationalinsights.QueryPackArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.operationalinsights.QueryPackArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.operationalinsights.QueryPack(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Value object for saved search results.
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2020-08-01.
   * 
   * Other available API versions: 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SavedSearch(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationalinsights.SavedSearchArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.operationalinsights.SavedSearchArgs.builder
    com.pulumi.azurenative.operationalinsights.SavedSearch(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The top level storage insight resource container.
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2020-08-01.
   * 
   * Other available API versions: 2020-03-01-preview, 2020-08-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StorageInsightConfig(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationalinsights.StorageInsightConfigArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.operationalinsights.StorageInsightConfigArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.operationalinsights.StorageInsightConfig(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workspace data summary rules definition.
   * 
   * Uses Azure REST API version 2025-07-01.
   * 
   * Other available API versions: 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SummaryLog(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationalinsights.SummaryLogArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.operationalinsights.SummaryLogArgs.builder
    com.pulumi.azurenative.operationalinsights.SummaryLog(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workspace data table definition.
   * 
   * Uses Azure REST API version 2026-03-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2021-12-01-preview, 2022-10-01, 2023-09-01, 2025-02-01, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Table(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationalinsights.TableArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.operationalinsights.TableArgs.builder
    com.pulumi.azurenative.operationalinsights.Table(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The top level Workspace resource container.
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2015-11-01-preview, 2020-03-01-preview, 2020-08-01, 2020-10-01, 2021-06-01, 2021-12-01-preview, 2022-10-01, 2025-02-01, 2025-07-01, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native operationalinsights [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Workspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.operationalinsights.WorkspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.operationalinsights.WorkspaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.operationalinsights.Workspace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
