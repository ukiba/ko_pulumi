package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object confidentialledger:
  object ConfidentialledgerFunctions:
    /**
     * Retrieves the properties of a Confidential Ledger.
     * 
     * Uses Azure REST API version 2023-06-28-preview.
     * 
     * Other available API versions: 2022-05-13, 2022-09-08-preview, 2023-01-26-preview, 2024-07-09-preview, 2024-09-19-preview, 2025-06-10-preview, 2026-02-23, 2026-05-22-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confidentialledger [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLedger(args: Endofunction[com.pulumi.azurenative.confidentialledger.inputs.GetLedgerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confidentialledger.outputs.GetLedgerResult] =
      val argsBuilder = com.pulumi.azurenative.confidentialledger.inputs.GetLedgerArgs.builder
      com.pulumi.azurenative.confidentialledger.ConfidentialledgerFunctions.getLedger(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves the properties of a Confidential Ledger.
     * 
     * Uses Azure REST API version 2023-06-28-preview.
     * 
     * Other available API versions: 2022-05-13, 2022-09-08-preview, 2023-01-26-preview, 2024-07-09-preview, 2024-09-19-preview, 2025-06-10-preview, 2026-02-23, 2026-05-22-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confidentialledger [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLedgerPlain(args: Endofunction[com.pulumi.azurenative.confidentialledger.inputs.GetLedgerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confidentialledger.outputs.GetLedgerResult] =
      val argsBuilder = com.pulumi.azurenative.confidentialledger.inputs.GetLedgerPlainArgs.builder
      com.pulumi.azurenative.confidentialledger.ConfidentialledgerFunctions.getLedgerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves the properties of a Managed CCF app.
     * 
     * Uses Azure REST API version 2023-06-28-preview.
     * 
     * Other available API versions: 2022-09-08-preview, 2023-01-26-preview, 2024-07-09-preview, 2024-09-19-preview, 2025-06-10-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confidentialledger [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedCCF(args: Endofunction[com.pulumi.azurenative.confidentialledger.inputs.GetManagedCCFArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confidentialledger.outputs.GetManagedCCFResult] =
      val argsBuilder = com.pulumi.azurenative.confidentialledger.inputs.GetManagedCCFArgs.builder
      com.pulumi.azurenative.confidentialledger.ConfidentialledgerFunctions.getManagedCCF(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves the properties of a Managed CCF app.
     * 
     * Uses Azure REST API version 2023-06-28-preview.
     * 
     * Other available API versions: 2022-09-08-preview, 2023-01-26-preview, 2024-07-09-preview, 2024-09-19-preview, 2025-06-10-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confidentialledger [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedCCFPlain(args: Endofunction[com.pulumi.azurenative.confidentialledger.inputs.GetManagedCCFPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confidentialledger.outputs.GetManagedCCFResult] =
      val argsBuilder = com.pulumi.azurenative.confidentialledger.inputs.GetManagedCCFPlainArgs.builder
      com.pulumi.azurenative.confidentialledger.ConfidentialledgerFunctions.getManagedCCFPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Confidential Ledger. Contains the properties of Confidential Ledger Resource.
   * 
   * Uses Azure REST API version 2023-06-28-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-13.
   * 
   * Other available API versions: 2022-05-13, 2022-09-08-preview, 2023-01-26-preview, 2024-07-09-preview, 2024-09-19-preview, 2025-06-10-preview, 2026-02-23, 2026-05-22-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confidentialledger [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Ledger(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.confidentialledger.LedgerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.confidentialledger.LedgerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.confidentialledger.Ledger(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Managed CCF. Contains the properties of Managed CCF Resource.
   * 
   * Uses Azure REST API version 2023-06-28-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-26-preview.
   * 
   * Other available API versions: 2022-09-08-preview, 2023-01-26-preview, 2024-07-09-preview, 2024-09-19-preview, 2025-06-10-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confidentialledger [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:confidentialledger:ManagedCCF DummyLedgerName /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.ConfidentialLedger/managedCCFs/{appName}
   * ```
   */
  inline def ManagedCCF(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.confidentialledger.ManagedCCFArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.confidentialledger.ManagedCCFArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.confidentialledger.ManagedCCF(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
