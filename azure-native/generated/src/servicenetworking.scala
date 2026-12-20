package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object servicenetworking:
  /**
   * Association Subresource of Traffic Controller
   * 
   * Uses Azure REST API version 2025-01-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-11-01, 2024-05-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicenetworking [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AssociationsInterface(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicenetworking.AssociationsInterfaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicenetworking.AssociationsInterfaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicenetworking.AssociationsInterface(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Frontend Sub Resource of Traffic Controller.
   * 
   * Uses Azure REST API version 2025-01-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-11-01, 2024-05-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicenetworking [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FrontendsInterface(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicenetworking.FrontendsInterfaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicenetworking.FrontendsInterfaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicenetworking.FrontendsInterface(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * SecurityPolicy Subresource of Traffic Controller.
   * 
   * Uses Azure REST API version 2025-01-01. In version 2.x of the Azure Native provider, it used API version 2024-05-01-preview.
   * 
   * Other available API versions: 2024-05-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicenetworking [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SecurityPoliciesInterface(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicenetworking.SecurityPoliciesInterfaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicenetworking.SecurityPoliciesInterfaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicenetworking.SecurityPoliciesInterface(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ServicenetworkingFunctions:
    /**
     * Get a Association
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-11-01, 2024-05-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicenetworking [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssociationsInterface(args: Endofunction[com.pulumi.azurenative.servicenetworking.inputs.GetAssociationsInterfaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicenetworking.outputs.GetAssociationsInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.servicenetworking.inputs.GetAssociationsInterfaceArgs.builder
      com.pulumi.azurenative.servicenetworking.ServicenetworkingFunctions.getAssociationsInterface(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Association
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-11-01, 2024-05-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicenetworking [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssociationsInterfacePlain(args: Endofunction[com.pulumi.azurenative.servicenetworking.inputs.GetAssociationsInterfacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicenetworking.outputs.GetAssociationsInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.servicenetworking.inputs.GetAssociationsInterfacePlainArgs.builder
      com.pulumi.azurenative.servicenetworking.ServicenetworkingFunctions.getAssociationsInterfacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Frontend
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-11-01, 2024-05-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicenetworking [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFrontendsInterface(args: Endofunction[com.pulumi.azurenative.servicenetworking.inputs.GetFrontendsInterfaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicenetworking.outputs.GetFrontendsInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.servicenetworking.inputs.GetFrontendsInterfaceArgs.builder
      com.pulumi.azurenative.servicenetworking.ServicenetworkingFunctions.getFrontendsInterface(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Frontend
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-11-01, 2024-05-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicenetworking [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFrontendsInterfacePlain(args: Endofunction[com.pulumi.azurenative.servicenetworking.inputs.GetFrontendsInterfacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicenetworking.outputs.GetFrontendsInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.servicenetworking.inputs.GetFrontendsInterfacePlainArgs.builder
      com.pulumi.azurenative.servicenetworking.ServicenetworkingFunctions.getFrontendsInterfacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SecurityPolicy
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2024-05-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicenetworking [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecurityPoliciesInterface(args: Endofunction[com.pulumi.azurenative.servicenetworking.inputs.GetSecurityPoliciesInterfaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicenetworking.outputs.GetSecurityPoliciesInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.servicenetworking.inputs.GetSecurityPoliciesInterfaceArgs.builder
      com.pulumi.azurenative.servicenetworking.ServicenetworkingFunctions.getSecurityPoliciesInterface(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SecurityPolicy
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2024-05-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicenetworking [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecurityPoliciesInterfacePlain(args: Endofunction[com.pulumi.azurenative.servicenetworking.inputs.GetSecurityPoliciesInterfacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicenetworking.outputs.GetSecurityPoliciesInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.servicenetworking.inputs.GetSecurityPoliciesInterfacePlainArgs.builder
      com.pulumi.azurenative.servicenetworking.ServicenetworkingFunctions.getSecurityPoliciesInterfacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a TrafficController
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-11-01, 2024-05-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicenetworking [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTrafficControllerInterface(args: Endofunction[com.pulumi.azurenative.servicenetworking.inputs.GetTrafficControllerInterfaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicenetworking.outputs.GetTrafficControllerInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.servicenetworking.inputs.GetTrafficControllerInterfaceArgs.builder
      com.pulumi.azurenative.servicenetworking.ServicenetworkingFunctions.getTrafficControllerInterface(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a TrafficController
     * 
     * Uses Azure REST API version 2025-01-01.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-11-01, 2024-05-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicenetworking [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTrafficControllerInterfacePlain(args: Endofunction[com.pulumi.azurenative.servicenetworking.inputs.GetTrafficControllerInterfacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicenetworking.outputs.GetTrafficControllerInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.servicenetworking.inputs.GetTrafficControllerInterfacePlainArgs.builder
      com.pulumi.azurenative.servicenetworking.ServicenetworkingFunctions.getTrafficControllerInterfacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Concrete tracked resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2025-01-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-11-01, 2024-05-01-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicenetworking [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TrafficControllerInterface(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicenetworking.TrafficControllerInterfaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicenetworking.TrafficControllerInterfaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicenetworking.TrafficControllerInterface(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
