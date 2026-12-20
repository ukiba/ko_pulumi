package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object datalakeanalytics:
  /**
   * A Data Lake Analytics account object, containing all information associated with the named Data Lake Analytics account.
   * 
   * Uses Azure REST API version 2019-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2019-11-01-preview.
   */
  inline def Account(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datalakeanalytics.AccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.datalakeanalytics.AccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.datalakeanalytics.Account(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Data Lake Analytics compute policy information.
   * 
   * Uses Azure REST API version 2019-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2019-11-01-preview.
   */
  inline def ComputePolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datalakeanalytics.ComputePolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datalakeanalytics.ComputePolicyArgs.builder
    com.pulumi.azurenative.datalakeanalytics.ComputePolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DatalakeanalyticsFunctions:
    /**
     * Gets details of the specified Data Lake Analytics account.
     * 
     * Uses Azure REST API version 2019-11-01-preview.
     */
    inline def getAccount(args: Endofunction[com.pulumi.azurenative.datalakeanalytics.inputs.GetAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datalakeanalytics.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.datalakeanalytics.inputs.GetAccountArgs.builder
      com.pulumi.azurenative.datalakeanalytics.DatalakeanalyticsFunctions.getAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details of the specified Data Lake Analytics account.
     * 
     * Uses Azure REST API version 2019-11-01-preview.
     */
    inline def getAccountPlain(args: Endofunction[com.pulumi.azurenative.datalakeanalytics.inputs.GetAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datalakeanalytics.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.datalakeanalytics.inputs.GetAccountPlainArgs.builder
      com.pulumi.azurenative.datalakeanalytics.DatalakeanalyticsFunctions.getAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified Data Lake Analytics compute policy.
     * 
     * Uses Azure REST API version 2019-11-01-preview.
     */
    inline def getComputePolicy(args: Endofunction[com.pulumi.azurenative.datalakeanalytics.inputs.GetComputePolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datalakeanalytics.outputs.GetComputePolicyResult] =
      val argsBuilder = com.pulumi.azurenative.datalakeanalytics.inputs.GetComputePolicyArgs.builder
      com.pulumi.azurenative.datalakeanalytics.DatalakeanalyticsFunctions.getComputePolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Data Lake Analytics compute policy.
     * 
     * Uses Azure REST API version 2019-11-01-preview.
     */
    inline def getComputePolicyPlain(args: Endofunction[com.pulumi.azurenative.datalakeanalytics.inputs.GetComputePolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datalakeanalytics.outputs.GetComputePolicyResult] =
      val argsBuilder = com.pulumi.azurenative.datalakeanalytics.inputs.GetComputePolicyPlainArgs.builder
      com.pulumi.azurenative.datalakeanalytics.DatalakeanalyticsFunctions.getComputePolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified Data Lake Analytics firewall rule.
     * 
     * Uses Azure REST API version 2019-11-01-preview.
     */
    inline def getFirewallRule(args: Endofunction[com.pulumi.azurenative.datalakeanalytics.inputs.GetFirewallRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datalakeanalytics.outputs.GetFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.datalakeanalytics.inputs.GetFirewallRuleArgs.builder
      com.pulumi.azurenative.datalakeanalytics.DatalakeanalyticsFunctions.getFirewallRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Data Lake Analytics firewall rule.
     * 
     * Uses Azure REST API version 2019-11-01-preview.
     */
    inline def getFirewallRulePlain(args: Endofunction[com.pulumi.azurenative.datalakeanalytics.inputs.GetFirewallRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datalakeanalytics.outputs.GetFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.datalakeanalytics.inputs.GetFirewallRulePlainArgs.builder
      com.pulumi.azurenative.datalakeanalytics.DatalakeanalyticsFunctions.getFirewallRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the SAS token associated with the specified Data Lake Analytics and Azure Storage account and container combination.
     * 
     * Uses Azure REST API version 2019-11-01-preview.
     */
    inline def listStorageAccountSasTokens(args: Endofunction[com.pulumi.azurenative.datalakeanalytics.inputs.ListStorageAccountSasTokensArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datalakeanalytics.outputs.ListStorageAccountSasTokensResult] =
      val argsBuilder = com.pulumi.azurenative.datalakeanalytics.inputs.ListStorageAccountSasTokensArgs.builder
      com.pulumi.azurenative.datalakeanalytics.DatalakeanalyticsFunctions.listStorageAccountSasTokens(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the SAS token associated with the specified Data Lake Analytics and Azure Storage account and container combination.
     * 
     * Uses Azure REST API version 2019-11-01-preview.
     */
    inline def listStorageAccountSasTokensPlain(args: Endofunction[com.pulumi.azurenative.datalakeanalytics.inputs.ListStorageAccountSasTokensPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datalakeanalytics.outputs.ListStorageAccountSasTokensResult] =
      val argsBuilder = com.pulumi.azurenative.datalakeanalytics.inputs.ListStorageAccountSasTokensPlainArgs.builder
      com.pulumi.azurenative.datalakeanalytics.DatalakeanalyticsFunctions.listStorageAccountSasTokensPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Data Lake Analytics firewall rule information.
   * 
   * Uses Azure REST API version 2019-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2019-11-01-preview.
   */
  inline def FirewallRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datalakeanalytics.FirewallRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datalakeanalytics.FirewallRuleArgs.builder
    com.pulumi.azurenative.datalakeanalytics.FirewallRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
