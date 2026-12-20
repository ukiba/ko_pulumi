package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object agfoodplatform:
  object AgfoodplatformFunctions:
    /**
     * Get specific Data Connector resource by DataConnectorName.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     */
    inline def getDataConnector(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.GetDataConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.agfoodplatform.outputs.GetDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.GetDataConnectorArgs.builder
      com.pulumi.azurenative.agfoodplatform.AgfoodplatformFunctions.getDataConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get specific Data Connector resource by DataConnectorName.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     */
    inline def getDataConnectorPlain(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.GetDataConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.agfoodplatform.outputs.GetDataConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.GetDataConnectorPlainArgs.builder
      com.pulumi.azurenative.agfoodplatform.AgfoodplatformFunctions.getDataConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get DataManagerForAgriculture resource.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     */
    inline def getDataManagerForAgricultureResource(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.GetDataManagerForAgricultureResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.agfoodplatform.outputs.GetDataManagerForAgricultureResourceResult] =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.GetDataManagerForAgricultureResourceArgs.builder
      com.pulumi.azurenative.agfoodplatform.AgfoodplatformFunctions.getDataManagerForAgricultureResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get DataManagerForAgriculture resource.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     */
    inline def getDataManagerForAgricultureResourcePlain(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.GetDataManagerForAgricultureResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.agfoodplatform.outputs.GetDataManagerForAgricultureResourceResult] =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.GetDataManagerForAgricultureResourcePlainArgs.builder
      com.pulumi.azurenative.agfoodplatform.AgfoodplatformFunctions.getDataManagerForAgricultureResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get installed extension details by extension id.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     */
    inline def getExtension(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.GetExtensionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.agfoodplatform.outputs.GetExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.GetExtensionArgs.builder
      com.pulumi.azurenative.agfoodplatform.AgfoodplatformFunctions.getExtension(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get installed extension details by extension id.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     */
    inline def getExtensionPlain(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.GetExtensionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.agfoodplatform.outputs.GetExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.GetExtensionPlainArgs.builder
      com.pulumi.azurenative.agfoodplatform.AgfoodplatformFunctions.getExtensionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Private endpoint connection object.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.agfoodplatform.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.agfoodplatform.AgfoodplatformFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Private endpoint connection object.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.agfoodplatform.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.agfoodplatform.AgfoodplatformFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get installed Solution details by Solution id.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     */
    inline def getSolution(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.GetSolutionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.agfoodplatform.outputs.GetSolutionResult] =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.GetSolutionArgs.builder
      com.pulumi.azurenative.agfoodplatform.AgfoodplatformFunctions.getSolution(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get installed Solution details by Solution id.
     * 
     * Uses Azure REST API version 2023-06-01-preview.
     */
    inline def getSolutionPlain(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.GetSolutionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.agfoodplatform.outputs.GetSolutionResult] =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.GetSolutionPlainArgs.builder
      com.pulumi.azurenative.agfoodplatform.AgfoodplatformFunctions.getSolutionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * DataConnector Model.
   * 
   * Uses Azure REST API version 2023-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   */
  inline def DataConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.agfoodplatform.DataConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.agfoodplatform.DataConnectorArgs.builder
    com.pulumi.azurenative.agfoodplatform.DataConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Data Manager For Agriculture ARM Resource.
   * 
   * Uses Azure REST API version 2023-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   */
  inline def DataManagerForAgricultureResource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.agfoodplatform.DataManagerForAgricultureResourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.agfoodplatform.DataManagerForAgricultureResourceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.agfoodplatform.DataManagerForAgricultureResource(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Extension resource.
   * 
   * Uses Azure REST API version 2023-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   */
  inline def Extension(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.agfoodplatform.ExtensionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.agfoodplatform.ExtensionArgs.builder
    com.pulumi.azurenative.agfoodplatform.Extension(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The private endpoint connection resource.
   * 
   * Uses Azure REST API version 2023-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.agfoodplatform.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.agfoodplatform.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.agfoodplatform.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Solution resource.
   * 
   * Uses Azure REST API version 2023-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   */
  inline def Solution(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.agfoodplatform.SolutionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.agfoodplatform.SolutionArgs.builder
    com.pulumi.azurenative.agfoodplatform.Solution(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
