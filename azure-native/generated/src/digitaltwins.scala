package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object digitaltwins:
  /**
   * The description of the DigitalTwins service.
   * 
   * Uses Azure REST API version 2023-01-31. In version 2.x of the Azure Native provider, it used API version 2023-01-31.
   */
  inline def DigitalTwin(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.digitaltwins.DigitalTwinArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.digitaltwins.DigitalTwinArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.digitaltwins.DigitalTwin(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * DigitalTwinsInstance endpoint resource.
   * 
   * Uses Azure REST API version 2023-01-31. In version 2.x of the Azure Native provider, it used API version 2023-01-31.
   */
  inline def DigitalTwinsEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.digitaltwins.DigitalTwinsEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.digitaltwins.DigitalTwinsEndpointArgs.builder
    com.pulumi.azurenative.digitaltwins.DigitalTwinsEndpoint(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DigitaltwinsFunctions:
    /**
     * Get DigitalTwinsInstances resource.
     * 
     * Uses Azure REST API version 2023-01-31.
     */
    inline def getDigitalTwin(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.GetDigitalTwinArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.digitaltwins.outputs.GetDigitalTwinResult] =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.GetDigitalTwinArgs.builder
      com.pulumi.azurenative.digitaltwins.DigitaltwinsFunctions.getDigitalTwin(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get DigitalTwinsInstances resource.
     * 
     * Uses Azure REST API version 2023-01-31.
     */
    inline def getDigitalTwinPlain(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.GetDigitalTwinPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.digitaltwins.outputs.GetDigitalTwinResult] =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.GetDigitalTwinPlainArgs.builder
      com.pulumi.azurenative.digitaltwins.DigitaltwinsFunctions.getDigitalTwinPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get DigitalTwinsInstances Endpoint.
     * 
     * Uses Azure REST API version 2023-01-31.
     */
    inline def getDigitalTwinsEndpoint(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.GetDigitalTwinsEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.digitaltwins.outputs.GetDigitalTwinsEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.GetDigitalTwinsEndpointArgs.builder
      com.pulumi.azurenative.digitaltwins.DigitaltwinsFunctions.getDigitalTwinsEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get DigitalTwinsInstances Endpoint.
     * 
     * Uses Azure REST API version 2023-01-31.
     */
    inline def getDigitalTwinsEndpointPlain(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.GetDigitalTwinsEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.digitaltwins.outputs.GetDigitalTwinsEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.GetDigitalTwinsEndpointPlainArgs.builder
      com.pulumi.azurenative.digitaltwins.DigitaltwinsFunctions.getDigitalTwinsEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get private endpoint connection properties for the given private endpoint.
     * 
     * Uses Azure REST API version 2023-01-31.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.digitaltwins.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.digitaltwins.DigitaltwinsFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get private endpoint connection properties for the given private endpoint.
     * 
     * Uses Azure REST API version 2023-01-31.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.digitaltwins.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.digitaltwins.DigitaltwinsFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the description of an existing time series database connection.
     * 
     * Uses Azure REST API version 2023-01-31.
     */
    inline def getTimeSeriesDatabaseConnection(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.GetTimeSeriesDatabaseConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.digitaltwins.outputs.GetTimeSeriesDatabaseConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.GetTimeSeriesDatabaseConnectionArgs.builder
      com.pulumi.azurenative.digitaltwins.DigitaltwinsFunctions.getTimeSeriesDatabaseConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the description of an existing time series database connection.
     * 
     * Uses Azure REST API version 2023-01-31.
     */
    inline def getTimeSeriesDatabaseConnectionPlain(args: Endofunction[com.pulumi.azurenative.digitaltwins.inputs.GetTimeSeriesDatabaseConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.digitaltwins.outputs.GetTimeSeriesDatabaseConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.digitaltwins.inputs.GetTimeSeriesDatabaseConnectionPlainArgs.builder
      com.pulumi.azurenative.digitaltwins.DigitaltwinsFunctions.getTimeSeriesDatabaseConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The private endpoint connection of a Digital Twin.
   * 
   * Uses Azure REST API version 2023-01-31. In version 2.x of the Azure Native provider, it used API version 2023-01-31.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.digitaltwins.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.digitaltwins.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.digitaltwins.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a time series database connection resource.
   * 
   * Uses Azure REST API version 2023-01-31. In version 2.x of the Azure Native provider, it used API version 2023-01-31.
   */
  inline def TimeSeriesDatabaseConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.digitaltwins.TimeSeriesDatabaseConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.digitaltwins.TimeSeriesDatabaseConnectionArgs.builder
    com.pulumi.azurenative.digitaltwins.TimeSeriesDatabaseConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
