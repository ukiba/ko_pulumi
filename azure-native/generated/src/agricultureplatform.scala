package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object agricultureplatform:
  /**
   * Schema of the AgriService resource from Microsoft.AgriculturePlatform resource provider.
   * 
   * Uses Azure REST API version 2024-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-06-01-preview.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:agricultureplatform:AgriService mnvxvlitiwbndijhbmgiejz /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.AgriculturePlatform/agriServices/{agriServiceResourceName}
   * ```
   */
  inline def AgriService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.agricultureplatform.AgriServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.agricultureplatform.AgriServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.agricultureplatform.AgriService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object AgricultureplatformFunctions:
    /**
     * Get a AgriServiceResource
     * 
     * Uses Azure REST API version 2024-06-01-preview.
     */
    inline def getAgriService(args: Endofunction[com.pulumi.azurenative.agricultureplatform.inputs.GetAgriServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.agricultureplatform.outputs.GetAgriServiceResult] =
      val argsBuilder = com.pulumi.azurenative.agricultureplatform.inputs.GetAgriServiceArgs.builder
      com.pulumi.azurenative.agricultureplatform.AgricultureplatformFunctions.getAgriService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AgriServiceResource
     * 
     * Uses Azure REST API version 2024-06-01-preview.
     */
    inline def getAgriServicePlain(args: Endofunction[com.pulumi.azurenative.agricultureplatform.inputs.GetAgriServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.agricultureplatform.outputs.GetAgriServiceResult] =
      val argsBuilder = com.pulumi.azurenative.agricultureplatform.inputs.GetAgriServicePlainArgs.builder
      com.pulumi.azurenative.agricultureplatform.AgricultureplatformFunctions.getAgriServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the list of available agri solutions.
     * 
     * Uses Azure REST API version 2024-06-01-preview.
     */
    inline def listAgriServiceAvailableSolutions(args: Endofunction[com.pulumi.azurenative.agricultureplatform.inputs.ListAgriServiceAvailableSolutionsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.agricultureplatform.outputs.ListAgriServiceAvailableSolutionsResult] =
      val argsBuilder = com.pulumi.azurenative.agricultureplatform.inputs.ListAgriServiceAvailableSolutionsArgs.builder
      com.pulumi.azurenative.agricultureplatform.AgricultureplatformFunctions.listAgriServiceAvailableSolutions(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the list of available agri solutions.
     * 
     * Uses Azure REST API version 2024-06-01-preview.
     */
    inline def listAgriServiceAvailableSolutionsPlain(args: Endofunction[com.pulumi.azurenative.agricultureplatform.inputs.ListAgriServiceAvailableSolutionsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.agricultureplatform.outputs.ListAgriServiceAvailableSolutionsResult] =
      val argsBuilder = com.pulumi.azurenative.agricultureplatform.inputs.ListAgriServiceAvailableSolutionsPlainArgs.builder
      com.pulumi.azurenative.agricultureplatform.AgricultureplatformFunctions.listAgriServiceAvailableSolutionsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
