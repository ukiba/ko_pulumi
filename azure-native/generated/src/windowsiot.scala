package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object windowsiot:
  /**
   * The description of the Windows IoT Device Service.
   * 
   * Uses Azure REST API version 2019-06-01. In version 2.x of the Azure Native provider, it used API version 2019-06-01.
   */
  inline def Service(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.windowsiot.ServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.windowsiot.ServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.windowsiot.Service(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object WindowsiotFunctions:
    /**
     * Get the non-security related metadata of a Windows IoT Device Service.
     * 
     * Uses Azure REST API version 2019-06-01.
     */
    inline def getService(args: Endofunction[com.pulumi.azurenative.windowsiot.inputs.GetServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.windowsiot.outputs.GetServiceResult] =
      val argsBuilder = com.pulumi.azurenative.windowsiot.inputs.GetServiceArgs.builder
      com.pulumi.azurenative.windowsiot.WindowsiotFunctions.getService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the non-security related metadata of a Windows IoT Device Service.
     * 
     * Uses Azure REST API version 2019-06-01.
     */
    inline def getServicePlain(args: Endofunction[com.pulumi.azurenative.windowsiot.inputs.GetServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.windowsiot.outputs.GetServiceResult] =
      val argsBuilder = com.pulumi.azurenative.windowsiot.inputs.GetServicePlainArgs.builder
      com.pulumi.azurenative.windowsiot.WindowsiotFunctions.getServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
