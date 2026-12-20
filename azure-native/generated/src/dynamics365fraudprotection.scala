package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object dynamics365fraudprotection:
  object Dynamics365fraudprotectionFunctions:
    /**
     * Gets details about the specified instances.
     * 
     * Uses Azure REST API version 2021-02-01-preview.
     */
    inline def getInstanceDetails(args: Endofunction[com.pulumi.azurenative.dynamics365fraudprotection.inputs.GetInstanceDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dynamics365fraudprotection.outputs.GetInstanceDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.dynamics365fraudprotection.inputs.GetInstanceDetailsArgs.builder
      com.pulumi.azurenative.dynamics365fraudprotection.Dynamics365fraudprotectionFunctions.getInstanceDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details about the specified instances.
     * 
     * Uses Azure REST API version 2021-02-01-preview.
     */
    inline def getInstanceDetailsPlain(args: Endofunction[com.pulumi.azurenative.dynamics365fraudprotection.inputs.GetInstanceDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dynamics365fraudprotection.outputs.GetInstanceDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.dynamics365fraudprotection.inputs.GetInstanceDetailsPlainArgs.builder
      com.pulumi.azurenative.dynamics365fraudprotection.Dynamics365fraudprotectionFunctions.getInstanceDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Represents an instance of a DFP instance resource.
   * 
   * Uses Azure REST API version 2021-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-02-01-preview.
   */
  inline def InstanceDetails(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dynamics365fraudprotection.InstanceDetailsArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dynamics365fraudprotection.InstanceDetailsArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dynamics365fraudprotection.InstanceDetails(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
