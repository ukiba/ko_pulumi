package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object addons:
  object AddonsFunctions:
    /**
     * Returns whether or not the canonical support plan of type {type} is enabled for the subscription.
     * 
     * Uses Azure REST API version 2018-03-01.
     */
    inline def getSupportPlanType(args: Endofunction[com.pulumi.azurenative.addons.inputs.GetSupportPlanTypeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.addons.outputs.GetSupportPlanTypeResult] =
      val argsBuilder = com.pulumi.azurenative.addons.inputs.GetSupportPlanTypeArgs.builder
      com.pulumi.azurenative.addons.AddonsFunctions.getSupportPlanType(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns whether or not the canonical support plan of type {type} is enabled for the subscription.
     * 
     * Uses Azure REST API version 2018-03-01.
     */
    inline def getSupportPlanTypePlain(args: Endofunction[com.pulumi.azurenative.addons.inputs.GetSupportPlanTypePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.addons.outputs.GetSupportPlanTypeResult] =
      val argsBuilder = com.pulumi.azurenative.addons.inputs.GetSupportPlanTypePlainArgs.builder
      com.pulumi.azurenative.addons.AddonsFunctions.getSupportPlanTypePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The status of the Canonical support plan.
   * 
   * Uses Azure REST API version 2018-03-01. In version 2.x of the Azure Native provider, it used API version 2018-03-01.
   */
  inline def SupportPlanType(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.addons.SupportPlanTypeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.addons.SupportPlanTypeArgs.builder
    com.pulumi.azurenative.addons.SupportPlanType(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
