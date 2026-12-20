package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object attestation:
  object AttestationFunctions:
    /**
     * Get the status of Attestation Provider.
     * 
     * Uses Azure REST API version 2021-06-01.
     */
    inline def getAttestationProvider(args: Endofunction[com.pulumi.azurenative.attestation.inputs.GetAttestationProviderArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.attestation.outputs.GetAttestationProviderResult] =
      val argsBuilder = com.pulumi.azurenative.attestation.inputs.GetAttestationProviderArgs.builder
      com.pulumi.azurenative.attestation.AttestationFunctions.getAttestationProvider(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the status of Attestation Provider.
     * 
     * Uses Azure REST API version 2021-06-01.
     */
    inline def getAttestationProviderPlain(args: Endofunction[com.pulumi.azurenative.attestation.inputs.GetAttestationProviderPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.attestation.outputs.GetAttestationProviderResult] =
      val argsBuilder = com.pulumi.azurenative.attestation.inputs.GetAttestationProviderPlainArgs.builder
      com.pulumi.azurenative.attestation.AttestationFunctions.getAttestationProviderPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the attestation provider.
     * 
     * Uses Azure REST API version 2021-06-01.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.attestation.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.attestation.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.attestation.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.attestation.AttestationFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the attestation provider.
     * 
     * Uses Azure REST API version 2021-06-01.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.attestation.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.attestation.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.attestation.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.attestation.AttestationFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Attestation service response message.
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   */
  inline def AttestationProvider(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.attestation.AttestationProviderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.attestation.AttestationProviderArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.attestation.AttestationProvider(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.attestation.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.attestation.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.attestation.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
