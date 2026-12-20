package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object azuredata:
  object AzuredataFunctions:
    /**
     * Gets a SQL Server.
     * 
     * Uses Azure REST API version 2019-07-24-preview.
     */
    inline def getSqlServer(args: Endofunction[com.pulumi.azurenative.azuredata.inputs.GetSqlServerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredata.outputs.GetSqlServerResult] =
      val argsBuilder = com.pulumi.azurenative.azuredata.inputs.GetSqlServerArgs.builder
      com.pulumi.azurenative.azuredata.AzuredataFunctions.getSqlServer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a SQL Server.
     * 
     * Uses Azure REST API version 2019-07-24-preview.
     */
    inline def getSqlServerPlain(args: Endofunction[com.pulumi.azurenative.azuredata.inputs.GetSqlServerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredata.outputs.GetSqlServerResult] =
      val argsBuilder = com.pulumi.azurenative.azuredata.inputs.GetSqlServerPlainArgs.builder
      com.pulumi.azurenative.azuredata.AzuredataFunctions.getSqlServerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a SQL Server registration.
     * 
     * Uses Azure REST API version 2019-07-24-preview.
     */
    inline def getSqlServerRegistration(args: Endofunction[com.pulumi.azurenative.azuredata.inputs.GetSqlServerRegistrationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredata.outputs.GetSqlServerRegistrationResult] =
      val argsBuilder = com.pulumi.azurenative.azuredata.inputs.GetSqlServerRegistrationArgs.builder
      com.pulumi.azurenative.azuredata.AzuredataFunctions.getSqlServerRegistration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a SQL Server registration.
     * 
     * Uses Azure REST API version 2019-07-24-preview.
     */
    inline def getSqlServerRegistrationPlain(args: Endofunction[com.pulumi.azurenative.azuredata.inputs.GetSqlServerRegistrationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredata.outputs.GetSqlServerRegistrationResult] =
      val argsBuilder = com.pulumi.azurenative.azuredata.inputs.GetSqlServerRegistrationPlainArgs.builder
      com.pulumi.azurenative.azuredata.AzuredataFunctions.getSqlServerRegistrationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A SQL server.
   * 
   * Uses Azure REST API version 2019-07-24-preview. In version 2.x of the Azure Native provider, it used API version 2019-07-24-preview.
   */
  inline def SqlServer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azuredata.SqlServerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.azuredata.SqlServerArgs.builder
    com.pulumi.azurenative.azuredata.SqlServer(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A SQL server registration.
   * 
   * Uses Azure REST API version 2019-07-24-preview. In version 2.x of the Azure Native provider, it used API version 2019-07-24-preview.
   */
  inline def SqlServerRegistration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azuredata.SqlServerRegistrationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azuredata.SqlServerRegistrationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azuredata.SqlServerRegistration(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
