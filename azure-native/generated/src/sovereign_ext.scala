package org.ukiba.ko_pulumi
package azurenative

object sovereign_ext:
  extension (builder: com.pulumi.azurenative.sovereign.LandingZoneAccountOperationArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.sovereign.LandingZoneAccountOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.LandingZoneAccountResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.sovereign.LandingZoneAccountOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.LandingZoneAccountResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sovereign.LandingZoneConfigurationOperationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.sovereign.LandingZoneConfigurationOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sovereign.LandingZoneRegistrationOperationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.LandingZoneRegistrationResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.sovereign.LandingZoneRegistrationOperationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.LandingZoneRegistrationResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sovereign.inputs.DecommissionedManagementGroupPropertiesArgs.Builder)
    /**
     * @param policyInitiativesAssignmentProperties Array of policy initiatives applied to the management group.
     * @return builder
     */
    inline def policyInitiativesAssignmentProperties(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.PolicyInitiativeAssignmentPropertiesArgs.Builder]*):
        com.pulumi.azurenative.sovereign.inputs.DecommissionedManagementGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sovereign.inputs.PolicyInitiativeAssignmentPropertiesArgs.builder
      builder.policyInitiativesAssignmentProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder)
    /**
     * @param customNamingConvention The custom naming convention applied to specific resource types for this landing zone configuration, which overrides the default naming convention for those resource types. Example - &#39;customNamingConvention&#39;: [{&#39;resourceType&#39;: &#39;azureFirewalls&#39;, &#39;formula&#39;: &#39;{DeploymentPrefix}-afwl-{DeploymentSuffix}&#39;}]
     * @return builder
     */
    inline def customNamingConvention(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.CustomNamingConventionArgs.Builder]*):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sovereign.inputs.CustomNamingConventionArgs.builder
      builder.customNamingConvention(args.map(_(argsBuilder).build)*)

    /**
     * @param decommissionedMgMetadata The assigned policies of the &#39;Decommissioned&#39; management group and indicator to create it or not.
     * @return builder
     */
    inline def decommissionedMgMetadata(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.DecommissionedManagementGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.DecommissionedManagementGroupPropertiesArgs.builder
      builder.decommissionedMgMetadata(args(argsBuilder).build)

    /**
     * @param landingZonesMgChildren The child management groups of &#39;Landing Zones&#39; management group and their assigned policies.
     * @return builder
     */
    inline def landingZonesMgChildren(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.LandingZoneManagementGroupPropertiesArgs.Builder]*):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sovereign.inputs.LandingZoneManagementGroupPropertiesArgs.builder
      builder.landingZonesMgChildren(args.map(_(argsBuilder).build)*)

    /**
     * @param landingZonesMgMetadata The assigned policies of the &#39;Landing Zones&#39; management group.
     * @return builder
     */
    inline def landingZonesMgMetadata(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.ManagementGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.ManagementGroupPropertiesArgs.builder
      builder.landingZonesMgMetadata(args(argsBuilder).build)

    /**
     * @param managedIdentity The managed identity to be assigned to this landing zone configuration.
     * @return builder
     */
    inline def managedIdentity(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.ManagedIdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.ManagedIdentityPropertiesArgs.builder
      builder.managedIdentity(args(argsBuilder).build)

    /**
     * @param platformConnectivityMgMetadata The assigned policies of the &#39;Connectivity&#39; management group under &#39;Platform&#39; management group.
     * @return builder
     */
    inline def platformConnectivityMgMetadata(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.ManagementGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.ManagementGroupPropertiesArgs.builder
      builder.platformConnectivityMgMetadata(args(argsBuilder).build)

    /**
     * @param platformIdentityMgMetadata The assigned policies of the &#39;Identity&#39; management group under &#39;Platform&#39; management group.
     * @return builder
     */
    inline def platformIdentityMgMetadata(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.ManagementGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.ManagementGroupPropertiesArgs.builder
      builder.platformIdentityMgMetadata(args(argsBuilder).build)

    /**
     * @param platformManagementMgMetadata The assigned policies of the &#39;Management&#39; management group under &#39;Platform&#39; management group.
     * @return builder
     */
    inline def platformManagementMgMetadata(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.ManagementGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.ManagementGroupPropertiesArgs.builder
      builder.platformManagementMgMetadata(args(argsBuilder).build)

    /**
     * @param platformMgChildren The names of the &#39;Platform&#39; child management groups and their assigned policies, excluding the default ones: &#39;Connectivity&#39;, &#39;Identity&#39;, and &#39;Management&#39;
     * @return builder
     */
    inline def platformMgChildren(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.PlatformManagementGroupPropertiesArgs.Builder]*):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sovereign.inputs.PlatformManagementGroupPropertiesArgs.builder
      builder.platformMgChildren(args.map(_(argsBuilder).build)*)

    /**
     * @param platformMgMetadata The assigned policies of the &#39;Platform&#39; management group.
     * @return builder
     */
    inline def platformMgMetadata(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.ManagementGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.ManagementGroupPropertiesArgs.builder
      builder.platformMgMetadata(args(argsBuilder).build)

    /**
     * @param sandboxMgMetadata The assigned policies of the &#39;Sandbox&#39; management group and indicator to create it or not.
     * @return builder
     */
    inline def sandboxMgMetadata(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.SandboxManagementGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.SandboxManagementGroupPropertiesArgs.builder
      builder.sandboxMgMetadata(args(argsBuilder).build)

    /**
     * @param tags Tags are key-value pairs that can be assigned to a resource to organize and manage it more effectively. Example: {&#39;name&#39;: &#39;a tag name&#39;, &#39;value&#39;: &#39;a tag value&#39;}
     * @return builder
     */
    inline def tags(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.TagsArgs.Builder]*):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sovereign.inputs.TagsArgs.builder
      builder.tags(args.map(_(argsBuilder).build)*)

    /**
     * @param topLevelMgMetadata The assigned policies of the parent management group.
     * @return builder
     */
    inline def topLevelMgMetadata(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.ManagementGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneConfigurationResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.ManagementGroupPropertiesArgs.builder
      builder.topLevelMgMetadata(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sovereign.inputs.LandingZoneManagementGroupPropertiesArgs.Builder)
    /**
     * @param policyInitiativesAssignmentProperties Array of policy initiatives applied to the management group.
     * @return builder
     */
    inline def policyInitiativesAssignmentProperties(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.PolicyInitiativeAssignmentPropertiesArgs.Builder]*):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneManagementGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sovereign.inputs.PolicyInitiativeAssignmentPropertiesArgs.builder
      builder.policyInitiativesAssignmentProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.sovereign.inputs.LandingZoneRegistrationResourcePropertiesArgs.Builder)
    /**
     * @param managedIdentity The managed identity to be assigned to this landing zone registration.
     * @return builder
     */
    inline def managedIdentity(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.ManagedIdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.sovereign.inputs.LandingZoneRegistrationResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.ManagedIdentityPropertiesArgs.builder
      builder.managedIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.sovereign.inputs.ManagementGroupPropertiesArgs.Builder)
    /**
     * @param policyInitiativesAssignmentProperties Array of policy initiatives applied to the management group.
     * @return builder
     */
    inline def policyInitiativesAssignmentProperties(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.PolicyInitiativeAssignmentPropertiesArgs.Builder]*):
        com.pulumi.azurenative.sovereign.inputs.ManagementGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sovereign.inputs.PolicyInitiativeAssignmentPropertiesArgs.builder
      builder.policyInitiativesAssignmentProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.sovereign.inputs.PlatformManagementGroupPropertiesArgs.Builder)
    /**
     * @param policyInitiativesAssignmentProperties Array of policy initiatives applied to the management group.
     * @return builder
     */
    inline def policyInitiativesAssignmentProperties(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.PolicyInitiativeAssignmentPropertiesArgs.Builder]*):
        com.pulumi.azurenative.sovereign.inputs.PlatformManagementGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sovereign.inputs.PolicyInitiativeAssignmentPropertiesArgs.builder
      builder.policyInitiativesAssignmentProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.sovereign.inputs.SandboxManagementGroupPropertiesArgs.Builder)
    /**
     * @param policyInitiativesAssignmentProperties Array of policy initiatives applied to the management group.
     * @return builder
     */
    inline def policyInitiativesAssignmentProperties(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.PolicyInitiativeAssignmentPropertiesArgs.Builder]*):
        com.pulumi.azurenative.sovereign.inputs.SandboxManagementGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.sovereign.inputs.PolicyInitiativeAssignmentPropertiesArgs.builder
      builder.policyInitiativesAssignmentProperties(args.map(_(argsBuilder).build)*)
