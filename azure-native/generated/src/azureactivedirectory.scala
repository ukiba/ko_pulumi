package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object azureactivedirectory:
  object AzureactivedirectoryFunctions:
    /**
     * Get the Azure AD B2C tenant resource.
     * 
     * Uses Azure REST API version 2023-05-17-preview.
     * 
     * Other available API versions: 2021-04-01, 2023-01-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureactivedirectory [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getB2CTenant(args: Endofunction[com.pulumi.azurenative.azureactivedirectory.inputs.GetB2CTenantArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azureactivedirectory.outputs.GetB2CTenantResult] =
      val argsBuilder = com.pulumi.azurenative.azureactivedirectory.inputs.GetB2CTenantArgs.builder
      com.pulumi.azurenative.azureactivedirectory.AzureactivedirectoryFunctions.getB2CTenant(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Azure AD B2C tenant resource.
     * 
     * Uses Azure REST API version 2023-05-17-preview.
     * 
     * Other available API versions: 2021-04-01, 2023-01-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureactivedirectory [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getB2CTenantPlain(args: Endofunction[com.pulumi.azurenative.azureactivedirectory.inputs.GetB2CTenantPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azureactivedirectory.outputs.GetB2CTenantResult] =
      val argsBuilder = com.pulumi.azurenative.azureactivedirectory.inputs.GetB2CTenantPlainArgs.builder
      com.pulumi.azurenative.azureactivedirectory.AzureactivedirectoryFunctions.getB2CTenantPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Azure AD for customers tenant resource.
     * 
     * Uses Azure REST API version 2023-05-17-preview.
     */
    inline def getCIAMTenant(args: Endofunction[com.pulumi.azurenative.azureactivedirectory.inputs.GetCIAMTenantArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azureactivedirectory.outputs.GetCIAMTenantResult] =
      val argsBuilder = com.pulumi.azurenative.azureactivedirectory.inputs.GetCIAMTenantArgs.builder
      com.pulumi.azurenative.azureactivedirectory.AzureactivedirectoryFunctions.getCIAMTenant(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Azure AD for customers tenant resource.
     * 
     * Uses Azure REST API version 2023-05-17-preview.
     */
    inline def getCIAMTenantPlain(args: Endofunction[com.pulumi.azurenative.azureactivedirectory.inputs.GetCIAMTenantPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azureactivedirectory.outputs.GetCIAMTenantResult] =
      val argsBuilder = com.pulumi.azurenative.azureactivedirectory.inputs.GetCIAMTenantPlainArgs.builder
      com.pulumi.azurenative.azureactivedirectory.AzureactivedirectoryFunctions.getCIAMTenantPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Guest Usages resource for the Microsoft.AzureActiveDirectory resource provider
     * 
     * Uses Azure REST API version 2023-05-17-preview.
     * 
     * Other available API versions: 2021-04-01, 2023-01-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureactivedirectory [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestUsage(args: Endofunction[com.pulumi.azurenative.azureactivedirectory.inputs.GetGuestUsageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azureactivedirectory.outputs.GetGuestUsageResult] =
      val argsBuilder = com.pulumi.azurenative.azureactivedirectory.inputs.GetGuestUsageArgs.builder
      com.pulumi.azurenative.azureactivedirectory.AzureactivedirectoryFunctions.getGuestUsage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Guest Usages resource for the Microsoft.AzureActiveDirectory resource provider
     * 
     * Uses Azure REST API version 2023-05-17-preview.
     * 
     * Other available API versions: 2021-04-01, 2023-01-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureactivedirectory [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestUsagePlain(args: Endofunction[com.pulumi.azurenative.azureactivedirectory.inputs.GetGuestUsagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azureactivedirectory.outputs.GetGuestUsageResult] =
      val argsBuilder = com.pulumi.azurenative.azureactivedirectory.inputs.GetGuestUsagePlainArgs.builder
      com.pulumi.azurenative.azureactivedirectory.AzureactivedirectoryFunctions.getGuestUsagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Uses Azure REST API version 2023-05-17-preview. In version 2.x of the Azure Native provider, it used API version 2021-04-01.
   * 
   * Other available API versions: 2021-04-01, 2023-01-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureactivedirectory [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def B2CTenant(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azureactivedirectory.B2CTenantArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azureactivedirectory.B2CTenantArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azureactivedirectory.B2CTenant(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Azure AD for customers resource.
   * 
   * Uses Azure REST API version 2023-05-17-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-17-preview.
   */
  inline def CIAMTenant(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azureactivedirectory.CIAMTenantArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azureactivedirectory.CIAMTenantArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azureactivedirectory.CIAMTenant(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Guest Usages Resource
   * 
   * Uses Azure REST API version 2023-05-17-preview. In version 2.x of the Azure Native provider, it used API version 2021-04-01.
   * 
   * Other available API versions: 2021-04-01, 2023-01-18-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azureactivedirectory [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GuestUsage(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azureactivedirectory.GuestUsageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azureactivedirectory.GuestUsageArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azureactivedirectory.GuestUsage(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
