package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object saas:
  object SaasFunctions:
    /**
     * Gets information about the specified Subscription Level SaaS.
     * 
     * Uses Azure REST API version 2018-03-01-beta.
     */
    inline def getSaasSubscriptionLevel(args: Endofunction[com.pulumi.azurenative.saas.inputs.GetSaasSubscriptionLevelArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.saas.outputs.GetSaasSubscriptionLevelResult] =
      val argsBuilder = com.pulumi.azurenative.saas.inputs.GetSaasSubscriptionLevelArgs.builder
      com.pulumi.azurenative.saas.SaasFunctions.getSaasSubscriptionLevel(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified Subscription Level SaaS.
     * 
     * Uses Azure REST API version 2018-03-01-beta.
     */
    inline def getSaasSubscriptionLevelPlain(args: Endofunction[com.pulumi.azurenative.saas.inputs.GetSaasSubscriptionLevelPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.saas.outputs.GetSaasSubscriptionLevelResult] =
      val argsBuilder = com.pulumi.azurenative.saas.inputs.GetSaasSubscriptionLevelPlainArgs.builder
      com.pulumi.azurenative.saas.SaasFunctions.getSaasSubscriptionLevelPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the ISV access token for a SaaS resource.
     * 
     * Uses Azure REST API version 2018-03-01-beta.
     */
    inline def listSaasResourceAccessToken(args: Endofunction[com.pulumi.azurenative.saas.inputs.ListSaasResourceAccessTokenArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.saas.outputs.ListSaasResourceAccessTokenResult] =
      val argsBuilder = com.pulumi.azurenative.saas.inputs.ListSaasResourceAccessTokenArgs.builder
      com.pulumi.azurenative.saas.SaasFunctions.listSaasResourceAccessToken(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the ISV access token for a SaaS resource.
     * 
     * Uses Azure REST API version 2018-03-01-beta.
     */
    inline def listSaasResourceAccessTokenPlain(args: Endofunction[com.pulumi.azurenative.saas.inputs.ListSaasResourceAccessTokenPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.saas.outputs.ListSaasResourceAccessTokenResult] =
      val argsBuilder = com.pulumi.azurenative.saas.inputs.ListSaasResourceAccessTokenPlainArgs.builder
      com.pulumi.azurenative.saas.SaasFunctions.listSaasResourceAccessTokenPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the ISV access token for a specified Subscription Level SaaS.
     * 
     * Uses Azure REST API version 2018-03-01-beta.
     */
    inline def listSaasSubscriptionLevelAccessToken(args: Endofunction[com.pulumi.azurenative.saas.inputs.ListSaasSubscriptionLevelAccessTokenArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.saas.outputs.ListSaasSubscriptionLevelAccessTokenResult] =
      val argsBuilder = com.pulumi.azurenative.saas.inputs.ListSaasSubscriptionLevelAccessTokenArgs.builder
      com.pulumi.azurenative.saas.SaasFunctions.listSaasSubscriptionLevelAccessToken(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the ISV access token for a specified Subscription Level SaaS.
     * 
     * Uses Azure REST API version 2018-03-01-beta.
     */
    inline def listSaasSubscriptionLevelAccessTokenPlain(args: Endofunction[com.pulumi.azurenative.saas.inputs.ListSaasSubscriptionLevelAccessTokenPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.saas.outputs.ListSaasSubscriptionLevelAccessTokenResult] =
      val argsBuilder = com.pulumi.azurenative.saas.inputs.ListSaasSubscriptionLevelAccessTokenPlainArgs.builder
      com.pulumi.azurenative.saas.SaasFunctions.listSaasSubscriptionLevelAccessTokenPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * SaaS REST API resource definition.
   * 
   * Uses Azure REST API version 2018-03-01-beta. In version 2.x of the Azure Native provider, it used API version 2018-03-01-beta.
   */
  inline def SaasSubscriptionLevel(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.saas.SaasSubscriptionLevelArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.saas.SaasSubscriptionLevelArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.saas.SaasSubscriptionLevel(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
