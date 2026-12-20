package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object enterpriseknowledgegraph:
  /**
   * EnterpriseKnowledgeGraph resource definition
   * 
   * Uses Azure REST API version 2018-12-03. In version 2.x of the Azure Native provider, it used API version 2018-12-03.
   */
  inline def EnterpriseKnowledgeGraph(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.enterpriseknowledgegraph.EnterpriseKnowledgeGraphArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.enterpriseknowledgegraph.EnterpriseKnowledgeGraphArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.enterpriseknowledgegraph.EnterpriseKnowledgeGraph(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object EnterpriseknowledgegraphFunctions:
    /**
     * Returns a EnterpriseKnowledgeGraph service specified by the parameters.
     * 
     * Uses Azure REST API version 2018-12-03.
     */
    inline def getEnterpriseKnowledgeGraph(args: Endofunction[com.pulumi.azurenative.enterpriseknowledgegraph.inputs.GetEnterpriseKnowledgeGraphArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.enterpriseknowledgegraph.outputs.GetEnterpriseKnowledgeGraphResult] =
      val argsBuilder = com.pulumi.azurenative.enterpriseknowledgegraph.inputs.GetEnterpriseKnowledgeGraphArgs.builder
      com.pulumi.azurenative.enterpriseknowledgegraph.EnterpriseknowledgegraphFunctions.getEnterpriseKnowledgeGraph(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a EnterpriseKnowledgeGraph service specified by the parameters.
     * 
     * Uses Azure REST API version 2018-12-03.
     */
    inline def getEnterpriseKnowledgeGraphPlain(args: Endofunction[com.pulumi.azurenative.enterpriseknowledgegraph.inputs.GetEnterpriseKnowledgeGraphPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.enterpriseknowledgegraph.outputs.GetEnterpriseKnowledgeGraphResult] =
      val argsBuilder = com.pulumi.azurenative.enterpriseknowledgegraph.inputs.GetEnterpriseKnowledgeGraphPlainArgs.builder
      com.pulumi.azurenative.enterpriseknowledgegraph.EnterpriseknowledgegraphFunctions.getEnterpriseKnowledgeGraphPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
