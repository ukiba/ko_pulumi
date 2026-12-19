package org.ukiba.ko_pulumi
package aws

object neptune_ext:
  extension (builder: com.pulumi.aws.neptune.ClusterArgs.Builder)
    /**
     * @param serverlessV2ScalingConfiguration If set, create the Neptune cluster as a serverless one. See `serverlessV2ScalingConfiguration` Block below.
     * @return builder
     */
    inline def serverlessV2ScalingConfiguration(args: Endofunction[com.pulumi.aws.neptune.inputs.ClusterServerlessV2ScalingConfigurationArgs.Builder]):
        com.pulumi.aws.neptune.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.aws.neptune.inputs.ClusterServerlessV2ScalingConfigurationArgs.builder
      builder.serverlessV2ScalingConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.neptune.ClusterParameterGroupArgs.Builder)
    /**
     * @param parameters List of neptune parameters to apply. See `parameter` Block below.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.aws.neptune.inputs.ClusterParameterGroupParameterArgs.Builder]*):
        com.pulumi.aws.neptune.ClusterParameterGroupArgs.Builder =
      def argsBuilder = com.pulumi.aws.neptune.inputs.ClusterParameterGroupParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.neptune.ParameterGroupArgs.Builder)
    /**
     * @param parameters List of Neptune parameters to apply.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.aws.neptune.inputs.ParameterGroupParameterArgs.Builder]*):
        com.pulumi.aws.neptune.ParameterGroupArgs.Builder =
      def argsBuilder = com.pulumi.aws.neptune.inputs.ParameterGroupParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.neptune.inputs.ClusterParameterGroupState.Builder)
    /**
     * @param parameters List of neptune parameters to apply. See `parameter` Block below.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.aws.neptune.inputs.ClusterParameterGroupParameterArgs.Builder]*):
        com.pulumi.aws.neptune.inputs.ClusterParameterGroupState.Builder =
      def argsBuilder = com.pulumi.aws.neptune.inputs.ClusterParameterGroupParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.neptune.inputs.ClusterState.Builder)
    /**
     * @param serverlessV2ScalingConfiguration If set, create the Neptune cluster as a serverless one. See `serverlessV2ScalingConfiguration` Block below.
     * @return builder
     */
    inline def serverlessV2ScalingConfiguration(args: Endofunction[com.pulumi.aws.neptune.inputs.ClusterServerlessV2ScalingConfigurationArgs.Builder]):
        com.pulumi.aws.neptune.inputs.ClusterState.Builder =
      val argsBuilder = com.pulumi.aws.neptune.inputs.ClusterServerlessV2ScalingConfigurationArgs.builder
      builder.serverlessV2ScalingConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.neptune.inputs.GlobalClusterState.Builder)
    /**
     * @param globalClusterMembers Set of objects containing Global Cluster members.
     * @return builder
     */
    inline def globalClusterMembers(args: Endofunction[com.pulumi.aws.neptune.inputs.GlobalClusterGlobalClusterMemberArgs.Builder]*):
        com.pulumi.aws.neptune.inputs.GlobalClusterState.Builder =
      def argsBuilder = com.pulumi.aws.neptune.inputs.GlobalClusterGlobalClusterMemberArgs.builder
      builder.globalClusterMembers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.neptune.inputs.ParameterGroupState.Builder)
    /**
     * @param parameters List of Neptune parameters to apply.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.aws.neptune.inputs.ParameterGroupParameterArgs.Builder]*):
        com.pulumi.aws.neptune.inputs.ParameterGroupState.Builder =
      def argsBuilder = com.pulumi.aws.neptune.inputs.ParameterGroupParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)
