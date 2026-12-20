package org.ukiba.ko_pulumi
package azurenative

object managedservices_ext:
  extension (builder: com.pulumi.azurenative.managedservices.RegistrationAssignmentArgs.Builder)
    /**
     * @param properties The properties of a registration assignment.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.managedservices.inputs.RegistrationAssignmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.managedservices.RegistrationAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managedservices.inputs.RegistrationAssignmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managedservices.RegistrationDefinitionArgs.Builder)
    /**
     * @param plan The details for the Managed Services offer\u2019s plan in Azure Marketplace.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.managedservices.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.managedservices.RegistrationDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managedservices.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param properties The properties of a registration definition.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.managedservices.inputs.RegistrationDefinitionPropertiesArgs.Builder]):
        com.pulumi.azurenative.managedservices.RegistrationDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managedservices.inputs.RegistrationDefinitionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managedservices.inputs.EligibleAuthorizationArgs.Builder)
    /**
     * @param justInTimeAccessPolicy The just-in-time access policy setting.
     * @return builder
     */
    inline def justInTimeAccessPolicy(args: Endofunction[com.pulumi.azurenative.managedservices.inputs.JustInTimeAccessPolicyArgs.Builder]):
        com.pulumi.azurenative.managedservices.inputs.EligibleAuthorizationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managedservices.inputs.JustInTimeAccessPolicyArgs.builder
      builder.justInTimeAccessPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managedservices.inputs.JustInTimeAccessPolicyArgs.Builder)
    /**
     * @param managedByTenantApprovers The list of managedByTenant approvers for the eligible authorization.
     * @return builder
     */
    inline def managedByTenantApprovers(args: Endofunction[com.pulumi.azurenative.managedservices.inputs.EligibleApproverArgs.Builder]*):
        com.pulumi.azurenative.managedservices.inputs.JustInTimeAccessPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managedservices.inputs.EligibleApproverArgs.builder
      builder.managedByTenantApprovers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managedservices.inputs.RegistrationDefinitionPropertiesArgs.Builder)
    /**
     * @param authorizations The collection of authorization objects describing the access Azure Active Directory principals in the managedBy tenant will receive on the delegated resource in the managed tenant.
     * @return builder
     */
    inline def authorizations(args: Endofunction[com.pulumi.azurenative.managedservices.inputs.AuthorizationArgs.Builder]*):
        com.pulumi.azurenative.managedservices.inputs.RegistrationDefinitionPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managedservices.inputs.AuthorizationArgs.builder
      builder.authorizations(args.map(_(argsBuilder).build)*)

    /**
     * @param eligibleAuthorizations The collection of eligible authorization objects describing the just-in-time access Azure Active Directory principals in the managedBy tenant will receive on the delegated resource in the managed tenant.
     * @return builder
     */
    inline def eligibleAuthorizations(args: Endofunction[com.pulumi.azurenative.managedservices.inputs.EligibleAuthorizationArgs.Builder]*):
        com.pulumi.azurenative.managedservices.inputs.RegistrationDefinitionPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managedservices.inputs.EligibleAuthorizationArgs.builder
      builder.eligibleAuthorizations(args.map(_(argsBuilder).build)*)
