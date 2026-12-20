package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object containerstorage:
  object ContainerstorageFunctions:
    /**
     * Get a Pool
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     */
    inline def getPool(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.GetPoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.containerstorage.outputs.GetPoolResult] =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.GetPoolArgs.builder
      com.pulumi.azurenative.containerstorage.ContainerstorageFunctions.getPool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Pool
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     */
    inline def getPoolPlain(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.GetPoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.containerstorage.outputs.GetPoolResult] =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.GetPoolPlainArgs.builder
      com.pulumi.azurenative.containerstorage.ContainerstorageFunctions.getPoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Snapshot
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     */
    inline def getSnapshot(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.GetSnapshotArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.containerstorage.outputs.GetSnapshotResult] =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.GetSnapshotArgs.builder
      com.pulumi.azurenative.containerstorage.ContainerstorageFunctions.getSnapshot(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Snapshot
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     */
    inline def getSnapshotPlain(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.GetSnapshotPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.containerstorage.outputs.GetSnapshotResult] =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.GetSnapshotPlainArgs.builder
      com.pulumi.azurenative.containerstorage.ContainerstorageFunctions.getSnapshotPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Volume
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     */
    inline def getVolume(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.GetVolumeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.containerstorage.outputs.GetVolumeResult] =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.GetVolumeArgs.builder
      com.pulumi.azurenative.containerstorage.ContainerstorageFunctions.getVolume(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Volume
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     */
    inline def getVolumePlain(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.GetVolumePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.containerstorage.outputs.GetVolumeResult] =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.GetVolumePlainArgs.builder
      com.pulumi.azurenative.containerstorage.ContainerstorageFunctions.getVolumePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Pool resource
   * 
   * Uses Azure REST API version 2023-07-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-07-01-preview.
   */
  inline def Pool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.containerstorage.PoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.containerstorage.PoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.containerstorage.Pool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2023-07-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-07-01-preview.
   */
  inline def Snapshot(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.containerstorage.SnapshotArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.containerstorage.SnapshotArgs.builder
    com.pulumi.azurenative.containerstorage.Snapshot(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2023-07-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-07-01-preview.
   */
  inline def Volume(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.containerstorage.VolumeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.containerstorage.VolumeArgs.builder
    com.pulumi.azurenative.containerstorage.Volume(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
