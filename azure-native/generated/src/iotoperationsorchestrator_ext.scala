package org.ukiba.ko_pulumi
package azurenative

object iotoperationsorchestrator_ext:
  extension (builder: com.pulumi.azurenative.iotoperationsorchestrator.InstanceArgs.Builder)
    /**
     * @param extendedLocation Edge location of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsorchestrator.InstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param reconciliationPolicy Reconciliation Policy.
     * @return builder
     */
    inline def reconciliationPolicy(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.ReconciliationPolicyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsorchestrator.InstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.ReconciliationPolicyArgs.builder
      builder.reconciliationPolicy(args(argsBuilder).build)

    /**
     * @param target Defines the Target the Instance will deploy to.
     * @return builder
     */
    inline def target(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.TargetSelectorPropertiesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsorchestrator.InstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.TargetSelectorPropertiesArgs.builder
      builder.target(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsorchestrator.SolutionArgs.Builder)
    /**
     * @param components A list of components
     * @return builder
     */
    inline def components(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.ComponentPropertiesArgs.Builder]*):
        com.pulumi.azurenative.iotoperationsorchestrator.SolutionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.ComponentPropertiesArgs.builder
      builder.components(args.map(_(argsBuilder).build)*)

    /**
     * @param extendedLocation Edge location of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsorchestrator.SolutionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsorchestrator.TargetArgs.Builder)
    /**
     * @param components A list of components.
     * @return builder
     */
    inline def components(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.ComponentPropertiesArgs.Builder]*):
        com.pulumi.azurenative.iotoperationsorchestrator.TargetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.ComponentPropertiesArgs.builder
      builder.components(args.map(_(argsBuilder).build)*)

    /**
     * @param extendedLocation Edge location of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsorchestrator.TargetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param reconciliationPolicy Reconciliation Policy.
     * @return builder
     */
    inline def reconciliationPolicy(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.ReconciliationPolicyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsorchestrator.TargetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.ReconciliationPolicyArgs.builder
      builder.reconciliationPolicy(args(argsBuilder).build)

    /**
     * @param topologies Defines the device topology for a target or instance.
     * @return builder
     */
    inline def topologies(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.TopologiesPropertiesArgs.Builder]*):
        com.pulumi.azurenative.iotoperationsorchestrator.TargetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.TopologiesPropertiesArgs.builder
      builder.topologies(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.iotoperationsorchestrator.inputs.TopologiesPropertiesArgs.Builder)
    /**
     * @param bindings bindings description.
     * @return builder
     */
    inline def bindings(args: Endofunction[com.pulumi.azurenative.iotoperationsorchestrator.inputs.BindingPropertiesArgs.Builder]*):
        com.pulumi.azurenative.iotoperationsorchestrator.inputs.TopologiesPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iotoperationsorchestrator.inputs.BindingPropertiesArgs.builder
      builder.bindings(args.map(_(argsBuilder).build)*)
