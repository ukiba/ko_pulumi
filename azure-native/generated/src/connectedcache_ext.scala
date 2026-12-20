package org.ukiba.ko_pulumi
package azurenative

object connectedcache_ext:
  extension (builder: com.pulumi.azurenative.connectedcache.CacheNodesOperationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.CacheNodeOldResponseArgs.Builder]):
        com.pulumi.azurenative.connectedcache.CacheNodesOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.CacheNodeOldResponseArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedcache.EnterpriseCustomerOperationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.CacheNodeOldResponseArgs.Builder]):
        com.pulumi.azurenative.connectedcache.EnterpriseCustomerOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.CacheNodeOldResponseArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedcache.EnterpriseMccCacheNodesOperationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.CacheNodePropertyArgs.Builder]):
        com.pulumi.azurenative.connectedcache.EnterpriseMccCacheNodesOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.CacheNodePropertyArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedcache.EnterpriseMccCustomerArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.CustomerPropertyArgs.Builder]):
        com.pulumi.azurenative.connectedcache.EnterpriseMccCustomerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.CustomerPropertyArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedcache.IspCacheNodesOperationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.CacheNodePropertyArgs.Builder]):
        com.pulumi.azurenative.connectedcache.IspCacheNodesOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.CacheNodePropertyArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedcache.IspCustomerArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.CustomerPropertyArgs.Builder]):
        com.pulumi.azurenative.connectedcache.IspCustomerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.CustomerPropertyArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedcache.inputs.AdditionalCacheNodePropertiesArgs.Builder)
    /**
     * @param bgpConfiguration Cache node resource Bgp configuration.
     * @return builder
     */
    inline def bgpConfiguration(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.BgpConfigurationArgs.Builder]):
        com.pulumi.azurenative.connectedcache.inputs.AdditionalCacheNodePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.BgpConfigurationArgs.builder
      builder.bgpConfiguration(args(argsBuilder).build)

    /**
     * @param driveConfiguration Cache node resource drive configurations.
     * @return builder
     */
    inline def driveConfiguration(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.CacheNodeDriveConfigurationArgs.Builder]*):
        com.pulumi.azurenative.connectedcache.inputs.AdditionalCacheNodePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.connectedcache.inputs.CacheNodeDriveConfigurationArgs.builder
      builder.driveConfiguration(args.map(_(argsBuilder).build)*)

    /**
     * @param proxyUrlConfiguration proxyUrl configuration of the cache node
     * @return builder
     */
    inline def proxyUrlConfiguration(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.ProxyUrlConfigurationArgs.Builder]):
        com.pulumi.azurenative.connectedcache.inputs.AdditionalCacheNodePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.ProxyUrlConfigurationArgs.builder
      builder.proxyUrlConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedcache.inputs.CacheNodePropertyArgs.Builder)
    /**
     * @param additionalCacheNodeProperties Mcc cache node resource additional properties.
     * @return builder
     */
    inline def additionalCacheNodeProperties(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.AdditionalCacheNodePropertiesArgs.Builder]):
        com.pulumi.azurenative.connectedcache.inputs.CacheNodePropertyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.AdditionalCacheNodePropertiesArgs.builder
      builder.additionalCacheNodeProperties(args(argsBuilder).build)

    /**
     * @param cacheNode Mcc cache node resource (cache node entity).
     * @return builder
     */
    inline def cacheNode(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.CacheNodeEntityArgs.Builder]):
        com.pulumi.azurenative.connectedcache.inputs.CacheNodePropertyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.CacheNodeEntityArgs.builder
      builder.cacheNode(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.connectedcache.inputs.CustomerPropertyArgs.Builder)
    /**
     * @param additionalCustomerProperties Mcc customer resource additional properties.
     * @return builder
     */
    inline def additionalCustomerProperties(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.AdditionalCustomerPropertiesArgs.Builder]):
        com.pulumi.azurenative.connectedcache.inputs.CustomerPropertyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.AdditionalCustomerPropertiesArgs.builder
      builder.additionalCustomerProperties(args(argsBuilder).build)

    /**
     * @param customer Mcc customer resource (customer entity).
     * @return builder
     */
    inline def customer(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.CustomerEntityArgs.Builder]):
        com.pulumi.azurenative.connectedcache.inputs.CustomerPropertyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.CustomerEntityArgs.builder
      builder.customer(args(argsBuilder).build)
