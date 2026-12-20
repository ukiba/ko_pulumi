package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object delegatednetwork:
  /**
   * Represents an instance of a DNC controller.
   * 
   * Uses Azure REST API version 2023-06-27-preview. In version 2.x of the Azure Native provider, it used API version 2021-03-15.
   * 
   * Other available API versions: 2021-03-15, 2023-05-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native delegatednetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ControllerDetails(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.delegatednetwork.ControllerDetailsArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.delegatednetwork.ControllerDetailsArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.delegatednetwork.ControllerDetails(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents an instance of a orchestrator.
   * 
   * Uses Azure REST API version 2023-06-27-preview. In version 2.x of the Azure Native provider, it used API version 2021-03-15.
   * 
   * Other available API versions: 2021-03-15, 2023-05-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native delegatednetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DelegatedSubnetServiceDetails(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.delegatednetwork.DelegatedSubnetServiceDetailsArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.delegatednetwork.DelegatedSubnetServiceDetailsArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.delegatednetwork.DelegatedSubnetServiceDetails(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DelegatednetworkFunctions:
    /**
     * Gets details about the specified dnc controller.
     * 
     * Uses Azure REST API version 2023-06-27-preview.
     * 
     * Other available API versions: 2021-03-15, 2023-05-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native delegatednetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getControllerDetails(args: Endofunction[com.pulumi.azurenative.delegatednetwork.inputs.GetControllerDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.delegatednetwork.outputs.GetControllerDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.delegatednetwork.inputs.GetControllerDetailsArgs.builder
      com.pulumi.azurenative.delegatednetwork.DelegatednetworkFunctions.getControllerDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details about the specified dnc controller.
     * 
     * Uses Azure REST API version 2023-06-27-preview.
     * 
     * Other available API versions: 2021-03-15, 2023-05-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native delegatednetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getControllerDetailsPlain(args: Endofunction[com.pulumi.azurenative.delegatednetwork.inputs.GetControllerDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.delegatednetwork.outputs.GetControllerDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.delegatednetwork.inputs.GetControllerDetailsPlainArgs.builder
      com.pulumi.azurenative.delegatednetwork.DelegatednetworkFunctions.getControllerDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets details about the specified dnc DelegatedSubnet Link.
     * 
     * Uses Azure REST API version 2023-06-27-preview.
     * 
     * Other available API versions: 2021-03-15, 2023-05-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native delegatednetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDelegatedSubnetServiceDetails(args: Endofunction[com.pulumi.azurenative.delegatednetwork.inputs.GetDelegatedSubnetServiceDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.delegatednetwork.outputs.GetDelegatedSubnetServiceDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.delegatednetwork.inputs.GetDelegatedSubnetServiceDetailsArgs.builder
      com.pulumi.azurenative.delegatednetwork.DelegatednetworkFunctions.getDelegatedSubnetServiceDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details about the specified dnc DelegatedSubnet Link.
     * 
     * Uses Azure REST API version 2023-06-27-preview.
     * 
     * Other available API versions: 2021-03-15, 2023-05-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native delegatednetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDelegatedSubnetServiceDetailsPlain(args: Endofunction[com.pulumi.azurenative.delegatednetwork.inputs.GetDelegatedSubnetServiceDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.delegatednetwork.outputs.GetDelegatedSubnetServiceDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.delegatednetwork.inputs.GetDelegatedSubnetServiceDetailsPlainArgs.builder
      com.pulumi.azurenative.delegatednetwork.DelegatednetworkFunctions.getDelegatedSubnetServiceDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets details about the orchestrator instance.
     * 
     * Uses Azure REST API version 2023-06-27-preview.
     * 
     * Other available API versions: 2021-03-15, 2023-05-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native delegatednetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrchestratorInstanceServiceDetails(args: Endofunction[com.pulumi.azurenative.delegatednetwork.inputs.GetOrchestratorInstanceServiceDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.delegatednetwork.outputs.GetOrchestratorInstanceServiceDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.delegatednetwork.inputs.GetOrchestratorInstanceServiceDetailsArgs.builder
      com.pulumi.azurenative.delegatednetwork.DelegatednetworkFunctions.getOrchestratorInstanceServiceDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details about the orchestrator instance.
     * 
     * Uses Azure REST API version 2023-06-27-preview.
     * 
     * Other available API versions: 2021-03-15, 2023-05-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native delegatednetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrchestratorInstanceServiceDetailsPlain(args: Endofunction[com.pulumi.azurenative.delegatednetwork.inputs.GetOrchestratorInstanceServiceDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.delegatednetwork.outputs.GetOrchestratorInstanceServiceDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.delegatednetwork.inputs.GetOrchestratorInstanceServiceDetailsPlainArgs.builder
      com.pulumi.azurenative.delegatednetwork.DelegatednetworkFunctions.getOrchestratorInstanceServiceDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Represents an instance of a orchestrator.
   * 
   * Uses Azure REST API version 2023-06-27-preview. In version 2.x of the Azure Native provider, it used API version 2021-03-15.
   * 
   * Other available API versions: 2021-03-15, 2023-05-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native delegatednetwork [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def OrchestratorInstanceServiceDetails(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.delegatednetwork.OrchestratorInstanceServiceDetailsArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.delegatednetwork.OrchestratorInstanceServiceDetailsArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.delegatednetwork.OrchestratorInstanceServiceDetails(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
