package org.ukiba.ko_pulumi
package azurenative

object hybridcompute_ext:
  extension (builder: com.pulumi.azurenative.hybridcompute.LicenseArgs.Builder)
    /**
     * @param licenseDetails Describes the properties of a License.
     * @return builder
     */
    inline def licenseDetails(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.LicenseDetailsArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.LicenseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.LicenseDetailsArgs.builder
      builder.licenseDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridcompute.LicenseProfileArgs.Builder)
    /**
     * @param productFeatures The list of product features.
     * @return builder
     */
    inline def productFeatures(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.ProductFeatureArgs.Builder]*):
        com.pulumi.azurenative.hybridcompute.LicenseProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.ProductFeatureArgs.builder
      builder.productFeatures(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hybridcompute.MachineArgs.Builder)
    /**
     * @param agentUpgrade The info of the machine w.r.t Agent Upgrade
     * @return builder
     */
    inline def agentUpgrade(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.AgentUpgradeArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.MachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.AgentUpgradeArgs.builder
      builder.agentUpgrade(args(argsBuilder).build)

    /**
     * @param extensions Machine Extensions information (deprecated field)
     * @return builder
     */
    inline def extensions(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.MachineExtensionInstanceViewArgs.Builder]*):
        com.pulumi.azurenative.hybridcompute.MachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.MachineExtensionInstanceViewArgs.builder
      builder.extensions(args.map(_(argsBuilder).build)*)

    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.MachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param licenseProfile Specifies the License related properties for a machine.
     * @return builder
     */
    inline def licenseProfile(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.LicenseProfileMachineInstanceViewArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.MachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.LicenseProfileMachineInstanceViewArgs.builder
      builder.licenseProfile(args(argsBuilder).build)

    /**
     * @param locationData Metadata pertaining to the geographic location of the resource.
     * @return builder
     */
    inline def locationData(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.LocationDataArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.MachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.LocationDataArgs.builder
      builder.locationData(args(argsBuilder).build)

    /**
     * @param osProfile Specifies the operating system settings for the hybrid machine.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.OSProfileArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.MachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.OSProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param serviceStatuses Statuses of dependent services that are reported back to ARM.
     * @return builder
     */
    inline def serviceStatuses(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.ServiceStatusesArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.MachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.ServiceStatusesArgs.builder
      builder.serviceStatuses(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridcompute.MachineExtensionArgs.Builder)
    /**
     * @param properties Describes Machine Extension Properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.MachineExtensionPropertiesArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.MachineExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.MachineExtensionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridcompute.MachineRunCommandArgs.Builder)
    /**
     * @param errorBlobManagedIdentity User-assigned managed identity that has access to errorBlobUri storage blob. Use an empty object in case of system-assigned identity. Make sure managed identity has been given access to blob&#39;s container with &#39;Storage Blob Data Contributor&#39; role assignment. In case of user-assigned identity, make sure you add it under VM&#39;s identity. For more info on managed identity and Run Command, refer https://aka.ms/ManagedIdentity and https://aka.ms/RunCommandManaged
     * @return builder
     */
    inline def errorBlobManagedIdentity(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.RunCommandManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.MachineRunCommandArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.RunCommandManagedIdentityArgs.builder
      builder.errorBlobManagedIdentity(args(argsBuilder).build)

    /**
     * @param outputBlobManagedIdentity User-assigned managed identity that has access to outputBlobUri storage blob. Use an empty object in case of system-assigned identity. Make sure managed identity has been given access to blob&#39;s container with &#39;Storage Blob Data Contributor&#39; role assignment. In case of user-assigned identity, make sure you add it under VM&#39;s identity. For more info on managed identity and Run Command, refer https://aka.ms/ManagedIdentity and https://aka.ms/RunCommandManaged
     * @return builder
     */
    inline def outputBlobManagedIdentity(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.RunCommandManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.MachineRunCommandArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.RunCommandManagedIdentityArgs.builder
      builder.outputBlobManagedIdentity(args(argsBuilder).build)

    /**
     * @param parameters The parameters used by the script.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.RunCommandInputParameterArgs.Builder]*):
        com.pulumi.azurenative.hybridcompute.MachineRunCommandArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.RunCommandInputParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

    /**
     * @param protectedParameters The parameters used by the script.
     * @return builder
     */
    inline def protectedParameters(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.RunCommandInputParameterArgs.Builder]*):
        com.pulumi.azurenative.hybridcompute.MachineRunCommandArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.RunCommandInputParameterArgs.builder
      builder.protectedParameters(args.map(_(argsBuilder).build)*)

    /**
     * @param source The source of the run command script.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.MachineRunCommandScriptSourceArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.MachineRunCommandArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.MachineRunCommandScriptSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridcompute.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties Resource properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridcompute.PrivateLinkScopeArgs.Builder)
    /**
     * @param properties Properties that define a Azure Arc PrivateLinkScope resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.HybridComputePrivateLinkScopePropertiesArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.PrivateLinkScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.HybridComputePrivateLinkScopePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridcompute.inputs.LicenseArgs.Builder)
    /**
     * @param licenseDetails Describes the properties of a License.
     * @return builder
     */
    inline def licenseDetails(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.LicenseDetailsArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.inputs.LicenseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.LicenseDetailsArgs.builder
      builder.licenseDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridcompute.inputs.LicenseDetailsArgs.Builder)
    /**
     * @param volumeLicenseDetails A list of volume license details.
     * @return builder
     */
    inline def volumeLicenseDetails(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.VolumeLicenseDetailsArgs.Builder]*):
        com.pulumi.azurenative.hybridcompute.inputs.LicenseDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.VolumeLicenseDetailsArgs.builder
      builder.volumeLicenseDetails(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hybridcompute.inputs.LicenseProfileMachineInstanceViewArgs.Builder)
    /**
     * @param esuProfile Properties for the Machine ESU profile.
     * @return builder
     */
    inline def esuProfile(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.LicenseProfileMachineInstanceViewEsuPropertiesArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.inputs.LicenseProfileMachineInstanceViewArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.LicenseProfileMachineInstanceViewEsuPropertiesArgs.builder
      builder.esuProfile(args(argsBuilder).build)

    /**
     * @param productFeatures The list of product features.
     * @return builder
     */
    inline def productFeatures(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.ProductFeatureArgs.Builder]*):
        com.pulumi.azurenative.hybridcompute.inputs.LicenseProfileMachineInstanceViewArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.ProductFeatureArgs.builder
      builder.productFeatures(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hybridcompute.inputs.LicenseProfileMachineInstanceViewEsuPropertiesArgs.Builder)
    /**
     * @param assignedLicense The assigned license resource.
     * @return builder
     */
    inline def assignedLicense(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.LicenseArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.inputs.LicenseProfileMachineInstanceViewEsuPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.LicenseArgs.builder
      builder.assignedLicense(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridcompute.inputs.MachineExtensionInstanceViewArgs.Builder)
    /**
     * @param status Instance view status.
     * @return builder
     */
    inline def status(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.MachineExtensionInstanceViewStatusArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.inputs.MachineExtensionInstanceViewArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.MachineExtensionInstanceViewStatusArgs.builder
      builder.status(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridcompute.inputs.MachineExtensionPropertiesArgs.Builder)
    /**
     * @param instanceView The machine extension instance view.
     * @return builder
     */
    inline def instanceView(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.MachineExtensionInstanceViewArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.inputs.MachineExtensionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.MachineExtensionInstanceViewArgs.builder
      builder.instanceView(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridcompute.inputs.MachineRunCommandScriptSourceArgs.Builder)
    /**
     * @param scriptUriManagedIdentity User-assigned managed identity that has access to scriptUri in case of Azure storage blob. Use an empty object in case of system-assigned identity. Make sure the Azure storage blob exists, and managed identity has been given access to blob&#39;s container with &#39;Storage Blob Data Reader&#39; role assignment. In case of user-assigned identity, make sure you add it under VM&#39;s identity. For more info on managed identity and Run Command, refer https://aka.ms/ManagedIdentity and https://aka.ms/RunCommandManaged.
     * @return builder
     */
    inline def scriptUriManagedIdentity(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.RunCommandManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.inputs.MachineRunCommandScriptSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.RunCommandManagedIdentityArgs.builder
      builder.scriptUriManagedIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridcompute.inputs.OSProfileArgs.Builder)
    /**
     * @param linuxConfiguration Specifies the linux configuration for update management.
     * @return builder
     */
    inline def linuxConfiguration(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.OSProfileLinuxConfigurationArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.inputs.OSProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.OSProfileLinuxConfigurationArgs.builder
      builder.linuxConfiguration(args(argsBuilder).build)

    /**
     * @param windowsConfiguration Specifies the windows configuration for update management.
     * @return builder
     */
    inline def windowsConfiguration(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.OSProfileWindowsConfigurationArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.inputs.OSProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.OSProfileWindowsConfigurationArgs.builder
      builder.windowsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridcompute.inputs.PrivateEndpointConnectionPropertiesArgs.Builder)
    /**
     * @param privateEndpoint Private endpoint which the connection belongs to.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.PrivateEndpointPropertyArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.inputs.PrivateEndpointConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.PrivateEndpointPropertyArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Connection state of the private endpoint connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.PrivateLinkServiceConnectionStatePropertyArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.inputs.PrivateEndpointConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.PrivateLinkServiceConnectionStatePropertyArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridcompute.inputs.ServiceStatusesArgs.Builder)
    /**
     * @param extensionService The state of the extension service on the Arc-enabled machine.
     * @return builder
     */
    inline def extensionService(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.ServiceStatusArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.inputs.ServiceStatusesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.ServiceStatusArgs.builder
      builder.extensionService(args(argsBuilder).build)

    /**
     * @param guestConfigurationService The state of the guest configuration service on the Arc-enabled machine.
     * @return builder
     */
    inline def guestConfigurationService(args: Endofunction[com.pulumi.azurenative.hybridcompute.inputs.ServiceStatusArgs.Builder]):
        com.pulumi.azurenative.hybridcompute.inputs.ServiceStatusesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcompute.inputs.ServiceStatusArgs.builder
      builder.guestConfigurationService(args(argsBuilder).build)
