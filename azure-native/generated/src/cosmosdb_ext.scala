package org.ukiba.ko_pulumi
package azurenative

object cosmosdb_ext:
  extension (builder: com.pulumi.azurenative.cosmosdb.CassandraClusterArgs.Builder)
    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ManagedCassandraManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.CassandraClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ManagedCassandraManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Properties of a managed Cassandra cluster.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ClusterResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.CassandraClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ClusterResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.CassandraDataCenterArgs.Builder)
    /**
     * @param properties Properties of a managed Cassandra data center.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.DataCenterResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.CassandraDataCenterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.DataCenterResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.CassandraResourceCassandraKeyspaceArgs.Builder)
    /**
     * @param options A key-value pair of options to be applied for the request. This corresponds to the headers sent with the request.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.CassandraResourceCassandraKeyspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.builder
      builder.options(args(argsBuilder).build)

    /**
     * @param resource The standard JSON format of a Cassandra keyspace
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CassandraKeyspaceResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.CassandraResourceCassandraKeyspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CassandraKeyspaceResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.CassandraResourceCassandraRoleDefinitionArgs.Builder)
    /**
     * @param permissions The set of operations allowed through this Role Definition.
     * @return builder
     */
    inline def permissions(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.PermissionArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.CassandraResourceCassandraRoleDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.PermissionArgs.builder
      builder.permissions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.CassandraResourceCassandraTableArgs.Builder)
    /**
     * @param options A key-value pair of options to be applied for the request. This corresponds to the headers sent with the request.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.CassandraResourceCassandraTableArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.builder
      builder.options(args(argsBuilder).build)

    /**
     * @param resource The standard JSON format of a Cassandra table
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CassandraTableResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.CassandraResourceCassandraTableArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CassandraTableResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.CassandraResourceCassandraViewArgs.Builder)
    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.CassandraResourceCassandraViewArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param options A key-value pair of options to be applied for the request. This corresponds to the headers sent with the request.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.CassandraResourceCassandraViewArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.builder
      builder.options(args(argsBuilder).build)

    /**
     * @param resource The standard JSON format of a Cassandra view
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CassandraViewResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.CassandraResourceCassandraViewArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CassandraViewResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.DatabaseAccountArgs.Builder)
    /**
     * @param analyticalStorageConfiguration Analytical storage specific properties.
     * @return builder
     */
    inline def analyticalStorageConfiguration(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.AnalyticalStorageConfigurationArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.AnalyticalStorageConfigurationArgs.builder
      builder.analyticalStorageConfiguration(args(argsBuilder).build)

    /**
     * @param apiProperties API specific properties. Currently, supported only for MongoDB API.
     * @return builder
     */
    inline def apiProperties(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ApiPropertiesArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ApiPropertiesArgs.builder
      builder.apiProperties(args(argsBuilder).build)

    /**
     * @param capabilities List of Cosmos DB capabilities for the account
     * @return builder
     */
    inline def capabilities(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CapabilityArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CapabilityArgs.builder
      builder.capabilities(args.map(_(argsBuilder).build)*)

    /**
     * @param capacity The object that represents all properties related to capacity enforcement on an account.
     * @return builder
     */
    inline def capacity(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CapacityArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CapacityArgs.builder
      builder.capacity(args(argsBuilder).build)

    /**
     * @param consistencyPolicy The consistency policy for the Cosmos DB account.
     * @return builder
     */
    inline def consistencyPolicy(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ConsistencyPolicyArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ConsistencyPolicyArgs.builder
      builder.consistencyPolicy(args(argsBuilder).build)

    /**
     * @param cors The CORS policy for the Cosmos DB database account.
     * @return builder
     */
    inline def cors(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CorsPolicyArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CorsPolicyArgs.builder
      builder.cors(args.map(_(argsBuilder).build)*)

    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param ipRules List of IpRules.
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.IpAddressOrRangeArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.IpAddressOrRangeArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

    /**
     * @param locations An array that contains the georeplication locations enabled for the Cosmos DB account.
     * @return builder
     */
    inline def locations(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.LocationArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.LocationArgs.builder
      builder.locations(args.map(_(argsBuilder).build)*)

    /**
     * @param restoreParameters Parameters to indicate the information about the restore.
     * @return builder
     */
    inline def restoreParameters(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.RestoreParametersArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.RestoreParametersArgs.builder
      builder.restoreParameters(args(argsBuilder).build)

    /**
     * @param virtualNetworkRules List of Virtual Network ACL rules configured for the Cosmos DB account.
     * @return builder
     */
    inline def virtualNetworkRules(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.VirtualNetworkRuleArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.VirtualNetworkRuleArgs.builder
      builder.virtualNetworkRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.DatabaseAccountCassandraKeyspaceArgs.Builder)
    /**
     * @param resource The standard JSON format of a Cassandra keyspace
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CassandraKeyspaceResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountCassandraKeyspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CassandraKeyspaceResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.DatabaseAccountCassandraTableArgs.Builder)
    /**
     * @param resource The standard JSON format of a Cassandra table
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CassandraTableResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountCassandraTableArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CassandraTableResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.DatabaseAccountGremlinDatabaseArgs.Builder)
    /**
     * @param resource The standard JSON format of a Gremlin database
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.GremlinDatabaseResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountGremlinDatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.GremlinDatabaseResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.DatabaseAccountGremlinGraphArgs.Builder)
    /**
     * @param resource The standard JSON format of a Gremlin graph
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.GremlinGraphResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountGremlinGraphArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.GremlinGraphResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.DatabaseAccountMongoDBCollectionArgs.Builder)
    /**
     * @param resource The standard JSON format of a MongoDB collection
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.MongoDBCollectionResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountMongoDBCollectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.MongoDBCollectionResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.DatabaseAccountMongoDBDatabaseArgs.Builder)
    /**
     * @param resource The standard JSON format of a MongoDB database
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.MongoDBDatabaseResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountMongoDBDatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.MongoDBDatabaseResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.DatabaseAccountSqlContainerArgs.Builder)
    /**
     * @param resource The standard JSON format of a container
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.SqlContainerResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountSqlContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.SqlContainerResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.DatabaseAccountSqlDatabaseArgs.Builder)
    /**
     * @param resource The standard JSON format of a SQL database
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.SqlDatabaseResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountSqlDatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.SqlDatabaseResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.DatabaseAccountTableArgs.Builder)
    /**
     * @param resource The standard JSON format of a Table
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.TableResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.DatabaseAccountTableArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.TableResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.FleetspaceAccountArgs.Builder)
    /**
     * @param globalDatabaseAccountProperties Configuration for fleetspace Account in the fleetspace.
     * @return builder
     */
    inline def globalDatabaseAccountProperties(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.FleetspaceAccountPropertiesGlobalDatabaseAccountPropertiesArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.FleetspaceAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.FleetspaceAccountPropertiesGlobalDatabaseAccountPropertiesArgs.builder
      builder.globalDatabaseAccountProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.FleetspaceArgs.Builder)
    /**
     * @param throughputPoolConfiguration Configuration for throughput pool in the fleetspace.
     * @return builder
     */
    inline def throughputPoolConfiguration(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.FleetspacePropertiesThroughputPoolConfigurationArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.FleetspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.FleetspacePropertiesThroughputPoolConfigurationArgs.builder
      builder.throughputPoolConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.GarnetClusterArgs.Builder)
    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ManagedCassandraManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.GarnetClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ManagedCassandraManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.GarnetClusterResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.GarnetClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.GarnetClusterResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.GraphResourceGraphArgs.Builder)
    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.GraphResourceGraphArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param options A key-value pair of options to be applied for the request. This corresponds to the headers sent with the request.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.GraphResourceGraphArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.builder
      builder.options(args(argsBuilder).build)

    /**
     * @param resource The standard JSON format of a Graph resource
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.GraphResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.GraphResourceGraphArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.GraphResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.GremlinResourceGremlinDatabaseArgs.Builder)
    /**
     * @param options A key-value pair of options to be applied for the request. This corresponds to the headers sent with the request.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.GremlinResourceGremlinDatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.builder
      builder.options(args(argsBuilder).build)

    /**
     * @param resource The standard JSON format of a Gremlin database
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.GremlinDatabaseResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.GremlinResourceGremlinDatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.GremlinDatabaseResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.GremlinResourceGremlinGraphArgs.Builder)
    /**
     * @param options A key-value pair of options to be applied for the request. This corresponds to the headers sent with the request.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.GremlinResourceGremlinGraphArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.builder
      builder.options(args(argsBuilder).build)

    /**
     * @param resource The standard JSON format of a Gremlin graph
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.GremlinGraphResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.GremlinResourceGremlinGraphArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.GremlinGraphResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.GremlinResourceGremlinRoleDefinitionArgs.Builder)
    /**
     * @param permissions The set of operations allowed through this Role Definition.
     * @return builder
     */
    inline def permissions(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.PermissionArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.GremlinResourceGremlinRoleDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.PermissionArgs.builder
      builder.permissions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.MongoClusterArgs.Builder)
    /**
     * @param nodeGroupSpecs The list of node group specs in the cluster.
     * @return builder
     */
    inline def nodeGroupSpecs(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.NodeGroupSpecArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.MongoClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.NodeGroupSpecArgs.builder
      builder.nodeGroupSpecs(args.map(_(argsBuilder).build)*)

    /**
     * @param restoreParameters Parameters used for restore operations
     * @return builder
     */
    inline def restoreParameters(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.MongoClusterRestoreParametersArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.MongoClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.MongoClusterRestoreParametersArgs.builder
      builder.restoreParameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.MongoDBResourceMongoDBCollectionArgs.Builder)
    /**
     * @param options A key-value pair of options to be applied for the request. This corresponds to the headers sent with the request.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.MongoDBResourceMongoDBCollectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.builder
      builder.options(args(argsBuilder).build)

    /**
     * @param resource The standard JSON format of a MongoDB collection
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.MongoDBCollectionResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.MongoDBResourceMongoDBCollectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.MongoDBCollectionResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.MongoDBResourceMongoDBDatabaseArgs.Builder)
    /**
     * @param options A key-value pair of options to be applied for the request. This corresponds to the headers sent with the request.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.MongoDBResourceMongoDBDatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.builder
      builder.options(args(argsBuilder).build)

    /**
     * @param resource The standard JSON format of a MongoDB database
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.MongoDBDatabaseResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.MongoDBResourceMongoDBDatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.MongoDBDatabaseResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.MongoDBResourceMongoRoleDefinitionArgs.Builder)
    /**
     * @param privileges A set of privileges contained by the Role Definition. This will allow application of this Role Definition on the entire database account or any underlying Database / Collection. Scopes higher than Database are not enforceable as privilege.
     * @return builder
     */
    inline def privileges(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.PrivilegeArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.MongoDBResourceMongoRoleDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.PrivilegeArgs.builder
      builder.privileges(args.map(_(argsBuilder).build)*)

    /**
     * @param roles The set of roles inherited by this Role Definition.
     * @return builder
     */
    inline def roles(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.RoleArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.MongoDBResourceMongoRoleDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.RoleArgs.builder
      builder.roles(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.MongoDBResourceMongoUserDefinitionArgs.Builder)
    /**
     * @param roles The set of roles inherited by the User Definition.
     * @return builder
     */
    inline def roles(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.RoleArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.MongoDBResourceMongoUserDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.RoleArgs.builder
      builder.roles(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.MongoMIResourceMongoMIRoleDefinitionArgs.Builder)
    /**
     * @param permissions The set of operations allowed through this Role Definition.
     * @return builder
     */
    inline def permissions(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.PermissionArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.MongoMIResourceMongoMIRoleDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.PermissionArgs.builder
      builder.permissions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint Private endpoint which the connection belongs to.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.PrivateEndpointPropertyArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.PrivateEndpointPropertyArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Connection State of the Private Endpoint Connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.PrivateLinkServiceConnectionStatePropertyArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.PrivateLinkServiceConnectionStatePropertyArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.SqlResourceSqlContainerArgs.Builder)
    /**
     * @param options A key-value pair of options to be applied for the request. This corresponds to the headers sent with the request.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.SqlResourceSqlContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.builder
      builder.options(args(argsBuilder).build)

    /**
     * @param resource The standard JSON format of a container
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.SqlContainerResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.SqlResourceSqlContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.SqlContainerResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.SqlResourceSqlDatabaseArgs.Builder)
    /**
     * @param options A key-value pair of options to be applied for the request. This corresponds to the headers sent with the request.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.SqlResourceSqlDatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.builder
      builder.options(args(argsBuilder).build)

    /**
     * @param resource The standard JSON format of a SQL database
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.SqlDatabaseResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.SqlResourceSqlDatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.SqlDatabaseResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.SqlResourceSqlRoleDefinitionArgs.Builder)
    /**
     * @param permissions The set of operations allowed through this Role Definition.
     * @return builder
     */
    inline def permissions(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.PermissionArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.SqlResourceSqlRoleDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.PermissionArgs.builder
      builder.permissions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.SqlResourceSqlStoredProcedureArgs.Builder)
    /**
     * @param options A key-value pair of options to be applied for the request. This corresponds to the headers sent with the request.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.SqlResourceSqlStoredProcedureArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.builder
      builder.options(args(argsBuilder).build)

    /**
     * @param resource The standard JSON format of a storedProcedure
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.SqlStoredProcedureResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.SqlResourceSqlStoredProcedureArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.SqlStoredProcedureResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.SqlResourceSqlTriggerArgs.Builder)
    /**
     * @param options A key-value pair of options to be applied for the request. This corresponds to the headers sent with the request.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.SqlResourceSqlTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.builder
      builder.options(args(argsBuilder).build)

    /**
     * @param resource The standard JSON format of a trigger
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.SqlTriggerResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.SqlResourceSqlTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.SqlTriggerResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.SqlResourceSqlUserDefinedFunctionArgs.Builder)
    /**
     * @param options A key-value pair of options to be applied for the request. This corresponds to the headers sent with the request.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.SqlResourceSqlUserDefinedFunctionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.builder
      builder.options(args(argsBuilder).build)

    /**
     * @param resource The standard JSON format of a userDefinedFunction
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.SqlUserDefinedFunctionResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.SqlResourceSqlUserDefinedFunctionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.SqlUserDefinedFunctionResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.TableResourceTableArgs.Builder)
    /**
     * @param options A key-value pair of options to be applied for the request. This corresponds to the headers sent with the request.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.TableResourceTableArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.builder
      builder.options(args(argsBuilder).build)

    /**
     * @param resource The standard JSON format of a Table
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.TableResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.TableResourceTableArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.TableResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.TableResourceTableRoleDefinitionArgs.Builder)
    /**
     * @param permissions The set of operations allowed through this Role Definition.
     * @return builder
     */
    inline def permissions(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.PermissionArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.TableResourceTableRoleDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.PermissionArgs.builder
      builder.permissions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.AuthenticationMethodLdapPropertiesArgs.Builder)
    inline def serverCertificates(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CertificateArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.AuthenticationMethodLdapPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CertificateArgs.builder
      builder.serverCertificates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.CassandraSchemaArgs.Builder)
    /**
     * @param clusterKeys List of cluster key.
     * @return builder
     */
    inline def clusterKeys(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ClusterKeyArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.CassandraSchemaArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ClusterKeyArgs.builder
      builder.clusterKeys(args.map(_(argsBuilder).build)*)

    /**
     * @param columns List of Cassandra table columns.
     * @return builder
     */
    inline def columns(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ColumnArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.CassandraSchemaArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ColumnArgs.builder
      builder.columns(args.map(_(argsBuilder).build)*)

    /**
     * @param partitionKeys List of partition key.
     * @return builder
     */
    inline def partitionKeys(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CassandraPartitionKeyArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.CassandraSchemaArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CassandraPartitionKeyArgs.builder
      builder.partitionKeys(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.CassandraTableResourceArgs.Builder)
    /**
     * @param schema Schema of the Cosmos DB Cassandra table
     * @return builder
     */
    inline def schema(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CassandraSchemaArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.CassandraTableResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CassandraSchemaArgs.builder
      builder.schema(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.ClientEncryptionPolicyArgs.Builder)
    /**
     * @param includedPaths Paths of the item that need encryption along with path-specific settings.
     * @return builder
     */
    inline def includedPaths(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ClientEncryptionIncludedPathArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.ClientEncryptionPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ClientEncryptionIncludedPathArgs.builder
      builder.includedPaths(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.ClusterResourcePropertiesArgs.Builder)
    /**
     * @param clientCertificates List of TLS certificates used to authorize clients connecting to the cluster. All connections are TLS encrypted whether clientCertificates is set or not, but if clientCertificates is set, the managed Cassandra cluster will reject all connections not bearing a TLS client certificate that can be validated from one or more of the public certificates in this property.
     * @return builder
     */
    inline def clientCertificates(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CertificateArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.ClusterResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CertificateArgs.builder
      builder.clientCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param externalGossipCertificates List of TLS certificates used to authorize gossip from unmanaged data centers. The TLS certificates of all nodes in unmanaged data centers must be verifiable using one of the certificates provided in this property.
     * @return builder
     */
    inline def externalGossipCertificates(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CertificateArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.ClusterResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CertificateArgs.builder
      builder.externalGossipCertificates(args.map(_(argsBuilder).build)*)

    /**
     * @param externalSeedNodes List of IP addresses of seed nodes in unmanaged data centers. These will be added to the seed node lists of all managed nodes.
     * @return builder
     */
    inline def externalSeedNodes(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.SeedNodeArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.ClusterResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.SeedNodeArgs.builder
      builder.externalSeedNodes(args.map(_(argsBuilder).build)*)

    /**
     * @param prometheusEndpoint Hostname or IP address where the Prometheus endpoint containing data about the managed Cassandra nodes can be reached.
     * @return builder
     */
    inline def prometheusEndpoint(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.SeedNodeArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.ClusterResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.SeedNodeArgs.builder
      builder.prometheusEndpoint(args(argsBuilder).build)

    /**
     * @param provisionError Error related to resource provisioning.
     * @return builder
     */
    inline def provisionError(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CassandraErrorArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.ClusterResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CassandraErrorArgs.builder
      builder.provisionError(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.ContinuousModeBackupPolicyArgs.Builder)
    /**
     * @param continuousModeProperties Configuration values for continuous mode backup
     * @return builder
     */
    inline def continuousModeProperties(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ContinuousModePropertiesArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.ContinuousModeBackupPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ContinuousModePropertiesArgs.builder
      builder.continuousModeProperties(args(argsBuilder).build)

    /**
     * @param migrationState The object representing the state of the migration between the backup policies.
     * @return builder
     */
    inline def migrationState(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.BackupPolicyMigrationStateArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.ContinuousModeBackupPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.BackupPolicyMigrationStateArgs.builder
      builder.migrationState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder)
    /**
     * @param autoscaleSettings Specifies the Autoscale settings. Note: Either throughput or autoscaleSettings is required, but not both.
     * @return builder
     */
    inline def autoscaleSettings(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.AutoscaleSettingsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.CreateUpdateOptionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.AutoscaleSettingsArgs.builder
      builder.autoscaleSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.DataCenterResourcePropertiesArgs.Builder)
    /**
     * @param authenticationMethodLdapProperties Ldap authentication method properties. This feature is in preview.
     * @return builder
     */
    inline def authenticationMethodLdapProperties(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.AuthenticationMethodLdapPropertiesArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.DataCenterResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.AuthenticationMethodLdapPropertiesArgs.builder
      builder.authenticationMethodLdapProperties(args(argsBuilder).build)

    /**
     * @param provisionError Error related to resource provisioning.
     * @return builder
     */
    inline def provisionError(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.CassandraErrorArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.DataCenterResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.CassandraErrorArgs.builder
      builder.provisionError(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.FullTextPolicyArgs.Builder)
    /**
     * @param fullTextPaths List of FullText Paths
     * @return builder
     */
    inline def fullTextPaths(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.FullTextPathArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.FullTextPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.FullTextPathArgs.builder
      builder.fullTextPaths(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.GremlinDatabaseResourceArgs.Builder)
    /**
     * @param restoreParameters Parameters to indicate the information about the restore
     * @return builder
     */
    inline def restoreParameters(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ResourceRestoreParametersArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.GremlinDatabaseResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ResourceRestoreParametersArgs.builder
      builder.restoreParameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.GremlinGraphResourceArgs.Builder)
    /**
     * @param conflictResolutionPolicy The conflict resolution policy for the graph.
     * @return builder
     */
    inline def conflictResolutionPolicy(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ConflictResolutionPolicyArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.GremlinGraphResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ConflictResolutionPolicyArgs.builder
      builder.conflictResolutionPolicy(args(argsBuilder).build)

    /**
     * @param indexingPolicy The configuration of the indexing policy. By default, the indexing is automatic for all document paths within the graph
     * @return builder
     */
    inline def indexingPolicy(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.IndexingPolicyArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.GremlinGraphResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.IndexingPolicyArgs.builder
      builder.indexingPolicy(args(argsBuilder).build)

    /**
     * @param partitionKey The configuration of the partition key to be used for partitioning data into multiple partitions
     * @return builder
     */
    inline def partitionKey(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ContainerPartitionKeyArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.GremlinGraphResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ContainerPartitionKeyArgs.builder
      builder.partitionKey(args(argsBuilder).build)

    /**
     * @param restoreParameters Parameters to indicate the information about the restore
     * @return builder
     */
    inline def restoreParameters(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ResourceRestoreParametersArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.GremlinGraphResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ResourceRestoreParametersArgs.builder
      builder.restoreParameters(args(argsBuilder).build)

    /**
     * @param uniqueKeyPolicy The unique key policy configuration for specifying uniqueness constraints on documents in the collection in the Azure Cosmos DB service.
     * @return builder
     */
    inline def uniqueKeyPolicy(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.UniqueKeyPolicyArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.GremlinGraphResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.UniqueKeyPolicyArgs.builder
      builder.uniqueKeyPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.IncludedPathArgs.Builder)
    /**
     * @param indexes List of indexes for this path
     * @return builder
     */
    inline def indexes(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.IndexesArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.IncludedPathArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.IndexesArgs.builder
      builder.indexes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.IndexingPolicyArgs.Builder)
    /**
     * @param excludedPaths List of paths to exclude from indexing
     * @return builder
     */
    inline def excludedPaths(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ExcludedPathArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.IndexingPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ExcludedPathArgs.builder
      builder.excludedPaths(args.map(_(argsBuilder).build)*)

    /**
     * @param fullTextIndexes List of paths to include in the full text indexing
     * @return builder
     */
    inline def fullTextIndexes(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.FullTextIndexPathArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.IndexingPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.FullTextIndexPathArgs.builder
      builder.fullTextIndexes(args.map(_(argsBuilder).build)*)

    /**
     * @param includedPaths List of paths to include in the indexing
     * @return builder
     */
    inline def includedPaths(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.IncludedPathArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.IndexingPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.IncludedPathArgs.builder
      builder.includedPaths(args.map(_(argsBuilder).build)*)

    /**
     * @param spatialIndexes List of spatial specifics
     * @return builder
     */
    inline def spatialIndexes(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.SpatialSpecArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.IndexingPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.SpatialSpecArgs.builder
      builder.spatialIndexes(args.map(_(argsBuilder).build)*)

    /**
     * @param vectorIndexes List of paths to include in the vector indexing
     * @return builder
     */
    inline def vectorIndexes(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.VectorIndexArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.IndexingPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.VectorIndexArgs.builder
      builder.vectorIndexes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.MongoDBCollectionResourceArgs.Builder)
    /**
     * @param indexes List of index keys
     * @return builder
     */
    inline def indexes(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.MongoIndexArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.MongoDBCollectionResourceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.MongoIndexArgs.builder
      builder.indexes(args.map(_(argsBuilder).build)*)

    /**
     * @param restoreParameters Parameters to indicate the information about the restore
     * @return builder
     */
    inline def restoreParameters(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ResourceRestoreParametersArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.MongoDBCollectionResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ResourceRestoreParametersArgs.builder
      builder.restoreParameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.MongoDBDatabaseResourceArgs.Builder)
    /**
     * @param restoreParameters Parameters to indicate the information about the restore
     * @return builder
     */
    inline def restoreParameters(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ResourceRestoreParametersArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.MongoDBDatabaseResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ResourceRestoreParametersArgs.builder
      builder.restoreParameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.MongoIndexArgs.Builder)
    /**
     * @param key Cosmos DB MongoDB collection index keys
     * @return builder
     */
    inline def key(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.MongoIndexKeysArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.MongoIndexArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.MongoIndexKeysArgs.builder
      builder.key(args(argsBuilder).build)

    /**
     * @param options Cosmos DB MongoDB collection index key options
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.MongoIndexOptionsArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.MongoIndexArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.MongoIndexOptionsArgs.builder
      builder.options(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.PeriodicModeBackupPolicyArgs.Builder)
    /**
     * @param migrationState The object representing the state of the migration between the backup policies.
     * @return builder
     */
    inline def migrationState(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.BackupPolicyMigrationStateArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.PeriodicModeBackupPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.BackupPolicyMigrationStateArgs.builder
      builder.migrationState(args(argsBuilder).build)

    /**
     * @param periodicModeProperties Configuration values for periodic mode backup
     * @return builder
     */
    inline def periodicModeProperties(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.PeriodicModePropertiesArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.PeriodicModeBackupPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.PeriodicModePropertiesArgs.builder
      builder.periodicModeProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.PrivilegeArgs.Builder)
    /**
     * @param resource An Azure Cosmos DB Mongo DB Resource.
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.PrivilegeResourceArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.PrivilegeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.PrivilegeResourceArgs.builder
      builder.resource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.RestoreParametersArgs.Builder)
    /**
     * @param databasesToRestore List of specific databases available for restore.
     * @return builder
     */
    inline def databasesToRestore(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.DatabaseRestoreResourceArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.RestoreParametersArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.DatabaseRestoreResourceArgs.builder
      builder.databasesToRestore(args.map(_(argsBuilder).build)*)

    /**
     * @param gremlinDatabasesToRestore List of specific gremlin databases available for restore.
     * @return builder
     */
    inline def gremlinDatabasesToRestore(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.GremlinDatabaseRestoreResourceArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.RestoreParametersArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.GremlinDatabaseRestoreResourceArgs.builder
      builder.gremlinDatabasesToRestore(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.SqlContainerResourceArgs.Builder)
    /**
     * @param clientEncryptionPolicy The client encryption policy for the container.
     * @return builder
     */
    inline def clientEncryptionPolicy(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ClientEncryptionPolicyArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.SqlContainerResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ClientEncryptionPolicyArgs.builder
      builder.clientEncryptionPolicy(args(argsBuilder).build)

    /**
     * @param computedProperties List of computed properties
     * @return builder
     */
    inline def computedProperties(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ComputedPropertyArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.SqlContainerResourceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ComputedPropertyArgs.builder
      builder.computedProperties(args.map(_(argsBuilder).build)*)

    /**
     * @param conflictResolutionPolicy The conflict resolution policy for the container.
     * @return builder
     */
    inline def conflictResolutionPolicy(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ConflictResolutionPolicyArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.SqlContainerResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ConflictResolutionPolicyArgs.builder
      builder.conflictResolutionPolicy(args(argsBuilder).build)

    /**
     * @param fullTextPolicy The FullText policy for the container.
     * @return builder
     */
    inline def fullTextPolicy(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.FullTextPolicyArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.SqlContainerResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.FullTextPolicyArgs.builder
      builder.fullTextPolicy(args(argsBuilder).build)

    /**
     * @param indexingPolicy The configuration of the indexing policy. By default, the indexing is automatic for all document paths within the container
     * @return builder
     */
    inline def indexingPolicy(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.IndexingPolicyArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.SqlContainerResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.IndexingPolicyArgs.builder
      builder.indexingPolicy(args(argsBuilder).build)

    /**
     * @param partitionKey The configuration of the partition key to be used for partitioning data into multiple partitions
     * @return builder
     */
    inline def partitionKey(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ContainerPartitionKeyArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.SqlContainerResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ContainerPartitionKeyArgs.builder
      builder.partitionKey(args(argsBuilder).build)

    /**
     * @param restoreParameters Parameters to indicate the information about the restore
     * @return builder
     */
    inline def restoreParameters(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ResourceRestoreParametersArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.SqlContainerResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ResourceRestoreParametersArgs.builder
      builder.restoreParameters(args(argsBuilder).build)

    /**
     * @param uniqueKeyPolicy The unique key policy configuration for specifying uniqueness constraints on documents in the collection in the Azure Cosmos DB service.
     * @return builder
     */
    inline def uniqueKeyPolicy(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.UniqueKeyPolicyArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.SqlContainerResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.UniqueKeyPolicyArgs.builder
      builder.uniqueKeyPolicy(args(argsBuilder).build)

    /**
     * @param vectorEmbeddingPolicy The vector embedding policy for the container.
     * @return builder
     */
    inline def vectorEmbeddingPolicy(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.VectorEmbeddingPolicyArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.SqlContainerResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.VectorEmbeddingPolicyArgs.builder
      builder.vectorEmbeddingPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.SqlDatabaseResourceArgs.Builder)
    /**
     * @param restoreParameters Parameters to indicate the information about the restore
     * @return builder
     */
    inline def restoreParameters(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ResourceRestoreParametersArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.SqlDatabaseResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ResourceRestoreParametersArgs.builder
      builder.restoreParameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.TableResourceArgs.Builder)
    /**
     * @param restoreParameters Parameters to indicate the information about the restore
     * @return builder
     */
    inline def restoreParameters(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.ResourceRestoreParametersArgs.Builder]):
        com.pulumi.azurenative.cosmosdb.inputs.TableResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.ResourceRestoreParametersArgs.builder
      builder.restoreParameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.UniqueKeyPolicyArgs.Builder)
    /**
     * @param uniqueKeys List of unique keys on that enforces uniqueness constraint on documents in the collection in the Azure Cosmos DB service.
     * @return builder
     */
    inline def uniqueKeys(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.UniqueKeyArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.UniqueKeyPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.UniqueKeyArgs.builder
      builder.uniqueKeys(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cosmosdb.inputs.VectorEmbeddingPolicyArgs.Builder)
    /**
     * @param vectorEmbeddings List of vector embeddings
     * @return builder
     */
    inline def vectorEmbeddings(args: Endofunction[com.pulumi.azurenative.cosmosdb.inputs.VectorEmbeddingArgs.Builder]*):
        com.pulumi.azurenative.cosmosdb.inputs.VectorEmbeddingPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cosmosdb.inputs.VectorEmbeddingArgs.builder
      builder.vectorEmbeddings(args.map(_(argsBuilder).build)*)
