package org.ukiba.ko_pulumi
package gcp

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object datalineage:
  /**
   * Configuration for Data Lineage.
   * 
   * Defines configuration options for Lineage customers to control behavior of
   * lineage systems.
   * 
   * To get more information about Config, see:
   * 
   * * [API documentation](https://docs.cloud.google.com/dataplex/docs/reference/data-lineage/rest/v1/folders.locations.config)
   * * How-to Guides
   *     * [Official Documentation](https://docs.cloud.google.com/dataplex/docs/about-data-lineage#control-lineage-ingestion)
   */
  inline def Config(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.datalineage.ConfigArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.datalineage.ConfigArgs.builder
    com.pulumi.gcp.datalineage.Config(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DatalineageFunctions:
    /**
     * Get a configuration for Data Lineage.
     * 
     * To get more information about Config, see [Official Documentation](https://docs.cloud.google.com/dataplex/docs/about-data-lineage#control-lineage-ingestion)
     */
    inline def getConfig(args: Endofunction[com.pulumi.gcp.datalineage.inputs.GetConfigArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.gcp.datalineage.outputs.GetConfigResult] =
      val argsBuilder = com.pulumi.gcp.datalineage.inputs.GetConfigArgs.builder
      com.pulumi.gcp.datalineage.DatalineageFunctions.getConfig(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a configuration for Data Lineage.
     * 
     * To get more information about Config, see [Official Documentation](https://docs.cloud.google.com/dataplex/docs/about-data-lineage#control-lineage-ingestion)
     */
    inline def getConfigPlain(args: Endofunction[com.pulumi.gcp.datalineage.inputs.GetConfigPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.gcp.datalineage.outputs.GetConfigResult] =
      val argsBuilder = com.pulumi.gcp.datalineage.inputs.GetConfigPlainArgs.builder
      com.pulumi.gcp.datalineage.DatalineageFunctions.getConfigPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Static lineage represented in OpenLineage format.
   * 
   * Defines lineage between datasets in OpenLineage format and publishes it through the Data Lineage API.
   * 
   * This resource is a stop-gap until static lineage endpoints are available in Knowledge Catalog. It can be used to version control declared lineage alongside the environment managed by Terraform.
   * 
   * This resource emits OpenLineage `RunEvent` payloads directly to the Data Lineage API. It does not rely on OpenLineage client libraries.
   * Each create/update emits a `COMPLETE` event and does not emit a preceding `START` event.
   * A standalone `COMPLETE` event is a valid, complete lineage record: `START` events are only needed to track run duration for runtime lineage, while this resource records static lineage that the Data Lineage API requires to be wrapped in a run.
   * 
   * This resource is **not importable** because there is no 1:1 mapping between the OpenLineage representation and the Knowledge Catalog process and run resources created by the API.
   * 
   * During refresh, Terraform reads the latest run for the tracked process and stores it in state. If external systems emit additional runs for that process, this field may change accordingly. The update path emits a new event from the current configuration, which appends a new run to the process.
   * 
   * To get more information about OpenLineageJob, see:
   * 
   * * [API documentation](https://docs.cloud.google.com/dataplex/docs/reference/data-lineage/rpc/google.cloud.datacatalog.lineage.v1)
   * * How-to Guides
   *     * [Official Documentation](https://docs.cloud.google.com/dataplex/docs/open-lineage)
   */
  inline def OpenLineageJob(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.datalineage.OpenLineageJobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.gcp.datalineage.OpenLineageJobArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.gcp.datalineage.OpenLineageJob(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
