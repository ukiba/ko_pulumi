package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object managementpartner:
  object ManagementpartnerFunctions:
    /**
     * Get the management partner using the partnerId, objectId and tenantId.
     * 
     * Uses Azure REST API version 2018-02-01.
     */
    inline def getPartner(args: Endofunction[com.pulumi.azurenative.managementpartner.inputs.GetPartnerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managementpartner.outputs.GetPartnerResult] =
      val argsBuilder = com.pulumi.azurenative.managementpartner.inputs.GetPartnerArgs.builder
      com.pulumi.azurenative.managementpartner.ManagementpartnerFunctions.getPartner(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the management partner using the partnerId, objectId and tenantId.
     * 
     * Uses Azure REST API version 2018-02-01.
     */
    inline def getPartnerPlain(args: Endofunction[com.pulumi.azurenative.managementpartner.inputs.GetPartnerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managementpartner.outputs.GetPartnerResult] =
      val argsBuilder = com.pulumi.azurenative.managementpartner.inputs.GetPartnerPlainArgs.builder
      com.pulumi.azurenative.managementpartner.ManagementpartnerFunctions.getPartnerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * this is the management partner operations response
   * 
   * Uses Azure REST API version 2018-02-01. In version 2.x of the Azure Native provider, it used API version 2018-02-01.
   */
  inline def Partner(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managementpartner.PartnerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.managementpartner.PartnerArgs.builder
    com.pulumi.azurenative.managementpartner.Partner(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
