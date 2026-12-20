package org.ukiba.ko_pulumi
package azurenative

object programenrollment_ext:
  extension (builder: com.pulumi.azurenative.programenrollment.EduEnrollmentArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.programenrollment.inputs.EduEnrollmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.programenrollment.EduEnrollmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.programenrollment.inputs.EduEnrollmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.programenrollment.inputs.EduEnrollmentPropertiesArgs.Builder)
    /**
     * @param domains The domain groups associated with this enrollment.
     * @return builder
     */
    inline def domains(args: Endofunction[com.pulumi.azurenative.programenrollment.inputs.DomainGroupArgs.Builder]*):
        com.pulumi.azurenative.programenrollment.inputs.EduEnrollmentPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.programenrollment.inputs.DomainGroupArgs.builder
      builder.domains(args.map(_(argsBuilder).build)*)
