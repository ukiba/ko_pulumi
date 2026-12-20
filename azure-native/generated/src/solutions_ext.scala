package org.ukiba.ko_pulumi
package azurenative

object solutions_ext:
  extension (builder: com.pulumi.azurenative.solutions.ApplicationArgs.Builder)
    /**
     * @param identity The identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.solutions.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.solutions.ApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param jitAccessPolicy The managed application Jit access policy.
     * @return builder
     */
    inline def jitAccessPolicy(args: Endofunction[com.pulumi.azurenative.solutions.inputs.ApplicationJitAccessPolicyArgs.Builder]):
        com.pulumi.azurenative.solutions.ApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.ApplicationJitAccessPolicyArgs.builder
      builder.jitAccessPolicy(args(argsBuilder).build)

    /**
     * @param plan The plan information.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.solutions.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.solutions.ApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param sku The SKU of the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.solutions.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.solutions.ApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.solutions.ApplicationDefinitionArgs.Builder)
    /**
     * @param artifacts The collection of managed application artifacts. The portal will use the files specified as artifacts to construct the user experience of creating a managed application from a managed application definition.
     * @return builder
     */
    inline def artifacts(args: Endofunction[com.pulumi.azurenative.solutions.inputs.ApplicationDefinitionArtifactArgs.Builder]*):
        com.pulumi.azurenative.solutions.ApplicationDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.solutions.inputs.ApplicationDefinitionArtifactArgs.builder
      builder.artifacts(args.map(_(argsBuilder).build)*)

    /**
     * @param authorizations The managed application provider authorizations.
     * @return builder
     */
    inline def authorizations(args: Endofunction[com.pulumi.azurenative.solutions.inputs.ApplicationAuthorizationArgs.Builder]*):
        com.pulumi.azurenative.solutions.ApplicationDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.solutions.inputs.ApplicationAuthorizationArgs.builder
      builder.authorizations(args.map(_(argsBuilder).build)*)

    /**
     * @param deploymentPolicy The managed application deployment policy.
     * @return builder
     */
    inline def deploymentPolicy(args: Endofunction[com.pulumi.azurenative.solutions.inputs.ApplicationDeploymentPolicyArgs.Builder]):
        com.pulumi.azurenative.solutions.ApplicationDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.ApplicationDeploymentPolicyArgs.builder
      builder.deploymentPolicy(args(argsBuilder).build)

    /**
     * @param lockingPolicy The managed application locking policy.
     * @return builder
     */
    inline def lockingPolicy(args: Endofunction[com.pulumi.azurenative.solutions.inputs.ApplicationPackageLockingPolicyDefinitionArgs.Builder]):
        com.pulumi.azurenative.solutions.ApplicationDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.ApplicationPackageLockingPolicyDefinitionArgs.builder
      builder.lockingPolicy(args(argsBuilder).build)

    /**
     * @param managementPolicy The managed application management policy that determines publisher&#39;s access to the managed resource group.
     * @return builder
     */
    inline def managementPolicy(args: Endofunction[com.pulumi.azurenative.solutions.inputs.ApplicationManagementPolicyArgs.Builder]):
        com.pulumi.azurenative.solutions.ApplicationDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.ApplicationManagementPolicyArgs.builder
      builder.managementPolicy(args(argsBuilder).build)

    /**
     * @param notificationPolicy The managed application notification policy.
     * @return builder
     */
    inline def notificationPolicy(args: Endofunction[com.pulumi.azurenative.solutions.inputs.ApplicationNotificationPolicyArgs.Builder]):
        com.pulumi.azurenative.solutions.ApplicationDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.ApplicationNotificationPolicyArgs.builder
      builder.notificationPolicy(args(argsBuilder).build)

    /**
     * @param policies The managed application provider policies.
     * @return builder
     */
    inline def policies(args: Endofunction[com.pulumi.azurenative.solutions.inputs.ApplicationPolicyArgs.Builder]*):
        com.pulumi.azurenative.solutions.ApplicationDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.solutions.inputs.ApplicationPolicyArgs.builder
      builder.policies(args.map(_(argsBuilder).build)*)

    /**
     * @param sku The SKU of the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.solutions.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.solutions.ApplicationDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.solutions.JitRequestArgs.Builder)
    /**
     * @param jitAuthorizationPolicies The JIT authorization policies.
     * @return builder
     */
    inline def jitAuthorizationPolicies(args: Endofunction[com.pulumi.azurenative.solutions.inputs.JitAuthorizationPoliciesArgs.Builder]*):
        com.pulumi.azurenative.solutions.JitRequestArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.solutions.inputs.JitAuthorizationPoliciesArgs.builder
      builder.jitAuthorizationPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param jitSchedulingPolicy The JIT request properties.
     * @return builder
     */
    inline def jitSchedulingPolicy(args: Endofunction[com.pulumi.azurenative.solutions.inputs.JitSchedulingPolicyArgs.Builder]):
        com.pulumi.azurenative.solutions.JitRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.solutions.inputs.JitSchedulingPolicyArgs.builder
      builder.jitSchedulingPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.solutions.inputs.ApplicationJitAccessPolicyArgs.Builder)
    /**
     * @param jitApprovers The JIT approvers
     * @return builder
     */
    inline def jitApprovers(args: Endofunction[com.pulumi.azurenative.solutions.inputs.JitApproverDefinitionArgs.Builder]*):
        com.pulumi.azurenative.solutions.inputs.ApplicationJitAccessPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.solutions.inputs.JitApproverDefinitionArgs.builder
      builder.jitApprovers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.solutions.inputs.ApplicationNotificationPolicyArgs.Builder)
    /**
     * @param notificationEndpoints The managed application notification endpoint.
     * @return builder
     */
    inline def notificationEndpoints(args: Endofunction[com.pulumi.azurenative.solutions.inputs.ApplicationNotificationEndpointArgs.Builder]*):
        com.pulumi.azurenative.solutions.inputs.ApplicationNotificationPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.solutions.inputs.ApplicationNotificationEndpointArgs.builder
      builder.notificationEndpoints(args.map(_(argsBuilder).build)*)
