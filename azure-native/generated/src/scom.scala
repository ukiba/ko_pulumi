package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object scom:
  /**
   * A SCOM instance resource
   * 
   * Uses Azure REST API version 2023-07-07-preview. In version 2.x of the Azure Native provider, it used API version 2023-07-07-preview.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:scom:Instance myInstace /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Scom/managedInstances/{instanceName}
   * ```
   */
  inline def Instance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scom.InstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.scom.InstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.scom.Instance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A gateway resource.
   * 
   * Uses Azure REST API version 2023-07-07-preview. In version 2.x of the Azure Native provider, it used API version 2023-07-07-preview.
   */
  inline def ManagedGateway(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scom.ManagedGatewayArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.scom.ManagedGatewayArgs.builder
    com.pulumi.azurenative.scom.ManagedGateway(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A monitored resource.
   * 
   * Uses Azure REST API version 2023-07-07-preview. In version 2.x of the Azure Native provider, it used API version 2023-07-07-preview.
   */
  inline def MonitoredResource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scom.MonitoredResourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.scom.MonitoredResourceArgs.builder
    com.pulumi.azurenative.scom.MonitoredResource(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ScomFunctions:
    /**
     * Get SCOM managed instance details
     * 
     * Uses Azure REST API version 2023-07-07-preview.
     */
    inline def getInstance(args: Endofunction[com.pulumi.azurenative.scom.inputs.GetInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scom.outputs.GetInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.scom.inputs.GetInstanceArgs.builder
      com.pulumi.azurenative.scom.ScomFunctions.getInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get SCOM managed instance details
     * 
     * Uses Azure REST API version 2023-07-07-preview.
     */
    inline def getInstancePlain(args: Endofunction[com.pulumi.azurenative.scom.inputs.GetInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scom.outputs.GetInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.scom.inputs.GetInstancePlainArgs.builder
      com.pulumi.azurenative.scom.ScomFunctions.getInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the details of the gateway resource.
     * 
     * Uses Azure REST API version 2023-07-07-preview.
     */
    inline def getManagedGateway(args: Endofunction[com.pulumi.azurenative.scom.inputs.GetManagedGatewayArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scom.outputs.GetManagedGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.scom.inputs.GetManagedGatewayArgs.builder
      com.pulumi.azurenative.scom.ScomFunctions.getManagedGateway(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the details of the gateway resource.
     * 
     * Uses Azure REST API version 2023-07-07-preview.
     */
    inline def getManagedGatewayPlain(args: Endofunction[com.pulumi.azurenative.scom.inputs.GetManagedGatewayPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scom.outputs.GetManagedGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.scom.inputs.GetManagedGatewayPlainArgs.builder
      com.pulumi.azurenative.scom.ScomFunctions.getManagedGatewayPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the details of the monitored resource.
     * 
     * Uses Azure REST API version 2023-07-07-preview.
     */
    inline def getMonitoredResource(args: Endofunction[com.pulumi.azurenative.scom.inputs.GetMonitoredResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scom.outputs.GetMonitoredResourceResult] =
      val argsBuilder = com.pulumi.azurenative.scom.inputs.GetMonitoredResourceArgs.builder
      com.pulumi.azurenative.scom.ScomFunctions.getMonitoredResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the details of the monitored resource.
     * 
     * Uses Azure REST API version 2023-07-07-preview.
     */
    inline def getMonitoredResourcePlain(args: Endofunction[com.pulumi.azurenative.scom.inputs.GetMonitoredResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scom.outputs.GetMonitoredResourceResult] =
      val argsBuilder = com.pulumi.azurenative.scom.inputs.GetMonitoredResourcePlainArgs.builder
      com.pulumi.azurenative.scom.ScomFunctions.getMonitoredResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
