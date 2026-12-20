package org.ukiba.ko_pulumi
package azurenative

object horizondb_ext:
  extension (builder: com.pulumi.azurenative.horizondb.HorizonDbClusterArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.horizondb.inputs.HorizonDbClusterPropertiesArgs.Builder]):
        com.pulumi.azurenative.horizondb.HorizonDbClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.horizondb.inputs.HorizonDbClusterPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.horizondb.HorizonDbFirewallRuleArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.horizondb.inputs.HorizonDbFirewallRulePropertiesArgs.Builder]):
        com.pulumi.azurenative.horizondb.HorizonDbFirewallRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.horizondb.inputs.HorizonDbFirewallRulePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.horizondb.HorizonDbParameterGroupArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.horizondb.inputs.HorizonDbParameterGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.horizondb.HorizonDbParameterGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.horizondb.inputs.HorizonDbParameterGroupPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.horizondb.HorizonDbReplicaArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.horizondb.inputs.HorizonDbReplicaPropertiesArgs.Builder]):
        com.pulumi.azurenative.horizondb.HorizonDbReplicaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.horizondb.inputs.HorizonDbReplicaPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.horizondb.inputs.HorizonDbClusterPropertiesArgs.Builder)
    /**
     * @param parameterGroup Defines connection to a parameter group.
     * @return builder
     */
    inline def parameterGroup(args: Endofunction[com.pulumi.azurenative.horizondb.inputs.HorizonDbClusterParameterGroupConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.horizondb.inputs.HorizonDbClusterPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.horizondb.inputs.HorizonDbClusterParameterGroupConnectionPropertiesArgs.builder
      builder.parameterGroup(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.horizondb.inputs.HorizonDbParameterGroupPropertiesArgs.Builder)
    /**
     * @param parameters Parameters in the parameter group.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.horizondb.inputs.ParameterPropertiesArgs.Builder]*):
        com.pulumi.azurenative.horizondb.inputs.HorizonDbParameterGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.horizondb.inputs.ParameterPropertiesArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)
