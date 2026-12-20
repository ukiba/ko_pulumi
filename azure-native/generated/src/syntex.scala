package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object syntex:
  /**
   * Document processor details
   * 
   * Uses Azure REST API version 2022-09-15-preview. In version 2.x of the Azure Native provider, it used API version 2022-09-15-preview.
   */
  inline def DocumentProcessor(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.syntex.DocumentProcessorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.syntex.DocumentProcessorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.syntex.DocumentProcessor(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object SyntexFunctions:
    /**
     * Returns a document processor for a given name.
     * 
     * Uses Azure REST API version 2022-09-15-preview.
     */
    inline def getDocumentProcessor(args: Endofunction[com.pulumi.azurenative.syntex.inputs.GetDocumentProcessorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.syntex.outputs.GetDocumentProcessorResult] =
      val argsBuilder = com.pulumi.azurenative.syntex.inputs.GetDocumentProcessorArgs.builder
      com.pulumi.azurenative.syntex.SyntexFunctions.getDocumentProcessor(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a document processor for a given name.
     * 
     * Uses Azure REST API version 2022-09-15-preview.
     */
    inline def getDocumentProcessorPlain(args: Endofunction[com.pulumi.azurenative.syntex.inputs.GetDocumentProcessorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.syntex.outputs.GetDocumentProcessorResult] =
      val argsBuilder = com.pulumi.azurenative.syntex.inputs.GetDocumentProcessorPlainArgs.builder
      com.pulumi.azurenative.syntex.SyntexFunctions.getDocumentProcessorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
