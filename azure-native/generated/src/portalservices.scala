package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object portalservices:
  /**
   * The copilot settings tenant resource definition.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2024-04-01-preview.
   * 
   * Other available API versions: 2024-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native portalservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CopilotSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.portalservices.CopilotSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.portalservices.CopilotSettingArgs.builder
    com.pulumi.azurenative.portalservices.CopilotSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object PortalservicesFunctions:
    /**
     * Get a CopilotSettingsResource
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2024-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native portalservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCopilotSetting(args: Endofunction[com.pulumi.azurenative.portalservices.inputs.GetCopilotSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.portalservices.outputs.GetCopilotSettingResult] =
      val argsBuilder = com.pulumi.azurenative.portalservices.inputs.GetCopilotSettingArgs.builder
      com.pulumi.azurenative.portalservices.PortalservicesFunctions.getCopilotSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CopilotSettingsResource
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2024-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native portalservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCopilotSettingPlain(args: Endofunction[com.pulumi.azurenative.portalservices.inputs.GetCopilotSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.portalservices.outputs.GetCopilotSettingResult] =
      val argsBuilder = com.pulumi.azurenative.portalservices.inputs.GetCopilotSettingPlainArgs.builder
      com.pulumi.azurenative.portalservices.PortalservicesFunctions.getCopilotSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
