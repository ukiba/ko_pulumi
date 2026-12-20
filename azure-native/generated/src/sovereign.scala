package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object sovereign:
  /**
   * The Landing zone account resource type. A Landing zone account is the container for configuring, deploying and managing multiple landing zones.
   * 
   * Uses Azure REST API version 2025-02-27-preview. In version 2.x of the Azure Native provider, it used API version 2025-02-27-preview.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:sovereign:LandingZoneAccountOperation lza-RemApiExample /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Sovereign/landingZoneAccounts/{landingZoneAccountName}
   * ```
   */
  inline def LandingZoneAccountOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.sovereign.LandingZoneAccountOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.sovereign.LandingZoneAccountOperationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.sovereign.LandingZoneAccountOperation(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2025-02-27-preview. In version 2.x of the Azure Native provider, it used API version 2025-02-27-preview.
   */
  inline def LandingZoneConfigurationOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.sovereign.LandingZoneConfigurationOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.sovereign.LandingZoneConfigurationOperationArgs.builder
    com.pulumi.azurenative.sovereign.LandingZoneConfigurationOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Landing zone registration resource type.
   * 
   * Uses Azure REST API version 2025-02-27-preview. In version 2.x of the Azure Native provider, it used API version 2025-02-27-preview.
   */
  inline def LandingZoneRegistrationOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.sovereign.LandingZoneRegistrationOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.sovereign.LandingZoneRegistrationOperationArgs.builder
    com.pulumi.azurenative.sovereign.LandingZoneRegistrationOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object SovereignFunctions:
    /**
     * Get a landing zone account.
     * 
     * Uses Azure REST API version 2025-02-27-preview.
     */
    inline def getLandingZoneAccountOperation(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.GetLandingZoneAccountOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.sovereign.outputs.GetLandingZoneAccountOperationResult] =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.GetLandingZoneAccountOperationArgs.builder
      com.pulumi.azurenative.sovereign.SovereignFunctions.getLandingZoneAccountOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a landing zone account.
     * 
     * Uses Azure REST API version 2025-02-27-preview.
     */
    inline def getLandingZoneAccountOperationPlain(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.GetLandingZoneAccountOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.sovereign.outputs.GetLandingZoneAccountOperationResult] =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.GetLandingZoneAccountOperationPlainArgs.builder
      com.pulumi.azurenative.sovereign.SovereignFunctions.getLandingZoneAccountOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a landing zone configuration.
     * 
     * Uses Azure REST API version 2025-02-27-preview.
     */
    inline def getLandingZoneConfigurationOperation(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.GetLandingZoneConfigurationOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.sovereign.outputs.GetLandingZoneConfigurationOperationResult] =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.GetLandingZoneConfigurationOperationArgs.builder
      com.pulumi.azurenative.sovereign.SovereignFunctions.getLandingZoneConfigurationOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a landing zone configuration.
     * 
     * Uses Azure REST API version 2025-02-27-preview.
     */
    inline def getLandingZoneConfigurationOperationPlain(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.GetLandingZoneConfigurationOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.sovereign.outputs.GetLandingZoneConfigurationOperationResult] =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.GetLandingZoneConfigurationOperationPlainArgs.builder
      com.pulumi.azurenative.sovereign.SovereignFunctions.getLandingZoneConfigurationOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a landing zone registration.
     * 
     * Uses Azure REST API version 2025-02-27-preview.
     */
    inline def getLandingZoneRegistrationOperation(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.GetLandingZoneRegistrationOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.sovereign.outputs.GetLandingZoneRegistrationOperationResult] =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.GetLandingZoneRegistrationOperationArgs.builder
      com.pulumi.azurenative.sovereign.SovereignFunctions.getLandingZoneRegistrationOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a landing zone registration.
     * 
     * Uses Azure REST API version 2025-02-27-preview.
     */
    inline def getLandingZoneRegistrationOperationPlain(args: Endofunction[com.pulumi.azurenative.sovereign.inputs.GetLandingZoneRegistrationOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.sovereign.outputs.GetLandingZoneRegistrationOperationResult] =
      val argsBuilder = com.pulumi.azurenative.sovereign.inputs.GetLandingZoneRegistrationOperationPlainArgs.builder
      com.pulumi.azurenative.sovereign.SovereignFunctions.getLandingZoneRegistrationOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
