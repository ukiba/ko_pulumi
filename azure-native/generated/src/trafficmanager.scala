package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object trafficmanager:
  /**
   * Class representing a Traffic Manager endpoint.
   * 
   * Uses Azure REST API version 2022-04-01.
   * 
   * Other available API versions: 2015-11-01, 2017-03-01, 2017-05-01, 2018-02-01, 2018-03-01, 2018-04-01, 2018-08-01, 2022-04-01-preview, 2024-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native trafficmanager [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Endpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.trafficmanager.EndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.trafficmanager.EndpointArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.trafficmanager.Endpoint(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a Traffic Manager profile.
   * 
   * Uses Azure REST API version 2022-04-01.
   * 
   * Other available API versions: 2015-11-01, 2017-03-01, 2017-05-01, 2018-02-01, 2018-03-01, 2018-04-01, 2018-08-01, 2022-04-01-preview, 2024-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native trafficmanager [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Profile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.trafficmanager.ProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.trafficmanager.ProfileArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.trafficmanager.Profile(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing Traffic Manager User Metrics.
   * 
   * Uses Azure REST API version 2022-04-01.
   * 
   * Other available API versions: 2017-09-01-preview, 2018-04-01, 2018-08-01, 2022-04-01-preview, 2024-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native trafficmanager [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TrafficManagerUserMetricsKey(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.trafficmanager.TrafficManagerUserMetricsKeyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.trafficmanager.TrafficManagerUserMetricsKeyArgs.builder
    com.pulumi.azurenative.trafficmanager.TrafficManagerUserMetricsKey(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object TrafficmanagerFunctions:
    /**
     * Gets a Traffic Manager endpoint.
     * 
     * Uses Azure REST API version 2022-04-01.
     * 
     * Other available API versions: 2015-11-01, 2017-03-01, 2017-05-01, 2018-02-01, 2018-03-01, 2018-04-01, 2018-08-01, 2022-04-01-preview, 2024-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native trafficmanager [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEndpoint(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.GetEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.trafficmanager.outputs.GetEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.GetEndpointArgs.builder
      com.pulumi.azurenative.trafficmanager.TrafficmanagerFunctions.getEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Traffic Manager endpoint.
     * 
     * Uses Azure REST API version 2022-04-01.
     * 
     * Other available API versions: 2015-11-01, 2017-03-01, 2017-05-01, 2018-02-01, 2018-03-01, 2018-04-01, 2018-08-01, 2022-04-01-preview, 2024-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native trafficmanager [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEndpointPlain(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.GetEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.trafficmanager.outputs.GetEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.GetEndpointPlainArgs.builder
      com.pulumi.azurenative.trafficmanager.TrafficmanagerFunctions.getEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Traffic Manager profile.
     * 
     * Uses Azure REST API version 2022-04-01.
     * 
     * Other available API versions: 2015-11-01, 2017-03-01, 2017-05-01, 2018-02-01, 2018-03-01, 2018-04-01, 2018-08-01, 2022-04-01-preview, 2024-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native trafficmanager [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProfile(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.GetProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.trafficmanager.outputs.GetProfileResult] =
      val argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.GetProfileArgs.builder
      com.pulumi.azurenative.trafficmanager.TrafficmanagerFunctions.getProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Traffic Manager profile.
     * 
     * Uses Azure REST API version 2022-04-01.
     * 
     * Other available API versions: 2015-11-01, 2017-03-01, 2017-05-01, 2018-02-01, 2018-03-01, 2018-04-01, 2018-08-01, 2022-04-01-preview, 2024-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native trafficmanager [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProfilePlain(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.GetProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.trafficmanager.outputs.GetProfileResult] =
      val argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.GetProfilePlainArgs.builder
      com.pulumi.azurenative.trafficmanager.TrafficmanagerFunctions.getProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the subscription-level key used for Real User Metrics collection.
     * 
     * Uses Azure REST API version 2022-04-01.
     * 
     * Other available API versions: 2017-09-01-preview, 2018-04-01, 2018-08-01, 2022-04-01-preview, 2024-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native trafficmanager [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTrafficManagerUserMetricsKey(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.GetTrafficManagerUserMetricsKeyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.trafficmanager.outputs.GetTrafficManagerUserMetricsKeyResult] =
      val argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.GetTrafficManagerUserMetricsKeyArgs.builder
      com.pulumi.azurenative.trafficmanager.TrafficmanagerFunctions.getTrafficManagerUserMetricsKey(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the subscription-level key used for Real User Metrics collection.
     * 
     * Uses Azure REST API version 2022-04-01.
     * 
     * Other available API versions: 2017-09-01-preview, 2018-04-01, 2018-08-01, 2022-04-01-preview, 2024-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native trafficmanager [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTrafficManagerUserMetricsKeyPlain(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.GetTrafficManagerUserMetricsKeyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.trafficmanager.outputs.GetTrafficManagerUserMetricsKeyResult] =
      val argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.GetTrafficManagerUserMetricsKeyPlainArgs.builder
      com.pulumi.azurenative.trafficmanager.TrafficmanagerFunctions.getTrafficManagerUserMetricsKeyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
