package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object automanage:
  object AutomanageFunctions:
    /**
     * Get information about a configuration profile
     * 
     * Uses Azure REST API version 2022-05-04.
     * 
     * Other available API versions: 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationProfile(args: Endofunction[com.pulumi.azurenative.automanage.inputs.GetConfigurationProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automanage.outputs.GetConfigurationProfileResult] =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.GetConfigurationProfileArgs.builder
      com.pulumi.azurenative.automanage.AutomanageFunctions.getConfigurationProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about a configuration profile
     * 
     * Uses Azure REST API version 2022-05-04.
     * 
     * Other available API versions: 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationProfilePlain(args: Endofunction[com.pulumi.azurenative.automanage.inputs.GetConfigurationProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automanage.outputs.GetConfigurationProfileResult] =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.GetConfigurationProfilePlainArgs.builder
      com.pulumi.azurenative.automanage.AutomanageFunctions.getConfigurationProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get information about a configuration profile assignment
     * 
     * Uses Azure REST API version 2022-05-04.
     * 
     * Other available API versions: 2020-06-30-preview, 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationProfileAssignment(args: Endofunction[com.pulumi.azurenative.automanage.inputs.GetConfigurationProfileAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automanage.outputs.GetConfigurationProfileAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.GetConfigurationProfileAssignmentArgs.builder
      com.pulumi.azurenative.automanage.AutomanageFunctions.getConfigurationProfileAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about a configuration profile assignment
     * 
     * Uses Azure REST API version 2022-05-04.
     * 
     * Other available API versions: 2020-06-30-preview, 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationProfileAssignmentPlain(args: Endofunction[com.pulumi.azurenative.automanage.inputs.GetConfigurationProfileAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automanage.outputs.GetConfigurationProfileAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.GetConfigurationProfileAssignmentPlainArgs.builder
      com.pulumi.azurenative.automanage.AutomanageFunctions.getConfigurationProfileAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get information about a configuration profile assignment
     * 
     * Uses Azure REST API version 2022-05-04.
     * 
     * Other available API versions: 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationProfileHCIAssignment(args: Endofunction[com.pulumi.azurenative.automanage.inputs.GetConfigurationProfileHCIAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automanage.outputs.GetConfigurationProfileHCIAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.GetConfigurationProfileHCIAssignmentArgs.builder
      com.pulumi.azurenative.automanage.AutomanageFunctions.getConfigurationProfileHCIAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about a configuration profile assignment
     * 
     * Uses Azure REST API version 2022-05-04.
     * 
     * Other available API versions: 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationProfileHCIAssignmentPlain(args: Endofunction[com.pulumi.azurenative.automanage.inputs.GetConfigurationProfileHCIAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automanage.outputs.GetConfigurationProfileHCIAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.GetConfigurationProfileHCIAssignmentPlainArgs.builder
      com.pulumi.azurenative.automanage.AutomanageFunctions.getConfigurationProfileHCIAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get information about a configuration profile assignment
     * 
     * Uses Azure REST API version 2022-05-04.
     * 
     * Other available API versions: 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationProfileHCRPAssignment(args: Endofunction[com.pulumi.azurenative.automanage.inputs.GetConfigurationProfileHCRPAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automanage.outputs.GetConfigurationProfileHCRPAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.GetConfigurationProfileHCRPAssignmentArgs.builder
      com.pulumi.azurenative.automanage.AutomanageFunctions.getConfigurationProfileHCRPAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about a configuration profile assignment
     * 
     * Uses Azure REST API version 2022-05-04.
     * 
     * Other available API versions: 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationProfileHCRPAssignmentPlain(args: Endofunction[com.pulumi.azurenative.automanage.inputs.GetConfigurationProfileHCRPAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automanage.outputs.GetConfigurationProfileHCRPAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.GetConfigurationProfileHCRPAssignmentPlainArgs.builder
      com.pulumi.azurenative.automanage.AutomanageFunctions.getConfigurationProfileHCRPAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get information about a configuration profile version
     * 
     * Uses Azure REST API version 2022-05-04.
     * 
     * Other available API versions: 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationProfilesVersion(args: Endofunction[com.pulumi.azurenative.automanage.inputs.GetConfigurationProfilesVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.automanage.outputs.GetConfigurationProfilesVersionResult] =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.GetConfigurationProfilesVersionArgs.builder
      com.pulumi.azurenative.automanage.AutomanageFunctions.getConfigurationProfilesVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about a configuration profile version
     * 
     * Uses Azure REST API version 2022-05-04.
     * 
     * Other available API versions: 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationProfilesVersionPlain(args: Endofunction[com.pulumi.azurenative.automanage.inputs.GetConfigurationProfilesVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.automanage.outputs.GetConfigurationProfilesVersionResult] =
      val argsBuilder = com.pulumi.azurenative.automanage.inputs.GetConfigurationProfilesVersionPlainArgs.builder
      com.pulumi.azurenative.automanage.AutomanageFunctions.getConfigurationProfilesVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Definition of the configuration profile.
   * 
   * Uses Azure REST API version 2022-05-04. In version 2.x of the Azure Native provider, it used API version 2022-05-04.
   * 
   * Other available API versions: 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigurationProfile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automanage.ConfigurationProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automanage.ConfigurationProfileArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.automanage.ConfigurationProfile(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Configuration profile assignment is an association between a VM and automanage profile configuration.
   * 
   * Uses Azure REST API version 2022-05-04. In version 2.x of the Azure Native provider, it used API version 2022-05-04.
   * 
   * Other available API versions: 2020-06-30-preview, 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigurationProfileAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automanage.ConfigurationProfileAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.automanage.ConfigurationProfileAssignmentArgs.builder
    com.pulumi.azurenative.automanage.ConfigurationProfileAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Configuration profile assignment is an association between a VM and automanage profile configuration.
   * 
   * Uses Azure REST API version 2022-05-04. In version 2.x of the Azure Native provider, it used API version 2022-05-04.
   * 
   * Other available API versions: 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigurationProfileHCIAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automanage.ConfigurationProfileHCIAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.automanage.ConfigurationProfileHCIAssignmentArgs.builder
    com.pulumi.azurenative.automanage.ConfigurationProfileHCIAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Configuration profile assignment is an association between a VM and automanage profile configuration.
   * 
   * Uses Azure REST API version 2022-05-04. In version 2.x of the Azure Native provider, it used API version 2022-05-04.
   * 
   * Other available API versions: 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigurationProfileHCRPAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automanage.ConfigurationProfileHCRPAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.automanage.ConfigurationProfileHCRPAssignmentArgs.builder
    com.pulumi.azurenative.automanage.ConfigurationProfileHCRPAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the configuration profile.
   * 
   * Uses Azure REST API version 2022-05-04. In version 2.x of the Azure Native provider, it used API version 2022-05-04.
   * 
   * Other available API versions: 2021-04-30-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native automanage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigurationProfilesVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.automanage.ConfigurationProfilesVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.automanage.ConfigurationProfilesVersionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.automanage.ConfigurationProfilesVersion(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
