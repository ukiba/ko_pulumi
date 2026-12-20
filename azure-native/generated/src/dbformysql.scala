package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object dbformysql:
  /**
   * Represents a Administrator.
   * 
   * Uses Azure REST API version 2023-12-30. In version 2.x of the Azure Native provider, it used API version 2022-01-01.
   * 
   * Other available API versions: 2022-01-01, 2023-06-01-preview, 2023-06-30, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AzureADAdministrator(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformysql.AzureADAdministratorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformysql.AzureADAdministratorArgs.builder
    com.pulumi.azurenative.dbformysql.AzureADAdministrator(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Configuration.
   * 
   * Uses Azure REST API version 2023-12-30. In version 2.x of the Azure Native provider, it used API version 2022-01-01.
   * 
   * Other available API versions: 2022-01-01, 2023-06-01-preview, 2023-06-30, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Configuration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformysql.ConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformysql.ConfigurationArgs.builder
    com.pulumi.azurenative.dbformysql.Configuration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Database.
   * 
   * Uses Azure REST API version 2023-12-30. In version 2.x of the Azure Native provider, it used API version 2022-01-01.
   * 
   * Other available API versions: 2022-01-01, 2023-06-01-preview, 2023-06-30, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Database(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformysql.DatabaseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformysql.DatabaseArgs.builder
    com.pulumi.azurenative.dbformysql.Database(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DbformysqlFunctions:
    /**
     * Gets information about an azure ad administrator.
     * 
     * Uses Azure REST API version 2023-12-30.
     * 
     * Other available API versions: 2022-01-01, 2023-06-01-preview, 2023-06-30, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAzureADAdministrator(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetAzureADAdministratorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformysql.outputs.GetAzureADAdministratorResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetAzureADAdministratorArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getAzureADAdministrator(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about an azure ad administrator.
     * 
     * Uses Azure REST API version 2023-12-30.
     * 
     * Other available API versions: 2022-01-01, 2023-06-01-preview, 2023-06-30, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAzureADAdministratorPlain(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetAzureADAdministratorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformysql.outputs.GetAzureADAdministratorResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetAzureADAdministratorPlainArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getAzureADAdministratorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a configuration of server.
     * 
     * Uses Azure REST API version 2023-12-30.
     * 
     * Other available API versions: 2022-01-01, 2023-06-01-preview, 2023-06-30, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfiguration(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformysql.outputs.GetConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetConfigurationArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a configuration of server.
     * 
     * Uses Azure REST API version 2023-12-30.
     * 
     * Other available API versions: 2022-01-01, 2023-06-01-preview, 2023-06-30, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationPlain(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformysql.outputs.GetConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetConfigurationPlainArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a database.
     * 
     * Uses Azure REST API version 2023-12-30.
     * 
     * Other available API versions: 2022-01-01, 2023-06-01-preview, 2023-06-30, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabase(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetDatabaseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformysql.outputs.GetDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetDatabaseArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getDatabase(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a database.
     * 
     * Uses Azure REST API version 2023-12-30.
     * 
     * Other available API versions: 2022-01-01, 2023-06-01-preview, 2023-06-30, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabasePlain(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetDatabasePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformysql.outputs.GetDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetDatabasePlainArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getDatabasePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a server firewall rule.
     * 
     * Uses Azure REST API version 2023-12-30.
     * 
     * Other available API versions: 2022-01-01, 2023-06-01-preview, 2023-06-30, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirewallRule(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetFirewallRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformysql.outputs.GetFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetFirewallRuleArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getFirewallRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a server firewall rule.
     * 
     * Uses Azure REST API version 2023-12-30.
     * 
     * Other available API versions: 2022-01-01, 2023-06-01-preview, 2023-06-30, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirewallRulePlain(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetFirewallRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformysql.outputs.GetFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetFirewallRulePlainArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getFirewallRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get private DNS zone suffix in the cloud.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2022-01-01, 2022-09-30-preview, 2023-06-01-preview, 2023-06-30, 2023-12-01-preview, 2023-12-30, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGetPrivateDnsZoneSuffixExecute(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetGetPrivateDnsZoneSuffixExecuteArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformysql.outputs.GetGetPrivateDnsZoneSuffixExecuteResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetGetPrivateDnsZoneSuffixExecuteArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getGetPrivateDnsZoneSuffixExecute(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get private DNS zone suffix in the cloud.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2022-01-01, 2022-09-30-preview, 2023-06-01-preview, 2023-06-30, 2023-12-01-preview, 2023-12-30, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGetPrivateDnsZoneSuffixExecutePlain(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetGetPrivateDnsZoneSuffixExecutePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformysql.outputs.GetGetPrivateDnsZoneSuffixExecuteResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetGetPrivateDnsZoneSuffixExecutePlainArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getGetPrivateDnsZoneSuffixExecutePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get backup for a given server.
     * 
     * Uses Azure REST API version 2025-06-01-preview.
     * 
     * Other available API versions: 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLongRunningBackup(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetLongRunningBackupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformysql.outputs.GetLongRunningBackupResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetLongRunningBackupArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getLongRunningBackup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get backup for a given server.
     * 
     * Uses Azure REST API version 2025-06-01-preview.
     * 
     * Other available API versions: 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLongRunningBackupPlain(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetLongRunningBackupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformysql.outputs.GetLongRunningBackupResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetLongRunningBackupPlainArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getLongRunningBackupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2023-06-30.
     * 
     * Other available API versions: 2022-09-30-preview, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformysql.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2023-06-30.
     * 
     * Other available API versions: 2022-09-30-preview, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformysql.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a server.
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2022-01-01, 2022-09-30-preview, 2023-06-01-preview, 2023-06-30, 2023-10-01-preview, 2023-12-01-preview, 2023-12-30, 2024-06-01-preview, 2024-10-01-preview, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServer(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetServerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformysql.outputs.GetServerResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetServerArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getServer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a server.
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2022-01-01, 2022-09-30-preview, 2023-06-01-preview, 2023-06-30, 2023-10-01-preview, 2023-12-01-preview, 2023-12-30, 2024-06-01-preview, 2024-10-01-preview, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerPlain(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetServerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformysql.outputs.GetServerResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetServerPlainArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getServerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a server.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServer(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetSingleServerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformysql.outputs.GetSingleServerResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetSingleServerArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getSingleServer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a server.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerPlain(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetSingleServerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformysql.outputs.GetSingleServerResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetSingleServerPlainArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getSingleServerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a configuration of server.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerConfiguration(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetSingleServerConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformysql.outputs.GetSingleServerConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetSingleServerConfigurationArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getSingleServerConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a configuration of server.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerConfigurationPlain(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetSingleServerConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformysql.outputs.GetSingleServerConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetSingleServerConfigurationPlainArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getSingleServerConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a database.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerDatabase(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetSingleServerDatabaseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformysql.outputs.GetSingleServerDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetSingleServerDatabaseArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getSingleServerDatabase(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a database.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerDatabasePlain(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetSingleServerDatabasePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformysql.outputs.GetSingleServerDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetSingleServerDatabasePlainArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getSingleServerDatabasePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a server firewall rule.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerFirewallRule(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetSingleServerFirewallRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformysql.outputs.GetSingleServerFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetSingleServerFirewallRuleArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getSingleServerFirewallRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a server firewall rule.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerFirewallRulePlain(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetSingleServerFirewallRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformysql.outputs.GetSingleServerFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetSingleServerFirewallRulePlainArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getSingleServerFirewallRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a AAD server administrator.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerServerAdministrator(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetSingleServerServerAdministratorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformysql.outputs.GetSingleServerServerAdministratorResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetSingleServerServerAdministratorArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getSingleServerServerAdministrator(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a AAD server administrator.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerServerAdministratorPlain(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetSingleServerServerAdministratorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformysql.outputs.GetSingleServerServerAdministratorResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetSingleServerServerAdministratorPlainArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getSingleServerServerAdministratorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a virtual network rule.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerVirtualNetworkRule(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetSingleServerVirtualNetworkRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformysql.outputs.GetSingleServerVirtualNetworkRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetSingleServerVirtualNetworkRuleArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getSingleServerVirtualNetworkRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a virtual network rule.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerVirtualNetworkRulePlain(args: Endofunction[com.pulumi.azurenative.dbformysql.inputs.GetSingleServerVirtualNetworkRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformysql.outputs.GetSingleServerVirtualNetworkRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbformysql.inputs.GetSingleServerVirtualNetworkRulePlainArgs.builder
      com.pulumi.azurenative.dbformysql.DbformysqlFunctions.getSingleServerVirtualNetworkRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Represents a server firewall rule.
   * 
   * Uses Azure REST API version 2023-12-30. In version 2.x of the Azure Native provider, it used API version 2022-01-01.
   * 
   * Other available API versions: 2022-01-01, 2023-06-01-preview, 2023-06-30, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FirewallRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformysql.FirewallRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformysql.FirewallRuleArgs.builder
    com.pulumi.azurenative.dbformysql.FirewallRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Server backup properties
   * 
   * Uses Azure REST API version 2025-06-01-preview.
   * 
   * Other available API versions: 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def LongRunningBackup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformysql.LongRunningBackupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformysql.LongRunningBackupArgs.builder
    com.pulumi.azurenative.dbformysql.LongRunningBackup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The private endpoint connection resource.
   * 
   * Uses Azure REST API version 2023-06-30. In version 2.x of the Azure Native provider, it used API version 2022-09-30-preview.
   * 
   * Other available API versions: 2022-09-30-preview, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformysql.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformysql.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.dbformysql.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a server.
   * 
   * Uses Azure REST API version 2024-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-01-01.
   * 
   * Other available API versions: 2022-01-01, 2022-09-30-preview, 2023-06-01-preview, 2023-06-30, 2023-10-01-preview, 2023-12-01-preview, 2023-12-30, 2024-06-01-preview, 2024-10-01-preview, 2024-12-01-preview, 2024-12-30, 2025-06-01-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbformysql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Server(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformysql.ServerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dbformysql.ServerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dbformysql.Server(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a server.
   * 
   * Uses Azure REST API version 2017-12-01.
   */
  inline def SingleServer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformysql.SingleServerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dbformysql.SingleServerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dbformysql.SingleServer(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Configuration.
   * 
   * Uses Azure REST API version 2017-12-01.
   */
  inline def SingleServerConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformysql.SingleServerConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformysql.SingleServerConfigurationArgs.builder
    com.pulumi.azurenative.dbformysql.SingleServerConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Database.
   * 
   * Uses Azure REST API version 2017-12-01.
   */
  inline def SingleServerDatabase(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformysql.SingleServerDatabaseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformysql.SingleServerDatabaseArgs.builder
    com.pulumi.azurenative.dbformysql.SingleServerDatabase(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a server firewall rule.
   * 
   * Uses Azure REST API version 2017-12-01.
   */
  inline def SingleServerFirewallRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformysql.SingleServerFirewallRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformysql.SingleServerFirewallRuleArgs.builder
    com.pulumi.azurenative.dbformysql.SingleServerFirewallRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a and external administrator to be created.
   * 
   * Uses Azure REST API version 2017-12-01.
   */
  inline def SingleServerServerAdministrator(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformysql.SingleServerServerAdministratorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformysql.SingleServerServerAdministratorArgs.builder
    com.pulumi.azurenative.dbformysql.SingleServerServerAdministrator(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A virtual network rule.
   * 
   * Uses Azure REST API version 2017-12-01.
   */
  inline def SingleServerVirtualNetworkRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformysql.SingleServerVirtualNetworkRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformysql.SingleServerVirtualNetworkRuleArgs.builder
    com.pulumi.azurenative.dbformysql.SingleServerVirtualNetworkRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
