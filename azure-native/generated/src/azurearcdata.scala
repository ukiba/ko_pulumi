package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object azurearcdata:
  /**
   * Active directory connector resource
   * 
   * Uses Azure REST API version 2025-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-15-preview.
   * 
   * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ActiveDirectoryConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurearcdata.ActiveDirectoryConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurearcdata.ActiveDirectoryConnectorArgs.builder
    com.pulumi.azurenative.azurearcdata.ActiveDirectoryConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object AzurearcdataFunctions:
    /**
     * Retrieves an Active Directory connector resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getActiveDirectoryConnector(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetActiveDirectoryConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurearcdata.outputs.GetActiveDirectoryConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetActiveDirectoryConnectorArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getActiveDirectoryConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves an Active Directory connector resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getActiveDirectoryConnectorPlain(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetActiveDirectoryConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurearcdata.outputs.GetActiveDirectoryConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetActiveDirectoryConnectorPlainArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getActiveDirectoryConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves a dataController resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataController(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetDataControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurearcdata.outputs.GetDataControllerResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetDataControllerArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getDataController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves a dataController resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataControllerPlain(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetDataControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurearcdata.outputs.GetDataControllerResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetDataControllerPlainArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getDataControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves a failover group resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFailoverGroup(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetFailoverGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurearcdata.outputs.GetFailoverGroupResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetFailoverGroupArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getFailoverGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves a failover group resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFailoverGroupPlain(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetFailoverGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurearcdata.outputs.GetFailoverGroupResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetFailoverGroupPlainArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getFailoverGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves a postgres Instance resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPostgresInstance(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetPostgresInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurearcdata.outputs.GetPostgresInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetPostgresInstanceArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getPostgresInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves a postgres Instance resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPostgresInstancePlain(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetPostgresInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurearcdata.outputs.GetPostgresInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetPostgresInstancePlainArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getPostgresInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves a SQL Managed Instance resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlManagedInstance(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlManagedInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurearcdata.outputs.GetSqlManagedInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlManagedInstanceArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlManagedInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves a SQL Managed Instance resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlManagedInstancePlain(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlManagedInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurearcdata.outputs.GetSqlManagedInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlManagedInstancePlainArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlManagedInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves an Arc Sql Server availability group.
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerAvailabilityGroup(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerAvailabilityGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerAvailabilityGroupResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerAvailabilityGroupArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerAvailabilityGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves an Arc Sql Server availability group.
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerAvailabilityGroupPlain(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerAvailabilityGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerAvailabilityGroupResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerAvailabilityGroupPlainArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerAvailabilityGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves detailed properties of the Availability Group.
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerAvailabilityGroupDetailView(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerAvailabilityGroupDetailViewArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerAvailabilityGroupDetailViewResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerAvailabilityGroupDetailViewArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerAvailabilityGroupDetailView(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves detailed properties of the Availability Group.
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerAvailabilityGroupDetailViewPlain(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerAvailabilityGroupDetailViewPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerAvailabilityGroupDetailViewResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerAvailabilityGroupDetailViewPlainArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerAvailabilityGroupDetailViewPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves an Arc Sql Server database.
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerDatabase(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerDatabaseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerDatabaseArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerDatabase(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves an Arc Sql Server database.
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerDatabasePlain(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerDatabasePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerDatabasePlainArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerDatabasePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves a SQL Server ESU license resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerEsuLicense(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerEsuLicenseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerEsuLicenseResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerEsuLicenseArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerEsuLicense(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves a SQL Server ESU license resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerEsuLicensePlain(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerEsuLicensePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerEsuLicenseResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerEsuLicensePlainArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerEsuLicensePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves a SQL Server Instance resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerInstance(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerInstanceArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves a SQL Server Instance resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerInstancePlain(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerInstancePlainArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets jobs status details for sql arc resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerInstanceJobsStatus(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerInstanceJobsStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerInstanceJobsStatusResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerInstanceJobsStatusArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerInstanceJobsStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets jobs status details for sql arc resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerInstanceJobsStatusPlain(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerInstanceJobsStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerInstanceJobsStatusResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerInstanceJobsStatusPlainArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerInstanceJobsStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves SQL Server instance telemetry
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerInstanceTelemetry(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerInstanceTelemetryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerInstanceTelemetryResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerInstanceTelemetryArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerInstanceTelemetry(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves SQL Server instance telemetry
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerInstanceTelemetryPlain(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerInstanceTelemetryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerInstanceTelemetryResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerInstanceTelemetryPlainArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerInstanceTelemetryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves a SQL Server license resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerLicense(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerLicenseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerLicenseResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerLicenseArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerLicense(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves a SQL Server license resource
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlServerLicensePlain(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerLicensePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurearcdata.outputs.GetSqlServerLicenseResult] =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.GetSqlServerLicensePlainArgs.builder
      com.pulumi.azurenative.azurearcdata.AzurearcdataFunctions.getSqlServerLicensePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Data controller resource
   * 
   * Uses Azure REST API version 2025-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-15-preview.
   * 
   * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DataController(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurearcdata.DataControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurearcdata.DataControllerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurearcdata.DataController(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A failover group resource.
   * 
   * Uses Azure REST API version 2025-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-15-preview.
   * 
   * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FailoverGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurearcdata.FailoverGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azurearcdata.FailoverGroupArgs.builder
    com.pulumi.azurenative.azurearcdata.FailoverGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Postgres Instance.
   * 
   * Uses Azure REST API version 2025-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-15-preview.
   * 
   * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PostgresInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurearcdata.PostgresInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurearcdata.PostgresInstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurearcdata.PostgresInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A SqlManagedInstance.
   * 
   * Uses Azure REST API version 2025-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-15-preview.
   * 
   * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlManagedInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurearcdata.SqlManagedInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurearcdata.SqlManagedInstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurearcdata.SqlManagedInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Arc Sql Server Availability Group
   * 
   * Uses Azure REST API version 2025-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-01-01.
   * 
   * Other available API versions: 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlServerAvailabilityGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurearcdata.SqlServerAvailabilityGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurearcdata.SqlServerAvailabilityGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurearcdata.SqlServerAvailabilityGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Arc Sql Server database
   * 
   * Uses Azure REST API version 2025-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-15-preview.
   * 
   * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlServerDatabase(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurearcdata.SqlServerDatabaseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurearcdata.SqlServerDatabaseArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurearcdata.SqlServerDatabase(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describe SQL Server ESU license resource.
   * 
   * Uses Azure REST API version 2025-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-05-01-preview.
   * 
   * Other available API versions: 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlServerEsuLicense(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurearcdata.SqlServerEsuLicenseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurearcdata.SqlServerEsuLicenseArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurearcdata.SqlServerEsuLicense(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A SqlServerInstance.
   * 
   * Uses Azure REST API version 2025-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-15-preview.
   * 
   * Other available API versions: 2023-01-15-preview, 2024-01-01, 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlServerInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurearcdata.SqlServerInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurearcdata.SqlServerInstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurearcdata.SqlServerInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describe SQL Server license resource.
   * 
   * Uses Azure REST API version 2025-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-05-01-preview.
   * 
   * Other available API versions: 2024-05-01-preview, 2026-01-01, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurearcdata [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlServerLicense(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurearcdata.SqlServerLicenseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurearcdata.SqlServerLicenseArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurearcdata.SqlServerLicense(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
