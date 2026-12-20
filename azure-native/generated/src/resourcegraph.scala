package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object resourcegraph:
  /**
   * Graph Query entity definition.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2020-04-01-preview.
   * 
   * Other available API versions: 2021-03-01, 2022-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resourcegraph [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GraphQuery(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resourcegraph.GraphQueryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resourcegraph.GraphQueryArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resourcegraph.GraphQuery(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ResourcegraphFunctions:
    /**
     * Get a single graph query by its resourceName.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2021-03-01, 2022-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resourcegraph [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGraphQuery(args: Endofunction[com.pulumi.azurenative.resourcegraph.inputs.GetGraphQueryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resourcegraph.outputs.GetGraphQueryResult] =
      val argsBuilder = com.pulumi.azurenative.resourcegraph.inputs.GetGraphQueryArgs.builder
      com.pulumi.azurenative.resourcegraph.ResourcegraphFunctions.getGraphQuery(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a single graph query by its resourceName.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2021-03-01, 2022-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resourcegraph [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGraphQueryPlain(args: Endofunction[com.pulumi.azurenative.resourcegraph.inputs.GetGraphQueryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resourcegraph.outputs.GetGraphQueryResult] =
      val argsBuilder = com.pulumi.azurenative.resourcegraph.inputs.GetGraphQueryPlainArgs.builder
      com.pulumi.azurenative.resourcegraph.ResourcegraphFunctions.getGraphQueryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
