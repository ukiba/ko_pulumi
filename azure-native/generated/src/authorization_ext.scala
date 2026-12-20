package org.ukiba.ko_pulumi
package azurenative

object authorization_ext:
  extension (builder: com.pulumi.azurenative.authorization.AccessReviewHistoryDefinitionByIdArgs.Builder)
    /**
     * @param instances Set of access review history instances for this history definition.
     * @return builder
     */
    inline def instances(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewHistoryInstanceArgs.Builder]*):
        com.pulumi.azurenative.authorization.AccessReviewHistoryDefinitionByIdArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewHistoryInstanceArgs.builder
      builder.instances(args.map(_(argsBuilder).build)*)

    /**
     * @param range Access Review History Definition recurrence settings.
     * @return builder
     */
    inline def range(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewRecurrenceRangeArgs.Builder]):
        com.pulumi.azurenative.authorization.AccessReviewHistoryDefinitionByIdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewRecurrenceRangeArgs.builder
      builder.range(args(argsBuilder).build)

    /**
     * @param scopes A collection of scopes used when selecting review history data
     * @return builder
     */
    inline def scopes(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewScopeArgs.Builder]*):
        com.pulumi.azurenative.authorization.AccessReviewHistoryDefinitionByIdArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewScopeArgs.builder
      builder.scopes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.AccessReviewScheduleDefinitionByIdArgs.Builder)
    /**
     * @param backupReviewers This is the collection of backup reviewers.
     * @return builder
     */
    inline def backupReviewers(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewReviewerArgs.Builder]*):
        com.pulumi.azurenative.authorization.AccessReviewScheduleDefinitionByIdArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewReviewerArgs.builder
      builder.backupReviewers(args.map(_(argsBuilder).build)*)

    /**
     * @param instances This is the collection of instances returned when one does an expand on it.
     * @return builder
     */
    inline def instances(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewInstanceArgs.Builder]*):
        com.pulumi.azurenative.authorization.AccessReviewScheduleDefinitionByIdArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewInstanceArgs.builder
      builder.instances(args.map(_(argsBuilder).build)*)

    /**
     * @param range Access Review schedule definition recurrence range.
     * @return builder
     */
    inline def range(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewRecurrenceRangeArgs.Builder]):
        com.pulumi.azurenative.authorization.AccessReviewScheduleDefinitionByIdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewRecurrenceRangeArgs.builder
      builder.range(args(argsBuilder).build)

    /**
     * @param reviewers This is the collection of reviewers.
     * @return builder
     */
    inline def reviewers(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewReviewerArgs.Builder]*):
        com.pulumi.azurenative.authorization.AccessReviewScheduleDefinitionByIdArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewReviewerArgs.builder
      builder.reviewers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.DenyAssignmentArgs.Builder)
    /**
     * @param excludePrincipals Array of principals to which the deny assignment does not apply.
     * @return builder
     */
    inline def excludePrincipals(args: Endofunction[com.pulumi.azurenative.authorization.inputs.DenyAssignmentPrincipalArgs.Builder]*):
        com.pulumi.azurenative.authorization.DenyAssignmentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.DenyAssignmentPrincipalArgs.builder
      builder.excludePrincipals(args.map(_(argsBuilder).build)*)

    /**
     * @param permissions An array of permissions that are denied by the deny assignment.
     * @return builder
     */
    inline def permissions(args: Endofunction[com.pulumi.azurenative.authorization.inputs.DenyAssignmentPermissionArgs.Builder]*):
        com.pulumi.azurenative.authorization.DenyAssignmentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.DenyAssignmentPermissionArgs.builder
      builder.permissions(args.map(_(argsBuilder).build)*)

    /**
     * @param principals Array of principals to which the deny assignment applies.
     * @return builder
     */
    inline def principals(args: Endofunction[com.pulumi.azurenative.authorization.inputs.DenyAssignmentPrincipalArgs.Builder]*):
        com.pulumi.azurenative.authorization.DenyAssignmentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.DenyAssignmentPrincipalArgs.builder
      builder.principals(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.ManagementLockAtResourceGroupLevelArgs.Builder)
    /**
     * @param owners The owners of the lock.
     * @return builder
     */
    inline def owners(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ManagementLockOwnerArgs.Builder]*):
        com.pulumi.azurenative.authorization.ManagementLockAtResourceGroupLevelArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.ManagementLockOwnerArgs.builder
      builder.owners(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.ManagementLockAtResourceLevelArgs.Builder)
    /**
     * @param owners The owners of the lock.
     * @return builder
     */
    inline def owners(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ManagementLockOwnerArgs.Builder]*):
        com.pulumi.azurenative.authorization.ManagementLockAtResourceLevelArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.ManagementLockOwnerArgs.builder
      builder.owners(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.ManagementLockAtSubscriptionLevelArgs.Builder)
    /**
     * @param owners The owners of the lock.
     * @return builder
     */
    inline def owners(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ManagementLockOwnerArgs.Builder]*):
        com.pulumi.azurenative.authorization.ManagementLockAtSubscriptionLevelArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.ManagementLockOwnerArgs.builder
      builder.owners(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.ManagementLockByScopeArgs.Builder)
    /**
     * @param owners The owners of the lock.
     * @return builder
     */
    inline def owners(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ManagementLockOwnerArgs.Builder]*):
        com.pulumi.azurenative.authorization.ManagementLockByScopeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.ManagementLockOwnerArgs.builder
      builder.owners(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.PimRoleEligibilityScheduleArgs.Builder)
    /**
     * @param scheduleInfo Schedule info of the role eligibility schedule
     * @return builder
     */
    inline def scheduleInfo(args: Endofunction[com.pulumi.azurenative.authorization.inputs.RoleEligibilityScheduleRequestPropertiesScheduleInfoArgs.Builder]):
        com.pulumi.azurenative.authorization.PimRoleEligibilityScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.RoleEligibilityScheduleRequestPropertiesScheduleInfoArgs.builder
      builder.scheduleInfo(args(argsBuilder).build)

    /**
     * @param ticketInfo Ticket Info of the role eligibility
     * @return builder
     */
    inline def ticketInfo(args: Endofunction[com.pulumi.azurenative.authorization.inputs.RoleEligibilityScheduleRequestPropertiesTicketInfoArgs.Builder]):
        com.pulumi.azurenative.authorization.PimRoleEligibilityScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.RoleEligibilityScheduleRequestPropertiesTicketInfoArgs.builder
      builder.ticketInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.authorization.PolicyAssignmentArgs.Builder)
    /**
     * @param identity The managed identity associated with the policy assignment.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.authorization.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.authorization.PolicyAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param nonComplianceMessages The messages that describe why a resource is non-compliant with the policy.
     * @return builder
     */
    inline def nonComplianceMessages(args: Endofunction[com.pulumi.azurenative.authorization.inputs.NonComplianceMessageArgs.Builder]*):
        com.pulumi.azurenative.authorization.PolicyAssignmentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.NonComplianceMessageArgs.builder
      builder.nonComplianceMessages(args.map(_(argsBuilder).build)*)

    /**
     * @param overrides The policy property value override.
     * @return builder
     */
    inline def overrides(args: Endofunction[com.pulumi.azurenative.authorization.inputs.OverrideArgs.Builder]*):
        com.pulumi.azurenative.authorization.PolicyAssignmentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.OverrideArgs.builder
      builder.overrides(args.map(_(argsBuilder).build)*)

    /**
     * @param parameters The parameter values for the assigned policy rule. The keys are the parameter names.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.authorization.inputs.ParameterValuesValueArgs.Builder, com.pulumi.azurenative.authorization.inputs.ParameterValuesValueArgs]]):
        com.pulumi.azurenative.authorization.PolicyAssignmentArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.authorization.inputs.ParameterValuesValueArgs.builder).build)).asJava)

    /**
     * @param resourceSelectors The resource selector list to filter policies by resource properties.
     * @return builder
     */
    inline def resourceSelectors(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ResourceSelectorArgs.Builder]*):
        com.pulumi.azurenative.authorization.PolicyAssignmentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.ResourceSelectorArgs.builder
      builder.resourceSelectors(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.PolicyDefinitionArgs.Builder)
    /**
     * @param parameters The parameter definitions for parameters used in the policy rule. The keys are the parameter names.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.Builder, com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs]]):
        com.pulumi.azurenative.authorization.PolicyDefinitionArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.authorization.PolicyDefinitionAtManagementGroupArgs.Builder)
    /**
     * @param parameters The parameter definitions for parameters used in the policy rule. The keys are the parameter names.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.Builder, com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs]]):
        com.pulumi.azurenative.authorization.PolicyDefinitionAtManagementGroupArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.authorization.PolicyDefinitionVersionArgs.Builder)
    /**
     * @param parameters The parameter definitions for parameters used in the policy rule. The keys are the parameter names.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.Builder, com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs]]):
        com.pulumi.azurenative.authorization.PolicyDefinitionVersionArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.authorization.PolicyDefinitionVersionAtManagementGroupArgs.Builder)
    /**
     * @param parameters The parameter definitions for parameters used in the policy rule. The keys are the parameter names.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.Builder, com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs]]):
        com.pulumi.azurenative.authorization.PolicyDefinitionVersionAtManagementGroupArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.authorization.PolicyExemptionArgs.Builder)
    /**
     * @param resourceSelectors The resource selector list to filter policies by resource properties.
     * @return builder
     */
    inline def resourceSelectors(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ResourceSelectorArgs.Builder]*):
        com.pulumi.azurenative.authorization.PolicyExemptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.ResourceSelectorArgs.builder
      builder.resourceSelectors(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.PolicySetDefinitionArgs.Builder)
    /**
     * @param parameters The policy set definition parameters that can be used in policy definition references.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.Builder, com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs]]):
        com.pulumi.azurenative.authorization.PolicySetDefinitionArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.builder).build)).asJava)

    /**
     * @param policyDefinitionGroups The metadata describing groups of policy definition references within the policy set definition.
     * @return builder
     */
    inline def policyDefinitionGroups(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PolicyDefinitionGroupArgs.Builder]*):
        com.pulumi.azurenative.authorization.PolicySetDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.PolicyDefinitionGroupArgs.builder
      builder.policyDefinitionGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param policyDefinitions An array of policy definition references.
     * @return builder
     */
    inline def policyDefinitions(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PolicyDefinitionReferenceArgs.Builder]*):
        com.pulumi.azurenative.authorization.PolicySetDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.PolicyDefinitionReferenceArgs.builder
      builder.policyDefinitions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.PolicySetDefinitionAtManagementGroupArgs.Builder)
    /**
     * @param parameters The policy set definition parameters that can be used in policy definition references.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.Builder, com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs]]):
        com.pulumi.azurenative.authorization.PolicySetDefinitionAtManagementGroupArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.builder).build)).asJava)

    /**
     * @param policyDefinitionGroups The metadata describing groups of policy definition references within the policy set definition.
     * @return builder
     */
    inline def policyDefinitionGroups(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PolicyDefinitionGroupArgs.Builder]*):
        com.pulumi.azurenative.authorization.PolicySetDefinitionAtManagementGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.PolicyDefinitionGroupArgs.builder
      builder.policyDefinitionGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param policyDefinitions An array of policy definition references.
     * @return builder
     */
    inline def policyDefinitions(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PolicyDefinitionReferenceArgs.Builder]*):
        com.pulumi.azurenative.authorization.PolicySetDefinitionAtManagementGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.PolicyDefinitionReferenceArgs.builder
      builder.policyDefinitions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.PolicySetDefinitionVersionArgs.Builder)
    /**
     * @param parameters The policy set definition parameters that can be used in policy definition references.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.Builder, com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs]]):
        com.pulumi.azurenative.authorization.PolicySetDefinitionVersionArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.builder).build)).asJava)

    /**
     * @param policyDefinitionGroups The metadata describing groups of policy definition references within the policy set definition.
     * @return builder
     */
    inline def policyDefinitionGroups(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PolicyDefinitionGroupArgs.Builder]*):
        com.pulumi.azurenative.authorization.PolicySetDefinitionVersionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.PolicyDefinitionGroupArgs.builder
      builder.policyDefinitionGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param policyDefinitions An array of policy definition references.
     * @return builder
     */
    inline def policyDefinitions(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PolicyDefinitionReferenceArgs.Builder]*):
        com.pulumi.azurenative.authorization.PolicySetDefinitionVersionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.PolicyDefinitionReferenceArgs.builder
      builder.policyDefinitions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.PolicySetDefinitionVersionAtManagementGroupArgs.Builder)
    /**
     * @param parameters The policy set definition parameters that can be used in policy definition references.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.Builder, com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs]]):
        com.pulumi.azurenative.authorization.PolicySetDefinitionVersionAtManagementGroupArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.builder).build)).asJava)

    /**
     * @param policyDefinitionGroups The metadata describing groups of policy definition references within the policy set definition.
     * @return builder
     */
    inline def policyDefinitionGroups(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PolicyDefinitionGroupArgs.Builder]*):
        com.pulumi.azurenative.authorization.PolicySetDefinitionVersionAtManagementGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.PolicyDefinitionGroupArgs.builder
      builder.policyDefinitionGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param policyDefinitions An array of policy definition references.
     * @return builder
     */
    inline def policyDefinitions(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PolicyDefinitionReferenceArgs.Builder]*):
        com.pulumi.azurenative.authorization.PolicySetDefinitionVersionAtManagementGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.PolicyDefinitionReferenceArgs.builder
      builder.policyDefinitions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.PrivateLinkAssociationArgs.Builder)
    /**
     * @param properties The properties of the PrivateLinkAssociation.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PrivateLinkAssociationPropertiesArgs.Builder]):
        com.pulumi.azurenative.authorization.PrivateLinkAssociationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.PrivateLinkAssociationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.authorization.RoleDefinitionArgs.Builder)
    /**
     * @param permissions Role definition permissions.
     * @return builder
     */
    inline def permissions(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PermissionArgs.Builder]*):
        com.pulumi.azurenative.authorization.RoleDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.PermissionArgs.builder
      builder.permissions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.ScopeAccessReviewHistoryDefinitionByIdArgs.Builder)
    /**
     * @param instances Set of access review history instances for this history definition.
     * @return builder
     */
    inline def instances(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewHistoryInstanceArgs.Builder]*):
        com.pulumi.azurenative.authorization.ScopeAccessReviewHistoryDefinitionByIdArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewHistoryInstanceArgs.builder
      builder.instances(args.map(_(argsBuilder).build)*)

    /**
     * @param range Access Review History Definition recurrence settings.
     * @return builder
     */
    inline def range(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewRecurrenceRangeArgs.Builder]):
        com.pulumi.azurenative.authorization.ScopeAccessReviewHistoryDefinitionByIdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewRecurrenceRangeArgs.builder
      builder.range(args(argsBuilder).build)

    /**
     * @param scopes A collection of scopes used when selecting review history data
     * @return builder
     */
    inline def scopes(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewScopeArgs.Builder]*):
        com.pulumi.azurenative.authorization.ScopeAccessReviewHistoryDefinitionByIdArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewScopeArgs.builder
      builder.scopes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.ScopeAccessReviewScheduleDefinitionByIdArgs.Builder)
    /**
     * @param backupReviewers This is the collection of backup reviewers.
     * @return builder
     */
    inline def backupReviewers(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewReviewerArgs.Builder]*):
        com.pulumi.azurenative.authorization.ScopeAccessReviewScheduleDefinitionByIdArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewReviewerArgs.builder
      builder.backupReviewers(args.map(_(argsBuilder).build)*)

    /**
     * @param instances This is the collection of instances returned when one does an expand on it.
     * @return builder
     */
    inline def instances(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewInstanceArgs.Builder]*):
        com.pulumi.azurenative.authorization.ScopeAccessReviewScheduleDefinitionByIdArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewInstanceArgs.builder
      builder.instances(args.map(_(argsBuilder).build)*)

    /**
     * @param range Access Review schedule definition recurrence range.
     * @return builder
     */
    inline def range(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewRecurrenceRangeArgs.Builder]):
        com.pulumi.azurenative.authorization.ScopeAccessReviewScheduleDefinitionByIdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewRecurrenceRangeArgs.builder
      builder.range(args(argsBuilder).build)

    /**
     * @param reviewers This is the collection of reviewers.
     * @return builder
     */
    inline def reviewers(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewReviewerArgs.Builder]*):
        com.pulumi.azurenative.authorization.ScopeAccessReviewScheduleDefinitionByIdArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewReviewerArgs.builder
      builder.reviewers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.VariableArgs.Builder)
    /**
     * @param columns Variable column definitions.
     * @return builder
     */
    inline def columns(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PolicyVariableColumnArgs.Builder]*):
        com.pulumi.azurenative.authorization.VariableArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.PolicyVariableColumnArgs.builder
      builder.columns(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.VariableAtManagementGroupArgs.Builder)
    /**
     * @param columns Variable column definitions.
     * @return builder
     */
    inline def columns(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PolicyVariableColumnArgs.Builder]*):
        com.pulumi.azurenative.authorization.VariableAtManagementGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.PolicyVariableColumnArgs.builder
      builder.columns(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.VariableValueArgs.Builder)
    /**
     * @param values Variable value column value array.
     * @return builder
     */
    inline def values(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PolicyVariableValueColumnValueArgs.Builder]*):
        com.pulumi.azurenative.authorization.VariableValueArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.PolicyVariableValueColumnValueArgs.builder
      builder.values(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.VariableValueAtManagementGroupArgs.Builder)
    /**
     * @param values Variable value column value array.
     * @return builder
     */
    inline def values(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PolicyVariableValueColumnValueArgs.Builder]*):
        com.pulumi.azurenative.authorization.VariableValueAtManagementGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.PolicyVariableValueColumnValueArgs.builder
      builder.values(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.inputs.AccessReviewInstanceArgs.Builder)
    /**
     * @param backupReviewers This is the collection of backup reviewers.
     * @return builder
     */
    inline def backupReviewers(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewReviewerArgs.Builder]*):
        com.pulumi.azurenative.authorization.inputs.AccessReviewInstanceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewReviewerArgs.builder
      builder.backupReviewers(args.map(_(argsBuilder).build)*)

    /**
     * @param reviewers This is the collection of reviewers.
     * @return builder
     */
    inline def reviewers(args: Endofunction[com.pulumi.azurenative.authorization.inputs.AccessReviewReviewerArgs.Builder]*):
        com.pulumi.azurenative.authorization.inputs.AccessReviewInstanceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.AccessReviewReviewerArgs.builder
      builder.reviewers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.inputs.ApprovalSettingsArgs.Builder)
    /**
     * @param approvalStages The approval stages of the request.
     * @return builder
     */
    inline def approvalStages(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ApprovalStageArgs.Builder]*):
        com.pulumi.azurenative.authorization.inputs.ApprovalSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.ApprovalStageArgs.builder
      builder.approvalStages(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.inputs.ApprovalStageArgs.Builder)
    /**
     * @param escalationApprovers The escalation approver of the request.
     * @return builder
     */
    inline def escalationApprovers(args: Endofunction[com.pulumi.azurenative.authorization.inputs.UserSetArgs.Builder]*):
        com.pulumi.azurenative.authorization.inputs.ApprovalStageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.UserSetArgs.builder
      builder.escalationApprovers(args.map(_(argsBuilder).build)*)

    /**
     * @param primaryApprovers The primary approver of the request.
     * @return builder
     */
    inline def primaryApprovers(args: Endofunction[com.pulumi.azurenative.authorization.inputs.UserSetArgs.Builder]*):
        com.pulumi.azurenative.authorization.inputs.ApprovalStageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.UserSetArgs.builder
      builder.primaryApprovers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.inputs.OverrideArgs.Builder)
    /**
     * @param selectors The list of the selector expressions.
     * @return builder
     */
    inline def selectors(args: Endofunction[com.pulumi.azurenative.authorization.inputs.SelectorArgs.Builder]*):
        com.pulumi.azurenative.authorization.inputs.OverrideArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.SelectorArgs.builder
      builder.selectors(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.inputs.PIMOnlyModeSettingsArgs.Builder)
    /**
     * @param excludes The list of excluded entities that the rule does not apply to.
     * @return builder
     */
    inline def excludes(args: Endofunction[com.pulumi.azurenative.authorization.inputs.UsersOrServicePrincipalSetArgs.Builder]*):
        com.pulumi.azurenative.authorization.inputs.PIMOnlyModeSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.UsersOrServicePrincipalSetArgs.builder
      builder.excludes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.Builder)
    /**
     * @param metadata General metadata for the parameter.
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueMetadataArgs.Builder]):
        com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ParameterDefinitionsValueMetadataArgs.builder
      builder.metadata(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.authorization.inputs.PolicyDefinitionReferenceArgs.Builder)
    /**
     * @param parameters The parameter values for the referenced policy rule. The keys are the parameter names.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.authorization.inputs.ParameterValuesValueArgs.Builder, com.pulumi.azurenative.authorization.inputs.ParameterValuesValueArgs]]):
        com.pulumi.azurenative.authorization.inputs.PolicyDefinitionReferenceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.authorization.inputs.ParameterValuesValueArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.authorization.inputs.ResourceSelectorArgs.Builder)
    /**
     * @param selectors The list of the selector expressions.
     * @return builder
     */
    inline def selectors(args: Endofunction[com.pulumi.azurenative.authorization.inputs.SelectorArgs.Builder]*):
        com.pulumi.azurenative.authorization.inputs.ResourceSelectorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.SelectorArgs.builder
      builder.selectors(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.authorization.inputs.RoleEligibilityScheduleRequestPropertiesScheduleInfoArgs.Builder)
    /**
     * @param expiration Expiration of the role eligibility schedule
     * @return builder
     */
    inline def expiration(args: Endofunction[com.pulumi.azurenative.authorization.inputs.RoleEligibilityScheduleRequestPropertiesExpirationArgs.Builder]):
        com.pulumi.azurenative.authorization.inputs.RoleEligibilityScheduleRequestPropertiesScheduleInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.RoleEligibilityScheduleRequestPropertiesExpirationArgs.builder
      builder.expiration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyApprovalRuleArgs.Builder)
    /**
     * @param setting The approval setting
     * @return builder
     */
    inline def setting(args: Endofunction[com.pulumi.azurenative.authorization.inputs.ApprovalSettingsArgs.Builder]):
        com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyApprovalRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.ApprovalSettingsArgs.builder
      builder.setting(args(argsBuilder).build)

    /**
     * @param target The target of the current rule.
     * @return builder
     */
    inline def target(args: Endofunction[com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyRuleTargetArgs.Builder]):
        com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyApprovalRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyRuleTargetArgs.builder
      builder.target(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyAuthenticationContextRuleArgs.Builder)
    /**
     * @param target The target of the current rule.
     * @return builder
     */
    inline def target(args: Endofunction[com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyRuleTargetArgs.Builder]):
        com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyAuthenticationContextRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyRuleTargetArgs.builder
      builder.target(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyEnablementRuleArgs.Builder)
    /**
     * @param target The target of the current rule.
     * @return builder
     */
    inline def target(args: Endofunction[com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyRuleTargetArgs.Builder]):
        com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyEnablementRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyRuleTargetArgs.builder
      builder.target(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyExpirationRuleArgs.Builder)
    /**
     * @param exceptionMembers The members not restricted by expiration rule.
     * @return builder
     */
    inline def exceptionMembers(args: Endofunction[com.pulumi.azurenative.authorization.inputs.UserSetArgs.Builder]*):
        com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyExpirationRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.authorization.inputs.UserSetArgs.builder
      builder.exceptionMembers(args.map(_(argsBuilder).build)*)

    /**
     * @param target The target of the current rule.
     * @return builder
     */
    inline def target(args: Endofunction[com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyRuleTargetArgs.Builder]):
        com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyExpirationRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyRuleTargetArgs.builder
      builder.target(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyNotificationRuleArgs.Builder)
    /**
     * @param target The target of the current rule.
     * @return builder
     */
    inline def target(args: Endofunction[com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyRuleTargetArgs.Builder]):
        com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyNotificationRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyRuleTargetArgs.builder
      builder.target(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyPimOnlyModeRuleArgs.Builder)
    /**
     * @param pimOnlyModeSettings The PIM Only Mode settings
     * @return builder
     */
    inline def pimOnlyModeSettings(args: Endofunction[com.pulumi.azurenative.authorization.inputs.PIMOnlyModeSettingsArgs.Builder]):
        com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyPimOnlyModeRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.PIMOnlyModeSettingsArgs.builder
      builder.pimOnlyModeSettings(args(argsBuilder).build)

    /**
     * @param target The target of the current rule.
     * @return builder
     */
    inline def target(args: Endofunction[com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyRuleTargetArgs.Builder]):
        com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyPimOnlyModeRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.authorization.inputs.RoleManagementPolicyRuleTargetArgs.builder
      builder.target(args(argsBuilder).build)
