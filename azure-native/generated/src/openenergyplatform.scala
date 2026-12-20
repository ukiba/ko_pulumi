package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object openenergyplatform:
  /** Uses Azure REST API version 2022-04-04-preview. In version 2.x of the Azure Native provider, it used API version 2022-04-04-preview. */
  inline def EnergyService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.openenergyplatform.EnergyServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.openenergyplatform.EnergyServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.openenergyplatform.EnergyService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object OpenenergyplatformFunctions:
    /**
     * Returns oep resource for a given name.
     * 
     * Uses Azure REST API version 2022-04-04-preview.
     */
    inline def getEnergyService(args: Endofunction[com.pulumi.azurenative.openenergyplatform.inputs.GetEnergyServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.openenergyplatform.outputs.GetEnergyServiceResult] =
      val argsBuilder = com.pulumi.azurenative.openenergyplatform.inputs.GetEnergyServiceArgs.builder
      com.pulumi.azurenative.openenergyplatform.OpenenergyplatformFunctions.getEnergyService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns oep resource for a given name.
     * 
     * Uses Azure REST API version 2022-04-04-preview.
     */
    inline def getEnergyServicePlain(args: Endofunction[com.pulumi.azurenative.openenergyplatform.inputs.GetEnergyServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.openenergyplatform.outputs.GetEnergyServiceResult] =
      val argsBuilder = com.pulumi.azurenative.openenergyplatform.inputs.GetEnergyServicePlainArgs.builder
      com.pulumi.azurenative.openenergyplatform.OpenenergyplatformFunctions.getEnergyServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Method that gets called when list of partitions is requested.
     * 
     * Uses Azure REST API version 2022-04-04-preview.
     */
    inline def listEnergyServicePartitions(args: Endofunction[com.pulumi.azurenative.openenergyplatform.inputs.ListEnergyServicePartitionsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.openenergyplatform.outputs.ListEnergyServicePartitionsResult] =
      val argsBuilder = com.pulumi.azurenative.openenergyplatform.inputs.ListEnergyServicePartitionsArgs.builder
      com.pulumi.azurenative.openenergyplatform.OpenenergyplatformFunctions.listEnergyServicePartitions(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Method that gets called when list of partitions is requested.
     * 
     * Uses Azure REST API version 2022-04-04-preview.
     */
    inline def listEnergyServicePartitionsPlain(args: Endofunction[com.pulumi.azurenative.openenergyplatform.inputs.ListEnergyServicePartitionsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.openenergyplatform.outputs.ListEnergyServicePartitionsResult] =
      val argsBuilder = com.pulumi.azurenative.openenergyplatform.inputs.ListEnergyServicePartitionsPlainArgs.builder
      com.pulumi.azurenative.openenergyplatform.OpenenergyplatformFunctions.listEnergyServicePartitionsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
