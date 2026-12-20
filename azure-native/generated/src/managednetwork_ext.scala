package org.ukiba.ko_pulumi
package azurenative

object managednetwork_ext:
  extension (builder: com.pulumi.azurenative.managednetwork.ManagedNetworkArgs.Builder)
    /**
     * @param scope The collection of management groups, subscriptions, virtual networks, and subnets by the Managed Network. This is a read-only property that is reflective of all ScopeAssignments for this Managed Network
     * @return builder
     */
    inline def scope(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.ScopeArgs.Builder]):
        com.pulumi.azurenative.managednetwork.ManagedNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetwork.inputs.ScopeArgs.builder
      builder.scope(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetwork.ManagedNetworkGroupArgs.Builder)
    /**
     * @param managementGroups The collection of management groups covered by the Managed Network
     * @return builder
     */
    inline def managementGroups(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.Builder]*):
        com.pulumi.azurenative.managednetwork.ManagedNetworkGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.builder
      builder.managementGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param subnets The collection of  subnets covered by the Managed Network
     * @return builder
     */
    inline def subnets(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.Builder]*):
        com.pulumi.azurenative.managednetwork.ManagedNetworkGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.builder
      builder.subnets(args.map(_(argsBuilder).build)*)

    /**
     * @param subscriptions The collection of subscriptions covered by the Managed Network
     * @return builder
     */
    inline def subscriptions(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.Builder]*):
        com.pulumi.azurenative.managednetwork.ManagedNetworkGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.builder
      builder.subscriptions(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetworks The collection of virtual nets covered by the Managed Network
     * @return builder
     */
    inline def virtualNetworks(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.Builder]*):
        com.pulumi.azurenative.managednetwork.ManagedNetworkGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.builder
      builder.virtualNetworks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetwork.ManagedNetworkPeeringPolicyArgs.Builder)
    /**
     * @param properties Gets or sets the properties of a Managed Network Policy
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.ManagedNetworkPeeringPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.managednetwork.ManagedNetworkPeeringPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetwork.inputs.ManagedNetworkPeeringPolicyPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.managednetwork.inputs.ManagedNetworkPeeringPolicyPropertiesArgs.Builder)
    /**
     * @param hub Gets or sets the hub virtual network ID
     * @return builder
     */
    inline def hub(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.Builder]):
        com.pulumi.azurenative.managednetwork.inputs.ManagedNetworkPeeringPolicyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.builder
      builder.hub(args(argsBuilder).build)

    /**
     * @param mesh Gets or sets the mesh group IDs
     * @return builder
     */
    inline def mesh(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.Builder]*):
        com.pulumi.azurenative.managednetwork.inputs.ManagedNetworkPeeringPolicyPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.builder
      builder.mesh(args.map(_(argsBuilder).build)*)

    /**
     * @param spokes Gets or sets the spokes group IDs
     * @return builder
     */
    inline def spokes(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.Builder]*):
        com.pulumi.azurenative.managednetwork.inputs.ManagedNetworkPeeringPolicyPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.builder
      builder.spokes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.managednetwork.inputs.ScopeArgs.Builder)
    /**
     * @param managementGroups The collection of management groups covered by the Managed Network
     * @return builder
     */
    inline def managementGroups(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.Builder]*):
        com.pulumi.azurenative.managednetwork.inputs.ScopeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.builder
      builder.managementGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param subnets The collection of  subnets covered by the Managed Network
     * @return builder
     */
    inline def subnets(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.Builder]*):
        com.pulumi.azurenative.managednetwork.inputs.ScopeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.builder
      builder.subnets(args.map(_(argsBuilder).build)*)

    /**
     * @param subscriptions The collection of subscriptions covered by the Managed Network
     * @return builder
     */
    inline def subscriptions(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.Builder]*):
        com.pulumi.azurenative.managednetwork.inputs.ScopeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.builder
      builder.subscriptions(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetworks The collection of virtual nets covered by the Managed Network
     * @return builder
     */
    inline def virtualNetworks(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.Builder]*):
        com.pulumi.azurenative.managednetwork.inputs.ScopeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.managednetwork.inputs.ResourceIdArgs.builder
      builder.virtualNetworks(args.map(_(argsBuilder).build)*)
