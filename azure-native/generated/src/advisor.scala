package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object advisor:
  object AdvisorFunctions:
    /**
     * Get a existing Azure Advisor assessment.
     * 
     * Uses Azure REST API version 2023-09-01-preview.
     * 
     * Other available API versions: 2024-11-18-preview, 2025-05-01-preview, 2026-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native advisor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssessment(args: Endofunction[com.pulumi.azurenative.advisor.inputs.GetAssessmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.advisor.outputs.GetAssessmentResult] =
      val argsBuilder = com.pulumi.azurenative.advisor.inputs.GetAssessmentArgs.builder
      com.pulumi.azurenative.advisor.AdvisorFunctions.getAssessment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a existing Azure Advisor assessment.
     * 
     * Uses Azure REST API version 2023-09-01-preview.
     * 
     * Other available API versions: 2024-11-18-preview, 2025-05-01-preview, 2026-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native advisor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssessmentPlain(args: Endofunction[com.pulumi.azurenative.advisor.inputs.GetAssessmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.advisor.outputs.GetAssessmentResult] =
      val argsBuilder = com.pulumi.azurenative.advisor.inputs.GetAssessmentPlainArgs.builder
      com.pulumi.azurenative.advisor.AdvisorFunctions.getAssessmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Obtains the details of a suppression.
     * 
     * Uses Azure REST API version 2023-09-01-preview.
     * 
     * Other available API versions: 2023-01-01, 2024-11-18-preview, 2025-01-01, 2025-05-01-preview, 2026-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native advisor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSuppression(args: Endofunction[com.pulumi.azurenative.advisor.inputs.GetSuppressionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.advisor.outputs.GetSuppressionResult] =
      val argsBuilder = com.pulumi.azurenative.advisor.inputs.GetSuppressionArgs.builder
      com.pulumi.azurenative.advisor.AdvisorFunctions.getSuppression(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Obtains the details of a suppression.
     * 
     * Uses Azure REST API version 2023-09-01-preview.
     * 
     * Other available API versions: 2023-01-01, 2024-11-18-preview, 2025-01-01, 2025-05-01-preview, 2026-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native advisor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSuppressionPlain(args: Endofunction[com.pulumi.azurenative.advisor.inputs.GetSuppressionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.advisor.outputs.GetSuppressionResult] =
      val argsBuilder = com.pulumi.azurenative.advisor.inputs.GetSuppressionPlainArgs.builder
      com.pulumi.azurenative.advisor.AdvisorFunctions.getSuppressionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The Advisor assessment result data structure.
   * 
   * Uses Azure REST API version 2023-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-09-01-preview.
   * 
   * Other available API versions: 2024-11-18-preview, 2025-05-01-preview, 2026-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native advisor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Assessment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.advisor.AssessmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.advisor.AssessmentArgs.builder
    com.pulumi.azurenative.advisor.Assessment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The details of the snoozed or dismissed rule; for example, the duration, name, and GUID associated with the rule.
   * 
   * Uses Azure REST API version 2023-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-01.
   * 
   * Other available API versions: 2023-01-01, 2024-11-18-preview, 2025-01-01, 2025-05-01-preview, 2026-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native advisor [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Suppression(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.advisor.SuppressionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.advisor.SuppressionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.advisor.Suppression(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
