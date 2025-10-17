package org.ukiba.ko_pulumi
package gcp

object resourcemanager_ext:
  extension (builder: com.pulumi.gcp.resourcemanager.BoundaryArgs.Builder)
    /**
     * @param resourceFilter The filter defining the criteria for descendant projects to be included
     * in the Boundary.
     * `tagValue` is the only part of the filter that can be changed after
     * creation, and it cannot be cleared.
     * Structure is documented below.
     * @return builder
     */
    inline def resourceFilter(args: Endofunction[com.pulumi.gcp.resourcemanager.inputs.BoundaryResourceFilterArgs.Builder]):
        com.pulumi.gcp.resourcemanager.BoundaryArgs.Builder =
      val argsBuilder = com.pulumi.gcp.resourcemanager.inputs.BoundaryResourceFilterArgs.builder
      builder.resourceFilter(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.resourcemanager.inputs.BoundaryResourceFilterArgs.Builder)
    /**
     * @param tagFilter A tag based filter. A project must match it to be included in the
     * Boundary.
     * Structure is documented below.
     * @return builder
     */
    inline def tagFilter(args: Endofunction[com.pulumi.gcp.resourcemanager.inputs.BoundaryResourceFilterTagFilterArgs.Builder]):
        com.pulumi.gcp.resourcemanager.inputs.BoundaryResourceFilterArgs.Builder =
      val argsBuilder = com.pulumi.gcp.resourcemanager.inputs.BoundaryResourceFilterTagFilterArgs.builder
      builder.tagFilter(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.resourcemanager.inputs.BoundaryState.Builder)
    /**
     * @param resourceFilter The filter defining the criteria for descendant projects to be included
     * in the Boundary.
     * `tagValue` is the only part of the filter that can be changed after
     * creation, and it cannot be cleared.
     * Structure is documented below.
     * @return builder
     */
    inline def resourceFilter(args: Endofunction[com.pulumi.gcp.resourcemanager.inputs.BoundaryResourceFilterArgs.Builder]):
        com.pulumi.gcp.resourcemanager.inputs.BoundaryState.Builder =
      val argsBuilder = com.pulumi.gcp.resourcemanager.inputs.BoundaryResourceFilterArgs.builder
      builder.resourceFilter(args(argsBuilder).build)
