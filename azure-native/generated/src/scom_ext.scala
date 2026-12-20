package org.ukiba.ko_pulumi
package azurenative

object scom_ext:
  extension (builder: com.pulumi.azurenative.scom.InstanceArgs.Builder)
    /**
     * @param identity The Azure Active Directory identity of the SCOM instance
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.scom.inputs.ManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.scom.InstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scom.inputs.ManagedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The properties of a SCOM instance resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.scom.inputs.MonitoringInstancePropertiesArgs.Builder]):
        com.pulumi.azurenative.scom.InstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scom.inputs.MonitoringInstancePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scom.inputs.MonitoringInstancePropertiesArgs.Builder)
    /**
     * @param azureHybridBenefit The properties to enable Azure Hybrid benefit for various SCOM infrastructure license.
     * @return builder
     */
    inline def azureHybridBenefit(args: Endofunction[com.pulumi.azurenative.scom.inputs.AzureHybridBenefitPropertiesArgs.Builder]):
        com.pulumi.azurenative.scom.inputs.MonitoringInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scom.inputs.AzureHybridBenefitPropertiesArgs.builder
      builder.azureHybridBenefit(args(argsBuilder).build)

    /**
     * @param databaseInstance The database instance where the SCOM Operational and Warehouse databases will be stored.
     * @return builder
     */
    inline def databaseInstance(args: Endofunction[com.pulumi.azurenative.scom.inputs.DatabaseInstancePropertiesArgs.Builder]):
        com.pulumi.azurenative.scom.inputs.MonitoringInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scom.inputs.DatabaseInstancePropertiesArgs.builder
      builder.databaseInstance(args(argsBuilder).build)

    /**
     * @param domainController Domain controller details
     * @return builder
     */
    inline def domainController(args: Endofunction[com.pulumi.azurenative.scom.inputs.DomainControllerPropertiesArgs.Builder]):
        com.pulumi.azurenative.scom.inputs.MonitoringInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scom.inputs.DomainControllerPropertiesArgs.builder
      builder.domainController(args(argsBuilder).build)

    /**
     * @param domainUserCredentials Domain user which will be used to join VMs to domain and login to VMs.
     * @return builder
     */
    inline def domainUserCredentials(args: Endofunction[com.pulumi.azurenative.scom.inputs.DomainUserCredentialsArgs.Builder]):
        com.pulumi.azurenative.scom.inputs.MonitoringInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scom.inputs.DomainUserCredentialsArgs.builder
      builder.domainUserCredentials(args(argsBuilder).build)

    /**
     * @param gmsaDetails Gmsa Details for load balancer and vmss
     * @return builder
     */
    inline def gmsaDetails(args: Endofunction[com.pulumi.azurenative.scom.inputs.GmsaDetailsArgs.Builder]):
        com.pulumi.azurenative.scom.inputs.MonitoringInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scom.inputs.GmsaDetailsArgs.builder
      builder.gmsaDetails(args(argsBuilder).build)
