package org.ukiba.ko_pulumi
package azurenative

object containerservice_ext:
  extension (builder: com.pulumi.azurenative.containerservice.AgentPoolArgs.Builder)
    /**
     * @param creationData CreationData to be used to specify the source Snapshot ID if the node pool will be created/upgraded using a snapshot.
     * @return builder
     */
    inline def creationData(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.CreationDataArgs.Builder]):
        com.pulumi.azurenative.containerservice.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.CreationDataArgs.builder
      builder.creationData(args(argsBuilder).build)

    /**
     * @param gatewayProfile Profile specific to a managed agent pool in Gateway mode. This field cannot be set if agent pool mode is not Gateway.
     * @return builder
     */
    inline def gatewayProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AgentPoolGatewayProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AgentPoolGatewayProfileArgs.builder
      builder.gatewayProfile(args(argsBuilder).build)

    /**
     * @param gpuProfile GPU settings for the Agent Pool.
     * @return builder
     */
    inline def gpuProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.GPUProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.GPUProfileArgs.builder
      builder.gpuProfile(args(argsBuilder).build)

    /**
     * @param kubeletConfig The Kubelet configuration on the agent pool nodes.
     * @return builder
     */
    inline def kubeletConfig(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.KubeletConfigArgs.Builder]):
        com.pulumi.azurenative.containerservice.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.KubeletConfigArgs.builder
      builder.kubeletConfig(args(argsBuilder).build)

    /**
     * @param linuxOSConfig The OS configuration of Linux agent nodes.
     * @return builder
     */
    inline def linuxOSConfig(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.LinuxOSConfigArgs.Builder]):
        com.pulumi.azurenative.containerservice.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.LinuxOSConfigArgs.builder
      builder.linuxOSConfig(args(argsBuilder).build)

    /**
     * @param localDNSProfile Configures the per-node local DNS, with VnetDNS and KubeDNS overrides. LocalDNS helps improve performance and reliability of DNS resolution in an AKS cluster. For more details see aka.ms/aks/localdns.
     * @return builder
     */
    inline def localDNSProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.LocalDNSProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.LocalDNSProfileArgs.builder
      builder.localDNSProfile(args(argsBuilder).build)

    /**
     * @param networkProfile Network-related settings of an agent pool.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AgentPoolNetworkProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AgentPoolNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param powerState Whether the Agent Pool is running or stopped. When an Agent Pool is first created it is initially Running. The Agent Pool can be stopped by setting this field to Stopped. A stopped Agent Pool stops all of its VMs and does not accrue billing charges. An Agent Pool can only be stopped if it is Running and provisioning state is Succeeded
     * @return builder
     */
    inline def powerState(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PowerStateArgs.Builder]):
        com.pulumi.azurenative.containerservice.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.PowerStateArgs.builder
      builder.powerState(args(argsBuilder).build)

    /**
     * @param securityProfile The security settings of an agent pool.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AgentPoolSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AgentPoolSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param upgradeSettings Settings for upgrading the agentpool
     * @return builder
     */
    inline def upgradeSettings(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AgentPoolUpgradeSettingsArgs.Builder]):
        com.pulumi.azurenative.containerservice.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AgentPoolUpgradeSettingsArgs.builder
      builder.upgradeSettings(args(argsBuilder).build)

    /**
     * @param virtualMachineNodesStatus The status of nodes in a VirtualMachines agent pool.
     * @return builder
     */
    inline def virtualMachineNodesStatus(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.VirtualMachineNodesArgs.Builder]*):
        com.pulumi.azurenative.containerservice.AgentPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.VirtualMachineNodesArgs.builder
      builder.virtualMachineNodesStatus(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualMachinesProfile Specifications on VirtualMachines agent pool.
     * @return builder
     */
    inline def virtualMachinesProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.VirtualMachinesProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.VirtualMachinesProfileArgs.builder
      builder.virtualMachinesProfile(args(argsBuilder).build)

    /**
     * @param windowsProfile The Windows agent pool&#39;s specific profile.
     * @return builder
     */
    inline def windowsProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AgentPoolWindowsProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AgentPoolWindowsProfileArgs.builder
      builder.windowsProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.AutoUpgradeProfileArgs.Builder)
    /**
     * @param nodeImageSelection The node image upgrade to be applied to the target clusters in auto upgrade.
     * @return builder
     */
    inline def nodeImageSelection(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AutoUpgradeNodeImageSelectionArgs.Builder]):
        com.pulumi.azurenative.containerservice.AutoUpgradeProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AutoUpgradeNodeImageSelectionArgs.builder
      builder.nodeImageSelection(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.FleetArgs.Builder)
    /**
     * @param hubProfile The FleetHubProfile configures the Fleet&#39;s hub.
     * @return builder
     */
    inline def hubProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.FleetHubProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.FleetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.FleetHubProfileArgs.builder
      builder.hubProfile(args(argsBuilder).build)

    /**
     * @param identity Managed identity.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.containerservice.FleetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.FleetManagedNamespaceArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.FleetManagedNamespacePropertiesArgs.Builder]):
        com.pulumi.azurenative.containerservice.FleetManagedNamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.FleetManagedNamespacePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.FleetUpdateStrategyArgs.Builder)
    /**
     * @param strategy Defines the update sequence of the clusters.
     * @return builder
     */
    inline def strategy(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.UpdateRunStrategyArgs.Builder]):
        com.pulumi.azurenative.containerservice.FleetUpdateStrategyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.UpdateRunStrategyArgs.builder
      builder.strategy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.IdentityBindingArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.IdentityBindingPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerservice.IdentityBindingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.IdentityBindingPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.JWTAuthenticatorArgs.Builder)
    /**
     * @param properties The properties of JWTAuthenticator. For details on how to configure the properties of a JWT authenticator, please refer to the Kubernetes documentation: https://kubernetes.io/docs/reference/access-authn-authz/authentication/#using-authentication-configuration. Please note that not all fields available in the Kubernetes documentation are supported by AKS. For troubleshooting, please see https://aka.ms/aks-external-issuers-docs.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerservice.JWTAuthenticatorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.LoadBalancerArgs.Builder)
    /**
     * @param nodeSelector Nodes that match this selector will be possible members of this load balancer.
     * @return builder
     */
    inline def nodeSelector(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.LabelSelectorArgs.Builder]):
        com.pulumi.azurenative.containerservice.LoadBalancerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.LabelSelectorArgs.builder
      builder.nodeSelector(args(argsBuilder).build)

    /**
     * @param serviceLabelSelector Only services that must match this selector can be placed on this load balancer.
     * @return builder
     */
    inline def serviceLabelSelector(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.LabelSelectorArgs.Builder]):
        com.pulumi.azurenative.containerservice.LoadBalancerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.LabelSelectorArgs.builder
      builder.serviceLabelSelector(args(argsBuilder).build)

    /**
     * @param serviceNamespaceSelector Services created in namespaces that match the selector can be placed on this load balancer.
     * @return builder
     */
    inline def serviceNamespaceSelector(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.LabelSelectorArgs.Builder]):
        com.pulumi.azurenative.containerservice.LoadBalancerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.LabelSelectorArgs.builder
      builder.serviceNamespaceSelector(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.MaintenanceConfigurationArgs.Builder)
    /**
     * @param maintenanceWindow Maintenance window for the maintenance configuration.
     * @return builder
     */
    inline def maintenanceWindow(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.MaintenanceWindowArgs.Builder]):
        com.pulumi.azurenative.containerservice.MaintenanceConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.MaintenanceWindowArgs.builder
      builder.maintenanceWindow(args(argsBuilder).build)

    /**
     * @param notAllowedTime Time slots on which upgrade is not allowed.
     * @return builder
     */
    inline def notAllowedTime(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.TimeSpanArgs.Builder]*):
        com.pulumi.azurenative.containerservice.MaintenanceConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.TimeSpanArgs.builder
      builder.notAllowedTime(args.map(_(argsBuilder).build)*)

    /**
     * @param timeInWeek Time slots during the week when planned maintenance is allowed to proceed. If two array entries specify the same day of the week, the applied configuration is the union of times in both entries.
     * @return builder
     */
    inline def timeInWeek(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.TimeInWeekArgs.Builder]*):
        com.pulumi.azurenative.containerservice.MaintenanceConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.TimeInWeekArgs.builder
      builder.timeInWeek(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder)
    /**
     * @param aadProfile The Azure Active Directory configuration.
     * @return builder
     */
    inline def aadProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterAADProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterAADProfileArgs.builder
      builder.aadProfile(args(argsBuilder).build)

    /**
     * @param addonProfiles The profile of managed cluster add-on.
     * @return builder
     */
    inline def addonProfiles(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.containerservice.inputs.ManagedClusterAddonProfileArgs.Builder, com.pulumi.azurenative.containerservice.inputs.ManagedClusterAddonProfileArgs]]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      builder.addonProfiles(entries(MapEntries.empty(args => args(com.pulumi.azurenative.containerservice.inputs.ManagedClusterAddonProfileArgs.builder).build)).asJava)

    /**
     * @param agentPoolProfiles The agent pool properties.
     * @return builder
     */
    inline def agentPoolProfiles(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder]*):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.builder
      builder.agentPoolProfiles(args.map(_(argsBuilder).build)*)

    /**
     * @param aiToolchainOperatorProfile AI toolchain operator settings that apply to the whole cluster.
     * @return builder
     */
    inline def aiToolchainOperatorProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterAIToolchainOperatorProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterAIToolchainOperatorProfileArgs.builder
      builder.aiToolchainOperatorProfile(args(argsBuilder).build)

    /**
     * @param apiServerAccessProfile The access profile for managed cluster API server.
     * @return builder
     */
    inline def apiServerAccessProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterAPIServerAccessProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterAPIServerAccessProfileArgs.builder
      builder.apiServerAccessProfile(args(argsBuilder).build)

    /**
     * @param autoScalerProfile Parameters to be applied to the cluster-autoscaler when enabled
     * @return builder
     */
    inline def autoScalerProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterPropertiesAutoScalerProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterPropertiesAutoScalerProfileArgs.builder
      builder.autoScalerProfile(args(argsBuilder).build)

    /**
     * @param autoUpgradeProfile The auto upgrade configuration.
     * @return builder
     */
    inline def autoUpgradeProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterAutoUpgradeProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterAutoUpgradeProfileArgs.builder
      builder.autoUpgradeProfile(args(argsBuilder).build)

    /**
     * @param azureMonitorProfile Azure Monitor addon profiles for monitoring the managed cluster.
     * @return builder
     */
    inline def azureMonitorProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterAzureMonitorProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterAzureMonitorProfileArgs.builder
      builder.azureMonitorProfile(args(argsBuilder).build)

    /**
     * @param bootstrapProfile Profile of the cluster bootstrap configuration.
     * @return builder
     */
    inline def bootstrapProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterBootstrapProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterBootstrapProfileArgs.builder
      builder.bootstrapProfile(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the Virtual Machine.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param httpProxyConfig Configurations for provisioning the cluster with HTTP proxy servers.
     * @return builder
     */
    inline def httpProxyConfig(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterHTTPProxyConfigArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterHTTPProxyConfigArgs.builder
      builder.httpProxyConfig(args(argsBuilder).build)

    /**
     * @param identity The identity of the managed cluster, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterIdentityArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param identityProfile The user identity associated with the managed cluster. This identity will be used by the kubelet. Only one user assigned identity is allowed. The only accepted key is &#34;kubeletidentity&#34;, with value of &#34;resourceId&#34;: &#34;/subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.ManagedIdentity/userAssignedIdentities/{identityName}&#34;.
     * @return builder
     */
    inline def identityProfile(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.containerservice.inputs.UserAssignedIdentityArgs.Builder, com.pulumi.azurenative.containerservice.inputs.UserAssignedIdentityArgs]]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      builder.identityProfile(entries(MapEntries.empty(args => args(com.pulumi.azurenative.containerservice.inputs.UserAssignedIdentityArgs.builder).build)).asJava)

    /**
     * @param ingressProfile Ingress profile for the managed cluster.
     * @return builder
     */
    inline def ingressProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterIngressProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterIngressProfileArgs.builder
      builder.ingressProfile(args(argsBuilder).build)

    /**
     * @param linuxProfile The profile for Linux VMs in the Managed Cluster.
     * @return builder
     */
    inline def linuxProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ContainerServiceLinuxProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ContainerServiceLinuxProfileArgs.builder
      builder.linuxProfile(args(argsBuilder).build)

    /**
     * @param metricsProfile Optional cluster metrics configuration.
     * @return builder
     */
    inline def metricsProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterMetricsProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterMetricsProfileArgs.builder
      builder.metricsProfile(args(argsBuilder).build)

    /**
     * @param networkProfile The network configuration profile.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ContainerServiceNetworkProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ContainerServiceNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param nodeProvisioningProfile Node provisioning settings that apply to the whole cluster.
     * @return builder
     */
    inline def nodeProvisioningProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterNodeProvisioningProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterNodeProvisioningProfileArgs.builder
      builder.nodeProvisioningProfile(args(argsBuilder).build)

    /**
     * @param nodeResourceGroupProfile Profile of the node resource group configuration.
     * @return builder
     */
    inline def nodeResourceGroupProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterNodeResourceGroupProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterNodeResourceGroupProfileArgs.builder
      builder.nodeResourceGroupProfile(args(argsBuilder).build)

    /**
     * @param oidcIssuerProfile The OIDC issuer profile of the Managed Cluster.
     * @return builder
     */
    inline def oidcIssuerProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterOIDCIssuerProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterOIDCIssuerProfileArgs.builder
      builder.oidcIssuerProfile(args(argsBuilder).build)

    /**
     * @param podIdentityProfile The pod identity profile of the Managed Cluster. See [use AAD pod identity](https://docs.microsoft.com/azure/aks/use-azure-ad-pod-identity) for more details on AAD pod identity integration.
     * @return builder
     */
    inline def podIdentityProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterPodIdentityProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterPodIdentityProfileArgs.builder
      builder.podIdentityProfile(args(argsBuilder).build)

    /**
     * @param privateLinkResources Private link resources associated with the cluster.
     * @return builder
     */
    inline def privateLinkResources(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PrivateLinkResourceArgs.Builder]*):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.PrivateLinkResourceArgs.builder
      builder.privateLinkResources(args.map(_(argsBuilder).build)*)

    /**
     * @param securityProfile Security profile for the managed cluster.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param serviceMeshProfile Service mesh profile for a managed cluster.
     * @return builder
     */
    inline def serviceMeshProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ServiceMeshProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ServiceMeshProfileArgs.builder
      builder.serviceMeshProfile(args(argsBuilder).build)

    /**
     * @param servicePrincipalProfile Information about a service principal identity for the cluster to use for manipulating Azure APIs.
     * @return builder
     */
    inline def servicePrincipalProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterServicePrincipalProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterServicePrincipalProfileArgs.builder
      builder.servicePrincipalProfile(args(argsBuilder).build)

    /**
     * @param sku The managed cluster SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterSKUArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterSKUArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param storageProfile Storage profile for the managed cluster.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

    /**
     * @param upgradeSettings Settings for upgrading a cluster.
     * @return builder
     */
    inline def upgradeSettings(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ClusterUpgradeSettingsArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ClusterUpgradeSettingsArgs.builder
      builder.upgradeSettings(args(argsBuilder).build)

    /**
     * @param windowsProfile The profile for Windows VMs in the Managed Cluster.
     * @return builder
     */
    inline def windowsProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterWindowsProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterWindowsProfileArgs.builder
      builder.windowsProfile(args(argsBuilder).build)

    /**
     * @param workloadAutoScalerProfile Workload Auto-scaler profile for the managed cluster.
     * @return builder
     */
    inline def workloadAutoScalerProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterWorkloadAutoScalerProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterWorkloadAutoScalerProfileArgs.builder
      builder.workloadAutoScalerProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.ManagedClusterSnapshotArgs.Builder)
    /**
     * @param creationData CreationData to be used to specify the source resource ID to create this snapshot.
     * @return builder
     */
    inline def creationData(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.CreationDataArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedClusterSnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.CreationDataArgs.builder
      builder.creationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.ManagedNamespaceArgs.Builder)
    /**
     * @param properties Properties of a namespace.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.NamespacePropertiesArgs.Builder]):
        com.pulumi.azurenative.containerservice.ManagedNamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.NamespacePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.MeshMembershipArgs.Builder)
    /**
     * @param properties Mesh membership properties of a managed cluster.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.MeshMembershipPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerservice.MeshMembershipArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.MeshMembershipPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.NamespaceArgs.Builder)
    /**
     * @param properties Properties of a namespace.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.NamespacePropertiesArgs.Builder]):
        com.pulumi.azurenative.containerservice.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.NamespacePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint The resource of private endpoint.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.containerservice.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.containerservice.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.SnapshotArgs.Builder)
    /**
     * @param creationData CreationData to be used to specify the source agent pool resource ID to create this snapshot.
     * @return builder
     */
    inline def creationData(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.CreationDataArgs.Builder]):
        com.pulumi.azurenative.containerservice.SnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.CreationDataArgs.builder
      builder.creationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.UpdateRunArgs.Builder)
    /**
     * @param managedClusterUpdate The update to be applied to all clusters in the UpdateRun. The managedClusterUpdate can be modified until the run is started.
     * @return builder
     */
    inline def managedClusterUpdate(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterUpdateArgs.Builder]):
        com.pulumi.azurenative.containerservice.UpdateRunArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterUpdateArgs.builder
      builder.managedClusterUpdate(args(argsBuilder).build)

    /**
     * @param strategy The strategy defines the order in which the clusters will be updated.
     * If not set, all members will be updated sequentially. The UpdateRun status will show a single UpdateStage and a single UpdateGroup targeting all members.
     * The strategy of the UpdateRun can be modified until the run is started.
     * @return builder
     */
    inline def strategy(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.UpdateRunStrategyArgs.Builder]):
        com.pulumi.azurenative.containerservice.UpdateRunArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.UpdateRunStrategyArgs.builder
      builder.strategy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.AdvancedNetworkingArgs.Builder)
    /**
     * @param observability Observability profile to enable advanced network metrics and flow logs with historical contexts.
     * @return builder
     */
    inline def observability(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AdvancedNetworkingObservabilityArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.AdvancedNetworkingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AdvancedNetworkingObservabilityArgs.builder
      builder.observability(args(argsBuilder).build)

    /**
     * @param security Security profile to enable security features on cilium based cluster.
     * @return builder
     */
    inline def security(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AdvancedNetworkingSecurityArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.AdvancedNetworkingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AdvancedNetworkingSecurityArgs.builder
      builder.security(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.AgentPoolNetworkProfileArgs.Builder)
    /**
     * @param allowedHostPorts The port ranges that are allowed to access. The specified ranges are allowed to overlap.
     * @return builder
     */
    inline def allowedHostPorts(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PortRangeArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.AgentPoolNetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.PortRangeArgs.builder
      builder.allowedHostPorts(args.map(_(argsBuilder).build)*)

    /**
     * @param nodePublicIPTags IPTags of instance-level public IPs.
     * @return builder
     */
    inline def nodePublicIPTags(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.IPTagArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.AgentPoolNetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.IPTagArgs.builder
      builder.nodePublicIPTags(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ClusterUpgradeSettingsArgs.Builder)
    /**
     * @param overrideSettings Settings for overrides.
     * @return builder
     */
    inline def overrideSettings(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.UpgradeOverrideSettingsArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ClusterUpgradeSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.UpgradeOverrideSettingsArgs.builder
      builder.overrideSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ContainerServiceLinuxProfileArgs.Builder)
    /**
     * @param ssh The SSH configuration for Linux-based VMs running on Azure.
     * @return builder
     */
    inline def ssh(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ContainerServiceSshConfigurationArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ContainerServiceLinuxProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ContainerServiceSshConfigurationArgs.builder
      builder.ssh(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ContainerServiceNetworkProfileArgs.Builder)
    /**
     * @param advancedNetworking Advanced Networking profile for enabling observability and security feature suite on a cluster. For more information see aka.ms/aksadvancednetworking.
     * @return builder
     */
    inline def advancedNetworking(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AdvancedNetworkingArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ContainerServiceNetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AdvancedNetworkingArgs.builder
      builder.advancedNetworking(args(argsBuilder).build)

    /**
     * @param loadBalancerProfile Profile of the cluster load balancer.
     * @return builder
     */
    inline def loadBalancerProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ContainerServiceNetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileArgs.builder
      builder.loadBalancerProfile(args(argsBuilder).build)

    /**
     * @param natGatewayProfile Profile of the cluster NAT gateway.
     * @return builder
     */
    inline def natGatewayProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterNATGatewayProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ContainerServiceNetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterNATGatewayProfileArgs.builder
      builder.natGatewayProfile(args(argsBuilder).build)

    /**
     * @param staticEgressGatewayProfile The profile for Static Egress Gateway addon. For more details about Static Egress Gateway, see https://aka.ms/aks/static-egress-gateway.
     * @return builder
     */
    inline def staticEgressGatewayProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterStaticEgressGatewayProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ContainerServiceNetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterStaticEgressGatewayProfileArgs.builder
      builder.staticEgressGatewayProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ContainerServiceSshConfigurationArgs.Builder)
    /**
     * @param publicKeys The list of SSH public keys used to authenticate with Linux-based VMs. A maximum of 1 key may be specified.
     * @return builder
     */
    inline def publicKeys(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ContainerServiceSshPublicKeyArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.ContainerServiceSshConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.ContainerServiceSshPublicKeyArgs.builder
      builder.publicKeys(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.FleetHubProfileArgs.Builder)
    /**
     * @param agentProfile The agent profile for the Fleet hub.
     * @return builder
     */
    inline def agentProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AgentProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.FleetHubProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AgentProfileArgs.builder
      builder.agentProfile(args(argsBuilder).build)

    /**
     * @param apiServerAccessProfile The access profile for the Fleet hub API server.
     * @return builder
     */
    inline def apiServerAccessProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.APIServerAccessProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.FleetHubProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.APIServerAccessProfileArgs.builder
      builder.apiServerAccessProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.FleetManagedNamespacePropertiesArgs.Builder)
    /**
     * @param managedNamespaceProperties The namespace properties for the fleet managed namespace.
     * @return builder
     */
    inline def managedNamespaceProperties(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedNamespacePropertiesArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.FleetManagedNamespacePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedNamespacePropertiesArgs.builder
      builder.managedNamespaceProperties(args(argsBuilder).build)

    /**
     * @param propagationPolicy The profile of the propagation to create the namespace.
     * @return builder
     */
    inline def propagationPolicy(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PropagationPolicyArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.FleetManagedNamespacePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.PropagationPolicyArgs.builder
      builder.propagationPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.IdentityBindingPropertiesArgs.Builder)
    /**
     * @param managedIdentity Managed identity profile for the identity binding.
     * @return builder
     */
    inline def managedIdentity(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.IdentityBindingManagedIdentityProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.IdentityBindingPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.IdentityBindingManagedIdentityProfileArgs.builder
      builder.managedIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.IstioCertificateAuthorityArgs.Builder)
    /**
     * @param plugin Plugin certificates information for Service Mesh.
     * @return builder
     */
    inline def plugin(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.IstioPluginCertificateAuthorityArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.IstioCertificateAuthorityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.IstioPluginCertificateAuthorityArgs.builder
      builder.plugin(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.IstioComponentsArgs.Builder)
    /**
     * @param egressGateways Istio egress gateways.
     * @return builder
     */
    inline def egressGateways(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.IstioEgressGatewayArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.IstioComponentsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.IstioEgressGatewayArgs.builder
      builder.egressGateways(args.map(_(argsBuilder).build)*)

    /**
     * @param ingressGateways Istio ingress gateways.
     * @return builder
     */
    inline def ingressGateways(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.IstioIngressGatewayArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.IstioComponentsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.IstioIngressGatewayArgs.builder
      builder.ingressGateways(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.IstioServiceMeshArgs.Builder)
    /**
     * @param certificateAuthority Istio Service Mesh Certificate Authority (CA) configuration. For now, we only support plugin certificates as described here https://aka.ms/asm-plugin-ca
     * @return builder
     */
    inline def certificateAuthority(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.IstioCertificateAuthorityArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.IstioServiceMeshArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.IstioCertificateAuthorityArgs.builder
      builder.certificateAuthority(args(argsBuilder).build)

    /**
     * @param components Istio components configuration.
     * @return builder
     */
    inline def components(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.IstioComponentsArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.IstioServiceMeshArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.IstioComponentsArgs.builder
      builder.components(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorClaimMappingsArgs.Builder)
    /**
     * @param extra The expression to extract extra attribute from the token claims. When not provided, no extra attributes are extracted from the token claims.
     * @return builder
     */
    inline def extra(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorExtraClaimMappingExpressionArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorClaimMappingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorExtraClaimMappingExpressionArgs.builder
      builder.extra(args.map(_(argsBuilder).build)*)

    /**
     * @param groups The expression to extract groups attribute from the token claims. When not provided, no groups are extracted from the token claims.
     * @return builder
     */
    inline def groups(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorClaimMappingExpressionArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorClaimMappingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorClaimMappingExpressionArgs.builder
      builder.groups(args(argsBuilder).build)

    /**
     * @param uid The expression to extract uid attribute from the token claims. When not provided, no uid is extracted from the token claims.
     * @return builder
     */
    inline def uid(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorClaimMappingExpressionArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorClaimMappingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorClaimMappingExpressionArgs.builder
      builder.uid(args(argsBuilder).build)

    /**
     * @param username The expression to extract username attribute from the token claims.
     * @return builder
     */
    inline def username(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorClaimMappingExpressionArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorClaimMappingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorClaimMappingExpressionArgs.builder
      builder.username(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorPropertiesArgs.Builder)
    /**
     * @param claimMappings The mappings that define how user attributes are extracted from the token claims.
     * @return builder
     */
    inline def claimMappings(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorClaimMappingsArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorClaimMappingsArgs.builder
      builder.claimMappings(args(argsBuilder).build)

    /**
     * @param claimValidationRules The rules that are applied to validate token claims to authenticate users. All the expressions must evaluate to true for validation to succeed.
     * @return builder
     */
    inline def claimValidationRules(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorValidationRuleArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorValidationRuleArgs.builder
      builder.claimValidationRules(args.map(_(argsBuilder).build)*)

    /**
     * @param issuer The JWT OIDC issuer details.
     * @return builder
     */
    inline def issuer(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorIssuerArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorIssuerArgs.builder
      builder.issuer(args(argsBuilder).build)

    /**
     * @param userValidationRules The rules that are applied to the mapped user before completing authentication. All the expressions must evaluate to true for validation to succeed.
     * @return builder
     */
    inline def userValidationRules(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorValidationRuleArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.JWTAuthenticatorValidationRuleArgs.builder
      builder.userValidationRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.LabelSelectorArgs.Builder)
    /**
     * @param matchExpressions matchExpressions is a list of label selector requirements. The requirements are ANDed.
     * @return builder
     */
    inline def matchExpressions(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.LabelSelectorRequirementArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.LabelSelectorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.LabelSelectorRequirementArgs.builder
      builder.matchExpressions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.LinuxOSConfigArgs.Builder)
    /**
     * @param sysctls Sysctl settings for Linux agent nodes.
     * @return builder
     */
    inline def sysctls(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.SysctlConfigArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.LinuxOSConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.SysctlConfigArgs.builder
      builder.sysctls(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.LocalDNSProfileArgs.Builder)
    /**
     * @param kubeDNSOverrides KubeDNS overrides apply to DNS traffic from pods with dnsPolicy:ClusterFirst (referred to as KubeDNS traffic).
     * @return builder
     */
    inline def kubeDNSOverrides(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.containerservice.inputs.LocalDNSOverrideArgs.Builder, com.pulumi.azurenative.containerservice.inputs.LocalDNSOverrideArgs]]):
        com.pulumi.azurenative.containerservice.inputs.LocalDNSProfileArgs.Builder =
      builder.kubeDNSOverrides(entries(MapEntries.empty(args => args(com.pulumi.azurenative.containerservice.inputs.LocalDNSOverrideArgs.builder).build)).asJava)

    /**
     * @param vnetDNSOverrides VnetDNS overrides apply to DNS traffic from pods with dnsPolicy:default or kubelet (referred to as VnetDNS traffic).
     * @return builder
     */
    inline def vnetDNSOverrides(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.containerservice.inputs.LocalDNSOverrideArgs.Builder, com.pulumi.azurenative.containerservice.inputs.LocalDNSOverrideArgs]]):
        com.pulumi.azurenative.containerservice.inputs.LocalDNSProfileArgs.Builder =
      builder.vnetDNSOverrides(entries(MapEntries.empty(args => args(com.pulumi.azurenative.containerservice.inputs.LocalDNSOverrideArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.MaintenanceWindowArgs.Builder)
    /**
     * @param notAllowedDates Date ranges on which upgrade is not allowed. &#39;utcOffset&#39; applies to this field. For example, with &#39;utcOffset: +02:00&#39; and &#39;dateSpan&#39; being &#39;2022-12-23&#39; to &#39;2023-01-03&#39;, maintenance will be blocked from &#39;2022-12-22 22:00&#39; to &#39;2023-01-03 22:00&#39; in UTC time.
     * @return builder
     */
    inline def notAllowedDates(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.DateSpanArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.MaintenanceWindowArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.DateSpanArgs.builder
      builder.notAllowedDates(args.map(_(argsBuilder).build)*)

    /**
     * @param schedule Recurrence schedule for the maintenance window.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ScheduleArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.MaintenanceWindowArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder)
    /**
     * @param creationData CreationData to be used to specify the source Snapshot ID if the node pool will be created/upgraded using a snapshot.
     * @return builder
     */
    inline def creationData(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.CreationDataArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.CreationDataArgs.builder
      builder.creationData(args(argsBuilder).build)

    /**
     * @param gatewayProfile Profile specific to a managed agent pool in Gateway mode. This field cannot be set if agent pool mode is not Gateway.
     * @return builder
     */
    inline def gatewayProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AgentPoolGatewayProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AgentPoolGatewayProfileArgs.builder
      builder.gatewayProfile(args(argsBuilder).build)

    /**
     * @param gpuProfile GPU settings for the Agent Pool.
     * @return builder
     */
    inline def gpuProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.GPUProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.GPUProfileArgs.builder
      builder.gpuProfile(args(argsBuilder).build)

    /**
     * @param kubeletConfig The Kubelet configuration on the agent pool nodes.
     * @return builder
     */
    inline def kubeletConfig(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.KubeletConfigArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.KubeletConfigArgs.builder
      builder.kubeletConfig(args(argsBuilder).build)

    /**
     * @param linuxOSConfig The OS configuration of Linux agent nodes.
     * @return builder
     */
    inline def linuxOSConfig(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.LinuxOSConfigArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.LinuxOSConfigArgs.builder
      builder.linuxOSConfig(args(argsBuilder).build)

    /**
     * @param localDNSProfile Configures the per-node local DNS, with VnetDNS and KubeDNS overrides. LocalDNS helps improve performance and reliability of DNS resolution in an AKS cluster. For more details see aka.ms/aks/localdns.
     * @return builder
     */
    inline def localDNSProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.LocalDNSProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.LocalDNSProfileArgs.builder
      builder.localDNSProfile(args(argsBuilder).build)

    /**
     * @param networkProfile Network-related settings of an agent pool.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AgentPoolNetworkProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AgentPoolNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param powerState Whether the Agent Pool is running or stopped. When an Agent Pool is first created it is initially Running. The Agent Pool can be stopped by setting this field to Stopped. A stopped Agent Pool stops all of its VMs and does not accrue billing charges. An Agent Pool can only be stopped if it is Running and provisioning state is Succeeded
     * @return builder
     */
    inline def powerState(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PowerStateArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.PowerStateArgs.builder
      builder.powerState(args(argsBuilder).build)

    /**
     * @param securityProfile The security settings of an agent pool.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AgentPoolSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AgentPoolSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param upgradeSettings Settings for upgrading the agentpool
     * @return builder
     */
    inline def upgradeSettings(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AgentPoolUpgradeSettingsArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AgentPoolUpgradeSettingsArgs.builder
      builder.upgradeSettings(args(argsBuilder).build)

    /**
     * @param virtualMachineNodesStatus The status of nodes in a VirtualMachines agent pool.
     * @return builder
     */
    inline def virtualMachineNodesStatus(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.VirtualMachineNodesArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.VirtualMachineNodesArgs.builder
      builder.virtualMachineNodesStatus(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualMachinesProfile Specifications on VirtualMachines agent pool.
     * @return builder
     */
    inline def virtualMachinesProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.VirtualMachinesProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.VirtualMachinesProfileArgs.builder
      builder.virtualMachinesProfile(args(argsBuilder).build)

    /**
     * @param windowsProfile The Windows agent pool&#39;s specific profile.
     * @return builder
     */
    inline def windowsProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AgentPoolWindowsProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAgentPoolProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AgentPoolWindowsProfileArgs.builder
      builder.windowsProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterAzureMonitorProfileArgs.Builder)
    /**
     * @param metrics Metrics profile for the Azure Monitor managed service for Prometheus addon. Collect out-of-the-box Kubernetes infrastructure metrics to send to an Azure Monitor Workspace and configure additional scraping for custom targets. See aka.ms/AzureManagedPrometheus for an overview.
     * @return builder
     */
    inline def metrics(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterAzureMonitorProfileMetricsArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAzureMonitorProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterAzureMonitorProfileMetricsArgs.builder
      builder.metrics(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterAzureMonitorProfileMetricsArgs.Builder)
    /**
     * @param kubeStateMetrics Kube State Metrics profile for the Azure Managed Prometheus addon. These optional settings are for the kube-state-metrics pod that is deployed with the addon. See aka.ms/AzureManagedPrometheus-optional-parameters for details.
     * @return builder
     */
    inline def kubeStateMetrics(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterAzureMonitorProfileKubeStateMetricsArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterAzureMonitorProfileMetricsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterAzureMonitorProfileKubeStateMetricsArgs.builder
      builder.kubeStateMetrics(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterIdentityArgs.Builder)
    /**
     * @param delegatedResources The delegated identity resources assigned to this managed cluster. This can only be set by another Azure Resource Provider, and managed cluster only accept one delegated identity resource. Internal use only.
     * @return builder
     */
    inline def delegatedResources(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.containerservice.inputs.DelegatedResourceArgs.Builder, com.pulumi.azurenative.containerservice.inputs.DelegatedResourceArgs]]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterIdentityArgs.Builder =
      builder.delegatedResources(entries(MapEntries.empty(args => args(com.pulumi.azurenative.containerservice.inputs.DelegatedResourceArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterIngressProfileArgs.Builder)
    /**
     * @param webAppRouting App Routing settings for the ingress profile. You can find an overview and onboarding guide for this feature at https://learn.microsoft.com/en-us/azure/aks/app-routing?tabs=default%2Cdeploy-app-default.
     * @return builder
     */
    inline def webAppRouting(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterIngressProfileWebAppRoutingArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterIngressProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterIngressProfileWebAppRoutingArgs.builder
      builder.webAppRouting(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterIngressProfileWebAppRoutingArgs.Builder)
    /**
     * @param nginx Configuration for the default NginxIngressController. See more at https://learn.microsoft.com/en-us/azure/aks/app-routing-nginx-configuration#the-default-nginx-ingress-controller.
     * @return builder
     */
    inline def nginx(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterIngressProfileNginxArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterIngressProfileWebAppRoutingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterIngressProfileNginxArgs.builder
      builder.nginx(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileArgs.Builder)
    /**
     * @param managedOutboundIPs Desired managed outbound IPs for the cluster load balancer.
     * @return builder
     */
    inline def managedOutboundIPs(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileManagedOutboundIPsArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileManagedOutboundIPsArgs.builder
      builder.managedOutboundIPs(args(argsBuilder).build)

    /**
     * @param outboundIPPrefixes Desired outbound IP Prefix resources for the cluster load balancer.
     * @return builder
     */
    inline def outboundIPPrefixes(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileOutboundIPPrefixesArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileOutboundIPPrefixesArgs.builder
      builder.outboundIPPrefixes(args(argsBuilder).build)

    /**
     * @param outboundIPs Desired outbound IP resources for the cluster load balancer.
     * @return builder
     */
    inline def outboundIPs(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileOutboundIPsArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileOutboundIPsArgs.builder
      builder.outboundIPs(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileOutboundIPPrefixesArgs.Builder)
    /**
     * @param publicIPPrefixes A list of public IP prefix resources.
     * @return builder
     */
    inline def publicIPPrefixes(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ResourceReferenceArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileOutboundIPPrefixesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.ResourceReferenceArgs.builder
      builder.publicIPPrefixes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileOutboundIPsArgs.Builder)
    /**
     * @param publicIPs A list of public IP resources.
     * @return builder
     */
    inline def publicIPs(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ResourceReferenceArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterLoadBalancerProfileOutboundIPsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.ResourceReferenceArgs.builder
      builder.publicIPs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterMetricsProfileArgs.Builder)
    /**
     * @param costAnalysis The configuration for detailed per-Kubernetes resource cost analysis.
     * @return builder
     */
    inline def costAnalysis(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterCostAnalysisArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterMetricsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterCostAnalysisArgs.builder
      builder.costAnalysis(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterNATGatewayProfileArgs.Builder)
    /**
     * @param managedOutboundIPProfile Profile of the managed outbound IP resources of the cluster NAT gateway.
     * @return builder
     */
    inline def managedOutboundIPProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterManagedOutboundIPProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterNATGatewayProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterManagedOutboundIPProfileArgs.builder
      builder.managedOutboundIPProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterPodIdentityArgs.Builder)
    /**
     * @param identity The user assigned identity details.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.UserAssignedIdentityArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterPodIdentityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.UserAssignedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterPodIdentityProfileArgs.Builder)
    /**
     * @param userAssignedIdentities The pod identities to use in the cluster.
     * @return builder
     */
    inline def userAssignedIdentities(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterPodIdentityArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterPodIdentityProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterPodIdentityArgs.builder
      builder.userAssignedIdentities(args.map(_(argsBuilder).build)*)

    /**
     * @param userAssignedIdentityExceptions The pod identity exceptions to allow.
     * @return builder
     */
    inline def userAssignedIdentityExceptions(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterPodIdentityExceptionArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterPodIdentityProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterPodIdentityExceptionArgs.builder
      builder.userAssignedIdentityExceptions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileArgs.Builder)
    /**
     * @param azureKeyVaultKms Azure Key Vault [key management service](https://kubernetes.io/docs/tasks/administer-cluster/kms-provider/) settings for the security profile.
     * @return builder
     */
    inline def azureKeyVaultKms(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AzureKeyVaultKmsArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AzureKeyVaultKmsArgs.builder
      builder.azureKeyVaultKms(args(argsBuilder).build)

    /**
     * @param defender Microsoft Defender settings for the security profile.
     * @return builder
     */
    inline def defender(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileDefenderArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileDefenderArgs.builder
      builder.defender(args(argsBuilder).build)

    /**
     * @param imageCleaner Image Cleaner settings for the security profile.
     * @return builder
     */
    inline def imageCleaner(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileImageCleanerArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileImageCleanerArgs.builder
      builder.imageCleaner(args(argsBuilder).build)

    /**
     * @param workloadIdentity Workload identity settings for the security profile. Workload identity enables Kubernetes applications to access Azure cloud resources securely with Azure AD. See https://aka.ms/aks/wi for more details.
     * @return builder
     */
    inline def workloadIdentity(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileWorkloadIdentityArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileWorkloadIdentityArgs.builder
      builder.workloadIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileDefenderArgs.Builder)
    /**
     * @param securityMonitoring Microsoft Defender threat detection for Cloud settings for the security profile.
     * @return builder
     */
    inline def securityMonitoring(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileDefenderSecurityMonitoringArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileDefenderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterSecurityProfileDefenderSecurityMonitoringArgs.builder
      builder.securityMonitoring(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileArgs.Builder)
    /**
     * @param blobCSIDriver AzureBlob CSI Driver settings for the storage profile.
     * @return builder
     */
    inline def blobCSIDriver(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileBlobCSIDriverArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileBlobCSIDriverArgs.builder
      builder.blobCSIDriver(args(argsBuilder).build)

    /**
     * @param diskCSIDriver AzureDisk CSI Driver settings for the storage profile.
     * @return builder
     */
    inline def diskCSIDriver(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileDiskCSIDriverArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileDiskCSIDriverArgs.builder
      builder.diskCSIDriver(args(argsBuilder).build)

    /**
     * @param fileCSIDriver AzureFile CSI Driver settings for the storage profile.
     * @return builder
     */
    inline def fileCSIDriver(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileFileCSIDriverArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileFileCSIDriverArgs.builder
      builder.fileCSIDriver(args(argsBuilder).build)

    /**
     * @param snapshotController Snapshot Controller settings for the storage profile.
     * @return builder
     */
    inline def snapshotController(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileSnapshotControllerArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterStorageProfileSnapshotControllerArgs.builder
      builder.snapshotController(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterUpdateArgs.Builder)
    /**
     * @param nodeImageSelection The node image upgrade to be applied to the target nodes in update run.
     * @return builder
     */
    inline def nodeImageSelection(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.NodeImageSelectionArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterUpdateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.NodeImageSelectionArgs.builder
      builder.nodeImageSelection(args(argsBuilder).build)

    /**
     * @param upgrade The upgrade to apply to the ManagedClusters.
     * @return builder
     */
    inline def upgrade(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterUpgradeSpecArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterUpdateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterUpgradeSpecArgs.builder
      builder.upgrade(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterWindowsProfileArgs.Builder)
    /**
     * @param gmsaProfile The Windows gMSA Profile in the Managed Cluster.
     * @return builder
     */
    inline def gmsaProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.WindowsGmsaProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterWindowsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.WindowsGmsaProfileArgs.builder
      builder.gmsaProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedClusterWorkloadAutoScalerProfileArgs.Builder)
    /**
     * @param keda KEDA (Kubernetes Event-driven Autoscaling) settings for the workload auto-scaler profile.
     * @return builder
     */
    inline def keda(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterWorkloadAutoScalerProfileKedaArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterWorkloadAutoScalerProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterWorkloadAutoScalerProfileKedaArgs.builder
      builder.keda(args(argsBuilder).build)

    /**
     * @param verticalPodAutoscaler VPA (Vertical Pod Autoscaler) settings for the workload auto-scaler profile.
     * @return builder
     */
    inline def verticalPodAutoscaler(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManagedClusterWorkloadAutoScalerProfileVerticalPodAutoscalerArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedClusterWorkloadAutoScalerProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManagedClusterWorkloadAutoScalerProfileVerticalPodAutoscalerArgs.builder
      builder.verticalPodAutoscaler(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ManagedNamespacePropertiesArgs.Builder)
    /**
     * @param defaultResourceQuota The default resource quota for the fleet managed namespace.
     * @return builder
     */
    inline def defaultResourceQuota(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ResourceQuotaArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ManagedNamespacePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ResourceQuotaArgs.builder
      builder.defaultResourceQuota(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.MetaV1LabelSelectorArgs.Builder)
    /**
     * @param matchExpressions matchExpressions is a list of label selector requirements. The requirements are ANDed.
     * @return builder
     */
    inline def matchExpressions(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.MetaV1LabelSelectorRequirementArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.MetaV1LabelSelectorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.MetaV1LabelSelectorRequirementArgs.builder
      builder.matchExpressions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.NamespacePropertiesArgs.Builder)
    /**
     * @param defaultNetworkPolicy The default network policy enforced upon the namespace. Customers can have other Kubernetes network policy objects under the namespace. All the network policies will be enforced.
     * @return builder
     */
    inline def defaultNetworkPolicy(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.NetworkPoliciesArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.NamespacePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.NetworkPoliciesArgs.builder
      builder.defaultNetworkPolicy(args(argsBuilder).build)

    /**
     * @param defaultResourceQuota The default resource quota enforced upon the namespace. Customers can have other Kubernetes resource quota objects under the namespace. All the resource quotas will be enforced.
     * @return builder
     */
    inline def defaultResourceQuota(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ResourceQuotaArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.NamespacePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ResourceQuotaArgs.builder
      builder.defaultResourceQuota(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.PlacementProfileArgs.Builder)
    /**
     * @param defaultClusterResourcePlacement The default ClusterResourcePlacement policy configuration.
     * @return builder
     */
    inline def defaultClusterResourcePlacement(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterResourcePlacementSpecArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.PlacementProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterResourcePlacementSpecArgs.builder
      builder.defaultClusterResourcePlacement(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.PlacementV1AffinityArgs.Builder)
    /**
     * @param clusterAffinity ClusterAffinity contains cluster affinity scheduling rules for the selected resources.
     * @return builder
     */
    inline def clusterAffinity(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterAffinityArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.PlacementV1AffinityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterAffinityArgs.builder
      builder.clusterAffinity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterAffinityArgs.Builder)
    /**
     * @param requiredDuringSchedulingIgnoredDuringExecution If the affinity requirements specified by this field are not met at scheduling time, the resource will not be scheduled onto the cluster. If the affinity requirements specified by this field cease to be met at some point after the placement (e.g. due to an update), the system may or may not try to eventually remove the resource from the cluster.
     * @return builder
     */
    inline def requiredDuringSchedulingIgnoredDuringExecution(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterSelectorArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterAffinityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterSelectorArgs.builder
      builder.requiredDuringSchedulingIgnoredDuringExecution(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterResourcePlacementSpecArgs.Builder)
    /**
     * @param policy Policy defines how to select member clusters to place the selected resources. If unspecified, all the joined member clusters are selected.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PlacementV1PlacementPolicyArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterResourcePlacementSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.PlacementV1PlacementPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterSelectorArgs.Builder)
    /**
     * @param clusterSelectorTerms ClusterSelectorTerms is a list of cluster selector terms. The terms are `ORed`.
     * @return builder
     */
    inline def clusterSelectorTerms(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterSelectorTermArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterSelectorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterSelectorTermArgs.builder
      builder.clusterSelectorTerms(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterSelectorTermArgs.Builder)
    /**
     * @param labelSelector LabelSelector is a label query over all the joined member clusters. Clusters matching the query are selected. If you specify both label and property selectors in the same term, the results are AND&#39;d.
     * @return builder
     */
    inline def labelSelector(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.MetaV1LabelSelectorArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterSelectorTermArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.MetaV1LabelSelectorArgs.builder
      builder.labelSelector(args(argsBuilder).build)

    /**
     * @param propertySelector PropertySelector is a property query over all joined member clusters. Clusters matching the query are selected. If you specify both label and property selectors in the same term, the results are AND&#39;d. At this moment, PropertySelector can only be used with `RequiredDuringSchedulingIgnoredDuringExecution` affinity terms. This field is beta-level; it is for the property-based scheduling feature and is only functional when a property provider is enabled in the deployment.
     * @return builder
     */
    inline def propertySelector(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PlacementV1PropertySelectorArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.PlacementV1ClusterSelectorTermArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.PlacementV1PropertySelectorArgs.builder
      builder.propertySelector(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.PlacementV1PlacementPolicyArgs.Builder)
    /**
     * @param affinity Affinity contains cluster affinity scheduling rules. Defines which member clusters to place the selected resources. Only valid if the placement type is &#34;PickAll&#34; or &#34;PickN&#34;.
     * @return builder
     */
    inline def affinity(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PlacementV1AffinityArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.PlacementV1PlacementPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.PlacementV1AffinityArgs.builder
      builder.affinity(args(argsBuilder).build)

    /**
     * @param tolerations If specified, the ClusterResourcePlacement&#39;s Tolerations. Tolerations cannot be updated or deleted. This field is beta-level and is for the taints and tolerations feature.
     * @return builder
     */
    inline def tolerations(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PlacementV1TolerationArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.PlacementV1PlacementPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.PlacementV1TolerationArgs.builder
      builder.tolerations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.PlacementV1PropertySelectorArgs.Builder)
    /**
     * @param matchExpressions MatchExpressions is an array of PropertySelectorRequirements. The requirements are AND&#39;d.
     * @return builder
     */
    inline def matchExpressions(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PlacementV1PropertySelectorRequirementArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.PlacementV1PropertySelectorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.PlacementV1PropertySelectorRequirementArgs.builder
      builder.matchExpressions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.PropagationPolicyArgs.Builder)
    /**
     * @param placementProfile The profile to be used for propagation via placement.
     * @return builder
     */
    inline def placementProfile(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.PlacementProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.PropagationPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.PlacementProfileArgs.builder
      builder.placementProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ScaleProfileArgs.Builder)
    /**
     * @param manual Specifications on how to scale the VirtualMachines agent pool to a fixed size.
     * @return builder
     */
    inline def manual(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ManualScaleProfileArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.ScaleProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.ManualScaleProfileArgs.builder
      builder.manual(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ScheduleArgs.Builder)
    /**
     * @param absoluteMonthly For schedules like: &#39;recur every month on the 15th&#39; or &#39;recur every 3 months on the 20th&#39;.
     * @return builder
     */
    inline def absoluteMonthly(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.AbsoluteMonthlyScheduleArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.AbsoluteMonthlyScheduleArgs.builder
      builder.absoluteMonthly(args(argsBuilder).build)

    /**
     * @param daily For schedules like: &#39;recur every day&#39; or &#39;recur every 3 days&#39;.
     * @return builder
     */
    inline def daily(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.DailyScheduleArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.DailyScheduleArgs.builder
      builder.daily(args(argsBuilder).build)

    /**
     * @param relativeMonthly For schedules like: &#39;recur every month on the first Monday&#39; or &#39;recur every 3 months on last Friday&#39;.
     * @return builder
     */
    inline def relativeMonthly(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.RelativeMonthlyScheduleArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.RelativeMonthlyScheduleArgs.builder
      builder.relativeMonthly(args(argsBuilder).build)

    /**
     * @param weekly For schedules like: &#39;recur every Monday&#39; or &#39;recur every 3 weeks on Wednesday&#39;.
     * @return builder
     */
    inline def weekly(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.WeeklyScheduleArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.WeeklyScheduleArgs.builder
      builder.weekly(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.ServiceMeshProfileArgs.Builder)
    /**
     * @param istio Istio service mesh configuration.
     * @return builder
     */
    inline def istio(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.IstioServiceMeshArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.ServiceMeshProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.IstioServiceMeshArgs.builder
      builder.istio(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.UpdateRunStrategyArgs.Builder)
    /**
     * @param stages The list of stages that compose this update run. Min size: 1.
     * @return builder
     */
    inline def stages(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.UpdateStageArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.UpdateRunStrategyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.UpdateStageArgs.builder
      builder.stages(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.UpdateStageArgs.Builder)
    /**
     * @param groups Defines the groups to be executed in parallel in this stage. Duplicate groups are not allowed. Min size: 1.
     * @return builder
     */
    inline def groups(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.UpdateGroupArgs.Builder]*):
        com.pulumi.azurenative.containerservice.inputs.UpdateStageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerservice.inputs.UpdateGroupArgs.builder
      builder.groups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerservice.inputs.VirtualMachinesProfileArgs.Builder)
    /**
     * @param scale Specifications on how to scale a VirtualMachines agent pool.
     * @return builder
     */
    inline def scale(args: Endofunction[com.pulumi.azurenative.containerservice.inputs.ScaleProfileArgs.Builder]):
        com.pulumi.azurenative.containerservice.inputs.VirtualMachinesProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerservice.inputs.ScaleProfileArgs.builder
      builder.scale(args(argsBuilder).build)
