package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object testbase:
  /** Uses Azure REST API version 2023-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-11-01-preview. */
  inline def ActionRequest(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.testbase.ActionRequestArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.testbase.ActionRequestArgs.builder
    com.pulumi.azurenative.testbase.ActionRequest(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The test base credential resource.
   * 
   * Uses Azure REST API version 2023-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-11-01-preview.
   */
  inline def Credential(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.testbase.CredentialArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.testbase.CredentialArgs.builder
    com.pulumi.azurenative.testbase.Credential(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The test base custom image resource.
   * 
   * Uses Azure REST API version 2023-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-11-01-preview.
   */
  inline def CustomImage(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.testbase.CustomImageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.testbase.CustomImageArgs.builder
    com.pulumi.azurenative.testbase.CustomImage(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Customer Notification Event resource.
   * 
   * Uses Azure REST API version 2023-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-04-01-preview.
   * 
   * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CustomerEvent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.testbase.CustomerEventArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.testbase.CustomerEventArgs.builder
    com.pulumi.azurenative.testbase.CustomerEvent(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Test Base Draft Package resource.
   * 
   * Uses Azure REST API version 2023-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-11-01-preview.
   */
  inline def DraftPackage(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.testbase.DraftPackageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.testbase.DraftPackageArgs.builder
    com.pulumi.azurenative.testbase.DraftPackage(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A favorite process identifier.
   * 
   * Uses Azure REST API version 2023-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-04-01-preview.
   * 
   * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FavoriteProcess(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.testbase.FavoriteProcessArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.testbase.FavoriteProcessArgs.builder
    com.pulumi.azurenative.testbase.FavoriteProcess(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The test base image definition resource.
   * 
   * Uses Azure REST API version 2023-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-11-01-preview.
   */
  inline def ImageDefinition(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.testbase.ImageDefinitionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.testbase.ImageDefinitionArgs.builder
    com.pulumi.azurenative.testbase.ImageDefinition(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Test Base Package resource.
   * 
   * Uses Azure REST API version 2023-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-04-01-preview.
   * 
   * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Package(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.testbase.PackageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.testbase.PackageArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.testbase.Package(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Test Base Account resource.
   * 
   * Uses Azure REST API version 2023-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-04-01-preview.
   * 
   * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TestBaseAccount(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.testbase.TestBaseAccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.testbase.TestBaseAccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.testbase.TestBaseAccount(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object TestbaseFunctions:
    /**
     * Get the action request under the specified test base account.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     */
    inline def getActionRequest(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetActionRequestArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetActionRequestResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetActionRequestArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getActionRequest(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the action request under the specified test base account.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     */
    inline def getActionRequestPlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetActionRequestPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetActionRequestResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetActionRequestPlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getActionRequestPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBillingHubServiceFreeHourBalance(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetBillingHubServiceFreeHourBalanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetBillingHubServiceFreeHourBalanceResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetBillingHubServiceFreeHourBalanceArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getBillingHubServiceFreeHourBalance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBillingHubServiceFreeHourBalancePlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetBillingHubServiceFreeHourBalancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetBillingHubServiceFreeHourBalanceResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetBillingHubServiceFreeHourBalancePlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getBillingHubServiceFreeHourBalancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBillingHubServiceUsage(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetBillingHubServiceUsageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetBillingHubServiceUsageResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetBillingHubServiceUsageArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getBillingHubServiceUsage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBillingHubServiceUsagePlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetBillingHubServiceUsagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetBillingHubServiceUsageResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetBillingHubServiceUsagePlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getBillingHubServiceUsagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a test base credential Resource
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     */
    inline def getCredential(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetCredentialArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetCredentialArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getCredential(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a test base credential Resource
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     */
    inline def getCredentialPlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetCredentialPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetCredentialPlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getCredentialPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a test base custom image.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     */
    inline def getCustomImage(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetCustomImageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetCustomImageResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetCustomImageArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getCustomImage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a test base custom image.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     */
    inline def getCustomImagePlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetCustomImagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetCustomImageResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetCustomImagePlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getCustomImagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Test Base CustomerEvent.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomerEvent(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetCustomerEventArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetCustomerEventResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetCustomerEventArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getCustomerEvent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Test Base CustomerEvent.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomerEventPlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetCustomerEventPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetCustomerEventResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetCustomerEventPlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getCustomerEventPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Test Base Draft Package.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     */
    inline def getDraftPackage(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetDraftPackageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetDraftPackageResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetDraftPackageArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getDraftPackage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Test Base Draft Package.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     */
    inline def getDraftPackagePlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetDraftPackagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetDraftPackageResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetDraftPackagePlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getDraftPackagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets draft package path and temp working path with SAS.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     */
    inline def getDraftPackagePath(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetDraftPackagePathArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetDraftPackagePathResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetDraftPackagePathArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getDraftPackagePath(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets draft package path and temp working path with SAS.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     */
    inline def getDraftPackagePathPlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetDraftPackagePathPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetDraftPackagePathResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetDraftPackagePathPlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getDraftPackagePathPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a favorite process for a Test Base Package.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFavoriteProcess(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetFavoriteProcessArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetFavoriteProcessResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetFavoriteProcessArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getFavoriteProcess(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a favorite process for a Test Base Package.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFavoriteProcessPlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetFavoriteProcessPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetFavoriteProcessResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetFavoriteProcessPlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getFavoriteProcessPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get image properties under the image definition name created by test base custom image which derived from &#39;VHD&#39; source.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     */
    inline def getImageDefinition(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetImageDefinitionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetImageDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetImageDefinitionArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getImageDefinition(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get image properties under the image definition name created by test base custom image which derived from &#39;VHD&#39; source.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     */
    inline def getImageDefinitionPlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetImageDefinitionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetImageDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetImageDefinitionPlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getImageDefinitionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Test Base Package.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPackage(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetPackageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetPackageResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetPackageArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getPackage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Test Base Package.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPackagePlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetPackagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetPackageResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetPackagePlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getPackagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the download URL of a package.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPackageDownloadURL(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetPackageDownloadURLArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetPackageDownloadURLResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetPackageDownloadURLArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getPackageDownloadURL(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the download URL of a package.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPackageDownloadURLPlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetPackageDownloadURLPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetPackageDownloadURLResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetPackageDownloadURLPlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getPackageDownloadURLPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Test Base Account.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTestBaseAccount(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetTestBaseAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetTestBaseAccountResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetTestBaseAccountArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getTestBaseAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Test Base Account.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTestBaseAccountPlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetTestBaseAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetTestBaseAccountResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetTestBaseAccountPlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getTestBaseAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the file upload URL of a Test Base Account.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTestBaseAccountFileUploadUrl(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetTestBaseAccountFileUploadUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetTestBaseAccountFileUploadUrlResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetTestBaseAccountFileUploadUrlArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getTestBaseAccountFileUploadUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the file upload URL of a Test Base Account.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTestBaseAccountFileUploadUrlPlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetTestBaseAccountFileUploadUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetTestBaseAccountFileUploadUrlResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetTestBaseAccountFileUploadUrlPlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getTestBaseAccountFileUploadUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the download URL of the test execution console log file.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTestResultConsoleLogDownloadURL(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetTestResultConsoleLogDownloadURLArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetTestResultConsoleLogDownloadURLResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetTestResultConsoleLogDownloadURLArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getTestResultConsoleLogDownloadURL(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the download URL of the test execution console log file.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTestResultConsoleLogDownloadURLPlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetTestResultConsoleLogDownloadURLPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetTestResultConsoleLogDownloadURLResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetTestResultConsoleLogDownloadURLPlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getTestResultConsoleLogDownloadURLPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the download URL of the test result.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTestResultDownloadURL(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetTestResultDownloadURLArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetTestResultDownloadURLResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetTestResultDownloadURLArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getTestResultDownloadURL(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the download URL of the test result.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTestResultDownloadURLPlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetTestResultDownloadURLPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetTestResultDownloadURLResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetTestResultDownloadURLPlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getTestResultDownloadURLPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the download URL of the test execution screen recording.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTestResultVideoDownloadURL(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetTestResultVideoDownloadURLArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.testbase.outputs.GetTestResultVideoDownloadURLResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetTestResultVideoDownloadURLArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getTestResultVideoDownloadURL(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the download URL of the test execution screen recording.
     * 
     * Uses Azure REST API version 2023-11-01-preview.
     * 
     * Other available API versions: 2022-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native testbase [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTestResultVideoDownloadURLPlain(args: Endofunction[com.pulumi.azurenative.testbase.inputs.GetTestResultVideoDownloadURLPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.testbase.outputs.GetTestResultVideoDownloadURLResult] =
      val argsBuilder = com.pulumi.azurenative.testbase.inputs.GetTestResultVideoDownloadURLPlainArgs.builder
      com.pulumi.azurenative.testbase.TestbaseFunctions.getTestResultVideoDownloadURLPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
