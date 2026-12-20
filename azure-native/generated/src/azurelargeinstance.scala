package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object azurelargeinstance:
  /**
   * Azure Large Instance info on Azure (ARM properties and AzureLargeInstance
   * properties)
   * 
   * Uses Azure REST API version 2024-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-08-01-preview.
   */
  inline def AzureLargeInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurelargeinstance.AzureLargeInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurelargeinstance.AzureLargeInstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurelargeinstance.AzureLargeInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * AzureLargeStorageInstance info on Azure (ARM properties and
   * AzureLargeStorageInstance properties)
   * 
   * Uses Azure REST API version 2024-08-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-08-01-preview.
   */
  inline def AzureLargeStorageInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurelargeinstance.AzureLargeStorageInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurelargeinstance.AzureLargeStorageInstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurelargeinstance.AzureLargeStorageInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object AzurelargeinstanceFunctions:
    /**
     * Gets an Azure Large Instance for the specified subscription, resource group,
     * and instance name.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     */
    inline def getAzureLargeInstance(args: Endofunction[com.pulumi.azurenative.azurelargeinstance.inputs.GetAzureLargeInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurelargeinstance.outputs.GetAzureLargeInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.azurelargeinstance.inputs.GetAzureLargeInstanceArgs.builder
      com.pulumi.azurenative.azurelargeinstance.AzurelargeinstanceFunctions.getAzureLargeInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an Azure Large Instance for the specified subscription, resource group,
     * and instance name.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     */
    inline def getAzureLargeInstancePlain(args: Endofunction[com.pulumi.azurenative.azurelargeinstance.inputs.GetAzureLargeInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurelargeinstance.outputs.GetAzureLargeInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.azurelargeinstance.inputs.GetAzureLargeInstancePlainArgs.builder
      com.pulumi.azurenative.azurelargeinstance.AzurelargeinstanceFunctions.getAzureLargeInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an Azure Large Storage instance for the specified subscription, resource
     * group, and instance name.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     */
    inline def getAzureLargeStorageInstance(args: Endofunction[com.pulumi.azurenative.azurelargeinstance.inputs.GetAzureLargeStorageInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurelargeinstance.outputs.GetAzureLargeStorageInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.azurelargeinstance.inputs.GetAzureLargeStorageInstanceArgs.builder
      com.pulumi.azurenative.azurelargeinstance.AzurelargeinstanceFunctions.getAzureLargeStorageInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an Azure Large Storage instance for the specified subscription, resource
     * group, and instance name.
     * 
     * Uses Azure REST API version 2024-08-01-preview.
     */
    inline def getAzureLargeStorageInstancePlain(args: Endofunction[com.pulumi.azurenative.azurelargeinstance.inputs.GetAzureLargeStorageInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurelargeinstance.outputs.GetAzureLargeStorageInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.azurelargeinstance.inputs.GetAzureLargeStorageInstancePlainArgs.builder
      com.pulumi.azurenative.azurelargeinstance.AzurelargeinstanceFunctions.getAzureLargeStorageInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
