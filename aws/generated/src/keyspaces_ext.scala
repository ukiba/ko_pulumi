package org.ukiba.ko_pulumi
package aws

object keyspaces_ext:
  extension (builder: com.pulumi.aws.keyspaces.KeyspaceArgs.Builder)
    /**
     * @param replicationSpecification Replication specification of the keyspace. See below.
     * @return builder
     */
    inline def replicationSpecification(args: Endofunction[com.pulumi.aws.keyspaces.inputs.KeyspaceReplicationSpecificationArgs.Builder]):
        com.pulumi.aws.keyspaces.KeyspaceArgs.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.KeyspaceReplicationSpecificationArgs.builder
      builder.replicationSpecification(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.keyspaces.TableArgs.Builder)
    /**
     * @param capacitySpecification Read/write throughput capacity mode for the table. See `capacitySpecification` below.
     * @return builder
     */
    inline def capacitySpecification(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableCapacitySpecificationArgs.Builder]):
        com.pulumi.aws.keyspaces.TableArgs.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.TableCapacitySpecificationArgs.builder
      builder.capacitySpecification(args(argsBuilder).build)

    /**
     * @param clientSideTimestamps Enables client-side timestamps for the table. By default, the setting is disabled. See `clientSideTimestamps` below.
     * @return builder
     */
    inline def clientSideTimestamps(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableClientSideTimestampsArgs.Builder]):
        com.pulumi.aws.keyspaces.TableArgs.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.TableClientSideTimestampsArgs.builder
      builder.clientSideTimestamps(args(argsBuilder).build)

    /**
     * @param comment Description of the table. See `comment` below.
     * @return builder
     */
    inline def comment(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableCommentArgs.Builder]):
        com.pulumi.aws.keyspaces.TableArgs.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.TableCommentArgs.builder
      builder.comment(args(argsBuilder).build)

    /**
     * @param encryptionSpecification Encryption key management for encryption at rest for the table. More information can be found in the [Developer Guide](https://docs.aws.amazon.com/keyspaces/latest/devguide/EncryptionAtRest.html). See `encryptionSpecification` below.
     * @return builder
     */
    inline def encryptionSpecification(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableEncryptionSpecificationArgs.Builder]):
        com.pulumi.aws.keyspaces.TableArgs.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.TableEncryptionSpecificationArgs.builder
      builder.encryptionSpecification(args(argsBuilder).build)

    /**
     * @param pointInTimeRecovery Enables or disables point-in-time recovery for the table. More information can be found in the [Developer Guide](https://docs.aws.amazon.com/keyspaces/latest/devguide/PointInTimeRecovery.html). See `pointInTimeRecovery` below.
     * @return builder
     */
    inline def pointInTimeRecovery(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TablePointInTimeRecoveryArgs.Builder]):
        com.pulumi.aws.keyspaces.TableArgs.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.TablePointInTimeRecoveryArgs.builder
      builder.pointInTimeRecovery(args(argsBuilder).build)

    /**
     * @param schemaDefinition Schema of the table. See `schemaDefinition` below.
     * @return builder
     */
    inline def schemaDefinition(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionArgs.Builder]):
        com.pulumi.aws.keyspaces.TableArgs.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionArgs.builder
      builder.schemaDefinition(args(argsBuilder).build)

    /**
     * @param ttl Enables Time to Live custom settings for the table. More information can be found in the [Developer Guide](https://docs.aws.amazon.com/keyspaces/latest/devguide/TTL.html). See `ttl` below.
     * @return builder
     */
    inline def ttl(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableTtlArgs.Builder]):
        com.pulumi.aws.keyspaces.TableArgs.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.TableTtlArgs.builder
      builder.ttl(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.keyspaces.inputs.KeyspaceState.Builder)
    /**
     * @param replicationSpecification Replication specification of the keyspace. See below.
     * @return builder
     */
    inline def replicationSpecification(args: Endofunction[com.pulumi.aws.keyspaces.inputs.KeyspaceReplicationSpecificationArgs.Builder]):
        com.pulumi.aws.keyspaces.inputs.KeyspaceState.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.KeyspaceReplicationSpecificationArgs.builder
      builder.replicationSpecification(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionArgs.Builder)
    /**
     * @param clusteringKeys Columns that are part of the clustering key of the table. See `clusteringKey` below.
     * @return builder
     */
    inline def clusteringKeys(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionClusteringKeyArgs.Builder]*):
        com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionClusteringKeyArgs.builder
      builder.clusteringKeys(args.map(_(argsBuilder).build)*)

    /**
     * @param columns Regular columns of the table. See `column` below.
     * @return builder
     */
    inline def columns(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionColumnArgs.Builder]*):
        com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionColumnArgs.builder
      builder.columns(args.map(_(argsBuilder).build)*)

    /**
     * @param partitionKeys Columns that are part of the partition key of the table. See `partitionKey` below.
     * @return builder
     */
    inline def partitionKeys(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionPartitionKeyArgs.Builder]*):
        com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionPartitionKeyArgs.builder
      builder.partitionKeys(args.map(_(argsBuilder).build)*)

    /**
     * @param staticColumns Columns that have been defined as `STATIC`. Static columns store values that are shared by all rows in the same partition. See `staticColumn` below.
     * @return builder
     */
    inline def staticColumns(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionStaticColumnArgs.Builder]*):
        com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionStaticColumnArgs.builder
      builder.staticColumns(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.keyspaces.inputs.TableState.Builder)
    /**
     * @param capacitySpecification Read/write throughput capacity mode for the table. See `capacitySpecification` below.
     * @return builder
     */
    inline def capacitySpecification(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableCapacitySpecificationArgs.Builder]):
        com.pulumi.aws.keyspaces.inputs.TableState.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.TableCapacitySpecificationArgs.builder
      builder.capacitySpecification(args(argsBuilder).build)

    /**
     * @param clientSideTimestamps Enables client-side timestamps for the table. By default, the setting is disabled. See `clientSideTimestamps` below.
     * @return builder
     */
    inline def clientSideTimestamps(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableClientSideTimestampsArgs.Builder]):
        com.pulumi.aws.keyspaces.inputs.TableState.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.TableClientSideTimestampsArgs.builder
      builder.clientSideTimestamps(args(argsBuilder).build)

    /**
     * @param comment Description of the table. See `comment` below.
     * @return builder
     */
    inline def comment(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableCommentArgs.Builder]):
        com.pulumi.aws.keyspaces.inputs.TableState.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.TableCommentArgs.builder
      builder.comment(args(argsBuilder).build)

    /**
     * @param encryptionSpecification Encryption key management for encryption at rest for the table. More information can be found in the [Developer Guide](https://docs.aws.amazon.com/keyspaces/latest/devguide/EncryptionAtRest.html). See `encryptionSpecification` below.
     * @return builder
     */
    inline def encryptionSpecification(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableEncryptionSpecificationArgs.Builder]):
        com.pulumi.aws.keyspaces.inputs.TableState.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.TableEncryptionSpecificationArgs.builder
      builder.encryptionSpecification(args(argsBuilder).build)

    /**
     * @param pointInTimeRecovery Enables or disables point-in-time recovery for the table. More information can be found in the [Developer Guide](https://docs.aws.amazon.com/keyspaces/latest/devguide/PointInTimeRecovery.html). See `pointInTimeRecovery` below.
     * @return builder
     */
    inline def pointInTimeRecovery(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TablePointInTimeRecoveryArgs.Builder]):
        com.pulumi.aws.keyspaces.inputs.TableState.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.TablePointInTimeRecoveryArgs.builder
      builder.pointInTimeRecovery(args(argsBuilder).build)

    /**
     * @param schemaDefinition Schema of the table. See `schemaDefinition` below.
     * @return builder
     */
    inline def schemaDefinition(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionArgs.Builder]):
        com.pulumi.aws.keyspaces.inputs.TableState.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.TableSchemaDefinitionArgs.builder
      builder.schemaDefinition(args(argsBuilder).build)

    /**
     * @param ttl Enables Time to Live custom settings for the table. More information can be found in the [Developer Guide](https://docs.aws.amazon.com/keyspaces/latest/devguide/TTL.html). See `ttl` below.
     * @return builder
     */
    inline def ttl(args: Endofunction[com.pulumi.aws.keyspaces.inputs.TableTtlArgs.Builder]):
        com.pulumi.aws.keyspaces.inputs.TableState.Builder =
      val argsBuilder = com.pulumi.aws.keyspaces.inputs.TableTtlArgs.builder
      builder.ttl(args(argsBuilder).build)
