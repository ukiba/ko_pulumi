package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object devcenter:
  /**
   * Represents an attached NetworkConnection.
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AttachedNetworkByDevCenter(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.AttachedNetworkByDevCenterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.devcenter.AttachedNetworkByDevCenterArgs.builder
    com.pulumi.azurenative.devcenter.AttachedNetworkByDevCenter(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a catalog.
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Catalog(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.CatalogArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devcenter.CatalogArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devcenter.Catalog(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents an curation profile resource.
   * 
   * Uses Azure REST API version 2024-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-08-01-preview.
   * 
   * Other available API versions: 2024-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CurationProfile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.CurationProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.devcenter.CurationProfileArgs.builder
    com.pulumi.azurenative.devcenter.CurationProfile(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a definition for a Developer Machine.
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DevBoxDefinition(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.DevBoxDefinitionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devcenter.DevBoxDefinitionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devcenter.DevBoxDefinition(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a devcenter resource.
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DevCenter(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.DevCenterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devcenter.DevCenterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devcenter.DevCenter(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DevcenterFunctions:
    /**
     * Gets an attached NetworkConnection.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAttachedNetworkByDevCenter(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetAttachedNetworkByDevCenterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetAttachedNetworkByDevCenterResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetAttachedNetworkByDevCenterArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getAttachedNetworkByDevCenter(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an attached NetworkConnection.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAttachedNetworkByDevCenterPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetAttachedNetworkByDevCenterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetAttachedNetworkByDevCenterResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetAttachedNetworkByDevCenterPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getAttachedNetworkByDevCenterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a catalog
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCatalog(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetCatalogArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetCatalogResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetCatalogArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getCatalog(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a catalog
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCatalogPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetCatalogPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetCatalogResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetCatalogPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getCatalogPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets Catalog Devbox Definition error details
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCatalogDevBoxDefinitionErrorDetails(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetCatalogDevBoxDefinitionErrorDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetCatalogDevBoxDefinitionErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetCatalogDevBoxDefinitionErrorDetailsArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getCatalogDevBoxDefinitionErrorDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets Catalog Devbox Definition error details
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCatalogDevBoxDefinitionErrorDetailsPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetCatalogDevBoxDefinitionErrorDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetCatalogDevBoxDefinitionErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetCatalogDevBoxDefinitionErrorDetailsPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getCatalogDevBoxDefinitionErrorDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets catalog synchronization error details
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCatalogSyncErrorDetails(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetCatalogSyncErrorDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetCatalogSyncErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetCatalogSyncErrorDetailsArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getCatalogSyncErrorDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets catalog synchronization error details
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCatalogSyncErrorDetailsPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetCatalogSyncErrorDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetCatalogSyncErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetCatalogSyncErrorDetailsPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getCatalogSyncErrorDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a specific curation profile.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCurationProfile(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetCurationProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetCurationProfileResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetCurationProfileArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getCurationProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a specific curation profile.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCurationProfilePlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetCurationProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetCurationProfileResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetCurationProfilePlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getCurationProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets Customization Task error details
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomizationTaskErrorDetails(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetCustomizationTaskErrorDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetCustomizationTaskErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetCustomizationTaskErrorDetailsArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getCustomizationTaskErrorDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets Customization Task error details
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomizationTaskErrorDetailsPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetCustomizationTaskErrorDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetCustomizationTaskErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetCustomizationTaskErrorDetailsPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getCustomizationTaskErrorDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Dev Box definition
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevBoxDefinition(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetDevBoxDefinitionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetDevBoxDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetDevBoxDefinitionArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getDevBoxDefinition(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Dev Box definition
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevBoxDefinitionPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetDevBoxDefinitionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetDevBoxDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetDevBoxDefinitionPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getDevBoxDefinitionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a devcenter.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevCenter(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetDevCenterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetDevCenterResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetDevCenterArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getDevCenter(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a devcenter.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevCenterPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetDevCenterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetDevCenterResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetDevCenterPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getDevCenterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets Build details
     * 
     * Uses Azure REST API version 2025-04-01-preview.
     * 
     * Other available API versions: 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevCenterCatalogImageDefinitionBuildDetails(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetDevCenterCatalogImageDefinitionBuildDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetDevCenterCatalogImageDefinitionBuildDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetDevCenterCatalogImageDefinitionBuildDetailsArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getDevCenterCatalogImageDefinitionBuildDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets Build details
     * 
     * Uses Azure REST API version 2025-04-01-preview.
     * 
     * Other available API versions: 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevCenterCatalogImageDefinitionBuildDetailsPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetDevCenterCatalogImageDefinitionBuildDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetDevCenterCatalogImageDefinitionBuildDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetDevCenterCatalogImageDefinitionBuildDetailsPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getDevCenterCatalogImageDefinitionBuildDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets Image Definition error details
     * 
     * Uses Azure REST API version 2025-04-01-preview.
     * 
     * Other available API versions: 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevCenterCatalogImageDefinitionErrorDetails(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetDevCenterCatalogImageDefinitionErrorDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetDevCenterCatalogImageDefinitionErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetDevCenterCatalogImageDefinitionErrorDetailsArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getDevCenterCatalogImageDefinitionErrorDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets Image Definition error details
     * 
     * Uses Azure REST API version 2025-04-01-preview.
     * 
     * Other available API versions: 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevCenterCatalogImageDefinitionErrorDetailsPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetDevCenterCatalogImageDefinitionErrorDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetDevCenterCatalogImageDefinitionErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetDevCenterCatalogImageDefinitionErrorDetailsPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getDevCenterCatalogImageDefinitionErrorDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a devcenter encryption set.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEncryptionSet(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetEncryptionSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetEncryptionSetResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetEncryptionSetArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getEncryptionSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a devcenter encryption set.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEncryptionSetPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetEncryptionSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetEncryptionSetResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetEncryptionSetPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getEncryptionSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets Environment Definition error details
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnvironmentDefinitionErrorDetails(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetEnvironmentDefinitionErrorDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetEnvironmentDefinitionErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetEnvironmentDefinitionErrorDetailsArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getEnvironmentDefinitionErrorDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets Environment Definition error details
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnvironmentDefinitionErrorDetailsPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetEnvironmentDefinitionErrorDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetEnvironmentDefinitionErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetEnvironmentDefinitionErrorDetailsPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getEnvironmentDefinitionErrorDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an environment type.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnvironmentType(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetEnvironmentTypeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetEnvironmentTypeResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetEnvironmentTypeArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getEnvironmentType(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an environment type.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnvironmentTypePlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetEnvironmentTypePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetEnvironmentTypeResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetEnvironmentTypePlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getEnvironmentTypePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a gallery
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGallery(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetGalleryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetGalleryResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetGalleryArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getGallery(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a gallery
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGalleryPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetGalleryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetGalleryResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetGalleryPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getGalleryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a network connection resource
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkConnection(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetNetworkConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetNetworkConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetNetworkConnectionArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getNetworkConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a network connection resource
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNetworkConnectionPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetNetworkConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetNetworkConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetNetworkConnectionPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getNetworkConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a devcenter plan.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPlan(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetPlanArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetPlanResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetPlanArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getPlan(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a devcenter plan.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPlanPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetPlanPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetPlanResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetPlanPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getPlanPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a devcenter plan member.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPlanMember(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetPlanMemberArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetPlanMemberResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetPlanMemberArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getPlanMember(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a devcenter plan member.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPlanMemberPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetPlanMemberPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetPlanMemberResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetPlanMemberPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getPlanMemberPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a machine pool
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPool(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetPoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetPoolResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetPoolArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getPool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a machine pool
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPoolPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetPoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetPoolResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetPoolPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getPoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a specific project.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProject(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetProjectResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProject(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a specific project.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetProjectResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an associated project catalog.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectCatalog(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetProjectCatalogResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectCatalog(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an associated project catalog.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectCatalogPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetProjectCatalogResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectCatalogPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets Environment Definition error details
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectCatalogEnvironmentDefinitionErrorDetails(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogEnvironmentDefinitionErrorDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetProjectCatalogEnvironmentDefinitionErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogEnvironmentDefinitionErrorDetailsArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectCatalogEnvironmentDefinitionErrorDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets Environment Definition error details
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectCatalogEnvironmentDefinitionErrorDetailsPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogEnvironmentDefinitionErrorDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetProjectCatalogEnvironmentDefinitionErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogEnvironmentDefinitionErrorDetailsPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectCatalogEnvironmentDefinitionErrorDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets Build details
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-07-01-preview, 2024-08-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectCatalogImageDefinitionBuildDetails(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogImageDefinitionBuildDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetProjectCatalogImageDefinitionBuildDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogImageDefinitionBuildDetailsArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectCatalogImageDefinitionBuildDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets Build details
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-07-01-preview, 2024-08-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectCatalogImageDefinitionBuildDetailsPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogImageDefinitionBuildDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetProjectCatalogImageDefinitionBuildDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogImageDefinitionBuildDetailsPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectCatalogImageDefinitionBuildDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets Image Definition error details
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectCatalogImageDefinitionErrorDetails(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogImageDefinitionErrorDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetProjectCatalogImageDefinitionErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogImageDefinitionErrorDetailsArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectCatalogImageDefinitionErrorDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets Image Definition error details
     * 
     * Uses Azure REST API version 2025-02-01.
     * 
     * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectCatalogImageDefinitionErrorDetailsPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogImageDefinitionErrorDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetProjectCatalogImageDefinitionErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogImageDefinitionErrorDetailsPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectCatalogImageDefinitionErrorDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets project catalog synchronization error details
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectCatalogSyncErrorDetails(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogSyncErrorDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetProjectCatalogSyncErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogSyncErrorDetailsArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectCatalogSyncErrorDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets project catalog synchronization error details
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectCatalogSyncErrorDetailsPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogSyncErrorDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetProjectCatalogSyncErrorDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectCatalogSyncErrorDetailsPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectCatalogSyncErrorDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a project environment type.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectEnvironmentType(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectEnvironmentTypeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetProjectEnvironmentTypeResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectEnvironmentTypeArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectEnvironmentType(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a project environment type.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectEnvironmentTypePlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectEnvironmentTypePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetProjectEnvironmentTypeResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectEnvironmentTypePlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectEnvironmentTypePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets applicable inherited settings for this project.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectInheritedSettings(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectInheritedSettingsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetProjectInheritedSettingsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectInheritedSettingsArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectInheritedSettings(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets applicable inherited settings for this project.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectInheritedSettingsPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectInheritedSettingsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetProjectInheritedSettingsResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectInheritedSettingsPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectInheritedSettingsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a specific project policy.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectPolicy(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetProjectPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectPolicyArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a specific project policy.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectPolicyPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetProjectPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetProjectPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetProjectPolicyPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getProjectPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a schedule resource.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchedule(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetScheduleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.GetScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetScheduleArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getSchedule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a schedule resource.
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchedulePlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GetSchedulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.GetScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GetSchedulePlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.getSchedulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists SKUs available to the project
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSkusByProject(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.ListSkusByProjectArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devcenter.outputs.ListSkusByProjectResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.ListSkusByProjectArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.listSkusByProject(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists SKUs available to the project
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSkusByProjectPlain(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.ListSkusByProjectPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devcenter.outputs.ListSkusByProjectResult] =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.ListSkusByProjectPlainArgs.builder
      com.pulumi.azurenative.devcenter.DevcenterFunctions.listSkusByProjectPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Represents a devcenter encryption set resource.
   * 
   * Uses Azure REST API version 2024-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-05-01-preview.
   * 
   * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:devcenter:EncryptionSet EncryptionWestUs /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.DevCenter/devcenters/{devCenterName}/encryptionSets/{encryptionSetName}
   * ```
   */
  inline def EncryptionSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.EncryptionSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devcenter.EncryptionSetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devcenter.EncryptionSet(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents an environment type.
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EnvironmentType(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.EnvironmentTypeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devcenter.EnvironmentTypeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devcenter.EnvironmentType(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a gallery.
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Gallery(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.GalleryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.devcenter.GalleryArgs.builder
    com.pulumi.azurenative.devcenter.Gallery(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Network related settings
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NetworkConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.NetworkConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devcenter.NetworkConnectionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devcenter.NetworkConnection(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a devcenter plan resource.
   * 
   * Uses Azure REST API version 2024-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-05-01-preview.
   * 
   * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Plan(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.PlanArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devcenter.PlanArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devcenter.Plan(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a devcenter plan member resource.
   * 
   * Uses Azure REST API version 2024-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-05-01-preview.
   * 
   * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PlanMember(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.PlanMemberArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devcenter.PlanMemberArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devcenter.PlanMember(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A pool of Virtual Machines.
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Pool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.PoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devcenter.PoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devcenter.Pool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a project resource.
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Project(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.ProjectArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devcenter.ProjectArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devcenter.Project(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a catalog.
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2024-02-01.
   * 
   * Other available API versions: 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ProjectCatalog(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.ProjectCatalogArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devcenter.ProjectCatalogArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devcenter.ProjectCatalog(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents an environment type.
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:devcenter:ProjectEnvironmentType DevTest /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.DevCenter/projects/{projectName}/environmentTypes/{environmentTypeName}
   * ```
   */
  inline def ProjectEnvironmentType(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.ProjectEnvironmentTypeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devcenter.ProjectEnvironmentTypeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devcenter.ProjectEnvironmentType(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents an project policy resource.
   * 
   * Uses Azure REST API version 2024-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-10-01-preview.
   * 
   * Other available API versions: 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ProjectPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.ProjectPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.devcenter.ProjectPolicyArgs.builder
    com.pulumi.azurenative.devcenter.ProjectPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Schedule to execute a task.
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2023-04-01.
   * 
   * Other available API versions: 2023-04-01, 2023-08-01-preview, 2023-10-01-preview, 2024-05-01-preview, 2024-06-01-preview, 2024-07-01-preview, 2024-08-01-preview, 2024-10-01-preview, 2025-02-01, 2025-04-01-preview, 2025-07-01-preview, 2025-10-01-preview, 2026-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native devcenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Schedule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devcenter.ScheduleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devcenter.ScheduleArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devcenter.Schedule(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
