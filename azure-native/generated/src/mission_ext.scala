package org.ukiba.ko_pulumi
package azurenative

object mission_ext:
  extension (builder: com.pulumi.azurenative.mission.ApprovalArgs.Builder)
    /**
     * @param approvers List of approvers for the approval request
     * @return builder
     */
    inline def approvers(args: Endofunction[com.pulumi.azurenative.mission.inputs.ApproverArgs.Builder]*):
        com.pulumi.azurenative.mission.ApprovalArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.mission.inputs.ApproverArgs.builder
      builder.approvers(args.map(_(argsBuilder).build)*)

    /**
     * @param requestMetadata Request metadata for the approval request.
     * @return builder
     */
    inline def requestMetadata(args: Endofunction[com.pulumi.azurenative.mission.inputs.RequestMetadataArgs.Builder]):
        com.pulumi.azurenative.mission.ApprovalArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.RequestMetadataArgs.builder
      builder.requestMetadata(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.mission.CommunityArgs.Builder)
    /**
     * @param approvalSettings Approval requirements for various actions on the community&#39;s resources.
     * @return builder
     */
    inline def approvalSettings(args: Endofunction[com.pulumi.azurenative.mission.inputs.ApprovalSettingsArgs.Builder]):
        com.pulumi.azurenative.mission.CommunityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.ApprovalSettingsArgs.builder
      builder.approvalSettings(args(argsBuilder).build)

    /**
     * @param communityRoleAssignments Community role assignments
     * @return builder
     */
    inline def communityRoleAssignments(args: Endofunction[com.pulumi.azurenative.mission.inputs.RoleAssignmentItemArgs.Builder]*):
        com.pulumi.azurenative.mission.CommunityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.mission.inputs.RoleAssignmentItemArgs.builder
      builder.communityRoleAssignments(args.map(_(argsBuilder).build)*)

    /**
     * @param governedServiceList List of services governed by a community.
     * @return builder
     */
    inline def governedServiceList(args: Endofunction[com.pulumi.azurenative.mission.inputs.GovernedServiceItemArgs.Builder]*):
        com.pulumi.azurenative.mission.CommunityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.mission.inputs.GovernedServiceItemArgs.builder
      builder.governedServiceList(args.map(_(argsBuilder).build)*)

    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.mission.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.mission.CommunityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param maintenanceModeConfiguration Maintenance Mode configuration.
     * @return builder
     */
    inline def maintenanceModeConfiguration(args: Endofunction[com.pulumi.azurenative.mission.inputs.MaintenanceModeConfigurationModelArgs.Builder]):
        com.pulumi.azurenative.mission.CommunityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.MaintenanceModeConfigurationModelArgs.builder
      builder.maintenanceModeConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.mission.CommunityEndpointArgs.Builder)
    /**
     * @param ruleCollection Community Endpoint Rule Collection.
     * @return builder
     */
    inline def ruleCollection(args: Endofunction[com.pulumi.azurenative.mission.inputs.CommunityEndpointDestinationRuleArgs.Builder]*):
        com.pulumi.azurenative.mission.CommunityEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.mission.inputs.CommunityEndpointDestinationRuleArgs.builder
      builder.ruleCollection(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.mission.EnclaveEndpointArgs.Builder)
    /**
     * @param ruleCollection Enclave Endpoint Rule Collection.
     * @return builder
     */
    inline def ruleCollection(args: Endofunction[com.pulumi.azurenative.mission.inputs.EnclaveEndpointDestinationRuleArgs.Builder]*):
        com.pulumi.azurenative.mission.EnclaveEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.mission.inputs.EnclaveEndpointDestinationRuleArgs.builder
      builder.ruleCollection(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.mission.TransitHubArgs.Builder)
    /**
     * @param transitOption The TransitOption of the transitHub.
     * @return builder
     */
    inline def transitOption(args: Endofunction[com.pulumi.azurenative.mission.inputs.TransitOptionArgs.Builder]):
        com.pulumi.azurenative.mission.TransitHubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.TransitOptionArgs.builder
      builder.transitOption(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.mission.VirtualEnclaveArgs.Builder)
    /**
     * @param enclaveDefaultSettings Enclave default settings.
     * @return builder
     */
    inline def enclaveDefaultSettings(args: Endofunction[com.pulumi.azurenative.mission.inputs.EnclaveDefaultSettingsModelArgs.Builder]):
        com.pulumi.azurenative.mission.VirtualEnclaveArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.EnclaveDefaultSettingsModelArgs.builder
      builder.enclaveDefaultSettings(args(argsBuilder).build)

    /**
     * @param enclaveRoleAssignments Enclave role assignments
     * @return builder
     */
    inline def enclaveRoleAssignments(args: Endofunction[com.pulumi.azurenative.mission.inputs.RoleAssignmentItemArgs.Builder]*):
        com.pulumi.azurenative.mission.VirtualEnclaveArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.mission.inputs.RoleAssignmentItemArgs.builder
      builder.enclaveRoleAssignments(args.map(_(argsBuilder).build)*)

    /**
     * @param enclaveVirtualNetwork Virtual Network.
     * @return builder
     */
    inline def enclaveVirtualNetwork(args: Endofunction[com.pulumi.azurenative.mission.inputs.EnclaveVirtualNetworkModelArgs.Builder]):
        com.pulumi.azurenative.mission.VirtualEnclaveArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.EnclaveVirtualNetworkModelArgs.builder
      builder.enclaveVirtualNetwork(args(argsBuilder).build)

    /**
     * @param governedServiceList Enclave specific policies
     * @return builder
     */
    inline def governedServiceList(args: Endofunction[com.pulumi.azurenative.mission.inputs.GovernedServiceItemArgs.Builder]*):
        com.pulumi.azurenative.mission.VirtualEnclaveArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.mission.inputs.GovernedServiceItemArgs.builder
      builder.governedServiceList(args.map(_(argsBuilder).build)*)

    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.mission.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.mission.VirtualEnclaveArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param maintenanceModeConfiguration Maintenance Mode configuration.
     * @return builder
     */
    inline def maintenanceModeConfiguration(args: Endofunction[com.pulumi.azurenative.mission.inputs.MaintenanceModeConfigurationModelArgs.Builder]):
        com.pulumi.azurenative.mission.VirtualEnclaveArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.MaintenanceModeConfigurationModelArgs.builder
      builder.maintenanceModeConfiguration(args(argsBuilder).build)

    /**
     * @param workloadRoleAssignments Workload role assignments
     * @return builder
     */
    inline def workloadRoleAssignments(args: Endofunction[com.pulumi.azurenative.mission.inputs.RoleAssignmentItemArgs.Builder]*):
        com.pulumi.azurenative.mission.VirtualEnclaveArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.mission.inputs.RoleAssignmentItemArgs.builder
      builder.workloadRoleAssignments(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.mission.inputs.ApprovalSettingsArgs.Builder)
    /**
     * @param mandatoryApprovers List of mandatory approvers for the approval request
     * @return builder
     */
    inline def mandatoryApprovers(args: Endofunction[com.pulumi.azurenative.mission.inputs.MandatoryApproverArgs.Builder]*):
        com.pulumi.azurenative.mission.inputs.ApprovalSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.mission.inputs.MandatoryApproverArgs.builder
      builder.mandatoryApprovers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.mission.inputs.EnclaveVirtualNetworkModelArgs.Builder)
    /**
     * @param subnetConfigurations Subnet Configurations.
     * @return builder
     */
    inline def subnetConfigurations(args: Endofunction[com.pulumi.azurenative.mission.inputs.SubnetConfigurationArgs.Builder]*):
        com.pulumi.azurenative.mission.inputs.EnclaveVirtualNetworkModelArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.mission.inputs.SubnetConfigurationArgs.builder
      builder.subnetConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.mission.inputs.MaintenanceModeConfigurationModelArgs.Builder)
    /**
     * @param principals The user, group or service principal object affected by Maintenance Mode
     * @return builder
     */
    inline def principals(args: Endofunction[com.pulumi.azurenative.mission.inputs.PrincipalArgs.Builder]*):
        com.pulumi.azurenative.mission.inputs.MaintenanceModeConfigurationModelArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.mission.inputs.PrincipalArgs.builder
      builder.principals(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.mission.inputs.RoleAssignmentItemArgs.Builder)
    /**
     * @param principals List of principal IDs to which to assign this role definition
     * @return builder
     */
    inline def principals(args: Endofunction[com.pulumi.azurenative.mission.inputs.PrincipalArgs.Builder]*):
        com.pulumi.azurenative.mission.inputs.RoleAssignmentItemArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.mission.inputs.PrincipalArgs.builder
      builder.principals(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.mission.inputs.TransitOptionArgs.Builder)
    /**
     * @param params Transit Option Params
     * @return builder
     */
    inline def params(args: Endofunction[com.pulumi.azurenative.mission.inputs.TransitOptionParamsArgs.Builder]):
        com.pulumi.azurenative.mission.inputs.TransitOptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.mission.inputs.TransitOptionParamsArgs.builder
      builder.params(args(argsBuilder).build)
