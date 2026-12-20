package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object datamigration:
  /**
   * Database Migration Resource for Mongo to CosmosDb.
   * 
   * Uses Azure REST API version 2023-07-15-preview. In version 2.x of the Azure Native provider, it used API version 2023-07-15-preview.
   * 
   * Other available API versions: 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DatabaseMigrationsMongoToCosmosDbRUMongo(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datamigration.DatabaseMigrationsMongoToCosmosDbRUMongoArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datamigration.DatabaseMigrationsMongoToCosmosDbRUMongoArgs.builder
    com.pulumi.azurenative.datamigration.DatabaseMigrationsMongoToCosmosDbRUMongo(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Database Migration Resource for Mongo to CosmosDb.
   * 
   * Uses Azure REST API version 2023-07-15-preview. In version 2.x of the Azure Native provider, it used API version 2023-07-15-preview.
   * 
   * Other available API versions: 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DatabaseMigrationsMongoToCosmosDbvCoreMongo(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datamigration.DatabaseMigrationsMongoToCosmosDbvCoreMongoArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datamigration.DatabaseMigrationsMongoToCosmosDbvCoreMongoArgs.builder
    com.pulumi.azurenative.datamigration.DatabaseMigrationsMongoToCosmosDbvCoreMongo(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Database Migration Resource for SQL Database.
   * 
   * Uses Azure REST API version 2023-07-15-preview. In version 2.x of the Azure Native provider, it used API version 2022-03-30-preview.
   * 
   * Other available API versions: 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DatabaseMigrationsSqlDb(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlDbArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlDbArgs.builder
    com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlDb(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Database Migration Resource for SQL Managed Instance.
   * 
   * Uses Azure REST API version 2025-06-30.
   * 
   * Other available API versions: 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DatabaseMigrationsSqlMi(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlMiArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlMiArgs.builder
    com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlMi(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Database Migration Resource for SQL Virtual Machine.
   * 
   * Uses Azure REST API version 2025-06-30.
   * 
   * Other available API versions: 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DatabaseMigrationsSqlVm(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlVmArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlVmArgs.builder
    com.pulumi.azurenative.datamigration.DatabaseMigrationsSqlVm(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DatamigrationFunctions:
    /**
     * Get Database Migration resource.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabaseMigrationsMongoToCosmosDbRUMongo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsMongoToCosmosDbRUMongoArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datamigration.outputs.GetDatabaseMigrationsMongoToCosmosDbRUMongoResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsMongoToCosmosDbRUMongoArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getDatabaseMigrationsMongoToCosmosDbRUMongo(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Database Migration resource.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabaseMigrationsMongoToCosmosDbRUMongoPlain(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsMongoToCosmosDbRUMongoPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datamigration.outputs.GetDatabaseMigrationsMongoToCosmosDbRUMongoResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsMongoToCosmosDbRUMongoPlainArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getDatabaseMigrationsMongoToCosmosDbRUMongoPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Database Migration resource.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabaseMigrationsMongoToCosmosDbvCoreMongo(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsMongoToCosmosDbvCoreMongoArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datamigration.outputs.GetDatabaseMigrationsMongoToCosmosDbvCoreMongoResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsMongoToCosmosDbvCoreMongoArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getDatabaseMigrationsMongoToCosmosDbvCoreMongo(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Database Migration resource.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabaseMigrationsMongoToCosmosDbvCoreMongoPlain(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsMongoToCosmosDbvCoreMongoPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datamigration.outputs.GetDatabaseMigrationsMongoToCosmosDbvCoreMongoResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsMongoToCosmosDbvCoreMongoPlainArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getDatabaseMigrationsMongoToCosmosDbvCoreMongoPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the Database Migration resource.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabaseMigrationsSqlDb(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsSqlDbArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datamigration.outputs.GetDatabaseMigrationsSqlDbResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsSqlDbArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getDatabaseMigrationsSqlDb(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the Database Migration resource.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabaseMigrationsSqlDbPlain(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsSqlDbPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datamigration.outputs.GetDatabaseMigrationsSqlDbResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsSqlDbPlainArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getDatabaseMigrationsSqlDbPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the specified database migration for a given SQL Managed Instance.
     * 
     * Uses Azure REST API version 2025-06-30.
     * 
     * Other available API versions: 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabaseMigrationsSqlMi(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsSqlMiArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datamigration.outputs.GetDatabaseMigrationsSqlMiResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsSqlMiArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getDatabaseMigrationsSqlMi(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the specified database migration for a given SQL Managed Instance.
     * 
     * Uses Azure REST API version 2025-06-30.
     * 
     * Other available API versions: 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabaseMigrationsSqlMiPlain(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsSqlMiPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datamigration.outputs.GetDatabaseMigrationsSqlMiResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsSqlMiPlainArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getDatabaseMigrationsSqlMiPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the specified database migration for a given SQL VM.
     * 
     * Uses Azure REST API version 2025-06-30.
     * 
     * Other available API versions: 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabaseMigrationsSqlVm(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsSqlVmArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datamigration.outputs.GetDatabaseMigrationsSqlVmResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsSqlVmArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getDatabaseMigrationsSqlVm(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the specified database migration for a given SQL VM.
     * 
     * Uses Azure REST API version 2025-06-30.
     * 
     * Other available API versions: 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabaseMigrationsSqlVmPlain(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsSqlVmPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datamigration.outputs.GetDatabaseMigrationsSqlVmResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetDatabaseMigrationsSqlVmPlainArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getDatabaseMigrationsSqlVmPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The files resource is a nested, proxy-only resource representing a file stored under the project resource. This method retrieves information about a file.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFile(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetFileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datamigration.outputs.GetFileResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetFileArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getFile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The files resource is a nested, proxy-only resource representing a file stored under the project resource. This method retrieves information about a file.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFilePlain(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetFilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datamigration.outputs.GetFileResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetFilePlainArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getFilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the Database Migration Service
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMigrationService(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetMigrationServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datamigration.outputs.GetMigrationServiceResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetMigrationServiceArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getMigrationService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the Database Migration Service
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMigrationServicePlain(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetMigrationServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datamigration.outputs.GetMigrationServiceResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetMigrationServicePlainArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getMigrationServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The project resource is a nested resource representing a stored migration project. The GET method retrieves information about a project.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProject(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetProjectArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datamigration.outputs.GetProjectResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetProjectArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getProject(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The project resource is a nested resource representing a stored migration project. The GET method retrieves information about a project.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectPlain(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetProjectPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datamigration.outputs.GetProjectResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetProjectPlainArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getProjectPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The services resource is the top-level resource that represents the Azure Database Migration Service (classic). The GET method retrieves information about a service instance.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getService(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datamigration.outputs.GetServiceResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetServiceArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The services resource is the top-level resource that represents the Azure Database Migration Service (classic). The GET method retrieves information about a service instance.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServicePlain(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datamigration.outputs.GetServiceResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetServicePlainArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The service tasks resource is a nested, proxy-only resource representing work performed by a DMS (classic) instance. The GET method retrieves information about a service task.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServiceTask(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetServiceTaskArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datamigration.outputs.GetServiceTaskResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetServiceTaskArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getServiceTask(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The service tasks resource is a nested, proxy-only resource representing work performed by a DMS (classic) instance. The GET method retrieves information about a service task.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServiceTaskPlain(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetServiceTaskPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datamigration.outputs.GetServiceTaskResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetServiceTaskPlainArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getServiceTaskPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the Database Migration Service
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlMigrationService(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetSqlMigrationServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datamigration.outputs.GetSqlMigrationServiceResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetSqlMigrationServiceArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getSqlMigrationService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the Database Migration Service
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlMigrationServicePlain(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetSqlMigrationServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datamigration.outputs.GetSqlMigrationServiceResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetSqlMigrationServicePlainArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getSqlMigrationServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The tasks resource is a nested, proxy-only resource representing work performed by a DMS (classic) instance. The GET method retrieves information about a task.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTask(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetTaskArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datamigration.outputs.GetTaskResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetTaskArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getTask(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The tasks resource is a nested, proxy-only resource representing work performed by a DMS (classic) instance. The GET method retrieves information about a task.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTaskPlain(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.GetTaskPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datamigration.outputs.GetTaskResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.GetTaskPlainArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.getTaskPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the List of Authentication Keys for Self Hosted Integration Runtime.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSqlMigrationServiceAuthKeys(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ListSqlMigrationServiceAuthKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datamigration.outputs.ListSqlMigrationServiceAuthKeysResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ListSqlMigrationServiceAuthKeysArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.listSqlMigrationServiceAuthKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the List of Authentication Keys for Self Hosted Integration Runtime.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSqlMigrationServiceAuthKeysPlain(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ListSqlMigrationServiceAuthKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datamigration.outputs.ListSqlMigrationServiceAuthKeysResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ListSqlMigrationServiceAuthKeysPlainArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.listSqlMigrationServiceAuthKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the registered Integration Runtime nodes and their monitoring data for a given Database Migration Service.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSqlMigrationServiceMonitoringData(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ListSqlMigrationServiceMonitoringDataArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datamigration.outputs.ListSqlMigrationServiceMonitoringDataResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ListSqlMigrationServiceMonitoringDataArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.listSqlMigrationServiceMonitoringData(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the registered Integration Runtime nodes and their monitoring data for a given Database Migration Service.
     * 
     * Uses Azure REST API version 2023-07-15-preview.
     * 
     * Other available API versions: 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSqlMigrationServiceMonitoringDataPlain(args: Endofunction[com.pulumi.azurenative.datamigration.inputs.ListSqlMigrationServiceMonitoringDataPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datamigration.outputs.ListSqlMigrationServiceMonitoringDataResult] =
      val argsBuilder = com.pulumi.azurenative.datamigration.inputs.ListSqlMigrationServiceMonitoringDataPlainArgs.builder
      com.pulumi.azurenative.datamigration.DatamigrationFunctions.listSqlMigrationServiceMonitoringDataPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A file resource
   * 
   * Uses Azure REST API version 2023-07-15-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-30.
   * 
   * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def File(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datamigration.FileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datamigration.FileArgs.builder
    com.pulumi.azurenative.datamigration.File(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Migration Service.
   * 
   * Uses Azure REST API version 2023-07-15-preview. In version 2.x of the Azure Native provider, it used API version 2023-07-15-preview.
   * 
   * Other available API versions: 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MigrationService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datamigration.MigrationServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.datamigration.MigrationServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.datamigration.MigrationService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A project resource
   * 
   * Uses Azure REST API version 2023-07-15-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-30.
   * 
   * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Project(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datamigration.ProjectArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.datamigration.ProjectArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.datamigration.Project(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Azure Database Migration Service (classic) resource
   * 
   * Uses Azure REST API version 2023-07-15-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-30.
   * 
   * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Service(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datamigration.ServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.datamigration.ServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.datamigration.Service(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A task resource
   * 
   * Uses Azure REST API version 2023-07-15-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-30.
   * 
   * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ServiceTask(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datamigration.ServiceTaskArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datamigration.ServiceTaskArgs.builder
    com.pulumi.azurenative.datamigration.ServiceTask(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A SQL Migration Service.
   * 
   * Uses Azure REST API version 2023-07-15-preview. In version 2.x of the Azure Native provider, it used API version 2022-03-30-preview.
   * 
   * Other available API versions: 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlMigrationService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datamigration.SqlMigrationServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.datamigration.SqlMigrationServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.datamigration.SqlMigrationService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A task resource
   * 
   * Uses Azure REST API version 2023-07-15-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-30.
   * 
   * Other available API versions: 2021-06-30, 2021-10-30-preview, 2022-01-30-preview, 2022-03-30-preview, 2025-03-15-preview, 2025-06-30, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datamigration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Task(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datamigration.TaskArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datamigration.TaskArgs.builder
    com.pulumi.azurenative.datamigration.Task(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
