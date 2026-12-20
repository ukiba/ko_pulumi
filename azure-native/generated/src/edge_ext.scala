package org.ukiba.ko_pulumi
package azurenative

object edge_ext:
  extension (builder: com.pulumi.azurenative.edge.ConfigTemplateArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.ConfigTemplatePropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.ConfigTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.ConfigTemplatePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.ConfigurationReferenceArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.ConfigurationReferencePropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.ConfigurationReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.ConfigurationReferencePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.ContextArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.ContextPropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.ContextArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.ContextPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.DiagnosticArgs.Builder)
    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.edge.DiagnosticArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.DynamicConfigurationArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.DynamicConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.DynamicConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.DynamicConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.DynamicConfigurationVersionArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.DynamicConfigurationVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.DynamicConfigurationVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.DynamicConfigurationVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.DynamicSchemaVersionArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.SchemaVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.DynamicSchemaVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.SchemaVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.ExecutionArgs.Builder)
    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.edge.ExecutionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.ExecutionPropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.ExecutionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.ExecutionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.ExecutionV2Args.Builder)
    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.edge.ExecutionV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.ExecutionV2PropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.ExecutionV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.ExecutionV2PropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.InstanceArgs.Builder)
    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.edge.InstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.InstancePropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.InstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.InstancePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.SchemaReferenceArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.SchemaReferencePropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.SchemaReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.SchemaReferencePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.SchemaVersionArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.SchemaVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.SchemaVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.SchemaVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.SiteArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.SitePropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.SiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.SitePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.SiteReferenceArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.SiteReferencePropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.SiteReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.SiteReferencePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.SitesByServiceGroupArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.SitePropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.SitesByServiceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.SitePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.SitesBySubscriptionArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.SitePropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.SitesBySubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.SitePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.SolutionArgs.Builder)
    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.edge.SolutionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.SolutionTemplateArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.SolutionTemplatePropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.SolutionTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.SolutionTemplatePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.SolutionVersionArgs.Builder)
    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.edge.SolutionVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.SolutionVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.SolutionVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.SolutionVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.TargetArgs.Builder)
    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.edge.TargetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.TargetPropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.TargetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.TargetPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.WorkflowArgs.Builder)
    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.edge.WorkflowArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.WorkflowV2Args.Builder)
    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.edge.WorkflowV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.WorkflowVersionArgs.Builder)
    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.edge.WorkflowVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.WorkflowVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.WorkflowVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.WorkflowVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.WorkflowVersionV2Args.Builder)
    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.edge.WorkflowVersionV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.edge.inputs.WorkflowVersionV2PropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.WorkflowVersionV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.WorkflowVersionV2PropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.inputs.ContextPropertiesArgs.Builder)
    /**
     * @param capabilities List of Capabilities
     * @return builder
     */
    inline def capabilities(args: Endofunction[com.pulumi.azurenative.edge.inputs.CapabilityArgs.Builder]*):
        com.pulumi.azurenative.edge.inputs.ContextPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.edge.inputs.CapabilityArgs.builder
      builder.capabilities(args.map(_(argsBuilder).build)*)

    /**
     * @param hierarchies List of Hierarchies
     * @return builder
     */
    inline def hierarchies(args: Endofunction[com.pulumi.azurenative.edge.inputs.HierarchyArgs.Builder]*):
        com.pulumi.azurenative.edge.inputs.ContextPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.edge.inputs.HierarchyArgs.builder
      builder.hierarchies(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.edge.inputs.InstancePropertiesArgs.Builder)
    /**
     * @param reconciliationPolicy Reconciliation policy of instance
     * @return builder
     */
    inline def reconciliationPolicy(args: Endofunction[com.pulumi.azurenative.edge.inputs.ReconciliationPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.inputs.InstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.ReconciliationPolicyPropertiesArgs.builder
      builder.reconciliationPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.inputs.SitePropertiesArgs.Builder)
    /**
     * @param siteAddress Physical address of the site
     * @return builder
     */
    inline def siteAddress(args: Endofunction[com.pulumi.azurenative.edge.inputs.SiteAddressPropertiesArgs.Builder]):
        com.pulumi.azurenative.edge.inputs.SitePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.SiteAddressPropertiesArgs.builder
      builder.siteAddress(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.inputs.StageSpecArgs.Builder)
    /**
     * @param taskOption Task option for the stage
     * @return builder
     */
    inline def taskOption(args: Endofunction[com.pulumi.azurenative.edge.inputs.TaskOptionArgs.Builder]):
        com.pulumi.azurenative.edge.inputs.StageSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.TaskOptionArgs.builder
      builder.taskOption(args(argsBuilder).build)

    /**
     * @param tasks List of tasks in the stage
     * @return builder
     */
    inline def tasks(args: Endofunction[com.pulumi.azurenative.edge.inputs.TaskSpecArgs.Builder]*):
        com.pulumi.azurenative.edge.inputs.StageSpecArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.edge.inputs.TaskSpecArgs.builder
      builder.tasks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.edge.inputs.TaskOptionArgs.Builder)
    /**
     * @param errorAction Error action for the tasks
     * @return builder
     */
    inline def errorAction(args: Endofunction[com.pulumi.azurenative.edge.inputs.ErrorActionArgs.Builder]):
        com.pulumi.azurenative.edge.inputs.TaskOptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.ErrorActionArgs.builder
      builder.errorAction(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edge.inputs.WorkflowVersionPropertiesArgs.Builder)
    /**
     * @param stageSpec A list of stage specs
     * @return builder
     */
    inline def stageSpec(args: Endofunction[com.pulumi.azurenative.edge.inputs.StageSpecArgs.Builder]*):
        com.pulumi.azurenative.edge.inputs.WorkflowVersionPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.edge.inputs.StageSpecArgs.builder
      builder.stageSpec(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.edge.inputs.WorkflowVersionV2PropertiesArgs.Builder)
    /**
     * @param stageSpec A list of stage specs
     * @return builder
     */
    inline def stageSpec(args: Endofunction[com.pulumi.azurenative.edge.inputs.StageSpecArgs.Builder]*):
        com.pulumi.azurenative.edge.inputs.WorkflowVersionV2PropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.edge.inputs.StageSpecArgs.builder
      builder.stageSpec(args.map(_(argsBuilder).build)*)
