package org.ukiba.ko_pulumi
package aws

object neptunegraph_ext:
  extension (builder: com.pulumi.aws.neptunegraph.GraphArgs.Builder)
    inline def timeouts(args: Endofunction[com.pulumi.aws.neptunegraph.inputs.GraphTimeoutsArgs.Builder]):
        com.pulumi.aws.neptunegraph.GraphArgs.Builder =
      val argsBuilder = com.pulumi.aws.neptunegraph.inputs.GraphTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

    /**
     * @param vectorSearchConfiguration Vector search configuration for the graph. See `vectorSearchConfiguration` Block for details.
     * @return builder
     */
    inline def vectorSearchConfiguration(args: Endofunction[com.pulumi.aws.neptunegraph.inputs.GraphVectorSearchConfigurationArgs.Builder]):
        com.pulumi.aws.neptunegraph.GraphArgs.Builder =
      val argsBuilder = com.pulumi.aws.neptunegraph.inputs.GraphVectorSearchConfigurationArgs.builder
      builder.vectorSearchConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.neptunegraph.PrivateGraphEndpointArgs.Builder)
    inline def timeouts(args: Endofunction[com.pulumi.aws.neptunegraph.inputs.PrivateGraphEndpointTimeoutsArgs.Builder]):
        com.pulumi.aws.neptunegraph.PrivateGraphEndpointArgs.Builder =
      val argsBuilder = com.pulumi.aws.neptunegraph.inputs.PrivateGraphEndpointTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.neptunegraph.inputs.GraphState.Builder)
    inline def timeouts(args: Endofunction[com.pulumi.aws.neptunegraph.inputs.GraphTimeoutsArgs.Builder]):
        com.pulumi.aws.neptunegraph.inputs.GraphState.Builder =
      val argsBuilder = com.pulumi.aws.neptunegraph.inputs.GraphTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

    /**
     * @param vectorSearchConfiguration Vector search configuration for the graph. See `vectorSearchConfiguration` Block for details.
     * @return builder
     */
    inline def vectorSearchConfiguration(args: Endofunction[com.pulumi.aws.neptunegraph.inputs.GraphVectorSearchConfigurationArgs.Builder]):
        com.pulumi.aws.neptunegraph.inputs.GraphState.Builder =
      val argsBuilder = com.pulumi.aws.neptunegraph.inputs.GraphVectorSearchConfigurationArgs.builder
      builder.vectorSearchConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.neptunegraph.inputs.PrivateGraphEndpointState.Builder)
    inline def timeouts(args: Endofunction[com.pulumi.aws.neptunegraph.inputs.PrivateGraphEndpointTimeoutsArgs.Builder]):
        com.pulumi.aws.neptunegraph.inputs.PrivateGraphEndpointState.Builder =
      val argsBuilder = com.pulumi.aws.neptunegraph.inputs.PrivateGraphEndpointTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)
