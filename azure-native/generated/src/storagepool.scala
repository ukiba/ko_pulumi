package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object storagepool:
  /**
   * Response for Disk Pool request.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def DiskPool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagepool.DiskPoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.storagepool.DiskPoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.storagepool.DiskPool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Response for iSCSI Target requests.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def IscsiTarget(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storagepool.IscsiTargetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storagepool.IscsiTargetArgs.builder
    com.pulumi.azurenative.storagepool.IscsiTarget(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object StoragepoolFunctions:
    /**
     * Get a Disk pool.
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getDiskPool(args: Endofunction[com.pulumi.azurenative.storagepool.inputs.GetDiskPoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagepool.outputs.GetDiskPoolResult] =
      val argsBuilder = com.pulumi.azurenative.storagepool.inputs.GetDiskPoolArgs.builder
      com.pulumi.azurenative.storagepool.StoragepoolFunctions.getDiskPool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Disk pool.
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getDiskPoolPlain(args: Endofunction[com.pulumi.azurenative.storagepool.inputs.GetDiskPoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagepool.outputs.GetDiskPoolResult] =
      val argsBuilder = com.pulumi.azurenative.storagepool.inputs.GetDiskPoolPlainArgs.builder
      com.pulumi.azurenative.storagepool.StoragepoolFunctions.getDiskPoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an iSCSI Target.
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getIscsiTarget(args: Endofunction[com.pulumi.azurenative.storagepool.inputs.GetIscsiTargetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storagepool.outputs.GetIscsiTargetResult] =
      val argsBuilder = com.pulumi.azurenative.storagepool.inputs.GetIscsiTargetArgs.builder
      com.pulumi.azurenative.storagepool.StoragepoolFunctions.getIscsiTarget(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an iSCSI Target.
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getIscsiTargetPlain(args: Endofunction[com.pulumi.azurenative.storagepool.inputs.GetIscsiTargetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storagepool.outputs.GetIscsiTargetResult] =
      val argsBuilder = com.pulumi.azurenative.storagepool.inputs.GetIscsiTargetPlainArgs.builder
      com.pulumi.azurenative.storagepool.StoragepoolFunctions.getIscsiTargetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
