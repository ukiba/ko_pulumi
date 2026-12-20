package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object datacatalog:
  /**
   * Azure Data Catalog.
   * 
   * Uses Azure REST API version 2016-03-30. In version 2.x of the Azure Native provider, it used API version 2016-03-30.
   */
  inline def ADCCatalog(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datacatalog.ADCCatalogArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.datacatalog.ADCCatalogArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.datacatalog.ADCCatalog(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DatacatalogFunctions:
    /**
     * The Get Azure Data Catalog Service operation retrieves a json representation of the data catalog.
     * 
     * Uses Azure REST API version 2016-03-30.
     */
    inline def getADCCatalog(args: Endofunction[com.pulumi.azurenative.datacatalog.inputs.GetADCCatalogArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datacatalog.outputs.GetADCCatalogResult] =
      val argsBuilder = com.pulumi.azurenative.datacatalog.inputs.GetADCCatalogArgs.builder
      com.pulumi.azurenative.datacatalog.DatacatalogFunctions.getADCCatalog(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The Get Azure Data Catalog Service operation retrieves a json representation of the data catalog.
     * 
     * Uses Azure REST API version 2016-03-30.
     */
    inline def getADCCatalogPlain(args: Endofunction[com.pulumi.azurenative.datacatalog.inputs.GetADCCatalogPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datacatalog.outputs.GetADCCatalogResult] =
      val argsBuilder = com.pulumi.azurenative.datacatalog.inputs.GetADCCatalogPlainArgs.builder
      com.pulumi.azurenative.datacatalog.DatacatalogFunctions.getADCCatalogPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
