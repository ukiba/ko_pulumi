package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object cloudngfw:
  /**
   * GlobalRulestack Certificate Object
   * 
   * Uses Azure REST API version 2025-05-23. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CertificateObjectGlobalRulestack(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudngfw.CertificateObjectGlobalRulestackArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cloudngfw.CertificateObjectGlobalRulestackArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.cloudngfw.CertificateObjectGlobalRulestack(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * LocalRulestack Certificate Object
   * 
   * Uses Azure REST API version 2025-05-23. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CertificateObjectLocalRulestack(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudngfw.CertificateObjectLocalRulestackArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cloudngfw.CertificateObjectLocalRulestackArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.cloudngfw.CertificateObjectLocalRulestack(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object CloudngfwFunctions:
    /**
     * Get a CertificateObjectGlobalRulestackResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCertificateObjectGlobalRulestack(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetCertificateObjectGlobalRulestackArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetCertificateObjectGlobalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetCertificateObjectGlobalRulestackArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getCertificateObjectGlobalRulestack(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CertificateObjectGlobalRulestackResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCertificateObjectGlobalRulestackPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetCertificateObjectGlobalRulestackPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetCertificateObjectGlobalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetCertificateObjectGlobalRulestackPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getCertificateObjectGlobalRulestackPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a CertificateObjectLocalRulestackResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCertificateObjectLocalRulestack(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetCertificateObjectLocalRulestackArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetCertificateObjectLocalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetCertificateObjectLocalRulestackArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getCertificateObjectLocalRulestack(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CertificateObjectLocalRulestackResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCertificateObjectLocalRulestackPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetCertificateObjectLocalRulestackPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetCertificateObjectLocalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetCertificateObjectLocalRulestackPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getCertificateObjectLocalRulestackPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a FirewallResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirewall(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetFirewallArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetFirewallResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetFirewallArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getFirewall(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a FirewallResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirewallPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetFirewallPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetFirewallResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetFirewallPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getFirewallPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Global Rulestack associated with the Firewall
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirewallGlobalRulestack(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetFirewallGlobalRulestackArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetFirewallGlobalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetFirewallGlobalRulestackArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getFirewallGlobalRulestack(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Global Rulestack associated with the Firewall
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirewallGlobalRulestackPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetFirewallGlobalRulestackPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetFirewallGlobalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetFirewallGlobalRulestackPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getFirewallGlobalRulestackPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Log Profile for Firewall
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirewallLogProfile(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetFirewallLogProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetFirewallLogProfileResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetFirewallLogProfileArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getFirewallLogProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Log Profile for Firewall
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirewallLogProfilePlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetFirewallLogProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetFirewallLogProfileResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetFirewallLogProfilePlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getFirewallLogProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * support info for firewall.
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirewallSupportInfo(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetFirewallSupportInfoArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetFirewallSupportInfoResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetFirewallSupportInfoArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getFirewallSupportInfo(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * support info for firewall.
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirewallSupportInfoPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetFirewallSupportInfoPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetFirewallSupportInfoResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetFirewallSupportInfoPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getFirewallSupportInfoPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a FqdnListGlobalRulestackResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFqdnListGlobalRulestack(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetFqdnListGlobalRulestackArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetFqdnListGlobalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetFqdnListGlobalRulestackArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getFqdnListGlobalRulestack(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a FqdnListGlobalRulestackResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFqdnListGlobalRulestackPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetFqdnListGlobalRulestackPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetFqdnListGlobalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetFqdnListGlobalRulestackPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getFqdnListGlobalRulestackPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a FqdnListLocalRulestackResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFqdnListLocalRulestack(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetFqdnListLocalRulestackArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetFqdnListLocalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetFqdnListLocalRulestackArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getFqdnListLocalRulestack(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a FqdnListLocalRulestackResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFqdnListLocalRulestackPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetFqdnListLocalRulestackPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetFqdnListLocalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetFqdnListLocalRulestackPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getFqdnListLocalRulestackPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a GlobalRulestackResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGlobalRulestack(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetGlobalRulestackArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetGlobalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetGlobalRulestackArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getGlobalRulestack(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a GlobalRulestackResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGlobalRulestackPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetGlobalRulestackPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetGlobalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetGlobalRulestackPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getGlobalRulestackPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get changelog
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGlobalRulestackChangeLog(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetGlobalRulestackChangeLogArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetGlobalRulestackChangeLogResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetGlobalRulestackChangeLogArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getGlobalRulestackChangeLog(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get changelog
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGlobalRulestackChangeLogPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetGlobalRulestackChangeLogPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetGlobalRulestackChangeLogResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetGlobalRulestackChangeLogPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getGlobalRulestackChangeLogPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a LocalRulesResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLocalRule(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetLocalRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetLocalRuleResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetLocalRuleArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getLocalRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a LocalRulesResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLocalRulePlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetLocalRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetLocalRuleResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetLocalRulePlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getLocalRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get counters
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLocalRuleCounters(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetLocalRuleCountersArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetLocalRuleCountersResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetLocalRuleCountersArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getLocalRuleCounters(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get counters
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLocalRuleCountersPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetLocalRuleCountersPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetLocalRuleCountersResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetLocalRuleCountersPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getLocalRuleCountersPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a LocalRulestackResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLocalRulestack(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetLocalRulestackArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetLocalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetLocalRulestackArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getLocalRulestack(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a LocalRulestackResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLocalRulestackPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetLocalRulestackPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetLocalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetLocalRulestackPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getLocalRulestackPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get changelog
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLocalRulestackChangeLog(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetLocalRulestackChangeLogArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetLocalRulestackChangeLogResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetLocalRulestackChangeLogArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getLocalRulestackChangeLog(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get changelog
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLocalRulestackChangeLogPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetLocalRulestackChangeLogPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetLocalRulestackChangeLogResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetLocalRulestackChangeLogPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getLocalRulestackChangeLogPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * support info for rulestack.
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLocalRulestackSupportInfo(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetLocalRulestackSupportInfoArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetLocalRulestackSupportInfoResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetLocalRulestackSupportInfoArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getLocalRulestackSupportInfo(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * support info for rulestack.
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLocalRulestackSupportInfoPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetLocalRulestackSupportInfoPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetLocalRulestackSupportInfoResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetLocalRulestackSupportInfoPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getLocalRulestackSupportInfoPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a PostRulesResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPostRule(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetPostRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetPostRuleResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetPostRuleArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getPostRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a PostRulesResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPostRulePlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetPostRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetPostRuleResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetPostRulePlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getPostRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get counters
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPostRuleCounters(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetPostRuleCountersArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetPostRuleCountersResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetPostRuleCountersArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getPostRuleCounters(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get counters
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPostRuleCountersPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetPostRuleCountersPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetPostRuleCountersResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetPostRuleCountersPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getPostRuleCountersPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a PreRulesResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPreRule(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetPreRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetPreRuleResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetPreRuleArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getPreRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a PreRulesResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPreRulePlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetPreRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetPreRuleResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetPreRulePlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getPreRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get counters
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPreRuleCounters(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetPreRuleCountersArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetPreRuleCountersResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetPreRuleCountersArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getPreRuleCounters(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get counters
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPreRuleCountersPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetPreRuleCountersPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetPreRuleCountersResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetPreRuleCountersPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getPreRuleCountersPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a PrefixListGlobalRulestackResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrefixListGlobalRulestack(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetPrefixListGlobalRulestackArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetPrefixListGlobalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetPrefixListGlobalRulestackArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getPrefixListGlobalRulestack(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a PrefixListGlobalRulestackResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrefixListGlobalRulestackPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetPrefixListGlobalRulestackPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetPrefixListGlobalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetPrefixListGlobalRulestackPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getPrefixListGlobalRulestackPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a PrefixListResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrefixListLocalRulestack(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetPrefixListLocalRulestackArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.GetPrefixListLocalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetPrefixListLocalRulestackArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getPrefixListLocalRulestack(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a PrefixListResource
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrefixListLocalRulestackPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.GetPrefixListLocalRulestackPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.GetPrefixListLocalRulestackResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.GetPrefixListLocalRulestackPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.getPrefixListLocalRulestackPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the list of advanced security objects
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGlobalRulestackAdvancedSecurityObjects(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackAdvancedSecurityObjectsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListGlobalRulestackAdvancedSecurityObjectsResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackAdvancedSecurityObjectsArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listGlobalRulestackAdvancedSecurityObjects(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the list of advanced security objects
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGlobalRulestackAdvancedSecurityObjectsPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackAdvancedSecurityObjectsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListGlobalRulestackAdvancedSecurityObjectsResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackAdvancedSecurityObjectsPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listGlobalRulestackAdvancedSecurityObjectsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List of AppIds for GlobalRulestack ApiVersion
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGlobalRulestackAppIds(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackAppIdsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListGlobalRulestackAppIdsResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackAppIdsArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listGlobalRulestackAppIds(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List of AppIds for GlobalRulestack ApiVersion
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGlobalRulestackAppIdsPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackAppIdsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListGlobalRulestackAppIdsResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackAppIdsPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listGlobalRulestackAppIdsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List of countries for Rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGlobalRulestackCountries(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackCountriesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListGlobalRulestackCountriesResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackCountriesArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listGlobalRulestackCountries(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List of countries for Rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGlobalRulestackCountriesPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackCountriesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListGlobalRulestackCountriesResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackCountriesPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listGlobalRulestackCountriesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List of Firewalls associated with Rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGlobalRulestackFirewalls(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackFirewallsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListGlobalRulestackFirewallsResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackFirewallsArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listGlobalRulestackFirewalls(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List of Firewalls associated with Rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGlobalRulestackFirewallsPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackFirewallsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListGlobalRulestackFirewallsResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackFirewallsPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listGlobalRulestackFirewallsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List predefined URL categories for rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGlobalRulestackPredefinedUrlCategories(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackPredefinedUrlCategoriesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListGlobalRulestackPredefinedUrlCategoriesResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackPredefinedUrlCategoriesArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listGlobalRulestackPredefinedUrlCategories(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List predefined URL categories for rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGlobalRulestackPredefinedUrlCategoriesPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackPredefinedUrlCategoriesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListGlobalRulestackPredefinedUrlCategoriesResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackPredefinedUrlCategoriesPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listGlobalRulestackPredefinedUrlCategoriesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List the security services for rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGlobalRulestackSecurityServices(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackSecurityServicesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListGlobalRulestackSecurityServicesResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackSecurityServicesArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listGlobalRulestackSecurityServices(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List the security services for rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGlobalRulestackSecurityServicesPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackSecurityServicesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListGlobalRulestackSecurityServicesResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListGlobalRulestackSecurityServicesPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listGlobalRulestackSecurityServicesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the list of advanced security objects
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLocalRulestackAdvancedSecurityObjects(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackAdvancedSecurityObjectsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListLocalRulestackAdvancedSecurityObjectsResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackAdvancedSecurityObjectsArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listLocalRulestackAdvancedSecurityObjects(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the list of advanced security objects
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLocalRulestackAdvancedSecurityObjectsPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackAdvancedSecurityObjectsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListLocalRulestackAdvancedSecurityObjectsResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackAdvancedSecurityObjectsPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listLocalRulestackAdvancedSecurityObjectsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List of AppIds for LocalRulestack ApiVersion
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLocalRulestackAppIds(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackAppIdsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListLocalRulestackAppIdsResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackAppIdsArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listLocalRulestackAppIds(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List of AppIds for LocalRulestack ApiVersion
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLocalRulestackAppIdsPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackAppIdsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListLocalRulestackAppIdsResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackAppIdsPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listLocalRulestackAppIdsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List of countries for Rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLocalRulestackCountries(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackCountriesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListLocalRulestackCountriesResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackCountriesArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listLocalRulestackCountries(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List of countries for Rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLocalRulestackCountriesPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackCountriesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListLocalRulestackCountriesResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackCountriesPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listLocalRulestackCountriesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List of Firewalls associated with Rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLocalRulestackFirewalls(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackFirewallsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListLocalRulestackFirewallsResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackFirewallsArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listLocalRulestackFirewalls(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List of Firewalls associated with Rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLocalRulestackFirewallsPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackFirewallsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListLocalRulestackFirewallsResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackFirewallsPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listLocalRulestackFirewallsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List predefined URL categories for rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLocalRulestackPredefinedUrlCategories(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackPredefinedUrlCategoriesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListLocalRulestackPredefinedUrlCategoriesResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackPredefinedUrlCategoriesArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listLocalRulestackPredefinedUrlCategories(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List predefined URL categories for rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLocalRulestackPredefinedUrlCategoriesPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackPredefinedUrlCategoriesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListLocalRulestackPredefinedUrlCategoriesResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackPredefinedUrlCategoriesPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listLocalRulestackPredefinedUrlCategoriesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List the security services for rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLocalRulestackSecurityServices(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackSecurityServicesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListLocalRulestackSecurityServicesResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackSecurityServicesArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listLocalRulestackSecurityServices(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List the security services for rulestack
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLocalRulestackSecurityServicesPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackSecurityServicesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListLocalRulestackSecurityServicesResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListLocalRulestackSecurityServicesPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listLocalRulestackSecurityServicesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Cloud Manager Tenant
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPaloAltoNetworksCloudngfwOperationCloudManagerTenants(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListPaloAltoNetworksCloudngfwOperationCloudManagerTenantsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListPaloAltoNetworksCloudngfwOperationCloudManagerTenantsResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListPaloAltoNetworksCloudngfwOperationCloudManagerTenantsArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listPaloAltoNetworksCloudngfwOperationCloudManagerTenants(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Cloud Manager Tenant
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPaloAltoNetworksCloudngfwOperationCloudManagerTenantsPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListPaloAltoNetworksCloudngfwOperationCloudManagerTenantsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListPaloAltoNetworksCloudngfwOperationCloudManagerTenantsResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListPaloAltoNetworksCloudngfwOperationCloudManagerTenantsPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listPaloAltoNetworksCloudngfwOperationCloudManagerTenantsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Product serial and status for the service
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPaloAltoNetworksCloudngfwOperationProductSerialNumberStatus(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListPaloAltoNetworksCloudngfwOperationProductSerialNumberStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListPaloAltoNetworksCloudngfwOperationProductSerialNumberStatusResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListPaloAltoNetworksCloudngfwOperationProductSerialNumberStatusArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listPaloAltoNetworksCloudngfwOperationProductSerialNumberStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Product serial and status for the service
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPaloAltoNetworksCloudngfwOperationProductSerialNumberStatusPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListPaloAltoNetworksCloudngfwOperationProductSerialNumberStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListPaloAltoNetworksCloudngfwOperationProductSerialNumberStatusResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListPaloAltoNetworksCloudngfwOperationProductSerialNumberStatusPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listPaloAltoNetworksCloudngfwOperationProductSerialNumberStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Support information for the service
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPaloAltoNetworksCloudngfwOperationSupportInfo(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListPaloAltoNetworksCloudngfwOperationSupportInfoArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cloudngfw.outputs.ListPaloAltoNetworksCloudngfwOperationSupportInfoResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListPaloAltoNetworksCloudngfwOperationSupportInfoArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listPaloAltoNetworksCloudngfwOperationSupportInfo(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Support information for the service
     * 
     * Uses Azure REST API version 2025-05-23.
     * 
     * Other available API versions: 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPaloAltoNetworksCloudngfwOperationSupportInfoPlain(args: Endofunction[com.pulumi.azurenative.cloudngfw.inputs.ListPaloAltoNetworksCloudngfwOperationSupportInfoPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cloudngfw.outputs.ListPaloAltoNetworksCloudngfwOperationSupportInfoResult] =
      val argsBuilder = com.pulumi.azurenative.cloudngfw.inputs.ListPaloAltoNetworksCloudngfwOperationSupportInfoPlainArgs.builder
      com.pulumi.azurenative.cloudngfw.CloudngfwFunctions.listPaloAltoNetworksCloudngfwOperationSupportInfoPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * PaloAltoNetworks Firewall
   * 
   * Uses Azure REST API version 2025-05-23. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Firewall(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudngfw.FirewallArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cloudngfw.FirewallArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cloudngfw.Firewall(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * GlobalRulestack fqdnList
   * 
   * Uses Azure REST API version 2025-05-23. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FqdnListGlobalRulestack(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudngfw.FqdnListGlobalRulestackArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cloudngfw.FqdnListGlobalRulestackArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.cloudngfw.FqdnListGlobalRulestack(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * LocalRulestack fqdnList
   * 
   * Uses Azure REST API version 2025-05-23. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FqdnListLocalRulestack(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudngfw.FqdnListLocalRulestackArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cloudngfw.FqdnListLocalRulestackArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.cloudngfw.FqdnListLocalRulestack(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * PaloAltoNetworks GlobalRulestack
   * 
   * Uses Azure REST API version 2025-05-23. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GlobalRulestack(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudngfw.GlobalRulestackArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cloudngfw.GlobalRulestackArgs.builder
    com.pulumi.azurenative.cloudngfw.GlobalRulestack(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * LocalRulestack rule list
   * 
   * Uses Azure REST API version 2025-05-23. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def LocalRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudngfw.LocalRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cloudngfw.LocalRuleArgs.builder
    com.pulumi.azurenative.cloudngfw.LocalRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * PaloAltoNetworks LocalRulestack
   * 
   * Uses Azure REST API version 2025-05-23. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def LocalRulestack(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudngfw.LocalRulestackArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cloudngfw.LocalRulestackArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cloudngfw.LocalRulestack(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * PostRulestack rule list
   * 
   * Uses Azure REST API version 2025-05-23. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PostRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudngfw.PostRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cloudngfw.PostRuleArgs.builder
    com.pulumi.azurenative.cloudngfw.PostRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * PreRulestack rule list
   * 
   * Uses Azure REST API version 2025-05-23. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PreRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudngfw.PreRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cloudngfw.PreRuleArgs.builder
    com.pulumi.azurenative.cloudngfw.PreRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * GlobalRulestack prefixList
   * 
   * Uses Azure REST API version 2025-05-23. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrefixListGlobalRulestack(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudngfw.PrefixListGlobalRulestackArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cloudngfw.PrefixListGlobalRulestackArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.cloudngfw.PrefixListGlobalRulestack(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * LocalRulestack prefixList
   * 
   * Uses Azure REST API version 2025-05-23. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2023-09-01, 2023-10-10-preview, 2024-01-19-preview, 2024-02-07-preview, 2025-02-06-preview, 2025-07-07-preview, 2025-10-08, 2026-01-26-preview, 2026-05-11-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cloudngfw [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrefixListLocalRulestack(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cloudngfw.PrefixListLocalRulestackArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cloudngfw.PrefixListLocalRulestackArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.cloudngfw.PrefixListLocalRulestack(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
