package org.ukiba.ko_pulumi
package gcp

object privilegedaccessmanager_ext:
  extension (builder: com.pulumi.gcp.privilegedaccessmanager.EntitlementArgs.Builder)
    /**
     * @param additionalNotificationTargets AdditionalNotificationTargets includes email addresses to be notified.
     * Structure is documented below.
     * @return builder
     */
    inline def additionalNotificationTargets(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementAdditionalNotificationTargetsArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.EntitlementArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementAdditionalNotificationTargetsArgs.builder
      builder.additionalNotificationTargets(args(argsBuilder).build)

    /**
     * @param approvalWorkflow The approvals needed before access will be granted to a requester.
     * No approvals will be needed if this field is null. Different types of approval workflows that can be used to gate privileged access granting.
     * Structure is documented below.
     * @return builder
     */
    inline def approvalWorkflow(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.EntitlementArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowArgs.builder
      builder.approvalWorkflow(args(argsBuilder).build)

    /**
     * @param eligibleUsers Who can create Grants using Entitlement. This list should contain at most one entry
     * Structure is documented below.
     * @return builder
     */
    inline def eligibleUsers(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementEligibleUserArgs.Builder]*):
        com.pulumi.gcp.privilegedaccessmanager.EntitlementArgs.Builder =
      def argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementEligibleUserArgs.builder
      builder.eligibleUsers(args.map(_(argsBuilder).build)*)

    /**
     * @param privilegedAccess Privileged access that this service can be used to gate.
     * Structure is documented below.
     * @return builder
     */
    inline def privilegedAccess(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementPrivilegedAccessArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.EntitlementArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementPrivilegedAccessArgs.builder
      builder.privilegedAccess(args(argsBuilder).build)

    /**
     * @param requesterJustificationConfig Defines the ways in which a requester should provide the justification while requesting for access.
     * Structure is documented below.
     * @return builder
     */
    inline def requesterJustificationConfig(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementRequesterJustificationConfigArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.EntitlementArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementRequesterJustificationConfigArgs.builder
      builder.requesterJustificationConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.privilegedaccessmanager.SettingsArgs.Builder)
    /**
     * @param emailNotificationSettings EmailNotificationSettings defines node-wide email notification preferences for various PAM events.
     * Structure is documented below.
     * @return builder
     */
    inline def emailNotificationSettings(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.SettingsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsArgs.builder
      builder.emailNotificationSettings(args(argsBuilder).build)

    /**
     * @param serviceAccountApproverSettings This controls the node-level settings for allowing service accounts as approvers.
     * Structure is documented below.
     * @return builder
     */
    inline def serviceAccountApproverSettings(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsServiceAccountApproverSettingsArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.SettingsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsServiceAccountApproverSettingsArgs.builder
      builder.serviceAccountApproverSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowArgs.Builder)
    /**
     * @param manualApprovals A manual approval workflow where users who are designated as approvers need to call the ApproveGrant/DenyGrant APIs for an Grant.
     * The workflow can consist of multiple serial steps where each step defines who can act as Approver in that step and how many of those users should approve before the workflow moves to the next step.
     * This can be used to create approval workflows such as
     * * Require an approval from any user in a group G.
     * * Require an approval from any k number of users from a Group G.
     * * Require an approval from any user in a group G and then from a user U. etc.
     *   A single user might be part of `approvers` ACL for multiple steps in this workflow but they can only approve once and that approval will only be considered to satisfy the approval step at which it was granted.
     *   Structure is documented below.
     * @return builder
     */
    inline def manualApprovals(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowManualApprovalsArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowManualApprovalsArgs.builder
      builder.manualApprovals(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowManualApprovalsArgs.Builder)
    /**
     * @param steps List of approval steps in this workflow. These steps would be followed in the specified order sequentially.
     * Structure is documented below.
     * @return builder
     */
    inline def steps(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowManualApprovalsStepArgs.Builder]*):
        com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowManualApprovalsArgs.Builder =
      def argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowManualApprovalsStepArgs.builder
      builder.steps(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowManualApprovalsStepArgs.Builder)
    /**
     * @param approvers The potential set of approvers in this step. This list should contain at only one entry.
     * Structure is documented below.
     * @return builder
     */
    inline def approvers(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowManualApprovalsStepApproversArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowManualApprovalsStepArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowManualApprovalsStepApproversArgs.builder
      builder.approvers(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementPrivilegedAccessArgs.Builder)
    /**
     * @param gcpIamAccess GcpIamAccess represents IAM based access control on a GCP resource. Refer to https://cloud.google.com/iam/docs to understand more about IAM.
     * Structure is documented below.
     * @return builder
     */
    inline def gcpIamAccess(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementPrivilegedAccessGcpIamAccessArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementPrivilegedAccessArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementPrivilegedAccessGcpIamAccessArgs.builder
      builder.gcpIamAccess(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementPrivilegedAccessGcpIamAccessArgs.Builder)
    /**
     * @param roleBindings Role bindings to be created on successful grant.
     * Structure is documented below.
     * @return builder
     */
    inline def roleBindings(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementPrivilegedAccessGcpIamAccessRoleBindingArgs.Builder]*):
        com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementPrivilegedAccessGcpIamAccessArgs.Builder =
      def argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementPrivilegedAccessGcpIamAccessRoleBindingArgs.builder
      builder.roleBindings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementRequesterJustificationConfigArgs.Builder)
    /**
     * @param notMandatory The justification is not mandatory but can be provided in any of the supported formats.
     * @return builder
     */
    inline def notMandatory(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementRequesterJustificationConfigNotMandatoryArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementRequesterJustificationConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementRequesterJustificationConfigNotMandatoryArgs.builder
      builder.notMandatory(args(argsBuilder).build)

    /**
     * @param unstructured The requester has to provide a justification in the form of free flowing text.
     * @return builder
     */
    inline def unstructured(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementRequesterJustificationConfigUnstructuredArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementRequesterJustificationConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementRequesterJustificationConfigUnstructuredArgs.builder
      builder.unstructured(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementState.Builder)
    /**
     * @param additionalNotificationTargets AdditionalNotificationTargets includes email addresses to be notified.
     * Structure is documented below.
     * @return builder
     */
    inline def additionalNotificationTargets(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementAdditionalNotificationTargetsArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementState.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementAdditionalNotificationTargetsArgs.builder
      builder.additionalNotificationTargets(args(argsBuilder).build)

    /**
     * @param approvalWorkflow The approvals needed before access will be granted to a requester.
     * No approvals will be needed if this field is null. Different types of approval workflows that can be used to gate privileged access granting.
     * Structure is documented below.
     * @return builder
     */
    inline def approvalWorkflow(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementState.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementApprovalWorkflowArgs.builder
      builder.approvalWorkflow(args(argsBuilder).build)

    /**
     * @param eligibleUsers Who can create Grants using Entitlement. This list should contain at most one entry
     * Structure is documented below.
     * @return builder
     */
    inline def eligibleUsers(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementEligibleUserArgs.Builder]*):
        com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementState.Builder =
      def argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementEligibleUserArgs.builder
      builder.eligibleUsers(args.map(_(argsBuilder).build)*)

    /**
     * @param privilegedAccess Privileged access that this service can be used to gate.
     * Structure is documented below.
     * @return builder
     */
    inline def privilegedAccess(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementPrivilegedAccessArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementState.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementPrivilegedAccessArgs.builder
      builder.privilegedAccess(args(argsBuilder).build)

    /**
     * @param requesterJustificationConfig Defines the ways in which a requester should provide the justification while requesting for access.
     * Structure is documented below.
     * @return builder
     */
    inline def requesterJustificationConfig(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementRequesterJustificationConfigArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementState.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.EntitlementRequesterJustificationConfigArgs.builder
      builder.requesterJustificationConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsArgs.Builder)
    /**
     * @param customNotificationBehavior CustomNotificationBehavior provides granular control over email notification delivery. Allows admins to selectively enable/disable notifications for specific events and specific personas.
     * Structure is documented below.
     * @return builder
     */
    inline def customNotificationBehavior(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsCustomNotificationBehaviorArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsCustomNotificationBehaviorArgs.builder
      builder.customNotificationBehavior(args(argsBuilder).build)

    /**
     * @param disableAllNotifications This option indicates that all email notifications are disabled.
     * @return builder
     */
    inline def disableAllNotifications(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsDisableAllNotificationsArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsDisableAllNotificationsArgs.builder
      builder.disableAllNotifications(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsCustomNotificationBehaviorArgs.Builder)
    /**
     * @param adminNotifications Email notifications specific to Requesters.
     * Structure is documented below.
     * @return builder
     */
    inline def adminNotifications(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsCustomNotificationBehaviorAdminNotificationsArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsCustomNotificationBehaviorArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsCustomNotificationBehaviorAdminNotificationsArgs.builder
      builder.adminNotifications(args(argsBuilder).build)

    /**
     * @param approverNotifications Email notifications specific to Approvers.
     * Structure is documented below.
     * @return builder
     */
    inline def approverNotifications(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsCustomNotificationBehaviorApproverNotificationsArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsCustomNotificationBehaviorArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsCustomNotificationBehaviorApproverNotificationsArgs.builder
      builder.approverNotifications(args(argsBuilder).build)

    /**
     * @param requesterNotifications Email notifications specific to Requesters.
     * Structure is documented below.
     * @return builder
     */
    inline def requesterNotifications(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsCustomNotificationBehaviorRequesterNotificationsArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsCustomNotificationBehaviorArgs.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsCustomNotificationBehaviorRequesterNotificationsArgs.builder
      builder.requesterNotifications(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsState.Builder)
    /**
     * @param emailNotificationSettings EmailNotificationSettings defines node-wide email notification preferences for various PAM events.
     * Structure is documented below.
     * @return builder
     */
    inline def emailNotificationSettings(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsState.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsEmailNotificationSettingsArgs.builder
      builder.emailNotificationSettings(args(argsBuilder).build)

    /**
     * @param serviceAccountApproverSettings This controls the node-level settings for allowing service accounts as approvers.
     * Structure is documented below.
     * @return builder
     */
    inline def serviceAccountApproverSettings(args: Endofunction[com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsServiceAccountApproverSettingsArgs.Builder]):
        com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsState.Builder =
      val argsBuilder = com.pulumi.gcp.privilegedaccessmanager.inputs.SettingsServiceAccountApproverSettingsArgs.builder
      builder.serviceAccountApproverSettings(args(argsBuilder).build)
