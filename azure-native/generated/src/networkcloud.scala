package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object networkcloud:
  /**
   * AccessBridge represents a managed access bridge resource.
   * 
   * Uses Azure REST API version 2026-01-01-preview.
   * 
   * Other available API versions: 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AccessBridge(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.AccessBridgeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.AccessBridgeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.AccessBridge(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AgentPool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.AgentPoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.AgentPoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.AgentPool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BareMetalMachine(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.BareMetalMachineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.BareMetalMachineArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.BareMetalMachine(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BareMetalMachineKeySet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.BareMetalMachineKeySetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.BareMetalMachineKeySetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.BareMetalMachineKeySet(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BmcKeySet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.BmcKeySetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.BmcKeySetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.BmcKeySet(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Upon creation, the additional services that are provided by the platform will be allocated and
   * represented in the status of this resource. All resources associated with this cloud services network will be part
   * of the same layer 2 (L2) isolation domain. At least one service network must be created but may be reused across many
   * virtual machines and/or Hybrid AKS clusters.
   * 
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CloudServicesNetwork(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.CloudServicesNetworkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.CloudServicesNetworkArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.CloudServicesNetwork(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:networkcloud:Cluster clusterName /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.NetworkCloud/clusters/{clusterName}
   * ```
   */
  inline def Cluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.ClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.ClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.Cluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ClusterManager(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.ClusterManagerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.ClusterManagerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.ClusterManager(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Console(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.ConsoleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.ConsoleArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.Console(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def KubernetesCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.KubernetesClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.KubernetesClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.KubernetesCluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2024-06-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def KubernetesClusterFeature(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.KubernetesClusterFeatureArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.KubernetesClusterFeatureArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.KubernetesClusterFeature(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * KubernetesVersion represents the available Kubernetes versions for a cluster.
   * 
   * Uses Azure REST API version 2026-01-01-preview.
   * 
   * Other available API versions: 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def KubernetesVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.KubernetesVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.KubernetesVersionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.KubernetesVersion(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def L2Network(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.L2NetworkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.L2NetworkArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.L2Network(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def L3Network(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.L3NetworkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.L3NetworkArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.L3Network(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MetricsConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.MetricsConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.MetricsConfigurationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.MetricsConfiguration(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object NetworkcloudFunctions:
    /**
     * Get the properties of the provided access bridge.
     * 
     * Uses Azure REST API version 2026-01-01-preview.
     * 
     * Other available API versions: 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccessBridge(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetAccessBridgeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetAccessBridgeResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetAccessBridgeArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getAccessBridge(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the properties of the provided access bridge.
     * 
     * Uses Azure REST API version 2026-01-01-preview.
     * 
     * Other available API versions: 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccessBridgePlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetAccessBridgePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetAccessBridgeResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetAccessBridgePlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getAccessBridgePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of the provided Kubernetes cluster agent pool.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAgentPool(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetAgentPoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetAgentPoolResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetAgentPoolArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getAgentPool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of the provided Kubernetes cluster agent pool.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAgentPoolPlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetAgentPoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetAgentPoolResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetAgentPoolPlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getAgentPoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of the provided bare metal machine.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBareMetalMachine(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetBareMetalMachineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetBareMetalMachineResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetBareMetalMachineArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getBareMetalMachine(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of the provided bare metal machine.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBareMetalMachinePlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetBareMetalMachinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetBareMetalMachineResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetBareMetalMachinePlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getBareMetalMachinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get bare metal machine key set of the provided cluster.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBareMetalMachineKeySet(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetBareMetalMachineKeySetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetBareMetalMachineKeySetResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetBareMetalMachineKeySetArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getBareMetalMachineKeySet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get bare metal machine key set of the provided cluster.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBareMetalMachineKeySetPlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetBareMetalMachineKeySetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetBareMetalMachineKeySetResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetBareMetalMachineKeySetPlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getBareMetalMachineKeySetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get baseboard management controller key set of the provided cluster.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBmcKeySet(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetBmcKeySetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetBmcKeySetResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetBmcKeySetArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getBmcKeySet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get baseboard management controller key set of the provided cluster.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBmcKeySetPlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetBmcKeySetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetBmcKeySetResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetBmcKeySetPlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getBmcKeySetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of the provided cloud services network.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCloudServicesNetwork(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetCloudServicesNetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetCloudServicesNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetCloudServicesNetworkArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getCloudServicesNetwork(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of the provided cloud services network.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCloudServicesNetworkPlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetCloudServicesNetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetCloudServicesNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetCloudServicesNetworkPlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getCloudServicesNetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of the provided cluster.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCluster(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetClusterArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of the provided cluster.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterPlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetClusterPlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the properties of the provided cluster manager.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterManager(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetClusterManagerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetClusterManagerResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetClusterManagerArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getClusterManager(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the properties of the provided cluster manager.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterManagerPlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetClusterManagerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetClusterManagerResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetClusterManagerPlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getClusterManagerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of the provided virtual machine console.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConsole(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetConsoleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetConsoleResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetConsoleArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getConsole(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of the provided virtual machine console.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConsolePlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetConsolePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetConsoleResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetConsolePlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getConsolePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of the provided the Kubernetes cluster.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKubernetesCluster(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetKubernetesClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetKubernetesClusterResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetKubernetesClusterArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getKubernetesCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of the provided the Kubernetes cluster.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKubernetesClusterPlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetKubernetesClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetKubernetesClusterResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetKubernetesClusterPlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getKubernetesClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of the provided the Kubernetes cluster feature.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKubernetesClusterFeature(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetKubernetesClusterFeatureArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetKubernetesClusterFeatureResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetKubernetesClusterFeatureArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getKubernetesClusterFeature(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of the provided the Kubernetes cluster feature.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKubernetesClusterFeaturePlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetKubernetesClusterFeaturePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetKubernetesClusterFeatureResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetKubernetesClusterFeaturePlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getKubernetesClusterFeaturePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the Kubernetes version resource that describes the available Kubernetes versions for deployment.
     * 
     * Uses Azure REST API version 2026-01-01-preview.
     * 
     * Other available API versions: 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKubernetesVersion(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetKubernetesVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetKubernetesVersionResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetKubernetesVersionArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getKubernetesVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the Kubernetes version resource that describes the available Kubernetes versions for deployment.
     * 
     * Uses Azure REST API version 2026-01-01-preview.
     * 
     * Other available API versions: 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKubernetesVersionPlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetKubernetesVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetKubernetesVersionResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetKubernetesVersionPlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getKubernetesVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of the provided layer 2 (L2) network.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getL2Network(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetL2NetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetL2NetworkResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetL2NetworkArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getL2Network(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of the provided layer 2 (L2) network.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getL2NetworkPlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetL2NetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetL2NetworkResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetL2NetworkPlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getL2NetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of the provided layer 3 (L3) network.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getL3Network(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetL3NetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetL3NetworkResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetL3NetworkArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getL3Network(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of the provided layer 3 (L3) network.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getL3NetworkPlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetL3NetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetL3NetworkResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetL3NetworkPlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getL3NetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get metrics configuration of the provided cluster.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMetricsConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetMetricsConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetMetricsConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetMetricsConfigurationArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getMetricsConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get metrics configuration of the provided cluster.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMetricsConfigurationPlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetMetricsConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetMetricsConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetMetricsConfigurationPlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getMetricsConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of the provided rack.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRack(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetRackArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetRackResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetRackArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getRack(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of the provided rack.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRackPlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetRackPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetRackResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetRackPlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getRackPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of the provided storage appliance.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageAppliance(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetStorageApplianceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetStorageApplianceResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetStorageApplianceArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getStorageAppliance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of the provided storage appliance.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageAppliancePlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetStorageAppliancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetStorageApplianceResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetStorageAppliancePlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getStorageAppliancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of the provided trunked network.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTrunkedNetwork(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetTrunkedNetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetTrunkedNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetTrunkedNetworkArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getTrunkedNetwork(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of the provided trunked network.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTrunkedNetworkPlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetTrunkedNetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetTrunkedNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetTrunkedNetworkPlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getTrunkedNetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of the provided virtual machine.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachine(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetVirtualMachineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetVirtualMachineResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetVirtualMachineArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getVirtualMachine(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of the provided virtual machine.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachinePlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetVirtualMachinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetVirtualMachineResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetVirtualMachinePlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getVirtualMachinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of the provided volume.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVolume(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetVolumeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkcloud.outputs.GetVolumeResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetVolumeArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getVolume(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of the provided volume.
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVolumePlain(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.GetVolumePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkcloud.outputs.GetVolumeResult] =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.GetVolumePlainArgs.builder
      com.pulumi.azurenative.networkcloud.NetworkcloudFunctions.getVolumePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Rack(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.RackArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.RackArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.Rack(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StorageAppliance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.StorageApplianceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.StorageApplianceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.StorageAppliance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TrunkedNetwork(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.TrunkedNetworkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.TrunkedNetworkArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.TrunkedNetwork(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualMachine(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.VirtualMachineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.VirtualMachineArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.VirtualMachine(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2024-07-01, 2025-09-01, 2026-01-01-preview, 2026-05-01-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native networkcloud [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Volume(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkcloud.VolumeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkcloud.VolumeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkcloud.Volume(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
