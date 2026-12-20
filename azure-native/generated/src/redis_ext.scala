package org.ukiba.ko_pulumi
package azurenative

object redis_ext:
  extension (builder: com.pulumi.azurenative.redis.PatchScheduleArgs.Builder)
    /**
     * @param scheduleEntries List of patch schedules for a Redis cache.
     * @return builder
     */
    inline def scheduleEntries(args: Endofunction[com.pulumi.azurenative.redis.inputs.ScheduleEntryArgs.Builder]*):
        com.pulumi.azurenative.redis.PatchScheduleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.redis.inputs.ScheduleEntryArgs.builder
      builder.scheduleEntries(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.redis.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.redis.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.redis.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.redis.RedisArgs.Builder)
    /**
     * @param identity The identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.redis.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.redis.RedisArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param redisConfiguration All Redis Settings. Few possible keys: rdb-backup-enabled,rdb-storage-connection-string,rdb-backup-frequency,maxmemory-delta, maxmemory-policy,notify-keyspace-events, aof-backup-enabled, aof-storage-connection-string-0, aof-storage-connection-string-1 etc.
     * @return builder
     */
    inline def redisConfiguration(args: Endofunction[com.pulumi.azurenative.redis.inputs.RedisCommonPropertiesRedisConfigurationArgs.Builder]):
        com.pulumi.azurenative.redis.RedisArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.RedisCommonPropertiesRedisConfigurationArgs.builder
      builder.redisConfiguration(args(argsBuilder).build)

    /**
     * @param sku The SKU of the Redis cache to deploy.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.redis.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.redis.RedisArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)
