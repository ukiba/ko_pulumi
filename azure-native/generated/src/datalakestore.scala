package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object datalakestore:
  /**
   * Data Lake Store account information.
   * 
   * Uses Azure REST API version 2016-11-01. In version 2.x of the Azure Native provider, it used API version 2016-11-01.
   */
  inline def Account(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datalakestore.AccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.datalakestore.AccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.datalakestore.Account(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DatalakestoreFunctions:
    /**
     * Gets the specified Data Lake Store account.
     * 
     * Uses Azure REST API version 2016-11-01.
     */
    inline def getAccount(args: Endofunction[com.pulumi.azurenative.datalakestore.inputs.GetAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datalakestore.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.datalakestore.inputs.GetAccountArgs.builder
      com.pulumi.azurenative.datalakestore.DatalakestoreFunctions.getAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Data Lake Store account.
     * 
     * Uses Azure REST API version 2016-11-01.
     */
    inline def getAccountPlain(args: Endofunction[com.pulumi.azurenative.datalakestore.inputs.GetAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datalakestore.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.datalakestore.inputs.GetAccountPlainArgs.builder
      com.pulumi.azurenative.datalakestore.DatalakestoreFunctions.getAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified Data Lake Store firewall rule.
     * 
     * Uses Azure REST API version 2016-11-01.
     */
    inline def getFirewallRule(args: Endofunction[com.pulumi.azurenative.datalakestore.inputs.GetFirewallRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datalakestore.outputs.GetFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.datalakestore.inputs.GetFirewallRuleArgs.builder
      com.pulumi.azurenative.datalakestore.DatalakestoreFunctions.getFirewallRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Data Lake Store firewall rule.
     * 
     * Uses Azure REST API version 2016-11-01.
     */
    inline def getFirewallRulePlain(args: Endofunction[com.pulumi.azurenative.datalakestore.inputs.GetFirewallRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datalakestore.outputs.GetFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.datalakestore.inputs.GetFirewallRulePlainArgs.builder
      com.pulumi.azurenative.datalakestore.DatalakestoreFunctions.getFirewallRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified Data Lake Store trusted identity provider.
     * 
     * Uses Azure REST API version 2016-11-01.
     */
    inline def getTrustedIdProvider(args: Endofunction[com.pulumi.azurenative.datalakestore.inputs.GetTrustedIdProviderArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datalakestore.outputs.GetTrustedIdProviderResult] =
      val argsBuilder = com.pulumi.azurenative.datalakestore.inputs.GetTrustedIdProviderArgs.builder
      com.pulumi.azurenative.datalakestore.DatalakestoreFunctions.getTrustedIdProvider(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Data Lake Store trusted identity provider.
     * 
     * Uses Azure REST API version 2016-11-01.
     */
    inline def getTrustedIdProviderPlain(args: Endofunction[com.pulumi.azurenative.datalakestore.inputs.GetTrustedIdProviderPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datalakestore.outputs.GetTrustedIdProviderResult] =
      val argsBuilder = com.pulumi.azurenative.datalakestore.inputs.GetTrustedIdProviderPlainArgs.builder
      com.pulumi.azurenative.datalakestore.DatalakestoreFunctions.getTrustedIdProviderPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified Data Lake Store virtual network rule.
     * 
     * Uses Azure REST API version 2016-11-01.
     */
    inline def getVirtualNetworkRule(args: Endofunction[com.pulumi.azurenative.datalakestore.inputs.GetVirtualNetworkRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datalakestore.outputs.GetVirtualNetworkRuleResult] =
      val argsBuilder = com.pulumi.azurenative.datalakestore.inputs.GetVirtualNetworkRuleArgs.builder
      com.pulumi.azurenative.datalakestore.DatalakestoreFunctions.getVirtualNetworkRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Data Lake Store virtual network rule.
     * 
     * Uses Azure REST API version 2016-11-01.
     */
    inline def getVirtualNetworkRulePlain(args: Endofunction[com.pulumi.azurenative.datalakestore.inputs.GetVirtualNetworkRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datalakestore.outputs.GetVirtualNetworkRuleResult] =
      val argsBuilder = com.pulumi.azurenative.datalakestore.inputs.GetVirtualNetworkRulePlainArgs.builder
      com.pulumi.azurenative.datalakestore.DatalakestoreFunctions.getVirtualNetworkRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Data Lake Store firewall rule information.
   * 
   * Uses Azure REST API version 2016-11-01. In version 2.x of the Azure Native provider, it used API version 2016-11-01.
   */
  inline def FirewallRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datalakestore.FirewallRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datalakestore.FirewallRuleArgs.builder
    com.pulumi.azurenative.datalakestore.FirewallRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Data Lake Store trusted identity provider information.
   * 
   * Uses Azure REST API version 2016-11-01. In version 2.x of the Azure Native provider, it used API version 2016-11-01.
   */
  inline def TrustedIdProvider(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datalakestore.TrustedIdProviderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datalakestore.TrustedIdProviderArgs.builder
    com.pulumi.azurenative.datalakestore.TrustedIdProvider(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Data Lake Store virtual network rule information.
   * 
   * Uses Azure REST API version 2016-11-01. In version 2.x of the Azure Native provider, it used API version 2016-11-01.
   */
  inline def VirtualNetworkRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datalakestore.VirtualNetworkRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datalakestore.VirtualNetworkRuleArgs.builder
    com.pulumi.azurenative.datalakestore.VirtualNetworkRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
