package org.ukiba.ko_pulumi
package azurenative

object billingtrust_ext:
  extension (builder: com.pulumi.azurenative.billingtrust.AssessmentArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.billingtrust.inputs.AssessmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.billingtrust.AssessmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingtrust.inputs.AssessmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingtrust.inputs.AssessmentPropertiesArgs.Builder)
    /**
     * @param initialValues Optional initial values applied to the rules created with this assessment. Write-only \u2014 these values are routed to the per-kind rules and are not returned on read.
     * @return builder
     */
    inline def initialValues(args: Endofunction[com.pulumi.azurenative.billingtrust.inputs.EduInitialValueArgs.Builder]*):
        com.pulumi.azurenative.billingtrust.inputs.AssessmentPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.billingtrust.inputs.EduInitialValueArgs.builder
      builder.initialValues(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.billingtrust.inputs.EduInitialValueArgs.Builder)
    /**
     * @param domains Per-domain entries to use when populating the education qualification rule. Only `domainNames` and `tenantId` are read from this payload; `state` and `error` on each entry are populated by the service.
     * @return builder
     */
    inline def domains(args: Endofunction[com.pulumi.azurenative.billingtrust.inputs.DomainEntryArgs.Builder]*):
        com.pulumi.azurenative.billingtrust.inputs.EduInitialValueArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.billingtrust.inputs.DomainEntryArgs.builder
      builder.domains(args.map(_(argsBuilder).build)*)
