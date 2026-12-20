package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object cloudhealth:
  /**
   * An authentication setting in a health model
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AuthenticationSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudhealth.AuthenticationSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cloudhealth.AuthenticationSettingArgs.builder
    com.pulumi.azurenative.cloudhealth.AuthenticationSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object CloudhealthFunctions:
    /**
     * Get a AuthenticationSetting
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAuthenticationSetting(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetAuthenticationSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudhealth.outputs.GetAuthenticationSettingResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetAuthenticationSettingArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getAuthenticationSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AuthenticationSetting
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAuthenticationSettingPlain(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetAuthenticationSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudhealth.outputs.GetAuthenticationSettingResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetAuthenticationSettingPlainArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getAuthenticationSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DiscoveryRule
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDiscoveryRule(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetDiscoveryRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudhealth.outputs.GetDiscoveryRuleResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetDiscoveryRuleArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getDiscoveryRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DiscoveryRule
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDiscoveryRulePlain(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetDiscoveryRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudhealth.outputs.GetDiscoveryRuleResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetDiscoveryRulePlainArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getDiscoveryRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Entity
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEntity(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetEntityArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudhealth.outputs.GetEntityResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetEntityArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getEntity(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Entity
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEntityPlain(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetEntityPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudhealth.outputs.GetEntityResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetEntityPlainArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getEntityPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the health state transition history for an entity
     * 
     * Uses Azure REST API version 2026-01-01-preview.
     * 
     * Other available API versions: 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEntityHistory(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetEntityHistoryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudhealth.outputs.GetEntityHistoryResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetEntityHistoryArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getEntityHistory(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the health state transition history for an entity
     * 
     * Uses Azure REST API version 2026-01-01-preview.
     * 
     * Other available API versions: 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEntityHistoryPlain(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetEntityHistoryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudhealth.outputs.GetEntityHistoryResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetEntityHistoryPlainArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getEntityHistoryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve the time series history for a signal on an entity
     * 
     * Uses Azure REST API version 2026-01-01-preview.
     * 
     * Other available API versions: 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEntitySignalHistory(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetEntitySignalHistoryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudhealth.outputs.GetEntitySignalHistoryResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetEntitySignalHistoryArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getEntitySignalHistory(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve the time series history for a signal on an entity
     * 
     * Uses Azure REST API version 2026-01-01-preview.
     * 
     * Other available API versions: 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEntitySignalHistoryPlain(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetEntitySignalHistoryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudhealth.outputs.GetEntitySignalHistoryResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetEntitySignalHistoryPlainArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getEntitySignalHistoryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a HealthModel
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHealthModel(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetHealthModelArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudhealth.outputs.GetHealthModelResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetHealthModelArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getHealthModel(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a HealthModel
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHealthModelPlain(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetHealthModelPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudhealth.outputs.GetHealthModelResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetHealthModelPlainArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getHealthModelPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Relationship
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRelationship(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetRelationshipArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudhealth.outputs.GetRelationshipResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetRelationshipArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getRelationship(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Relationship
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRelationshipPlain(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetRelationshipPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudhealth.outputs.GetRelationshipResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetRelationshipPlainArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getRelationshipPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SignalDefinition
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSignalDefinition(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetSignalDefinitionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudhealth.outputs.GetSignalDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetSignalDefinitionArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getSignalDefinition(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SignalDefinition
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSignalDefinitionPlain(args: Endofunction[com.pulumi.azurenative.cloudhealth.inputs.GetSignalDefinitionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudhealth.outputs.GetSignalDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.cloudhealth.inputs.GetSignalDefinitionPlainArgs.builder
      com.pulumi.azurenative.cloudhealth.CloudhealthFunctions.getSignalDefinitionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A discovery rule which automatically finds entities and relationships in a health model based on an Azure Resource Graph query
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DiscoveryRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudhealth.DiscoveryRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cloudhealth.DiscoveryRuleArgs.builder
    com.pulumi.azurenative.cloudhealth.DiscoveryRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An entity (aka node) of a health model
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Entity(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudhealth.EntityArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cloudhealth.EntityArgs.builder
    com.pulumi.azurenative.cloudhealth.Entity(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A HealthModel resource
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:cloudhealth:HealthModel model1 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.CloudHealth/healthmodels/{healthModelName}
   * ```
   */
  inline def HealthModel(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudhealth.HealthModelArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cloudhealth.HealthModelArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cloudhealth.HealthModel(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A relationship (aka edge) between two entities in a health model
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Relationship(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudhealth.RelationshipArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cloudhealth.RelationshipArgs.builder
    com.pulumi.azurenative.cloudhealth.Relationship(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A signal definition in a health model
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2026-01-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudhealth [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SignalDefinition(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudhealth.SignalDefinitionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cloudhealth.SignalDefinitionArgs.builder
    com.pulumi.azurenative.cloudhealth.SignalDefinition(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
