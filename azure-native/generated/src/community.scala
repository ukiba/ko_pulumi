package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object community:
  object CommunityFunctions:
    /**
     * Get a CommunityTraining
     * 
     * Uses Azure REST API version 2023-11-01.
     */
    inline def getCommunityTraining(args: Endofunction[com.pulumi.azurenative.community.inputs.GetCommunityTrainingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.community.outputs.GetCommunityTrainingResult] =
      val argsBuilder = com.pulumi.azurenative.community.inputs.GetCommunityTrainingArgs.builder
      com.pulumi.azurenative.community.CommunityFunctions.getCommunityTraining(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CommunityTraining
     * 
     * Uses Azure REST API version 2023-11-01.
     */
    inline def getCommunityTrainingPlain(args: Endofunction[com.pulumi.azurenative.community.inputs.GetCommunityTrainingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.community.outputs.GetCommunityTrainingResult] =
      val argsBuilder = com.pulumi.azurenative.community.inputs.GetCommunityTrainingPlainArgs.builder
      com.pulumi.azurenative.community.CommunityFunctions.getCommunityTrainingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A CommunityProviderHub resource
   * 
   * Uses Azure REST API version 2023-11-01. In version 2.x of the Azure Native provider, it used API version 2023-11-01.
   */
  inline def CommunityTraining(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.community.CommunityTrainingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.community.CommunityTrainingArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.community.CommunityTraining(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
