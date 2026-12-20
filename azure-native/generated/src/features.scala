package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object features:
  object FeaturesFunctions:
    /**
     * Returns a feature registration
     * 
     * Uses Azure REST API version 2021-07-01.
     */
    inline def getSubscriptionFeatureRegistration(args: Endofunction[com.pulumi.azurenative.features.inputs.GetSubscriptionFeatureRegistrationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.features.outputs.GetSubscriptionFeatureRegistrationResult] =
      val argsBuilder = com.pulumi.azurenative.features.inputs.GetSubscriptionFeatureRegistrationArgs.builder
      com.pulumi.azurenative.features.FeaturesFunctions.getSubscriptionFeatureRegistration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a feature registration
     * 
     * Uses Azure REST API version 2021-07-01.
     */
    inline def getSubscriptionFeatureRegistrationPlain(args: Endofunction[com.pulumi.azurenative.features.inputs.GetSubscriptionFeatureRegistrationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.features.outputs.GetSubscriptionFeatureRegistrationResult] =
      val argsBuilder = com.pulumi.azurenative.features.inputs.GetSubscriptionFeatureRegistrationPlainArgs.builder
      com.pulumi.azurenative.features.FeaturesFunctions.getSubscriptionFeatureRegistrationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Subscription feature registration details
   * 
   * Uses Azure REST API version 2021-07-01. In version 2.x of the Azure Native provider, it used API version 2021-07-01.
   */
  inline def SubscriptionFeatureRegistration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.features.SubscriptionFeatureRegistrationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.features.SubscriptionFeatureRegistrationArgs.builder
    com.pulumi.azurenative.features.SubscriptionFeatureRegistration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
