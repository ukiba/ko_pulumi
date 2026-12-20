package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object m365securityandcompliance:
  object M365securityandcomplianceFunctions:
    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateEndpointConnectionsAdtAPI(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsAdtAPIArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateEndpointConnectionsAdtAPIResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsAdtAPIArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateEndpointConnectionsAdtAPI(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateEndpointConnectionsAdtAPIPlain(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsAdtAPIPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateEndpointConnectionsAdtAPIResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsAdtAPIPlainArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateEndpointConnectionsAdtAPIPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateEndpointConnectionsComp(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsCompArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateEndpointConnectionsCompResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsCompArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateEndpointConnectionsComp(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateEndpointConnectionsCompPlain(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsCompPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateEndpointConnectionsCompResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsCompPlainArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateEndpointConnectionsCompPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateEndpointConnectionsForEDM(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsForEDMArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateEndpointConnectionsForEDMResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsForEDMArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateEndpointConnectionsForEDM(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateEndpointConnectionsForEDMPlain(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsForEDMPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateEndpointConnectionsForEDMResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsForEDMPlainArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateEndpointConnectionsForEDMPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateEndpointConnectionsForMIPPolicySync(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsForMIPPolicySyncArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateEndpointConnectionsForMIPPolicySyncResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsForMIPPolicySyncArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateEndpointConnectionsForMIPPolicySync(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateEndpointConnectionsForMIPPolicySyncPlain(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsForMIPPolicySyncPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateEndpointConnectionsForMIPPolicySyncResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsForMIPPolicySyncPlainArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateEndpointConnectionsForMIPPolicySyncPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateEndpointConnectionsForSCCPowershell(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsForSCCPowershellArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateEndpointConnectionsForSCCPowershellResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsForSCCPowershellArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateEndpointConnectionsForSCCPowershell(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateEndpointConnectionsForSCCPowershellPlain(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsForSCCPowershellPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateEndpointConnectionsForSCCPowershellResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsForSCCPowershellPlainArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateEndpointConnectionsForSCCPowershellPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateEndpointConnectionsSec(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsSecArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateEndpointConnectionsSecResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsSecArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateEndpointConnectionsSec(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateEndpointConnectionsSecPlain(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsSecPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateEndpointConnectionsSecResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateEndpointConnectionsSecPlainArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateEndpointConnectionsSecPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the metadata of a privateLinkServicesForEDMUpload resource.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateLinkServicesForEDMUpload(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForEDMUploadArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateLinkServicesForEDMUploadResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForEDMUploadArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateLinkServicesForEDMUpload(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the metadata of a privateLinkServicesForEDMUpload resource.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateLinkServicesForEDMUploadPlain(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForEDMUploadPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateLinkServicesForEDMUploadResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForEDMUploadPlainArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateLinkServicesForEDMUploadPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the metadata of a privateLinkServicesForM365ComplianceCenter resource.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateLinkServicesForM365ComplianceCenter(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForM365ComplianceCenterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateLinkServicesForM365ComplianceCenterResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForM365ComplianceCenterArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateLinkServicesForM365ComplianceCenter(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the metadata of a privateLinkServicesForM365ComplianceCenter resource.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateLinkServicesForM365ComplianceCenterPlain(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForM365ComplianceCenterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateLinkServicesForM365ComplianceCenterResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForM365ComplianceCenterPlainArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateLinkServicesForM365ComplianceCenterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the metadata of a privateLinkServicesForM365SecurityCenter resource.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateLinkServicesForM365SecurityCenter(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForM365SecurityCenterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateLinkServicesForM365SecurityCenterResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForM365SecurityCenterArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateLinkServicesForM365SecurityCenter(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the metadata of a privateLinkServicesForM365SecurityCenter resource.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateLinkServicesForM365SecurityCenterPlain(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForM365SecurityCenterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateLinkServicesForM365SecurityCenterResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForM365SecurityCenterPlainArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateLinkServicesForM365SecurityCenterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the metadata of a privateLinkServicesForMIPPolicySync resource.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateLinkServicesForMIPPolicySync(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForMIPPolicySyncArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateLinkServicesForMIPPolicySyncResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForMIPPolicySyncArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateLinkServicesForMIPPolicySync(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the metadata of a privateLinkServicesForMIPPolicySync resource.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateLinkServicesForMIPPolicySyncPlain(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForMIPPolicySyncPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateLinkServicesForMIPPolicySyncResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForMIPPolicySyncPlainArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateLinkServicesForMIPPolicySyncPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the metadata of a privateLinkServicesForO365ManagementActivityAPI resource.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateLinkServicesForO365ManagementActivityAPI(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForO365ManagementActivityAPIArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateLinkServicesForO365ManagementActivityAPIResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForO365ManagementActivityAPIArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateLinkServicesForO365ManagementActivityAPI(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the metadata of a privateLinkServicesForO365ManagementActivityAPI resource.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateLinkServicesForO365ManagementActivityAPIPlain(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForO365ManagementActivityAPIPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateLinkServicesForO365ManagementActivityAPIResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForO365ManagementActivityAPIPlainArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateLinkServicesForO365ManagementActivityAPIPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the metadata of a privateLinkServicesForSCCPowershell resource.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateLinkServicesForSCCPowershell(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForSCCPowershellArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateLinkServicesForSCCPowershellResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForSCCPowershellArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateLinkServicesForSCCPowershell(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the metadata of a privateLinkServicesForSCCPowershell resource.
     * 
     * Uses Azure REST API version 2021-03-25-preview.
     */
    inline def getPrivateLinkServicesForSCCPowershellPlain(args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForSCCPowershellPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.m365securityandcompliance.outputs.GetPrivateLinkServicesForSCCPowershellResult] =
      val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.inputs.GetPrivateLinkServicesForSCCPowershellPlainArgs.builder
      com.pulumi.azurenative.m365securityandcompliance.M365securityandcomplianceFunctions.getPrivateLinkServicesForSCCPowershellPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2021-03-25-preview. In version 2.x of the Azure Native provider, it used API version 2021-03-25-preview.
   */
  inline def PrivateEndpointConnectionsAdtAPI(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsAdtAPIArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsAdtAPIArgs.builder
    com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsAdtAPI(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2021-03-25-preview. In version 2.x of the Azure Native provider, it used API version 2021-03-25-preview.
   */
  inline def PrivateEndpointConnectionsComp(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsCompArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsCompArgs.builder
    com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsComp(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2021-03-25-preview. In version 2.x of the Azure Native provider, it used API version 2021-03-25-preview.
   */
  inline def PrivateEndpointConnectionsForEDM(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsForEDMArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsForEDMArgs.builder
    com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsForEDM(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2021-03-25-preview. In version 2.x of the Azure Native provider, it used API version 2021-03-25-preview.
   */
  inline def PrivateEndpointConnectionsForMIPPolicySync(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsForMIPPolicySyncArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsForMIPPolicySyncArgs.builder
    com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsForMIPPolicySync(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2021-03-25-preview. In version 2.x of the Azure Native provider, it used API version 2021-03-25-preview.
   */
  inline def PrivateEndpointConnectionsForSCCPowershell(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsForSCCPowershellArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsForSCCPowershellArgs.builder
    com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsForSCCPowershell(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2021-03-25-preview. In version 2.x of the Azure Native provider, it used API version 2021-03-25-preview.
   */
  inline def PrivateEndpointConnectionsSec(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsSecArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsSecArgs.builder
    com.pulumi.azurenative.m365securityandcompliance.PrivateEndpointConnectionsSec(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The description of the service.
   * 
   * Uses Azure REST API version 2021-03-25-preview.
   */
  inline def PrivateLinkServicesForEDMUpload(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForEDMUploadArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForEDMUploadArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForEDMUpload(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The description of the service.
   * 
   * Uses Azure REST API version 2021-03-25-preview.
   */
  inline def PrivateLinkServicesForM365ComplianceCenter(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForM365ComplianceCenterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForM365ComplianceCenterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForM365ComplianceCenter(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The description of the service.
   * 
   * Uses Azure REST API version 2021-03-25-preview.
   */
  inline def PrivateLinkServicesForM365SecurityCenter(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForM365SecurityCenterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForM365SecurityCenterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForM365SecurityCenter(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The description of the service.
   * 
   * Uses Azure REST API version 2021-03-25-preview.
   */
  inline def PrivateLinkServicesForMIPPolicySync(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForMIPPolicySyncArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForMIPPolicySyncArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForMIPPolicySync(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The description of the service.
   * 
   * Uses Azure REST API version 2021-03-25-preview.
   */
  inline def PrivateLinkServicesForO365ManagementActivityAPI(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForO365ManagementActivityAPIArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForO365ManagementActivityAPIArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForO365ManagementActivityAPI(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The description of the service.
   * 
   * Uses Azure REST API version 2021-03-25-preview.
   */
  inline def PrivateLinkServicesForSCCPowershell(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForSCCPowershellArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForSCCPowershellArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.m365securityandcompliance.PrivateLinkServicesForSCCPowershell(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
