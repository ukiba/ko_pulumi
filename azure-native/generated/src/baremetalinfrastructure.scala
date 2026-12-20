package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object baremetalinfrastructure:
  /**
   * AzureBareMetal instance info on Azure (ARM properties and AzureBareMetal properties)
   * 
   * Uses Azure REST API version 2024-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-08-01-preview.
   */
  inline def AzureBareMetalInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.AzureBareMetalInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.AzureBareMetalInstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.baremetalinfrastructure.AzureBareMetalInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * AzureBareMetalStorageInstance info on Azure (ARM properties and AzureBareMetalStorage properties)
   * 
   * Uses Azure REST API version 2024-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-06.
   * 
   * Other available API versions: 2023-04-06, 2023-08-04-preview, 2023-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native baremetalinfrastructure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AzureBareMetalStorageInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.AzureBareMetalStorageInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.AzureBareMetalStorageInstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.baremetalinfrastructure.AzureBareMetalStorageInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object BaremetalinfrastructureFunctions:
    /**
     * Gets an Azure Bare Metal Instance for the specified subscription, resource group, and instance name.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     */
    inline def getAzureBareMetalInstance(args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.inputs.GetAzureBareMetalInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.baremetalinfrastructure.outputs.GetAzureBareMetalInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.inputs.GetAzureBareMetalInstanceArgs.builder
      com.pulumi.azurenative.baremetalinfrastructure.BaremetalinfrastructureFunctions.getAzureBareMetalInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an Azure Bare Metal Instance for the specified subscription, resource group, and instance name.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     */
    inline def getAzureBareMetalInstancePlain(args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.inputs.GetAzureBareMetalInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.baremetalinfrastructure.outputs.GetAzureBareMetalInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.inputs.GetAzureBareMetalInstancePlainArgs.builder
      com.pulumi.azurenative.baremetalinfrastructure.BaremetalinfrastructureFunctions.getAzureBareMetalInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an Azure Bare Metal Storage instance for the specified subscription, resource group, and instance name.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2023-04-06, 2023-08-04-preview, 2023-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native baremetalinfrastructure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAzureBareMetalStorageInstance(args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.inputs.GetAzureBareMetalStorageInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.baremetalinfrastructure.outputs.GetAzureBareMetalStorageInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.inputs.GetAzureBareMetalStorageInstanceArgs.builder
      com.pulumi.azurenative.baremetalinfrastructure.BaremetalinfrastructureFunctions.getAzureBareMetalStorageInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an Azure Bare Metal Storage instance for the specified subscription, resource group, and instance name.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     * 
     * Other available API versions: 2023-04-06, 2023-08-04-preview, 2023-11-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native baremetalinfrastructure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAzureBareMetalStorageInstancePlain(args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.inputs.GetAzureBareMetalStorageInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.baremetalinfrastructure.outputs.GetAzureBareMetalStorageInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.inputs.GetAzureBareMetalStorageInstancePlainArgs.builder
      com.pulumi.azurenative.baremetalinfrastructure.BaremetalinfrastructureFunctions.getAzureBareMetalStorageInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
