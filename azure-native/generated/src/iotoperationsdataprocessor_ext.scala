package org.ukiba.ko_pulumi
package azurenative

object iotoperationsdataprocessor_ext:
  extension (builder: com.pulumi.azurenative.iotoperationsdataprocessor.DatasetArgs.Builder)
    /**
     * @param extendedLocation Edge location of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsdataprocessor.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsdataprocessor.DatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsdataprocessor.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param keys List of keys that can be used for joining on enrich.
     * @return builder
     */
    inline def keys(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.iotoperationsdataprocessor.inputs.DatasetPropertyKeyArgs.Builder, com.pulumi.azurenative.iotoperationsdataprocessor.inputs.DatasetPropertyKeyArgs]]):
        com.pulumi.azurenative.iotoperationsdataprocessor.DatasetArgs.Builder =
      builder.keys(entries(MapEntries.empty(args => args(com.pulumi.azurenative.iotoperationsdataprocessor.inputs.DatasetPropertyKeyArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.iotoperationsdataprocessor.InstanceArgs.Builder)
    /**
     * @param extendedLocation Edge location of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsdataprocessor.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsdataprocessor.InstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsdataprocessor.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsdataprocessor.PipelineArgs.Builder)
    /**
     * @param extendedLocation Edge location of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsdataprocessor.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsdataprocessor.PipelineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsdataprocessor.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param input Information about where to pull input data from.
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.iotoperationsdataprocessor.inputs.PipelineInputArgs.Builder]):
        com.pulumi.azurenative.iotoperationsdataprocessor.PipelineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsdataprocessor.inputs.PipelineInputArgs.builder
      builder.input(args(argsBuilder).build)

    /**
     * @param stages Map of stage ids to stage configurations for all pipeline processing and output stages.
     * @return builder
     */
    inline def stages(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.iotoperationsdataprocessor.inputs.PipelineStageArgs.Builder, com.pulumi.azurenative.iotoperationsdataprocessor.inputs.PipelineStageArgs]]):
        com.pulumi.azurenative.iotoperationsdataprocessor.PipelineArgs.Builder =
      builder.stages(entries(MapEntries.empty(args => args(com.pulumi.azurenative.iotoperationsdataprocessor.inputs.PipelineStageArgs.builder).build)).asJava)
