package org.ukiba.ko_pulumi
package azurenative

object elasticsan_ext:
  extension (builder: com.pulumi.azurenative.elasticsan.ElasticSanArgs.Builder)
    /**
     * @param sku resource sku
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.elasticsan.ElasticSanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.elasticsan.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState Private Link Service Connection State.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.elasticsan.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.elasticsan.VolumeArgs.Builder)
    /**
     * @param creationData State of the operation on the resource.
     * @return builder
     */
    inline def creationData(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.SourceCreationDataArgs.Builder]):
        com.pulumi.azurenative.elasticsan.VolumeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.SourceCreationDataArgs.builder
      builder.creationData(args(argsBuilder).build)

    /**
     * @param managedBy Parent resource information.
     * @return builder
     */
    inline def managedBy(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.ManagedByInfoArgs.Builder]):
        com.pulumi.azurenative.elasticsan.VolumeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.ManagedByInfoArgs.builder
      builder.managedBy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.elasticsan.VolumeGroupArgs.Builder)
    /**
     * @param encryptionProperties Encryption Properties describing Key Vault and Identity information
     * @return builder
     */
    inline def encryptionProperties(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.EncryptionPropertiesArgs.Builder]):
        com.pulumi.azurenative.elasticsan.VolumeGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.EncryptionPropertiesArgs.builder
      builder.encryptionProperties(args(argsBuilder).build)

    /**
     * @param identity The identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.elasticsan.VolumeGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkAcls A collection of rules governing the accessibility from specific network locations.
     * @return builder
     */
    inline def networkAcls(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.NetworkRuleSetArgs.Builder]):
        com.pulumi.azurenative.elasticsan.VolumeGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.NetworkRuleSetArgs.builder
      builder.networkAcls(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.elasticsan.VolumeSnapshotArgs.Builder)
    /**
     * @param creationData Data used when creating a volume snapshot.
     * @return builder
     */
    inline def creationData(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.SnapshotCreationDataArgs.Builder]):
        com.pulumi.azurenative.elasticsan.VolumeSnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.SnapshotCreationDataArgs.builder
      builder.creationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.elasticsan.inputs.EncryptionPropertiesArgs.Builder)
    /**
     * @param encryptionIdentity The identity to be used with service-side encryption at rest.
     * @return builder
     */
    inline def encryptionIdentity(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.EncryptionIdentityArgs.Builder]):
        com.pulumi.azurenative.elasticsan.inputs.EncryptionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.EncryptionIdentityArgs.builder
      builder.encryptionIdentity(args(argsBuilder).build)

    /**
     * @param keyVaultProperties Properties provided by key vault.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.elasticsan.inputs.EncryptionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.elasticsan.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.elasticsan.inputs.NetworkRuleSetArgs.Builder)
    /**
     * @param virtualNetworkRules The list of virtual network rules.
     * @return builder
     */
    inline def virtualNetworkRules(args: Endofunction[com.pulumi.azurenative.elasticsan.inputs.VirtualNetworkRuleArgs.Builder]*):
        com.pulumi.azurenative.elasticsan.inputs.NetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.elasticsan.inputs.VirtualNetworkRuleArgs.builder
      builder.virtualNetworkRules(args.map(_(argsBuilder).build)*)
