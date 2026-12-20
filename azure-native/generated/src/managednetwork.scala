package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object managednetwork:
  /**
   * The Managed Network resource
   * 
   * Uses Azure REST API version 2019-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2019-06-01-preview.
   */
  inline def ManagedNetwork(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetwork.ManagedNetworkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managednetwork.ManagedNetworkArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managednetwork.ManagedNetwork(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Managed Network Group resource
   * 
   * Uses Azure REST API version 2019-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2019-06-01-preview.
   */
  inline def ManagedNetworkGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetwork.ManagedNetworkGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.managednetwork.ManagedNetworkGroupArgs.builder
    com.pulumi.azurenative.managednetwork.ManagedNetworkGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Managed Network Peering Policy resource
   * 
   * Uses Azure REST API version 2019-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2019-06-01-preview.
   */
  inline def ManagedNetworkPeeringPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetwork.ManagedNetworkPeeringPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.managednetwork.ManagedNetworkPeeringPolicyArgs.builder
    com.pulumi.azurenative.managednetwork.ManagedNetworkPeeringPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ManagednetworkFunctions:
    /**
     * The Get ManagedNetworks operation gets a Managed Network Resource, specified by the resource group and Managed Network name
     * 
     * Uses Azure REST API version 2019-06-01-preview.
     */
    inline def getManagedNetwork(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.GetManagedNetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetwork.outputs.GetManagedNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.managednetwork.inputs.GetManagedNetworkArgs.builder
      com.pulumi.azurenative.managednetwork.ManagednetworkFunctions.getManagedNetwork(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The Get ManagedNetworks operation gets a Managed Network Resource, specified by the resource group and Managed Network name
     * 
     * Uses Azure REST API version 2019-06-01-preview.
     */
    inline def getManagedNetworkPlain(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.GetManagedNetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetwork.outputs.GetManagedNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.managednetwork.inputs.GetManagedNetworkPlainArgs.builder
      com.pulumi.azurenative.managednetwork.ManagednetworkFunctions.getManagedNetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The Get ManagedNetworkGroups operation gets a Managed Network Group specified by the resource group, Managed Network name, and group name
     * 
     * Uses Azure REST API version 2019-06-01-preview.
     */
    inline def getManagedNetworkGroup(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.GetManagedNetworkGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetwork.outputs.GetManagedNetworkGroupResult] =
      val argsBuilder = com.pulumi.azurenative.managednetwork.inputs.GetManagedNetworkGroupArgs.builder
      com.pulumi.azurenative.managednetwork.ManagednetworkFunctions.getManagedNetworkGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The Get ManagedNetworkGroups operation gets a Managed Network Group specified by the resource group, Managed Network name, and group name
     * 
     * Uses Azure REST API version 2019-06-01-preview.
     */
    inline def getManagedNetworkGroupPlain(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.GetManagedNetworkGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetwork.outputs.GetManagedNetworkGroupResult] =
      val argsBuilder = com.pulumi.azurenative.managednetwork.inputs.GetManagedNetworkGroupPlainArgs.builder
      com.pulumi.azurenative.managednetwork.ManagednetworkFunctions.getManagedNetworkGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The Get ManagedNetworkPeeringPolicies operation gets a Managed Network Peering Policy resource, specified by the  resource group, Managed Network name, and peering policy name
     * 
     * Uses Azure REST API version 2019-06-01-preview.
     */
    inline def getManagedNetworkPeeringPolicy(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.GetManagedNetworkPeeringPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetwork.outputs.GetManagedNetworkPeeringPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.managednetwork.inputs.GetManagedNetworkPeeringPolicyArgs.builder
      com.pulumi.azurenative.managednetwork.ManagednetworkFunctions.getManagedNetworkPeeringPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The Get ManagedNetworkPeeringPolicies operation gets a Managed Network Peering Policy resource, specified by the  resource group, Managed Network name, and peering policy name
     * 
     * Uses Azure REST API version 2019-06-01-preview.
     */
    inline def getManagedNetworkPeeringPolicyPlain(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.GetManagedNetworkPeeringPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetwork.outputs.GetManagedNetworkPeeringPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.managednetwork.inputs.GetManagedNetworkPeeringPolicyPlainArgs.builder
      com.pulumi.azurenative.managednetwork.ManagednetworkFunctions.getManagedNetworkPeeringPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the specified scope assignment.
     * 
     * Uses Azure REST API version 2019-06-01-preview.
     */
    inline def getScopeAssignment(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.GetScopeAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managednetwork.outputs.GetScopeAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.managednetwork.inputs.GetScopeAssignmentArgs.builder
      com.pulumi.azurenative.managednetwork.ManagednetworkFunctions.getScopeAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the specified scope assignment.
     * 
     * Uses Azure REST API version 2019-06-01-preview.
     */
    inline def getScopeAssignmentPlain(args: Endofunction[com.pulumi.azurenative.managednetwork.inputs.GetScopeAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managednetwork.outputs.GetScopeAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.managednetwork.inputs.GetScopeAssignmentPlainArgs.builder
      com.pulumi.azurenative.managednetwork.ManagednetworkFunctions.getScopeAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The Managed Network resource
   * 
   * Uses Azure REST API version 2019-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2019-06-01-preview.
   */
  inline def ScopeAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managednetwork.ScopeAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.managednetwork.ScopeAssignmentArgs.builder
    com.pulumi.azurenative.managednetwork.ScopeAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
