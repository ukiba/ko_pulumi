package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object healthdataaiservices:
  /**
   * A HealthDataAIServicesProviderHub resource
   * 
   * Uses Azure REST API version 2024-09-20. In version 2.x of the Azure Native provider, it used API version 2024-02-28-preview.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:healthdataaiservices:DeidService nlrthrxaukih /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.HealthDataAIServices/deidServices/{deidServiceName}
   * ```
   */
  inline def DeidService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.healthdataaiservices.DeidServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.healthdataaiservices.DeidServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.healthdataaiservices.DeidService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object HealthdataaiservicesFunctions:
    /**
     * Get a DeidService
     * 
     * Uses Azure REST API version 2024-09-20.
     */
    inline def getDeidService(args: Endofunction[com.pulumi.azurenative.healthdataaiservices.inputs.GetDeidServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.healthdataaiservices.outputs.GetDeidServiceResult] =
      val argsBuilder = com.pulumi.azurenative.healthdataaiservices.inputs.GetDeidServiceArgs.builder
      com.pulumi.azurenative.healthdataaiservices.HealthdataaiservicesFunctions.getDeidService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DeidService
     * 
     * Uses Azure REST API version 2024-09-20.
     */
    inline def getDeidServicePlain(args: Endofunction[com.pulumi.azurenative.healthdataaiservices.inputs.GetDeidServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.healthdataaiservices.outputs.GetDeidServiceResult] =
      val argsBuilder = com.pulumi.azurenative.healthdataaiservices.inputs.GetDeidServicePlainArgs.builder
      com.pulumi.azurenative.healthdataaiservices.HealthdataaiservicesFunctions.getDeidServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific private connection
     * 
     * Uses Azure REST API version 2024-09-20.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.healthdataaiservices.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.healthdataaiservices.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.healthdataaiservices.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.healthdataaiservices.HealthdataaiservicesFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific private connection
     * 
     * Uses Azure REST API version 2024-09-20.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.healthdataaiservices.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.healthdataaiservices.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.healthdataaiservices.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.healthdataaiservices.HealthdataaiservicesFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Holder for private endpoint connections
   * 
   * Uses Azure REST API version 2024-09-20. In version 2.x of the Azure Native provider, it used API version 2024-02-28-preview.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.healthdataaiservices.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.healthdataaiservices.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.healthdataaiservices.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
