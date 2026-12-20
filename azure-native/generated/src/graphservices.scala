package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object graphservices:
  /**
   * Account details
   * 
   * Uses Azure REST API version 2023-04-13. In version 2.x of the Azure Native provider, it used API version 2023-04-13.
   */
  inline def Account(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.graphservices.AccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.graphservices.AccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.graphservices.Account(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object GraphservicesFunctions:
    /**
     * Returns account resource for a given name.
     * 
     * Uses Azure REST API version 2023-04-13.
     */
    inline def getAccount(args: Endofunction[com.pulumi.azurenative.graphservices.inputs.GetAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.graphservices.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.graphservices.inputs.GetAccountArgs.builder
      com.pulumi.azurenative.graphservices.GraphservicesFunctions.getAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns account resource for a given name.
     * 
     * Uses Azure REST API version 2023-04-13.
     */
    inline def getAccountPlain(args: Endofunction[com.pulumi.azurenative.graphservices.inputs.GetAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.graphservices.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.graphservices.inputs.GetAccountPlainArgs.builder
      com.pulumi.azurenative.graphservices.GraphservicesFunctions.getAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
