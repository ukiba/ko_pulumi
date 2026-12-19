package org.ukiba.ko_pulumi
package aws

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object timestreaminfluxdb:
  /**
   * Resource for managing an Amazon Timestream for InfluxDB on-demand backup of a DB instance or DB cluster.
   * 
   * To configure recurring, automated backups instead, use the `dbBackupConfiguration` block on the `aws.timestreaminfluxdb.DbInstance` or `aws.timestreaminfluxdb.DbCluster` resource.
   */
  inline def DbBackup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.timestreaminfluxdb.DbBackupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.aws.timestreaminfluxdb.DbBackupArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, map =>
              if map.contains("Name") then map else map + ("Name" -> tagName))
      case None =>
    com.pulumi.aws.timestreaminfluxdb.DbBackup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Resource for managing an Amazon Timestream for InfluxDB read-replica cluster.
   * 
   * &gt; **NOTE:** This resource requires a subscription to [Timestream for InfluxDB Read Replicas (Add-On) on the AWS Marketplace](https://aws.amazon.com/marketplace/pp/prodview-lftzfxtb5xlv4?applicationId=AWS-Marketplace-Console&amp;ref_=beagle&amp;sr=0-2).
   */
  inline def DbCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.timestreaminfluxdb.DbClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.aws.timestreaminfluxdb.DbClusterArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, map =>
              if map.contains("Name") then map else map + ("Name" -> tagName))
      case None =>
    com.pulumi.aws.timestreaminfluxdb.DbCluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** Resource for managing an Amazon Timestream for InfluxDB database instance. */
  inline def DbInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.timestreaminfluxdb.DbInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.aws.timestreaminfluxdb.DbInstanceArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, map =>
              if map.contains("Name") then map else map + ("Name" -> tagName))
      case None =>
    com.pulumi.aws.timestreaminfluxdb.DbInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object TimestreaminfluxdbFunctions:
    /** Data source for listing Amazon Timestream for InfluxDB backups. */
    inline def getDbBackups(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.GetDbBackupsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.aws.timestreaminfluxdb.outputs.GetDbBackupsResult] =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.GetDbBackupsArgs.builder
      com.pulumi.aws.timestreaminfluxdb.TimestreaminfluxdbFunctions.getDbBackups(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /** Data source for listing Amazon Timestream for InfluxDB backups. */
    inline def getDbBackupsPlain(args: Endofunction[com.pulumi.aws.timestreaminfluxdb.inputs.GetDbBackupsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.aws.timestreaminfluxdb.outputs.GetDbBackupsResult] =
      val argsBuilder = com.pulumi.aws.timestreaminfluxdb.inputs.GetDbBackupsPlainArgs.builder
      com.pulumi.aws.timestreaminfluxdb.TimestreaminfluxdbFunctions.getDbBackupsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
