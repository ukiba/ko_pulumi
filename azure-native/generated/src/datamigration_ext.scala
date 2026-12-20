package org.ukiba.ko_pulumi
package azurenative

object datamigration_ext:
  extension (builder: com.pulumi.azurenative.datamigration.DatabaseMigrationsMongoToCosmosDbRUMongoArgs.Builder)
    /**
     * @param collectionList List of Mongo Collections to be migrated.
     * @return builder
     */
    inline def collectionList(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MongoMigrationCollectionArgs.Builder]*):
        com.pulumi.azurenative.datamigration.DatabaseMigrationsMongoToCosmosDbRUMongoArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MongoMigrationCollectionArgs.builder
      builder.collectionList(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceMongoConnection Source Mongo connection details.
     * @return builder
     */
    inline def sourceMongoConnection(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MongoConnectionInformationArgs.Builder]):
        com.pulumi.azurenative.datamigration.DatabaseMigrationsMongoToCosmosDbRUMongoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MongoConnectionInformationArgs.builder
      builder.sourceMongoConnection(args(argsBuilder).build)

    /**
     * @param targetMongoConnection Target Cosmos DB Mongo connection details.
     * @return builder
     */
    inline def targetMongoConnection(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MongoConnectionInformationArgs.Builder]):
        com.pulumi.azurenative.datamigration.DatabaseMigrationsMongoToCosmosDbRUMongoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MongoConnectionInformationArgs.builder
      builder.targetMongoConnection(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.DatabaseMigrationsMongoToCosmosDbvCoreMongoArgs.Builder)
    /**
     * @param collectionList List of Mongo Collections to be migrated.
     * @return builder
     */
    inline def collectionList(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MongoMigrationCollectionArgs.Builder]*):
        com.pulumi.azurenative.datamigration.DatabaseMigrationsMongoToCosmosDbvCoreMongoArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MongoMigrationCollectionArgs.builder
      builder.collectionList(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceMongoConnection Source Mongo connection details.
     * @return builder
     */
    inline def sourceMongoConnection(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MongoConnectionInformationArgs.Builder]):
        com.pulumi.azurenative.datamigration.DatabaseMigrationsMongoToCosmosDbvCoreMongoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MongoConnectionInformationArgs.builder
      builder.sourceMongoConnection(args(argsBuilder).build)

    /**
     * @param targetMongoConnection Target Cosmos DB Mongo connection details.
     * @return builder
     */
    inline def targetMongoConnection(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MongoConnectionInformationArgs.Builder]):
        com.pulumi.azurenative.datamigration.DatabaseMigrationsMongoToCosmosDbvCoreMongoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MongoConnectionInformationArgs.builder
      builder.targetMongoConnection(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlDbArgs.Builder)
    /**
     * @param properties Database Migration Resource properties for SQL database.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlDbArgs.Builder]):
        com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlDbArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlDbArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlMiArgs.Builder)
    /**
     * @param properties Database Migration Resource properties for SQL Managed Instance.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlMiArgs.Builder]):
        com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlMiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlMiArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlVmArgs.Builder)
    /**
     * @param properties Database Migration Resource properties for SQL Virtual Machine.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlVmArgs.Builder]):
        com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlVmArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlVmArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.FileArgs.Builder)
    /**
     * @param properties Custom file properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ProjectFilePropertiesArgs.Builder]):
        com.pulumi.azurenative.datamigration.FileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ProjectFilePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.ProjectArgs.Builder)
    /**
     * @param azureAuthenticationInfo Field that defines the Azure active directory application info, used to connect to the target Azure resource
     * @return builder
     */
    inline def azureAuthenticationInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.AzureActiveDirectoryAppArgs.Builder]):
        com.pulumi.azurenative.datamigration.ProjectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.AzureActiveDirectoryAppArgs.builder
      builder.azureAuthenticationInfo(args(argsBuilder).build)

    /**
     * @param databasesInfo List of DatabaseInfo
     * @return builder
     */
    inline def databasesInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.DatabaseInfoArgs.Builder]*):
        com.pulumi.azurenative.datamigration.ProjectArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.DatabaseInfoArgs.builder
      builder.databasesInfo(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datamigration.ServiceArgs.Builder)
    /**
     * @param sku Service SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ServiceSkuArgs.Builder]):
        com.pulumi.azurenative.datamigration.ServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ServiceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.AzureBlobArgs.Builder)
    /**
     * @param identity Identity details for authentication using a Managed Identity.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.AzureBlobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.BackupConfigurationArgs.Builder)
    /**
     * @param sourceLocation Source location of backups.
     * @return builder
     */
    inline def sourceLocation(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SourceLocationArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.BackupConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SourceLocationArgs.builder
      builder.sourceLocation(args(argsBuilder).build)

    /**
     * @param targetLocation Target location for copying backups.
     * @return builder
     */
    inline def targetLocation(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.TargetLocationArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.BackupConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.TargetLocationArgs.builder
      builder.targetLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToMongoDbTaskPropertiesArgs.Builder)
    /**
     * @param input Describes a connection to a MongoDB data source
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MongoDbConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToMongoDbTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MongoDbConnectionInfoArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToSourceMySqlTaskInputArgs.Builder)
    /**
     * @param sourceConnectionInfo Information for connecting to MySQL source
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToSourceMySqlTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToSourceMySqlTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ConnectToSourceMySqlTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToSourceMySqlTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ConnectToSourceMySqlTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToSourceOracleSyncTaskInputArgs.Builder)
    /**
     * @param sourceConnectionInfo Information for connecting to Oracle source
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.OracleConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToSourceOracleSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.OracleConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToSourceOracleSyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ConnectToSourceOracleSyncTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToSourceOracleSyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ConnectToSourceOracleSyncTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToSourcePostgreSqlSyncTaskInputArgs.Builder)
    /**
     * @param sourceConnectionInfo Connection information for source PostgreSQL server
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToSourcePostgreSqlSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToSourcePostgreSqlSyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ConnectToSourcePostgreSqlSyncTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToSourcePostgreSqlSyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ConnectToSourcePostgreSqlSyncTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToSourceSqlServerSyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ConnectToSourceSqlServerTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToSourceSqlServerSyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ConnectToSourceSqlServerTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToSourceSqlServerTaskInputArgs.Builder)
    /**
     * @param sourceConnectionInfo Connection information for Source SQL Server
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToSourceSqlServerTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToSourceSqlServerTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ConnectToSourceSqlServerTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToSourceSqlServerTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ConnectToSourceSqlServerTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToTargetAzureDbForMySqlTaskInputArgs.Builder)
    /**
     * @param sourceConnectionInfo Connection information for source MySQL server
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetAzureDbForMySqlTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Connection information for target Azure Database for MySQL server
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetAzureDbForMySqlTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToTargetAzureDbForMySqlTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ConnectToTargetAzureDbForMySqlTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetAzureDbForMySqlTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ConnectToTargetAzureDbForMySqlTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToTargetAzureDbForPostgreSqlSyncTaskInputArgs.Builder)
    /**
     * @param sourceConnectionInfo Connection information for source PostgreSQL server
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetAzureDbForPostgreSqlSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Connection information for target Azure Database for PostgreSQL server
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetAzureDbForPostgreSqlSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToTargetAzureDbForPostgreSqlSyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ConnectToTargetAzureDbForPostgreSqlSyncTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetAzureDbForPostgreSqlSyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ConnectToTargetAzureDbForPostgreSqlSyncTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToTargetOracleAzureDbForPostgreSqlSyncTaskInputArgs.Builder)
    /**
     * @param targetConnectionInfo Connection information for target Azure Database for PostgreSQL server
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetOracleAzureDbForPostgreSqlSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToTargetOracleAzureDbForPostgreSqlSyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ConnectToTargetOracleAzureDbForPostgreSqlSyncTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetOracleAzureDbForPostgreSqlSyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ConnectToTargetOracleAzureDbForPostgreSqlSyncTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlDbTaskInputArgs.Builder)
    /**
     * @param targetConnectionInfo Connection information for target SQL DB
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlDbTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlDbTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlDbTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlDbTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlDbTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlMISyncTaskInputArgs.Builder)
    /**
     * @param azureApp Azure Active Directory Application the DMS (classic) instance will use to connect to the target instance of Azure SQL Database Managed Instance and the Azure Storage Account
     * @return builder
     */
    inline def azureApp(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.AzureActiveDirectoryAppArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlMISyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.AzureActiveDirectoryAppArgs.builder
      builder.azureApp(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Connection information for Azure SQL Database Managed Instance
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MiSqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlMISyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MiSqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlMISyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlMISyncTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlMISyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlMISyncTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlMITaskInputArgs.Builder)
    /**
     * @param targetConnectionInfo Connection information for target SQL Server
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlMITaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlMITaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlMITaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlMITaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlMITaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlSqlDbSyncTaskInputArgs.Builder)
    /**
     * @param sourceConnectionInfo Connection information for source SQL Server
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlSqlDbSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Connection information for target SQL DB
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlSqlDbSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlSqlDbSyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlSqlDbSyncTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlSqlDbSyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ConnectToTargetSqlSqlDbSyncTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlDbArgs.Builder)
    /**
     * @param sourceSqlConnection Source SQL Server connection details.
     * @return builder
     */
    inline def sourceSqlConnection(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInformationArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlDbArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInformationArgs.builder
      builder.sourceSqlConnection(args(argsBuilder).build)

    /**
     * @param targetSqlConnection Target SQL DB connection details.
     * @return builder
     */
    inline def targetSqlConnection(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInformationArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlDbArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInformationArgs.builder
      builder.targetSqlConnection(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlMiArgs.Builder)
    /**
     * @param backupConfiguration Backup configuration info.
     * @return builder
     */
    inline def backupConfiguration(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.BackupConfigurationArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlMiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.BackupConfigurationArgs.builder
      builder.backupConfiguration(args(argsBuilder).build)

    /**
     * @param offlineConfiguration Offline configuration.
     * @return builder
     */
    inline def offlineConfiguration(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.OfflineConfigurationArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlMiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.OfflineConfigurationArgs.builder
      builder.offlineConfiguration(args(argsBuilder).build)

    /**
     * @param sourceSqlConnection Source SQL Server connection details.
     * @return builder
     */
    inline def sourceSqlConnection(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInformationArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlMiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInformationArgs.builder
      builder.sourceSqlConnection(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlVmArgs.Builder)
    /**
     * @param backupConfiguration Backup configuration info.
     * @return builder
     */
    inline def backupConfiguration(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.BackupConfigurationArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlVmArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.BackupConfigurationArgs.builder
      builder.backupConfiguration(args(argsBuilder).build)

    /**
     * @param offlineConfiguration Offline configuration.
     * @return builder
     */
    inline def offlineConfiguration(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.OfflineConfigurationArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlVmArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.OfflineConfigurationArgs.builder
      builder.offlineConfiguration(args(argsBuilder).build)

    /**
     * @param sourceSqlConnection Source SQL Server connection details.
     * @return builder
     */
    inline def sourceSqlConnection(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInformationArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.DatabaseMigrationPropertiesSqlVmArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInformationArgs.builder
      builder.sourceSqlConnection(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.GetTdeCertificatesSqlTaskInputArgs.Builder)
    /**
     * @param backupFileShare Backup file share information for file share to be used for temporarily storing files.
     * @return builder
     */
    inline def backupFileShare(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.FileShareArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.GetTdeCertificatesSqlTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.FileShareArgs.builder
      builder.backupFileShare(args(argsBuilder).build)

    /**
     * @param connectionInfo Connection information for SQL Server
     * @return builder
     */
    inline def connectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.GetTdeCertificatesSqlTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.connectionInfo(args(argsBuilder).build)

    /**
     * @param selectedCertificates List containing certificate names and corresponding password to use for encrypting the exported certificate.
     * @return builder
     */
    inline def selectedCertificates(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SelectedCertificateInputArgs.Builder]*):
        com.pulumi.azurenative.datamigration.inputs.GetTdeCertificatesSqlTaskInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.SelectedCertificateInputArgs.builder
      builder.selectedCertificates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.GetTdeCertificatesSqlTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetTdeCertificatesSqlTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.GetTdeCertificatesSqlTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetTdeCertificatesSqlTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.GetUserTablesMySqlTaskInputArgs.Builder)
    /**
     * @param connectionInfo Connection information for SQL Server
     * @return builder
     */
    inline def connectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.GetUserTablesMySqlTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.builder
      builder.connectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.GetUserTablesMySqlTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetUserTablesMySqlTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.GetUserTablesMySqlTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetUserTablesMySqlTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.GetUserTablesOracleTaskInputArgs.Builder)
    /**
     * @param connectionInfo Information for connecting to Oracle source
     * @return builder
     */
    inline def connectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.OracleConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.GetUserTablesOracleTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.OracleConnectionInfoArgs.builder
      builder.connectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.GetUserTablesOracleTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetUserTablesOracleTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.GetUserTablesOracleTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetUserTablesOracleTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.GetUserTablesPostgreSqlTaskInputArgs.Builder)
    /**
     * @param connectionInfo Information for connecting to PostgreSQL source
     * @return builder
     */
    inline def connectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.GetUserTablesPostgreSqlTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.builder
      builder.connectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.GetUserTablesPostgreSqlTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetUserTablesPostgreSqlTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.GetUserTablesPostgreSqlTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetUserTablesPostgreSqlTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.GetUserTablesSqlSyncTaskInputArgs.Builder)
    /**
     * @param sourceConnectionInfo Connection information for SQL Server
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.GetUserTablesSqlSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Connection information for SQL DB
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.GetUserTablesSqlSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.GetUserTablesSqlSyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetUserTablesSqlSyncTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.GetUserTablesSqlSyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetUserTablesSqlSyncTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.GetUserTablesSqlTaskInputArgs.Builder)
    /**
     * @param connectionInfo Connection information for SQL Server
     * @return builder
     */
    inline def connectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.GetUserTablesSqlTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.connectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.GetUserTablesSqlTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetUserTablesSqlTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.GetUserTablesSqlTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetUserTablesSqlTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateMongoDbTaskPropertiesArgs.Builder)
    /**
     * @param input Describes how a MongoDB data migration should be performed
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MongoDbMigrationSettingsArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateMongoDbTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MongoDbMigrationSettingsArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlOfflineTaskInputArgs.Builder)
    /**
     * @param selectedDatabases Databases to migrate
     * @return builder
     */
    inline def selectedDatabases(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlOfflineDatabaseInputArgs.Builder]*):
        com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlOfflineTaskInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlOfflineDatabaseInputArgs.builder
      builder.selectedDatabases(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceConnectionInfo Connection information for source MySQL
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlOfflineTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Connection information for target Azure Database for MySQL
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlOfflineTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlOfflineTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlOfflineTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlOfflineTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlOfflineTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlSyncTaskInputArgs.Builder)
    /**
     * @param selectedDatabases Databases to migrate
     * @return builder
     */
    inline def selectedDatabases(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlSyncDatabaseInputArgs.Builder]*):
        com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlSyncTaskInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlSyncDatabaseInputArgs.builder
      builder.selectedDatabases(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceConnectionInfo Connection information for source MySQL
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Connection information for target Azure Database for MySQL
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MySqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlSyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlSyncTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlSyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateMySqlAzureDbForMySqlSyncTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateOracleAzureDbForPostgreSqlSyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateOracleAzureDbPostgreSqlSyncTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateOracleAzureDbForPostgreSqlSyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateOracleAzureDbPostgreSqlSyncTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateOracleAzureDbPostgreSqlSyncTaskInputArgs.Builder)
    /**
     * @param selectedDatabases Databases to migrate
     * @return builder
     */
    inline def selectedDatabases(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateOracleAzureDbPostgreSqlSyncDatabaseInputArgs.Builder]*):
        com.pulumi.azurenative.datamigration.inputs.MigrateOracleAzureDbPostgreSqlSyncTaskInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateOracleAzureDbPostgreSqlSyncDatabaseInputArgs.builder
      builder.selectedDatabases(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceConnectionInfo Connection information for source Oracle
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.OracleConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateOracleAzureDbPostgreSqlSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.OracleConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Connection information for target Azure Database for PostgreSQL
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateOracleAzureDbPostgreSqlSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigratePostgreSqlAzureDbForPostgreSqlSyncDatabaseInputArgs.Builder)
    /**
     * @param selectedTables Tables selected for migration
     * @return builder
     */
    inline def selectedTables(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigratePostgreSqlAzureDbForPostgreSqlSyncDatabaseTableInputArgs.Builder]*):
        com.pulumi.azurenative.datamigration.inputs.MigratePostgreSqlAzureDbForPostgreSqlSyncDatabaseInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigratePostgreSqlAzureDbForPostgreSqlSyncDatabaseTableInputArgs.builder
      builder.selectedTables(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigratePostgreSqlAzureDbForPostgreSqlSyncTaskInputArgs.Builder)
    /**
     * @param selectedDatabases Databases to migrate
     * @return builder
     */
    inline def selectedDatabases(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigratePostgreSqlAzureDbForPostgreSqlSyncDatabaseInputArgs.Builder]*):
        com.pulumi.azurenative.datamigration.inputs.MigratePostgreSqlAzureDbForPostgreSqlSyncTaskInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigratePostgreSqlAzureDbForPostgreSqlSyncDatabaseInputArgs.builder
      builder.selectedDatabases(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceConnectionInfo Connection information for source PostgreSQL
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigratePostgreSqlAzureDbForPostgreSqlSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Connection information for target Azure Database for PostgreSQL
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigratePostgreSqlAzureDbForPostgreSqlSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.PostgreSqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigratePostgreSqlAzureDbForPostgreSqlSyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigratePostgreSqlAzureDbForPostgreSqlSyncTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigratePostgreSqlAzureDbForPostgreSqlSyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigratePostgreSqlAzureDbForPostgreSqlSyncTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbSyncTaskInputArgs.Builder)
    /**
     * @param selectedDatabases Databases to migrate
     * @return builder
     */
    inline def selectedDatabases(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbSyncDatabaseInputArgs.Builder]*):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbSyncTaskInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbSyncDatabaseInputArgs.builder
      builder.selectedDatabases(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceConnectionInfo Information for connecting to source
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Information for connecting to target
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

    /**
     * @param validationOptions Validation options
     * @return builder
     */
    inline def validationOptions(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrationValidationOptionsArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbSyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrationValidationOptionsArgs.builder
      builder.validationOptions(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbSyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbSyncTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbSyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbSyncTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbTaskInputArgs.Builder)
    /**
     * @param selectedDatabases Databases to migrate
     * @return builder
     */
    inline def selectedDatabases(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbDatabaseInputArgs.Builder]*):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbTaskInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbDatabaseInputArgs.builder
      builder.selectedDatabases(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceConnectionInfo Information for connecting to source
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Information for connecting to target
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

    /**
     * @param validationOptions Options for enabling various post migration validations. Available options,
     *  1.) Data Integrity Check: Performs a checksum based comparison on source and target tables after the migration to ensure the correctness of the data.
     *  2.) Schema Validation: Performs a thorough schema comparison between the source and target tables and provides a list of differences between the source and target database, 3.) Query Analysis: Executes a set of queries picked up automatically either from the Query Plan Cache or Query Store and execute them and compares the execution time between the source and target database.
     * @return builder
     */
    inline def validationOptions(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrationValidationOptionsArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrationValidationOptionsArgs.builder
      builder.validationOptions(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMIDatabaseInputArgs.Builder)
    /**
     * @param backupFileShare Backup file share information for backing up this database.
     * @return builder
     */
    inline def backupFileShare(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.FileShareArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMIDatabaseInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.FileShareArgs.builder
      builder.backupFileShare(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMISyncTaskInputArgs.Builder)
    /**
     * @param azureApp Azure Active Directory Application the DMS (classic) instance will use to connect to the target instance of Azure SQL Database Managed Instance and the Azure Storage Account
     * @return builder
     */
    inline def azureApp(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.AzureActiveDirectoryAppArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMISyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.AzureActiveDirectoryAppArgs.builder
      builder.azureApp(args(argsBuilder).build)

    /**
     * @param backupFileShare Backup file share information for all selected databases.
     * @return builder
     */
    inline def backupFileShare(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.FileShareArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMISyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.FileShareArgs.builder
      builder.backupFileShare(args(argsBuilder).build)

    /**
     * @param selectedDatabases Databases to migrate
     * @return builder
     */
    inline def selectedDatabases(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMIDatabaseInputArgs.Builder]*):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMISyncTaskInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMIDatabaseInputArgs.builder
      builder.selectedDatabases(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceConnectionInfo Connection information for source SQL Server
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMISyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Connection information for Azure SQL Database Managed Instance
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MiSqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMISyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MiSqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMISyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMISyncTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMISyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMISyncTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMITaskInputArgs.Builder)
    /**
     * @param backupBlobShare SAS URI of Azure Storage Account Container to be used for storing backup files.
     * @return builder
     */
    inline def backupBlobShare(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.BlobShareArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMITaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.BlobShareArgs.builder
      builder.backupBlobShare(args(argsBuilder).build)

    /**
     * @param backupFileShare Backup file share information for all selected databases.
     * @return builder
     */
    inline def backupFileShare(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.FileShareArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMITaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.FileShareArgs.builder
      builder.backupFileShare(args(argsBuilder).build)

    /**
     * @param selectedDatabases Databases to migrate
     * @return builder
     */
    inline def selectedDatabases(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMIDatabaseInputArgs.Builder]*):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMITaskInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMIDatabaseInputArgs.builder
      builder.selectedDatabases(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceConnectionInfo Information for connecting to source
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMITaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Information for connecting to target
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMITaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMITaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMITaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMITaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMITaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateSsisTaskInputArgs.Builder)
    /**
     * @param sourceConnectionInfo Information for connecting to source
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSsisTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param ssisMigrationInfo SSIS package migration information.
     * @return builder
     */
    inline def ssisMigrationInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SsisMigrationInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSsisTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SsisMigrationInfoArgs.builder
      builder.ssisMigrationInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Information for connecting to target
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSsisTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MigrateSsisTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateSsisTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MigrateSsisTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateSsisTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MongoDbCollectionSettingsArgs.Builder)
    /**
     * @param shardKey Describes a MongoDB shard key
     * @return builder
     */
    inline def shardKey(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MongoDbShardKeySettingArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MongoDbCollectionSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MongoDbShardKeySettingArgs.builder
      builder.shardKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MongoDbDatabaseSettingsArgs.Builder)
    /**
     * @param collections The collections on the source database to migrate to the target. The keys are the unqualified names of the collections.
     * @return builder
     */
    inline def collections(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datamigration.inputs.MongoDbCollectionSettingsArgs.Builder, com.pulumi.azurenative.datamigration.inputs.MongoDbCollectionSettingsArgs]]):
        com.pulumi.azurenative.datamigration.inputs.MongoDbDatabaseSettingsArgs.Builder =
      builder.collections(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datamigration.inputs.MongoDbCollectionSettingsArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MongoDbMigrationSettingsArgs.Builder)
    /**
     * @param databases The databases on the source cluster to migrate to the target. The keys are the names of the databases.
     * @return builder
     */
    inline def databases(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datamigration.inputs.MongoDbDatabaseSettingsArgs.Builder, com.pulumi.azurenative.datamigration.inputs.MongoDbDatabaseSettingsArgs]]):
        com.pulumi.azurenative.datamigration.inputs.MongoDbMigrationSettingsArgs.Builder =
      builder.databases(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datamigration.inputs.MongoDbDatabaseSettingsArgs.builder).build)).asJava)

    /**
     * @param source Settings used to connect to the source cluster
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MongoDbConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MongoDbMigrationSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MongoDbConnectionInfoArgs.builder
      builder.source(args(argsBuilder).build)

    /**
     * @param target Settings used to connect to the target cluster
     * @return builder
     */
    inline def target(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MongoDbConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MongoDbMigrationSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MongoDbConnectionInfoArgs.builder
      builder.target(args(argsBuilder).build)

    /**
     * @param throttling Settings used to limit the resource usage of the migration
     * @return builder
     */
    inline def throttling(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MongoDbThrottlingSettingsArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.MongoDbMigrationSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MongoDbThrottlingSettingsArgs.builder
      builder.throttling(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.MongoDbShardKeySettingArgs.Builder)
    /**
     * @param fields The fields within the shard key
     * @return builder
     */
    inline def fields(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MongoDbShardKeyFieldArgs.Builder]*):
        com.pulumi.azurenative.datamigration.inputs.MongoDbShardKeySettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MongoDbShardKeyFieldArgs.builder
      builder.fields(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.SourceLocationArgs.Builder)
    /**
     * @param azureBlob Source Azure Blob.
     * @return builder
     */
    inline def azureBlob(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.AzureBlobArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.SourceLocationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.AzureBlobArgs.builder
      builder.azureBlob(args(argsBuilder).build)

    /**
     * @param fileShare Source File share.
     * @return builder
     */
    inline def fileShare(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlFileShareArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.SourceLocationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlFileShareArgs.builder
      builder.fileShare(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlDbSyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ValidateSyncMigrationInputSqlServerTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlDbSyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ValidateSyncMigrationInputSqlServerTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMISyncTaskInputArgs.Builder)
    /**
     * @param azureApp Azure Active Directory Application the DMS (classic) instance will use to connect to the target instance of Azure SQL Database Managed Instance and the Azure Storage Account
     * @return builder
     */
    inline def azureApp(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.AzureActiveDirectoryAppArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMISyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.AzureActiveDirectoryAppArgs.builder
      builder.azureApp(args(argsBuilder).build)

    /**
     * @param backupFileShare Backup file share information for all selected databases.
     * @return builder
     */
    inline def backupFileShare(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.FileShareArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMISyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.FileShareArgs.builder
      builder.backupFileShare(args(argsBuilder).build)

    /**
     * @param selectedDatabases Databases to migrate
     * @return builder
     */
    inline def selectedDatabases(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMIDatabaseInputArgs.Builder]*):
        com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMISyncTaskInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMIDatabaseInputArgs.builder
      builder.selectedDatabases(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceConnectionInfo Connection information for source SQL Server
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMISyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Connection information for Azure SQL Database Managed Instance
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MiSqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMISyncTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MiSqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMISyncTaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMISyncTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMISyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMISyncTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMITaskInputArgs.Builder)
    /**
     * @param backupBlobShare SAS URI of Azure Storage Account Container to be used for storing backup files.
     * @return builder
     */
    inline def backupBlobShare(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.BlobShareArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMITaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.BlobShareArgs.builder
      builder.backupBlobShare(args(argsBuilder).build)

    /**
     * @param backupFileShare Backup file share information for all selected databases.
     * @return builder
     */
    inline def backupFileShare(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.FileShareArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMITaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.FileShareArgs.builder
      builder.backupFileShare(args(argsBuilder).build)

    /**
     * @param selectedDatabases Databases to migrate
     * @return builder
     */
    inline def selectedDatabases(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMIDatabaseInputArgs.Builder]*):
        com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMITaskInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlMIDatabaseInputArgs.builder
      builder.selectedDatabases(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceConnectionInfo Information for connecting to source
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMITaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Information for connecting to target
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMITaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMITaskPropertiesArgs.Builder)
    /**
     * @param input Task input
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMITaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMITaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ValidateMigrationInputSqlServerSqlMITaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ValidateMongoDbTaskPropertiesArgs.Builder)
    /**
     * @param input Describes how a MongoDB data migration should be performed
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MongoDbMigrationSettingsArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateMongoDbTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MongoDbMigrationSettingsArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ValidateOracleAzureDbForPostgreSqlSyncTaskPropertiesArgs.Builder)
    /**
     * @param input Input for the task that migrates Oracle databases to Azure Database for PostgreSQL for online migrations
     * @return builder
     */
    inline def input(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateOracleAzureDbPostgreSqlSyncTaskInputArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateOracleAzureDbForPostgreSqlSyncTaskPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateOracleAzureDbPostgreSqlSyncTaskInputArgs.builder
      builder.input(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datamigration.inputs.ValidateSyncMigrationInputSqlServerTaskInputArgs.Builder)
    /**
     * @param selectedDatabases Databases to migrate
     * @return builder
     */
    inline def selectedDatabases(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbSyncDatabaseInputArgs.Builder]*):
        com.pulumi.azurenative.datamigration.inputs.ValidateSyncMigrationInputSqlServerTaskInputArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datamigration.inputs.MigrateSqlServerSqlDbSyncDatabaseInputArgs.builder
      builder.selectedDatabases(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceConnectionInfo Information for connecting to source SQL server
     * @return builder
     */
    inline def sourceConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateSyncMigrationInputSqlServerTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.sourceConnectionInfo(args(argsBuilder).build)

    /**
     * @param targetConnectionInfo Information for connecting to target
     * @return builder
     */
    inline def targetConnectionInfo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.Builder]):
        com.pulumi.azurenative.datamigration.inputs.ValidateSyncMigrationInputSqlServerTaskInputArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.SqlConnectionInfoArgs.builder
      builder.targetConnectionInfo(args(argsBuilder).build)
