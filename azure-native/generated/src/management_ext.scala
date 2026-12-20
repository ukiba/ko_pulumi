package org.ukiba.ko_pulumi
package azurenative

object management_ext:
  extension (builder: com.pulumi.azurenative.management.ManagementGroupArgs.Builder)
    /**
     * @param details The details of a management group used during creation.
     * @return builder
     */
    inline def details(args: Endofunction[com.pulumi.azurenative.management.inputs.CreateManagementGroupDetailsArgs.Builder]):
        com.pulumi.azurenative.management.ManagementGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.management.inputs.CreateManagementGroupDetailsArgs.builder
      builder.details(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.management.ServiceGroupArgs.Builder)
    /**
     * @param properties ServiceGroup creation request body parameters.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.management.inputs.ServiceGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.management.ServiceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.management.inputs.ServiceGroupPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.management.inputs.CreateManagementGroupDetailsArgs.Builder)
    /**
     * @param parent (Optional) The ID of the parent management group used during creation.
     * @return builder
     */
    inline def parent(args: Endofunction[com.pulumi.azurenative.management.inputs.CreateParentGroupInfoArgs.Builder]):
        com.pulumi.azurenative.management.inputs.CreateManagementGroupDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.management.inputs.CreateParentGroupInfoArgs.builder
      builder.parent(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.management.inputs.ServiceGroupPropertiesArgs.Builder)
    /**
     * @param parent The details of the parent serviceGroup.
     * @return builder
     */
    inline def parent(args: Endofunction[com.pulumi.azurenative.management.inputs.ParentServiceGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.management.inputs.ServiceGroupPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.management.inputs.ParentServiceGroupPropertiesArgs.builder
      builder.parent(args(argsBuilder).build)
