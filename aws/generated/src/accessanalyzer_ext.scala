package org.ukiba.ko_pulumi
package aws

object accessanalyzer_ext:
  extension (builder: com.pulumi.aws.accessanalyzer.AnalyzerArgs.Builder)
    /**
     * @param configuration A block that specifies the configuration of the analyzer. See `configuration` Block for details.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationArgs.Builder]):
        com.pulumi.aws.accessanalyzer.AnalyzerArgs.Builder =
      val argsBuilder = com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.accessanalyzer.ArchiveRuleArgs.Builder)
    /**
     * @param filters Filter criteria for the archive rule. See Filter for more details.
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.aws.accessanalyzer.inputs.ArchiveRuleFilterArgs.Builder]*):
        com.pulumi.aws.accessanalyzer.ArchiveRuleArgs.Builder =
      def argsBuilder = com.pulumi.aws.accessanalyzer.inputs.ArchiveRuleFilterArgs.builder
      builder.filters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationArgs.Builder)
    /**
     * @param internalAccess Specifies the configuration of an internal access analyzer for an AWS organization or account. This configuration determines how the analyzer evaluates access within your AWS environment. See `internalAccess` Block for details.
     * @return builder
     */
    inline def internalAccess(args: Endofunction[com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationInternalAccessArgs.Builder]):
        com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationInternalAccessArgs.builder
      builder.internalAccess(args(argsBuilder).build)

    /**
     * @param unusedAccess Specifies the configuration of an unused access analyzer for an AWS organization or account. See `unusedAccess` Block for details.
     * @return builder
     */
    inline def unusedAccess(args: Endofunction[com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationUnusedAccessArgs.Builder]):
        com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationUnusedAccessArgs.builder
      builder.unusedAccess(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationInternalAccessAnalysisRuleArgs.Builder)
    /**
     * @param inclusions List of rules for the internal access analyzer containing criteria to include in analysis. Only resources that meet the rule criteria will generate findings. See `inclusion` Block for details.
     * @return builder
     */
    inline def inclusions(args: Endofunction[com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationInternalAccessAnalysisRuleInclusionArgs.Builder]*):
        com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationInternalAccessAnalysisRuleArgs.Builder =
      def argsBuilder = com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationInternalAccessAnalysisRuleInclusionArgs.builder
      builder.inclusions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationInternalAccessArgs.Builder)
    /**
     * @param analysisRule Information about analysis rules for the internal access analyzer. These rules determine which resources and access patterns will be analyzed. See `analysisRule` Block for Internal Access Analyzer for details.
     * @return builder
     */
    inline def analysisRule(args: Endofunction[com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationInternalAccessAnalysisRuleArgs.Builder]):
        com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationInternalAccessArgs.Builder =
      val argsBuilder = com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationInternalAccessAnalysisRuleArgs.builder
      builder.analysisRule(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationUnusedAccessAnalysisRuleArgs.Builder)
    /**
     * @param exclusions List of rules for the analyzer containing criteria to exclude from analysis. Entities that meet the rule criteria will not generate findings. See `exclusion` Block for details.
     * @return builder
     */
    inline def exclusions(args: Endofunction[com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationUnusedAccessAnalysisRuleExclusionArgs.Builder]*):
        com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationUnusedAccessAnalysisRuleArgs.Builder =
      def argsBuilder = com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationUnusedAccessAnalysisRuleExclusionArgs.builder
      builder.exclusions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationUnusedAccessArgs.Builder)
    /**
     * @param analysisRule Information about analysis rules for the analyzer. Analysis rules determine which entities will generate findings based on the criteria you define when you create the rule. See `analysisRule` Block for Unused Access Analyzer for details.
     * @return builder
     */
    inline def analysisRule(args: Endofunction[com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationUnusedAccessAnalysisRuleArgs.Builder]):
        com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationUnusedAccessArgs.Builder =
      val argsBuilder = com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationUnusedAccessAnalysisRuleArgs.builder
      builder.analysisRule(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.accessanalyzer.inputs.AnalyzerState.Builder)
    /**
     * @param configuration A block that specifies the configuration of the analyzer. See `configuration` Block for details.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationArgs.Builder]):
        com.pulumi.aws.accessanalyzer.inputs.AnalyzerState.Builder =
      val argsBuilder = com.pulumi.aws.accessanalyzer.inputs.AnalyzerConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.accessanalyzer.inputs.ArchiveRuleState.Builder)
    /**
     * @param filters Filter criteria for the archive rule. See Filter for more details.
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.aws.accessanalyzer.inputs.ArchiveRuleFilterArgs.Builder]*):
        com.pulumi.aws.accessanalyzer.inputs.ArchiveRuleState.Builder =
      def argsBuilder = com.pulumi.aws.accessanalyzer.inputs.ArchiveRuleFilterArgs.builder
      builder.filters(args.map(_(argsBuilder).build)*)
