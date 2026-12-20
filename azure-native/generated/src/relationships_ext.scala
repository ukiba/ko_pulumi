package org.ukiba.ko_pulumi
package azurenative

object relationships_ext:
  extension (builder: com.pulumi.azurenative.relationships.DependencyOfRelationshipArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.relationships.inputs.DependencyOfRelationshipPropertiesArgs.Builder]):
        com.pulumi.azurenative.relationships.DependencyOfRelationshipArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.relationships.inputs.DependencyOfRelationshipPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.relationships.ServiceGroupMemberRelationshipArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.relationships.inputs.ServiceGroupMemberRelationshipPropertiesArgs.Builder]):
        com.pulumi.azurenative.relationships.ServiceGroupMemberRelationshipArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.relationships.inputs.ServiceGroupMemberRelationshipPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)
