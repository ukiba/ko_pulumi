package org.ukiba.ko_pulumi
package azurenative

object datalakeanalytics_ext:
  extension (builder: com.pulumi.azurenative.datalakeanalytics.AccountArgs.Builder)
    /**
     * @param computePolicies The list of compute policies associated with this account.
     * @return builder
     */
    inline def computePolicies(args: Endofunction[com.pulumi.azurenative.datalakeanalytics.inputs.CreateComputePolicyWithAccountParametersArgs.Builder]*):
        com.pulumi.azurenative.datalakeanalytics.AccountArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datalakeanalytics.inputs.CreateComputePolicyWithAccountParametersArgs.builder
      builder.computePolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param dataLakeStoreAccounts The list of Data Lake Store accounts associated with this account.
     * @return builder
     */
    inline def dataLakeStoreAccounts(args: Endofunction[com.pulumi.azurenative.datalakeanalytics.inputs.AddDataLakeStoreWithAccountParametersArgs.Builder]*):
        com.pulumi.azurenative.datalakeanalytics.AccountArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datalakeanalytics.inputs.AddDataLakeStoreWithAccountParametersArgs.builder
      builder.dataLakeStoreAccounts(args.map(_(argsBuilder).build)*)

    /**
     * @param firewallRules The list of firewall rules associated with this account.
     * @return builder
     */
    inline def firewallRules(args: Endofunction[com.pulumi.azurenative.datalakeanalytics.inputs.CreateFirewallRuleWithAccountParametersArgs.Builder]*):
        com.pulumi.azurenative.datalakeanalytics.AccountArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datalakeanalytics.inputs.CreateFirewallRuleWithAccountParametersArgs.builder
      builder.firewallRules(args.map(_(argsBuilder).build)*)

    /**
     * @param storageAccounts The list of Azure Blob Storage accounts associated with this account.
     * @return builder
     */
    inline def storageAccounts(args: Endofunction[com.pulumi.azurenative.datalakeanalytics.inputs.AddStorageAccountWithAccountParametersArgs.Builder]*):
        com.pulumi.azurenative.datalakeanalytics.AccountArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datalakeanalytics.inputs.AddStorageAccountWithAccountParametersArgs.builder
      builder.storageAccounts(args.map(_(argsBuilder).build)*)
