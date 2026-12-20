package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object softwareplan:
  /**
   * Response on GET of a hybrid use benefit
   * 
   * Uses Azure REST API version 2019-12-01. In version 2.x of the Azure Native provider, it used API version 2019-12-01.
   */
  inline def HybridUseBenefit(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.softwareplan.HybridUseBenefitArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.softwareplan.HybridUseBenefitArgs.builder
    com.pulumi.azurenative.softwareplan.HybridUseBenefit(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object SoftwareplanFunctions:
    /**
     * Gets a given plan ID
     * 
     * Uses Azure REST API version 2019-12-01.
     */
    inline def getHybridUseBenefit(args: Endofunction[com.pulumi.azurenative.softwareplan.inputs.GetHybridUseBenefitArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.softwareplan.outputs.GetHybridUseBenefitResult] =
      val argsBuilder = com.pulumi.azurenative.softwareplan.inputs.GetHybridUseBenefitArgs.builder
      com.pulumi.azurenative.softwareplan.SoftwareplanFunctions.getHybridUseBenefit(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a given plan ID
     * 
     * Uses Azure REST API version 2019-12-01.
     */
    inline def getHybridUseBenefitPlain(args: Endofunction[com.pulumi.azurenative.softwareplan.inputs.GetHybridUseBenefitPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.softwareplan.outputs.GetHybridUseBenefitResult] =
      val argsBuilder = com.pulumi.azurenative.softwareplan.inputs.GetHybridUseBenefitPlainArgs.builder
      com.pulumi.azurenative.softwareplan.SoftwareplanFunctions.getHybridUseBenefitPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
