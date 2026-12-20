package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object elasticsan:
  /**
   * Response for ElasticSan request.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2021-11-20-preview.
   * 
   * Other available API versions: 2021-11-20-preview, 2022-12-01-preview, 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ElasticSan(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.elasticsan.ElasticSanArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.elasticsan.ElasticSanArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.elasticsan.ElasticSan(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ElasticsanFunctions:
    /**
     * Get a ElasticSan.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-11-20-preview, 2022-12-01-preview, 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getElasticSan(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.GetElasticSanArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elasticsan.outputs.GetElasticSanResult] =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.GetElasticSanArgs.builder
      com.pulumi.azurenative.elasticsan.ElasticsanFunctions.getElasticSan(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ElasticSan.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-11-20-preview, 2022-12-01-preview, 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getElasticSanPlain(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.GetElasticSanPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elasticsan.outputs.GetElasticSanResult] =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.GetElasticSanPlainArgs.builder
      com.pulumi.azurenative.elasticsan.ElasticsanFunctions.getElasticSanPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the Elastic San
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-12-01-preview, 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elasticsan.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.elasticsan.ElasticsanFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the Elastic San
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-12-01-preview, 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elasticsan.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.elasticsan.ElasticsanFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an Volume.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-11-20-preview, 2022-12-01-preview, 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVolume(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.GetVolumeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elasticsan.outputs.GetVolumeResult] =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.GetVolumeArgs.builder
      com.pulumi.azurenative.elasticsan.ElasticsanFunctions.getVolume(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an Volume.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-11-20-preview, 2022-12-01-preview, 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVolumePlain(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.GetVolumePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elasticsan.outputs.GetVolumeResult] =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.GetVolumePlainArgs.builder
      com.pulumi.azurenative.elasticsan.ElasticsanFunctions.getVolumePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an VolumeGroups.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-11-20-preview, 2022-12-01-preview, 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVolumeGroup(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.GetVolumeGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elasticsan.outputs.GetVolumeGroupResult] =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.GetVolumeGroupArgs.builder
      com.pulumi.azurenative.elasticsan.ElasticsanFunctions.getVolumeGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an VolumeGroups.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-11-20-preview, 2022-12-01-preview, 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVolumeGroupPlain(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.GetVolumeGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elasticsan.outputs.GetVolumeGroupResult] =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.GetVolumeGroupPlainArgs.builder
      com.pulumi.azurenative.elasticsan.ElasticsanFunctions.getVolumeGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Volume Snapshot.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVolumeSnapshot(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.GetVolumeSnapshotArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.elasticsan.outputs.GetVolumeSnapshotResult] =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.GetVolumeSnapshotArgs.builder
      com.pulumi.azurenative.elasticsan.ElasticsanFunctions.getVolumeSnapshot(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Volume Snapshot.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVolumeSnapshotPlain(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.GetVolumeSnapshotPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.elasticsan.outputs.GetVolumeSnapshotResult] =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.GetVolumeSnapshotPlainArgs.builder
      com.pulumi.azurenative.elasticsan.ElasticsanFunctions.getVolumeSnapshotPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Response for PrivateEndpoint Connection object
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-12-01-preview.
   * 
   * Other available API versions: 2022-12-01-preview, 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.elasticsan.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.elasticsan.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.elasticsan.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Response for Volume request.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2021-11-20-preview.
   * 
   * Other available API versions: 2021-11-20-preview, 2022-12-01-preview, 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Volume(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.elasticsan.VolumeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.elasticsan.VolumeArgs.builder
    com.pulumi.azurenative.elasticsan.Volume(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Response for Volume Group request.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2021-11-20-preview.
   * 
   * Other available API versions: 2021-11-20-preview, 2022-12-01-preview, 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VolumeGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.elasticsan.VolumeGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.elasticsan.VolumeGroupArgs.builder
    com.pulumi.azurenative.elasticsan.VolumeGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Response for Volume Snapshot request.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2023-01-01.
   * 
   * Other available API versions: 2023-01-01, 2024-06-01-preview, 2024-07-01-preview, 2025-09-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native elasticsan [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VolumeSnapshot(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.elasticsan.VolumeSnapshotArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.elasticsan.VolumeSnapshotArgs.builder
    com.pulumi.azurenative.elasticsan.VolumeSnapshot(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
