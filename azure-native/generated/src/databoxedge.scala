package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object databoxedge:
  /**
   * Arc Addon.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   */
  inline def ArcAddon(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.ArcAddonArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.databoxedge.ArcAddonArgs.builder
    com.pulumi.azurenative.databoxedge.ArcAddon(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The bandwidth schedule details.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   * 
   * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BandwidthSchedule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.BandwidthScheduleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.databoxedge.BandwidthScheduleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.databoxedge.BandwidthSchedule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The preview of Virtual Machine Cloud Management from the Azure supports deploying and managing VMs on your Azure Stack Edge device from Azure Portal.
   * For more information, refer to: https://docs.microsoft.com/en-us/azure/databox-online/azure-stack-edge-gpu-virtual-machine-overview
   * By using this feature, you agree to the preview legal terms. See the https://azure.microsoft.com/en-us/support/legal/preview-supplemental-terms/ for additional details.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   */
  inline def CloudEdgeManagementRole(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.CloudEdgeManagementRoleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.databoxedge.CloudEdgeManagementRoleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.databoxedge.CloudEdgeManagementRole(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a container on the  Data Box Edge/Gateway device.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   * 
   * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Container(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.ContainerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.databoxedge.ContainerArgs.builder
    com.pulumi.azurenative.databoxedge.Container(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DataboxedgeFunctions:
    /**
     * Gets a specific addon by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getArcAddon(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetArcAddonArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetArcAddonResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetArcAddonArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getArcAddon(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a specific addon by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getArcAddonPlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetArcAddonPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetArcAddonResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetArcAddonPlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getArcAddonPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the properties of the specified bandwidth schedule.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBandwidthSchedule(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetBandwidthScheduleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetBandwidthScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetBandwidthScheduleArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getBandwidthSchedule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of the specified bandwidth schedule.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBandwidthSchedulePlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetBandwidthSchedulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetBandwidthScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetBandwidthSchedulePlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getBandwidthSchedulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a specific role by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getCloudEdgeManagementRole(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetCloudEdgeManagementRoleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetCloudEdgeManagementRoleResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetCloudEdgeManagementRoleArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getCloudEdgeManagementRole(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a specific role by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getCloudEdgeManagementRolePlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetCloudEdgeManagementRolePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetCloudEdgeManagementRoleResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetCloudEdgeManagementRolePlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getCloudEdgeManagementRolePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Represents a container on the  Data Box Edge/Gateway device.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainer(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetContainerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetContainerResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetContainerArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getContainer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Represents a container on the  Data Box Edge/Gateway device.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerPlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetContainerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetContainerResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetContainerPlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getContainerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the properties of the Data Box Edge/Data Box Gateway device.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevice(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetDeviceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetDeviceArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getDevice(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of the Data Box Edge/Data Box Gateway device.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevicePlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetDevicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetDevicePlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getDevicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets additional information for the specified Azure Stack Edge/Data Box Gateway device.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeviceExtendedInformation(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetDeviceExtendedInformationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetDeviceExtendedInformationResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetDeviceExtendedInformationArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getDeviceExtendedInformation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets additional information for the specified Azure Stack Edge/Data Box Gateway device.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeviceExtendedInformationPlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetDeviceExtendedInformationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetDeviceExtendedInformationResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetDeviceExtendedInformationPlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getDeviceExtendedInformationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific trigger by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getFileEventTrigger(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetFileEventTriggerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetFileEventTriggerResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetFileEventTriggerArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getFileEventTrigger(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific trigger by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getFileEventTriggerPlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetFileEventTriggerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetFileEventTriggerResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetFileEventTriggerPlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getFileEventTriggerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a specific addon by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getIoTAddon(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetIoTAddonArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetIoTAddonResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetIoTAddonArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getIoTAddon(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a specific addon by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getIoTAddonPlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetIoTAddonPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetIoTAddonResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetIoTAddonPlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getIoTAddonPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a specific role by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getIoTRole(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetIoTRoleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetIoTRoleResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetIoTRoleArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getIoTRole(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a specific role by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getIoTRolePlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetIoTRolePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetIoTRoleResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetIoTRolePlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getIoTRolePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a specific role by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getKubernetesRole(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetKubernetesRoleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetKubernetesRoleResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetKubernetesRoleArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getKubernetesRole(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a specific role by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getKubernetesRolePlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetKubernetesRolePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetKubernetesRoleResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetKubernetesRolePlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getKubernetesRolePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a specific role by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getMECRole(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetMECRoleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetMECRoleResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetMECRoleArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getMECRole(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a specific role by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getMECRolePlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetMECRolePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetMECRoleResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetMECRolePlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getMECRolePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The metric setting details for the role
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitoringConfig(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetMonitoringConfigArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetMonitoringConfigResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetMonitoringConfigArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getMonitoringConfig(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The metric setting details for the role
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitoringConfigPlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetMonitoringConfigPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetMonitoringConfigResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetMonitoringConfigPlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getMonitoringConfigPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The order details.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrder(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetOrderArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetOrderResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetOrderArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getOrder(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The order details.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrderPlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetOrderPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetOrderResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetOrderPlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getOrderPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific trigger by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getPeriodicTimerEventTrigger(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetPeriodicTimerEventTriggerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetPeriodicTimerEventTriggerResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetPeriodicTimerEventTriggerArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getPeriodicTimerEventTrigger(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific trigger by name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getPeriodicTimerEventTriggerPlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetPeriodicTimerEventTriggerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetPeriodicTimerEventTriggerResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetPeriodicTimerEventTriggerPlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getPeriodicTimerEventTriggerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Represents a share on the  Data Box Edge/Gateway device.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getShare(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetShareArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetShareResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetShareArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getShare(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Represents a share on the  Data Box Edge/Gateway device.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSharePlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetSharePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetShareResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetSharePlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getSharePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Represents a Storage Account on the  Data Box Edge/Gateway device.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageAccount(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetStorageAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetStorageAccountResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetStorageAccountArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getStorageAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Represents a Storage Account on the  Data Box Edge/Gateway device.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageAccountPlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetStorageAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetStorageAccountResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetStorageAccountPlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getStorageAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the properties of the specified storage account credential.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageAccountCredential(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetStorageAccountCredentialArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetStorageAccountCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetStorageAccountCredentialArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getStorageAccountCredential(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of the specified storage account credential.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageAccountCredentialPlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetStorageAccountCredentialPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetStorageAccountCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetStorageAccountCredentialPlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getStorageAccountCredentialPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the properties of the specified user.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUser(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetUserArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.GetUserResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetUserArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getUser(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of the specified user.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUserPlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.GetUserPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.GetUserResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.GetUserPlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.getUserPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * DC Access code in the case of Self Managed Shipping.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listOrderDCAccessCode(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.ListOrderDCAccessCodeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databoxedge.outputs.ListOrderDCAccessCodeResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.ListOrderDCAccessCodeArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.listOrderDCAccessCode(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * DC Access code in the case of Self Managed Shipping.
     * 
     * Uses Azure REST API version 2023-07-01.
     * 
     * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listOrderDCAccessCodePlain(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.ListOrderDCAccessCodePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databoxedge.outputs.ListOrderDCAccessCodeResult] =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.ListOrderDCAccessCodePlainArgs.builder
      com.pulumi.azurenative.databoxedge.DataboxedgeFunctions.listOrderDCAccessCodePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The Data Box Edge/Gateway device.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   * 
   * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Device(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.DeviceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.databoxedge.DeviceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.databoxedge.Device(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Trigger details.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   */
  inline def FileEventTrigger(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.FileEventTriggerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.databoxedge.FileEventTriggerArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.databoxedge.FileEventTrigger(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * IoT Addon.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   */
  inline def IoTAddon(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.IoTAddonArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.databoxedge.IoTAddonArgs.builder
    com.pulumi.azurenative.databoxedge.IoTAddon(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Compute role.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   */
  inline def IoTRole(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.IoTRoleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.databoxedge.IoTRoleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.databoxedge.IoTRole(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The limited preview of Kubernetes Cluster Management from the Azure supports:
   * 1. Using a simple turn-key option in Azure Portal, deploy a Kubernetes cluster on your Azure Stack Edge device.
   * 2. Configure Kubernetes cluster running on your device with Arc enabled Kubernetes with a click of a button in the Azure Portal.
   *     Azure Arc enables organizations to view, manage, and govern their on-premises Kubernetes clusters using the Azure Portal, command line tools, and APIs.
   * 3. Easily configure Persistent Volumes using SMB and NFS shares for storing container data.
   *     For more information, refer to the document here: https://databoxupdatepackages.blob.core.windows.net/documentation/Microsoft-Azure-Stack-Edge-K8-Cloud-Management-20210323.pdf
   *     Or Demo: https://databoxupdatepackages.blob.core.windows.net/documentation/Microsoft-Azure-Stack-Edge-K8S-Cloud-Management-20210323.mp4
   *     By using this feature, you agree to the preview legal terms. See the https://azure.microsoft.com/en-us/support/legal/preview-supplemental-terms/
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   */
  inline def KubernetesRole(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.KubernetesRoleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.databoxedge.KubernetesRoleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.databoxedge.KubernetesRole(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * MEC role.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   */
  inline def MECRole(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.MECRoleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.databoxedge.MECRoleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.databoxedge.MECRole(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The metric setting details for the role
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   * 
   * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MonitoringConfig(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.MonitoringConfigArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.databoxedge.MonitoringConfigArgs.builder
    com.pulumi.azurenative.databoxedge.MonitoringConfig(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The order details.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   * 
   * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Order(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.OrderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.databoxedge.OrderArgs.builder
    com.pulumi.azurenative.databoxedge.Order(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Trigger details.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   */
  inline def PeriodicTimerEventTrigger(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.PeriodicTimerEventTriggerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.databoxedge.PeriodicTimerEventTriggerArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.databoxedge.PeriodicTimerEventTrigger(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a share on the  Data Box Edge/Gateway device.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   * 
   * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Share(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.ShareArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.databoxedge.ShareArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.databoxedge.Share(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Storage Account on the  Data Box Edge/Gateway device.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   * 
   * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StorageAccount(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.StorageAccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.databoxedge.StorageAccountArgs.builder
    com.pulumi.azurenative.databoxedge.StorageAccount(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The storage account credential.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   * 
   * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StorageAccountCredential(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.StorageAccountCredentialArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.databoxedge.StorageAccountCredentialArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.databoxedge.StorageAccountCredential(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a user who has access to one or more shares on the Data Box Edge/Gateway device.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2022-03-01.
   * 
   * Other available API versions: 2022-03-01, 2022-04-01-preview, 2022-12-01-preview, 2023-01-01-preview, 2023-12-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databoxedge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def User(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databoxedge.UserArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.databoxedge.UserArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.databoxedge.User(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
