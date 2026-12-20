package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object secretsynccontroller:
  /**
   * The AzureKeyVaultSecretProviderClass resource.
   * 
   * Uses Azure REST API version 2024-08-21-preview. In version 2.x of the Azure Native provider, it used API version 2024-08-21-preview.
   */
  inline def AzureKeyVaultSecretProviderClass(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.secretsynccontroller.AzureKeyVaultSecretProviderClassArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.secretsynccontroller.AzureKeyVaultSecretProviderClassArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.secretsynccontroller.AzureKeyVaultSecretProviderClass(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The SecretSync resource.
   * 
   * Uses Azure REST API version 2024-08-21-preview. In version 2.x of the Azure Native provider, it used API version 2024-08-21-preview.
   */
  inline def SecretSync(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.secretsynccontroller.SecretSyncArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.secretsynccontroller.SecretSyncArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.secretsynccontroller.SecretSync(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object SecretsynccontrollerFunctions:
    /**
     * Gets the properties of an AzureKeyVaultSecretProviderClass instance.
     * 
     * Uses Azure REST API version 2024-08-21-preview.
     */
    inline def getAzureKeyVaultSecretProviderClass(args: Endofunction[com.pulumi.azurenative.secretsynccontroller.inputs.GetAzureKeyVaultSecretProviderClassArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.secretsynccontroller.outputs.GetAzureKeyVaultSecretProviderClassResult] =
      val argsBuilder = com.pulumi.azurenative.secretsynccontroller.inputs.GetAzureKeyVaultSecretProviderClassArgs.builder
      com.pulumi.azurenative.secretsynccontroller.SecretsynccontrollerFunctions.getAzureKeyVaultSecretProviderClass(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of an AzureKeyVaultSecretProviderClass instance.
     * 
     * Uses Azure REST API version 2024-08-21-preview.
     */
    inline def getAzureKeyVaultSecretProviderClassPlain(args: Endofunction[com.pulumi.azurenative.secretsynccontroller.inputs.GetAzureKeyVaultSecretProviderClassPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.secretsynccontroller.outputs.GetAzureKeyVaultSecretProviderClassResult] =
      val argsBuilder = com.pulumi.azurenative.secretsynccontroller.inputs.GetAzureKeyVaultSecretProviderClassPlainArgs.builder
      com.pulumi.azurenative.secretsynccontroller.SecretsynccontrollerFunctions.getAzureKeyVaultSecretProviderClassPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the properties of a SecretSync instance.
     * 
     * Uses Azure REST API version 2024-08-21-preview.
     */
    inline def getSecretSync(args: Endofunction[com.pulumi.azurenative.secretsynccontroller.inputs.GetSecretSyncArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.secretsynccontroller.outputs.GetSecretSyncResult] =
      val argsBuilder = com.pulumi.azurenative.secretsynccontroller.inputs.GetSecretSyncArgs.builder
      com.pulumi.azurenative.secretsynccontroller.SecretsynccontrollerFunctions.getSecretSync(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of a SecretSync instance.
     * 
     * Uses Azure REST API version 2024-08-21-preview.
     */
    inline def getSecretSyncPlain(args: Endofunction[com.pulumi.azurenative.secretsynccontroller.inputs.GetSecretSyncPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.secretsynccontroller.outputs.GetSecretSyncResult] =
      val argsBuilder = com.pulumi.azurenative.secretsynccontroller.inputs.GetSecretSyncPlainArgs.builder
      com.pulumi.azurenative.secretsynccontroller.SecretsynccontrollerFunctions.getSecretSyncPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
