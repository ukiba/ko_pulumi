package org.ukiba.ko_pulumi
package azurenative

object datalakestore_ext:
  extension (builder: com.pulumi.azurenative.datalakestore.AccountArgs.Builder)
    /**
     * @param encryptionConfig The Key Vault encryption configuration.
     * @return builder
     */
    inline def encryptionConfig(args: Endofunction[com.pulumi.azurenative.datalakestore.inputs.EncryptionConfigArgs.Builder]):
        com.pulumi.azurenative.datalakestore.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datalakestore.inputs.EncryptionConfigArgs.builder
      builder.encryptionConfig(args(argsBuilder).build)

    /**
     * @param firewallRules The list of firewall rules associated with this Data Lake Store account.
     * @return builder
     */
    inline def firewallRules(args: Endofunction[com.pulumi.azurenative.datalakestore.inputs.CreateFirewallRuleWithAccountParametersArgs.Builder]*):
        com.pulumi.azurenative.datalakestore.AccountArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datalakestore.inputs.CreateFirewallRuleWithAccountParametersArgs.builder
      builder.firewallRules(args.map(_(argsBuilder).build)*)

    /**
     * @param identity The Key Vault encryption identity, if any.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.datalakestore.inputs.EncryptionIdentityArgs.Builder]):
        com.pulumi.azurenative.datalakestore.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datalakestore.inputs.EncryptionIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param trustedIdProviders The list of trusted identity providers associated with this Data Lake Store account.
     * @return builder
     */
    inline def trustedIdProviders(args: Endofunction[com.pulumi.azurenative.datalakestore.inputs.CreateTrustedIdProviderWithAccountParametersArgs.Builder]*):
        com.pulumi.azurenative.datalakestore.AccountArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datalakestore.inputs.CreateTrustedIdProviderWithAccountParametersArgs.builder
      builder.trustedIdProviders(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetworkRules The list of virtual network rules associated with this Data Lake Store account.
     * @return builder
     */
    inline def virtualNetworkRules(args: Endofunction[com.pulumi.azurenative.datalakestore.inputs.CreateVirtualNetworkRuleWithAccountParametersArgs.Builder]*):
        com.pulumi.azurenative.datalakestore.AccountArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datalakestore.inputs.CreateVirtualNetworkRuleWithAccountParametersArgs.builder
      builder.virtualNetworkRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datalakestore.inputs.EncryptionConfigArgs.Builder)
    /**
     * @param keyVaultMetaInfo The Key Vault information for connecting to user managed encryption keys.
     * @return builder
     */
    inline def keyVaultMetaInfo(args: Endofunction[com.pulumi.azurenative.datalakestore.inputs.KeyVaultMetaInfoArgs.Builder]):
        com.pulumi.azurenative.datalakestore.inputs.EncryptionConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datalakestore.inputs.KeyVaultMetaInfoArgs.builder
      builder.keyVaultMetaInfo(args(argsBuilder).build)
