package org.ukiba.ko_pulumi
package azurenative

object operationsmanagement_ext:
  extension (builder: com.pulumi.azurenative.operationsmanagement.ManagementAssociationArgs.Builder)
    /**
     * @param properties Properties for ManagementAssociation object supported by the OperationsManagement resource provider.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.operationsmanagement.inputs.ManagementAssociationPropertiesArgs.Builder]):
        com.pulumi.azurenative.operationsmanagement.ManagementAssociationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationsmanagement.inputs.ManagementAssociationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.operationsmanagement.ManagementConfigurationArgs.Builder)
    /**
     * @param properties Properties for ManagementConfiguration object supported by the OperationsManagement resource provider.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.operationsmanagement.inputs.ManagementConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.operationsmanagement.ManagementConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationsmanagement.inputs.ManagementConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.operationsmanagement.SolutionArgs.Builder)
    /**
     * @param plan Plan for solution object supported by the OperationsManagement resource provider.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.operationsmanagement.inputs.SolutionPlanArgs.Builder]):
        com.pulumi.azurenative.operationsmanagement.SolutionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationsmanagement.inputs.SolutionPlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param properties Properties for solution object supported by the OperationsManagement resource provider.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.operationsmanagement.inputs.SolutionPropertiesArgs.Builder]):
        com.pulumi.azurenative.operationsmanagement.SolutionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.operationsmanagement.inputs.SolutionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.operationsmanagement.inputs.ManagementConfigurationPropertiesArgs.Builder)
    /**
     * @param parameters Parameters to run the ARM template
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.operationsmanagement.inputs.ArmTemplateParameterArgs.Builder]*):
        com.pulumi.azurenative.operationsmanagement.inputs.ManagementConfigurationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.operationsmanagement.inputs.ArmTemplateParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)
