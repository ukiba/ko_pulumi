package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object applink:
  /**
   * AppLink resource
   * 
   * Uses Azure REST API version 2025-08-01-preview.
   */
  inline def AppLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.applink.AppLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.applink.AppLinkArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.applink.AppLink(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * AppLink Member resource
   * 
   * Uses Azure REST API version 2025-08-01-preview.
   */
  inline def AppLinkMember(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.applink.AppLinkMemberArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.applink.AppLinkMemberArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.applink.AppLinkMember(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ApplinkFunctions:
    /**
     * Get an AppLink.
     * 
     * Uses Azure REST API version 2025-08-01-preview.
     */
    inline def getAppLink(args: Endofunction[com.pulumi.azurenative.applink.inputs.GetAppLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applink.outputs.GetAppLinkResult] =
      val argsBuilder = com.pulumi.azurenative.applink.inputs.GetAppLinkArgs.builder
      com.pulumi.azurenative.applink.ApplinkFunctions.getAppLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an AppLink.
     * 
     * Uses Azure REST API version 2025-08-01-preview.
     */
    inline def getAppLinkPlain(args: Endofunction[com.pulumi.azurenative.applink.inputs.GetAppLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applink.outputs.GetAppLinkResult] =
      val argsBuilder = com.pulumi.azurenative.applink.inputs.GetAppLinkPlainArgs.builder
      com.pulumi.azurenative.applink.ApplinkFunctions.getAppLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an AppLinkMember.
     * 
     * Uses Azure REST API version 2025-08-01-preview.
     */
    inline def getAppLinkMember(args: Endofunction[com.pulumi.azurenative.applink.inputs.GetAppLinkMemberArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.applink.outputs.GetAppLinkMemberResult] =
      val argsBuilder = com.pulumi.azurenative.applink.inputs.GetAppLinkMemberArgs.builder
      com.pulumi.azurenative.applink.ApplinkFunctions.getAppLinkMember(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an AppLinkMember.
     * 
     * Uses Azure REST API version 2025-08-01-preview.
     */
    inline def getAppLinkMemberPlain(args: Endofunction[com.pulumi.azurenative.applink.inputs.GetAppLinkMemberPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.applink.outputs.GetAppLinkMemberResult] =
      val argsBuilder = com.pulumi.azurenative.applink.inputs.GetAppLinkMemberPlainArgs.builder
      com.pulumi.azurenative.applink.ApplinkFunctions.getAppLinkMemberPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
