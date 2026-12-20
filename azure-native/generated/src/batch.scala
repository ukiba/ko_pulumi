package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object batch:
  /**
   * Contains information about an application in a Batch account.
   * 
   * Uses Azure REST API version 2024-07-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-11-01, 2024-02-01, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native batch [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Application(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.batch.ApplicationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.batch.ApplicationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.batch.Application(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An application package which represents a particular version of an application.
   * 
   * Uses Azure REST API version 2024-07-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-11-01, 2024-02-01, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native batch [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApplicationPackage(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.batch.ApplicationPackageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.batch.ApplicationPackageArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.batch.ApplicationPackage(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Contains information about an Azure Batch account.
   * 
   * Uses Azure REST API version 2024-07-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-11-01, 2024-02-01, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native batch [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BatchAccount(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.batch.BatchAccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.batch.BatchAccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.batch.BatchAccount(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object BatchFunctions:
    /**
     * Gets information about the specified application.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01, 2024-02-01, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native batch [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplication(args: Endofunction[com.pulumi.azurenative.batch.inputs.GetApplicationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.batch.outputs.GetApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.GetApplicationArgs.builder
      com.pulumi.azurenative.batch.BatchFunctions.getApplication(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified application.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01, 2024-02-01, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native batch [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplicationPlain(args: Endofunction[com.pulumi.azurenative.batch.inputs.GetApplicationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.batch.outputs.GetApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.GetApplicationPlainArgs.builder
      com.pulumi.azurenative.batch.BatchFunctions.getApplicationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified application package.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01, 2024-02-01, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native batch [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplicationPackage(args: Endofunction[com.pulumi.azurenative.batch.inputs.GetApplicationPackageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.batch.outputs.GetApplicationPackageResult] =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.GetApplicationPackageArgs.builder
      com.pulumi.azurenative.batch.BatchFunctions.getApplicationPackage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified application package.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01, 2024-02-01, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native batch [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplicationPackagePlain(args: Endofunction[com.pulumi.azurenative.batch.inputs.GetApplicationPackagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.batch.outputs.GetApplicationPackageResult] =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.GetApplicationPackagePlainArgs.builder
      com.pulumi.azurenative.batch.BatchFunctions.getApplicationPackagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified Batch account.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01, 2024-02-01, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native batch [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBatchAccount(args: Endofunction[com.pulumi.azurenative.batch.inputs.GetBatchAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.batch.outputs.GetBatchAccountResult] =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.GetBatchAccountArgs.builder
      com.pulumi.azurenative.batch.BatchFunctions.getBatchAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified Batch account.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01, 2024-02-01, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native batch [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBatchAccountPlain(args: Endofunction[com.pulumi.azurenative.batch.inputs.GetBatchAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.batch.outputs.GetBatchAccountResult] =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.GetBatchAccountPlainArgs.builder
      com.pulumi.azurenative.batch.BatchFunctions.getBatchAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified pool.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01, 2024-02-01, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native batch [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPool(args: Endofunction[com.pulumi.azurenative.batch.inputs.GetPoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.batch.outputs.GetPoolResult] =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.GetPoolArgs.builder
      com.pulumi.azurenative.batch.BatchFunctions.getPool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified pool.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01, 2024-02-01, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native batch [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPoolPlain(args: Endofunction[com.pulumi.azurenative.batch.inputs.GetPoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.batch.outputs.GetPoolResult] =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.GetPoolPlainArgs.builder
      com.pulumi.azurenative.batch.BatchFunctions.getPoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation applies only to Batch accounts with allowedAuthenticationModes containing &#39;SharedKey&#39;. If the Batch account doesn&#39;t contain &#39;SharedKey&#39; in its allowedAuthenticationMode, clients cannot use shared keys to authenticate, and must use another allowedAuthenticationModes instead. In this case, getting the keys will fail.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01, 2024-02-01, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native batch [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listBatchAccountKeys(args: Endofunction[com.pulumi.azurenative.batch.inputs.ListBatchAccountKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.batch.outputs.ListBatchAccountKeysResult] =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.ListBatchAccountKeysArgs.builder
      com.pulumi.azurenative.batch.BatchFunctions.listBatchAccountKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation applies only to Batch accounts with allowedAuthenticationModes containing &#39;SharedKey&#39;. If the Batch account doesn&#39;t contain &#39;SharedKey&#39; in its allowedAuthenticationMode, clients cannot use shared keys to authenticate, and must use another allowedAuthenticationModes instead. In this case, getting the keys will fail.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01, 2024-02-01, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native batch [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listBatchAccountKeysPlain(args: Endofunction[com.pulumi.azurenative.batch.inputs.ListBatchAccountKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.batch.outputs.ListBatchAccountKeysResult] =
      val argsBuilder = com.pulumi.azurenative.batch.inputs.ListBatchAccountKeysPlainArgs.builder
      com.pulumi.azurenative.batch.BatchFunctions.listBatchAccountKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Contains information about a pool.
   * 
   * Uses Azure REST API version 2024-07-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-11-01, 2024-02-01, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native batch [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Pool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.batch.PoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.batch.PoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.batch.Pool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
