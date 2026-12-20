package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object scheduler:
  /**
   * Uses Azure REST API version 2016-03-01. In version 2.x of the Azure Native provider, it used API version 2016-03-01.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:scheduler:Job myresource1 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Scheduler/jobCollections/{jobCollectionName}/jobs/{jobName}
   * ```
   */
  inline def Job(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scheduler.JobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.scheduler.JobArgs.builder
    com.pulumi.azurenative.scheduler.Job(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2016-03-01. In version 2.x of the Azure Native provider, it used API version 2016-03-01.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:scheduler:JobCollection myresource1 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Scheduler/jobCollections/{jobCollectionName}
   * ```
   */
  inline def JobCollection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.scheduler.JobCollectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.scheduler.JobCollectionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.scheduler.JobCollection(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object SchedulerFunctions:
    /**
     * Gets a job.
     * 
     * Uses Azure REST API version 2016-03-01.
     */
    inline def getJob(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.GetJobArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scheduler.outputs.GetJobResult] =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.GetJobArgs.builder
      com.pulumi.azurenative.scheduler.SchedulerFunctions.getJob(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a job.
     * 
     * Uses Azure REST API version 2016-03-01.
     */
    inline def getJobPlain(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.GetJobPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scheduler.outputs.GetJobResult] =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.GetJobPlainArgs.builder
      com.pulumi.azurenative.scheduler.SchedulerFunctions.getJobPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a job collection.
     * 
     * Uses Azure REST API version 2016-03-01.
     */
    inline def getJobCollection(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.GetJobCollectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.scheduler.outputs.GetJobCollectionResult] =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.GetJobCollectionArgs.builder
      com.pulumi.azurenative.scheduler.SchedulerFunctions.getJobCollection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a job collection.
     * 
     * Uses Azure REST API version 2016-03-01.
     */
    inline def getJobCollectionPlain(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.GetJobCollectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.scheduler.outputs.GetJobCollectionResult] =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.GetJobCollectionPlainArgs.builder
      com.pulumi.azurenative.scheduler.SchedulerFunctions.getJobCollectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
