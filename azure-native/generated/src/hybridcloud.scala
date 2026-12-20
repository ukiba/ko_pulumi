package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object hybridcloud:
  /**
   * Resource which represents the managed network connection between Azure Gateways and remote cloud gateways.
   * 
   * Uses Azure REST API version 2023-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-01-preview.
   */
  inline def CloudConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridcloud.CloudConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridcloud.CloudConnectionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridcloud.CloudConnection(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cloud Connector resource.
   * 
   * Uses Azure REST API version 2023-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-01-01-preview.
   */
  inline def CloudConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridcloud.CloudConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridcloud.CloudConnectorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridcloud.CloudConnector(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object HybridcloudFunctions:
    /**
     * Gets the specified cloud connection in a specified resource group.
     * 
     * Uses Azure REST API version 2023-01-01-preview.
     */
    inline def getCloudConnection(args: Endofunction[com.pulumi.azurenative.hybridcloud.inputs.GetCloudConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridcloud.outputs.GetCloudConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.hybridcloud.inputs.GetCloudConnectionArgs.builder
      com.pulumi.azurenative.hybridcloud.HybridcloudFunctions.getCloudConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified cloud connection in a specified resource group.
     * 
     * Uses Azure REST API version 2023-01-01-preview.
     */
    inline def getCloudConnectionPlain(args: Endofunction[com.pulumi.azurenative.hybridcloud.inputs.GetCloudConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridcloud.outputs.GetCloudConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.hybridcloud.inputs.GetCloudConnectionPlainArgs.builder
      com.pulumi.azurenative.hybridcloud.HybridcloudFunctions.getCloudConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified cloud connector in a specified resource group.
     * 
     * Uses Azure REST API version 2023-01-01-preview.
     */
    inline def getCloudConnector(args: Endofunction[com.pulumi.azurenative.hybridcloud.inputs.GetCloudConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridcloud.outputs.GetCloudConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.hybridcloud.inputs.GetCloudConnectorArgs.builder
      com.pulumi.azurenative.hybridcloud.HybridcloudFunctions.getCloudConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified cloud connector in a specified resource group.
     * 
     * Uses Azure REST API version 2023-01-01-preview.
     */
    inline def getCloudConnectorPlain(args: Endofunction[com.pulumi.azurenative.hybridcloud.inputs.GetCloudConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridcloud.outputs.GetCloudConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.hybridcloud.inputs.GetCloudConnectorPlainArgs.builder
      com.pulumi.azurenative.hybridcloud.HybridcloudFunctions.getCloudConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
