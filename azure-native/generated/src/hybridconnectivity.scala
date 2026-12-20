package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object hybridconnectivity:
  /**
   * The endpoint for the target resource.
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2023-03-15.
   * 
   * Other available API versions: 2023-03-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Endpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridconnectivity.EndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.hybridconnectivity.EndpointArgs.builder
    com.pulumi.azurenative.hybridconnectivity.Endpoint(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object HybridconnectivityFunctions:
    /**
     * Gets the endpoint to the resource.
     * 
     * Uses Azure REST API version 2024-12-01.
     * 
     * Other available API versions: 2023-03-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEndpoint(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.GetEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridconnectivity.outputs.GetEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.GetEndpointArgs.builder
      com.pulumi.azurenative.hybridconnectivity.HybridconnectivityFunctions.getEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the endpoint to the resource.
     * 
     * Uses Azure REST API version 2024-12-01.
     * 
     * Other available API versions: 2023-03-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEndpointPlain(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.GetEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridconnectivity.outputs.GetEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.GetEndpointPlainArgs.builder
      com.pulumi.azurenative.hybridconnectivity.HybridconnectivityFunctions.getEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a PublicCloudConnector
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getPublicCloudConnector(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.GetPublicCloudConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridconnectivity.outputs.GetPublicCloudConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.GetPublicCloudConnectorArgs.builder
      com.pulumi.azurenative.hybridconnectivity.HybridconnectivityFunctions.getPublicCloudConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a PublicCloudConnector
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getPublicCloudConnectorPlain(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.GetPublicCloudConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridconnectivity.outputs.GetPublicCloudConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.GetPublicCloudConnectorPlainArgs.builder
      com.pulumi.azurenative.hybridconnectivity.HybridconnectivityFunctions.getPublicCloudConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details about the service to the resource.
     * 
     * Uses Azure REST API version 2024-12-01.
     * 
     * Other available API versions: 2023-03-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServiceConfiguration(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.GetServiceConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridconnectivity.outputs.GetServiceConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.GetServiceConfigurationArgs.builder
      com.pulumi.azurenative.hybridconnectivity.HybridconnectivityFunctions.getServiceConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details about the service to the resource.
     * 
     * Uses Azure REST API version 2024-12-01.
     * 
     * Other available API versions: 2023-03-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServiceConfigurationPlain(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.GetServiceConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridconnectivity.outputs.GetServiceConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.GetServiceConfigurationPlainArgs.builder
      com.pulumi.azurenative.hybridconnectivity.HybridconnectivityFunctions.getServiceConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SolutionConfiguration
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSolutionConfiguration(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.GetSolutionConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridconnectivity.outputs.GetSolutionConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.GetSolutionConfigurationArgs.builder
      com.pulumi.azurenative.hybridconnectivity.HybridconnectivityFunctions.getSolutionConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SolutionConfiguration
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSolutionConfigurationPlain(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.GetSolutionConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridconnectivity.outputs.GetSolutionConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.GetSolutionConfigurationPlainArgs.builder
      com.pulumi.azurenative.hybridconnectivity.HybridconnectivityFunctions.getSolutionConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the endpoint access credentials to the resource.
     * 
     * Uses Azure REST API version 2024-12-01.
     * 
     * Other available API versions: 2023-03-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listEndpointCredentials(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.ListEndpointCredentialsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridconnectivity.outputs.ListEndpointCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.ListEndpointCredentialsArgs.builder
      com.pulumi.azurenative.hybridconnectivity.HybridconnectivityFunctions.listEndpointCredentials(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the endpoint access credentials to the resource.
     * 
     * Uses Azure REST API version 2024-12-01.
     * 
     * Other available API versions: 2023-03-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listEndpointCredentialsPlain(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.ListEndpointCredentialsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridconnectivity.outputs.ListEndpointCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.ListEndpointCredentialsPlainArgs.builder
      com.pulumi.azurenative.hybridconnectivity.HybridconnectivityFunctions.listEndpointCredentialsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the ingress gateway endpoint credentials
     * 
     * Uses Azure REST API version 2024-12-01.
     * 
     * Other available API versions: 2023-03-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listEndpointIngressGatewayCredentials(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.ListEndpointIngressGatewayCredentialsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridconnectivity.outputs.ListEndpointIngressGatewayCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.ListEndpointIngressGatewayCredentialsArgs.builder
      com.pulumi.azurenative.hybridconnectivity.HybridconnectivityFunctions.listEndpointIngressGatewayCredentials(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the ingress gateway endpoint credentials
     * 
     * Uses Azure REST API version 2024-12-01.
     * 
     * Other available API versions: 2023-03-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listEndpointIngressGatewayCredentialsPlain(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.ListEndpointIngressGatewayCredentialsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridconnectivity.outputs.ListEndpointIngressGatewayCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.ListEndpointIngressGatewayCredentialsPlainArgs.builder
      com.pulumi.azurenative.hybridconnectivity.HybridconnectivityFunctions.listEndpointIngressGatewayCredentialsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Fetches the managed proxy details
     * 
     * Uses Azure REST API version 2024-12-01.
     * 
     * Other available API versions: 2023-03-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listEndpointManagedProxyDetails(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.ListEndpointManagedProxyDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridconnectivity.outputs.ListEndpointManagedProxyDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.ListEndpointManagedProxyDetailsArgs.builder
      com.pulumi.azurenative.hybridconnectivity.HybridconnectivityFunctions.listEndpointManagedProxyDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Fetches the managed proxy details
     * 
     * Uses Azure REST API version 2024-12-01.
     * 
     * Other available API versions: 2023-03-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listEndpointManagedProxyDetailsPlain(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.ListEndpointManagedProxyDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridconnectivity.outputs.ListEndpointManagedProxyDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.ListEndpointManagedProxyDetailsPlainArgs.builder
      com.pulumi.azurenative.hybridconnectivity.HybridconnectivityFunctions.listEndpointManagedProxyDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Public Cloud Connector
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def PublicCloudConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridconnectivity.PublicCloudConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridconnectivity.PublicCloudConnectorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridconnectivity.PublicCloudConnector(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The service configuration details associated with the target resource.
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2023-03-15.
   * 
   * Other available API versions: 2023-03-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridconnectivity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ServiceConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridconnectivity.ServiceConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.hybridconnectivity.ServiceConfigurationArgs.builder
    com.pulumi.azurenative.hybridconnectivity.ServiceConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Solution Configuration
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def SolutionConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridconnectivity.SolutionConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.hybridconnectivity.SolutionConfigurationArgs.builder
    com.pulumi.azurenative.hybridconnectivity.SolutionConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
