package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object azurestackhci:
  /**
   * ArcSetting details.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01.
   * 
   * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ArcSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.ArcSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.ArcSettingArgs.builder
    com.pulumi.azurenative.azurestackhci.ArcSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object AzurestackhciFunctions:
    /**
     * Get ArcSetting resource details of HCI Cluster.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getArcSetting(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetArcSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetArcSettingResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetArcSettingArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getArcSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get ArcSetting resource details of HCI Cluster.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getArcSettingPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetArcSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetArcSettingResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetArcSettingPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getArcSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get HCI cluster.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCluster(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetClusterArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get HCI cluster.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetClusterPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ClusterJob
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2026-02-15-preview, 2026-04-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterJob(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetClusterJobArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetClusterJobResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetClusterJobArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getClusterJob(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ClusterJob
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2026-02-15-preview, 2026-04-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterJobPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetClusterJobPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetClusterJobResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetClusterJobPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getClusterJobPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DeploymentSetting
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentSetting(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetDeploymentSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetDeploymentSettingResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetDeploymentSettingArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getDeploymentSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DeploymentSetting
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentSettingPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetDeploymentSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetDeploymentSettingResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetDeploymentSettingPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getDeploymentSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DevicePool
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2026-04-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevicePool(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetDevicePoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetDevicePoolResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetDevicePoolArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getDevicePool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DevicePool
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2026-04-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevicePoolPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetDevicePoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetDevicePoolResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetDevicePoolPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getDevicePoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an edge machine.
     * 
     * Uses Azure REST API version 2025-12-01-preview.
     * 
     * Other available API versions: 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEdgeMachine(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetEdgeMachineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetEdgeMachineResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetEdgeMachineArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getEdgeMachine(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an edge machine.
     * 
     * Uses Azure REST API version 2025-12-01-preview.
     * 
     * Other available API versions: 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEdgeMachinePlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetEdgeMachinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetEdgeMachineResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetEdgeMachinePlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getEdgeMachinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EdgeMachineJob
     * 
     * Uses Azure REST API version 2025-12-01-preview.
     * 
     * Other available API versions: 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEdgeMachineJob(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetEdgeMachineJobArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetEdgeMachineJobResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetEdgeMachineJobArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getEdgeMachineJob(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EdgeMachineJob
     * 
     * Uses Azure REST API version 2025-12-01-preview.
     * 
     * Other available API versions: 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEdgeMachineJobPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetEdgeMachineJobPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetEdgeMachineJobResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetEdgeMachineJobPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getEdgeMachineJobPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get particular Arc Extension of HCI Cluster.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExtension(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetExtensionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetExtensionArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getExtension(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get particular Arc Extension of HCI Cluster.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExtensionPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetExtensionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetExtensionPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getExtensionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a gallery image
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGalleryImage(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetGalleryImageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetGalleryImageResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetGalleryImageArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getGalleryImage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a gallery image
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGalleryImagePlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetGalleryImagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetGalleryImageResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetGalleryImagePlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getGalleryImagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements GuestAgent GET method.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestAgent(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetGuestAgentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetGuestAgentResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetGuestAgentArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getGuestAgent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements GuestAgent GET method.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestAgentPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetGuestAgentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetGuestAgentResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetGuestAgentPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getGuestAgentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EdgeDevice
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getHciEdgeDevice(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetHciEdgeDeviceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetHciEdgeDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetHciEdgeDeviceArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getHciEdgeDevice(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EdgeDevice
     * 
     * Uses Azure REST API version 2024-04-01.
     */
    inline def getHciEdgeDevicePlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetHciEdgeDevicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetHciEdgeDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetHciEdgeDevicePlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getHciEdgeDevicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EdgeDeviceJob
     * 
     * Uses Azure REST API version 2024-12-01-preview.
     */
    inline def getHciEdgeDeviceJob(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetHciEdgeDeviceJobArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetHciEdgeDeviceJobResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetHciEdgeDeviceJobArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getHciEdgeDeviceJob(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EdgeDeviceJob
     * 
     * Uses Azure REST API version 2024-12-01-preview.
     */
    inline def getHciEdgeDeviceJobPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetHciEdgeDeviceJobPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetHciEdgeDeviceJobResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetHciEdgeDeviceJobPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getHciEdgeDeviceJobPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements HybridIdentityMetadata GET method.
     * 
     * Uses Azure REST API version 2022-12-15-preview.
     */
    inline def getHybridIdentityMetadatum(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetHybridIdentityMetadatumArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetHybridIdentityMetadatumResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetHybridIdentityMetadatumArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getHybridIdentityMetadatum(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements HybridIdentityMetadata GET method.
     * 
     * Uses Azure REST API version 2022-12-15-preview.
     */
    inline def getHybridIdentityMetadatumPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetHybridIdentityMetadatumPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetHybridIdentityMetadatumResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetHybridIdentityMetadatumPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getHybridIdentityMetadatumPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation to get an inbound rule.
     * 
     * Uses Azure REST API version 2026-04-01-preview.
     */
    inline def getInboundRule(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetInboundRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetInboundRuleResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetInboundRuleArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getInboundRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation to get an inbound rule.
     * 
     * Uses Azure REST API version 2026-04-01-preview.
     */
    inline def getInboundRulePlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetInboundRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetInboundRuleResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetInboundRulePlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getInboundRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation to get a loadBalancer.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLoadBalancer(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetLoadBalancerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetLoadBalancerResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetLoadBalancerArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getLoadBalancer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation to get a loadBalancer.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLoadBalancerPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetLoadBalancerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetLoadBalancerResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetLoadBalancerPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getLoadBalancerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation to get a logical network.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLogicalNetwork(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetLogicalNetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetLogicalNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetLogicalNetworkArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getLogicalNetwork(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation to get a logical network.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLogicalNetworkPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetLogicalNetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetLogicalNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetLogicalNetworkPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getLogicalNetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation to get the extension.
     * 
     * Uses Azure REST API version 2022-12-15-preview.
     */
    inline def getMachineExtension(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetMachineExtensionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetMachineExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetMachineExtensionArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getMachineExtension(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation to get the extension.
     * 
     * Uses Azure REST API version 2022-12-15-preview.
     */
    inline def getMachineExtensionPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetMachineExtensionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetMachineExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetMachineExtensionPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getMachineExtensionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a marketplace gallery image
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMarketplaceGalleryImage(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetMarketplaceGalleryImageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetMarketplaceGalleryImageResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetMarketplaceGalleryImageArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getMarketplaceGalleryImage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a marketplace gallery image
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMarketplaceGalleryImagePlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetMarketplaceGalleryImagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetMarketplaceGalleryImageResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetMarketplaceGalleryImagePlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getMarketplaceGalleryImagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation to get a natGateway.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNatGateway(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetNatGatewayArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetNatGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetNatGatewayArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getNatGateway(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation to get a natGateway.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNatGatewayPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetNatGatewayPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetNatGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetNatGatewayPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getNatGatewayPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a network interface
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkInterface(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetNetworkInterfaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetNetworkInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetNetworkInterfaceArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getNetworkInterface(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a network interface
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkInterfacePlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetNetworkInterfacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetNetworkInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetNetworkInterfacePlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getNetworkInterfacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified network security group.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkSecurityGroup(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetNetworkSecurityGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetNetworkSecurityGroupResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetNetworkSecurityGroupArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getNetworkSecurityGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified network security group.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkSecurityGroupPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetNetworkSecurityGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetNetworkSecurityGroupResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetNetworkSecurityGroupPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getNetworkSecurityGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation to get a virtual network.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPublicIPAddress(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetPublicIPAddressArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetPublicIPAddressResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetPublicIPAddressArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getPublicIPAddress(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation to get a virtual network.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPublicIPAddressPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetPublicIPAddressPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetPublicIPAddressResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetPublicIPAddressPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getPublicIPAddressPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified security rule.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecurityRule(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetSecurityRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetSecurityRuleResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetSecurityRuleArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getSecurityRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified security rule.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecurityRulePlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetSecurityRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetSecurityRuleResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetSecurityRulePlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getSecurityRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SecuritySetting
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecuritySetting(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetSecuritySettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetSecuritySettingResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetSecuritySettingArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getSecuritySetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SecuritySetting
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecuritySettingPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetSecuritySettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetSecuritySettingResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetSecuritySettingPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getSecuritySettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a snapshot
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSnapshot(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetSnapshotArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetSnapshotResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetSnapshotArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getSnapshot(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a snapshot
     * 
     * Uses Azure REST API version 2026-02-01-preview.
     * 
     * Other available API versions: 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSnapshotPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetSnapshotPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetSnapshotResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetSnapshotPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getSnapshotPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a storage container
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageContainer(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetStorageContainerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetStorageContainerResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetStorageContainerArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getStorageContainer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a storage container
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageContainerPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetStorageContainerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetStorageContainerResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetStorageContainerPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getStorageContainerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get specified Update
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUpdate(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetUpdateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetUpdateResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetUpdateArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getUpdate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get specified Update
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUpdatePlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetUpdatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetUpdateResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetUpdatePlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getUpdatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Update run for a specified update
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUpdateRun(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetUpdateRunArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetUpdateRunResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetUpdateRunArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getUpdateRun(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Update run for a specified update
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUpdateRunPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetUpdateRunPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetUpdateRunResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetUpdateRunPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getUpdateRunPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get all Update summaries under the HCI cluster
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUpdateSummary(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetUpdateSummaryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetUpdateSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetUpdateSummaryArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getUpdateSummary(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get all Update summaries under the HCI cluster
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUpdateSummaryPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetUpdateSummaryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetUpdateSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetUpdateSummaryPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getUpdateSummaryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a virtual hard disk
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualHardDisk(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetVirtualHardDiskArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetVirtualHardDiskResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetVirtualHardDiskArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getVirtualHardDisk(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a virtual hard disk
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualHardDiskPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetVirtualHardDiskPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetVirtualHardDiskResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetVirtualHardDiskPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getVirtualHardDiskPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a virtual machine
     * 
     * Uses Azure REST API version 2022-12-15-preview.
     */
    inline def getVirtualMachine(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetVirtualMachineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetVirtualMachineResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetVirtualMachineArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getVirtualMachine(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a virtual machine
     * 
     * Uses Azure REST API version 2022-12-15-preview.
     */
    inline def getVirtualMachinePlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetVirtualMachinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetVirtualMachineResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetVirtualMachinePlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getVirtualMachinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a virtual machine instance
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachineInstance(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetVirtualMachineInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetVirtualMachineInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetVirtualMachineInstanceArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getVirtualMachineInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a virtual machine instance
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     * 
     * Other available API versions: 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachineInstancePlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetVirtualMachineInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetVirtualMachineInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetVirtualMachineInstancePlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getVirtualMachineInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The virtual network resource definition.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2022-12-15-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualNetwork(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetVirtualNetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetVirtualNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetVirtualNetworkArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getVirtualNetwork(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The virtual network resource definition.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2022-12-15-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualNetworkPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetVirtualNetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetVirtualNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetVirtualNetworkPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getVirtualNetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation to get a virtual network subnet.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualNetworkSubnet(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetVirtualNetworkSubnetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurestackhci.outputs.GetVirtualNetworkSubnetResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetVirtualNetworkSubnetArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getVirtualNetworkSubnet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation to get a virtual network subnet.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualNetworkSubnetPlain(args: Endofunction[com.pulumi.azurenative.azurestackhci.inputs.GetVirtualNetworkSubnetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurestackhci.outputs.GetVirtualNetworkSubnetResult] =
      val argsBuilder = com.pulumi.azurenative.azurestackhci.inputs.GetVirtualNetworkSubnetPlainArgs.builder
      com.pulumi.azurenative.azurestackhci.AzurestackhciFunctions.getVirtualNetworkSubnetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Cluster details.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01.
   * 
   * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Cluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.ClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.ClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.Cluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cluster Jobs resource
   * 
   * Uses Azure REST API version 2026-03-01-preview.
   * 
   * Other available API versions: 2026-02-15-preview, 2026-04-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ClusterJob(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.ClusterJobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.ClusterJobArgs.builder
    com.pulumi.azurenative.azurestackhci.ClusterJob(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Edge device resource
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-08-01-preview.
   * 
   * Other available API versions: 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DeploymentSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.DeploymentSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.DeploymentSettingArgs.builder
    com.pulumi.azurenative.azurestackhci.DeploymentSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * DevicePool details.
   * 
   * Uses Azure REST API version 2026-03-01-preview.
   * 
   * Other available API versions: 2026-04-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DevicePool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.DevicePoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.DevicePoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.DevicePool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * EdgeMachine details.
   * 
   * Uses Azure REST API version 2025-12-01-preview.
   * 
   * Other available API versions: 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EdgeMachine(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.EdgeMachineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.EdgeMachineArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.EdgeMachine(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cluster Jobs resource
   * 
   * Uses Azure REST API version 2025-12-01-preview.
   * 
   * Other available API versions: 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EdgeMachineJob(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.EdgeMachineJobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.EdgeMachineJobArgs.builder
    com.pulumi.azurenative.azurestackhci.EdgeMachineJob(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Details of a particular extension in HCI Cluster.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01.
   * 
   * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Extension(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.ExtensionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.ExtensionArgs.builder
    com.pulumi.azurenative.azurestackhci.Extension(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The gallery images resource definition.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-12-15-preview.
   * 
   * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GalleryImage(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.GalleryImageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.GalleryImageArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.GalleryImage(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the GuestAgent.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-12-15-preview.
   * 
   * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GuestAgent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.GuestAgentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.GuestAgentArgs.builder
    com.pulumi.azurenative.azurestackhci.GuestAgent(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Arc-enabled edge device with HCI OS.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-08-01-preview.
   */
  inline def HciEdgeDevice(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.HciEdgeDeviceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.HciEdgeDeviceArgs.builder
    com.pulumi.azurenative.azurestackhci.HciEdgeDevice(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Edge device job for Azure Stack HCI solution.
   * 
   * Uses Azure REST API version 2024-12-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-09-01-preview.
   */
  inline def HciEdgeDeviceJob(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.HciEdgeDeviceJobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.HciEdgeDeviceJobArgs.builder
    com.pulumi.azurenative.azurestackhci.HciEdgeDeviceJob(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the HybridIdentityMetadata.
   * 
   * Uses Azure REST API version 2022-12-15-preview. In version 2.x of the Azure Native provider, it used API version 2022-12-15-preview.
   */
  inline def HybridIdentityMetadatum(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.HybridIdentityMetadatumArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.HybridIdentityMetadatumArgs.builder
    com.pulumi.azurenative.azurestackhci.HybridIdentityMetadatum(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The inbound rule resource definition.
   * 
   * Uses Azure REST API version 2026-04-01-preview.
   */
  inline def InboundRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.InboundRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.InboundRuleArgs.builder
    com.pulumi.azurenative.azurestackhci.InboundRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The LoadBalancer resource definition.
   * 
   * Uses Azure REST API version 2025-09-01-preview.
   * 
   * Other available API versions: 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def LoadBalancer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.LoadBalancerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.LoadBalancerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.LoadBalancer(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The logical network resource definition.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-09-01-preview.
   * 
   * Other available API versions: 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def LogicalNetwork(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.LogicalNetworkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.LogicalNetworkArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.LogicalNetwork(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a Machine Extension.
   * 
   * Uses Azure REST API version 2022-12-15-preview. In version 2.x of the Azure Native provider, it used API version 2022-12-15-preview.
   */
  inline def MachineExtension(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.MachineExtensionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.MachineExtensionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.MachineExtension(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The marketplace gallery image resource definition.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-12-15-preview.
   * 
   * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MarketplaceGalleryImage(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.MarketplaceGalleryImageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.MarketplaceGalleryImageArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.MarketplaceGalleryImage(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The NatGateway resource definition.
   * 
   * Uses Azure REST API version 2025-09-01-preview.
   * 
   * Other available API versions: 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NatGateway(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.NatGatewayArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.NatGatewayArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.NatGateway(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The network interface resource definition.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-12-15-preview.
   * 
   * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkInterface(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.NetworkInterfaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.NetworkInterfaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.NetworkInterface(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * NetworkSecurityGroup resource.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-02-01-preview.
   * 
   * Other available API versions: 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkSecurityGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.NetworkSecurityGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.NetworkSecurityGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.NetworkSecurityGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The publicIP resource definition.
   * 
   * Uses Azure REST API version 2025-09-01-preview.
   * 
   * Other available API versions: 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PublicIPAddress(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.PublicIPAddressArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.PublicIPAddressArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.PublicIPAddress(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Security Rule resource.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-02-01-preview.
   * 
   * Other available API versions: 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SecurityRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.SecurityRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.SecurityRuleArgs.builder
    com.pulumi.azurenative.azurestackhci.SecurityRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Security settings proxy resource
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-11-01-preview.
   * 
   * Other available API versions: 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SecuritySetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.SecuritySettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.SecuritySettingArgs.builder
    com.pulumi.azurenative.azurestackhci.SecuritySetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The snapshot resource definition.
   * 
   * Uses Azure REST API version 2026-02-01-preview.
   * 
   * Other available API versions: 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Snapshot(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.SnapshotArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.SnapshotArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.Snapshot(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The storage container resource definition.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-12-15-preview.
   * 
   * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StorageContainer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.StorageContainerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.StorageContainerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.StorageContainer(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Update details
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01.
   * 
   * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Update(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.UpdateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.UpdateArgs.builder
    com.pulumi.azurenative.azurestackhci.Update(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Details of an Update run
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01.
   * 
   * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def UpdateRun(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.UpdateRunArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.UpdateRunArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.azurestackhci.UpdateRun(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Get the update summaries for the cluster
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01.
   * 
   * Other available API versions: 2022-12-15-preview, 2023-02-01, 2023-03-01, 2023-06-01, 2023-08-01, 2023-08-01-preview, 2023-11-01-preview, 2024-01-01, 2024-02-15-preview, 2024-09-01-preview, 2024-12-01-preview, 2025-02-01-preview, 2025-09-15-preview, 2025-10-01, 2025-11-01-preview, 2025-12-01-preview, 2026-02-01, 2026-02-15-preview, 2026-03-01-preview, 2026-04-01-preview, 2026-04-30, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def UpdateSummary(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.UpdateSummaryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.UpdateSummaryArgs.builder
    com.pulumi.azurenative.azurestackhci.UpdateSummary(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The virtual hard disk resource definition.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-12-15-preview.
   * 
   * Other available API versions: 2022-12-15-preview, 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualHardDisk(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.VirtualHardDiskArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.VirtualHardDiskArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.VirtualHardDisk(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The virtual machine resource definition.
   * 
   * Uses Azure REST API version 2022-12-15-preview. In version 2.x of the Azure Native provider, it used API version 2022-12-15-preview.
   */
  inline def VirtualMachine(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.VirtualMachineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.VirtualMachineArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.VirtualMachine(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The virtual machine instance resource definition.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-07-01-preview.
   * 
   * Other available API versions: 2023-07-01-preview, 2023-09-01-preview, 2024-01-01, 2024-02-01-preview, 2024-05-01-preview, 2024-07-15-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-04-01-preview, 2025-06-01-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualMachineInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.VirtualMachineInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.VirtualMachineInstanceArgs.builder
    com.pulumi.azurenative.azurestackhci.VirtualMachineInstance(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The virtual network resource definition.
   * 
   * Uses Azure REST API version 2023-07-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-12-15-preview.
   * 
   * Other available API versions: 2022-12-15-preview, 2025-09-01-preview, 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualNetwork(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.VirtualNetworkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurestackhci.VirtualNetworkArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurestackhci.VirtualNetwork(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The virtual network resource definition.
   * 
   * Uses Azure REST API version 2025-09-01-preview.
   * 
   * Other available API versions: 2026-02-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurestackhci [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualNetworkSubnet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurestackhci.VirtualNetworkSubnetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurestackhci.VirtualNetworkSubnetArgs.builder
    com.pulumi.azurenative.azurestackhci.VirtualNetworkSubnet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
