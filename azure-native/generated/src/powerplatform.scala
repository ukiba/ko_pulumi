package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object powerplatform:
  /**
   * Definition of the account.
   * 
   * Uses Azure REST API version 2020-10-30-preview. In version 2.x of the Azure Native provider, it used API version 2020-10-30-preview.
   */
  inline def Account(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.powerplatform.AccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.powerplatform.AccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.powerplatform.Account(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Definition of the EnterprisePolicy.
   * 
   * Uses Azure REST API version 2020-10-30-preview. In version 2.x of the Azure Native provider, it used API version 2020-10-30-preview.
   */
  inline def EnterprisePolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.powerplatform.EnterprisePolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.powerplatform.EnterprisePolicyArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.powerplatform.EnterprisePolicy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object PowerplatformFunctions:
    /**
     * Get information about an account.
     * 
     * Uses Azure REST API version 2020-10-30-preview.
     */
    inline def getAccount(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.GetAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.powerplatform.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.powerplatform.inputs.GetAccountArgs.builder
      com.pulumi.azurenative.powerplatform.PowerplatformFunctions.getAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about an account.
     * 
     * Uses Azure REST API version 2020-10-30-preview.
     */
    inline def getAccountPlain(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.GetAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.powerplatform.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.powerplatform.inputs.GetAccountPlainArgs.builder
      com.pulumi.azurenative.powerplatform.PowerplatformFunctions.getAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get information about an EnterprisePolicy
     * 
     * Uses Azure REST API version 2020-10-30-preview.
     */
    inline def getEnterprisePolicy(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.GetEnterprisePolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.powerplatform.outputs.GetEnterprisePolicyResult] =
      val argsBuilder = com.pulumi.azurenative.powerplatform.inputs.GetEnterprisePolicyArgs.builder
      com.pulumi.azurenative.powerplatform.PowerplatformFunctions.getEnterprisePolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about an EnterprisePolicy
     * 
     * Uses Azure REST API version 2020-10-30-preview.
     */
    inline def getEnterprisePolicyPlain(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.GetEnterprisePolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.powerplatform.outputs.GetEnterprisePolicyResult] =
      val argsBuilder = com.pulumi.azurenative.powerplatform.inputs.GetEnterprisePolicyPlainArgs.builder
      com.pulumi.azurenative.powerplatform.PowerplatformFunctions.getEnterprisePolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2020-10-30-preview.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.powerplatform.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.powerplatform.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.powerplatform.PowerplatformFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2020-10-30-preview.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.powerplatform.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.powerplatform.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.powerplatform.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.powerplatform.PowerplatformFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A private endpoint connection
   * 
   * Uses Azure REST API version 2020-10-30-preview. In version 2.x of the Azure Native provider, it used API version 2020-10-30-preview.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.powerplatform.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.powerplatform.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.powerplatform.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
