package org.ukiba.ko_pulumi
package azure

object lighthouse_ext:
  extension (builder: com.pulumi.azure.lighthouse.DefinitionArgs.Builder)
    /**
     * @param authorizations An `authorization` block as defined below.
     * @return builder
     */
    inline def authorizations(args: Endofunction[com.pulumi.azure.lighthouse.inputs.DefinitionAuthorizationArgs.Builder]*):
        com.pulumi.azure.lighthouse.DefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azure.lighthouse.inputs.DefinitionAuthorizationArgs.builder
      builder.authorizations(args.map(_(argsBuilder).build)*)

    /**
     * @param eligibleAuthorizations An `eligibleAuthorization` block as defined below.
     * @return builder
     */
    inline def eligibleAuthorizations(args: Endofunction[com.pulumi.azure.lighthouse.inputs.DefinitionEligibleAuthorizationArgs.Builder]*):
        com.pulumi.azure.lighthouse.DefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azure.lighthouse.inputs.DefinitionEligibleAuthorizationArgs.builder
      builder.eligibleAuthorizations(args.map(_(argsBuilder).build)*)

    /**
     * @param plan A `plan` block as defined below.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azure.lighthouse.inputs.DefinitionPlanArgs.Builder]):
        com.pulumi.azure.lighthouse.DefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azure.lighthouse.inputs.DefinitionPlanArgs.builder
      builder.plan(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.lighthouse.inputs.DefinitionEligibleAuthorizationArgs.Builder)
    /**
     * @param justInTimeAccessPolicy A `justInTimeAccessPolicy` block as defined below.
     * @return builder
     */
    inline def justInTimeAccessPolicy(args: Endofunction[com.pulumi.azure.lighthouse.inputs.DefinitionEligibleAuthorizationJustInTimeAccessPolicyArgs.Builder]):
        com.pulumi.azure.lighthouse.inputs.DefinitionEligibleAuthorizationArgs.Builder =
      val argsBuilder = com.pulumi.azure.lighthouse.inputs.DefinitionEligibleAuthorizationJustInTimeAccessPolicyArgs.builder
      builder.justInTimeAccessPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.lighthouse.inputs.DefinitionEligibleAuthorizationJustInTimeAccessPolicyArgs.Builder)
    /**
     * @param approvers An `approver` block as defined below.
     * @return builder
     */
    inline def approvers(args: Endofunction[com.pulumi.azure.lighthouse.inputs.DefinitionEligibleAuthorizationJustInTimeAccessPolicyApproverArgs.Builder]*):
        com.pulumi.azure.lighthouse.inputs.DefinitionEligibleAuthorizationJustInTimeAccessPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azure.lighthouse.inputs.DefinitionEligibleAuthorizationJustInTimeAccessPolicyApproverArgs.builder
      builder.approvers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.lighthouse.inputs.DefinitionState.Builder)
    /**
     * @param authorizations An `authorization` block as defined below.
     * @return builder
     */
    inline def authorizations(args: Endofunction[com.pulumi.azure.lighthouse.inputs.DefinitionAuthorizationArgs.Builder]*):
        com.pulumi.azure.lighthouse.inputs.DefinitionState.Builder =
      def argsBuilder = com.pulumi.azure.lighthouse.inputs.DefinitionAuthorizationArgs.builder
      builder.authorizations(args.map(_(argsBuilder).build)*)

    /**
     * @param eligibleAuthorizations An `eligibleAuthorization` block as defined below.
     * @return builder
     */
    inline def eligibleAuthorizations(args: Endofunction[com.pulumi.azure.lighthouse.inputs.DefinitionEligibleAuthorizationArgs.Builder]*):
        com.pulumi.azure.lighthouse.inputs.DefinitionState.Builder =
      def argsBuilder = com.pulumi.azure.lighthouse.inputs.DefinitionEligibleAuthorizationArgs.builder
      builder.eligibleAuthorizations(args.map(_(argsBuilder).build)*)

    /**
     * @param plan A `plan` block as defined below.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azure.lighthouse.inputs.DefinitionPlanArgs.Builder]):
        com.pulumi.azure.lighthouse.inputs.DefinitionState.Builder =
      val argsBuilder = com.pulumi.azure.lighthouse.inputs.DefinitionPlanArgs.builder
      builder.plan(args(argsBuilder).build)
