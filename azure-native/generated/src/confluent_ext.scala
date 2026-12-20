package org.ukiba.ko_pulumi
package azurenative

object confluent_ext:
  extension (builder: com.pulumi.azurenative.confluent.ConnectorArgs.Builder)
    /**
     * @param connectorBasicInfo Connector Info Base
     * @return builder
     */
    inline def connectorBasicInfo(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ConnectorInfoBaseArgs.Builder]):
        com.pulumi.azurenative.confluent.ConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ConnectorInfoBaseArgs.builder
      builder.connectorBasicInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.confluent.OrganizationArgs.Builder)
    /**
     * @param linkOrganization Link an existing Confluent organization
     * @return builder
     */
    inline def linkOrganization(args: Endofunction[com.pulumi.azurenative.confluent.inputs.LinkOrganizationArgs.Builder]):
        com.pulumi.azurenative.confluent.OrganizationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.LinkOrganizationArgs.builder
      builder.linkOrganization(args(argsBuilder).build)

    /**
     * @param offerDetail Confluent offer detail
     * @return builder
     */
    inline def offerDetail(args: Endofunction[com.pulumi.azurenative.confluent.inputs.OfferDetailArgs.Builder]):
        com.pulumi.azurenative.confluent.OrganizationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.OfferDetailArgs.builder
      builder.offerDetail(args(argsBuilder).build)

    /**
     * @param userDetail Subscriber detail
     * @return builder
     */
    inline def userDetail(args: Endofunction[com.pulumi.azurenative.confluent.inputs.UserDetailArgs.Builder]):
        com.pulumi.azurenative.confluent.OrganizationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.UserDetailArgs.builder
      builder.userDetail(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.confluent.OrganizationClusterByIdArgs.Builder)
    /**
     * @param metadata Metadata of the record
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.confluent.inputs.SCMetadataEntityArgs.Builder]):
        com.pulumi.azurenative.confluent.OrganizationClusterByIdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.SCMetadataEntityArgs.builder
      builder.metadata(args(argsBuilder).build)

    /**
     * @param spec Specification of the cluster
     * @return builder
     */
    inline def spec(args: Endofunction[com.pulumi.azurenative.confluent.inputs.SCClusterSpecEntityArgs.Builder]):
        com.pulumi.azurenative.confluent.OrganizationClusterByIdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.SCClusterSpecEntityArgs.builder
      builder.spec(args(argsBuilder).build)

    /**
     * @param status Specification of the cluster status
     * @return builder
     */
    inline def status(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ClusterStatusEntityArgs.Builder]):
        com.pulumi.azurenative.confluent.OrganizationClusterByIdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ClusterStatusEntityArgs.builder
      builder.status(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.confluent.OrganizationEnvironmentByIdArgs.Builder)
    /**
     * @param metadata Metadata of the record
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.confluent.inputs.SCMetadataEntityArgs.Builder]):
        com.pulumi.azurenative.confluent.OrganizationEnvironmentByIdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.SCMetadataEntityArgs.builder
      builder.metadata(args(argsBuilder).build)

    /**
     * @param streamGovernanceConfig Stream governance configuration
     * @return builder
     */
    inline def streamGovernanceConfig(args: Endofunction[com.pulumi.azurenative.confluent.inputs.StreamGovernanceConfigArgs.Builder]):
        com.pulumi.azurenative.confluent.OrganizationEnvironmentByIdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.StreamGovernanceConfigArgs.builder
      builder.streamGovernanceConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.confluent.TopicArgs.Builder)
    /**
     * @param configs Config Specification of the topic
     * @return builder
     */
    inline def configs(args: Endofunction[com.pulumi.azurenative.confluent.inputs.TopicsRelatedLinkArgs.Builder]):
        com.pulumi.azurenative.confluent.TopicArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.TopicsRelatedLinkArgs.builder
      builder.configs(args(argsBuilder).build)

    /**
     * @param inputConfigs Input Config Specification of the topic
     * @return builder
     */
    inline def inputConfigs(args: Endofunction[com.pulumi.azurenative.confluent.inputs.TopicsInputConfigArgs.Builder]*):
        com.pulumi.azurenative.confluent.TopicArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.confluent.inputs.TopicsInputConfigArgs.builder
      builder.inputConfigs(args.map(_(argsBuilder).build)*)

    /**
     * @param metadata Metadata of the record
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.confluent.inputs.TopicMetadataEntityArgs.Builder]):
        com.pulumi.azurenative.confluent.TopicArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.TopicMetadataEntityArgs.builder
      builder.metadata(args(argsBuilder).build)

    /**
     * @param partitions Partition Specification of the topic
     * @return builder
     */
    inline def partitions(args: Endofunction[com.pulumi.azurenative.confluent.inputs.TopicsRelatedLinkArgs.Builder]):
        com.pulumi.azurenative.confluent.TopicArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.TopicsRelatedLinkArgs.builder
      builder.partitions(args(argsBuilder).build)

    /**
     * @param partitionsReassignments Partition Reassignment Specification of the topic
     * @return builder
     */
    inline def partitionsReassignments(args: Endofunction[com.pulumi.azurenative.confluent.inputs.TopicsRelatedLinkArgs.Builder]):
        com.pulumi.azurenative.confluent.TopicArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.TopicsRelatedLinkArgs.builder
      builder.partitionsReassignments(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.confluent.inputs.SCClusterSpecEntityArgs.Builder)
    /**
     * @param byok Specification of the cluster byok
     * @return builder
     */
    inline def byok(args: Endofunction[com.pulumi.azurenative.confluent.inputs.SCClusterByokEntityArgs.Builder]):
        com.pulumi.azurenative.confluent.inputs.SCClusterSpecEntityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.SCClusterByokEntityArgs.builder
      builder.byok(args(argsBuilder).build)

    /**
     * @param config Specification of the cluster configuration
     * @return builder
     */
    inline def config(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ClusterConfigEntityArgs.Builder]):
        com.pulumi.azurenative.confluent.inputs.SCClusterSpecEntityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ClusterConfigEntityArgs.builder
      builder.config(args(argsBuilder).build)

    /**
     * @param environment Specification of the cluster environment
     * @return builder
     */
    inline def environment(args: Endofunction[com.pulumi.azurenative.confluent.inputs.SCClusterNetworkEnvironmentEntityArgs.Builder]):
        com.pulumi.azurenative.confluent.inputs.SCClusterSpecEntityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.SCClusterNetworkEnvironmentEntityArgs.builder
      builder.environment(args(argsBuilder).build)

    /**
     * @param network Specification of the cluster network
     * @return builder
     */
    inline def network(args: Endofunction[com.pulumi.azurenative.confluent.inputs.SCClusterNetworkEnvironmentEntityArgs.Builder]):
        com.pulumi.azurenative.confluent.inputs.SCClusterSpecEntityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.SCClusterNetworkEnvironmentEntityArgs.builder
      builder.network(args(argsBuilder).build)
