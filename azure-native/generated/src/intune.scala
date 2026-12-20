package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object intune:
  /**
   * Android Policy entity for Intune MAM.
   * 
   * Uses Azure REST API version 2015-01-14-preview. In version 2.x of the Azure Native provider, it used API version 2015-01-14-preview.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:intune:AndroidMAMPolicyByName myresource1 /providers/Microsoft.Intune/locations/{hostName}/androidPolicies/{policyName}
   * ```
   */
  inline def AndroidMAMPolicyByName(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.intune.AndroidMAMPolicyByNameArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.intune.AndroidMAMPolicyByNameArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.intune.AndroidMAMPolicyByName(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object IntuneFunctions:
    /**
     * Returns AndroidMAMPolicy with given name.
     * 
     * Uses Azure REST API version 2015-01-14-preview.
     */
    inline def getAndroidMAMPolicyByName(args: Endofunction[com.pulumi.azurenative.intune.inputs.GetAndroidMAMPolicyByNameArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.intune.outputs.GetAndroidMAMPolicyByNameResult] =
      val argsBuilder = com.pulumi.azurenative.intune.inputs.GetAndroidMAMPolicyByNameArgs.builder
      com.pulumi.azurenative.intune.IntuneFunctions.getAndroidMAMPolicyByName(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns AndroidMAMPolicy with given name.
     * 
     * Uses Azure REST API version 2015-01-14-preview.
     */
    inline def getAndroidMAMPolicyByNamePlain(args: Endofunction[com.pulumi.azurenative.intune.inputs.GetAndroidMAMPolicyByNamePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.intune.outputs.GetAndroidMAMPolicyByNameResult] =
      val argsBuilder = com.pulumi.azurenative.intune.inputs.GetAndroidMAMPolicyByNamePlainArgs.builder
      com.pulumi.azurenative.intune.IntuneFunctions.getAndroidMAMPolicyByNamePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns Intune iOS policies.
     * 
     * Uses Azure REST API version 2015-01-14-preview.
     */
    inline def getIoMAMPolicyByName(args: Endofunction[com.pulumi.azurenative.intune.inputs.GetIoMAMPolicyByNameArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.intune.outputs.GetIoMAMPolicyByNameResult] =
      val argsBuilder = com.pulumi.azurenative.intune.inputs.GetIoMAMPolicyByNameArgs.builder
      com.pulumi.azurenative.intune.IntuneFunctions.getIoMAMPolicyByName(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns Intune iOS policies.
     * 
     * Uses Azure REST API version 2015-01-14-preview.
     */
    inline def getIoMAMPolicyByNamePlain(args: Endofunction[com.pulumi.azurenative.intune.inputs.GetIoMAMPolicyByNamePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.intune.outputs.GetIoMAMPolicyByNameResult] =
      val argsBuilder = com.pulumi.azurenative.intune.inputs.GetIoMAMPolicyByNamePlainArgs.builder
      com.pulumi.azurenative.intune.IntuneFunctions.getIoMAMPolicyByNamePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * iOS Policy entity for Intune MAM.
   * 
   * Uses Azure REST API version 2015-01-14-preview. In version 2.x of the Azure Native provider, it used API version 2015-01-14-preview.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:intune:IoMAMPolicyByName myresource1 /providers/Microsoft.Intune/locations/{hostName}/iosPolicies/{policyName}
   * ```
   */
  inline def IoMAMPolicyByName(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.intune.IoMAMPolicyByNameArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.intune.IoMAMPolicyByNameArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.intune.IoMAMPolicyByName(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
