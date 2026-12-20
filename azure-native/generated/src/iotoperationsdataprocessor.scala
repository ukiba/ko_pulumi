package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object iotoperationsdataprocessor:
  /**
   * A Dataset resource belonging to an Instance resource.
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def Dataset(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsdataprocessor.DatasetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsdataprocessor.DatasetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsdataprocessor.Dataset(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Instance resource is a logical container for a set of child resources.
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def Instance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsdataprocessor.InstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsdataprocessor.InstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsdataprocessor.Instance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object IotoperationsdataprocessorFunctions:
    /**
     * Get a Dataset
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getDataset(args: Endofunction[com.pulumi.azurenative.iotoperationsdataprocessor.inputs.GetDatasetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsdataprocessor.outputs.GetDatasetResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsdataprocessor.inputs.GetDatasetArgs.builder
      com.pulumi.azurenative.iotoperationsdataprocessor.IotoperationsdataprocessorFunctions.getDataset(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Dataset
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getDatasetPlain(args: Endofunction[com.pulumi.azurenative.iotoperationsdataprocessor.inputs.GetDatasetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsdataprocessor.outputs.GetDatasetResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsdataprocessor.inputs.GetDatasetPlainArgs.builder
      com.pulumi.azurenative.iotoperationsdataprocessor.IotoperationsdataprocessorFunctions.getDatasetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Instance
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getInstance(args: Endofunction[com.pulumi.azurenative.iotoperationsdataprocessor.inputs.GetInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsdataprocessor.outputs.GetInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsdataprocessor.inputs.GetInstanceArgs.builder
      com.pulumi.azurenative.iotoperationsdataprocessor.IotoperationsdataprocessorFunctions.getInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Instance
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getInstancePlain(args: Endofunction[com.pulumi.azurenative.iotoperationsdataprocessor.inputs.GetInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsdataprocessor.outputs.GetInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsdataprocessor.inputs.GetInstancePlainArgs.builder
      com.pulumi.azurenative.iotoperationsdataprocessor.IotoperationsdataprocessorFunctions.getInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Pipeline
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getPipeline(args: Endofunction[com.pulumi.azurenative.iotoperationsdataprocessor.inputs.GetPipelineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsdataprocessor.outputs.GetPipelineResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsdataprocessor.inputs.GetPipelineArgs.builder
      com.pulumi.azurenative.iotoperationsdataprocessor.IotoperationsdataprocessorFunctions.getPipeline(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Pipeline
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getPipelinePlain(args: Endofunction[com.pulumi.azurenative.iotoperationsdataprocessor.inputs.GetPipelinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsdataprocessor.outputs.GetPipelineResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsdataprocessor.inputs.GetPipelinePlainArgs.builder
      com.pulumi.azurenative.iotoperationsdataprocessor.IotoperationsdataprocessorFunctions.getPipelinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A Pipeline resource belonging to an Instance resource.
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def Pipeline(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsdataprocessor.PipelineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsdataprocessor.PipelineArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsdataprocessor.Pipeline(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
