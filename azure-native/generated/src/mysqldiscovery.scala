package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object mysqldiscovery:
  /**
   * The MySQLServer resource definition.
   * 
   * Uses Azure REST API version 2024-09-30-preview. In version 2.x of the Azure Native provider, it used API version 2024-09-30-preview.
   */
  inline def MySQLServer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.mysqldiscovery.MySQLServerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.mysqldiscovery.MySQLServerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.mysqldiscovery.MySQLServer(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The MySQLSite resource definition.
   * 
   * Uses Azure REST API version 2024-09-30-preview. In version 2.x of the Azure Native provider, it used API version 2024-09-30-preview.
   */
  inline def MySQLSite(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.mysqldiscovery.MySQLSiteArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.mysqldiscovery.MySQLSiteArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.mysqldiscovery.MySQLSite(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object MysqldiscoveryFunctions:
    /**
     * Gets the MySQLServers resource.
     * 
     * Uses Azure REST API version 2024-09-30-preview.
     */
    inline def getMySQLServer(args: Endofunction[com.pulumi.azurenative.mysqldiscovery.inputs.GetMySQLServerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.mysqldiscovery.outputs.GetMySQLServerResult] =
      val argsBuilder = com.pulumi.azurenative.mysqldiscovery.inputs.GetMySQLServerArgs.builder
      com.pulumi.azurenative.mysqldiscovery.MysqldiscoveryFunctions.getMySQLServer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the MySQLServers resource.
     * 
     * Uses Azure REST API version 2024-09-30-preview.
     */
    inline def getMySQLServerPlain(args: Endofunction[com.pulumi.azurenative.mysqldiscovery.inputs.GetMySQLServerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.mysqldiscovery.outputs.GetMySQLServerResult] =
      val argsBuilder = com.pulumi.azurenative.mysqldiscovery.inputs.GetMySQLServerPlainArgs.builder
      com.pulumi.azurenative.mysqldiscovery.MysqldiscoveryFunctions.getMySQLServerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the MySQLSites resource.
     * 
     * Uses Azure REST API version 2024-09-30-preview.
     */
    inline def getMySQLSite(args: Endofunction[com.pulumi.azurenative.mysqldiscovery.inputs.GetMySQLSiteArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.mysqldiscovery.outputs.GetMySQLSiteResult] =
      val argsBuilder = com.pulumi.azurenative.mysqldiscovery.inputs.GetMySQLSiteArgs.builder
      com.pulumi.azurenative.mysqldiscovery.MysqldiscoveryFunctions.getMySQLSite(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the MySQLSites resource.
     * 
     * Uses Azure REST API version 2024-09-30-preview.
     */
    inline def getMySQLSitePlain(args: Endofunction[com.pulumi.azurenative.mysqldiscovery.inputs.GetMySQLSitePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.mysqldiscovery.outputs.GetMySQLSiteResult] =
      val argsBuilder = com.pulumi.azurenative.mysqldiscovery.inputs.GetMySQLSitePlainArgs.builder
      com.pulumi.azurenative.mysqldiscovery.MysqldiscoveryFunctions.getMySQLSitePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
