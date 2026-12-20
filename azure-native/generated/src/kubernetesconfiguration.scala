package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object kubernetesconfiguration:
  /**
   * The Extension object.
   * 
   * Uses Azure REST API version 2023-05-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2022-04-02-preview, 2022-07-01, 2022-11-01, 2024-11-01, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Extension(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.ExtensionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.ExtensionArgs.builder
    com.pulumi.azurenative.kubernetesconfiguration.Extension(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Flux Configuration object returned in Get &amp; Put response.
   * 
   * Uses Azure REST API version 2023-05-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2022-07-01, 2022-11-01, 2024-04-01-preview, 2024-11-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FluxConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.FluxConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.FluxConfigurationArgs.builder
    com.pulumi.azurenative.kubernetesconfiguration.FluxConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object KubernetesconfigurationFunctions:
    /**
     * Gets Kubernetes Cluster Extension.
     * 
     * Uses Azure REST API version 2023-05-01.
     * 
     * Other available API versions: 2022-04-02-preview, 2022-07-01, 2022-11-01, 2024-11-01, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExtension(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.GetExtensionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kubernetesconfiguration.outputs.GetExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.GetExtensionArgs.builder
      com.pulumi.azurenative.kubernetesconfiguration.KubernetesconfigurationFunctions.getExtension(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets Kubernetes Cluster Extension.
     * 
     * Uses Azure REST API version 2023-05-01.
     * 
     * Other available API versions: 2022-04-02-preview, 2022-07-01, 2022-11-01, 2024-11-01, 2025-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExtensionPlain(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.GetExtensionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kubernetesconfiguration.outputs.GetExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.GetExtensionPlainArgs.builder
      com.pulumi.azurenative.kubernetesconfiguration.KubernetesconfigurationFunctions.getExtensionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets details of the Flux Configuration.
     * 
     * Uses Azure REST API version 2023-05-01.
     * 
     * Other available API versions: 2022-07-01, 2022-11-01, 2024-04-01-preview, 2024-11-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFluxConfiguration(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.GetFluxConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kubernetesconfiguration.outputs.GetFluxConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.GetFluxConfigurationArgs.builder
      com.pulumi.azurenative.kubernetesconfiguration.KubernetesconfigurationFunctions.getFluxConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details of the Flux Configuration.
     * 
     * Uses Azure REST API version 2023-05-01.
     * 
     * Other available API versions: 2022-07-01, 2022-11-01, 2024-04-01-preview, 2024-11-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFluxConfigurationPlain(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.GetFluxConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kubernetesconfiguration.outputs.GetFluxConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.GetFluxConfigurationPlainArgs.builder
      com.pulumi.azurenative.kubernetesconfiguration.KubernetesconfigurationFunctions.getFluxConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2022-04-02-preview.
     * 
     * Other available API versions: 2024-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kubernetesconfiguration.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.kubernetesconfiguration.KubernetesconfigurationFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2022-04-02-preview.
     * 
     * Other available API versions: 2024-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kubernetesconfiguration.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.kubernetesconfiguration.KubernetesconfigurationFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a Azure Arc PrivateLinkScope.
     * 
     * Uses Azure REST API version 2022-04-02-preview.
     * 
     * Other available API versions: 2024-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateLinkScope(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.GetPrivateLinkScopeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kubernetesconfiguration.outputs.GetPrivateLinkScopeResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.GetPrivateLinkScopeArgs.builder
      com.pulumi.azurenative.kubernetesconfiguration.KubernetesconfigurationFunctions.getPrivateLinkScope(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a Azure Arc PrivateLinkScope.
     * 
     * Uses Azure REST API version 2022-04-02-preview.
     * 
     * Other available API versions: 2024-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateLinkScopePlain(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.GetPrivateLinkScopePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kubernetesconfiguration.outputs.GetPrivateLinkScopeResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.GetPrivateLinkScopePlainArgs.builder
      com.pulumi.azurenative.kubernetesconfiguration.KubernetesconfigurationFunctions.getPrivateLinkScopePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets details of the Source Control Configuration.
     * 
     * Uses Azure REST API version 2023-05-01.
     * 
     * Other available API versions: 2022-07-01, 2022-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSourceControlConfiguration(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.GetSourceControlConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kubernetesconfiguration.outputs.GetSourceControlConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.GetSourceControlConfigurationArgs.builder
      com.pulumi.azurenative.kubernetesconfiguration.KubernetesconfigurationFunctions.getSourceControlConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details of the Source Control Configuration.
     * 
     * Uses Azure REST API version 2023-05-01.
     * 
     * Other available API versions: 2022-07-01, 2022-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSourceControlConfigurationPlain(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.GetSourceControlConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kubernetesconfiguration.outputs.GetSourceControlConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.GetSourceControlConfigurationPlainArgs.builder
      com.pulumi.azurenative.kubernetesconfiguration.KubernetesconfigurationFunctions.getSourceControlConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2022-04-02-preview. In version 2.x of the Azure Native provider, it used API version 2022-04-02-preview.
   * 
   * Other available API versions: 2024-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.kubernetesconfiguration.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Azure Arc PrivateLinkScope definition.
   * 
   * Uses Azure REST API version 2022-04-02-preview. In version 2.x of the Azure Native provider, it used API version 2022-04-02-preview.
   * 
   * Other available API versions: 2024-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateLinkScope(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.PrivateLinkScopeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.PrivateLinkScopeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.kubernetesconfiguration.PrivateLinkScope(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The SourceControl Configuration object returned in Get &amp; Put response.
   * 
   * Uses Azure REST API version 2023-05-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2022-07-01, 2022-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetesconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SourceControlConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.SourceControlConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.SourceControlConfigurationArgs.builder
    com.pulumi.azurenative.kubernetesconfiguration.SourceControlConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
