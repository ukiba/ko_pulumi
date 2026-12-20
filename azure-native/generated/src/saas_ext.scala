package org.ukiba.ko_pulumi
package azurenative

object saas_ext:
  extension (builder: com.pulumi.azurenative.saas.SaasSubscriptionLevelArgs.Builder)
    /**
     * @param properties Properties of the SaaS resource that are relevant for creation.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.saas.inputs.SaasCreationPropertiesArgs.Builder]):
        com.pulumi.azurenative.saas.SaasSubscriptionLevelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.saas.inputs.SaasCreationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)
