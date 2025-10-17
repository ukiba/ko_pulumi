package org.ukiba.ko_pulumi
package gcp

import com.pulumi.resources.CustomResourceOptions

object dataflow:
  /**
   * A regional Dataflow Config Store setting on a project, folder, or organization.
   * 
   * To get more information about ConfigStoreSetting, see:
   * 
   * * [API documentation](https://cloud.google.com/dataflow/docs/reference/rest/v1b3/projects.locations.configStoreSettings)
   * * How-to Guides
   *     * [Dataflow Config Store Settings](https://cloud.google.com/dataflow/docs/guides/config-store-settings)
   */
  inline def ConfigStoreSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.dataflow.ConfigStoreSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.dataflow.ConfigStoreSettingArgs.builder
    com.pulumi.gcp.dataflow.ConfigStoreSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Creates a [Flex Template](https://cloud.google.com/dataflow/docs/guides/templates/using-flex-templates)
   * job on Dataflow, which is an implementation of Apache Beam running on Google
   * Compute Engine. For more information see the official documentation for [Beam](https://beam.apache.org)
   * and [Dataflow](https://cloud.google.com/dataflow/).
   */
  inline def FlexTemplateJob(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.dataflow.FlexTemplateJobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.gcp.dataflow.FlexTemplateJobArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.gcp.dataflow.FlexTemplateJob(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Creates a job on Dataflow, which is an implementation of Apache Beam running on Google Compute Engine. For more information see
   * the official documentation for
   * [Beam](https://beam.apache.org) and [Dataflow](https://cloud.google.com/dataflow/).
   */
  inline def Job(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.dataflow.JobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.gcp.dataflow.JobArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.gcp.dataflow.Job(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The main pipeline entity and all the necessary metadata for launching and managing linked jobs.
   * 
   * To get more information about Pipeline, see:
   * 
   * * [API documentation](https://cloud.google.com/dataflow/docs/reference/data-pipelines/rest/v1/projects.locations.pipelines)
   * * How-to Guides
   *     * [Official Documentation](https://cloud.google.com/dataflow)
   */
  inline def Pipeline(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.dataflow.PipelineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.gcp.dataflow.PipelineArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.gcp.dataflow.Pipeline(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
