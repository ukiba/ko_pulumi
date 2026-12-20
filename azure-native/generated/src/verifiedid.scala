package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object verifiedid:
  /**
   * A VerifiedId authority resource
   * 
   * Uses Azure REST API version 2024-01-26-preview. In version 2.x of the Azure Native provider, it used API version 2024-01-26-preview.
   */
  inline def Authority(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.verifiedid.AuthorityArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.verifiedid.AuthorityArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.verifiedid.Authority(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object VerifiedidFunctions:
    /**
     * Get a Authority
     * 
     * Uses Azure REST API version 2024-01-26-preview.
     */
    inline def getAuthority(args: Endofunction[com.pulumi.azurenative.verifiedid.inputs.GetAuthorityArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.verifiedid.outputs.GetAuthorityResult] =
      val argsBuilder = com.pulumi.azurenative.verifiedid.inputs.GetAuthorityArgs.builder
      com.pulumi.azurenative.verifiedid.VerifiedidFunctions.getAuthority(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Authority
     * 
     * Uses Azure REST API version 2024-01-26-preview.
     */
    inline def getAuthorityPlain(args: Endofunction[com.pulumi.azurenative.verifiedid.inputs.GetAuthorityPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.verifiedid.outputs.GetAuthorityResult] =
      val argsBuilder = com.pulumi.azurenative.verifiedid.inputs.GetAuthorityPlainArgs.builder
      com.pulumi.azurenative.verifiedid.VerifiedidFunctions.getAuthorityPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
