package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object automation:
  /**
   * Definition of the automation account type.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2021-06-22, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AutomationAccount(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.AutomationAccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.AutomationAccountArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.automation.AutomationAccount(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object AutomationFunctions:
    /**
     * Get information about an Automation Account.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2021-06-22, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAutomationAccount(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetAutomationAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetAutomationAccountResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetAutomationAccountArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getAutomationAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about an Automation Account.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2021-06-22, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAutomationAccountPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetAutomationAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetAutomationAccountResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetAutomationAccountPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getAutomationAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the certificate identified by certificate name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCertificate(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetCertificateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetCertificateArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getCertificate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the certificate identified by certificate name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCertificatePlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetCertificatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetCertificatePlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getCertificatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the connection identified by connection name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnection(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetConnectionArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the connection identified by connection name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectionPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetConnectionPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the connection type identified by connection type name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectionType(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetConnectionTypeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetConnectionTypeResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetConnectionTypeArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getConnectionType(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the connection type identified by connection type name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectionTypePlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetConnectionTypePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetConnectionTypeResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetConnectionTypePlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getConnectionTypePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the credential identified by credential name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCredential(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetCredentialArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetCredentialArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getCredential(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the credential identified by credential name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCredentialPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetCredentialPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetCredentialPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getCredentialPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the configuration identified by configuration name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDscConfiguration(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetDscConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetDscConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetDscConfigurationArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getDscConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the configuration identified by configuration name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDscConfigurationPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetDscConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetDscConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetDscConfigurationPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getDscConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the Dsc node configurations by node configuration.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2018-01-15, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDscNodeConfiguration(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetDscNodeConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetDscNodeConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetDscNodeConfigurationArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getDscNodeConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the Dsc node configurations by node configuration.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2018-01-15, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDscNodeConfigurationPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetDscNodeConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetDscNodeConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetDscNodeConfigurationPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getDscNodeConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve a hybrid runbook worker.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2021-06-22, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHybridRunbookWorker(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetHybridRunbookWorkerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetHybridRunbookWorkerResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetHybridRunbookWorkerArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getHybridRunbookWorker(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve a hybrid runbook worker.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2021-06-22, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHybridRunbookWorkerPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetHybridRunbookWorkerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetHybridRunbookWorkerResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetHybridRunbookWorkerPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getHybridRunbookWorkerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve a hybrid runbook worker group.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2021-06-22, 2022-02-22, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHybridRunbookWorkerGroup(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetHybridRunbookWorkerGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetHybridRunbookWorkerGroupResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetHybridRunbookWorkerGroupArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getHybridRunbookWorkerGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve a hybrid runbook worker group.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2021-06-22, 2022-02-22, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHybridRunbookWorkerGroupPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetHybridRunbookWorkerGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetHybridRunbookWorkerGroupResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetHybridRunbookWorkerGroupPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getHybridRunbookWorkerGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the job schedule identified by job schedule name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getJobSchedule(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetJobScheduleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetJobScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetJobScheduleArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getJobSchedule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the job schedule identified by job schedule name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getJobSchedulePlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetJobSchedulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetJobScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetJobSchedulePlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getJobSchedulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the module identified by module name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getModule(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetModuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetModuleResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetModuleArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getModule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the module identified by module name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getModulePlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetModulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetModuleResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetModulePlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getModulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the Package identified by Package name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPackage(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetPackageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetPackageResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetPackageArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getPackage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the Package identified by Package name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPackagePlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetPackagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetPackageResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetPackagePlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getPackagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the module identified by module name.
     * 
     * Uses Azure REST API version 2023-11-01.
     */
    inline def getPowerShell72Module(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetPowerShell72ModuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetPowerShell72ModuleResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetPowerShell72ModuleArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getPowerShell72Module(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the module identified by module name.
     * 
     * Uses Azure REST API version 2023-11-01.
     */
    inline def getPowerShell72ModulePlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetPowerShell72ModulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetPowerShell72ModuleResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetPowerShell72ModulePlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getPowerShell72ModulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2020-01-13-preview, 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2020-01-13-preview, 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the python 2 package identified by package name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2018-06-30, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPython2Package(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetPython2PackageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetPython2PackageResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetPython2PackageArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getPython2Package(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the python 2 package identified by package name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2018-06-30, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPython2PackagePlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetPython2PackagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetPython2PackageResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetPython2PackagePlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getPython2PackagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the python 3 package identified by package name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPython3Package(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetPython3PackageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetPython3PackageResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetPython3PackageArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getPython3Package(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the python 3 package identified by package name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPython3PackagePlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetPython3PackagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetPython3PackageResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetPython3PackagePlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getPython3PackagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the runbook identified by runbook name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2018-06-30, 2019-06-01, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRunbook(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetRunbookArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetRunbookResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetRunbookArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getRunbook(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the runbook identified by runbook name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2018-06-30, 2019-06-01, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRunbookPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetRunbookPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetRunbookResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetRunbookPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getRunbookPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get information about the Runtime Environment
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRuntimeEnvironment(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetRuntimeEnvironmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetRuntimeEnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetRuntimeEnvironmentArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getRuntimeEnvironment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about the Runtime Environment
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRuntimeEnvironmentPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetRuntimeEnvironmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetRuntimeEnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetRuntimeEnvironmentPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getRuntimeEnvironmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the schedule identified by schedule name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchedule(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetScheduleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetScheduleArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getSchedule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the schedule identified by schedule name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchedulePlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetSchedulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetSchedulePlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getSchedulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a single software update configuration by name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2017-05-15-preview, 2019-06-01, 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSoftwareUpdateConfigurationByName(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetSoftwareUpdateConfigurationByNameArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetSoftwareUpdateConfigurationByNameResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetSoftwareUpdateConfigurationByNameArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getSoftwareUpdateConfigurationByName(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a single software update configuration by name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2017-05-15-preview, 2019-06-01, 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSoftwareUpdateConfigurationByNamePlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetSoftwareUpdateConfigurationByNamePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetSoftwareUpdateConfigurationByNameResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetSoftwareUpdateConfigurationByNamePlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getSoftwareUpdateConfigurationByNamePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the source control identified by source control name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2017-05-15-preview, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSourceControl(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetSourceControlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetSourceControlResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetSourceControlArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getSourceControl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the source control identified by source control name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2017-05-15-preview, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSourceControlPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetSourceControlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetSourceControlResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetSourceControlPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getSourceControlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the variable identified by variable name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVariable(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetVariableArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetVariableResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetVariableArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getVariable(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the variable identified by variable name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVariablePlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetVariablePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetVariableResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetVariablePlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getVariablePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the watcher identified by watcher name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWatcher(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetWatcherArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetWatcherResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetWatcherArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getWatcher(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the watcher identified by watcher name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWatcherPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetWatcherPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetWatcherResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetWatcherPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getWatcherPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the webhook identified by webhook name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWebhook(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetWebhookArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.GetWebhookResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetWebhookArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getWebhook(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the webhook identified by webhook name.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWebhookPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.GetWebhookPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.GetWebhookResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.GetWebhookPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.getWebhookPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the deleted runbooks for an automation account.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAutomationAccountDeletedRunbooks(args: Endofunction[com.pulumi.azurenative.automation.inputs.ListAutomationAccountDeletedRunbooksArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.ListAutomationAccountDeletedRunbooksResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ListAutomationAccountDeletedRunbooksArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.listAutomationAccountDeletedRunbooks(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the deleted runbooks for an automation account.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAutomationAccountDeletedRunbooksPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.ListAutomationAccountDeletedRunbooksPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.ListAutomationAccountDeletedRunbooksResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ListAutomationAccountDeletedRunbooksPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.listAutomationAccountDeletedRunbooksPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the automation keys for an account.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2021-06-22, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listKeyByAutomationAccount(args: Endofunction[com.pulumi.azurenative.automation.inputs.ListKeyByAutomationAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automation.outputs.ListKeyByAutomationAccountResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ListKeyByAutomationAccountArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.listKeyByAutomationAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the automation keys for an account.
     * 
     * Uses Azure REST API version 2024-10-23.
     * 
     * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2021-06-22, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listKeyByAutomationAccountPlain(args: Endofunction[com.pulumi.azurenative.automation.inputs.ListKeyByAutomationAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automation.outputs.ListKeyByAutomationAccountResult] =
      val argsBuilder = com.pulumi.azurenative.automation.inputs.ListKeyByAutomationAccountPlainArgs.builder
      com.pulumi.azurenative.automation.AutomationFunctions.listKeyByAutomationAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Definition of the certificate.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Certificate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.CertificateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.CertificateArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.automation.Certificate(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the connection.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Connection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.ConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.ConnectionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.automation.Connection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the connection type.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConnectionType(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.ConnectionTypeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.ConnectionTypeArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.automation.ConnectionType(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the credential.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Credential(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.CredentialArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.CredentialArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.automation.Credential(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the configuration type.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2015-10-31, 2019-06-01, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DscConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.DscConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.DscConfigurationArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.automation.DscConfiguration(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the dsc node configuration.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2015-10-31, 2018-01-15, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DscNodeConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.DscNodeConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.DscNodeConfigurationArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.automation.DscNodeConfiguration(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of hybrid runbook worker.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2021-06-22, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HybridRunbookWorker(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.HybridRunbookWorkerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.automation.HybridRunbookWorkerArgs.builder
    com.pulumi.azurenative.automation.HybridRunbookWorker(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of hybrid runbook worker group.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2021-06-22, 2022-02-22, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HybridRunbookWorkerGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.HybridRunbookWorkerGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.HybridRunbookWorkerGroupArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.automation.HybridRunbookWorkerGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the job schedule.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def JobSchedule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.JobScheduleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.automation.JobScheduleArgs.builder
    com.pulumi.azurenative.automation.JobSchedule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the module type.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Module(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.ModuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.ModuleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.automation.Module(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the Package type.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2023-05-15-preview.
   * 
   * Other available API versions: 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Package(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.PackageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.automation.PackageArgs.builder
    com.pulumi.azurenative.automation.Package(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the module type.
   * 
   * Uses Azure REST API version 2023-11-01. In version 2.x of the Azure Native provider, it used API version 2023-11-01.
   */
  inline def PowerShell72Module(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.PowerShell72ModuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.PowerShell72ModuleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.automation.PowerShell72Module(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A private endpoint connection
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2020-01-13-preview.
   * 
   * Other available API versions: 2020-01-13-preview, 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.automation.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.automation.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the module type.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2018-06-30, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Python2Package(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.Python2PackageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.Python2PackageArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.automation.Python2Package(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the module type.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Python3Package(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.Python3PackageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.Python3PackageArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.automation.Python3Package(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the runbook type.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2015-10-31, 2018-06-30, 2019-06-01, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Runbook(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.RunbookArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.RunbookArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.automation.Runbook(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the Runtime Environment type.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2023-05-15-preview.
   * 
   * Other available API versions: 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RuntimeEnvironment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.RuntimeEnvironmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.RuntimeEnvironmentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.automation.RuntimeEnvironment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the schedule.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Schedule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.ScheduleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.ScheduleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.automation.Schedule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Software update configuration properties.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2019-06-01.
   * 
   * Other available API versions: 2017-05-15-preview, 2019-06-01, 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SoftwareUpdateConfigurationByName(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.SoftwareUpdateConfigurationByNameArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.automation.SoftwareUpdateConfigurationByNameArgs.builder
    com.pulumi.azurenative.automation.SoftwareUpdateConfigurationByName(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the source control.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2017-05-15-preview, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SourceControl(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.SourceControlArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.automation.SourceControlArgs.builder
    com.pulumi.azurenative.automation.SourceControl(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the variable.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2022-08-08.
   * 
   * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2022-08-08, 2023-05-15-preview, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Variable(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.VariableArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.VariableArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.automation.Variable(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the watcher type.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2020-01-13-preview.
   * 
   * Other available API versions: 2015-10-31, 2019-06-01, 2020-01-13-preview, 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Watcher(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.WatcherArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.WatcherArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.automation.Watcher(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the webhook type.
   * 
   * Uses Azure REST API version 2024-10-23. In version 2.x of the Azure Native provider, it used API version 2015-10-31.
   * 
   * Other available API versions: 2015-10-31, 2023-05-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Webhook(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automation.WebhookArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automation.WebhookArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.automation.Webhook(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
