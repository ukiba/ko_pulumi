package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object databasefleetmanager:
  object DatabasefleetmanagerFunctions:
    /**
     * Gets a firewall rule.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     */
    inline def getFirewallRule(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.GetFirewallRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databasefleetmanager.outputs.GetFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.GetFirewallRuleArgs.builder
      com.pulumi.azurenative.databasefleetmanager.DatabasefleetmanagerFunctions.getFirewallRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a firewall rule.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     */
    inline def getFirewallRulePlain(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.GetFirewallRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databasefleetmanager.outputs.GetFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.GetFirewallRulePlainArgs.builder
      com.pulumi.azurenative.databasefleetmanager.DatabasefleetmanagerFunctions.getFirewallRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a fleet resource.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     */
    inline def getFleet(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databasefleetmanager.outputs.GetFleetResult] =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetArgs.builder
      com.pulumi.azurenative.databasefleetmanager.DatabasefleetmanagerFunctions.getFleet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a fleet resource.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     */
    inline def getFleetPlain(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databasefleetmanager.outputs.GetFleetResult] =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetPlainArgs.builder
      com.pulumi.azurenative.databasefleetmanager.DatabasefleetmanagerFunctions.getFleetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a fleet database.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     */
    inline def getFleetDatabase(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetDatabaseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databasefleetmanager.outputs.GetFleetDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetDatabaseArgs.builder
      com.pulumi.azurenative.databasefleetmanager.DatabasefleetmanagerFunctions.getFleetDatabase(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a fleet database.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     */
    inline def getFleetDatabasePlain(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetDatabasePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databasefleetmanager.outputs.GetFleetDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetDatabasePlainArgs.builder
      com.pulumi.azurenative.databasefleetmanager.DatabasefleetmanagerFunctions.getFleetDatabasePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a tier resource.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     */
    inline def getFleetTier(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetTierArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databasefleetmanager.outputs.GetFleetTierResult] =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetTierArgs.builder
      com.pulumi.azurenative.databasefleetmanager.DatabasefleetmanagerFunctions.getFleetTier(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a tier resource.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     */
    inline def getFleetTierPlain(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetTierPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databasefleetmanager.outputs.GetFleetTierResult] =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetTierPlainArgs.builder
      com.pulumi.azurenative.databasefleetmanager.DatabasefleetmanagerFunctions.getFleetTierPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets fleetspace resource.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     */
    inline def getFleetspace(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databasefleetmanager.outputs.GetFleetspaceResult] =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetspaceArgs.builder
      com.pulumi.azurenative.databasefleetmanager.DatabasefleetmanagerFunctions.getFleetspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets fleetspace resource.
     * 
     * Uses Azure REST API version 2025-02-01-preview.
     */
    inline def getFleetspacePlain(args: Endofunction[com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databasefleetmanager.outputs.GetFleetspaceResult] =
      val argsBuilder = com.pulumi.azurenative.databasefleetmanager.inputs.GetFleetspacePlainArgs.builder
      com.pulumi.azurenative.databasefleetmanager.DatabasefleetmanagerFunctions.getFleetspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A firewall rule.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2025-02-01-preview.
   */
  inline def FirewallRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databasefleetmanager.FirewallRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.databasefleetmanager.FirewallRuleArgs.builder
    com.pulumi.azurenative.databasefleetmanager.FirewallRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Database Fleet.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2025-02-01-preview.
   */
  inline def Fleet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databasefleetmanager.FleetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.databasefleetmanager.FleetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.databasefleetmanager.Fleet(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A fleet database.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2025-02-01-preview.
   */
  inline def FleetDatabase(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databasefleetmanager.FleetDatabaseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.databasefleetmanager.FleetDatabaseArgs.builder
    com.pulumi.azurenative.databasefleetmanager.FleetDatabase(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A SQL Database Fleet tier.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2025-02-01-preview.
   */
  inline def FleetTier(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databasefleetmanager.FleetTierArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.databasefleetmanager.FleetTierArgs.builder
    com.pulumi.azurenative.databasefleetmanager.FleetTier(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A fleetspace.
   * 
   * Uses Azure REST API version 2025-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2025-02-01-preview.
   */
  inline def Fleetspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databasefleetmanager.FleetspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.databasefleetmanager.FleetspaceArgs.builder
    com.pulumi.azurenative.databasefleetmanager.Fleetspace(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
