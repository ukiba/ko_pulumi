package org.ukiba.ko_pulumi
package azurenative

object impact_ext:
  extension (builder: com.pulumi.azurenative.impact.ConnectorArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.impact.inputs.ConnectorPropertiesArgs.Builder]):
        com.pulumi.azurenative.impact.ConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.ConnectorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.impact.InsightArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.impact.inputs.InsightPropertiesArgs.Builder]):
        com.pulumi.azurenative.impact.InsightArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.InsightPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.impact.WorkloadImpactArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.impact.inputs.WorkloadImpactPropertiesArgs.Builder]):
        com.pulumi.azurenative.impact.WorkloadImpactArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.WorkloadImpactPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.impact.inputs.ConnectivityArgs.Builder)
    /**
     * @param source Source from which the connection was attempted
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.impact.inputs.SourceOrTargetArgs.Builder]):
        com.pulumi.azurenative.impact.inputs.ConnectivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.SourceOrTargetArgs.builder
      builder.source(args(argsBuilder).build)

    /**
     * @param target target which connection was attempted
     * @return builder
     */
    inline def target(args: Endofunction[com.pulumi.azurenative.impact.inputs.SourceOrTargetArgs.Builder]):
        com.pulumi.azurenative.impact.inputs.ConnectivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.SourceOrTargetArgs.builder
      builder.target(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.impact.inputs.InsightPropertiesArgs.Builder)
    /**
     * @param content Contains title &amp; description for the insight
     * @return builder
     */
    inline def content(args: Endofunction[com.pulumi.azurenative.impact.inputs.ContentArgs.Builder]):
        com.pulumi.azurenative.impact.inputs.InsightPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.ContentArgs.builder
      builder.content(args(argsBuilder).build)

    /**
     * @param impact details of of the impact for which insight has been generated.
     * @return builder
     */
    inline def impact(args: Endofunction[com.pulumi.azurenative.impact.inputs.ImpactDetailsArgs.Builder]):
        com.pulumi.azurenative.impact.inputs.InsightPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.ImpactDetailsArgs.builder
      builder.impact(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.impact.inputs.PerformanceArgs.Builder)
    /**
     * @param expectedValueRange Max and Min Threshold values for the metric
     * @return builder
     */
    inline def expectedValueRange(args: Endofunction[com.pulumi.azurenative.impact.inputs.ExpectedValueRangeArgs.Builder]):
        com.pulumi.azurenative.impact.inputs.PerformanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.ExpectedValueRangeArgs.builder
      builder.expectedValueRange(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.impact.inputs.WorkloadImpactPropertiesArgs.Builder)
    /**
     * @param clientIncidentDetails Client incident details ex: incidentId , incident source
     * @return builder
     */
    inline def clientIncidentDetails(args: Endofunction[com.pulumi.azurenative.impact.inputs.ClientIncidentDetailsArgs.Builder]):
        com.pulumi.azurenative.impact.inputs.WorkloadImpactPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.ClientIncidentDetailsArgs.builder
      builder.clientIncidentDetails(args(argsBuilder).build)

    /**
     * @param connectivity Details about connectivity issue. Applicable when root resource causing the issue is not identified. For example, when a VM is impacted due to a network issue, the impacted resource is identified as the VM, but the root cause is the network. In such cases, the connectivity field will have the details about the network issue
     * @return builder
     */
    inline def connectivity(args: Endofunction[com.pulumi.azurenative.impact.inputs.ConnectivityArgs.Builder]):
        com.pulumi.azurenative.impact.inputs.WorkloadImpactPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.ConnectivityArgs.builder
      builder.connectivity(args(argsBuilder).build)

    /**
     * @param errorDetails ARM error code and error message associated with the impact
     * @return builder
     */
    inline def errorDetails(args: Endofunction[com.pulumi.azurenative.impact.inputs.ErrorDetailPropertiesArgs.Builder]):
        com.pulumi.azurenative.impact.inputs.WorkloadImpactPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.ErrorDetailPropertiesArgs.builder
      builder.errorDetails(args(argsBuilder).build)

    /**
     * @param performance Details about performance issue. Applicable for performance impacts.
     * @return builder
     */
    inline def performance(args: Endofunction[com.pulumi.azurenative.impact.inputs.PerformanceArgs.Builder]*):
        com.pulumi.azurenative.impact.inputs.WorkloadImpactPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.impact.inputs.PerformanceArgs.builder
      builder.performance(args.map(_(argsBuilder).build)*)

    /**
     * @param workload Information about the impacted workload
     * @return builder
     */
    inline def workload(args: Endofunction[com.pulumi.azurenative.impact.inputs.WorkloadArgs.Builder]):
        com.pulumi.azurenative.impact.inputs.WorkloadImpactPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.impact.inputs.WorkloadArgs.builder
      builder.workload(args(argsBuilder).build)
