package org.ukiba.ko_pulumi
package aws

object amplify_ext:
  extension (builder: com.pulumi.aws.amplify.AppArgs.Builder)
    /**
     * @param autoBranchCreationConfig Automated branch creation configuration for an Amplify app. See `autoBranchCreationConfig` Block for details.
     * @return builder
     */
    inline def autoBranchCreationConfig(args: Endofunction[com.pulumi.aws.amplify.inputs.AppAutoBranchCreationConfigArgs.Builder]):
        com.pulumi.aws.amplify.AppArgs.Builder =
      val argsBuilder = com.pulumi.aws.amplify.inputs.AppAutoBranchCreationConfigArgs.builder
      builder.autoBranchCreationConfig(args(argsBuilder).build)

    /**
     * @param cacheConfig Cache configuration for the Amplify app. See `cacheConfig` Block for details.
     * @return builder
     */
    inline def cacheConfig(args: Endofunction[com.pulumi.aws.amplify.inputs.AppCacheConfigArgs.Builder]):
        com.pulumi.aws.amplify.AppArgs.Builder =
      val argsBuilder = com.pulumi.aws.amplify.inputs.AppCacheConfigArgs.builder
      builder.cacheConfig(args(argsBuilder).build)

    /**
     * @param customRules Custom rewrite and redirect rules for an Amplify app. See `customRule` Block for details.
     * @return builder
     */
    inline def customRules(args: Endofunction[com.pulumi.aws.amplify.inputs.AppCustomRuleArgs.Builder]*):
        com.pulumi.aws.amplify.AppArgs.Builder =
      def argsBuilder = com.pulumi.aws.amplify.inputs.AppCustomRuleArgs.builder
      builder.customRules(args.map(_(argsBuilder).build)*)

    /**
     * @param jobConfig Used to configure the [Amplify Application build instance compute type](https://docs.aws.amazon.com/amplify/latest/APIReference/API_JobConfig.html#amplify-Type-JobConfig-buildComputeType). See `jobConfig` Block for details.
     * @return builder
     */
    inline def jobConfig(args: Endofunction[com.pulumi.aws.amplify.inputs.AppJobConfigArgs.Builder]):
        com.pulumi.aws.amplify.AppArgs.Builder =
      val argsBuilder = com.pulumi.aws.amplify.inputs.AppJobConfigArgs.builder
      builder.jobConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.amplify.DomainAssociationArgs.Builder)
    /**
     * @param certificateSettings The type of SSL/TLS certificate to use for your custom domain. If you don&#39;t specify a certificate type, Amplify uses the default certificate that it provisions and manages for you.
     * @return builder
     */
    inline def certificateSettings(args: Endofunction[com.pulumi.aws.amplify.inputs.DomainAssociationCertificateSettingsArgs.Builder]):
        com.pulumi.aws.amplify.DomainAssociationArgs.Builder =
      val argsBuilder = com.pulumi.aws.amplify.inputs.DomainAssociationCertificateSettingsArgs.builder
      builder.certificateSettings(args(argsBuilder).build)

    /**
     * @param subDomains Setting for the subdomain. Documented below.
     * @return builder
     */
    inline def subDomains(args: Endofunction[com.pulumi.aws.amplify.inputs.DomainAssociationSubDomainArgs.Builder]*):
        com.pulumi.aws.amplify.DomainAssociationArgs.Builder =
      def argsBuilder = com.pulumi.aws.amplify.inputs.DomainAssociationSubDomainArgs.builder
      builder.subDomains(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.amplify.inputs.AppState.Builder)
    /**
     * @param autoBranchCreationConfig Automated branch creation configuration for an Amplify app. See `autoBranchCreationConfig` Block for details.
     * @return builder
     */
    inline def autoBranchCreationConfig(args: Endofunction[com.pulumi.aws.amplify.inputs.AppAutoBranchCreationConfigArgs.Builder]):
        com.pulumi.aws.amplify.inputs.AppState.Builder =
      val argsBuilder = com.pulumi.aws.amplify.inputs.AppAutoBranchCreationConfigArgs.builder
      builder.autoBranchCreationConfig(args(argsBuilder).build)

    /**
     * @param cacheConfig Cache configuration for the Amplify app. See `cacheConfig` Block for details.
     * @return builder
     */
    inline def cacheConfig(args: Endofunction[com.pulumi.aws.amplify.inputs.AppCacheConfigArgs.Builder]):
        com.pulumi.aws.amplify.inputs.AppState.Builder =
      val argsBuilder = com.pulumi.aws.amplify.inputs.AppCacheConfigArgs.builder
      builder.cacheConfig(args(argsBuilder).build)

    /**
     * @param customRules Custom rewrite and redirect rules for an Amplify app. See `customRule` Block for details.
     * @return builder
     */
    inline def customRules(args: Endofunction[com.pulumi.aws.amplify.inputs.AppCustomRuleArgs.Builder]*):
        com.pulumi.aws.amplify.inputs.AppState.Builder =
      def argsBuilder = com.pulumi.aws.amplify.inputs.AppCustomRuleArgs.builder
      builder.customRules(args.map(_(argsBuilder).build)*)

    /**
     * @param jobConfig Used to configure the [Amplify Application build instance compute type](https://docs.aws.amazon.com/amplify/latest/APIReference/API_JobConfig.html#amplify-Type-JobConfig-buildComputeType). See `jobConfig` Block for details.
     * @return builder
     */
    inline def jobConfig(args: Endofunction[com.pulumi.aws.amplify.inputs.AppJobConfigArgs.Builder]):
        com.pulumi.aws.amplify.inputs.AppState.Builder =
      val argsBuilder = com.pulumi.aws.amplify.inputs.AppJobConfigArgs.builder
      builder.jobConfig(args(argsBuilder).build)

    /**
     * @param productionBranches Describes the information about a production branch for an Amplify app. A `productionBranch` block is documented below.
     * @return builder
     */
    inline def productionBranches(args: Endofunction[com.pulumi.aws.amplify.inputs.AppProductionBranchArgs.Builder]*):
        com.pulumi.aws.amplify.inputs.AppState.Builder =
      def argsBuilder = com.pulumi.aws.amplify.inputs.AppProductionBranchArgs.builder
      builder.productionBranches(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.amplify.inputs.DomainAssociationState.Builder)
    /**
     * @param certificateSettings The type of SSL/TLS certificate to use for your custom domain. If you don&#39;t specify a certificate type, Amplify uses the default certificate that it provisions and manages for you.
     * @return builder
     */
    inline def certificateSettings(args: Endofunction[com.pulumi.aws.amplify.inputs.DomainAssociationCertificateSettingsArgs.Builder]):
        com.pulumi.aws.amplify.inputs.DomainAssociationState.Builder =
      val argsBuilder = com.pulumi.aws.amplify.inputs.DomainAssociationCertificateSettingsArgs.builder
      builder.certificateSettings(args(argsBuilder).build)

    /**
     * @param subDomains Setting for the subdomain. Documented below.
     * @return builder
     */
    inline def subDomains(args: Endofunction[com.pulumi.aws.amplify.inputs.DomainAssociationSubDomainArgs.Builder]*):
        com.pulumi.aws.amplify.inputs.DomainAssociationState.Builder =
      def argsBuilder = com.pulumi.aws.amplify.inputs.DomainAssociationSubDomainArgs.builder
      builder.subDomains(args.map(_(argsBuilder).build)*)
