package org.ukiba.ko_pulumi
package azurenative

object offazure_ext:
  extension (builder: com.pulumi.azurenative.offazure.HyperVSiteArgs.Builder)
    /**
     * @param properties Nested properties of Hyper-V site.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.offazure.inputs.SitePropertiesArgs.Builder]):
        com.pulumi.azurenative.offazure.HyperVSiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.SitePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.offazure.HypervSitesControllerArgs.Builder)
    /**
     * @param agentDetails Gets or sets the on-premises agent details.
     * @return builder
     */
    inline def agentDetails(args: Endofunction[com.pulumi.azurenative.offazure.inputs.SiteAgentPropertiesArgs.Builder]):
        com.pulumi.azurenative.offazure.HypervSitesControllerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.SiteAgentPropertiesArgs.builder
      builder.agentDetails(args(argsBuilder).build)

    /**
     * @param servicePrincipalIdentityDetails Gets or sets the service principal identity details used by agent for
     * communication
     *             to the service.
     * @return builder
     */
    inline def servicePrincipalIdentityDetails(args: Endofunction[com.pulumi.azurenative.offazure.inputs.SiteSpnPropertiesArgs.Builder]):
        com.pulumi.azurenative.offazure.HypervSitesControllerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.SiteSpnPropertiesArgs.builder
      builder.servicePrincipalIdentityDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.offazure.PrivateEndpointConnectionControllerArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState private endpoints connection state
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.offazure.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.offazure.PrivateEndpointConnectionControllerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.offazure.ServerSitesControllerArgs.Builder)
    /**
     * @param agentDetails Gets or sets the on-premises agent details.
     * @return builder
     */
    inline def agentDetails(args: Endofunction[com.pulumi.azurenative.offazure.inputs.SiteAgentPropertiesArgs.Builder]):
        com.pulumi.azurenative.offazure.ServerSitesControllerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.SiteAgentPropertiesArgs.builder
      builder.agentDetails(args(argsBuilder).build)

    /**
     * @param servicePrincipalIdentityDetails Gets or sets the service principal identity details used by agent for
     * communication
     *             to the service.
     * @return builder
     */
    inline def servicePrincipalIdentityDetails(args: Endofunction[com.pulumi.azurenative.offazure.inputs.SiteSpnPropertiesArgs.Builder]):
        com.pulumi.azurenative.offazure.ServerSitesControllerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.SiteSpnPropertiesArgs.builder
      builder.servicePrincipalIdentityDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.offazure.SiteArgs.Builder)
    /**
     * @param properties Nested properties of VMWare site.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.offazure.inputs.SitePropertiesArgs.Builder]):
        com.pulumi.azurenative.offazure.SiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.SitePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.offazure.SitesControllerArgs.Builder)
    /**
     * @param agentDetails Gets or sets the on-premises agent details.
     * @return builder
     */
    inline def agentDetails(args: Endofunction[com.pulumi.azurenative.offazure.inputs.SiteAgentPropertiesArgs.Builder]):
        com.pulumi.azurenative.offazure.SitesControllerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.SiteAgentPropertiesArgs.builder
      builder.agentDetails(args(argsBuilder).build)

    /**
     * @param servicePrincipalIdentityDetails Gets or sets the service principal identity details used by agent for
     * communication
     *             to the service.
     * @return builder
     */
    inline def servicePrincipalIdentityDetails(args: Endofunction[com.pulumi.azurenative.offazure.inputs.SiteSpnPropertiesArgs.Builder]):
        com.pulumi.azurenative.offazure.SitesControllerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.SiteSpnPropertiesArgs.builder
      builder.servicePrincipalIdentityDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.offazure.SqlSitesControllerArgs.Builder)
    /**
     * @param siteAppliancePropertiesCollection Gets or sets the appliance details used by service to communicate
     * 
     * to the appliance.
     * @return builder
     */
    inline def siteAppliancePropertiesCollection(args: Endofunction[com.pulumi.azurenative.offazure.inputs.SiteAppliancePropertiesArgs.Builder]*):
        com.pulumi.azurenative.offazure.SqlSitesControllerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.offazure.inputs.SiteAppliancePropertiesArgs.builder
      builder.siteAppliancePropertiesCollection(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.offazure.WebAppSitesControllerArgs.Builder)
    /**
     * @param siteAppliancePropertiesCollection Gets or sets the appliance details used by service to communicate
     * 
     * to the appliance.
     * @return builder
     */
    inline def siteAppliancePropertiesCollection(args: Endofunction[com.pulumi.azurenative.offazure.inputs.SiteAppliancePropertiesArgs.Builder]*):
        com.pulumi.azurenative.offazure.WebAppSitesControllerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.offazure.inputs.SiteAppliancePropertiesArgs.builder
      builder.siteAppliancePropertiesCollection(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.offazure.inputs.SiteAppliancePropertiesArgs.Builder)
    /**
     * @param agentDetails Gets or sets the on-premises agent details.
     * @return builder
     */
    inline def agentDetails(args: Endofunction[com.pulumi.azurenative.offazure.inputs.SiteAgentPropertiesArgs.Builder]):
        com.pulumi.azurenative.offazure.inputs.SiteAppliancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.SiteAgentPropertiesArgs.builder
      builder.agentDetails(args(argsBuilder).build)

    /**
     * @param servicePrincipalIdentityDetails Gets or sets the service principal identity details used by agent for  communication              to the service.
     * @return builder
     */
    inline def servicePrincipalIdentityDetails(args: Endofunction[com.pulumi.azurenative.offazure.inputs.SiteSpnPropertiesArgs.Builder]):
        com.pulumi.azurenative.offazure.inputs.SiteAppliancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.SiteSpnPropertiesArgs.builder
      builder.servicePrincipalIdentityDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.offazure.inputs.SitePropertiesArgs.Builder)
    /**
     * @param agentDetails On-premises agent details.
     * @return builder
     */
    inline def agentDetails(args: Endofunction[com.pulumi.azurenative.offazure.inputs.SiteAgentPropertiesArgs.Builder]):
        com.pulumi.azurenative.offazure.inputs.SitePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.SiteAgentPropertiesArgs.builder
      builder.agentDetails(args(argsBuilder).build)

    /**
     * @param servicePrincipalIdentityDetails Service principal identity details used by agent for communication to the service.
     * @return builder
     */
    inline def servicePrincipalIdentityDetails(args: Endofunction[com.pulumi.azurenative.offazure.inputs.SiteSpnPropertiesArgs.Builder]):
        com.pulumi.azurenative.offazure.inputs.SitePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.SiteSpnPropertiesArgs.builder
      builder.servicePrincipalIdentityDetails(args(argsBuilder).build)
