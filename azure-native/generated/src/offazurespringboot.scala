package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object offazurespringboot:
  object OffazurespringbootFunctions:
    /**
     * Get a springbootapps resource.
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     */
    inline def getSpringbootapp(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.GetSpringbootappArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazurespringboot.outputs.GetSpringbootappResult] =
      val argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.GetSpringbootappArgs.builder
      com.pulumi.azurenative.offazurespringboot.OffazurespringbootFunctions.getSpringbootapp(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a springbootapps resource.
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     */
    inline def getSpringbootappPlain(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.GetSpringbootappPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazurespringboot.outputs.GetSpringbootappResult] =
      val argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.GetSpringbootappPlainArgs.builder
      com.pulumi.azurenative.offazurespringboot.OffazurespringbootFunctions.getSpringbootappPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List springbootservers resource.
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazurespringboot [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSpringbootserver(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.GetSpringbootserverArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazurespringboot.outputs.GetSpringbootserverResult] =
      val argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.GetSpringbootserverArgs.builder
      com.pulumi.azurenative.offazurespringboot.OffazurespringbootFunctions.getSpringbootserver(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List springbootservers resource.
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazurespringboot [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSpringbootserverPlain(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.GetSpringbootserverPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazurespringboot.outputs.GetSpringbootserverResult] =
      val argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.GetSpringbootserverPlainArgs.builder
      com.pulumi.azurenative.offazurespringboot.OffazurespringbootFunctions.getSpringbootserverPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a springbootsites resource.
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazurespringboot [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSpringbootsite(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.GetSpringbootsiteArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazurespringboot.outputs.GetSpringbootsiteResult] =
      val argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.GetSpringbootsiteArgs.builder
      com.pulumi.azurenative.offazurespringboot.OffazurespringbootFunctions.getSpringbootsite(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a springbootsites resource.
     * 
     * Uses Azure REST API version 2024-04-01-preview.
     * 
     * Other available API versions: 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazurespringboot [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSpringbootsitePlain(args: Endofunction[com.pulumi.azurenative.offazurespringboot.inputs.GetSpringbootsitePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazurespringboot.outputs.GetSpringbootsiteResult] =
      val argsBuilder = com.pulumi.azurenative.offazurespringboot.inputs.GetSpringbootsitePlainArgs.builder
      com.pulumi.azurenative.offazurespringboot.OffazurespringbootFunctions.getSpringbootsitePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The springbootapps envelope resource definition.
   * 
   * Uses Azure REST API version 2024-04-01-preview.
   */
  inline def Springbootapp(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazurespringboot.SpringbootappArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.offazurespringboot.SpringbootappArgs.builder
    com.pulumi.azurenative.offazurespringboot.Springbootapp(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The springbootservers envelope resource definition.
   * 
   * Uses Azure REST API version 2024-04-01-preview.
   * 
   * Other available API versions: 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazurespringboot [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Springbootserver(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazurespringboot.SpringbootserverArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.offazurespringboot.SpringbootserverArgs.builder
    com.pulumi.azurenative.offazurespringboot.Springbootserver(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The springbootsites envelope resource definition.
   * 
   * Uses Azure REST API version 2024-04-01-preview.
   * 
   * Other available API versions: 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazurespringboot [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Springbootsite(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazurespringboot.SpringbootsiteArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.offazurespringboot.SpringbootsiteArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.offazurespringboot.Springbootsite(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
