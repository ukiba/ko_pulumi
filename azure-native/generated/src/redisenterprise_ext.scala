package org.ukiba.ko_pulumi
package azurenative

object redisenterprise_ext:
  extension (builder: com.pulumi.azurenative.redisenterprise.AccessPolicyAssignmentArgs.Builder)
    /**
     * @param user The user associated with the access policy.
     * @return builder
     */
    inline def user(args: Endofunction[com.pulumi.azurenative.redisenterprise.inputs.AccessPolicyAssignmentPropertiesUserArgs.Builder]):
        com.pulumi.azurenative.redisenterprise.AccessPolicyAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redisenterprise.inputs.AccessPolicyAssignmentPropertiesUserArgs.builder
      builder.user(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.redisenterprise.DatabaseArgs.Builder)
    /**
     * @param geoReplication Optional set of properties to configure geo replication for this database.
     * @return builder
     */
    inline def geoReplication(args: Endofunction[com.pulumi.azurenative.redisenterprise.inputs.DatabasePropertiesGeoReplicationArgs.Builder]):
        com.pulumi.azurenative.redisenterprise.DatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redisenterprise.inputs.DatabasePropertiesGeoReplicationArgs.builder
      builder.geoReplication(args(argsBuilder).build)

    /**
     * @param modules Optional set of redis modules to enable in this database - modules can only be added at creation time.
     * @return builder
     */
    inline def modules(args: Endofunction[com.pulumi.azurenative.redisenterprise.inputs.ModuleArgs.Builder]*):
        com.pulumi.azurenative.redisenterprise.DatabaseArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.redisenterprise.inputs.ModuleArgs.builder
      builder.modules(args.map(_(argsBuilder).build)*)

    /**
     * @param persistence Persistence settings
     * @return builder
     */
    inline def persistence(args: Endofunction[com.pulumi.azurenative.redisenterprise.inputs.PersistenceArgs.Builder]):
        com.pulumi.azurenative.redisenterprise.DatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redisenterprise.inputs.PersistenceArgs.builder
      builder.persistence(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.redisenterprise.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.redisenterprise.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.redisenterprise.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redisenterprise.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.redisenterprise.RedisEnterpriseArgs.Builder)
    /**
     * @param encryption Encryption-at-rest configuration for the cluster.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.redisenterprise.inputs.ClusterPropertiesEncryptionArgs.Builder]):
        com.pulumi.azurenative.redisenterprise.RedisEnterpriseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redisenterprise.inputs.ClusterPropertiesEncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity The identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.redisenterprise.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.redisenterprise.RedisEnterpriseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redisenterprise.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku The SKU to create, which affects price, performance, and features.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.redisenterprise.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.redisenterprise.RedisEnterpriseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redisenterprise.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.redisenterprise.inputs.ClusterPropertiesCustomerManagedKeyEncryptionArgs.Builder)
    /**
     * @param keyEncryptionKeyIdentity All identity configuration for Customer-managed key settings defining which identity should be used to auth to Key Vault.
     * @return builder
     */
    inline def keyEncryptionKeyIdentity(args: Endofunction[com.pulumi.azurenative.redisenterprise.inputs.ClusterPropertiesKeyEncryptionKeyIdentityArgs.Builder]):
        com.pulumi.azurenative.redisenterprise.inputs.ClusterPropertiesCustomerManagedKeyEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redisenterprise.inputs.ClusterPropertiesKeyEncryptionKeyIdentityArgs.builder
      builder.keyEncryptionKeyIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.redisenterprise.inputs.ClusterPropertiesEncryptionArgs.Builder)
    /**
     * @param customerManagedKeyEncryption All Customer-managed key encryption properties for the resource. Set this to an empty object to use Microsoft-managed key encryption.
     * @return builder
     */
    inline def customerManagedKeyEncryption(args: Endofunction[com.pulumi.azurenative.redisenterprise.inputs.ClusterPropertiesCustomerManagedKeyEncryptionArgs.Builder]):
        com.pulumi.azurenative.redisenterprise.inputs.ClusterPropertiesEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redisenterprise.inputs.ClusterPropertiesCustomerManagedKeyEncryptionArgs.builder
      builder.customerManagedKeyEncryption(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.redisenterprise.inputs.DatabasePropertiesGeoReplicationArgs.Builder)
    /**
     * @param linkedDatabases List of database resources to link with this database
     * @return builder
     */
    inline def linkedDatabases(args: Endofunction[com.pulumi.azurenative.redisenterprise.inputs.LinkedDatabaseArgs.Builder]*):
        com.pulumi.azurenative.redisenterprise.inputs.DatabasePropertiesGeoReplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.redisenterprise.inputs.LinkedDatabaseArgs.builder
      builder.linkedDatabases(args.map(_(argsBuilder).build)*)
