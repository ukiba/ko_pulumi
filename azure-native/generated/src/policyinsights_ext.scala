package org.ukiba.ko_pulumi
package azurenative

object policyinsights_ext:
  extension (builder: com.pulumi.azurenative.policyinsights.AttestationAtResourceArgs.Builder)
    /**
     * @param evidence The evidence supporting the compliance state set in this attestation.
     * @return builder
     */
    inline def evidence(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.AttestationEvidenceArgs.Builder]*):
        com.pulumi.azurenative.policyinsights.AttestationAtResourceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.policyinsights.inputs.AttestationEvidenceArgs.builder
      builder.evidence(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.policyinsights.AttestationAtResourceGroupArgs.Builder)
    /**
     * @param evidence The evidence supporting the compliance state set in this attestation.
     * @return builder
     */
    inline def evidence(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.AttestationEvidenceArgs.Builder]*):
        com.pulumi.azurenative.policyinsights.AttestationAtResourceGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.policyinsights.inputs.AttestationEvidenceArgs.builder
      builder.evidence(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.policyinsights.AttestationAtSubscriptionArgs.Builder)
    /**
     * @param evidence The evidence supporting the compliance state set in this attestation.
     * @return builder
     */
    inline def evidence(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.AttestationEvidenceArgs.Builder]*):
        com.pulumi.azurenative.policyinsights.AttestationAtSubscriptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.policyinsights.inputs.AttestationEvidenceArgs.builder
      builder.evidence(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.policyinsights.RemediationAtManagementGroupArgs.Builder)
    /**
     * @param failureThreshold The remediation failure threshold settings
     * @return builder
     */
    inline def failureThreshold(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.RemediationPropertiesFailureThresholdArgs.Builder]):
        com.pulumi.azurenative.policyinsights.RemediationAtManagementGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.RemediationPropertiesFailureThresholdArgs.builder
      builder.failureThreshold(args(argsBuilder).build)

    /**
     * @param filters The filters that will be applied to determine which resources to remediate.
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.RemediationFiltersArgs.Builder]):
        com.pulumi.azurenative.policyinsights.RemediationAtManagementGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.RemediationFiltersArgs.builder
      builder.filters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.policyinsights.RemediationAtResourceArgs.Builder)
    /**
     * @param failureThreshold The remediation failure threshold settings
     * @return builder
     */
    inline def failureThreshold(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.RemediationPropertiesFailureThresholdArgs.Builder]):
        com.pulumi.azurenative.policyinsights.RemediationAtResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.RemediationPropertiesFailureThresholdArgs.builder
      builder.failureThreshold(args(argsBuilder).build)

    /**
     * @param filters The filters that will be applied to determine which resources to remediate.
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.RemediationFiltersArgs.Builder]):
        com.pulumi.azurenative.policyinsights.RemediationAtResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.RemediationFiltersArgs.builder
      builder.filters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.policyinsights.RemediationAtResourceGroupArgs.Builder)
    /**
     * @param failureThreshold The remediation failure threshold settings
     * @return builder
     */
    inline def failureThreshold(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.RemediationPropertiesFailureThresholdArgs.Builder]):
        com.pulumi.azurenative.policyinsights.RemediationAtResourceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.RemediationPropertiesFailureThresholdArgs.builder
      builder.failureThreshold(args(argsBuilder).build)

    /**
     * @param filters The filters that will be applied to determine which resources to remediate.
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.RemediationFiltersArgs.Builder]):
        com.pulumi.azurenative.policyinsights.RemediationAtResourceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.RemediationFiltersArgs.builder
      builder.filters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.policyinsights.RemediationAtSubscriptionArgs.Builder)
    /**
     * @param failureThreshold The remediation failure threshold settings
     * @return builder
     */
    inline def failureThreshold(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.RemediationPropertiesFailureThresholdArgs.Builder]):
        com.pulumi.azurenative.policyinsights.RemediationAtSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.RemediationPropertiesFailureThresholdArgs.builder
      builder.failureThreshold(args(argsBuilder).build)

    /**
     * @param filters The filters that will be applied to determine which resources to remediate.
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.azurenative.policyinsights.inputs.RemediationFiltersArgs.Builder]):
        com.pulumi.azurenative.policyinsights.RemediationAtSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.policyinsights.inputs.RemediationFiltersArgs.builder
      builder.filters(args(argsBuilder).build)
