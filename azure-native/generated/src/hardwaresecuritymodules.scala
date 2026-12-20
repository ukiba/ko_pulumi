package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object hardwaresecuritymodules:
  /**
   * Resource information with extended details.
   * 
   * Uses Azure REST API version 2024-06-30-preview. In version 2.x of the Azure Native provider, it used API version 2022-08-31-preview.
   * 
   * Other available API versions: 2022-08-31-preview, 2023-12-10-preview, 2025-03-31, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hardwaresecuritymodules [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:hardwaresecuritymodules:CloudHsmCluster chsm1 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.HardwareSecurityModules/cloudHsmClusters/{cloudHsmClusterName}
   * ```
   */
  inline def CloudHsmCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.CloudHsmClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.CloudHsmClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hardwaresecuritymodules.CloudHsmCluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The private endpoint connection resource.
   * 
   * Uses Azure REST API version 2024-06-30-preview. In version 2.x of the Azure Native provider, it used API version 2022-08-31-preview.
   * 
   * Other available API versions: 2022-08-31-preview, 2023-12-10-preview, 2025-03-31, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hardwaresecuritymodules [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CloudHsmClusterPrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.CloudHsmClusterPrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.CloudHsmClusterPrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.hardwaresecuritymodules.CloudHsmClusterPrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Resource information with extended details.
   * 
   * Uses Azure REST API version 2024-06-30-preview. In version 2.x of the Azure Native provider, it used API version 2021-11-30.
   * 
   * Other available API versions: 2021-11-30, 2025-03-31, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hardwaresecuritymodules [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DedicatedHsm(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.DedicatedHsmArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.DedicatedHsmArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hardwaresecuritymodules.DedicatedHsm(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object HardwaresecuritymodulesFunctions:
    /**
     * Gets the specified Cloud HSM Cluster
     * 
     * Uses Azure REST API version 2024-06-30-preview.
     * 
     * Other available API versions: 2022-08-31-preview, 2023-12-10-preview, 2025-03-31, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hardwaresecuritymodules [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCloudHsmCluster(args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.inputs.GetCloudHsmClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hardwaresecuritymodules.outputs.GetCloudHsmClusterResult] =
      val argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.inputs.GetCloudHsmClusterArgs.builder
      com.pulumi.azurenative.hardwaresecuritymodules.HardwaresecuritymodulesFunctions.getCloudHsmCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Cloud HSM Cluster
     * 
     * Uses Azure REST API version 2024-06-30-preview.
     * 
     * Other available API versions: 2022-08-31-preview, 2023-12-10-preview, 2025-03-31, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hardwaresecuritymodules [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCloudHsmClusterPlain(args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.inputs.GetCloudHsmClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hardwaresecuritymodules.outputs.GetCloudHsmClusterResult] =
      val argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.inputs.GetCloudHsmClusterPlainArgs.builder
      com.pulumi.azurenative.hardwaresecuritymodules.HardwaresecuritymodulesFunctions.getCloudHsmClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the private endpoint connection for the Cloud Hsm Cluster.
     * 
     * Uses Azure REST API version 2024-06-30-preview.
     * 
     * Other available API versions: 2022-08-31-preview, 2023-12-10-preview, 2025-03-31, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hardwaresecuritymodules [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCloudHsmClusterPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.inputs.GetCloudHsmClusterPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hardwaresecuritymodules.outputs.GetCloudHsmClusterPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.inputs.GetCloudHsmClusterPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.hardwaresecuritymodules.HardwaresecuritymodulesFunctions.getCloudHsmClusterPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the private endpoint connection for the Cloud Hsm Cluster.
     * 
     * Uses Azure REST API version 2024-06-30-preview.
     * 
     * Other available API versions: 2022-08-31-preview, 2023-12-10-preview, 2025-03-31, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hardwaresecuritymodules [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCloudHsmClusterPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.inputs.GetCloudHsmClusterPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hardwaresecuritymodules.outputs.GetCloudHsmClusterPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.inputs.GetCloudHsmClusterPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.hardwaresecuritymodules.HardwaresecuritymodulesFunctions.getCloudHsmClusterPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified Azure dedicated HSM.
     * 
     * Uses Azure REST API version 2024-06-30-preview.
     * 
     * Other available API versions: 2021-11-30, 2025-03-31, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hardwaresecuritymodules [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDedicatedHsm(args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.inputs.GetDedicatedHsmArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hardwaresecuritymodules.outputs.GetDedicatedHsmResult] =
      val argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.inputs.GetDedicatedHsmArgs.builder
      com.pulumi.azurenative.hardwaresecuritymodules.HardwaresecuritymodulesFunctions.getDedicatedHsm(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Azure dedicated HSM.
     * 
     * Uses Azure REST API version 2024-06-30-preview.
     * 
     * Other available API versions: 2021-11-30, 2025-03-31, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hardwaresecuritymodules [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDedicatedHsmPlain(args: Endofunction[com.pulumi.azurenative.hardwaresecuritymodules.inputs.GetDedicatedHsmPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hardwaresecuritymodules.outputs.GetDedicatedHsmResult] =
      val argsBuilder = com.pulumi.azurenative.hardwaresecuritymodules.inputs.GetDedicatedHsmPlainArgs.builder
      com.pulumi.azurenative.hardwaresecuritymodules.HardwaresecuritymodulesFunctions.getDedicatedHsmPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
