package org.ukiba.ko_pulumi
package azurenative

object kusto_ext:
  extension (builder: com.pulumi.azurenative.kusto.AttachedDatabaseConfigurationArgs.Builder)
    /**
     * @param tableLevelSharingProperties Table level sharing specifications
     * @return builder
     */
    inline def tableLevelSharingProperties(args: Endofunction[com.pulumi.azurenative.kusto.inputs.TableLevelSharingPropertiesArgs.Builder]):
        com.pulumi.azurenative.kusto.AttachedDatabaseConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.TableLevelSharingPropertiesArgs.builder
      builder.tableLevelSharingProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.kusto.ClusterArgs.Builder)
    /**
     * @param acceptedAudiences The cluster&#39;s accepted audiences.
     * @return builder
     */
    inline def acceptedAudiences(args: Endofunction[com.pulumi.azurenative.kusto.inputs.AcceptedAudiencesArgs.Builder]*):
        com.pulumi.azurenative.kusto.ClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.kusto.inputs.AcceptedAudiencesArgs.builder
      builder.acceptedAudiences(args.map(_(argsBuilder).build)*)

    /**
     * @param calloutPolicies List of callout policies for egress from Cluster.
     * @return builder
     */
    inline def calloutPolicies(args: Endofunction[com.pulumi.azurenative.kusto.inputs.CalloutPolicyArgs.Builder]*):
        com.pulumi.azurenative.kusto.ClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.kusto.inputs.CalloutPolicyArgs.builder
      builder.calloutPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param identity The identity of the cluster, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.kusto.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.kusto.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param keyVaultProperties KeyVault properties for the cluster encryption.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.kusto.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.kusto.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

    /**
     * @param languageExtensions List of the cluster&#39;s language extensions.
     * @return builder
     */
    inline def languageExtensions(args: Endofunction[com.pulumi.azurenative.kusto.inputs.LanguageExtensionsListArgs.Builder]):
        com.pulumi.azurenative.kusto.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.LanguageExtensionsListArgs.builder
      builder.languageExtensions(args(argsBuilder).build)

    /**
     * @param optimizedAutoscale Optimized auto scale definition.
     * @return builder
     */
    inline def optimizedAutoscale(args: Endofunction[com.pulumi.azurenative.kusto.inputs.OptimizedAutoscaleArgs.Builder]):
        com.pulumi.azurenative.kusto.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.OptimizedAutoscaleArgs.builder
      builder.optimizedAutoscale(args(argsBuilder).build)

    /**
     * @param sku The SKU of the cluster.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.kusto.inputs.AzureSkuArgs.Builder]):
        com.pulumi.azurenative.kusto.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.AzureSkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param trustedExternalTenants The cluster&#39;s external tenants.
     * @return builder
     */
    inline def trustedExternalTenants(args: Endofunction[com.pulumi.azurenative.kusto.inputs.TrustedExternalTenantArgs.Builder]*):
        com.pulumi.azurenative.kusto.ClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.kusto.inputs.TrustedExternalTenantArgs.builder
      builder.trustedExternalTenants(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetworkConfiguration Virtual network definition.
     * @return builder
     */
    inline def virtualNetworkConfiguration(args: Endofunction[com.pulumi.azurenative.kusto.inputs.VirtualNetworkConfigurationArgs.Builder]):
        com.pulumi.azurenative.kusto.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.VirtualNetworkConfigurationArgs.builder
      builder.virtualNetworkConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.kusto.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState Connection State of the Private Endpoint Connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.kusto.inputs.PrivateLinkServiceConnectionStatePropertyArgs.Builder]):
        com.pulumi.azurenative.kusto.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.PrivateLinkServiceConnectionStatePropertyArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.kusto.ReadWriteDatabaseArgs.Builder)
    /**
     * @param keyVaultProperties KeyVault properties for the database encryption.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.kusto.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.kusto.ReadWriteDatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kusto.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.kusto.inputs.LanguageExtensionsListArgs.Builder)
    /**
     * @param value The list of language extensions.
     * @return builder
     */
    inline def value(args: Endofunction[com.pulumi.azurenative.kusto.inputs.LanguageExtensionArgs.Builder]*):
        com.pulumi.azurenative.kusto.inputs.LanguageExtensionsListArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.kusto.inputs.LanguageExtensionArgs.builder
      builder.value(args.map(_(argsBuilder).build)*)
