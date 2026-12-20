package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object dbforpostgresql:
  /**
   * Server administrator associated to a Microsoft Entra principal.
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-12-01.
   * 
   * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Administrator(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.AdministratorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.AdministratorArgs.builder
    com.pulumi.azurenative.dbforpostgresql.Administrator(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Server administrator associated to a Microsoft Entra principal.
   * 
   * Uses Azure REST API version 2025-08-01.
   * 
   * Other available API versions: 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AdministratorsMicrosoftEntra(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.AdministratorsMicrosoftEntraArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.AdministratorsMicrosoftEntraArgs.builder
    com.pulumi.azurenative.dbforpostgresql.AdministratorsMicrosoftEntra(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Properties of a backup.
   * 
   * Uses Azure REST API version 2025-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-03-01-preview.
   * 
   * Other available API versions: 2024-03-01-preview, 2024-08-01, 2024-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Backup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.BackupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.BackupArgs.builder
    com.pulumi.azurenative.dbforpostgresql.Backup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Properties of a backup.
   * 
   * Uses Azure REST API version 2025-08-01.
   * 
   * Other available API versions: 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BackupsAutomaticAndOnDemand(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.BackupsAutomaticAndOnDemandArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.BackupsAutomaticAndOnDemandArgs.builder
    com.pulumi.azurenative.dbforpostgresql.BackupsAutomaticAndOnDemand(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Configuration (also known as server parameter).
   * 
   * Uses Azure REST API version 2025-08-01. In version 2.x of the Azure Native provider, it used API version 2022-12-01.
   * 
   * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Configuration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.ConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.ConfigurationArgs.builder
    com.pulumi.azurenative.dbforpostgresql.Configuration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a database.
   * 
   * Uses Azure REST API version 2025-08-01. In version 2.x of the Azure Native provider, it used API version 2022-12-01.
   * 
   * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Database(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.DatabaseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.DatabaseArgs.builder
    com.pulumi.azurenative.dbforpostgresql.Database(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DbforpostgresqlFunctions:
    /**
     * Gets information about a server administrator associated to a Microsoft Entra principal.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAdministrator(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetAdministratorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetAdministratorResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetAdministratorArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getAdministrator(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a server administrator associated to a Microsoft Entra principal.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAdministratorPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetAdministratorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetAdministratorResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetAdministratorPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getAdministratorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a server administrator associated to a Microsoft Entra principal.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAdministratorsMicrosoftEntra(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetAdministratorsMicrosoftEntraArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetAdministratorsMicrosoftEntraResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetAdministratorsMicrosoftEntraArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getAdministratorsMicrosoftEntra(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a server administrator associated to a Microsoft Entra principal.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAdministratorsMicrosoftEntraPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetAdministratorsMicrosoftEntraPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetAdministratorsMicrosoftEntraResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetAdministratorsMicrosoftEntraPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getAdministratorsMicrosoftEntraPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information of an on demand backup, given its name.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2024-03-01-preview, 2024-08-01, 2024-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBackup(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetBackupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetBackupResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetBackupArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getBackup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information of an on demand backup, given its name.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2024-03-01-preview, 2024-08-01, 2024-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBackupPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetBackupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetBackupResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetBackupPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getBackupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information of an on demand backup, given its name.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBackupsAutomaticAndOnDemand(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetBackupsAutomaticAndOnDemandArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetBackupsAutomaticAndOnDemandResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetBackupsAutomaticAndOnDemandArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getBackupsAutomaticAndOnDemand(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information of an on demand backup, given its name.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBackupsAutomaticAndOnDemandPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetBackupsAutomaticAndOnDemandPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetBackupsAutomaticAndOnDemandResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetBackupsAutomaticAndOnDemandPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getBackupsAutomaticAndOnDemandPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a specific configuration (also known as server parameter) of a server.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfiguration(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetConfigurationArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a specific configuration (also known as server parameter) of a server.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetConfigurationPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about an existing database.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabase(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetDatabaseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetDatabaseArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getDatabase(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about an existing database.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatabasePlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetDatabasePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetDatabasePlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getDatabasePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a firewall rule in a server.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirewallRule(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetFirewallRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetFirewallRuleArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getFirewallRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a firewall rule in a server.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirewallRulePlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetFirewallRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetFirewallRulePlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getFirewallRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the private DNS zone suffix.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGetPrivateDnsZoneSuffixExecute(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetGetPrivateDnsZoneSuffixExecuteArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetGetPrivateDnsZoneSuffixExecuteResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetGetPrivateDnsZoneSuffixExecuteArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getGetPrivateDnsZoneSuffixExecute(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the private DNS zone suffix.
     * 
     * Uses Azure REST API version 2025-01-01-preview.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGetPrivateDnsZoneSuffixExecutePlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetGetPrivateDnsZoneSuffixExecutePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetGetPrivateDnsZoneSuffixExecuteResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetGetPrivateDnsZoneSuffixExecutePlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getGetPrivateDnsZoneSuffixExecutePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a migration.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMigration(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetMigrationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetMigrationResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetMigrationArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getMigration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a migration.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMigrationPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetMigrationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetMigrationResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetMigrationPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getMigrationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the private DNS zone suffix.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateDnsZoneSuffix(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetPrivateDnsZoneSuffixArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetPrivateDnsZoneSuffixResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetPrivateDnsZoneSuffixArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getPrivateDnsZoneSuffix(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the private DNS zone suffix.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateDnsZoneSuffixPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetPrivateDnsZoneSuffixPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetPrivateDnsZoneSuffixResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetPrivateDnsZoneSuffixPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getPrivateDnsZoneSuffixPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about an existing server.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServer(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetServerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetServerResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetServerArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getServer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about an existing server.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetServerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetServerResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetServerPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getServerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a cluster such as compute and storage configuration and cluster lifecycle metadata such as cluster creation date and time.
     * 
     * Uses Azure REST API version 2023-03-02-preview.
     * 
     * Other available API versions: 2022-11-08. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerGroupCluster(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetServerGroupClusterResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupClusterArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getServerGroupCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a cluster such as compute and storage configuration and cluster lifecycle metadata such as cluster creation date and time.
     * 
     * Uses Azure REST API version 2023-03-02-preview.
     * 
     * Other available API versions: 2022-11-08. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerGroupClusterPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetServerGroupClusterResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupClusterPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getServerGroupClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a cluster firewall rule.
     * 
     * Uses Azure REST API version 2023-03-02-preview.
     * 
     * Other available API versions: 2022-11-08. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerGroupFirewallRule(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupFirewallRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetServerGroupFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupFirewallRuleArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getServerGroupFirewallRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a cluster firewall rule.
     * 
     * Uses Azure REST API version 2023-03-02-preview.
     * 
     * Other available API versions: 2022-11-08. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerGroupFirewallRulePlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupFirewallRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetServerGroupFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupFirewallRulePlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getServerGroupFirewallRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets private endpoint connection.
     * 
     * Uses Azure REST API version 2023-03-02-preview.
     * 
     * Other available API versions: 2022-11-08. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerGroupPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetServerGroupPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getServerGroupPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets private endpoint connection.
     * 
     * Uses Azure REST API version 2023-03-02-preview.
     * 
     * Other available API versions: 2022-11-08. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerGroupPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetServerGroupPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getServerGroupPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a cluster role.
     * 
     * Uses Azure REST API version 2023-03-02-preview.
     * 
     * Other available API versions: 2022-11-08. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerGroupRole(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupRoleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetServerGroupRoleResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupRoleArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getServerGroupRole(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a cluster role.
     * 
     * Uses Azure REST API version 2023-03-02-preview.
     * 
     * Other available API versions: 2022-11-08. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerGroupRolePlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupRolePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetServerGroupRoleResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetServerGroupRolePlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getServerGroupRolePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a server.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServer(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetSingleServerResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getSingleServer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a server.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetSingleServerResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getSingleServerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a configuration of server.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerConfiguration(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetSingleServerConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerConfigurationArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getSingleServerConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a configuration of server.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerConfigurationPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetSingleServerConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerConfigurationPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getSingleServerConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a database.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerDatabase(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerDatabaseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetSingleServerDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerDatabaseArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getSingleServerDatabase(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a database.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerDatabasePlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerDatabasePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetSingleServerDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerDatabasePlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getSingleServerDatabasePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a server firewall rule.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerFirewallRule(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerFirewallRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetSingleServerFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerFirewallRuleArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getSingleServerFirewallRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a server firewall rule.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerFirewallRulePlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerFirewallRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetSingleServerFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerFirewallRulePlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getSingleServerFirewallRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a AAD server administrator.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerServerAdministrator(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerServerAdministratorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetSingleServerServerAdministratorResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerServerAdministratorArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getSingleServerServerAdministrator(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a AAD server administrator.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerServerAdministratorPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerServerAdministratorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetSingleServerServerAdministratorResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerServerAdministratorPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getSingleServerServerAdministratorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a server&#39;s security alert policy.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerServerSecurityAlertPolicy(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerServerSecurityAlertPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetSingleServerServerSecurityAlertPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerServerSecurityAlertPolicyArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getSingleServerServerSecurityAlertPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a server&#39;s security alert policy.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerServerSecurityAlertPolicyPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerServerSecurityAlertPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetSingleServerServerSecurityAlertPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerServerSecurityAlertPolicyPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getSingleServerServerSecurityAlertPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a virtual network rule.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerVirtualNetworkRule(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerVirtualNetworkRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetSingleServerVirtualNetworkRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerVirtualNetworkRuleArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getSingleServerVirtualNetworkRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a virtual network rule.
     * 
     * Uses Azure REST API version 2017-12-01.
     */
    inline def getSingleServerVirtualNetworkRulePlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerVirtualNetworkRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetSingleServerVirtualNetworkRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetSingleServerVirtualNetworkRulePlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getSingleServerVirtualNetworkRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a pair of virtual endpoints.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualEndpoint(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetVirtualEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbforpostgresql.outputs.GetVirtualEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetVirtualEndpointArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getVirtualEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a pair of virtual endpoints.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualEndpointPlain(args: Endofunction[com.pulumi.azurenative.dbforpostgresql.inputs.GetVirtualEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbforpostgresql.outputs.GetVirtualEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.dbforpostgresql.inputs.GetVirtualEndpointPlainArgs.builder
      com.pulumi.azurenative.dbforpostgresql.DbforpostgresqlFunctions.getVirtualEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Firewall rule.
   * 
   * Uses Azure REST API version 2025-08-01. In version 2.x of the Azure Native provider, it used API version 2022-12-01.
   * 
   * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FirewallRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.FirewallRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.FirewallRuleArgs.builder
    com.pulumi.azurenative.dbforpostgresql.FirewallRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Properties of a migration.
   * 
   * Uses Azure REST API version 2025-08-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01-preview.
   * 
   * Other available API versions: 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Migration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.MigrationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dbforpostgresql.MigrationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dbforpostgresql.Migration(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The private endpoint connection resource.
   * 
   * Uses Azure REST API version 2025-08-01. In version 2.x of the Azure Native provider, it used API version 2022-11-08.
   * 
   * Other available API versions: 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.dbforpostgresql.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Properties of a server.
   * 
   * Uses Azure REST API version 2025-08-01. In version 2.x of the Azure Native provider, it used API version 2022-12-01.
   * 
   * Other available API versions: 2022-12-01, 2023-03-01-preview, 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Server(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.ServerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dbforpostgresql.ServerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dbforpostgresql.Server(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a cluster.
   * 
   * Uses Azure REST API version 2023-03-02-preview.
   * 
   * Other available API versions: 2022-11-08. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ServerGroupCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.ServerGroupClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dbforpostgresql.ServerGroupClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dbforpostgresql.ServerGroupCluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a cluster firewall rule.
   * 
   * Uses Azure REST API version 2023-03-02-preview.
   * 
   * Other available API versions: 2022-11-08. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ServerGroupFirewallRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.ServerGroupFirewallRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.ServerGroupFirewallRuleArgs.builder
    com.pulumi.azurenative.dbforpostgresql.ServerGroupFirewallRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The private endpoint connection resource.
   * 
   * Uses Azure REST API version 2023-03-02-preview.
   * 
   * Other available API versions: 2022-11-08. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ServerGroupPrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.ServerGroupPrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.ServerGroupPrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.dbforpostgresql.ServerGroupPrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a cluster role.
   * 
   * Uses Azure REST API version 2023-03-02-preview.
   * 
   * Other available API versions: 2022-11-08. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ServerGroupRole(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.ServerGroupRoleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.ServerGroupRoleArgs.builder
    com.pulumi.azurenative.dbforpostgresql.ServerGroupRole(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a server.
   * 
   * Uses Azure REST API version 2017-12-01.
   */
  inline def SingleServer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.SingleServerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dbforpostgresql.SingleServerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dbforpostgresql.SingleServer(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Configuration.
   * 
   * Uses Azure REST API version 2017-12-01.
   */
  inline def SingleServerConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.SingleServerConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.SingleServerConfigurationArgs.builder
    com.pulumi.azurenative.dbforpostgresql.SingleServerConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Database.
   * 
   * Uses Azure REST API version 2017-12-01.
   */
  inline def SingleServerDatabase(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.SingleServerDatabaseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.SingleServerDatabaseArgs.builder
    com.pulumi.azurenative.dbforpostgresql.SingleServerDatabase(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a server firewall rule.
   * 
   * Uses Azure REST API version 2017-12-01.
   */
  inline def SingleServerFirewallRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.SingleServerFirewallRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.SingleServerFirewallRuleArgs.builder
    com.pulumi.azurenative.dbforpostgresql.SingleServerFirewallRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a and external administrator to be created.
   * 
   * Uses Azure REST API version 2017-12-01.
   */
  inline def SingleServerServerAdministrator(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.SingleServerServerAdministratorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.SingleServerServerAdministratorArgs.builder
    com.pulumi.azurenative.dbforpostgresql.SingleServerServerAdministrator(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A server security alert policy.
   * 
   * Uses Azure REST API version 2017-12-01.
   */
  inline def SingleServerServerSecurityAlertPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.SingleServerServerSecurityAlertPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.SingleServerServerSecurityAlertPolicyArgs.builder
    com.pulumi.azurenative.dbforpostgresql.SingleServerServerSecurityAlertPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A virtual network rule.
   * 
   * Uses Azure REST API version 2017-12-01.
   */
  inline def SingleServerVirtualNetworkRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.SingleServerVirtualNetworkRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.SingleServerVirtualNetworkRuleArgs.builder
    com.pulumi.azurenative.dbforpostgresql.SingleServerVirtualNetworkRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Pair of virtual endpoints for a server.
   * 
   * Uses Azure REST API version 2025-08-01. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-06-01-preview, 2023-12-01-preview, 2024-03-01-preview, 2024-08-01, 2024-11-01-preview, 2025-01-01-preview, 2025-06-01-preview, 2026-01-01-preview, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dbforpostgresql [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbforpostgresql.VirtualEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbforpostgresql.VirtualEndpointArgs.builder
    com.pulumi.azurenative.dbforpostgresql.VirtualEndpoint(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
