package org.ukiba.ko_pulumi
package azurenative

object azureresiliencemanagement_ext:
  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.DrillArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.DrillArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.EnrollmentArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.EnrollmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.EnrollmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.EnrollmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.GoalAssignmentArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.GoalAssignmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.GoalAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.GoalAssignmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.GoalTemplateArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.GoalTemplatePropertiesArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.GoalTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.GoalTemplatePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.RecoveryPlanArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.RecoveryPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryPlanPropertiesArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.RecoveryPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryPlanPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.UsagePlanArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.UsagePlanPropertiesArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.UsagePlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.UsagePlanPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.inputs.ChaosExperimentPropertiesOfDrillArgs.Builder)
    /**
     * @param chaosExperimentIdentityForFaults Identity to be used by the Chaos Experiment for invoking faults on resources.
     * @return builder
     */
    inline def chaosExperimentIdentityForFaults(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.ChaosExperimentPropertiesOfDrillArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.builder
      builder.chaosExperimentIdentityForFaults(args(argsBuilder).build)

    /**
     * @param identity Identity to use for Chaos Experiment operations.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.ChaosExperimentPropertiesOfDrillArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.inputs.ChaosResourcePropertiesOfDrillArgs.Builder)
    /**
     * @param chaosResourceIdentityForFaults Identity to be used by the Chaos Resource for invoking faults on resources.
     * @return builder
     */
    inline def chaosResourceIdentityForFaults(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.ChaosResourcePropertiesOfDrillArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.builder
      builder.chaosResourceIdentityForFaults(args(argsBuilder).build)

    /**
     * @param identity Identity to use for Chaos Resource operations.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.ChaosResourcePropertiesOfDrillArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.inputs.GoalAssignmentPropertiesArgs.Builder)
    /**
     * @param serviceLevelResources List of service level resources.
     * @return builder
     */
    inline def serviceLevelResources(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.ServiceLevelResourceArgs.Builder]*):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.GoalAssignmentPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.ServiceLevelResourceArgs.builder
      builder.serviceLevelResources(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.inputs.HealthModelPropertiesOfDrillArgs.Builder)
    /**
     * @param identity Identity to use for Health Model operations.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.HealthModelPropertiesOfDrillArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.inputs.MetricsPropertiesOfDrillArgs.Builder)
    /**
     * @param identity Identity to use for metrics operations.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.MetricsPropertiesOfDrillArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param metricsToTrack Metrics associated with this Drill. These will be tracked through the Drill Run.
     * @return builder
     */
    inline def metricsToTrack(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.MetricsToTrackArgs.Builder]*):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.MetricsPropertiesOfDrillArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.MetricsToTrackArgs.builder
      builder.metricsToTrack(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.inputs.MonitoringPropertiesOfDrillArgs.Builder)
    /**
     * @param identity Identity to use for Drill monitoring operations.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.MonitoringPropertiesOfDrillArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupCustomRunbookActionArgs.Builder)
    /**
     * @param associatedIdentity The identity associated with actionResourceId for RBAC.
     * @return builder
     */
    inline def associatedIdentity(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupCustomRunbookActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.builder
      builder.associatedIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupsSettingArgs.Builder)
    /**
     * @param additionalGroups Additional recovery orchestration group settings.
     * @return builder
     */
    inline def additionalGroups(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupArgs.Builder]*):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupsSettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupArgs.builder
      builder.additionalGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param defaultGroup The default recovery orchestration group setting. Every recovery orchestration plan has a default recovery orchestration group.
     * @return builder
     */
    inline def defaultGroup(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupsSettingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupArgs.builder
      builder.defaultGroup(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryPlanPropertiesArgs.Builder)
    /**
     * @param recoveryGroupsSetting Settings for the recovery orchestration groups associated with the recovery orchestration plan.
     * @return builder
     */
    inline def recoveryGroupsSetting(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupsSettingArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryPlanPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryGroupsSettingArgs.builder
      builder.recoveryGroupsSetting(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryPlanPropertiesOfDrillArgs.Builder)
    /**
     * @param identity Identity to use for RecoveryPlan operations.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryPlanPropertiesOfDrillArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.AssociatedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.inputs.RegionalDrillPropertiesArgs.Builder)
    /**
     * @param chaosExperimentProperties Chaos Experiment properties.
     * @return builder
     */
    inline def chaosExperimentProperties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.ChaosExperimentPropertiesOfDrillArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.RegionalDrillPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.ChaosExperimentPropertiesOfDrillArgs.builder
      builder.chaosExperimentProperties(args(argsBuilder).build)

    /**
     * @param chaosResourceProperties Chaos Resource properties.
     * @return builder
     */
    inline def chaosResourceProperties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.ChaosResourcePropertiesOfDrillArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.RegionalDrillPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.ChaosResourcePropertiesOfDrillArgs.builder
      builder.chaosResourceProperties(args(argsBuilder).build)

    /**
     * @param drillAssetProperties Properties for internal resources that are created for the Drill.
     * @return builder
     */
    inline def drillAssetProperties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.AssetPropertiesOfDrillArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.RegionalDrillPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.AssetPropertiesOfDrillArgs.builder
      builder.drillAssetProperties(args(argsBuilder).build)

    /**
     * @param healthModelProperties HealthModel properties.
     * @return builder
     */
    inline def healthModelProperties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.HealthModelPropertiesOfDrillArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.RegionalDrillPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.HealthModelPropertiesOfDrillArgs.builder
      builder.healthModelProperties(args(argsBuilder).build)

    /**
     * @param metricsProperties Metric properties.
     * @return builder
     */
    inline def metricsProperties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.MetricsPropertiesOfDrillArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.RegionalDrillPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.MetricsPropertiesOfDrillArgs.builder
      builder.metricsProperties(args(argsBuilder).build)

    /**
     * @param monitoringProperties Monitoring properties of the Drill.
     * @return builder
     */
    inline def monitoringProperties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.MonitoringPropertiesOfDrillArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.RegionalDrillPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.MonitoringPropertiesOfDrillArgs.builder
      builder.monitoringProperties(args(argsBuilder).build)

    /**
     * @param recoveryPlanProperties ROPlan properties.
     * @return builder
     */
    inline def recoveryPlanProperties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryPlanPropertiesOfDrillArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.RegionalDrillPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryPlanPropertiesOfDrillArgs.builder
      builder.recoveryPlanProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azureresiliencemanagement.inputs.ZonalDrillPropertiesArgs.Builder)
    /**
     * @param chaosExperimentProperties Chaos Experiment properties.
     * @return builder
     */
    inline def chaosExperimentProperties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.ChaosExperimentPropertiesOfDrillArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.ZonalDrillPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.ChaosExperimentPropertiesOfDrillArgs.builder
      builder.chaosExperimentProperties(args(argsBuilder).build)

    /**
     * @param chaosResourceProperties Chaos Resource properties.
     * @return builder
     */
    inline def chaosResourceProperties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.ChaosResourcePropertiesOfDrillArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.ZonalDrillPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.ChaosResourcePropertiesOfDrillArgs.builder
      builder.chaosResourceProperties(args(argsBuilder).build)

    /**
     * @param drillAssetProperties Properties for internal resources that are created for the Drill.
     * @return builder
     */
    inline def drillAssetProperties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.AssetPropertiesOfDrillArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.ZonalDrillPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.AssetPropertiesOfDrillArgs.builder
      builder.drillAssetProperties(args(argsBuilder).build)

    /**
     * @param healthModelProperties HealthModel properties.
     * @return builder
     */
    inline def healthModelProperties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.HealthModelPropertiesOfDrillArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.ZonalDrillPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.HealthModelPropertiesOfDrillArgs.builder
      builder.healthModelProperties(args(argsBuilder).build)

    /**
     * @param metricsProperties Metric properties.
     * @return builder
     */
    inline def metricsProperties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.MetricsPropertiesOfDrillArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.ZonalDrillPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.MetricsPropertiesOfDrillArgs.builder
      builder.metricsProperties(args(argsBuilder).build)

    /**
     * @param monitoringProperties Monitoring properties of the Drill.
     * @return builder
     */
    inline def monitoringProperties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.MonitoringPropertiesOfDrillArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.ZonalDrillPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.MonitoringPropertiesOfDrillArgs.builder
      builder.monitoringProperties(args(argsBuilder).build)

    /**
     * @param recoveryPlanProperties ROPlan properties.
     * @return builder
     */
    inline def recoveryPlanProperties(args: Endofunction[com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryPlanPropertiesOfDrillArgs.Builder]):
        com.pulumi.azurenative.azureresiliencemanagement.inputs.ZonalDrillPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azureresiliencemanagement.inputs.RecoveryPlanPropertiesOfDrillArgs.builder
      builder.recoveryPlanProperties(args(argsBuilder).build)
