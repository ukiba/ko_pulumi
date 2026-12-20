package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object fileshares:
  /**
   * File share resource
   * 
   * Uses Azure REST API version 2025-06-01-preview.
   * 
   * Other available API versions: 2025-09-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FileShare(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.fileshares.FileShareArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.fileshares.FileShareArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.fileshares.FileShare(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * FileShareSnapshot resource
   * 
   * Uses Azure REST API version 2025-06-01-preview.
   * 
   * Other available API versions: 2025-09-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FileShareSnapshot(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.fileshares.FileShareSnapshotArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.fileshares.FileShareSnapshotArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.fileshares.FileShareSnapshot(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object FilesharesFunctions:
    /**
     * Get a FileShare
     * 
     * Uses Azure REST API version 2025-06-01-preview.
     * 
     * Other available API versions: 2025-09-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileShare(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.GetFileShareArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.fileshares.outputs.GetFileShareResult] =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.GetFileShareArgs.builder
      com.pulumi.azurenative.fileshares.FilesharesFunctions.getFileShare(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a FileShare
     * 
     * Uses Azure REST API version 2025-06-01-preview.
     * 
     * Other available API versions: 2025-09-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileSharePlain(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.GetFileSharePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.fileshares.outputs.GetFileShareResult] =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.GetFileSharePlainArgs.builder
      com.pulumi.azurenative.fileshares.FilesharesFunctions.getFileSharePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get file shares limits.
     * 
     * Uses Azure REST API version 2025-06-01-preview.
     * 
     * Other available API versions: 2025-09-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileShareLimits(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.GetFileShareLimitsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.fileshares.outputs.GetFileShareLimitsResult] =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.GetFileShareLimitsArgs.builder
      com.pulumi.azurenative.fileshares.FilesharesFunctions.getFileShareLimits(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get file shares limits.
     * 
     * Uses Azure REST API version 2025-06-01-preview.
     * 
     * Other available API versions: 2025-09-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileShareLimitsPlain(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.GetFileShareLimitsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.fileshares.outputs.GetFileShareLimitsResult] =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.GetFileShareLimitsPlainArgs.builder
      com.pulumi.azurenative.fileshares.FilesharesFunctions.getFileShareLimitsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get file shares provisioning parameters recommendation.
     * 
     * Uses Azure REST API version 2025-06-01-preview.
     * 
     * Other available API versions: 2025-09-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileShareProvisioningRecommendation(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.GetFileShareProvisioningRecommendationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.fileshares.outputs.GetFileShareProvisioningRecommendationResult] =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.GetFileShareProvisioningRecommendationArgs.builder
      com.pulumi.azurenative.fileshares.FilesharesFunctions.getFileShareProvisioningRecommendation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get file shares provisioning parameters recommendation.
     * 
     * Uses Azure REST API version 2025-06-01-preview.
     * 
     * Other available API versions: 2025-09-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileShareProvisioningRecommendationPlain(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.GetFileShareProvisioningRecommendationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.fileshares.outputs.GetFileShareProvisioningRecommendationResult] =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.GetFileShareProvisioningRecommendationPlainArgs.builder
      com.pulumi.azurenative.fileshares.FilesharesFunctions.getFileShareProvisioningRecommendationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a FileShareSnapshot
     * 
     * Uses Azure REST API version 2025-06-01-preview.
     * 
     * Other available API versions: 2025-09-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileShareSnapshot(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.GetFileShareSnapshotArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.fileshares.outputs.GetFileShareSnapshotResult] =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.GetFileShareSnapshotArgs.builder
      com.pulumi.azurenative.fileshares.FilesharesFunctions.getFileShareSnapshot(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a FileShareSnapshot
     * 
     * Uses Azure REST API version 2025-06-01-preview.
     * 
     * Other available API versions: 2025-09-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileShareSnapshotPlain(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.GetFileShareSnapshotPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.fileshares.outputs.GetFileShareSnapshotResult] =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.GetFileShareSnapshotPlainArgs.builder
      com.pulumi.azurenative.fileshares.FilesharesFunctions.getFileShareSnapshotPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get file shares usage data.
     * 
     * Uses Azure REST API version 2025-06-01-preview.
     * 
     * Other available API versions: 2025-09-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileShareUsageData(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.GetFileShareUsageDataArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.fileshares.outputs.GetFileShareUsageDataResult] =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.GetFileShareUsageDataArgs.builder
      com.pulumi.azurenative.fileshares.FilesharesFunctions.getFileShareUsageData(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get file shares usage data.
     * 
     * Uses Azure REST API version 2025-06-01-preview.
     * 
     * Other available API versions: 2025-09-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileShareUsageDataPlain(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.GetFileShareUsageDataPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.fileshares.outputs.GetFileShareUsageDataResult] =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.GetFileShareUsageDataPlainArgs.builder
      com.pulumi.azurenative.fileshares.FilesharesFunctions.getFileShareUsageDataPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the file share.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.fileshares.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.fileshares.FilesharesFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the file share.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.fileshares.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.fileshares.FilesharesFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The private endpoint connection resource.
   * 
   * Uses Azure REST API version 2025-09-01-preview.
   * 
   * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native fileshares [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.fileshares.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.fileshares.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.fileshares.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
