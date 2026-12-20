package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object workloads:
  /**
   * Define the backup connection resource of virtual instance for SAP..
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   */
  inline def ACSSBackupConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.workloads.ACSSBackupConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.workloads.ACSSBackupConnectionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.workloads.ACSSBackupConnection(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A alert associated with SAP monitor.
   * 
   * Uses Azure REST API version 2024-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-02-01-preview.
   */
  inline def Alert(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.workloads.AlertArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.workloads.AlertArgs.builder
    com.pulumi.azurenative.workloads.Alert(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the connector resource.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   */
  inline def Connector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.workloads.ConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.workloads.ConnectorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.workloads.Connector(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * SAP monitor info on Azure (ARM properties and SAP monitor properties)
   * 
   * Uses Azure REST API version 2024-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-12-01-preview.
   * 
   * Other available API versions: 2023-04-01, 2023-10-01-preview, 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Monitor(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.workloads.MonitorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.workloads.MonitorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.workloads.Monitor(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A provider instance associated with SAP monitor.
   * 
   * Uses Azure REST API version 2024-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-10-01-preview, 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ProviderInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.workloads.ProviderInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.workloads.ProviderInstanceArgs.builder
    com.pulumi.azurenative.workloads.ProviderInstance(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the SAP Application Server Instance resource.
   * 
   * Uses Azure REST API version 2024-09-01.
   */
  inline def SapApplicationServerInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.workloads.SapApplicationServerInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.workloads.SapApplicationServerInstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.workloads.SapApplicationServerInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the SAP Central Services Instance resource.
   * 
   * Uses Azure REST API version 2024-09-01.
   */
  inline def SapCentralServerInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.workloads.SapCentralServerInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.workloads.SapCentralServerInstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.workloads.SapCentralServerInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the Database resource.
   * 
   * Uses Azure REST API version 2024-09-01.
   */
  inline def SapDatabaseInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.workloads.SapDatabaseInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.workloads.SapDatabaseInstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.workloads.SapDatabaseInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the SAP Migration discovery site resource.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   */
  inline def SapDiscoverySite(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.workloads.SapDiscoverySiteArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.workloads.SapDiscoverySiteArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.workloads.SapDiscoverySite(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the SAP Instance resource.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   */
  inline def SapInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.workloads.SapInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.workloads.SapInstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.workloads.SapInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * configuration associated with SAP Landscape Monitor Dashboard.
   * 
   * Uses Azure REST API version 2024-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-10-01-preview, 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SapLandscapeMonitor(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.workloads.SapLandscapeMonitorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.workloads.SapLandscapeMonitorArgs.builder
    com.pulumi.azurenative.workloads.SapLandscapeMonitor(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the Virtual Instance for SAP solutions resource.
   * 
   * Uses Azure REST API version 2024-09-01.
   */
  inline def SapVirtualInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.workloads.SapVirtualInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.workloads.SapVirtualInstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.workloads.SapVirtualInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the Server Instance resource.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   */
  inline def ServerInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.workloads.ServerInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.workloads.ServerInstanceArgs.builder
    com.pulumi.azurenative.workloads.ServerInstance(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object WorkloadsFunctions:
    /**
     * Gets the backup connection resource of virtual instance for SAP.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     */
    inline def getACSSBackupConnection(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetACSSBackupConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetACSSBackupConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetACSSBackupConnectionArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getACSSBackupConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the backup connection resource of virtual instance for SAP.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     */
    inline def getACSSBackupConnectionPlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetACSSBackupConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetACSSBackupConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetACSSBackupConnectionPlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getACSSBackupConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets properties of an alert for the specified subscription, resource group, SAP monitor name, and resource name.
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     */
    inline def getAlert(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetAlertArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetAlertResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetAlertArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getAlert(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of an alert for the specified subscription, resource group, SAP monitor name, and resource name.
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     */
    inline def getAlertPlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetAlertPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetAlertResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetAlertPlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getAlertPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a connector resource
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     */
    inline def getConnector(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetConnectorArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a connector resource
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     */
    inline def getConnectorPlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetConnectorPlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets properties of a SAP monitor for the specified subscription, resource group, and resource name.
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2023-04-01, 2023-10-01-preview, 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitor(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetMonitorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetMonitorResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetMonitorArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getMonitor(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of a SAP monitor for the specified subscription, resource group, and resource name.
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2023-04-01, 2023-10-01-preview, 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitorPlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetMonitorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetMonitorResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetMonitorPlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getMonitorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets properties of a provider instance for the specified subscription, resource group, SAP monitor name, and resource name.
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2023-04-01, 2023-10-01-preview, 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProviderInstance(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetProviderInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetProviderInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetProviderInstanceArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getProviderInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of a provider instance for the specified subscription, resource group, SAP monitor name, and resource name.
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2023-04-01, 2023-10-01-preview, 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProviderInstancePlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetProviderInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetProviderInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetProviderInstancePlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getProviderInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the recommended SAP Availability Zone Pair Details for your region.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSAPAvailabilityZoneDetails(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSAPAvailabilityZoneDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSAPAvailabilityZoneDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSAPAvailabilityZoneDetailsArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSAPAvailabilityZoneDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the recommended SAP Availability Zone Pair Details for your region.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSAPAvailabilityZoneDetailsPlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSAPAvailabilityZoneDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSAPAvailabilityZoneDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSAPAvailabilityZoneDetailsPlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSAPAvailabilityZoneDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the SAP Disk Configuration Layout prod/non-prod SAP System.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSAPDiskConfigurations(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSAPDiskConfigurationsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSAPDiskConfigurationsResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSAPDiskConfigurationsArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSAPDiskConfigurations(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the SAP Disk Configuration Layout prod/non-prod SAP System.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSAPDiskConfigurationsPlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSAPDiskConfigurationsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSAPDiskConfigurationsResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSAPDiskConfigurationsPlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSAPDiskConfigurationsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get SAP sizing recommendations by providing input SAPS for application tier and memory required for database tier
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSAPSizingRecommendations(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSAPSizingRecommendationsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSAPSizingRecommendationsResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSAPSizingRecommendationsArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSAPSizingRecommendations(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get SAP sizing recommendations by providing input SAPS for application tier and memory required for database tier
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSAPSizingRecommendationsPlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSAPSizingRecommendationsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSAPSizingRecommendationsResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSAPSizingRecommendationsPlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSAPSizingRecommendationsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a list of SAP supported SKUs for ASCS, Application and Database tier.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSAPSupportedSku(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSAPSupportedSkuArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSAPSupportedSkuResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSAPSupportedSkuArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSAPSupportedSku(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a list of SAP supported SKUs for ASCS, Application and Database tier.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSAPSupportedSkuPlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSAPSupportedSkuPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSAPSupportedSkuResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSAPSupportedSkuPlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSAPSupportedSkuPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the SAP Application Server Instance corresponding to the Virtual Instance for SAP solutions resource.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapApplicationServerInstance(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapApplicationServerInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSapApplicationServerInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapApplicationServerInstanceArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapApplicationServerInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the SAP Application Server Instance corresponding to the Virtual Instance for SAP solutions resource.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapApplicationServerInstancePlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapApplicationServerInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSapApplicationServerInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapApplicationServerInstancePlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapApplicationServerInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the SAP Central Services Instance resource.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapCentralServerInstance(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapCentralServerInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSapCentralServerInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapCentralServerInstanceArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapCentralServerInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the SAP Central Services Instance resource.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapCentralServerInstancePlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapCentralServerInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSapCentralServerInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapCentralServerInstancePlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapCentralServerInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the SAP Database Instance resource.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapDatabaseInstance(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapDatabaseInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSapDatabaseInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapDatabaseInstanceArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapDatabaseInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the SAP Database Instance resource.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapDatabaseInstancePlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapDatabaseInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSapDatabaseInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapDatabaseInstancePlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapDatabaseInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a SAP Migration discovery site resource.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     */
    inline def getSapDiscoverySite(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapDiscoverySiteArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSapDiscoverySiteResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapDiscoverySiteArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapDiscoverySite(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a SAP Migration discovery site resource.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     */
    inline def getSapDiscoverySitePlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapDiscoverySitePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSapDiscoverySiteResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapDiscoverySitePlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapDiscoverySitePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the SAP Instance resource.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     */
    inline def getSapInstance(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSapInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapInstanceArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the SAP Instance resource.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     */
    inline def getSapInstancePlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSapInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapInstancePlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets configuration values for Single Pane Of Glass for SAP monitor for the specified subscription, resource group, and resource name.
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2023-04-01, 2023-10-01-preview, 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSapLandscapeMonitor(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapLandscapeMonitorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSapLandscapeMonitorResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapLandscapeMonitorArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapLandscapeMonitor(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets configuration values for Single Pane Of Glass for SAP monitor for the specified subscription, resource group, and resource name.
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2023-04-01, 2023-10-01-preview, 2023-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native workloads [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSapLandscapeMonitorPlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapLandscapeMonitorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSapLandscapeMonitorResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapLandscapeMonitorPlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapLandscapeMonitorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Virtual Instance for SAP solutions resource
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapVirtualInstance(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSapVirtualInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapVirtualInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Virtual Instance for SAP solutions resource
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapVirtualInstancePlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSapVirtualInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstancePlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapVirtualInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the recommended SAP Availability Zone Pair Details for your region.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapVirtualInstanceInvokeAvailabilityZoneDetails(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeAvailabilityZoneDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSapVirtualInstanceInvokeAvailabilityZoneDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeAvailabilityZoneDetailsArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapVirtualInstanceInvokeAvailabilityZoneDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the recommended SAP Availability Zone Pair Details for your region.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapVirtualInstanceInvokeAvailabilityZoneDetailsPlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeAvailabilityZoneDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSapVirtualInstanceInvokeAvailabilityZoneDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeAvailabilityZoneDetailsPlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapVirtualInstanceInvokeAvailabilityZoneDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the SAP Disk Configuration Layout prod/non-prod SAP System.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapVirtualInstanceInvokeDiskConfigurations(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeDiskConfigurationsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSapVirtualInstanceInvokeDiskConfigurationsResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeDiskConfigurationsArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapVirtualInstanceInvokeDiskConfigurations(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the SAP Disk Configuration Layout prod/non-prod SAP System.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapVirtualInstanceInvokeDiskConfigurationsPlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeDiskConfigurationsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSapVirtualInstanceInvokeDiskConfigurationsResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeDiskConfigurationsPlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapVirtualInstanceInvokeDiskConfigurationsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a list of SAP supported SKUs for ASCS, Application and Database tier.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapVirtualInstanceInvokeSapSupportedSku(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeSapSupportedSkuArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSapVirtualInstanceInvokeSapSupportedSkuResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeSapSupportedSkuArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapVirtualInstanceInvokeSapSupportedSku(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a list of SAP supported SKUs for ASCS, Application and Database tier.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapVirtualInstanceInvokeSapSupportedSkuPlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeSapSupportedSkuPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSapVirtualInstanceInvokeSapSupportedSkuResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeSapSupportedSkuPlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapVirtualInstanceInvokeSapSupportedSkuPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the sizing recommendations.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapVirtualInstanceInvokeSizingRecommendations(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeSizingRecommendationsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetSapVirtualInstanceInvokeSizingRecommendationsResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeSizingRecommendationsArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapVirtualInstanceInvokeSizingRecommendations(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the sizing recommendations.
     * 
     * Uses Azure REST API version 2024-09-01.
     */
    inline def getSapVirtualInstanceInvokeSizingRecommendationsPlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeSizingRecommendationsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetSapVirtualInstanceInvokeSizingRecommendationsResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetSapVirtualInstanceInvokeSizingRecommendationsPlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getSapVirtualInstanceInvokeSizingRecommendationsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Server Instance resource.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     */
    inline def getServerInstance(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetServerInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.workloads.outputs.GetServerInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetServerInstanceArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getServerInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Server Instance resource.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     */
    inline def getServerInstancePlain(args: Endofunction[com.pulumi.azurenative.workloads.inputs.GetServerInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.workloads.outputs.GetServerInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.workloads.inputs.GetServerInstancePlainArgs.builder
      com.pulumi.azurenative.workloads.WorkloadsFunctions.getServerInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
