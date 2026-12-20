package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object networkfunction:
  /**
   * Azure Traffic Collector resource.
   * 
   * Uses Azure REST API version 2022-11-01. In version 2.x of the Azure Native provider, it used API version 2022-11-01.
   */
  inline def AzureTrafficCollector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkfunction.AzureTrafficCollectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkfunction.AzureTrafficCollectorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkfunction.AzureTrafficCollector(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Collector policy resource.
   * 
   * Uses Azure REST API version 2022-11-01. In version 2.x of the Azure Native provider, it used API version 2022-11-01.
   */
  inline def CollectorPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.networkfunction.CollectorPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.networkfunction.CollectorPolicyArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.networkfunction.CollectorPolicy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object NetworkfunctionFunctions:
    /**
     * Gets the specified Azure Traffic Collector in a specified resource group
     * 
     * Uses Azure REST API version 2022-11-01.
     */
    inline def getAzureTrafficCollector(args: Endofunction[com.pulumi.azurenative.networkfunction.inputs.GetAzureTrafficCollectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkfunction.outputs.GetAzureTrafficCollectorResult] =
      val argsBuilder = com.pulumi.azurenative.networkfunction.inputs.GetAzureTrafficCollectorArgs.builder
      com.pulumi.azurenative.networkfunction.NetworkfunctionFunctions.getAzureTrafficCollector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Azure Traffic Collector in a specified resource group
     * 
     * Uses Azure REST API version 2022-11-01.
     */
    inline def getAzureTrafficCollectorPlain(args: Endofunction[com.pulumi.azurenative.networkfunction.inputs.GetAzureTrafficCollectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkfunction.outputs.GetAzureTrafficCollectorResult] =
      val argsBuilder = com.pulumi.azurenative.networkfunction.inputs.GetAzureTrafficCollectorPlainArgs.builder
      com.pulumi.azurenative.networkfunction.NetworkfunctionFunctions.getAzureTrafficCollectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the collector policy in a specified Traffic Collector
     * 
     * Uses Azure REST API version 2022-11-01.
     */
    inline def getCollectorPolicy(args: Endofunction[com.pulumi.azurenative.networkfunction.inputs.GetCollectorPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.networkfunction.outputs.GetCollectorPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.networkfunction.inputs.GetCollectorPolicyArgs.builder
      com.pulumi.azurenative.networkfunction.NetworkfunctionFunctions.getCollectorPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the collector policy in a specified Traffic Collector
     * 
     * Uses Azure REST API version 2022-11-01.
     */
    inline def getCollectorPolicyPlain(args: Endofunction[com.pulumi.azurenative.networkfunction.inputs.GetCollectorPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.networkfunction.outputs.GetCollectorPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.networkfunction.inputs.GetCollectorPolicyPlainArgs.builder
      com.pulumi.azurenative.networkfunction.NetworkfunctionFunctions.getCollectorPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
