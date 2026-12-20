package org.ukiba.ko_pulumi
package azurenative

object durabletask_ext:
  extension (builder: com.pulumi.azurenative.durabletask.RetentionPolicyArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.durabletask.inputs.RetentionPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.durabletask.RetentionPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.durabletask.inputs.RetentionPolicyPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.durabletask.SchedulerArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.durabletask.inputs.SchedulerPropertiesArgs.Builder]):
        com.pulumi.azurenative.durabletask.SchedulerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.durabletask.inputs.SchedulerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.durabletask.SchedulerPrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.durabletask.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.durabletask.SchedulerPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.durabletask.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.durabletask.inputs.RetentionPolicyPropertiesArgs.Builder)
    /**
     * @param retentionPolicies The orchestration retention policies
     * @return builder
     */
    inline def retentionPolicies(args: Endofunction[com.pulumi.azurenative.durabletask.inputs.RetentionPolicyDetailsArgs.Builder]*):
        com.pulumi.azurenative.durabletask.inputs.RetentionPolicyPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.durabletask.inputs.RetentionPolicyDetailsArgs.builder
      builder.retentionPolicies(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.durabletask.inputs.SchedulerPropertiesArgs.Builder)
    /**
     * @param sku SKU of the durable task scheduler
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.durabletask.inputs.SchedulerSkuArgs.Builder]):
        com.pulumi.azurenative.durabletask.inputs.SchedulerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.durabletask.inputs.SchedulerSkuArgs.builder
      builder.sku(args(argsBuilder).build)
