package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object horizondb:
  /**
   * Represents the HorizonDB cluster.
   * 
   * Uses Azure REST API version 2026-01-20-preview.
   */
  inline def HorizonDbCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.horizondb.HorizonDbClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.horizondb.HorizonDbClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.horizondb.HorizonDbCluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents the HorizonDB firewall rule.
   * 
   * Uses Azure REST API version 2026-01-20-preview.
   */
  inline def HorizonDbFirewallRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.horizondb.HorizonDbFirewallRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.horizondb.HorizonDbFirewallRuleArgs.builder
    com.pulumi.azurenative.horizondb.HorizonDbFirewallRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents the HorizonDB parameter group.
   * 
   * Uses Azure REST API version 2026-01-20-preview.
   */
  inline def HorizonDbParameterGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.horizondb.HorizonDbParameterGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.horizondb.HorizonDbParameterGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.horizondb.HorizonDbParameterGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents the HorizonDB replica.
   * 
   * Uses Azure REST API version 2026-01-20-preview.
   */
  inline def HorizonDbReplica(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.horizondb.HorizonDbReplicaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.horizondb.HorizonDbReplicaArgs.builder
    com.pulumi.azurenative.horizondb.HorizonDbReplica(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object HorizondbFunctions:
    /**
     * Gets information about a HorizonDB cluster.
     * 
     * Uses Azure REST API version 2026-01-20-preview.
     */
    inline def getHorizonDbCluster(args: Endofunction[com.pulumi.azurenative.horizondb.inputs.GetHorizonDbClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.horizondb.outputs.GetHorizonDbClusterResult] =
      val argsBuilder = com.pulumi.azurenative.horizondb.inputs.GetHorizonDbClusterArgs.builder
      com.pulumi.azurenative.horizondb.HorizondbFunctions.getHorizonDbCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a HorizonDB cluster.
     * 
     * Uses Azure REST API version 2026-01-20-preview.
     */
    inline def getHorizonDbClusterPlain(args: Endofunction[com.pulumi.azurenative.horizondb.inputs.GetHorizonDbClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.horizondb.outputs.GetHorizonDbClusterResult] =
      val argsBuilder = com.pulumi.azurenative.horizondb.inputs.GetHorizonDbClusterPlainArgs.builder
      com.pulumi.azurenative.horizondb.HorizondbFunctions.getHorizonDbClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a HorizonDB firewall rule.
     * 
     * Uses Azure REST API version 2026-01-20-preview.
     */
    inline def getHorizonDbFirewallRule(args: Endofunction[com.pulumi.azurenative.horizondb.inputs.GetHorizonDbFirewallRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.horizondb.outputs.GetHorizonDbFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.horizondb.inputs.GetHorizonDbFirewallRuleArgs.builder
      com.pulumi.azurenative.horizondb.HorizondbFunctions.getHorizonDbFirewallRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a HorizonDB firewall rule.
     * 
     * Uses Azure REST API version 2026-01-20-preview.
     */
    inline def getHorizonDbFirewallRulePlain(args: Endofunction[com.pulumi.azurenative.horizondb.inputs.GetHorizonDbFirewallRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.horizondb.outputs.GetHorizonDbFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.horizondb.inputs.GetHorizonDbFirewallRulePlainArgs.builder
      com.pulumi.azurenative.horizondb.HorizondbFunctions.getHorizonDbFirewallRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a HorizonDB parameter group.
     * 
     * Uses Azure REST API version 2026-01-20-preview.
     */
    inline def getHorizonDbParameterGroup(args: Endofunction[com.pulumi.azurenative.horizondb.inputs.GetHorizonDbParameterGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.horizondb.outputs.GetHorizonDbParameterGroupResult] =
      val argsBuilder = com.pulumi.azurenative.horizondb.inputs.GetHorizonDbParameterGroupArgs.builder
      com.pulumi.azurenative.horizondb.HorizondbFunctions.getHorizonDbParameterGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a HorizonDB parameter group.
     * 
     * Uses Azure REST API version 2026-01-20-preview.
     */
    inline def getHorizonDbParameterGroupPlain(args: Endofunction[com.pulumi.azurenative.horizondb.inputs.GetHorizonDbParameterGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.horizondb.outputs.GetHorizonDbParameterGroupResult] =
      val argsBuilder = com.pulumi.azurenative.horizondb.inputs.GetHorizonDbParameterGroupPlainArgs.builder
      com.pulumi.azurenative.horizondb.HorizondbFunctions.getHorizonDbParameterGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a HorizonDB replica.
     * 
     * Uses Azure REST API version 2026-01-20-preview.
     */
    inline def getHorizonDbReplica(args: Endofunction[com.pulumi.azurenative.horizondb.inputs.GetHorizonDbReplicaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.horizondb.outputs.GetHorizonDbReplicaResult] =
      val argsBuilder = com.pulumi.azurenative.horizondb.inputs.GetHorizonDbReplicaArgs.builder
      com.pulumi.azurenative.horizondb.HorizondbFunctions.getHorizonDbReplica(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a HorizonDB replica.
     * 
     * Uses Azure REST API version 2026-01-20-preview.
     */
    inline def getHorizonDbReplicaPlain(args: Endofunction[com.pulumi.azurenative.horizondb.inputs.GetHorizonDbReplicaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.horizondb.outputs.GetHorizonDbReplicaResult] =
      val argsBuilder = com.pulumi.azurenative.horizondb.inputs.GetHorizonDbReplicaPlainArgs.builder
      com.pulumi.azurenative.horizondb.HorizondbFunctions.getHorizonDbReplicaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
