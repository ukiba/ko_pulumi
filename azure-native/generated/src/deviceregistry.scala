package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object deviceregistry:
  /**
   * Asset definition.
   * 
   * Uses Azure REST API version 2024-11-01. In version 2.x of the Azure Native provider, it used API version 2023-11-01-preview.
   * 
   * Other available API versions: 2023-11-01-preview, 2024-09-01-preview, 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Asset(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceregistry.AssetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceregistry.AssetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceregistry.Asset(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Asset Endpoint Profile definition.
   * 
   * Uses Azure REST API version 2024-11-01. In version 2.x of the Azure Native provider, it used API version 2023-11-01-preview.
   * 
   * Other available API versions: 2023-11-01-preview, 2024-09-01-preview, 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AssetEndpointProfile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceregistry.AssetEndpointProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceregistry.AssetEndpointProfileArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceregistry.AssetEndpointProfile(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Credential Resource
   * 
   * Uses Azure REST API version 2025-11-01-preview.
   * 
   * Other available API versions: 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Credential(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceregistry.CredentialArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceregistry.CredentialArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceregistry.Credential(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DeviceregistryFunctions:
    /**
     * Get a Asset
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2023-11-01-preview, 2024-09-01-preview, 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAsset(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetAssetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceregistry.outputs.GetAssetResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetAssetArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getAsset(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Asset
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2023-11-01-preview, 2024-09-01-preview, 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssetPlain(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetAssetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceregistry.outputs.GetAssetResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetAssetPlainArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getAssetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a AssetEndpointProfile
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2023-11-01-preview, 2024-09-01-preview, 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssetEndpointProfile(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetAssetEndpointProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceregistry.outputs.GetAssetEndpointProfileResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetAssetEndpointProfileArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getAssetEndpointProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AssetEndpointProfile
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2023-11-01-preview, 2024-09-01-preview, 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssetEndpointProfilePlain(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetAssetEndpointProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceregistry.outputs.GetAssetEndpointProfileResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetAssetEndpointProfilePlainArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getAssetEndpointProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Credential
     * 
     * Uses Azure REST API version 2025-11-01-preview.
     * 
     * Other available API versions: 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCredential(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetCredentialArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceregistry.outputs.GetCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetCredentialArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getCredential(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Credential
     * 
     * Uses Azure REST API version 2025-11-01-preview.
     * 
     * Other available API versions: 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCredentialPlain(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetCredentialPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceregistry.outputs.GetCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetCredentialPlainArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getCredentialPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DiscoveredAsset
     * 
     * Uses Azure REST API version 2024-09-01-preview.
     */
    inline def getDiscoveredAsset(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetDiscoveredAssetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceregistry.outputs.GetDiscoveredAssetResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetDiscoveredAssetArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getDiscoveredAsset(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DiscoveredAsset
     * 
     * Uses Azure REST API version 2024-09-01-preview.
     */
    inline def getDiscoveredAssetPlain(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetDiscoveredAssetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceregistry.outputs.GetDiscoveredAssetResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetDiscoveredAssetPlainArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getDiscoveredAssetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DiscoveredAssetEndpointProfile
     * 
     * Uses Azure REST API version 2024-09-01-preview.
     */
    inline def getDiscoveredAssetEndpointProfile(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetDiscoveredAssetEndpointProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceregistry.outputs.GetDiscoveredAssetEndpointProfileResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetDiscoveredAssetEndpointProfileArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getDiscoveredAssetEndpointProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DiscoveredAssetEndpointProfile
     * 
     * Uses Azure REST API version 2024-09-01-preview.
     */
    inline def getDiscoveredAssetEndpointProfilePlain(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetDiscoveredAssetEndpointProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceregistry.outputs.GetDiscoveredAssetEndpointProfileResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetDiscoveredAssetEndpointProfilePlainArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getDiscoveredAssetEndpointProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Namespace
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespace(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceregistry.outputs.GetNamespaceResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getNamespace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Namespace
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespacePlain(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetNamespacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceregistry.outputs.GetNamespaceResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetNamespacePlainArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getNamespacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a NamespaceAsset
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceAsset(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceAssetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceregistry.outputs.GetNamespaceAssetResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceAssetArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getNamespaceAsset(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a NamespaceAsset
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceAssetPlain(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceAssetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceregistry.outputs.GetNamespaceAssetResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceAssetPlainArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getNamespaceAssetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a NamespaceDevice
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceDevice(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceDeviceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceregistry.outputs.GetNamespaceDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceDeviceArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getNamespaceDevice(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a NamespaceDevice
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceDevicePlain(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceDevicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceregistry.outputs.GetNamespaceDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceDevicePlainArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getNamespaceDevicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a NamespaceDiscoveredAsset
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceDiscoveredAsset(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceDiscoveredAssetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceregistry.outputs.GetNamespaceDiscoveredAssetResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceDiscoveredAssetArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getNamespaceDiscoveredAsset(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a NamespaceDiscoveredAsset
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceDiscoveredAssetPlain(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceDiscoveredAssetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceregistry.outputs.GetNamespaceDiscoveredAssetResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceDiscoveredAssetPlainArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getNamespaceDiscoveredAssetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a NamespaceDiscoveredDevice
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceDiscoveredDevice(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceDiscoveredDeviceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceregistry.outputs.GetNamespaceDiscoveredDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceDiscoveredDeviceArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getNamespaceDiscoveredDevice(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a NamespaceDiscoveredDevice
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceDiscoveredDevicePlain(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceDiscoveredDevicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceregistry.outputs.GetNamespaceDiscoveredDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetNamespaceDiscoveredDevicePlainArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getNamespaceDiscoveredDevicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Policy
     * 
     * Uses Azure REST API version 2025-11-01-preview.
     * 
     * Other available API versions: 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicy(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceregistry.outputs.GetPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetPolicyArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Policy
     * 
     * Uses Azure REST API version 2025-11-01-preview.
     * 
     * Other available API versions: 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyPlain(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceregistry.outputs.GetPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetPolicyPlainArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Schema
     * 
     * Uses Azure REST API version 2024-09-01-preview.
     * 
     * Other available API versions: 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchema(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetSchemaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceregistry.outputs.GetSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetSchemaArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getSchema(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Schema
     * 
     * Uses Azure REST API version 2024-09-01-preview.
     * 
     * Other available API versions: 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchemaPlain(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetSchemaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceregistry.outputs.GetSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetSchemaPlainArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getSchemaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SchemaRegistry
     * 
     * Uses Azure REST API version 2024-09-01-preview.
     * 
     * Other available API versions: 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchemaRegistry(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetSchemaRegistryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceregistry.outputs.GetSchemaRegistryResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetSchemaRegistryArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getSchemaRegistry(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SchemaRegistry
     * 
     * Uses Azure REST API version 2024-09-01-preview.
     * 
     * Other available API versions: 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchemaRegistryPlain(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetSchemaRegistryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceregistry.outputs.GetSchemaRegistryResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetSchemaRegistryPlainArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getSchemaRegistryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SchemaVersion
     * 
     * Uses Azure REST API version 2024-09-01-preview.
     * 
     * Other available API versions: 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchemaVersion(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetSchemaVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceregistry.outputs.GetSchemaVersionResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetSchemaVersionArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getSchemaVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SchemaVersion
     * 
     * Uses Azure REST API version 2024-09-01-preview.
     * 
     * Other available API versions: 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchemaVersionPlain(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.GetSchemaVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceregistry.outputs.GetSchemaVersionResult] =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.GetSchemaVersionPlainArgs.builder
      com.pulumi.azurenative.deviceregistry.DeviceregistryFunctions.getSchemaVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Discovered Asset definition.
   * 
   * Uses Azure REST API version 2024-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-09-01-preview.
   */
  inline def DiscoveredAsset(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceregistry.DiscoveredAssetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceregistry.DiscoveredAssetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceregistry.DiscoveredAsset(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Discovered Asset Endpoint Profile definition.
   * 
   * Uses Azure REST API version 2024-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-09-01-preview.
   */
  inline def DiscoveredAssetEndpointProfile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceregistry.DiscoveredAssetEndpointProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceregistry.DiscoveredAssetEndpointProfileArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceregistry.DiscoveredAssetEndpointProfile(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Namespace definition.
   * 
   * Uses Azure REST API version 2025-07-01-preview.
   * 
   * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Namespace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceregistry.NamespaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceregistry.NamespaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceregistry.Namespace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Asset definition.
   * 
   * Uses Azure REST API version 2025-07-01-preview.
   * 
   * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NamespaceAsset(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceregistry.NamespaceAssetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceregistry.NamespaceAssetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceregistry.NamespaceAsset(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Device definition.
   * 
   * Uses Azure REST API version 2025-07-01-preview.
   * 
   * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NamespaceDevice(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceregistry.NamespaceDeviceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceregistry.NamespaceDeviceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceregistry.NamespaceDevice(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Discovered asset definition.
   * 
   * Uses Azure REST API version 2025-07-01-preview.
   * 
   * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NamespaceDiscoveredAsset(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredAssetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredAssetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredAsset(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Discovered device definition.
   * 
   * Uses Azure REST API version 2025-07-01-preview.
   * 
   * Other available API versions: 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NamespaceDiscoveredDevice(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredDeviceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredDeviceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredDevice(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Credential Policy
   * 
   * Uses Azure REST API version 2025-11-01-preview.
   * 
   * Other available API versions: 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Policy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceregistry.PolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceregistry.PolicyArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceregistry.Policy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Schema definition.
   * 
   * Uses Azure REST API version 2024-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-09-01-preview.
   * 
   * Other available API versions: 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Schema(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceregistry.SchemaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceregistry.SchemaArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceregistry.Schema(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Schema registry definition.
   * 
   * Uses Azure REST API version 2024-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-09-01-preview.
   * 
   * Other available API versions: 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SchemaRegistry(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceregistry.SchemaRegistryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceregistry.SchemaRegistryArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceregistry.SchemaRegistry(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Schema version&#39;s definition.
   * 
   * Uses Azure REST API version 2024-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-09-01-preview.
   * 
   * Other available API versions: 2025-07-01-preview, 2025-10-01, 2025-11-01-preview, 2026-03-01-preview, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceregistry [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SchemaVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceregistry.SchemaVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.deviceregistry.SchemaVersionArgs.builder
    com.pulumi.azurenative.deviceregistry.SchemaVersion(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
