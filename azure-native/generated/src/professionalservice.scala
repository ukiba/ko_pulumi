package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object professionalservice:
  /**
   * ProfessionalService REST API resource definition.
   * 
   * Uses Azure REST API version 2023-07-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-07-01-preview.
   */
  inline def ProfessionalServiceSubscriptionLevel(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.professionalservice.ProfessionalServiceSubscriptionLevelArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.professionalservice.ProfessionalServiceSubscriptionLevelArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.professionalservice.ProfessionalServiceSubscriptionLevel(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ProfessionalserviceFunctions:
    /**
     * Gets information about the specified Subscription Level ProfessionalService.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     */
    inline def getProfessionalServiceSubscriptionLevel(args: Endofunction[com.pulumi.azurenative.professionalservice.inputs.GetProfessionalServiceSubscriptionLevelArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.professionalservice.outputs.GetProfessionalServiceSubscriptionLevelResult] =
      val argsBuilder = com.pulumi.azurenative.professionalservice.inputs.GetProfessionalServiceSubscriptionLevelArgs.builder
      com.pulumi.azurenative.professionalservice.ProfessionalserviceFunctions.getProfessionalServiceSubscriptionLevel(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified Subscription Level ProfessionalService.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     */
    inline def getProfessionalServiceSubscriptionLevelPlain(args: Endofunction[com.pulumi.azurenative.professionalservice.inputs.GetProfessionalServiceSubscriptionLevelPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.professionalservice.outputs.GetProfessionalServiceSubscriptionLevelResult] =
      val argsBuilder = com.pulumi.azurenative.professionalservice.inputs.GetProfessionalServiceSubscriptionLevelPlainArgs.builder
      com.pulumi.azurenative.professionalservice.ProfessionalserviceFunctions.getProfessionalServiceSubscriptionLevelPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
