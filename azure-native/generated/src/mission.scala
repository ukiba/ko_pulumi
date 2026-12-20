package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object mission:
  /**
   * Approval Model Resource
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Approval(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.mission.ApprovalArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.mission.ApprovalArgs.builder
    com.pulumi.azurenative.mission.Approval(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Community Model Resource
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:mission:Community TestMyCommunity /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Mission/communities/{communityName}
   * ```
   */
  inline def Community(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.mission.CommunityArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.mission.CommunityArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.mission.Community(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * CommunityEndpoint Model Resource
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CommunityEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.mission.CommunityEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.mission.CommunityEndpointArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.mission.CommunityEndpoint(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * DedicatedHub Model Resource
   * 
   * Uses Azure REST API version 2025-11-01-preview.
   * 
   * Other available API versions: 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DedicatedHub(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.mission.DedicatedHubArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.mission.DedicatedHubArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.mission.DedicatedHub(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * EnclaveConnection Model Resource
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EnclaveConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.mission.EnclaveConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.mission.EnclaveConnectionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.mission.EnclaveConnection(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * EnclaveEndpoint Model Resource
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EnclaveEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.mission.EnclaveEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.mission.EnclaveEndpointArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.mission.EnclaveEndpoint(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object MissionFunctions:
    /**
     * Get a ApprovalResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApproval(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetApprovalArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.mission.outputs.GetApprovalResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetApprovalArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getApproval(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ApprovalResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApprovalPlain(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetApprovalPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.mission.outputs.GetApprovalResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetApprovalPlainArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getApprovalPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a CommunityResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCommunity(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetCommunityArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.mission.outputs.GetCommunityResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetCommunityArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getCommunity(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CommunityResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCommunityPlain(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetCommunityPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.mission.outputs.GetCommunityResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetCommunityPlainArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getCommunityPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a CommunityEndpointResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCommunityEndpoint(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetCommunityEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.mission.outputs.GetCommunityEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetCommunityEndpointArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getCommunityEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CommunityEndpointResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCommunityEndpointPlain(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetCommunityEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.mission.outputs.GetCommunityEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetCommunityEndpointPlainArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getCommunityEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DedicatedHubResource
     * 
     * Uses Azure REST API version 2025-11-01-preview.
     * 
     * Other available API versions: 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDedicatedHub(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetDedicatedHubArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.mission.outputs.GetDedicatedHubResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetDedicatedHubArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getDedicatedHub(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DedicatedHubResource
     * 
     * Uses Azure REST API version 2025-11-01-preview.
     * 
     * Other available API versions: 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDedicatedHubPlain(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetDedicatedHubPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.mission.outputs.GetDedicatedHubResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetDedicatedHubPlainArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getDedicatedHubPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EnclaveConnectionResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnclaveConnection(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetEnclaveConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.mission.outputs.GetEnclaveConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetEnclaveConnectionArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getEnclaveConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EnclaveConnectionResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnclaveConnectionPlain(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetEnclaveConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.mission.outputs.GetEnclaveConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetEnclaveConnectionPlainArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getEnclaveConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EnclaveEndpointResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnclaveEndpoint(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetEnclaveEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.mission.outputs.GetEnclaveEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetEnclaveEndpointArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getEnclaveEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EnclaveEndpointResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnclaveEndpointPlain(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetEnclaveEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.mission.outputs.GetEnclaveEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetEnclaveEndpointPlainArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getEnclaveEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a TransitHubResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTransitHub(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetTransitHubArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.mission.outputs.GetTransitHubResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetTransitHubArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getTransitHub(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a TransitHubResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTransitHubPlain(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetTransitHubPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.mission.outputs.GetTransitHubResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetTransitHubPlainArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getTransitHubPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EnclaveResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualEnclave(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetVirtualEnclaveArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.mission.outputs.GetVirtualEnclaveResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetVirtualEnclaveArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getVirtualEnclave(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EnclaveResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualEnclavePlain(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetVirtualEnclavePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.mission.outputs.GetVirtualEnclaveResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetVirtualEnclavePlainArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getVirtualEnclavePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a WorkloadResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkload(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetWorkloadArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.mission.outputs.GetWorkloadResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetWorkloadArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getWorkload(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a WorkloadResource
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadPlain(args: Endofunction[com.pulumi.azurenative.mission.inputs.GetWorkloadPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.mission.outputs.GetWorkloadResult] =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.GetWorkloadPlainArgs.builder
      com.pulumi.azurenative.mission.MissionFunctions.getWorkloadPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * TransitHub Model Resource
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TransitHub(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.mission.TransitHubArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.mission.TransitHubArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.mission.TransitHub(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Virtual Enclave Model Resource
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:mission:VirtualEnclave TestMyEnclave /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Mission/virtualEnclaves/{virtualEnclaveName}
   * ```
   */
  inline def VirtualEnclave(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.mission.VirtualEnclaveArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.mission.VirtualEnclaveArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.mission.VirtualEnclave(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workload Model Resource
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2024-06-01-preview, 2024-12-01-preview, 2025-11-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native mission [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Workload(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.mission.WorkloadArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.mission.WorkloadArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.mission.Workload(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
