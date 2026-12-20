package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object analysisservices:
  object AnalysisservicesFunctions:
    /**
     * Gets details about the specified Analysis Services server.
     * 
     * Uses Azure REST API version 2017-08-01.
     */
    inline def getServerDetails(args: Endofunction[com.pulumi.azurenative.analysisservices.inputs.GetServerDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.analysisservices.outputs.GetServerDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.analysisservices.inputs.GetServerDetailsArgs.builder
      com.pulumi.azurenative.analysisservices.AnalysisservicesFunctions.getServerDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details about the specified Analysis Services server.
     * 
     * Uses Azure REST API version 2017-08-01.
     */
    inline def getServerDetailsPlain(args: Endofunction[com.pulumi.azurenative.analysisservices.inputs.GetServerDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.analysisservices.outputs.GetServerDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.analysisservices.inputs.GetServerDetailsPlainArgs.builder
      com.pulumi.azurenative.analysisservices.AnalysisservicesFunctions.getServerDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Return the gateway status of the specified Analysis Services server instance.
     * 
     * Uses Azure REST API version 2017-08-01.
     */
    inline def listServerGatewayStatus(args: Endofunction[com.pulumi.azurenative.analysisservices.inputs.ListServerGatewayStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.analysisservices.outputs.ListServerGatewayStatusResult] =
      val argsBuilder = com.pulumi.azurenative.analysisservices.inputs.ListServerGatewayStatusArgs.builder
      com.pulumi.azurenative.analysisservices.AnalysisservicesFunctions.listServerGatewayStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Return the gateway status of the specified Analysis Services server instance.
     * 
     * Uses Azure REST API version 2017-08-01.
     */
    inline def listServerGatewayStatusPlain(args: Endofunction[com.pulumi.azurenative.analysisservices.inputs.ListServerGatewayStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.analysisservices.outputs.ListServerGatewayStatusResult] =
      val argsBuilder = com.pulumi.azurenative.analysisservices.inputs.ListServerGatewayStatusPlainArgs.builder
      com.pulumi.azurenative.analysisservices.AnalysisservicesFunctions.listServerGatewayStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Represents an instance of an Analysis Services resource.
   * 
   * Uses Azure REST API version 2017-08-01. In version 2.x of the Azure Native provider, it used API version 2017-08-01.
   */
  inline def ServerDetails(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.analysisservices.ServerDetailsArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.analysisservices.ServerDetailsArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.analysisservices.ServerDetails(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
