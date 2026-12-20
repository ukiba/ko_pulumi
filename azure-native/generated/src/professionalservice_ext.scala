package org.ukiba.ko_pulumi
package azurenative

object professionalservice_ext:
  extension (builder: com.pulumi.azurenative.professionalservice.ProfessionalServiceSubscriptionLevelArgs.Builder)
    /**
     * @param properties Properties of the ProfessionalService resource that are relevant for creation.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.professionalservice.inputs.ProfessionalServiceCreationPropertiesArgs.Builder]):
        com.pulumi.azurenative.professionalservice.ProfessionalServiceSubscriptionLevelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.professionalservice.inputs.ProfessionalServiceCreationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)
