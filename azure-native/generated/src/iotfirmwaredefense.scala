package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object iotfirmwaredefense:
  /**
   * Firmware definition
   * 
   * Uses Azure REST API version 2024-01-10. In version 2.x of the Azure Native provider, it used API version 2023-02-08-preview.
   * 
   * Other available API versions: 2023-02-08-preview, 2025-04-01-preview, 2025-08-02, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotfirmwaredefense [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Firmware(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotfirmwaredefense.FirmwareArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.iotfirmwaredefense.FirmwareArgs.builder
    com.pulumi.azurenative.iotfirmwaredefense.Firmware(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object IotfirmwaredefenseFunctions:
    /**
     * Get firmware.
     * 
     * Uses Azure REST API version 2024-01-10.
     * 
     * Other available API versions: 2023-02-08-preview, 2025-04-01-preview, 2025-08-02, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotfirmwaredefense [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirmware(args: Endofunction[com.pulumi.azurenative.iotfirmwaredefense.inputs.GetFirmwareArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotfirmwaredefense.outputs.GetFirmwareResult] =
      val argsBuilder = com.pulumi.azurenative.iotfirmwaredefense.inputs.GetFirmwareArgs.builder
      com.pulumi.azurenative.iotfirmwaredefense.IotfirmwaredefenseFunctions.getFirmware(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get firmware.
     * 
     * Uses Azure REST API version 2024-01-10.
     * 
     * Other available API versions: 2023-02-08-preview, 2025-04-01-preview, 2025-08-02, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotfirmwaredefense [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirmwarePlain(args: Endofunction[com.pulumi.azurenative.iotfirmwaredefense.inputs.GetFirmwarePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotfirmwaredefense.outputs.GetFirmwareResult] =
      val argsBuilder = com.pulumi.azurenative.iotfirmwaredefense.inputs.GetFirmwarePlainArgs.builder
      com.pulumi.azurenative.iotfirmwaredefense.IotfirmwaredefenseFunctions.getFirmwarePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get firmware analysis workspace.
     * 
     * Uses Azure REST API version 2024-01-10.
     * 
     * Other available API versions: 2023-02-08-preview, 2025-04-01-preview, 2025-08-02, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotfirmwaredefense [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspace(args: Endofunction[com.pulumi.azurenative.iotfirmwaredefense.inputs.GetWorkspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotfirmwaredefense.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.iotfirmwaredefense.inputs.GetWorkspaceArgs.builder
      com.pulumi.azurenative.iotfirmwaredefense.IotfirmwaredefenseFunctions.getWorkspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get firmware analysis workspace.
     * 
     * Uses Azure REST API version 2024-01-10.
     * 
     * Other available API versions: 2023-02-08-preview, 2025-04-01-preview, 2025-08-02, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotfirmwaredefense [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspacePlain(args: Endofunction[com.pulumi.azurenative.iotfirmwaredefense.inputs.GetWorkspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotfirmwaredefense.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.iotfirmwaredefense.inputs.GetWorkspacePlainArgs.builder
      com.pulumi.azurenative.iotfirmwaredefense.IotfirmwaredefenseFunctions.getWorkspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Firmware analysis workspace.
   * 
   * Uses Azure REST API version 2024-01-10. In version 2.x of the Azure Native provider, it used API version 2023-02-08-preview.
   * 
   * Other available API versions: 2023-02-08-preview, 2025-04-01-preview, 2025-08-02, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotfirmwaredefense [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Workspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotfirmwaredefense.WorkspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotfirmwaredefense.WorkspaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotfirmwaredefense.Workspace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
