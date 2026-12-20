package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object scvmm:
  /**
   * The AvailabilitySets resource definition.
   * 
   * Uses Azure REST API version 2023-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-21-preview.
   * 
   * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AvailabilitySet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scvmm.AvailabilitySetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.scvmm.AvailabilitySetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.scvmm.AvailabilitySet(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Clouds resource definition.
   * 
   * Uses Azure REST API version 2023-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-21-preview.
   * 
   * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Cloud(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scvmm.CloudArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.scvmm.CloudArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.scvmm.Cloud(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the GuestAgent.
   * 
   * Uses Azure REST API version 2023-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-21-preview.
   * 
   * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GuestAgent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scvmm.GuestAgentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.scvmm.GuestAgentArgs.builder
    com.pulumi.azurenative.scvmm.GuestAgent(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the HybridIdentityMetadata.
   * 
   * Uses Azure REST API version 2023-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-21-preview.
   * 
   * Other available API versions: 2022-05-21-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HybridIdentityMetadata(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scvmm.HybridIdentityMetadataArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.scvmm.HybridIdentityMetadataArgs.builder
    com.pulumi.azurenative.scvmm.HybridIdentityMetadata(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the inventory item.
   * 
   * Uses Azure REST API version 2023-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-21-preview.
   * 
   * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def InventoryItem(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scvmm.InventoryItemArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.scvmm.InventoryItemArgs.builder
    com.pulumi.azurenative.scvmm.InventoryItem(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a Machine Extension.
   * 
   * Uses Azure REST API version 2023-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-21-preview.
   * 
   * Other available API versions: 2022-05-21-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MachineExtension(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scvmm.MachineExtensionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.scvmm.MachineExtensionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.scvmm.MachineExtension(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ScvmmFunctions:
    /**
     * Implements AvailabilitySet GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAvailabilitySet(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetAvailabilitySetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scvmm.outputs.GetAvailabilitySetResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetAvailabilitySetArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getAvailabilitySet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements AvailabilitySet GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAvailabilitySetPlain(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetAvailabilitySetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scvmm.outputs.GetAvailabilitySetResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetAvailabilitySetPlainArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getAvailabilitySetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements Cloud GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCloud(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetCloudArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scvmm.outputs.GetCloudResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetCloudArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getCloud(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements Cloud GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCloudPlain(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetCloudPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scvmm.outputs.GetCloudResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetCloudPlainArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getCloudPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements GuestAgent GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestAgent(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetGuestAgentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scvmm.outputs.GetGuestAgentResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetGuestAgentArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getGuestAgent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements GuestAgent GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestAgentPlain(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetGuestAgentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scvmm.outputs.GetGuestAgentResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetGuestAgentPlainArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getGuestAgentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements HybridIdentityMetadata GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHybridIdentityMetadata(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetHybridIdentityMetadataArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scvmm.outputs.GetHybridIdentityMetadataResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetHybridIdentityMetadataArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getHybridIdentityMetadata(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements HybridIdentityMetadata GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHybridIdentityMetadataPlain(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetHybridIdentityMetadataPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scvmm.outputs.GetHybridIdentityMetadataResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetHybridIdentityMetadataPlainArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getHybridIdentityMetadataPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Shows an inventory item.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInventoryItem(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetInventoryItemArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scvmm.outputs.GetInventoryItemResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetInventoryItemArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getInventoryItem(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Shows an inventory item.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInventoryItemPlain(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetInventoryItemPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scvmm.outputs.GetInventoryItemResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetInventoryItemPlainArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getInventoryItemPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation to get the extension.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMachineExtension(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetMachineExtensionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scvmm.outputs.GetMachineExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetMachineExtensionArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getMachineExtension(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation to get the extension.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMachineExtensionPlain(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetMachineExtensionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scvmm.outputs.GetMachineExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetMachineExtensionPlainArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getMachineExtensionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements GuestAgent GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     */
    inline def getVMInstanceGuestAgent(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetVMInstanceGuestAgentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scvmm.outputs.GetVMInstanceGuestAgentResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetVMInstanceGuestAgentArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getVMInstanceGuestAgent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements GuestAgent GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     */
    inline def getVMInstanceGuestAgentPlain(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetVMInstanceGuestAgentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scvmm.outputs.GetVMInstanceGuestAgentResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetVMInstanceGuestAgentPlainArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getVMInstanceGuestAgentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements VirtualMachine GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachine(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetVirtualMachineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scvmm.outputs.GetVirtualMachineResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetVirtualMachineArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getVirtualMachine(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements VirtualMachine GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachinePlain(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetVirtualMachinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scvmm.outputs.GetVirtualMachineResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetVirtualMachinePlainArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getVirtualMachinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves information about a virtual machine instance.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachineInstance(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetVirtualMachineInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scvmm.outputs.GetVirtualMachineInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetVirtualMachineInstanceArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getVirtualMachineInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves information about a virtual machine instance.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachineInstancePlain(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetVirtualMachineInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scvmm.outputs.GetVirtualMachineInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetVirtualMachineInstancePlainArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getVirtualMachineInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements VirtualMachineTemplate GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachineTemplate(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetVirtualMachineTemplateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scvmm.outputs.GetVirtualMachineTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetVirtualMachineTemplateArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getVirtualMachineTemplate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements VirtualMachineTemplate GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachineTemplatePlain(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetVirtualMachineTemplatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scvmm.outputs.GetVirtualMachineTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetVirtualMachineTemplatePlainArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getVirtualMachineTemplatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements VirtualNetwork GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualNetwork(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetVirtualNetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scvmm.outputs.GetVirtualNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetVirtualNetworkArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getVirtualNetwork(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements VirtualNetwork GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualNetworkPlain(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetVirtualNetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scvmm.outputs.GetVirtualNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetVirtualNetworkPlainArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getVirtualNetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements VMMServer GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVmmServer(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetVmmServerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scvmm.outputs.GetVmmServerResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetVmmServerArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getVmmServer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements VMMServer GET method.
     * 
     * Uses Azure REST API version 2023-04-01-preview.
     * 
     * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVmmServerPlain(args: Endofunction[com.pulumi.azurenative.scvmm.inputs.GetVmmServerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scvmm.outputs.GetVmmServerResult] =
      val argsBuilder = com.pulumi.azurenative.scvmm.inputs.GetVmmServerPlainArgs.builder
      com.pulumi.azurenative.scvmm.ScvmmFunctions.getVmmServerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Defines the GuestAgent.
   * 
   * Uses Azure REST API version 2023-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01-preview.
   */
  inline def VMInstanceGuestAgent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scvmm.VMInstanceGuestAgentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.scvmm.VMInstanceGuestAgentArgs.builder
    com.pulumi.azurenative.scvmm.VMInstanceGuestAgent(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The VirtualMachines resource definition.
   * 
   * Uses Azure REST API version 2023-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-21-preview.
   * 
   * Other available API versions: 2022-05-21-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualMachine(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scvmm.VirtualMachineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.scvmm.VirtualMachineArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.scvmm.VirtualMachine(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the virtualMachineInstance.
   * 
   * Uses Azure REST API version 2023-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01-preview.
   * 
   * Other available API versions: 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualMachineInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scvmm.VirtualMachineInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.scvmm.VirtualMachineInstanceArgs.builder
    com.pulumi.azurenative.scvmm.VirtualMachineInstance(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The VirtualMachineTemplates resource definition.
   * 
   * Uses Azure REST API version 2023-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-21-preview.
   * 
   * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualMachineTemplate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scvmm.VirtualMachineTemplateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.scvmm.VirtualMachineTemplateArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.scvmm.VirtualMachineTemplate(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The VirtualNetworks resource definition.
   * 
   * Uses Azure REST API version 2023-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-21-preview.
   * 
   * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualNetwork(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scvmm.VirtualNetworkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.scvmm.VirtualNetworkArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.scvmm.VirtualNetwork(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The VmmServers resource definition.
   * 
   * Uses Azure REST API version 2023-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-21-preview.
   * 
   * Other available API versions: 2022-05-21-preview, 2023-10-07, 2024-06-01, 2025-03-13. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native scvmm [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VmmServer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scvmm.VmmServerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.scvmm.VmmServerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.scvmm.VmmServer(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
