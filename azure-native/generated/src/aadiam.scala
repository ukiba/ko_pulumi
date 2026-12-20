package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object aadiam:
  object AadiamFunctions:
    /**
     * Gets the active diagnostic setting for AadIam.
     * 
     * Uses Azure REST API version 2017-04-01.
     */
    inline def getDiagnosticSetting(args: Endofunction[com.pulumi.azurenative.aadiam.inputs.GetDiagnosticSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.aadiam.outputs.GetDiagnosticSettingResult] =
      val argsBuilder = com.pulumi.azurenative.aadiam.inputs.GetDiagnosticSettingArgs.builder
      com.pulumi.azurenative.aadiam.AadiamFunctions.getDiagnosticSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the active diagnostic setting for AadIam.
     * 
     * Uses Azure REST API version 2017-04-01.
     */
    inline def getDiagnosticSettingPlain(args: Endofunction[com.pulumi.azurenative.aadiam.inputs.GetDiagnosticSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.aadiam.outputs.GetDiagnosticSettingResult] =
      val argsBuilder = com.pulumi.azurenative.aadiam.inputs.GetDiagnosticSettingPlainArgs.builder
      com.pulumi.azurenative.aadiam.AadiamFunctions.getDiagnosticSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The diagnostic setting resource.
   * 
   * Uses Azure REST API version 2017-04-01. In version 2.x of the Azure Native provider, it used API version 2017-04-01.
   */
  inline def DiagnosticSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.aadiam.DiagnosticSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.aadiam.DiagnosticSettingArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.aadiam.DiagnosticSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
