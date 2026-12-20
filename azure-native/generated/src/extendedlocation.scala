package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object extendedlocation:
  /**
   * Custom Locations definition.
   * 
   * Uses Azure REST API version 2021-08-31-preview. In version 2.x of the Azure Native provider, it used API version 2021-08-15.
   * 
   * Other available API versions: 2021-08-15, 2024-09-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native extendedlocation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CustomLocation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.extendedlocation.CustomLocationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.extendedlocation.CustomLocationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.extendedlocation.CustomLocation(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ExtendedlocationFunctions:
    /**
     * Gets the details of the customLocation with a specified resource group and name.
     * 
     * Uses Azure REST API version 2021-08-31-preview.
     * 
     * Other available API versions: 2021-08-15, 2024-09-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native extendedlocation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomLocation(args: Endofunction[com.pulumi.azurenative.extendedlocation.inputs.GetCustomLocationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.extendedlocation.outputs.GetCustomLocationResult] =
      val argsBuilder = com.pulumi.azurenative.extendedlocation.inputs.GetCustomLocationArgs.builder
      com.pulumi.azurenative.extendedlocation.ExtendedlocationFunctions.getCustomLocation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the customLocation with a specified resource group and name.
     * 
     * Uses Azure REST API version 2021-08-31-preview.
     * 
     * Other available API versions: 2021-08-15, 2024-09-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native extendedlocation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomLocationPlain(args: Endofunction[com.pulumi.azurenative.extendedlocation.inputs.GetCustomLocationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.extendedlocation.outputs.GetCustomLocationResult] =
      val argsBuilder = com.pulumi.azurenative.extendedlocation.inputs.GetCustomLocationPlainArgs.builder
      com.pulumi.azurenative.extendedlocation.ExtendedlocationFunctions.getCustomLocationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the resourceSyncRule with a specified resource group, subscription id Custom Location resource name and Resource Sync Rule name.
     * 
     * Uses Azure REST API version 2021-08-31-preview.
     * 
     * Other available API versions: 2024-09-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native extendedlocation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getResourceSyncRule(args: Endofunction[com.pulumi.azurenative.extendedlocation.inputs.GetResourceSyncRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.extendedlocation.outputs.GetResourceSyncRuleResult] =
      val argsBuilder = com.pulumi.azurenative.extendedlocation.inputs.GetResourceSyncRuleArgs.builder
      com.pulumi.azurenative.extendedlocation.ExtendedlocationFunctions.getResourceSyncRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the resourceSyncRule with a specified resource group, subscription id Custom Location resource name and Resource Sync Rule name.
     * 
     * Uses Azure REST API version 2021-08-31-preview.
     * 
     * Other available API versions: 2024-09-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native extendedlocation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getResourceSyncRulePlain(args: Endofunction[com.pulumi.azurenative.extendedlocation.inputs.GetResourceSyncRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.extendedlocation.outputs.GetResourceSyncRuleResult] =
      val argsBuilder = com.pulumi.azurenative.extendedlocation.inputs.GetResourceSyncRulePlainArgs.builder
      com.pulumi.azurenative.extendedlocation.ExtendedlocationFunctions.getResourceSyncRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Resource Sync Rules definition.
   * 
   * Uses Azure REST API version 2021-08-31-preview. In version 2.x of the Azure Native provider, it used API version 2021-08-31-preview.
   * 
   * Other available API versions: 2024-09-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native extendedlocation [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ResourceSyncRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.extendedlocation.ResourceSyncRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.extendedlocation.ResourceSyncRuleArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.extendedlocation.ResourceSyncRule(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
