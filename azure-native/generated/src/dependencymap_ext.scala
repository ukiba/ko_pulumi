package org.ukiba.ko_pulumi
package azurenative

object dependencymap_ext:
  extension (builder: com.pulumi.azurenative.dependencymap.DiscoverySourceArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.dependencymap.inputs.OffAzureDiscoverySourceResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.dependencymap.DiscoverySourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dependencymap.inputs.OffAzureDiscoverySourceResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dependencymap.inputs.DependencyProcessFilter.Builder)
    /**
     * @param processNameFilter Process name filter
     * @return builder
     */
    inline def processNameFilter(args: Endofunction[com.pulumi.azurenative.dependencymap.inputs.ProcessNameFilter.Builder]):
        com.pulumi.azurenative.dependencymap.inputs.DependencyProcessFilter.Builder =
      val argsBuilder = com.pulumi.azurenative.dependencymap.inputs.ProcessNameFilter.builder
      builder.processNameFilter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dependencymap.inputs.DependencyProcessFilterArgs.Builder)
    /**
     * @param processNameFilter Process name filter
     * @return builder
     */
    inline def processNameFilter(args: Endofunction[com.pulumi.azurenative.dependencymap.inputs.ProcessNameFilterArgs.Builder]):
        com.pulumi.azurenative.dependencymap.inputs.DependencyProcessFilterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dependencymap.inputs.ProcessNameFilterArgs.builder
      builder.processNameFilter(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dependencymap.inputs.GetMapDependencyViewForAllMachinesArgs.Builder)
    /**
     * @param filters Filters for GetDependencyViewForAllMachines
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.azurenative.dependencymap.inputs.DependencyProcessFilterArgs.Builder]):
        com.pulumi.azurenative.dependencymap.inputs.GetMapDependencyViewForAllMachinesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dependencymap.inputs.DependencyProcessFilterArgs.builder
      builder.filters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dependencymap.inputs.GetMapDependencyViewForAllMachinesPlainArgs.Builder)
    /**
     * @param filters Filters for GetDependencyViewForAllMachines
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.azurenative.dependencymap.inputs.DependencyProcessFilter.Builder]):
        com.pulumi.azurenative.dependencymap.inputs.GetMapDependencyViewForAllMachinesPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dependencymap.inputs.DependencyProcessFilter.builder
      builder.filters(args(argsBuilder).build)
