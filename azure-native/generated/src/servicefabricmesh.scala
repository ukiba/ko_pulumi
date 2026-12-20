package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object servicefabricmesh:
  /**
   * This type describes an application resource.
   * 
   * Uses Azure REST API version 2018-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-09-01-preview.
   */
  inline def Application(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicefabricmesh.ApplicationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicefabricmesh.ApplicationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicefabricmesh.Application(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * This type describes a gateway resource.
   * 
   * Uses Azure REST API version 2018-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-09-01-preview.
   */
  inline def Gateway(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicefabricmesh.GatewayArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicefabricmesh.GatewayArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicefabricmesh.Gateway(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * This type describes a network resource.
   * 
   * Uses Azure REST API version 2018-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-09-01-preview.
   */
  inline def Network(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicefabricmesh.NetworkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicefabricmesh.NetworkArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicefabricmesh.Network(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * This type describes a secret resource.
   * 
   * Uses Azure REST API version 2018-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-09-01-preview.
   */
  inline def Secret(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicefabricmesh.SecretArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicefabricmesh.SecretArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicefabricmesh.Secret(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * This type describes a value of a secret resource. The name of this resource is the version identifier corresponding to this secret value.
   * 
   * Uses Azure REST API version 2018-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-09-01-preview.
   */
  inline def SecretValue(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicefabricmesh.SecretValueArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicefabricmesh.SecretValueArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicefabricmesh.SecretValue(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ServicefabricmeshFunctions:
    /**
     * Gets the information about the application resource with the given name. The information include the description and other properties of the application.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getApplication(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.GetApplicationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabricmesh.outputs.GetApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.GetApplicationArgs.builder
      com.pulumi.azurenative.servicefabricmesh.ServicefabricmeshFunctions.getApplication(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the information about the application resource with the given name. The information include the description and other properties of the application.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getApplicationPlain(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.GetApplicationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabricmesh.outputs.GetApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.GetApplicationPlainArgs.builder
      com.pulumi.azurenative.servicefabricmesh.ServicefabricmeshFunctions.getApplicationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the information about the gateway resource with the given name. The information include the description and other properties of the gateway.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getGateway(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.GetGatewayArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabricmesh.outputs.GetGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.GetGatewayArgs.builder
      com.pulumi.azurenative.servicefabricmesh.ServicefabricmeshFunctions.getGateway(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the information about the gateway resource with the given name. The information include the description and other properties of the gateway.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getGatewayPlain(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.GetGatewayPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabricmesh.outputs.GetGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.GetGatewayPlainArgs.builder
      com.pulumi.azurenative.servicefabricmesh.ServicefabricmeshFunctions.getGatewayPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the information about the network resource with the given name. The information include the description and other properties of the network.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getNetwork(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.GetNetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabricmesh.outputs.GetNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.GetNetworkArgs.builder
      com.pulumi.azurenative.servicefabricmesh.ServicefabricmeshFunctions.getNetwork(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the information about the network resource with the given name. The information include the description and other properties of the network.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getNetworkPlain(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.GetNetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabricmesh.outputs.GetNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.GetNetworkPlainArgs.builder
      com.pulumi.azurenative.servicefabricmesh.ServicefabricmeshFunctions.getNetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the information about the secret resource with the given name. The information include the description and other properties of the secret.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getSecret(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.GetSecretArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabricmesh.outputs.GetSecretResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.GetSecretArgs.builder
      com.pulumi.azurenative.servicefabricmesh.ServicefabricmeshFunctions.getSecret(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the information about the secret resource with the given name. The information include the description and other properties of the secret.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getSecretPlain(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.GetSecretPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabricmesh.outputs.GetSecretResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.GetSecretPlainArgs.builder
      com.pulumi.azurenative.servicefabricmesh.ServicefabricmeshFunctions.getSecretPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the information about the specified named secret value resources. The information does not include the actual value of the secret.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getSecretValue(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.GetSecretValueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabricmesh.outputs.GetSecretValueResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.GetSecretValueArgs.builder
      com.pulumi.azurenative.servicefabricmesh.ServicefabricmeshFunctions.getSecretValue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the information about the specified named secret value resources. The information does not include the actual value of the secret.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getSecretValuePlain(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.GetSecretValuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabricmesh.outputs.GetSecretValueResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.GetSecretValuePlainArgs.builder
      com.pulumi.azurenative.servicefabricmesh.ServicefabricmeshFunctions.getSecretValuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the information about the volume resource with the given name. The information include the description and other properties of the volume.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getVolume(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.GetVolumeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabricmesh.outputs.GetVolumeResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.GetVolumeArgs.builder
      com.pulumi.azurenative.servicefabricmesh.ServicefabricmeshFunctions.getVolume(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the information about the volume resource with the given name. The information include the description and other properties of the volume.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getVolumePlain(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.GetVolumePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabricmesh.outputs.GetVolumeResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.GetVolumePlainArgs.builder
      com.pulumi.azurenative.servicefabricmesh.ServicefabricmeshFunctions.getVolumePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists the decrypted value of the specified named value of the secret resource. This is a privileged operation.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def listSecretValue(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.ListSecretValueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabricmesh.outputs.ListSecretValueResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.ListSecretValueArgs.builder
      com.pulumi.azurenative.servicefabricmesh.ServicefabricmeshFunctions.listSecretValue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists the decrypted value of the specified named value of the secret resource. This is a privileged operation.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def listSecretValuePlain(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.ListSecretValuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabricmesh.outputs.ListSecretValueResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.ListSecretValuePlainArgs.builder
      com.pulumi.azurenative.servicefabricmesh.ServicefabricmeshFunctions.listSecretValuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * This type describes a volume resource.
   * 
   * Uses Azure REST API version 2018-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-09-01-preview.
   */
  inline def Volume(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicefabricmesh.VolumeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicefabricmesh.VolumeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicefabricmesh.Volume(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
