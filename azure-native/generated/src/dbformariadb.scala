package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object dbformariadb:
  /**
   * Represents a Configuration.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def Configuration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformariadb.ConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformariadb.ConfigurationArgs.builder
    com.pulumi.azurenative.dbformariadb.Configuration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Database.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def Database(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformariadb.DatabaseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformariadb.DatabaseArgs.builder
    com.pulumi.azurenative.dbformariadb.Database(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DbformariadbFunctions:
    /**
     * Gets information about a configuration of server.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getConfiguration(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.GetConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformariadb.outputs.GetConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.GetConfigurationArgs.builder
      com.pulumi.azurenative.dbformariadb.DbformariadbFunctions.getConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a configuration of server.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getConfigurationPlain(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.GetConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformariadb.outputs.GetConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.GetConfigurationPlainArgs.builder
      com.pulumi.azurenative.dbformariadb.DbformariadbFunctions.getConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a database.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getDatabase(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.GetDatabaseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformariadb.outputs.GetDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.GetDatabaseArgs.builder
      com.pulumi.azurenative.dbformariadb.DbformariadbFunctions.getDatabase(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a database.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getDatabasePlain(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.GetDatabasePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformariadb.outputs.GetDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.GetDatabasePlainArgs.builder
      com.pulumi.azurenative.dbformariadb.DbformariadbFunctions.getDatabasePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a server firewall rule.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getFirewallRule(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.GetFirewallRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformariadb.outputs.GetFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.GetFirewallRuleArgs.builder
      com.pulumi.azurenative.dbformariadb.DbformariadbFunctions.getFirewallRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a server firewall rule.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getFirewallRulePlain(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.GetFirewallRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformariadb.outputs.GetFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.GetFirewallRulePlainArgs.builder
      com.pulumi.azurenative.dbformariadb.DbformariadbFunctions.getFirewallRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformariadb.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.dbformariadb.DbformariadbFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformariadb.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.dbformariadb.DbformariadbFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about a server.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getServer(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.GetServerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformariadb.outputs.GetServerResult] =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.GetServerArgs.builder
      com.pulumi.azurenative.dbformariadb.DbformariadbFunctions.getServer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about a server.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getServerPlain(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.GetServerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformariadb.outputs.GetServerResult] =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.GetServerPlainArgs.builder
      com.pulumi.azurenative.dbformariadb.DbformariadbFunctions.getServerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a virtual network rule.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getVirtualNetworkRule(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.GetVirtualNetworkRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dbformariadb.outputs.GetVirtualNetworkRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.GetVirtualNetworkRuleArgs.builder
      com.pulumi.azurenative.dbformariadb.DbformariadbFunctions.getVirtualNetworkRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a virtual network rule.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getVirtualNetworkRulePlain(args: Endofunction[com.pulumi.azurenative.dbformariadb.inputs.GetVirtualNetworkRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dbformariadb.outputs.GetVirtualNetworkRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dbformariadb.inputs.GetVirtualNetworkRulePlainArgs.builder
      com.pulumi.azurenative.dbformariadb.DbformariadbFunctions.getVirtualNetworkRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Represents a server firewall rule.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def FirewallRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformariadb.FirewallRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformariadb.FirewallRuleArgs.builder
    com.pulumi.azurenative.dbformariadb.FirewallRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A private endpoint connection
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformariadb.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformariadb.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.dbformariadb.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a server.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def Server(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformariadb.ServerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dbformariadb.ServerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dbformariadb.Server(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A virtual network rule.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def VirtualNetworkRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dbformariadb.VirtualNetworkRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dbformariadb.VirtualNetworkRuleArgs.builder
    com.pulumi.azurenative.dbformariadb.VirtualNetworkRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
