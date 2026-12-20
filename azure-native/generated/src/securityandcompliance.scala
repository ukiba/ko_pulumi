package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object securityandcompliance:
  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2021-03-08. In version 2.x of the Azure Native provider, it used API version 2021-03-08.
   */
  inline def PrivateEndpointConnectionsAdtAPI(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsAdtAPIArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsAdtAPIArgs.builder
    com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsAdtAPI(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2021-03-08. In version 2.x of the Azure Native provider, it used API version 2021-03-08.
   */
  inline def PrivateEndpointConnectionsComp(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsCompArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsCompArgs.builder
    com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsComp(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2021-03-08. In version 2.x of the Azure Native provider, it used API version 2021-03-08.
   */
  inline def PrivateEndpointConnectionsForEDM(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsForEDMArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsForEDMArgs.builder
    com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsForEDM(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2021-03-08. In version 2.x of the Azure Native provider, it used API version 2021-03-08.
   */
  inline def PrivateEndpointConnectionsForMIPPolicySync(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsForMIPPolicySyncArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsForMIPPolicySyncArgs.builder
    com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsForMIPPolicySync(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2021-03-08. In version 2.x of the Azure Native provider, it used API version 2021-03-08.
   */
  inline def PrivateEndpointConnectionsForSCCPowershell(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsForSCCPowershellArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsForSCCPowershellArgs.builder
    com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsForSCCPowershell(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2021-03-08. In version 2.x of the Azure Native provider, it used API version 2021-03-08.
   */
  inline def PrivateEndpointConnectionsSec(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsSecArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsSecArgs.builder
    com.pulumi.azurenative.securityandcompliance.PrivateEndpointConnectionsSec(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The description of the service.
   * 
   * Uses Azure REST API version 2021-03-08.
   */
  inline def PrivateLinkServicesForEDMUpload(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForEDMUploadArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForEDMUploadArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForEDMUpload(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The description of the service.
   * 
   * Uses Azure REST API version 2021-03-08.
   */
  inline def PrivateLinkServicesForM365ComplianceCenter(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForM365ComplianceCenterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForM365ComplianceCenterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForM365ComplianceCenter(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The description of the service.
   * 
   * Uses Azure REST API version 2021-03-08.
   */
  inline def PrivateLinkServicesForM365SecurityCenter(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForM365SecurityCenterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForM365SecurityCenterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForM365SecurityCenter(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The description of the service.
   * 
   * Uses Azure REST API version 2021-03-08.
   */
  inline def PrivateLinkServicesForMIPPolicySync(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForMIPPolicySyncArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForMIPPolicySyncArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForMIPPolicySync(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The description of the service.
   * 
   * Uses Azure REST API version 2021-03-08.
   */
  inline def PrivateLinkServicesForO365ManagementActivityAPI(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForO365ManagementActivityAPIArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForO365ManagementActivityAPIArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForO365ManagementActivityAPI(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The description of the service.
   * 
   * Uses Azure REST API version 2021-03-08.
   */
  inline def PrivateLinkServicesForSCCPowershell(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForSCCPowershellArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForSCCPowershellArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.securityandcompliance.PrivateLinkServicesForSCCPowershell(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object SecurityandcomplianceFunctions:
    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateEndpointConnectionsAdtAPI(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsAdtAPIArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateEndpointConnectionsAdtAPIResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsAdtAPIArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateEndpointConnectionsAdtAPI(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateEndpointConnectionsAdtAPIPlain(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsAdtAPIPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateEndpointConnectionsAdtAPIResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsAdtAPIPlainArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateEndpointConnectionsAdtAPIPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateEndpointConnectionsComp(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsCompArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateEndpointConnectionsCompResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsCompArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateEndpointConnectionsComp(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateEndpointConnectionsCompPlain(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsCompPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateEndpointConnectionsCompResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsCompPlainArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateEndpointConnectionsCompPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateEndpointConnectionsForEDM(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsForEDMArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateEndpointConnectionsForEDMResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsForEDMArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateEndpointConnectionsForEDM(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateEndpointConnectionsForEDMPlain(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsForEDMPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateEndpointConnectionsForEDMResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsForEDMPlainArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateEndpointConnectionsForEDMPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateEndpointConnectionsForMIPPolicySync(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsForMIPPolicySyncArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateEndpointConnectionsForMIPPolicySyncResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsForMIPPolicySyncArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateEndpointConnectionsForMIPPolicySync(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateEndpointConnectionsForMIPPolicySyncPlain(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsForMIPPolicySyncPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateEndpointConnectionsForMIPPolicySyncResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsForMIPPolicySyncPlainArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateEndpointConnectionsForMIPPolicySyncPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateEndpointConnectionsForSCCPowershell(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsForSCCPowershellArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateEndpointConnectionsForSCCPowershellResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsForSCCPowershellArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateEndpointConnectionsForSCCPowershell(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateEndpointConnectionsForSCCPowershellPlain(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsForSCCPowershellPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateEndpointConnectionsForSCCPowershellResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsForSCCPowershellPlainArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateEndpointConnectionsForSCCPowershellPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateEndpointConnectionsSec(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsSecArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateEndpointConnectionsSecResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsSecArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateEndpointConnectionsSec(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the service.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateEndpointConnectionsSecPlain(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsSecPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateEndpointConnectionsSecResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateEndpointConnectionsSecPlainArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateEndpointConnectionsSecPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the metadata of a privateLinkServicesForEDMUpload resource.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateLinkServicesForEDMUpload(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForEDMUploadArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateLinkServicesForEDMUploadResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForEDMUploadArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateLinkServicesForEDMUpload(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the metadata of a privateLinkServicesForEDMUpload resource.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateLinkServicesForEDMUploadPlain(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForEDMUploadPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateLinkServicesForEDMUploadResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForEDMUploadPlainArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateLinkServicesForEDMUploadPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the metadata of a privateLinkServicesForM365ComplianceCenter resource.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateLinkServicesForM365ComplianceCenter(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForM365ComplianceCenterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateLinkServicesForM365ComplianceCenterResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForM365ComplianceCenterArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateLinkServicesForM365ComplianceCenter(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the metadata of a privateLinkServicesForM365ComplianceCenter resource.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateLinkServicesForM365ComplianceCenterPlain(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForM365ComplianceCenterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateLinkServicesForM365ComplianceCenterResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForM365ComplianceCenterPlainArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateLinkServicesForM365ComplianceCenterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the metadata of a privateLinkServicesForM365SecurityCenter resource.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateLinkServicesForM365SecurityCenter(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForM365SecurityCenterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateLinkServicesForM365SecurityCenterResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForM365SecurityCenterArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateLinkServicesForM365SecurityCenter(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the metadata of a privateLinkServicesForM365SecurityCenter resource.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateLinkServicesForM365SecurityCenterPlain(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForM365SecurityCenterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateLinkServicesForM365SecurityCenterResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForM365SecurityCenterPlainArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateLinkServicesForM365SecurityCenterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the metadata of a privateLinkServicesForMIPPolicySync resource.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateLinkServicesForMIPPolicySync(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForMIPPolicySyncArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateLinkServicesForMIPPolicySyncResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForMIPPolicySyncArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateLinkServicesForMIPPolicySync(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the metadata of a privateLinkServicesForMIPPolicySync resource.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateLinkServicesForMIPPolicySyncPlain(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForMIPPolicySyncPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateLinkServicesForMIPPolicySyncResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForMIPPolicySyncPlainArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateLinkServicesForMIPPolicySyncPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the metadata of a privateLinkServicesForO365ManagementActivityAPI resource.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateLinkServicesForO365ManagementActivityAPI(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForO365ManagementActivityAPIArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateLinkServicesForO365ManagementActivityAPIResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForO365ManagementActivityAPIArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateLinkServicesForO365ManagementActivityAPI(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the metadata of a privateLinkServicesForO365ManagementActivityAPI resource.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateLinkServicesForO365ManagementActivityAPIPlain(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForO365ManagementActivityAPIPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateLinkServicesForO365ManagementActivityAPIResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForO365ManagementActivityAPIPlainArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateLinkServicesForO365ManagementActivityAPIPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the metadata of a privateLinkServicesForSCCPowershell resource.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateLinkServicesForSCCPowershell(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForSCCPowershellArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateLinkServicesForSCCPowershellResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForSCCPowershellArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateLinkServicesForSCCPowershell(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the metadata of a privateLinkServicesForSCCPowershell resource.
     * 
     * Uses Azure REST API version 2021-03-08.
     */
    inline def getPrivateLinkServicesForSCCPowershellPlain(args: Endofunction[com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForSCCPowershellPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.securityandcompliance.outputs.GetPrivateLinkServicesForSCCPowershellResult] =
      val argsBuilder = com.pulumi.azurenative.securityandcompliance.inputs.GetPrivateLinkServicesForSCCPowershellPlainArgs.builder
      com.pulumi.azurenative.securityandcompliance.SecurityandcomplianceFunctions.getPrivateLinkServicesForSCCPowershellPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
