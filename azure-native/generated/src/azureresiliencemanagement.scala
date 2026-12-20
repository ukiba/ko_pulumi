package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object azureresiliencemanagement:
  object AzureresiliencemanagementFunctions:
    /**
     * Get a Drill
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2025-02-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDrill(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.GetDrillArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azureresiliencemanagement.outputs.GetDrillResult] =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.GetDrillArgs.builder
      com.pulumi.azurenative.azureresiliencemanagement.AzureresiliencemanagementFunctions.getDrill(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Drill
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2025-02-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDrillPlain(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.GetDrillPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azureresiliencemanagement.outputs.GetDrillResult] =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.GetDrillPlainArgs.builder
      com.pulumi.azurenative.azureresiliencemanagement.AzureresiliencemanagementFunctions.getDrillPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an Enrollment.
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnrollment(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.GetEnrollmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azureresiliencemanagement.outputs.GetEnrollmentResult] =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.GetEnrollmentArgs.builder
      com.pulumi.azurenative.azureresiliencemanagement.AzureresiliencemanagementFunctions.getEnrollment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an Enrollment.
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnrollmentPlain(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.GetEnrollmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azureresiliencemanagement.outputs.GetEnrollmentResult] =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.GetEnrollmentPlainArgs.builder
      com.pulumi.azurenative.azureresiliencemanagement.AzureresiliencemanagementFunctions.getEnrollmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a GoalAssignment
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2025-02-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGoalAssignment(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.GetGoalAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azureresiliencemanagement.outputs.GetGoalAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.GetGoalAssignmentArgs.builder
      com.pulumi.azurenative.azureresiliencemanagement.AzureresiliencemanagementFunctions.getGoalAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a GoalAssignment
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2025-02-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGoalAssignmentPlain(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.GetGoalAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azureresiliencemanagement.outputs.GetGoalAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.GetGoalAssignmentPlainArgs.builder
      com.pulumi.azurenative.azureresiliencemanagement.AzureresiliencemanagementFunctions.getGoalAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a GoalTemplate
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2025-02-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGoalTemplate(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.GetGoalTemplateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azureresiliencemanagement.outputs.GetGoalTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.GetGoalTemplateArgs.builder
      com.pulumi.azurenative.azureresiliencemanagement.AzureresiliencemanagementFunctions.getGoalTemplate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a GoalTemplate
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2025-02-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGoalTemplatePlain(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.GetGoalTemplatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azureresiliencemanagement.outputs.GetGoalTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.GetGoalTemplatePlainArgs.builder
      com.pulumi.azurenative.azureresiliencemanagement.AzureresiliencemanagementFunctions.getGoalTemplatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a RecoveryPlan
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2025-02-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRecoveryPlan(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.GetRecoveryPlanArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azureresiliencemanagement.outputs.GetRecoveryPlanResult] =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.GetRecoveryPlanArgs.builder
      com.pulumi.azurenative.azureresiliencemanagement.AzureresiliencemanagementFunctions.getRecoveryPlan(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a RecoveryPlan
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2025-02-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRecoveryPlanPlain(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.GetRecoveryPlanPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azureresiliencemanagement.outputs.GetRecoveryPlanResult] =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.GetRecoveryPlanPlainArgs.builder
      com.pulumi.azurenative.azureresiliencemanagement.AzureresiliencemanagementFunctions.getRecoveryPlanPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a UsagePlan
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUsagePlan(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.GetUsagePlanArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azureresiliencemanagement.outputs.GetUsagePlanResult] =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.GetUsagePlanArgs.builder
      com.pulumi.azurenative.azureresiliencemanagement.AzureresiliencemanagementFunctions.getUsagePlan(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a UsagePlan
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     * 
     * Other available API versions: 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUsagePlanPlain(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.GetUsagePlanPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azureresiliencemanagement.outputs.GetUsagePlanResult] =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.GetUsagePlanPlainArgs.builder
      com.pulumi.azurenative.azureresiliencemanagement.AzureresiliencemanagementFunctions.getUsagePlanPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Drill resource
   * 
   * Uses Azure REST API version 2026-03-01-preview.
   * 
   * Other available API versions: 2025-02-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:azureresiliencemanagement:Drill drill1 /providers/Microsoft.Management/serviceGroups/{serviceGroupName}/providers/Microsoft.AzureResilienceManagement/drills/{drillName}
   * ```
   */
  inline def Drill(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.DrillArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.DrillArgs.builder
    com.pulumi.azurenative.azureresiliencemanagement.Drill(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An enrollment that links a usage plan to a service group.
   * 
   * Uses Azure REST API version 2026-03-01-preview.
   * 
   * Other available API versions: 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Enrollment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.EnrollmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.EnrollmentArgs.builder
    com.pulumi.azurenative.azureresiliencemanagement.Enrollment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Goal assignment a AzureResilienceProviderHub resource
   * 
   * Uses Azure REST API version 2026-03-01-preview.
   * 
   * Other available API versions: 2025-02-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GoalAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.GoalAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.GoalAssignmentArgs.builder
    com.pulumi.azurenative.azureresiliencemanagement.GoalAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Goal template a AzureResilienceProviderHub resource
   * 
   * Uses Azure REST API version 2026-03-01-preview.
   * 
   * Other available API versions: 2025-02-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GoalTemplate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.GoalTemplateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.GoalTemplateArgs.builder
    com.pulumi.azurenative.azureresiliencemanagement.GoalTemplate(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a recovery orchestration plan resource in the Azure Resilience Management provider namespace.
   * 
   * Uses Azure REST API version 2026-03-01-preview.
   * 
   * Other available API versions: 2025-02-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:azureresiliencemanagement:RecoveryPlan samplePlanName /providers/Microsoft.Management/serviceGroups/{serviceGroupName}/providers/Microsoft.AzureResilienceManagement/recoveryPlans/{recoveryPlanName}
   * ```
   */
  inline def RecoveryPlan(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.RecoveryPlanArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.RecoveryPlanArgs.builder
    com.pulumi.azurenative.azureresiliencemanagement.RecoveryPlan(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A usage plan resource for Resiliency feature billing.
   * 
   * Uses Azure REST API version 2026-03-01-preview.
   * 
   * Other available API versions: 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureresiliencemanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def UsagePlan(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.UsagePlanArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.UsagePlanArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azureresiliencemanagement.UsagePlan(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
