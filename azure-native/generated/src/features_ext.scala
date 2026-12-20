package org.ukiba.ko_pulumi
package azurenative

object features_ext:
  extension (builder: com.pulumi.azurenative.features.SubscriptionFeatureRegistrationArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.features.inputs.SubscriptionFeatureRegistrationPropertiesArgs.Builder]):
        com.pulumi.azurenative.features.SubscriptionFeatureRegistrationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.features.inputs.SubscriptionFeatureRegistrationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)
