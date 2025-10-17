package org.ukiba.ko_pulumi
package aws

object dsql_ext:
  extension (builder: com.pulumi.aws.dsql.ClusterArgs.Builder)
    /**
     * @param multiRegionProperties Multi-region properties of the DSQL Cluster.
     * @return builder
     */
    inline def multiRegionProperties(args: Endofunction[com.pulumi.aws.dsql.inputs.ClusterMultiRegionPropertiesArgs.Builder]):
        com.pulumi.aws.dsql.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.aws.dsql.inputs.ClusterMultiRegionPropertiesArgs.builder
      builder.multiRegionProperties(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.dsql.inputs.ClusterTimeoutsArgs.Builder]):
        com.pulumi.aws.dsql.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.aws.dsql.inputs.ClusterTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.dsql.ClusterPeeringArgs.Builder)
    inline def timeouts(args: Endofunction[com.pulumi.aws.dsql.inputs.ClusterPeeringTimeoutsArgs.Builder]):
        com.pulumi.aws.dsql.ClusterPeeringArgs.Builder =
      val argsBuilder = com.pulumi.aws.dsql.inputs.ClusterPeeringTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.dsql.ClusterPolicyArgs.Builder)
    inline def timeouts(args: Endofunction[com.pulumi.aws.dsql.inputs.ClusterPolicyTimeoutsArgs.Builder]):
        com.pulumi.aws.dsql.ClusterPolicyArgs.Builder =
      val argsBuilder = com.pulumi.aws.dsql.inputs.ClusterPolicyTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.dsql.StreamArgs.Builder)
    /**
     * @param targetDefinition Target destination configuration for the stream. Contains Kinesis stream configuration including stream ARN and IAM role ARN. See `targetDefinition` Block below.
     * 
     * The following arguments are optional:
     * @return builder
     */
    inline def targetDefinition(args: Endofunction[com.pulumi.aws.dsql.inputs.StreamTargetDefinitionArgs.Builder]):
        com.pulumi.aws.dsql.StreamArgs.Builder =
      val argsBuilder = com.pulumi.aws.dsql.inputs.StreamTargetDefinitionArgs.builder
      builder.targetDefinition(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.dsql.inputs.StreamTimeoutsArgs.Builder]):
        com.pulumi.aws.dsql.StreamArgs.Builder =
      val argsBuilder = com.pulumi.aws.dsql.inputs.StreamTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.dsql.inputs.ClusterPeeringState.Builder)
    inline def timeouts(args: Endofunction[com.pulumi.aws.dsql.inputs.ClusterPeeringTimeoutsArgs.Builder]):
        com.pulumi.aws.dsql.inputs.ClusterPeeringState.Builder =
      val argsBuilder = com.pulumi.aws.dsql.inputs.ClusterPeeringTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.dsql.inputs.ClusterPolicyState.Builder)
    inline def timeouts(args: Endofunction[com.pulumi.aws.dsql.inputs.ClusterPolicyTimeoutsArgs.Builder]):
        com.pulumi.aws.dsql.inputs.ClusterPolicyState.Builder =
      val argsBuilder = com.pulumi.aws.dsql.inputs.ClusterPolicyTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.dsql.inputs.ClusterState.Builder)
    /**
     * @param encryptionDetails Encryption configuration details for the DSQL Cluster.
     * @return builder
     */
    inline def encryptionDetails(args: Endofunction[com.pulumi.aws.dsql.inputs.ClusterEncryptionDetailArgs.Builder]*):
        com.pulumi.aws.dsql.inputs.ClusterState.Builder =
      def argsBuilder = com.pulumi.aws.dsql.inputs.ClusterEncryptionDetailArgs.builder
      builder.encryptionDetails(args.map(_(argsBuilder).build)*)

    /**
     * @param multiRegionProperties Multi-region properties of the DSQL Cluster.
     * @return builder
     */
    inline def multiRegionProperties(args: Endofunction[com.pulumi.aws.dsql.inputs.ClusterMultiRegionPropertiesArgs.Builder]):
        com.pulumi.aws.dsql.inputs.ClusterState.Builder =
      val argsBuilder = com.pulumi.aws.dsql.inputs.ClusterMultiRegionPropertiesArgs.builder
      builder.multiRegionProperties(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.dsql.inputs.ClusterTimeoutsArgs.Builder]):
        com.pulumi.aws.dsql.inputs.ClusterState.Builder =
      val argsBuilder = com.pulumi.aws.dsql.inputs.ClusterTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.dsql.inputs.StreamState.Builder)
    /**
     * @param targetDefinition Target destination configuration for the stream. Contains Kinesis stream configuration including stream ARN and IAM role ARN. See `targetDefinition` Block below.
     * 
     * The following arguments are optional:
     * @return builder
     */
    inline def targetDefinition(args: Endofunction[com.pulumi.aws.dsql.inputs.StreamTargetDefinitionArgs.Builder]):
        com.pulumi.aws.dsql.inputs.StreamState.Builder =
      val argsBuilder = com.pulumi.aws.dsql.inputs.StreamTargetDefinitionArgs.builder
      builder.targetDefinition(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.dsql.inputs.StreamTimeoutsArgs.Builder]):
        com.pulumi.aws.dsql.inputs.StreamState.Builder =
      val argsBuilder = com.pulumi.aws.dsql.inputs.StreamTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.dsql.inputs.StreamTargetDefinitionArgs.Builder)
    /**
     * @param kinesis Kinesis stream target configuration. See `target_definition.kinesis` Block below.
     * @return builder
     */
    inline def kinesis(args: Endofunction[com.pulumi.aws.dsql.inputs.StreamTargetDefinitionKinesisArgs.Builder]):
        com.pulumi.aws.dsql.inputs.StreamTargetDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.aws.dsql.inputs.StreamTargetDefinitionKinesisArgs.builder
      builder.kinesis(args(argsBuilder).build)
