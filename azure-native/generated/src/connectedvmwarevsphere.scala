package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object connectedvmwarevsphere:
  /**
   * Define the cluster.
   * 
   * Uses Azure REST API version 2023-12-01. In version 2.x of the Azure Native provider, it used API version 2022-07-15-preview.
   * 
   * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Cluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.ClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.ClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedvmwarevsphere.Cluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ConnectedvmwarevsphereFunctions:
    /**
     * Implements cluster GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCluster(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetClusterArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements cluster GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterPlain(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetClusterPlainArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements datastore GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatastore(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetDatastoreArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetDatastoreResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetDatastoreArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getDatastore(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements datastore GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatastorePlain(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetDatastorePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetDatastoreResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetDatastorePlainArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getDatastorePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements GuestAgent GET method.
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2022-07-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestAgent(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetGuestAgentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetGuestAgentResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetGuestAgentArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getGuestAgent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements GuestAgent GET method.
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2022-07-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestAgentPlain(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetGuestAgentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetGuestAgentResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetGuestAgentPlainArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getGuestAgentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements host GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHost(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetHostArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetHostResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetHostArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getHost(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements host GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHostPlain(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetHostPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetHostResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetHostPlainArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getHostPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements HybridIdentityMetadata GET method.
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2022-07-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHybridIdentityMetadatum(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetHybridIdentityMetadatumArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetHybridIdentityMetadatumResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetHybridIdentityMetadatumArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getHybridIdentityMetadatum(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements HybridIdentityMetadata GET method.
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2022-07-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHybridIdentityMetadatumPlain(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetHybridIdentityMetadatumPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetHybridIdentityMetadatumResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetHybridIdentityMetadatumPlainArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getHybridIdentityMetadatumPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements InventoryItem GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInventoryItem(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetInventoryItemArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetInventoryItemResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetInventoryItemArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getInventoryItem(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements InventoryItem GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInventoryItemPlain(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetInventoryItemPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetInventoryItemResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetInventoryItemPlainArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getInventoryItemPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation to get the extension.
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2022-07-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMachineExtension(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetMachineExtensionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetMachineExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetMachineExtensionArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getMachineExtension(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation to get the extension.
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2022-07-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMachineExtensionPlain(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetMachineExtensionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetMachineExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetMachineExtensionPlainArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getMachineExtensionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements resourcePool GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getResourcePool(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetResourcePoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetResourcePoolResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetResourcePoolArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getResourcePool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements resourcePool GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getResourcePoolPlain(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetResourcePoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetResourcePoolResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetResourcePoolPlainArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getResourcePoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements vCenter GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVCenter(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVCenterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetVCenterResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVCenterArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getVCenter(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements vCenter GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVCenterPlain(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVCenterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetVCenterResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVCenterPlainArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getVCenterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements GuestAgent GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVMInstanceGuestAgent(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVMInstanceGuestAgentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetVMInstanceGuestAgentResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVMInstanceGuestAgentArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getVMInstanceGuestAgent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements GuestAgent GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVMInstanceGuestAgentPlain(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVMInstanceGuestAgentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetVMInstanceGuestAgentResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVMInstanceGuestAgentPlainArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getVMInstanceGuestAgentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements virtual machine GET method.
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2022-07-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachine(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualMachineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetVirtualMachineResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualMachineArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getVirtualMachine(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements virtual machine GET method.
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2022-07-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachinePlain(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualMachinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetVirtualMachineResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualMachinePlainArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getVirtualMachinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves information about a virtual machine instance.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachineInstance(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualMachineInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetVirtualMachineInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualMachineInstanceArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getVirtualMachineInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves information about a virtual machine instance.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachineInstancePlain(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualMachineInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetVirtualMachineInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualMachineInstancePlainArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getVirtualMachineInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements virtual machine template GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachineTemplate(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualMachineTemplateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetVirtualMachineTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualMachineTemplateArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getVirtualMachineTemplate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements virtual machine template GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachineTemplatePlain(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualMachineTemplatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetVirtualMachineTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualMachineTemplatePlainArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getVirtualMachineTemplatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Implements virtual network GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualNetwork(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualNetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetVirtualNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualNetworkArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getVirtualNetwork(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Implements virtual network GET method.
     * 
     * Uses Azure REST API version 2023-12-01.
     * 
     * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualNetworkPlain(args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualNetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedvmwarevsphere.outputs.GetVirtualNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.inputs.GetVirtualNetworkPlainArgs.builder
      com.pulumi.azurenative.connectedvmwarevsphere.ConnectedvmwarevsphereFunctions.getVirtualNetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Define the datastore.
   * 
   * Uses Azure REST API version 2023-12-01. In version 2.x of the Azure Native provider, it used API version 2022-07-15-preview.
   * 
   * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Datastore(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.DatastoreArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.DatastoreArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedvmwarevsphere.Datastore(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the GuestAgent.
   * 
   * Uses Azure REST API version 2023-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-07-15-preview.
   * 
   * Other available API versions: 2022-07-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GuestAgent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.GuestAgentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.GuestAgentArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.connectedvmwarevsphere.GuestAgent(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the host.
   * 
   * Uses Azure REST API version 2023-12-01. In version 2.x of the Azure Native provider, it used API version 2022-07-15-preview.
   * 
   * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Host(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.HostArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.HostArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedvmwarevsphere.Host(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the HybridIdentityMetadata.
   * 
   * Uses Azure REST API version 2023-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-07-15-preview.
   * 
   * Other available API versions: 2022-07-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HybridIdentityMetadatum(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.HybridIdentityMetadatumArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.HybridIdentityMetadatumArgs.builder
    com.pulumi.azurenative.connectedvmwarevsphere.HybridIdentityMetadatum(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the inventory item.
   * 
   * Uses Azure REST API version 2023-12-01. In version 2.x of the Azure Native provider, it used API version 2022-07-15-preview.
   * 
   * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def InventoryItem(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.InventoryItemArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.InventoryItemArgs.builder
    com.pulumi.azurenative.connectedvmwarevsphere.InventoryItem(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a Machine Extension.
   * 
   * Uses Azure REST API version 2023-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-07-15-preview.
   * 
   * Other available API versions: 2022-07-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MachineExtension(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.MachineExtensionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.MachineExtensionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedvmwarevsphere.MachineExtension(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the resourcePool.
   * 
   * Uses Azure REST API version 2023-12-01. In version 2.x of the Azure Native provider, it used API version 2022-07-15-preview.
   * 
   * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ResourcePool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.ResourcePoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.ResourcePoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedvmwarevsphere.ResourcePool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the vCenter.
   * 
   * Uses Azure REST API version 2023-12-01. In version 2.x of the Azure Native provider, it used API version 2022-07-15-preview.
   * 
   * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VCenter(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.VCenterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.VCenterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedvmwarevsphere.VCenter(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the GuestAgent.
   * 
   * Uses Azure REST API version 2023-12-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01-preview.
   * 
   * Other available API versions: 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VMInstanceGuestAgent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.VMInstanceGuestAgentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.VMInstanceGuestAgentArgs.builder
    com.pulumi.azurenative.connectedvmwarevsphere.VMInstanceGuestAgent(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the virtualMachine.
   * 
   * Uses Azure REST API version 2023-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-07-15-preview.
   * 
   * Other available API versions: 2022-07-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualMachine(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachine(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the virtualMachineInstance.
   * 
   * Uses Azure REST API version 2023-12-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01-preview.
   * 
   * Other available API versions: 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualMachineInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineInstanceArgs.builder
    com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineInstance(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the virtualMachineTemplate.
   * 
   * Uses Azure REST API version 2023-12-01. In version 2.x of the Azure Native provider, it used API version 2022-07-15-preview.
   * 
   * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualMachineTemplate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineTemplateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineTemplateArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedvmwarevsphere.VirtualMachineTemplate(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the virtualNetwork.
   * 
   * Uses Azure REST API version 2023-12-01. In version 2.x of the Azure Native provider, it used API version 2022-07-15-preview.
   * 
   * Other available API versions: 2022-07-15-preview, 2023-03-01-preview, 2023-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedvmwarevsphere [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualNetwork(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedvmwarevsphere.VirtualNetworkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedvmwarevsphere.VirtualNetworkArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedvmwarevsphere.VirtualNetwork(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
