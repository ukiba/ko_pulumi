package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object deviceupdate:
  /**
   * Device Update account details.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2023-07-01.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:deviceupdate:Account contoso /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.DeviceUpdate/accounts/{accountName}
   * ```
   */
  inline def Account(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceupdate.AccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceupdate.AccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceupdate.Account(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DeviceupdateFunctions:
    /**
     * Returns account details for the given account name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getAccount(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.GetAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceupdate.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.GetAccountArgs.builder
      com.pulumi.azurenative.deviceupdate.DeviceupdateFunctions.getAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns account details for the given account name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getAccountPlain(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.GetAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceupdate.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.GetAccountPlainArgs.builder
      com.pulumi.azurenative.deviceupdate.DeviceupdateFunctions.getAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns instance details for the given instance and account name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getInstance(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.GetInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceupdate.outputs.GetInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.GetInstanceArgs.builder
      com.pulumi.azurenative.deviceupdate.DeviceupdateFunctions.getInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns instance details for the given instance and account name.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getInstancePlain(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.GetInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceupdate.outputs.GetInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.GetInstancePlainArgs.builder
      com.pulumi.azurenative.deviceupdate.DeviceupdateFunctions.getInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the specified private endpoint connection associated with the device update account.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceupdate.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.deviceupdate.DeviceupdateFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the specified private endpoint connection associated with the device update account.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceupdate.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.deviceupdate.DeviceupdateFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * (INTERNAL - DO NOT USE) Get the specified private endpoint connection proxy associated with the device update account.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getPrivateEndpointConnectionProxy(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.GetPrivateEndpointConnectionProxyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceupdate.outputs.GetPrivateEndpointConnectionProxyResult] =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.GetPrivateEndpointConnectionProxyArgs.builder
      com.pulumi.azurenative.deviceupdate.DeviceupdateFunctions.getPrivateEndpointConnectionProxy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * (INTERNAL - DO NOT USE) Get the specified private endpoint connection proxy associated with the device update account.
     * 
     * Uses Azure REST API version 2023-07-01.
     */
    inline def getPrivateEndpointConnectionProxyPlain(args: Endofunction[com.pulumi.azurenative.deviceupdate.inputs.GetPrivateEndpointConnectionProxyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceupdate.outputs.GetPrivateEndpointConnectionProxyResult] =
      val argsBuilder = com.pulumi.azurenative.deviceupdate.inputs.GetPrivateEndpointConnectionProxyPlainArgs.builder
      com.pulumi.azurenative.deviceupdate.DeviceupdateFunctions.getPrivateEndpointConnectionProxyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Device Update instance details.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2023-07-01.
   */
  inline def Instance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceupdate.InstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceupdate.InstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceupdate.Instance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2023-07-01.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceupdate.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.deviceupdate.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.deviceupdate.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Private endpoint connection proxy details.
   * 
   * Uses Azure REST API version 2023-07-01. In version 2.x of the Azure Native provider, it used API version 2023-07-01.
   */
  inline def PrivateEndpointConnectionProxy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceupdate.PrivateEndpointConnectionProxyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.deviceupdate.PrivateEndpointConnectionProxyArgs.builder
    com.pulumi.azurenative.deviceupdate.PrivateEndpointConnectionProxy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
