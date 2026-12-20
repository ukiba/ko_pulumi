package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object engagementfabric:
  /**
   * The EngagementFabric account
   * 
   * Uses Azure REST API version 2018-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-09-01-preview.
   */
  inline def Account(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.engagementfabric.AccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.engagementfabric.AccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.engagementfabric.Account(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The EngagementFabric channel
   * 
   * Uses Azure REST API version 2018-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-09-01-preview.
   */
  inline def Channel(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.engagementfabric.ChannelArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.engagementfabric.ChannelArgs.builder
    com.pulumi.azurenative.engagementfabric.Channel(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object EngagementfabricFunctions:
    /**
     * The EngagementFabric account
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getAccount(args: Endofunction[com.pulumi.azurenative.engagementfabric.inputs.GetAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.engagementfabric.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.engagementfabric.inputs.GetAccountArgs.builder
      com.pulumi.azurenative.engagementfabric.EngagementfabricFunctions.getAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The EngagementFabric account
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getAccountPlain(args: Endofunction[com.pulumi.azurenative.engagementfabric.inputs.GetAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.engagementfabric.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.engagementfabric.inputs.GetAccountPlainArgs.builder
      com.pulumi.azurenative.engagementfabric.EngagementfabricFunctions.getAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The EngagementFabric channel
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getChannel(args: Endofunction[com.pulumi.azurenative.engagementfabric.inputs.GetChannelArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.engagementfabric.outputs.GetChannelResult] =
      val argsBuilder = com.pulumi.azurenative.engagementfabric.inputs.GetChannelArgs.builder
      com.pulumi.azurenative.engagementfabric.EngagementfabricFunctions.getChannel(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The EngagementFabric channel
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getChannelPlain(args: Endofunction[com.pulumi.azurenative.engagementfabric.inputs.GetChannelPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.engagementfabric.outputs.GetChannelResult] =
      val argsBuilder = com.pulumi.azurenative.engagementfabric.inputs.GetChannelPlainArgs.builder
      com.pulumi.azurenative.engagementfabric.EngagementfabricFunctions.getChannelPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List of the EngagementFabric channel descriptions
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def listAccountChannelTypes(args: Endofunction[com.pulumi.azurenative.engagementfabric.inputs.ListAccountChannelTypesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.engagementfabric.outputs.ListAccountChannelTypesResult] =
      val argsBuilder = com.pulumi.azurenative.engagementfabric.inputs.ListAccountChannelTypesArgs.builder
      com.pulumi.azurenative.engagementfabric.EngagementfabricFunctions.listAccountChannelTypes(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List of the EngagementFabric channel descriptions
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def listAccountChannelTypesPlain(args: Endofunction[com.pulumi.azurenative.engagementfabric.inputs.ListAccountChannelTypesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.engagementfabric.outputs.ListAccountChannelTypesResult] =
      val argsBuilder = com.pulumi.azurenative.engagementfabric.inputs.ListAccountChannelTypesPlainArgs.builder
      com.pulumi.azurenative.engagementfabric.EngagementfabricFunctions.listAccountChannelTypesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The list of the EngagementFabric account keys
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def listAccountKeys(args: Endofunction[com.pulumi.azurenative.engagementfabric.inputs.ListAccountKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.engagementfabric.outputs.ListAccountKeysResult] =
      val argsBuilder = com.pulumi.azurenative.engagementfabric.inputs.ListAccountKeysArgs.builder
      com.pulumi.azurenative.engagementfabric.EngagementfabricFunctions.listAccountKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The list of the EngagementFabric account keys
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def listAccountKeysPlain(args: Endofunction[com.pulumi.azurenative.engagementfabric.inputs.ListAccountKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.engagementfabric.outputs.ListAccountKeysResult] =
      val argsBuilder = com.pulumi.azurenative.engagementfabric.inputs.ListAccountKeysPlainArgs.builder
      com.pulumi.azurenative.engagementfabric.EngagementfabricFunctions.listAccountKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
