package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object aad:
  object AadFunctions:
    /**
     * The Get Domain Service operation retrieves a json representation of the Domain Service.
     * 
     * Uses Azure REST API version 2022-12-01.
     * 
     * Other available API versions: 2025-05-01, 2025-06-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native aad [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainService(args: Endofunction[com.pulumi.azurenative.aad.inputs.GetDomainServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.aad.outputs.GetDomainServiceResult] =
      val argsBuilder = com.pulumi.azurenative.aad.inputs.GetDomainServiceArgs.builder
      com.pulumi.azurenative.aad.AadFunctions.getDomainService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The Get Domain Service operation retrieves a json representation of the Domain Service.
     * 
     * Uses Azure REST API version 2022-12-01.
     * 
     * Other available API versions: 2025-05-01, 2025-06-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native aad [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainServicePlain(args: Endofunction[com.pulumi.azurenative.aad.inputs.GetDomainServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.aad.outputs.GetDomainServiceResult] =
      val argsBuilder = com.pulumi.azurenative.aad.inputs.GetDomainServicePlainArgs.builder
      com.pulumi.azurenative.aad.AadFunctions.getDomainServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get OuContainer in DomainService instance.
     * 
     * Uses Azure REST API version 2022-12-01.
     * 
     * Other available API versions: 2025-05-01, 2025-06-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native aad [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOuContainer(args: Endofunction[com.pulumi.azurenative.aad.inputs.GetOuContainerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.aad.outputs.GetOuContainerResult] =
      val argsBuilder = com.pulumi.azurenative.aad.inputs.GetOuContainerArgs.builder
      com.pulumi.azurenative.aad.AadFunctions.getOuContainer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get OuContainer in DomainService instance.
     * 
     * Uses Azure REST API version 2022-12-01.
     * 
     * Other available API versions: 2025-05-01, 2025-06-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native aad [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOuContainerPlain(args: Endofunction[com.pulumi.azurenative.aad.inputs.GetOuContainerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.aad.outputs.GetOuContainerResult] =
      val argsBuilder = com.pulumi.azurenative.aad.inputs.GetOuContainerPlainArgs.builder
      com.pulumi.azurenative.aad.AadFunctions.getOuContainerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Domain service.
   * 
   * Uses Azure REST API version 2022-12-01. In version 2.x of the Azure Native provider, it used API version 2022-12-01.
   * 
   * Other available API versions: 2025-05-01, 2025-06-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native aad [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DomainService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.aad.DomainServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.aad.DomainServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.aad.DomainService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Resource for OuContainer.
   * 
   * Uses Azure REST API version 2022-12-01. In version 2.x of the Azure Native provider, it used API version 2022-12-01.
   * 
   * Other available API versions: 2025-05-01, 2025-06-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native aad [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def OuContainer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.aad.OuContainerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.aad.OuContainerArgs.builder
    com.pulumi.azurenative.aad.OuContainer(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
