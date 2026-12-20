package org.ukiba.ko_pulumi
package azurenative

object chaos_ext:
  extension (builder: com.pulumi.azurenative.chaos.ExperimentArgs.Builder)
    /**
     * @param identity The identity of the experiment resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.chaos.inputs.ExperimentIdentityArgs.Builder]):
        com.pulumi.azurenative.chaos.ExperimentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.ExperimentIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The properties of the experiment resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.chaos.inputs.ExperimentPropertiesArgs.Builder]):
        com.pulumi.azurenative.chaos.ExperimentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.ExperimentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.chaos.inputs.ContinuousActionArgs.Builder)
    /**
     * @param parameters List of key value pairs.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.chaos.inputs.KeyValuePairArgs.Builder]*):
        com.pulumi.azurenative.chaos.inputs.ContinuousActionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.chaos.inputs.KeyValuePairArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.chaos.inputs.DiscreteActionArgs.Builder)
    /**
     * @param parameters List of key value pairs.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.chaos.inputs.KeyValuePairArgs.Builder]*):
        com.pulumi.azurenative.chaos.inputs.DiscreteActionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.chaos.inputs.KeyValuePairArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.chaos.inputs.ExperimentPropertiesArgs.Builder)
    /**
     * @param customerDataStorage Optional customer-managed Storage account where Experiment schema will be stored.
     * @return builder
     */
    inline def customerDataStorage(args: Endofunction[com.pulumi.azurenative.chaos.inputs.CustomerDataStoragePropertiesArgs.Builder]):
        com.pulumi.azurenative.chaos.inputs.ExperimentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.CustomerDataStoragePropertiesArgs.builder
      builder.customerDataStorage(args(argsBuilder).build)

    /**
     * @param steps List of steps.
     * @return builder
     */
    inline def steps(args: Endofunction[com.pulumi.azurenative.chaos.inputs.StepArgs.Builder]*):
        com.pulumi.azurenative.chaos.inputs.ExperimentPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.chaos.inputs.StepArgs.builder
      builder.steps(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.chaos.inputs.ListSelectorArgs.Builder)
    /**
     * @param filter Model that represents available filter types that can be applied to a targets list.
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.chaos.inputs.SimpleFilterArgs.Builder]):
        com.pulumi.azurenative.chaos.inputs.ListSelectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.SimpleFilterArgs.builder
      builder.filter(args(argsBuilder).build)

    /**
     * @param targets List of Target references.
     * @return builder
     */
    inline def targets(args: Endofunction[com.pulumi.azurenative.chaos.inputs.TargetReferenceArgs.Builder]*):
        com.pulumi.azurenative.chaos.inputs.ListSelectorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.chaos.inputs.TargetReferenceArgs.builder
      builder.targets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.chaos.inputs.QuerySelectorArgs.Builder)
    /**
     * @param filter Model that represents available filter types that can be applied to a targets list.
     * @return builder
     */
    inline def filter(args: Endofunction[com.pulumi.azurenative.chaos.inputs.SimpleFilterArgs.Builder]):
        com.pulumi.azurenative.chaos.inputs.QuerySelectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.SimpleFilterArgs.builder
      builder.filter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.chaos.inputs.SimpleFilterArgs.Builder)
    /**
     * @param parameters Model that represents the Simple filter parameters.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.chaos.inputs.SimpleFilterParametersArgs.Builder]):
        com.pulumi.azurenative.chaos.inputs.SimpleFilterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.chaos.inputs.SimpleFilterParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.chaos.inputs.StepArgs.Builder)
    /**
     * @param branches List of branches.
     * @return builder
     */
    inline def branches(args: Endofunction[com.pulumi.azurenative.chaos.inputs.BranchArgs.Builder]*):
        com.pulumi.azurenative.chaos.inputs.StepArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.chaos.inputs.BranchArgs.builder
      builder.branches(args.map(_(argsBuilder).build)*)
