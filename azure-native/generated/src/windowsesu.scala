package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object windowsesu:
  /**
   * MAK key details.
   * 
   * Uses Azure REST API version 2019-09-16-preview. In version 2.x of the Azure Native provider, it used API version 2019-09-16-preview.
   */
  inline def MultipleActivationKey(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.windowsesu.MultipleActivationKeyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.windowsesu.MultipleActivationKeyArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.windowsesu.MultipleActivationKey(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object WindowsesuFunctions:
    /**
     * Get a MAK key.
     * 
     * Uses Azure REST API version 2019-09-16-preview.
     */
    inline def getMultipleActivationKey(args: Endofunction[com.pulumi.azurenative.windowsesu.inputs.GetMultipleActivationKeyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.windowsesu.outputs.GetMultipleActivationKeyResult] =
      val argsBuilder = com.pulumi.azurenative.windowsesu.inputs.GetMultipleActivationKeyArgs.builder
      com.pulumi.azurenative.windowsesu.WindowsesuFunctions.getMultipleActivationKey(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a MAK key.
     * 
     * Uses Azure REST API version 2019-09-16-preview.
     */
    inline def getMultipleActivationKeyPlain(args: Endofunction[com.pulumi.azurenative.windowsesu.inputs.GetMultipleActivationKeyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.windowsesu.outputs.GetMultipleActivationKeyResult] =
      val argsBuilder = com.pulumi.azurenative.windowsesu.inputs.GetMultipleActivationKeyPlainArgs.builder
      com.pulumi.azurenative.windowsesu.WindowsesuFunctions.getMultipleActivationKeyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
