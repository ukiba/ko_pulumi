package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object cdn:
  /**
   * Friendly domain name mapping to the endpoint hostname that the customer provides for branding purposes, e.g. www.contoso.com.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AFDCustomDomain(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.AFDCustomDomainArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.AFDCustomDomainArgs.builder
    com.pulumi.azurenative.cdn.AFDCustomDomain(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Azure Front Door endpoint is the entity within a Azure Front Door profile containing configuration information such as origin, protocol, content caching and delivery behavior. The AzureFrontDoor endpoint uses the URL format &lt;endpointname&gt;.azureedge.net.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AFDEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.AFDEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cdn.AFDEndpointArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cdn.AFDEndpoint(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Azure Front Door origin is the source of the content being delivered via Azure Front Door. When the edge nodes represented by an endpoint do not have the requested content cached, they attempt to fetch it from one or more of the configured origins.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AFDOrigin(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.AFDOriginArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.AFDOriginArgs.builder
    com.pulumi.azurenative.cdn.AFDOrigin(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * AFDOrigin group comprising of origins is used for load balancing to origins when the content cannot be served from Azure Front Door.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AFDOriginGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.AFDOriginGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.AFDOriginGroupArgs.builder
    com.pulumi.azurenative.cdn.AFDOriginGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * AFDTargetGroup comprises a list of Endpoints that is used for tunnelling protocols to allow certain traffic.
   * 
   * Uses Azure REST API version 2024-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-06-01-preview.
   */
  inline def AFDTargetGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.AFDTargetGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.AFDTargetGroupArgs.builder
    com.pulumi.azurenative.cdn.AFDTargetGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object CdnFunctions:
    /**
     * Gets an existing AzureFrontDoor domain with the specified domain name under the specified subscription, resource group and profile.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAFDCustomDomain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetAFDCustomDomainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetAFDCustomDomainResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetAFDCustomDomainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getAFDCustomDomain(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing AzureFrontDoor domain with the specified domain name under the specified subscription, resource group and profile.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAFDCustomDomainPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetAFDCustomDomainPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetAFDCustomDomainResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetAFDCustomDomainPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getAFDCustomDomainPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing AzureFrontDoor endpoint with the specified endpoint name under the specified subscription, resource group and profile.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAFDEndpoint(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetAFDEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetAFDEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetAFDEndpointArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getAFDEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing AzureFrontDoor endpoint with the specified endpoint name under the specified subscription, resource group and profile.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAFDEndpointPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetAFDEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetAFDEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetAFDEndpointPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getAFDEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing origin within an origin group.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAFDOrigin(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetAFDOriginArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetAFDOriginResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetAFDOriginArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getAFDOrigin(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing origin within an origin group.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAFDOriginPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetAFDOriginPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetAFDOriginResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetAFDOriginPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getAFDOriginPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing origin group within a profile.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAFDOriginGroup(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetAFDOriginGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetAFDOriginGroupResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetAFDOriginGroupArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getAFDOriginGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing origin group within a profile.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAFDOriginGroupPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetAFDOriginGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetAFDOriginGroupResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetAFDOriginGroupPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getAFDOriginGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing target group within a profile.
     * 
     * Uses Azure REST API version 2024-06-01-preview.
     */
    inline def getAFDTargetGroup(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetAFDTargetGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetAFDTargetGroupResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetAFDTargetGroupArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getAFDTargetGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing target group within a profile.
     * 
     * Uses Azure REST API version 2024-06-01-preview.
     */
    inline def getAFDTargetGroupPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetAFDTargetGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetAFDTargetGroupResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetAFDTargetGroupPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getAFDTargetGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing custom domain within an endpoint.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomDomain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetCustomDomainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetCustomDomainResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetCustomDomainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getCustomDomain(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing custom domain within an endpoint.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomDomainPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetCustomDomainPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetCustomDomainResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetCustomDomainPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getCustomDomainPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EdgeAction
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2024-07-22-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEdgeAction(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetEdgeActionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetEdgeActionResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetEdgeActionArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getEdgeAction(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EdgeAction
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2024-07-22-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEdgeActionPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetEdgeActionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetEdgeActionResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetEdgeActionPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getEdgeActionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EdgeActionExecutionFilter
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2024-07-22-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEdgeActionExecutionFilter(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetEdgeActionExecutionFilterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetEdgeActionExecutionFilterResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetEdgeActionExecutionFilterArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getEdgeActionExecutionFilter(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EdgeActionExecutionFilter
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2024-07-22-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEdgeActionExecutionFilterPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetEdgeActionExecutionFilterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetEdgeActionExecutionFilterResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetEdgeActionExecutionFilterPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getEdgeActionExecutionFilterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EdgeActionVersion
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2024-07-22-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEdgeActionVersion(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetEdgeActionVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetEdgeActionVersionResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetEdgeActionVersionArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getEdgeActionVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EdgeActionVersion
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2024-07-22-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEdgeActionVersionPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetEdgeActionVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetEdgeActionVersionResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetEdgeActionVersionPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getEdgeActionVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the version code for the edge action version.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2024-07-22-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEdgeActionVersionCode(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetEdgeActionVersionCodeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetEdgeActionVersionCodeResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetEdgeActionVersionCodeArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getEdgeActionVersionCode(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the version code for the edge action version.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     * 
     * Other available API versions: 2024-07-22-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEdgeActionVersionCodePlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetEdgeActionVersionCodePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetEdgeActionVersionCodeResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetEdgeActionVersionCodePlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getEdgeActionVersionCodePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing CDN endpoint with the specified endpoint name under the specified subscription, resource group and profile.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEndpoint(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetEndpointArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing CDN endpoint with the specified endpoint name under the specified subscription, resource group and profile.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEndpointPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetEndpointPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing KeyGroup within a profile.
     * 
     * Uses Azure REST API version 2024-06-01-preview.
     * 
     * Other available API versions: 2023-07-01-preview, 2024-05-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKeyGroup(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetKeyGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetKeyGroupResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetKeyGroupArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getKeyGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing KeyGroup within a profile.
     * 
     * Uses Azure REST API version 2024-06-01-preview.
     * 
     * Other available API versions: 2023-07-01-preview, 2024-05-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKeyGroupPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetKeyGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetKeyGroupResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetKeyGroupPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getKeyGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a knowledge source with the specified name within a web agent.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     */
    inline def getKnowledgeSource(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetKnowledgeSourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetKnowledgeSourceResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetKnowledgeSourceArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getKnowledgeSource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a knowledge source with the specified name within a web agent.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     */
    inline def getKnowledgeSourcePlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetKnowledgeSourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetKnowledgeSourceResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetKnowledgeSourcePlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getKnowledgeSourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing origin within an endpoint.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrigin(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetOriginArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetOriginResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetOriginArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getOrigin(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing origin within an endpoint.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOriginPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetOriginPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetOriginResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetOriginPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getOriginPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing origin group within an endpoint.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOriginGroup(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetOriginGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetOriginGroupResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetOriginGroupArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getOriginGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing origin group within an endpoint.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOriginGroupPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetOriginGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetOriginGroupResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetOriginGroupPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getOriginGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve protection policy with specified name within a resource group.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicy(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetPolicyArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve protection policy with specified name within a resource group.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetPolicyPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an Azure Front Door Standard or Azure Front Door Premium or CDN profile with the specified profile name under the specified subscription and resource group.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProfile(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetProfileResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetProfileArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an Azure Front Door Standard or Azure Front Door Premium or CDN profile with the specified profile name under the specified subscription and resource group.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProfilePlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetProfileResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetProfilePlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an agent link (web agent association) within a CDN profile.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     */
    inline def getProfileAgent(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetProfileAgentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetProfileAgentResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetProfileAgentArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getProfileAgent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an agent link (web agent association) within a CDN profile.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     */
    inline def getProfileAgentPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetProfileAgentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetProfileAgentResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetProfileAgentPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getProfileAgentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the supported optimization types for the current profile. A user can create an endpoint with an optimization type from the listed values.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProfileSupportedOptimizationTypes(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetProfileSupportedOptimizationTypesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetProfileSupportedOptimizationTypesResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetProfileSupportedOptimizationTypesArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getProfileSupportedOptimizationTypes(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the supported optimization types for the current profile. A user can create an endpoint with an optimization type from the listed values.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProfileSupportedOptimizationTypesPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetProfileSupportedOptimizationTypesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetProfileSupportedOptimizationTypesResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetProfileSupportedOptimizationTypesPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getProfileSupportedOptimizationTypesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing route with the specified route name under the specified subscription, resource group, profile, and AzureFrontDoor endpoint.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRoute(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetRouteArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetRouteResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetRouteArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getRoute(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing route with the specified route name under the specified subscription, resource group, profile, and AzureFrontDoor endpoint.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRoutePlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetRoutePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetRouteResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetRoutePlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getRoutePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing delivery rule within a rule set.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRule(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetRuleResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetRuleArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing delivery rule within a rule set.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRulePlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetRuleResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetRulePlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing AzureFrontDoor rule set with the specified rule set name under the specified subscription, resource group and profile.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRuleSet(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetRuleSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetRuleSetResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetRuleSetArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getRuleSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing AzureFrontDoor rule set with the specified rule set name under the specified subscription, resource group and profile.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRuleSetPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetRuleSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetRuleSetResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetRuleSetPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getRuleSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing Secret within a profile.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecret(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetSecretArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetSecretResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetSecretArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getSecret(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing Secret within a profile.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecretPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetSecretPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetSecretResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetSecretPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getSecretPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing security policy within a profile.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecurityPolicy(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetSecurityPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetSecurityPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetSecurityPolicyArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getSecurityPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing security policy within a profile.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecurityPolicyPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetSecurityPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetSecurityPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetSecurityPolicyPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getSecurityPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an existing tunnel policy within a profile.
     * 
     * Uses Azure REST API version 2024-06-01-preview.
     */
    inline def getTunnelPolicy(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetTunnelPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetTunnelPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetTunnelPolicyArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getTunnelPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an existing tunnel policy within a profile.
     * 
     * Uses Azure REST API version 2024-06-01-preview.
     */
    inline def getTunnelPolicyPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetTunnelPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetTunnelPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetTunnelPolicyPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getTunnelPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a web agent with the specified name within a resource group.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     */
    inline def getWebAgent(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetWebAgentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cdn.outputs.GetWebAgentResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetWebAgentArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getWebAgent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a web agent with the specified name within a resource group.
     * 
     * Uses Azure REST API version 2025-09-01-preview.
     */
    inline def getWebAgentPlain(args: Endofunction[com.pulumi.azurenative.cdn.inputs.GetWebAgentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cdn.outputs.GetWebAgentResult] =
      val argsBuilder = com.pulumi.azurenative.cdn.inputs.GetWebAgentPlainArgs.builder
      com.pulumi.azurenative.cdn.CdnFunctions.getWebAgentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Friendly domain name mapping to the endpoint hostname that the customer provides for branding purposes, e.g. www.contoso.com.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CustomDomain(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.CustomDomainArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.CustomDomainArgs.builder
    com.pulumi.azurenative.cdn.CustomDomain(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete tracked resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2025-09-01-preview.
   * 
   * Other available API versions: 2024-07-22-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EdgeAction(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.EdgeActionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cdn.EdgeActionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cdn.EdgeAction(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete tracked resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2025-09-01-preview.
   * 
   * Other available API versions: 2024-07-22-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EdgeActionExecutionFilter(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.EdgeActionExecutionFilterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cdn.EdgeActionExecutionFilterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cdn.EdgeActionExecutionFilter(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete tracked resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2025-09-01-preview.
   * 
   * Other available API versions: 2024-07-22-preview, 2025-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EdgeActionVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.EdgeActionVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cdn.EdgeActionVersionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cdn.EdgeActionVersion(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * CDN endpoint is the entity within a CDN profile containing configuration information such as origin, protocol, content caching and delivery behavior. The CDN endpoint uses the URL format &lt;endpointname&gt;.azureedge.net.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Endpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.EndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cdn.EndpointArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cdn.Endpoint(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Contains a list of references of UrlSigningKey type secret objects.
   * 
   * Uses Azure REST API version 2024-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-07-01-preview.
   * 
   * Other available API versions: 2023-07-01-preview, 2024-05-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def KeyGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.KeyGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.KeyGroupArgs.builder
    com.pulumi.azurenative.cdn.KeyGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines a knowledge source resource for a web agent.
   * 
   * Uses Azure REST API version 2025-09-01-preview.
   */
  inline def KnowledgeSource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.KnowledgeSourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.KnowledgeSourceArgs.builder
    com.pulumi.azurenative.cdn.KnowledgeSource(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * CDN origin is the source of the content being delivered via CDN. When the edge nodes represented by an endpoint do not have the requested content cached, they attempt to fetch it from one or more of the configured origins.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Origin(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.OriginArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.OriginArgs.builder
    com.pulumi.azurenative.cdn.Origin(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Origin group comprising of origins is used for load balancing to origins when the content cannot be served from CDN.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def OriginGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.OriginGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.OriginGroupArgs.builder
    com.pulumi.azurenative.cdn.OriginGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines web application firewall policy for Azure CDN.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Policy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.PolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cdn.PolicyArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cdn.Policy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A profile is a logical grouping of endpoints that share the same settings.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Profile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.ProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cdn.ProfileArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cdn.Profile(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An agent link (web agent association) within a CDN profile.
   * 
   * Uses Azure REST API version 2025-09-01-preview.
   */
  inline def ProfileAgent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.ProfileAgentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.ProfileAgentArgs.builder
    com.pulumi.azurenative.cdn.ProfileAgent(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Friendly Routes name mapping to the any Routes or secret related information.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Route(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.RouteArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.RouteArgs.builder
    com.pulumi.azurenative.cdn.Route(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Friendly Rules name mapping to the any Rules or secret related information.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Rule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.RuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.RuleArgs.builder
    com.pulumi.azurenative.cdn.Rule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Friendly RuleSet name mapping to the any RuleSet or secret related information.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RuleSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.RuleSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.RuleSetArgs.builder
    com.pulumi.azurenative.cdn.RuleSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Friendly Secret name mapping to the any Secret or secret related information.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Secret(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.SecretArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.SecretArgs.builder
    com.pulumi.azurenative.cdn.Secret(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * SecurityPolicy association for AzureFrontDoor profile
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-07-01-preview, 2024-02-01, 2024-05-01-preview, 2024-06-01-preview, 2024-09-01, 2025-01-01-preview, 2025-04-15, 2025-07-01-preview, 2025-09-01-preview, 2025-12-01, 2026-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cdn [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SecurityPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.SecurityPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.SecurityPolicyArgs.builder
    com.pulumi.azurenative.cdn.SecurityPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tunnel Policy maps domains to target endpoints to process traffic over the tunnelling protocol.
   * 
   * Uses Azure REST API version 2024-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-06-01-preview.
   */
  inline def TunnelPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.TunnelPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cdn.TunnelPolicyArgs.builder
    com.pulumi.azurenative.cdn.TunnelPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines a web agent resource for Azure CDN.
   * 
   * Uses Azure REST API version 2025-09-01-preview.
   */
  inline def WebAgent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cdn.WebAgentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cdn.WebAgentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cdn.WebAgent(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
