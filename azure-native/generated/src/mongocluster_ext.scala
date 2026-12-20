package org.ukiba.ko_pulumi
package azurenative

object mongocluster_ext:
  extension (builder: com.pulumi.azurenative.mongocluster.FirewallRuleArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.FirewallRulePropertiesArgs.Builder]):
        com.pulumi.azurenative.mongocluster.FirewallRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mongocluster.inputs.FirewallRulePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.mongocluster.MongoClusterArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.MongoClusterPropertiesArgs.Builder]):
        com.pulumi.azurenative.mongocluster.MongoClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mongocluster.inputs.MongoClusterPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.mongocluster.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.mongocluster.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mongocluster.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.mongocluster.UserArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.UserPropertiesArgs.Builder]):
        com.pulumi.azurenative.mongocluster.UserArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mongocluster.inputs.UserPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.mongocluster.inputs.EntraIdentityProviderArgs.Builder)
    /**
     * @param properties The Entra identity properties for the user.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.EntraIdentityProviderPropertiesArgs.Builder]):
        com.pulumi.azurenative.mongocluster.inputs.EntraIdentityProviderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mongocluster.inputs.EntraIdentityProviderPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.mongocluster.inputs.MongoClusterPropertiesArgs.Builder)
    /**
     * @param administrator The local administrator properties for the mongo cluster.
     * @return builder
     */
    inline def administrator(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.AdministratorPropertiesArgs.Builder]):
        com.pulumi.azurenative.mongocluster.inputs.MongoClusterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mongocluster.inputs.AdministratorPropertiesArgs.builder
      builder.administrator(args(argsBuilder).build)

    /**
     * @param compute The compute properties of the mongo cluster.
     * @return builder
     */
    inline def compute(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.ComputePropertiesArgs.Builder]):
        com.pulumi.azurenative.mongocluster.inputs.MongoClusterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mongocluster.inputs.ComputePropertiesArgs.builder
      builder.compute(args(argsBuilder).build)

    /**
     * @param highAvailability The high availability properties of the mongo cluster.
     * @return builder
     */
    inline def highAvailability(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.HighAvailabilityPropertiesArgs.Builder]):
        com.pulumi.azurenative.mongocluster.inputs.MongoClusterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mongocluster.inputs.HighAvailabilityPropertiesArgs.builder
      builder.highAvailability(args(argsBuilder).build)

    /**
     * @param replicaParameters The parameters to create a replica mongo cluster.
     * @return builder
     */
    inline def replicaParameters(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.MongoClusterReplicaParametersArgs.Builder]):
        com.pulumi.azurenative.mongocluster.inputs.MongoClusterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mongocluster.inputs.MongoClusterReplicaParametersArgs.builder
      builder.replicaParameters(args(argsBuilder).build)

    /**
     * @param restoreParameters The parameters to create a point-in-time restore mongo cluster.
     * @return builder
     */
    inline def restoreParameters(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.MongoClusterRestoreParametersArgs.Builder]):
        com.pulumi.azurenative.mongocluster.inputs.MongoClusterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mongocluster.inputs.MongoClusterRestoreParametersArgs.builder
      builder.restoreParameters(args(argsBuilder).build)

    /**
     * @param sharding The sharding properties of the mongo cluster.
     * @return builder
     */
    inline def sharding(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.ShardingPropertiesArgs.Builder]):
        com.pulumi.azurenative.mongocluster.inputs.MongoClusterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mongocluster.inputs.ShardingPropertiesArgs.builder
      builder.sharding(args(argsBuilder).build)

    /**
     * @param storage The storage properties of the mongo cluster.
     * @return builder
     */
    inline def storage(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.StoragePropertiesArgs.Builder]):
        com.pulumi.azurenative.mongocluster.inputs.MongoClusterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mongocluster.inputs.StoragePropertiesArgs.builder
      builder.storage(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.mongocluster.inputs.PrivateEndpointConnectionPropertiesArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.mongocluster.inputs.PrivateEndpointConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mongocluster.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.mongocluster.inputs.UserPropertiesArgs.Builder)
    /**
     * @param identityProvider The user&#39;s identity provider definition.
     * @return builder
     */
    inline def identityProvider(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.EntraIdentityProviderArgs.Builder]):
        com.pulumi.azurenative.mongocluster.inputs.UserPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mongocluster.inputs.EntraIdentityProviderArgs.builder
      builder.identityProvider(args(argsBuilder).build)

    /**
     * @param roles Database roles that are assigned to the user.
     * @return builder
     */
    inline def roles(args: Endofunction[com.pulumi.azurenative.mongocluster.inputs.DatabaseRoleArgs.Builder]*):
        com.pulumi.azurenative.mongocluster.inputs.UserPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.mongocluster.inputs.DatabaseRoleArgs.builder
      builder.roles(args.map(_(argsBuilder).build)*)
