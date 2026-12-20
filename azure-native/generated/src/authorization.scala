package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object authorization:
  /**
   * Access Review History Definition.
   * 
   * Uses Azure REST API version 2021-12-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-12-01-preview.
   * 
   * Other available API versions: 2021-11-16-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:authorization:AccessReviewHistoryDefinitionById myresource1 /subscriptions/{subscriptionId}/providers/Microsoft.Authorization/accessReviewHistoryDefinitions/{historyDefinitionId}
   * ```
   */
  inline def AccessReviewHistoryDefinitionById(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.AccessReviewHistoryDefinitionByIdArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.AccessReviewHistoryDefinitionByIdArgs.builder
    com.pulumi.azurenative.authorization.AccessReviewHistoryDefinitionById(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Access Review Schedule Definition.
   * 
   * Uses Azure REST API version 2021-12-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-12-01-preview.
   * 
   * Other available API versions: 2021-03-01-preview, 2021-07-01-preview, 2021-11-16-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:authorization:AccessReviewScheduleDefinitionById myresource1 /subscriptions/{subscriptionId}/providers/Microsoft.Authorization/accessReviewScheduleDefinitions/{scheduleDefinitionId}
   * ```
   */
  inline def AccessReviewScheduleDefinitionById(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.AccessReviewScheduleDefinitionByIdArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.AccessReviewScheduleDefinitionByIdArgs.builder
    com.pulumi.azurenative.authorization.AccessReviewScheduleDefinitionById(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object AuthorizationFunctions:
    /**
     * Get access review history definition by definition Id
     * 
     * Uses Azure REST API version 2021-12-01-preview.
     * 
     * Other available API versions: 2021-11-16-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccessReviewHistoryDefinitionById(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetAccessReviewHistoryDefinitionByIdArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetAccessReviewHistoryDefinitionByIdResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetAccessReviewHistoryDefinitionByIdArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getAccessReviewHistoryDefinitionById(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get access review history definition by definition Id
     * 
     * Uses Azure REST API version 2021-12-01-preview.
     * 
     * Other available API versions: 2021-11-16-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccessReviewHistoryDefinitionByIdPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetAccessReviewHistoryDefinitionByIdPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetAccessReviewHistoryDefinitionByIdResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetAccessReviewHistoryDefinitionByIdPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getAccessReviewHistoryDefinitionByIdPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get single access review definition
     * 
     * Uses Azure REST API version 2021-12-01-preview.
     * 
     * Other available API versions: 2021-03-01-preview, 2021-07-01-preview, 2021-11-16-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccessReviewScheduleDefinitionById(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetAccessReviewScheduleDefinitionByIdArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetAccessReviewScheduleDefinitionByIdResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetAccessReviewScheduleDefinitionByIdArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getAccessReviewScheduleDefinitionById(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get single access review definition
     * 
     * Uses Azure REST API version 2021-12-01-preview.
     * 
     * Other available API versions: 2021-03-01-preview, 2021-07-01-preview, 2021-11-16-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccessReviewScheduleDefinitionByIdPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetAccessReviewScheduleDefinitionByIdPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetAccessReviewScheduleDefinitionByIdResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetAccessReviewScheduleDefinitionByIdPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getAccessReviewScheduleDefinitionByIdPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /** Use this function to get an Azure authentication token for the current login context. */
    inline def getClientToken(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetClientTokenArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetClientTokenResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetClientTokenArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getClientToken(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /** Use this function to get an Azure authentication token for the current login context. */
    inline def getClientTokenPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetClientTokenPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetClientTokenResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetClientTokenPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getClientTokenPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the specified deny assignment.
     * 
     * Uses Azure REST API version 2024-07-01-preview.
     */
    inline def getDenyAssignment(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetDenyAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetDenyAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetDenyAssignmentArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getDenyAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the specified deny assignment.
     * 
     * Uses Azure REST API version 2024-07-01-preview.
     */
    inline def getDenyAssignmentPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetDenyAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetDenyAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetDenyAssignmentPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getDenyAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a management lock at the resource group level.
     * 
     * Uses Azure REST API version 2020-05-01.
     */
    inline def getManagementLockAtResourceGroupLevel(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetManagementLockAtResourceGroupLevelArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetManagementLockAtResourceGroupLevelResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetManagementLockAtResourceGroupLevelArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getManagementLockAtResourceGroupLevel(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a management lock at the resource group level.
     * 
     * Uses Azure REST API version 2020-05-01.
     */
    inline def getManagementLockAtResourceGroupLevelPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetManagementLockAtResourceGroupLevelPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetManagementLockAtResourceGroupLevelResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetManagementLockAtResourceGroupLevelPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getManagementLockAtResourceGroupLevelPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the management lock of a resource or any level below resource.
     * 
     * Uses Azure REST API version 2020-05-01.
     */
    inline def getManagementLockAtResourceLevel(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetManagementLockAtResourceLevelArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetManagementLockAtResourceLevelResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetManagementLockAtResourceLevelArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getManagementLockAtResourceLevel(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the management lock of a resource or any level below resource.
     * 
     * Uses Azure REST API version 2020-05-01.
     */
    inline def getManagementLockAtResourceLevelPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetManagementLockAtResourceLevelPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetManagementLockAtResourceLevelResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetManagementLockAtResourceLevelPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getManagementLockAtResourceLevelPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a management lock at the subscription level.
     * 
     * Uses Azure REST API version 2020-05-01.
     */
    inline def getManagementLockAtSubscriptionLevel(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetManagementLockAtSubscriptionLevelArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetManagementLockAtSubscriptionLevelResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetManagementLockAtSubscriptionLevelArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getManagementLockAtSubscriptionLevel(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a management lock at the subscription level.
     * 
     * Uses Azure REST API version 2020-05-01.
     */
    inline def getManagementLockAtSubscriptionLevelPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetManagementLockAtSubscriptionLevelPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetManagementLockAtSubscriptionLevelResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetManagementLockAtSubscriptionLevelPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getManagementLockAtSubscriptionLevelPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a management lock by scope.
     * 
     * Uses Azure REST API version 2020-05-01.
     */
    inline def getManagementLockByScope(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetManagementLockByScopeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetManagementLockByScopeResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetManagementLockByScopeArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getManagementLockByScope(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a management lock by scope.
     * 
     * Uses Azure REST API version 2020-05-01.
     */
    inline def getManagementLockByScopePlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetManagementLockByScopePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetManagementLockByScopeResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetManagementLockByScopePlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getManagementLockByScopePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the specified role eligibility schedule request.
     * 
     * Uses Azure REST API version 2020-10-01.
     */
    inline def getPimRoleEligibilitySchedule(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPimRoleEligibilityScheduleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetPimRoleEligibilityScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPimRoleEligibilityScheduleArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPimRoleEligibilitySchedule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the specified role eligibility schedule request.
     * 
     * Uses Azure REST API version 2020-10-01.
     */
    inline def getPimRoleEligibilitySchedulePlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPimRoleEligibilitySchedulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetPimRoleEligibilityScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPimRoleEligibilitySchedulePlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPimRoleEligibilitySchedulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves a single policy assignment, given its name and the scope it was created at.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2020-09-01, 2021-06-01, 2022-06-01, 2023-04-01, 2024-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyAssignment(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicyAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetPolicyAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicyAssignmentArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicyAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves a single policy assignment, given its name and the scope it was created at.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2020-09-01, 2021-06-01, 2022-06-01, 2023-04-01, 2024-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyAssignmentPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicyAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetPolicyAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicyAssignmentPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicyAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves the policy definition in the given subscription with the given name.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2020-09-01, 2021-06-01, 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyDefinition(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetPolicyDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicyDefinition(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves the policy definition in the given subscription with the given name.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2020-09-01, 2021-06-01, 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyDefinitionPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetPolicyDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicyDefinitionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves the policy definition in the given management group with the given name.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2020-09-01, 2021-06-01, 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyDefinitionAtManagementGroup(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionAtManagementGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetPolicyDefinitionAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionAtManagementGroupArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicyDefinitionAtManagementGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves the policy definition in the given management group with the given name.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2020-09-01, 2021-06-01, 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyDefinitionAtManagementGroupPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionAtManagementGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetPolicyDefinitionAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionAtManagementGroupPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicyDefinitionAtManagementGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves the policy definition version in the given subscription with the given name.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyDefinitionVersion(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetPolicyDefinitionVersionResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionVersionArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicyDefinitionVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves the policy definition version in the given subscription with the given name.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyDefinitionVersionPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetPolicyDefinitionVersionResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionVersionPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicyDefinitionVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves the policy definition version in the given management group with the given name.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyDefinitionVersionAtManagementGroup(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionVersionAtManagementGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetPolicyDefinitionVersionAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionVersionAtManagementGroupArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicyDefinitionVersionAtManagementGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves the policy definition version in the given management group with the given name.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyDefinitionVersionAtManagementGroupPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionVersionAtManagementGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetPolicyDefinitionVersionAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicyDefinitionVersionAtManagementGroupPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicyDefinitionVersionAtManagementGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves a single policy exemption, given its name and the scope it was created at.
     * 
     * Uses Azure REST API version 2022-07-01-preview.
     * 
     * Other available API versions: 2020-07-01-preview, 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyExemption(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicyExemptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetPolicyExemptionResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicyExemptionArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicyExemption(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves a single policy exemption, given its name and the scope it was created at.
     * 
     * Uses Azure REST API version 2022-07-01-preview.
     * 
     * Other available API versions: 2020-07-01-preview, 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyExemptionPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicyExemptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetPolicyExemptionResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicyExemptionPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicyExemptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves the policy set definition in the given subscription with the given name.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2020-09-01, 2021-06-01, 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicySetDefinition(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetPolicySetDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicySetDefinition(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves the policy set definition in the given subscription with the given name.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2020-09-01, 2021-06-01, 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicySetDefinitionPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetPolicySetDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicySetDefinitionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves the policy set definition in the given management group with the given name.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2020-09-01, 2021-06-01, 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicySetDefinitionAtManagementGroup(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionAtManagementGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetPolicySetDefinitionAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionAtManagementGroupArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicySetDefinitionAtManagementGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves the policy set definition in the given management group with the given name.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2020-09-01, 2021-06-01, 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicySetDefinitionAtManagementGroupPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionAtManagementGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetPolicySetDefinitionAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionAtManagementGroupPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicySetDefinitionAtManagementGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves the policy set definition version in the given subscription with the given name and version.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicySetDefinitionVersion(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetPolicySetDefinitionVersionResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionVersionArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicySetDefinitionVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves the policy set definition version in the given subscription with the given name and version.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicySetDefinitionVersionPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetPolicySetDefinitionVersionResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionVersionPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicySetDefinitionVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves the policy set definition version in the given management group with the given name and version.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicySetDefinitionVersionAtManagementGroup(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionVersionAtManagementGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetPolicySetDefinitionVersionAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionVersionAtManagementGroupArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicySetDefinitionVersionAtManagementGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves the policy set definition version in the given management group with the given name and version.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicySetDefinitionVersionAtManagementGroupPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionVersionAtManagementGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetPolicySetDefinitionVersionAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPolicySetDefinitionVersionAtManagementGroupPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPolicySetDefinitionVersionAtManagementGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a single private link association
     * 
     * Uses Azure REST API version 2020-05-01.
     */
    inline def getPrivateLinkAssociation(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPrivateLinkAssociationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetPrivateLinkAssociationResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPrivateLinkAssociationArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPrivateLinkAssociation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a single private link association
     * 
     * Uses Azure REST API version 2020-05-01.
     */
    inline def getPrivateLinkAssociationPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetPrivateLinkAssociationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetPrivateLinkAssociationResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetPrivateLinkAssociationPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getPrivateLinkAssociationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a resource management private link(resource-level).
     * 
     * Uses Azure REST API version 2020-05-01.
     */
    inline def getResourceManagementPrivateLink(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetResourceManagementPrivateLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetResourceManagementPrivateLinkResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetResourceManagementPrivateLinkArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getResourceManagementPrivateLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a resource management private link(resource-level).
     * 
     * Uses Azure REST API version 2020-05-01.
     */
    inline def getResourceManagementPrivateLinkPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetResourceManagementPrivateLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetResourceManagementPrivateLinkResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetResourceManagementPrivateLinkPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getResourceManagementPrivateLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a role assignment by scope and name.
     * 
     * Uses Azure REST API version 2022-04-01.
     * 
     * Other available API versions: 2020-08-01-preview, 2020-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRoleAssignment(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetRoleAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetRoleAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetRoleAssignmentArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getRoleAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a role assignment by scope and name.
     * 
     * Uses Azure REST API version 2022-04-01.
     * 
     * Other available API versions: 2020-08-01-preview, 2020-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRoleAssignmentPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetRoleAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetRoleAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetRoleAssignmentPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getRoleAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get role definition by ID (GUID).
     * 
     * Uses Azure REST API version 2022-05-01-preview.
     * 
     * Other available API versions: 2022-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRoleDefinition(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetRoleDefinitionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetRoleDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetRoleDefinitionArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getRoleDefinition(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get role definition by ID (GUID).
     * 
     * Uses Azure REST API version 2022-05-01-preview.
     * 
     * Other available API versions: 2022-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRoleDefinitionPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetRoleDefinitionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetRoleDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetRoleDefinitionPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getRoleDefinitionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the specified role management policy for a resource scope
     * 
     * Uses Azure REST API version 2024-09-01-preview.
     * 
     * Other available API versions: 2020-10-01, 2020-10-01-preview, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRoleManagementPolicy(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetRoleManagementPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetRoleManagementPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetRoleManagementPolicyArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getRoleManagementPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the specified role management policy for a resource scope
     * 
     * Uses Azure REST API version 2024-09-01-preview.
     * 
     * Other available API versions: 2020-10-01, 2020-10-01-preview, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRoleManagementPolicyPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetRoleManagementPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetRoleManagementPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetRoleManagementPolicyPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getRoleManagementPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the specified role management policy assignment for a resource scope
     * 
     * Uses Azure REST API version 2024-09-01-preview.
     * 
     * Other available API versions: 2020-10-01, 2020-10-01-preview, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRoleManagementPolicyAssignment(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetRoleManagementPolicyAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetRoleManagementPolicyAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetRoleManagementPolicyAssignmentArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getRoleManagementPolicyAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the specified role management policy assignment for a resource scope
     * 
     * Uses Azure REST API version 2024-09-01-preview.
     * 
     * Other available API versions: 2020-10-01, 2020-10-01-preview, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRoleManagementPolicyAssignmentPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetRoleManagementPolicyAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetRoleManagementPolicyAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetRoleManagementPolicyAssignmentPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getRoleManagementPolicyAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get access review history definition by definition Id
     * 
     * Uses Azure REST API version 2021-12-01-preview.
     */
    inline def getScopeAccessReviewHistoryDefinitionById(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetScopeAccessReviewHistoryDefinitionByIdArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetScopeAccessReviewHistoryDefinitionByIdResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetScopeAccessReviewHistoryDefinitionByIdArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getScopeAccessReviewHistoryDefinitionById(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get access review history definition by definition Id
     * 
     * Uses Azure REST API version 2021-12-01-preview.
     */
    inline def getScopeAccessReviewHistoryDefinitionByIdPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetScopeAccessReviewHistoryDefinitionByIdPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetScopeAccessReviewHistoryDefinitionByIdResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetScopeAccessReviewHistoryDefinitionByIdPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getScopeAccessReviewHistoryDefinitionByIdPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get single access review definition
     * 
     * Uses Azure REST API version 2021-12-01-preview.
     */
    inline def getScopeAccessReviewScheduleDefinitionById(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetScopeAccessReviewScheduleDefinitionByIdArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetScopeAccessReviewScheduleDefinitionByIdResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetScopeAccessReviewScheduleDefinitionByIdArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getScopeAccessReviewScheduleDefinitionById(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get single access review definition
     * 
     * Uses Azure REST API version 2021-12-01-preview.
     */
    inline def getScopeAccessReviewScheduleDefinitionByIdPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetScopeAccessReviewScheduleDefinitionByIdPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetScopeAccessReviewScheduleDefinitionByIdResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetScopeAccessReviewScheduleDefinitionByIdPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getScopeAccessReviewScheduleDefinitionByIdPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves a single variable, given its name and the subscription it was created at.
     * 
     * Uses Azure REST API version 2022-08-01-preview.
     * 
     * Other available API versions: 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVariable(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetVariableArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetVariableResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetVariableArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getVariable(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves a single variable, given its name and the subscription it was created at.
     * 
     * Uses Azure REST API version 2022-08-01-preview.
     * 
     * Other available API versions: 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVariablePlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetVariablePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetVariableResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetVariablePlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getVariablePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves a single variable, given its name and the  management group it was created at.
     * 
     * Uses Azure REST API version 2022-08-01-preview.
     * 
     * Other available API versions: 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVariableAtManagementGroup(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetVariableAtManagementGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetVariableAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetVariableAtManagementGroupArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getVariableAtManagementGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves a single variable, given its name and the  management group it was created at.
     * 
     * Uses Azure REST API version 2022-08-01-preview.
     * 
     * Other available API versions: 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVariableAtManagementGroupPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetVariableAtManagementGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetVariableAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetVariableAtManagementGroupPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getVariableAtManagementGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves a single variable value; given its name, subscription it was created at and the variable it&#39;s created for.
     * 
     * Uses Azure REST API version 2022-08-01-preview.
     * 
     * Other available API versions: 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVariableValue(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetVariableValueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetVariableValueResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetVariableValueArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getVariableValue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves a single variable value; given its name, subscription it was created at and the variable it&#39;s created for.
     * 
     * Uses Azure REST API version 2022-08-01-preview.
     * 
     * Other available API versions: 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVariableValuePlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetVariableValuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetVariableValueResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetVariableValuePlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getVariableValuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves a single variable value; given its name,  management group it was created at and the variable it&#39;s created for.
     * 
     * Uses Azure REST API version 2022-08-01-preview.
     * 
     * Other available API versions: 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVariableValueAtManagementGroup(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetVariableValueAtManagementGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.GetVariableValueAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetVariableValueAtManagementGroupArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getVariableValueAtManagementGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves a single variable value; given its name,  management group it was created at and the variable it&#39;s created for.
     * 
     * Uses Azure REST API version 2022-08-01-preview.
     * 
     * Other available API versions: 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVariableValueAtManagementGroupPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.GetVariableValueAtManagementGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.GetVariableValueAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.GetVariableValueAtManagementGroupPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.getVariableValueAtManagementGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation lists all the policy definition versions for all policy definitions within a subscription.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPolicyDefinitionVersionAll(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ListPolicyDefinitionVersionAllArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.ListPolicyDefinitionVersionAllResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ListPolicyDefinitionVersionAllArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.listPolicyDefinitionVersionAll(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation lists all the policy definition versions for all policy definitions within a subscription.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPolicyDefinitionVersionAllPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ListPolicyDefinitionVersionAllPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.ListPolicyDefinitionVersionAllResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ListPolicyDefinitionVersionAllPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.listPolicyDefinitionVersionAllPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation lists all the policy definition versions for all policy definitions at the management group scope.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPolicyDefinitionVersionAllAtManagementGroup(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ListPolicyDefinitionVersionAllAtManagementGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.ListPolicyDefinitionVersionAllAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ListPolicyDefinitionVersionAllAtManagementGroupArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.listPolicyDefinitionVersionAllAtManagementGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation lists all the policy definition versions for all policy definitions at the management group scope.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPolicyDefinitionVersionAllAtManagementGroupPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ListPolicyDefinitionVersionAllAtManagementGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.ListPolicyDefinitionVersionAllAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ListPolicyDefinitionVersionAllAtManagementGroupPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.listPolicyDefinitionVersionAllAtManagementGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation lists all the built-in policy definition versions for all built-in policy definitions.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPolicyDefinitionVersionAllBuiltins(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ListPolicyDefinitionVersionAllBuiltinsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.ListPolicyDefinitionVersionAllBuiltinsResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ListPolicyDefinitionVersionAllBuiltinsArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.listPolicyDefinitionVersionAllBuiltins(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation lists all the built-in policy definition versions for all built-in policy definitions.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPolicyDefinitionVersionAllBuiltinsPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ListPolicyDefinitionVersionAllBuiltinsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.ListPolicyDefinitionVersionAllBuiltinsResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ListPolicyDefinitionVersionAllBuiltinsPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.listPolicyDefinitionVersionAllBuiltinsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation lists all the policy set definition versions for all policy set definitions within a subscription.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPolicySetDefinitionVersionAll(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ListPolicySetDefinitionVersionAllArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.ListPolicySetDefinitionVersionAllResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ListPolicySetDefinitionVersionAllArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.listPolicySetDefinitionVersionAll(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation lists all the policy set definition versions for all policy set definitions within a subscription.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPolicySetDefinitionVersionAllPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ListPolicySetDefinitionVersionAllPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.ListPolicySetDefinitionVersionAllResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ListPolicySetDefinitionVersionAllPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.listPolicySetDefinitionVersionAllPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation lists all the policy set definition versions for all policy set definitions at the management group scope.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPolicySetDefinitionVersionAllAtManagementGroup(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ListPolicySetDefinitionVersionAllAtManagementGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.ListPolicySetDefinitionVersionAllAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ListPolicySetDefinitionVersionAllAtManagementGroupArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.listPolicySetDefinitionVersionAllAtManagementGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation lists all the policy set definition versions for all policy set definitions at the management group scope.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPolicySetDefinitionVersionAllAtManagementGroupPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ListPolicySetDefinitionVersionAllAtManagementGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.ListPolicySetDefinitionVersionAllAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ListPolicySetDefinitionVersionAllAtManagementGroupPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.listPolicySetDefinitionVersionAllAtManagementGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation lists all the built-in policy set definition versions for all built-in policy set definitions.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPolicySetDefinitionVersionAllBuiltins(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ListPolicySetDefinitionVersionAllBuiltinsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.ListPolicySetDefinitionVersionAllBuiltinsResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ListPolicySetDefinitionVersionAllBuiltinsArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.listPolicySetDefinitionVersionAllBuiltins(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation lists all the built-in policy set definition versions for all built-in policy set definitions.
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPolicySetDefinitionVersionAllBuiltinsPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ListPolicySetDefinitionVersionAllBuiltinsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.ListPolicySetDefinitionVersionAllBuiltinsResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ListPolicySetDefinitionVersionAllBuiltinsPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.listPolicySetDefinitionVersionAllBuiltinsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /** Use this function to list all subscriptions for the authenticated account. See https://learn.microsoft.com/en-us/rest/api/resources/subscriptions/list for details. */
    inline def listSubscriptions(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ListSubscriptionsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.authorization.outputs.ListSubscriptionsResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ListSubscriptionsArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.listSubscriptions(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /** Use this function to list all subscriptions for the authenticated account. See https://learn.microsoft.com/en-us/rest/api/resources/subscriptions/list for details. */
    inline def listSubscriptionsPlain(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ListSubscriptionsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.authorization.outputs.ListSubscriptionsResult] =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ListSubscriptionsPlainArgs.builder
      com.pulumi.azurenative.authorization.AuthorizationFunctions.listSubscriptionsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Deny Assignment
   * 
   * Uses Azure REST API version 2024-07-01-preview.
   */
  inline def DenyAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.DenyAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.DenyAssignmentArgs.builder
    com.pulumi.azurenative.authorization.DenyAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The lock information.
   * 
   * Uses Azure REST API version 2020-05-01. In version 2.x of the Azure Native provider, it used API version 2020-05-01.
   */
  inline def ManagementLockAtResourceGroupLevel(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.ManagementLockAtResourceGroupLevelArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.ManagementLockAtResourceGroupLevelArgs.builder
    com.pulumi.azurenative.authorization.ManagementLockAtResourceGroupLevel(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The lock information.
   * 
   * Uses Azure REST API version 2020-05-01. In version 2.x of the Azure Native provider, it used API version 2020-05-01.
   */
  inline def ManagementLockAtResourceLevel(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.ManagementLockAtResourceLevelArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.ManagementLockAtResourceLevelArgs.builder
    com.pulumi.azurenative.authorization.ManagementLockAtResourceLevel(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The lock information.
   * 
   * Uses Azure REST API version 2020-05-01. In version 2.x of the Azure Native provider, it used API version 2020-05-01.
   */
  inline def ManagementLockAtSubscriptionLevel(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.ManagementLockAtSubscriptionLevelArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.ManagementLockAtSubscriptionLevelArgs.builder
    com.pulumi.azurenative.authorization.ManagementLockAtSubscriptionLevel(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The lock information.
   * 
   * Uses Azure REST API version 2020-05-01. In version 2.x of the Azure Native provider, it used API version 2020-05-01.
   */
  inline def ManagementLockByScope(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.ManagementLockByScopeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.ManagementLockByScopeArgs.builder
    com.pulumi.azurenative.authorization.ManagementLockByScope(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A PIM (Privileged Identity Management) Role Eligibility Schedule.
   * 
   * Role Eligibility Schedules are used to limit standing administrator access to privileged roles in Azure PIM. See
   * [here](https://learn.microsoft.com/en-us/rest/api/authorization/privileged-role-eligibility-rest-sample) for details.
   * 
   * A Role Eligibility Schedule is uniquely defined by scope, principal, and role. At present, only one instance of this
   * resource can exist for a given scope|principal|role tuple.
   * 
   * Note that this resource cannot be updated. Each change leads to a recreation.
   * 
   * Internally, this resource uses the
   * [Role Eligibility Schedule Requests](https://learn.microsoft.com/en-us/rest/api/authorization/role-eligibility-schedule-requests?view=rest-authorization-2020-10-01)
   * API to create and delete the schedules.
   * 
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:authorization:PimRoleEligibilitySchedule 64caffb6-55c0-4deb-a585-68e948ea1ad6 /{scope}/providers/Microsoft.Authorization/roleEligibilityScheduleRequests/{roleEligibilityScheduleRequestName}
   * ```
   */
  inline def PimRoleEligibilitySchedule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.PimRoleEligibilityScheduleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.PimRoleEligibilityScheduleArgs.builder
    com.pulumi.azurenative.authorization.PimRoleEligibilitySchedule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The policy assignment.
   * 
   * Uses Azure REST API version 2025-01-01. In version 2.x of the Azure Native provider, it used API version 2022-06-01.
   * 
   * Other available API versions: 2020-09-01, 2021-06-01, 2022-06-01, 2023-04-01, 2024-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PolicyAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.PolicyAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.PolicyAssignmentArgs.builder
    com.pulumi.azurenative.authorization.PolicyAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The policy definition.
   * 
   * Uses Azure REST API version 2025-01-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2020-09-01, 2021-06-01, 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PolicyDefinition(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.PolicyDefinitionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.PolicyDefinitionArgs.builder
    com.pulumi.azurenative.authorization.PolicyDefinition(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The policy definition.
   * 
   * Uses Azure REST API version 2025-01-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2020-09-01, 2021-06-01, 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PolicyDefinitionAtManagementGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.PolicyDefinitionAtManagementGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.PolicyDefinitionAtManagementGroupArgs.builder
    com.pulumi.azurenative.authorization.PolicyDefinitionAtManagementGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The ID of the policy definition version.
   * 
   * Uses Azure REST API version 2025-01-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PolicyDefinitionVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.PolicyDefinitionVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.PolicyDefinitionVersionArgs.builder
    com.pulumi.azurenative.authorization.PolicyDefinitionVersion(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The ID of the policy definition version.
   * 
   * Uses Azure REST API version 2025-01-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PolicyDefinitionVersionAtManagementGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.PolicyDefinitionVersionAtManagementGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.PolicyDefinitionVersionAtManagementGroupArgs.builder
    com.pulumi.azurenative.authorization.PolicyDefinitionVersionAtManagementGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The policy exemption.
   * 
   * Uses Azure REST API version 2022-07-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-07-01-preview.
   * 
   * Other available API versions: 2020-07-01-preview, 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PolicyExemption(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.PolicyExemptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.PolicyExemptionArgs.builder
    com.pulumi.azurenative.authorization.PolicyExemption(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The policy set definition.
   * 
   * Uses Azure REST API version 2025-01-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2020-09-01, 2021-06-01, 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PolicySetDefinition(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.PolicySetDefinitionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.PolicySetDefinitionArgs.builder
    com.pulumi.azurenative.authorization.PolicySetDefinition(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The policy set definition.
   * 
   * Uses Azure REST API version 2025-01-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2020-09-01, 2021-06-01, 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PolicySetDefinitionAtManagementGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.PolicySetDefinitionAtManagementGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.PolicySetDefinitionAtManagementGroupArgs.builder
    com.pulumi.azurenative.authorization.PolicySetDefinitionAtManagementGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The policy set definition version.
   * 
   * Uses Azure REST API version 2025-01-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PolicySetDefinitionVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.PolicySetDefinitionVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.PolicySetDefinitionVersionArgs.builder
    com.pulumi.azurenative.authorization.PolicySetDefinitionVersion(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The policy set definition version.
   * 
   * Uses Azure REST API version 2025-01-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2024-05-01, 2025-03-01, 2025-11-01, 2025-12-01-preview, 2026-01-01-preview, 2026-06-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PolicySetDefinitionVersionAtManagementGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.PolicySetDefinitionVersionAtManagementGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.PolicySetDefinitionVersionAtManagementGroupArgs.builder
    com.pulumi.azurenative.authorization.PolicySetDefinitionVersionAtManagementGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** Uses Azure REST API version 2020-05-01. In version 2.x of the Azure Native provider, it used API version 2020-05-01. */
  inline def PrivateLinkAssociation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.PrivateLinkAssociationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.PrivateLinkAssociationArgs.builder
    com.pulumi.azurenative.authorization.PrivateLinkAssociation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** Uses Azure REST API version 2020-05-01. In version 2.x of the Azure Native provider, it used API version 2020-05-01. */
  inline def ResourceManagementPrivateLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.ResourceManagementPrivateLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.ResourceManagementPrivateLinkArgs.builder
    com.pulumi.azurenative.authorization.ResourceManagementPrivateLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Role Assignments
   * 
   * Uses Azure REST API version 2022-04-01. In version 2.x of the Azure Native provider, it used API version 2022-04-01.
   * 
   * Other available API versions: 2020-08-01-preview, 2020-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RoleAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.RoleAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.RoleAssignmentArgs.builder
    com.pulumi.azurenative.authorization.RoleAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Role definition.
   * 
   * Uses Azure REST API version 2022-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-01-preview.
   * 
   * Other available API versions: 2022-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RoleDefinition(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.RoleDefinitionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.RoleDefinitionArgs.builder
    com.pulumi.azurenative.authorization.RoleDefinition(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Role management policy
   * 
   * Uses Azure REST API version 2024-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-09-01-preview.
   * 
   * Other available API versions: 2020-10-01, 2020-10-01-preview, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RoleManagementPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.RoleManagementPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.RoleManagementPolicyArgs.builder
    com.pulumi.azurenative.authorization.RoleManagementPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Role management policy
   * 
   * Uses Azure REST API version 2024-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2020-10-01.
   * 
   * Other available API versions: 2020-10-01, 2020-10-01-preview, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RoleManagementPolicyAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.RoleManagementPolicyAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.RoleManagementPolicyAssignmentArgs.builder
    com.pulumi.azurenative.authorization.RoleManagementPolicyAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Access Review History Definition.
   * 
   * Uses Azure REST API version 2021-12-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-12-01-preview.
   */
  inline def ScopeAccessReviewHistoryDefinitionById(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.ScopeAccessReviewHistoryDefinitionByIdArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.ScopeAccessReviewHistoryDefinitionByIdArgs.builder
    com.pulumi.azurenative.authorization.ScopeAccessReviewHistoryDefinitionById(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Access Review Schedule Definition.
   * 
   * Uses Azure REST API version 2021-12-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-12-01-preview.
   */
  inline def ScopeAccessReviewScheduleDefinitionById(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.ScopeAccessReviewScheduleDefinitionByIdArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.ScopeAccessReviewScheduleDefinitionByIdArgs.builder
    com.pulumi.azurenative.authorization.ScopeAccessReviewScheduleDefinitionById(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The variable.
   * 
   * Uses Azure REST API version 2022-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-08-01-preview.
   * 
   * Other available API versions: 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Variable(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.VariableArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.VariableArgs.builder
    com.pulumi.azurenative.authorization.Variable(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The variable.
   * 
   * Uses Azure REST API version 2022-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-08-01-preview.
   * 
   * Other available API versions: 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VariableAtManagementGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.VariableAtManagementGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.VariableAtManagementGroupArgs.builder
    com.pulumi.azurenative.authorization.VariableAtManagementGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The variable value.
   * 
   * Uses Azure REST API version 2022-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-08-01-preview.
   * 
   * Other available API versions: 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VariableValue(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.VariableValueArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.VariableValueArgs.builder
    com.pulumi.azurenative.authorization.VariableValue(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The variable value.
   * 
   * Uses Azure REST API version 2022-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-08-01-preview.
   * 
   * Other available API versions: 2024-12-01-preview, 2025-12-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native authorization [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VariableValueAtManagementGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.authorization.VariableValueAtManagementGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.authorization.VariableValueAtManagementGroupArgs.builder
    com.pulumi.azurenative.authorization.VariableValueAtManagementGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
