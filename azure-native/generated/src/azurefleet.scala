package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object azurefleet:
  object AzurefleetFunctions:
    /**
     * Get a Fleet
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-05-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurefleet [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFleet(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.GetFleetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azurefleet.outputs.GetFleetResult] =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.GetFleetArgs.builder
      com.pulumi.azurenative.azurefleet.AzurefleetFunctions.getFleet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Fleet
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-05-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurefleet [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFleetPlain(args: Endofunction[com.pulumi.azurenative.azurefleet.inputs.GetFleetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azurefleet.outputs.GetFleetResult] =
      val argsBuilder = com.pulumi.azurenative.azurefleet.inputs.GetFleetPlainArgs.builder
      com.pulumi.azurenative.azurefleet.AzurefleetFunctions.getFleetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * An Compute Fleet resource
   * 
   * Uses Azure REST API version 2024-11-01. In version 2.x of the Azure Native provider, it used API version 2024-05-01-preview.
   * 
   * Other available API versions: 2024-05-01-preview, 2026-04-01-preview, 2026-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azurefleet [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Fleet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azurefleet.FleetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azurefleet.FleetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azurefleet.Fleet(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
