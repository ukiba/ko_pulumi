package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object recommendationsservice:
  /**
   * Account resource details.
   * 
   * Uses Azure REST API version 2022-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-02-01.
   * 
   * Other available API versions: 2022-02-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native recommendationsservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Account(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.recommendationsservice.AccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.recommendationsservice.AccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.recommendationsservice.Account(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Modeling resource details.
   * 
   * Uses Azure REST API version 2022-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-02-01.
   * 
   * Other available API versions: 2022-02-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native recommendationsservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Modeling(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.recommendationsservice.ModelingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.recommendationsservice.ModelingArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.recommendationsservice.Modeling(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object RecommendationsserviceFunctions:
    /**
     * Returns RecommendationsService Account resource for a given name.
     * 
     * Uses Azure REST API version 2022-03-01-preview.
     * 
     * Other available API versions: 2022-02-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native recommendationsservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccount(args: Endofunction[com.pulumi.azurenative.recommendationsservice.inputs.GetAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.recommendationsservice.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.recommendationsservice.inputs.GetAccountArgs.builder
      com.pulumi.azurenative.recommendationsservice.RecommendationsserviceFunctions.getAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns RecommendationsService Account resource for a given name.
     * 
     * Uses Azure REST API version 2022-03-01-preview.
     * 
     * Other available API versions: 2022-02-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native recommendationsservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccountPlain(args: Endofunction[com.pulumi.azurenative.recommendationsservice.inputs.GetAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.recommendationsservice.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.recommendationsservice.inputs.GetAccountPlainArgs.builder
      com.pulumi.azurenative.recommendationsservice.RecommendationsserviceFunctions.getAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns Modeling resources for a given name.
     * 
     * Uses Azure REST API version 2022-03-01-preview.
     * 
     * Other available API versions: 2022-02-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native recommendationsservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getModeling(args: Endofunction[com.pulumi.azurenative.recommendationsservice.inputs.GetModelingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.recommendationsservice.outputs.GetModelingResult] =
      val argsBuilder = com.pulumi.azurenative.recommendationsservice.inputs.GetModelingArgs.builder
      com.pulumi.azurenative.recommendationsservice.RecommendationsserviceFunctions.getModeling(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns Modeling resources for a given name.
     * 
     * Uses Azure REST API version 2022-03-01-preview.
     * 
     * Other available API versions: 2022-02-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native recommendationsservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getModelingPlain(args: Endofunction[com.pulumi.azurenative.recommendationsservice.inputs.GetModelingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.recommendationsservice.outputs.GetModelingResult] =
      val argsBuilder = com.pulumi.azurenative.recommendationsservice.inputs.GetModelingPlainArgs.builder
      com.pulumi.azurenative.recommendationsservice.RecommendationsserviceFunctions.getModelingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns ServiceEndpoint resources for a given name.
     * 
     * Uses Azure REST API version 2022-03-01-preview.
     * 
     * Other available API versions: 2022-02-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native recommendationsservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServiceEndpoint(args: Endofunction[com.pulumi.azurenative.recommendationsservice.inputs.GetServiceEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.recommendationsservice.outputs.GetServiceEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.recommendationsservice.inputs.GetServiceEndpointArgs.builder
      com.pulumi.azurenative.recommendationsservice.RecommendationsserviceFunctions.getServiceEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns ServiceEndpoint resources for a given name.
     * 
     * Uses Azure REST API version 2022-03-01-preview.
     * 
     * Other available API versions: 2022-02-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native recommendationsservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServiceEndpointPlain(args: Endofunction[com.pulumi.azurenative.recommendationsservice.inputs.GetServiceEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.recommendationsservice.outputs.GetServiceEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.recommendationsservice.inputs.GetServiceEndpointPlainArgs.builder
      com.pulumi.azurenative.recommendationsservice.RecommendationsserviceFunctions.getServiceEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * ServiceEndpoint resource details.
   * 
   * Uses Azure REST API version 2022-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-02-01.
   * 
   * Other available API versions: 2022-02-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native recommendationsservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ServiceEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.recommendationsservice.ServiceEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.recommendationsservice.ServiceEndpointArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.recommendationsservice.ServiceEndpoint(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
