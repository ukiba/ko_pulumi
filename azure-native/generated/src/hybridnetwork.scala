package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object hybridnetwork:
  /**
   * Artifact manifest properties.
   * 
   * Uses Azure REST API version 2024-04-15. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ArtifactManifest(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.ArtifactManifestArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridnetwork.ArtifactManifestArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridnetwork.ArtifactManifest(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Artifact store properties.
   * 
   * Uses Azure REST API version 2024-04-15. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ArtifactStore(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.ArtifactStoreArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridnetwork.ArtifactStoreArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridnetwork.ArtifactStore(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Configuration group schema resource.
   * 
   * Uses Azure REST API version 2024-04-15. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigurationGroupSchema(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.ConfigurationGroupSchemaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridnetwork.ConfigurationGroupSchemaArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridnetwork.ConfigurationGroupSchema(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Hybrid configuration group value resource.
   * 
   * Uses Azure REST API version 2024-04-15. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigurationGroupValue(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.ConfigurationGroupValueArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridnetwork.ConfigurationGroupValueArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridnetwork.ConfigurationGroupValue(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Device resource.
   * 
   * Uses Azure REST API version 2022-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   */
  inline def Device(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.DeviceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridnetwork.DeviceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridnetwork.Device(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object HybridnetworkFunctions:
    /**
     * Gets information about a artifact manifest resource.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getArtifactManifest(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetArtifactManifestArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetArtifactManifestResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetArtifactManifestArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getArtifactManifest(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a artifact manifest resource.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getArtifactManifestPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetArtifactManifestPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetArtifactManifestResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetArtifactManifestPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getArtifactManifestPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified artifact store.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getArtifactStore(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetArtifactStoreArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetArtifactStoreResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetArtifactStoreArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getArtifactStore(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified artifact store.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getArtifactStorePlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetArtifactStorePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetArtifactStoreResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetArtifactStorePlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getArtifactStorePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified configuration group schema.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationGroupSchema(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetConfigurationGroupSchemaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetConfigurationGroupSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetConfigurationGroupSchemaArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getConfigurationGroupSchema(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified configuration group schema.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationGroupSchemaPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetConfigurationGroupSchemaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetConfigurationGroupSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetConfigurationGroupSchemaPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getConfigurationGroupSchemaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified hybrid configuration group values.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationGroupValue(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetConfigurationGroupValueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetConfigurationGroupValueResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetConfigurationGroupValueArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getConfigurationGroupValue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified hybrid configuration group values.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationGroupValuePlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetConfigurationGroupValuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetConfigurationGroupValueResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetConfigurationGroupValuePlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getConfigurationGroupValuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified device.
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def getDevice(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetDeviceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetDeviceArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getDevice(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified device.
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def getDevicePlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetDevicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetDevicePlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getDevicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified network function resource.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2022-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkFunction(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkFunctionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetNetworkFunctionResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkFunctionArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getNetworkFunction(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified network function resource.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2022-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkFunctionPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkFunctionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetNetworkFunctionResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkFunctionPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getNetworkFunctionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified networkFunctionDefinition group.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkFunctionDefinitionGroup(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkFunctionDefinitionGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetNetworkFunctionDefinitionGroupResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkFunctionDefinitionGroupArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getNetworkFunctionDefinitionGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified networkFunctionDefinition group.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkFunctionDefinitionGroupPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkFunctionDefinitionGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetNetworkFunctionDefinitionGroupResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkFunctionDefinitionGroupPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getNetworkFunctionDefinitionGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a network function definition version.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkFunctionDefinitionVersion(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkFunctionDefinitionVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetNetworkFunctionDefinitionVersionResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkFunctionDefinitionVersionArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getNetworkFunctionDefinitionVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a network function definition version.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkFunctionDefinitionVersionPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkFunctionDefinitionVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetNetworkFunctionDefinitionVersionResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkFunctionDefinitionVersionPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getNetworkFunctionDefinitionVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified networkServiceDesign group.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkServiceDesignGroup(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkServiceDesignGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetNetworkServiceDesignGroupResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkServiceDesignGroupArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getNetworkServiceDesignGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified networkServiceDesign group.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkServiceDesignGroupPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkServiceDesignGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetNetworkServiceDesignGroupResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkServiceDesignGroupPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getNetworkServiceDesignGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a network service design version.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkServiceDesignVersion(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkServiceDesignVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetNetworkServiceDesignVersionResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkServiceDesignVersionArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getNetworkServiceDesignVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a network service design version.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkServiceDesignVersionPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkServiceDesignVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetNetworkServiceDesignVersionResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetNetworkServiceDesignVersionPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getNetworkServiceDesignVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified publisher.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPublisher(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetPublisherArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetPublisherResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetPublisherArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getPublisher(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified publisher.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPublisherPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetPublisherPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetPublisherResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetPublisherPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getPublisherPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified network site.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSite(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetSiteArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetSiteResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetSiteArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getSite(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified network site.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSitePlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetSitePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetSiteResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetSitePlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getSitePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified site network service.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSiteNetworkService(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetSiteNetworkServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetSiteNetworkServiceResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetSiteNetworkServiceArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getSiteNetworkService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified site network service.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSiteNetworkServicePlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetSiteNetworkServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetSiteNetworkServiceResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetSiteNetworkServicePlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getSiteNetworkServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified vendor.
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def getVendor(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetVendorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetVendorResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetVendorArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getVendor(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified vendor.
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def getVendorPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetVendorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetVendorResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetVendorPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getVendorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the preview information of a vendor sku.
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def getVendorSkuPreview(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetVendorSkuPreviewArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetVendorSkuPreviewResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetVendorSkuPreviewArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getVendorSkuPreview(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the preview information of a vendor sku.
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def getVendorSkuPreviewPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetVendorSkuPreviewPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetVendorSkuPreviewResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetVendorSkuPreviewPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getVendorSkuPreviewPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified sku.
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def getVendorSkus(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetVendorSkusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.GetVendorSkusResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetVendorSkusArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getVendorSkus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified sku.
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def getVendorSkusPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.GetVendorSkusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.GetVendorSkusResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.GetVendorSkusPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.getVendorSkusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List credential for publishing artifacts defined in artifact manifest.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listArtifactManifestCredential(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ListArtifactManifestCredentialArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.ListArtifactManifestCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ListArtifactManifestCredentialArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.listArtifactManifestCredential(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List credential for publishing artifacts defined in artifact manifest.
     * 
     * Uses Azure REST API version 2024-04-15.
     * 
     * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listArtifactManifestCredentialPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ListArtifactManifestCredentialPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.ListArtifactManifestCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ListArtifactManifestCredentialPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.listArtifactManifestCredentialPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List network fabric controllers to artifact stores
     * 
     * Uses Azure REST API version 2024-04-15.
     */
    inline def listArtifactStoreNetworkFabricControllerPrivateEndPoints(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ListArtifactStoreNetworkFabricControllerPrivateEndPointsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.ListArtifactStoreNetworkFabricControllerPrivateEndPointsResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ListArtifactStoreNetworkFabricControllerPrivateEndPointsArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.listArtifactStoreNetworkFabricControllerPrivateEndPoints(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List network fabric controllers to artifact stores
     * 
     * Uses Azure REST API version 2024-04-15.
     */
    inline def listArtifactStoreNetworkFabricControllerPrivateEndPointsPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ListArtifactStoreNetworkFabricControllerPrivateEndPointsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.ListArtifactStoreNetworkFabricControllerPrivateEndPointsResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ListArtifactStoreNetworkFabricControllerPrivateEndPointsPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.listArtifactStoreNetworkFabricControllerPrivateEndPointsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List manual private endpoints on artifact stores
     * 
     * Uses Azure REST API version 2024-04-15.
     */
    inline def listArtifactStorePrivateEndPoints(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ListArtifactStorePrivateEndPointsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.ListArtifactStorePrivateEndPointsResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ListArtifactStorePrivateEndPointsArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.listArtifactStorePrivateEndPoints(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List manual private endpoints on artifact stores
     * 
     * Uses Azure REST API version 2024-04-15.
     */
    inline def listArtifactStorePrivateEndPointsPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ListArtifactStorePrivateEndPointsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.ListArtifactStorePrivateEndPointsResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ListArtifactStorePrivateEndPointsPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.listArtifactStorePrivateEndPointsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List the registration key for the device.
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def listDeviceRegistrationKey(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ListDeviceRegistrationKeyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.ListDeviceRegistrationKeyResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ListDeviceRegistrationKeyArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.listDeviceRegistrationKey(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List the registration key for the device.
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def listDeviceRegistrationKeyPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ListDeviceRegistrationKeyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.ListDeviceRegistrationKeyResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ListDeviceRegistrationKeyPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.listDeviceRegistrationKeyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Generate credentials for publishing SKU images.
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def listVendorSkusCredential(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ListVendorSkusCredentialArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridnetwork.outputs.ListVendorSkusCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ListVendorSkusCredentialArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.listVendorSkusCredential(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Generate credentials for publishing SKU images.
     * 
     * Uses Azure REST API version 2022-01-01-preview.
     */
    inline def listVendorSkusCredentialPlain(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ListVendorSkusCredentialPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridnetwork.outputs.ListVendorSkusCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ListVendorSkusCredentialPlainArgs.builder
      com.pulumi.azurenative.hybridnetwork.HybridnetworkFunctions.listVendorSkusCredentialPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Network function resource response.
   * 
   * Uses Azure REST API version 2024-04-15. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   * 
   * Other available API versions: 2022-01-01-preview, 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkFunction(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.NetworkFunctionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridnetwork.NetworkFunctionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridnetwork.NetworkFunction(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Network function definition group resource.
   * 
   * Uses Azure REST API version 2024-04-15. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkFunctionDefinitionGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.NetworkFunctionDefinitionGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridnetwork.NetworkFunctionDefinitionGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridnetwork.NetworkFunctionDefinitionGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Network function definition version.
   * 
   * Uses Azure REST API version 2024-04-15. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkFunctionDefinitionVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.NetworkFunctionDefinitionVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridnetwork.NetworkFunctionDefinitionVersionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridnetwork.NetworkFunctionDefinitionVersion(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * network service design group resource.
   * 
   * Uses Azure REST API version 2024-04-15. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkServiceDesignGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.NetworkServiceDesignGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridnetwork.NetworkServiceDesignGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridnetwork.NetworkServiceDesignGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * network service design version.
   * 
   * Uses Azure REST API version 2024-04-15. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkServiceDesignVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.NetworkServiceDesignVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridnetwork.NetworkServiceDesignVersionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridnetwork.NetworkServiceDesignVersion(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * publisher resource.
   * 
   * Uses Azure REST API version 2024-04-15. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Publisher(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.PublisherArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridnetwork.PublisherArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridnetwork.Publisher(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Site resource.
   * 
   * Uses Azure REST API version 2024-04-15. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Site(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.SiteArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridnetwork.SiteArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridnetwork.Site(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Site network service resource.
   * 
   * Uses Azure REST API version 2024-04-15. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridnetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SiteNetworkService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.SiteNetworkServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridnetwork.SiteNetworkServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridnetwork.SiteNetworkService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Vendor resource.
   * 
   * Uses Azure REST API version 2022-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   */
  inline def Vendor(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.VendorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.hybridnetwork.VendorArgs.builder
    com.pulumi.azurenative.hybridnetwork.Vendor(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Customer subscription which can use a sku.
   * 
   * Uses Azure REST API version 2022-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   */
  inline def VendorSkuPreview(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.VendorSkuPreviewArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.hybridnetwork.VendorSkuPreviewArgs.builder
    com.pulumi.azurenative.hybridnetwork.VendorSkuPreview(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Sku sub resource.
   * 
   * Uses Azure REST API version 2022-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-01-01-preview.
   */
  inline def VendorSkus(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridnetwork.VendorSkusArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.hybridnetwork.VendorSkusArgs.builder
    com.pulumi.azurenative.hybridnetwork.VendorSkus(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
