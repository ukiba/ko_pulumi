package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object signalrservice:
  /**
   * A class represent a resource.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SignalR(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.signalrservice.SignalRArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.signalrservice.SignalRArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.signalrservice.SignalR(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A custom certificate.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SignalRCustomCertificate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.signalrservice.SignalRCustomCertificateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.signalrservice.SignalRCustomCertificateArgs.builder
    com.pulumi.azurenative.signalrservice.SignalRCustomCertificate(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A custom domain
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SignalRCustomDomain(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.signalrservice.SignalRCustomDomainArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.signalrservice.SignalRCustomDomainArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.signalrservice.SignalRCustomDomain(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A private endpoint connection to an azure resource
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SignalRPrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.signalrservice.SignalRPrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.signalrservice.SignalRPrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.signalrservice.SignalRPrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A class represent a replica resource.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01-preview.
   * 
   * Other available API versions: 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SignalRReplica(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.signalrservice.SignalRReplicaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.signalrservice.SignalRReplicaArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.signalrservice.SignalRReplica(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a Shared Private Link Resource
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2023-02-01.
   * 
   * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SignalRSharedPrivateLinkResource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.signalrservice.SignalRSharedPrivateLinkResourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.signalrservice.SignalRSharedPrivateLinkResourceArgs.builder
    com.pulumi.azurenative.signalrservice.SignalRSharedPrivateLinkResource(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object SignalrserviceFunctions:
    /**
     * Get the resource and its properties.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSignalR(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.GetSignalRArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.signalrservice.outputs.GetSignalRResult] =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.GetSignalRArgs.builder
      com.pulumi.azurenative.signalrservice.SignalrserviceFunctions.getSignalR(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the resource and its properties.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSignalRPlain(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.GetSignalRPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.signalrservice.outputs.GetSignalRResult] =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.GetSignalRPlainArgs.builder
      com.pulumi.azurenative.signalrservice.SignalrserviceFunctions.getSignalRPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a custom certificate.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSignalRCustomCertificate(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.GetSignalRCustomCertificateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.signalrservice.outputs.GetSignalRCustomCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.GetSignalRCustomCertificateArgs.builder
      com.pulumi.azurenative.signalrservice.SignalrserviceFunctions.getSignalRCustomCertificate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a custom certificate.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSignalRCustomCertificatePlain(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.GetSignalRCustomCertificatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.signalrservice.outputs.GetSignalRCustomCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.GetSignalRCustomCertificatePlainArgs.builder
      com.pulumi.azurenative.signalrservice.SignalrserviceFunctions.getSignalRCustomCertificatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a custom domain.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSignalRCustomDomain(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.GetSignalRCustomDomainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.signalrservice.outputs.GetSignalRCustomDomainResult] =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.GetSignalRCustomDomainArgs.builder
      com.pulumi.azurenative.signalrservice.SignalrserviceFunctions.getSignalRCustomDomain(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a custom domain.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSignalRCustomDomainPlain(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.GetSignalRCustomDomainPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.signalrservice.outputs.GetSignalRCustomDomainResult] =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.GetSignalRCustomDomainPlainArgs.builder
      com.pulumi.azurenative.signalrservice.SignalrserviceFunctions.getSignalRCustomDomainPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the specified private endpoint connection
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSignalRPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.GetSignalRPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.signalrservice.outputs.GetSignalRPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.GetSignalRPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.signalrservice.SignalrserviceFunctions.getSignalRPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the specified private endpoint connection
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSignalRPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.GetSignalRPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.signalrservice.outputs.GetSignalRPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.GetSignalRPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.signalrservice.SignalrserviceFunctions.getSignalRPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the replica and its properties.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSignalRReplica(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.GetSignalRReplicaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.signalrservice.outputs.GetSignalRReplicaResult] =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.GetSignalRReplicaArgs.builder
      com.pulumi.azurenative.signalrservice.SignalrserviceFunctions.getSignalRReplica(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the replica and its properties.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSignalRReplicaPlain(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.GetSignalRReplicaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.signalrservice.outputs.GetSignalRReplicaResult] =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.GetSignalRReplicaPlainArgs.builder
      com.pulumi.azurenative.signalrservice.SignalrserviceFunctions.getSignalRReplicaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the specified shared private link resource
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSignalRSharedPrivateLinkResource(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.GetSignalRSharedPrivateLinkResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.signalrservice.outputs.GetSignalRSharedPrivateLinkResourceResult] =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.GetSignalRSharedPrivateLinkResourceArgs.builder
      com.pulumi.azurenative.signalrservice.SignalrserviceFunctions.getSignalRSharedPrivateLinkResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the specified shared private link resource
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSignalRSharedPrivateLinkResourcePlain(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.GetSignalRSharedPrivateLinkResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.signalrservice.outputs.GetSignalRSharedPrivateLinkResourceResult] =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.GetSignalRSharedPrivateLinkResourcePlainArgs.builder
      com.pulumi.azurenative.signalrservice.SignalrserviceFunctions.getSignalRSharedPrivateLinkResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the access keys of the resource.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSignalRKeys(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.ListSignalRKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.signalrservice.outputs.ListSignalRKeysResult] =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.ListSignalRKeysArgs.builder
      com.pulumi.azurenative.signalrservice.SignalrserviceFunctions.listSignalRKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the access keys of the resource.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2023-02-01, 2023-03-01-preview, 2023-06-01-preview, 2023-08-01-preview, 2024-01-01-preview, 2024-04-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native signalrservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSignalRKeysPlain(args: Endofunction[com.pulumi.azurenative.signalrservice.inputs.ListSignalRKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.signalrservice.outputs.ListSignalRKeysResult] =
      val argsBuilder = com.pulumi.azurenative.signalrservice.inputs.ListSignalRKeysPlainArgs.builder
      com.pulumi.azurenative.signalrservice.SignalrserviceFunctions.listSignalRKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
