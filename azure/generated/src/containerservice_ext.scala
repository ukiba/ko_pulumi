package org.ukiba.ko_pulumi
package azure

object containerservice_ext:
  extension (builder: com.pulumi.azure.containerservice.AutomaticClusterArgs.Builder)
    /**
     * @param apiServerAccess An `apiServerAccess` block as defined below.
     * @return builder
     */
    inline def apiServerAccess(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterApiServerAccessArgs.Builder]):
        com.pulumi.azure.containerservice.AutomaticClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterApiServerAccessArgs.builder
      builder.apiServerAccess(args(argsBuilder).build)

    /**
     * @param hostedSystem A `hostedSystem` block as defined below.
     * @return builder
     */
    inline def hostedSystem(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterHostedSystemArgs.Builder]):
        com.pulumi.azure.containerservice.AutomaticClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterHostedSystemArgs.builder
      builder.hostedSystem(args(argsBuilder).build)

    /**
     * @param identity An `identity` block as defined below.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.AutomaticClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param privateCluster A `privateCluster` block as defined below.
     * @return builder
     */
    inline def privateCluster(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterPrivateClusterArgs.Builder]):
        com.pulumi.azure.containerservice.AutomaticClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterPrivateClusterArgs.builder
      builder.privateCluster(args(argsBuilder).build)

    /**
     * @param serviceMesh A `serviceMesh` block as defined below.
     * @return builder
     */
    inline def serviceMesh(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterServiceMeshArgs.Builder]):
        com.pulumi.azure.containerservice.AutomaticClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterServiceMeshArgs.builder
      builder.serviceMesh(args(argsBuilder).build)

    /**
     * @param webAppRoutingIngress A `webAppRoutingIngress` block as defined below.
     * @return builder
     */
    inline def webAppRoutingIngress(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterWebAppRoutingIngressArgs.Builder]):
        com.pulumi.azure.containerservice.AutomaticClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterWebAppRoutingIngressArgs.builder
      builder.webAppRoutingIngress(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.ConnectedRegistryArgs.Builder)
    /**
     * @param notifications One or more `notification` blocks as defined below.
     * @return builder
     */
    inline def notifications(args: Endofunction[com.pulumi.azure.containerservice.inputs.ConnectedRegistryNotificationArgs.Builder]*):
        com.pulumi.azure.containerservice.ConnectedRegistryArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.ConnectedRegistryNotificationArgs.builder
      builder.notifications(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.FleetUpdateRunArgs.Builder)
    /**
     * @param managedClusterUpdate A `managedClusterUpdate` block as defined below.
     * @return builder
     */
    inline def managedClusterUpdate(args: Endofunction[com.pulumi.azure.containerservice.inputs.FleetUpdateRunManagedClusterUpdateArgs.Builder]):
        com.pulumi.azure.containerservice.FleetUpdateRunArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.FleetUpdateRunManagedClusterUpdateArgs.builder
      builder.managedClusterUpdate(args(argsBuilder).build)

    /**
     * @param stages One or more `stage` blocks as defined below. Only one of `stage` or `fleetUpdateStrategyId` can be specified.
     * @return builder
     */
    inline def stages(args: Endofunction[com.pulumi.azure.containerservice.inputs.FleetUpdateRunStageArgs.Builder]*):
        com.pulumi.azure.containerservice.FleetUpdateRunArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.FleetUpdateRunStageArgs.builder
      builder.stages(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.FleetUpdateStrategyArgs.Builder)
    /**
     * @param stages One or more `stage` blocks as defined below.
     * @return builder
     */
    inline def stages(args: Endofunction[com.pulumi.azure.containerservice.inputs.FleetUpdateStrategyStageArgs.Builder]*):
        com.pulumi.azure.containerservice.FleetUpdateStrategyArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.FleetUpdateStrategyStageArgs.builder
      builder.stages(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.FluxConfigurationArgs.Builder)
    /**
     * @param blobStorage An `blobStorage` block as defined below.
     * @return builder
     */
    inline def blobStorage(args: Endofunction[com.pulumi.azure.containerservice.inputs.FluxConfigurationBlobStorageArgs.Builder]):
        com.pulumi.azure.containerservice.FluxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.FluxConfigurationBlobStorageArgs.builder
      builder.blobStorage(args(argsBuilder).build)

    /**
     * @param bucket A `bucket` block as defined below.
     * @return builder
     */
    inline def bucket(args: Endofunction[com.pulumi.azure.containerservice.inputs.FluxConfigurationBucketArgs.Builder]):
        com.pulumi.azure.containerservice.FluxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.FluxConfigurationBucketArgs.builder
      builder.bucket(args(argsBuilder).build)

    /**
     * @param gitRepository A `gitRepository` block as defined below.
     * @return builder
     */
    inline def gitRepository(args: Endofunction[com.pulumi.azure.containerservice.inputs.FluxConfigurationGitRepositoryArgs.Builder]):
        com.pulumi.azure.containerservice.FluxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.FluxConfigurationGitRepositoryArgs.builder
      builder.gitRepository(args(argsBuilder).build)

    /**
     * @param kustomizations A `kustomizations` block as defined below.
     * @return builder
     */
    inline def kustomizations(args: Endofunction[com.pulumi.azure.containerservice.inputs.FluxConfigurationKustomizationArgs.Builder]*):
        com.pulumi.azure.containerservice.FluxConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.FluxConfigurationKustomizationArgs.builder
      builder.kustomizations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.GroupArgs.Builder)
    /**
     * @param containers The definition of a container that is part of the group as documented in the `container` block below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def containers(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupContainerArgs.Builder]*):
        com.pulumi.azure.containerservice.GroupArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupContainerArgs.builder
      builder.containers(args.map(_(argsBuilder).build)*)

    /**
     * @param diagnostics A `diagnostics` block as documented below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def diagnostics(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupDiagnosticsArgs.Builder]):
        com.pulumi.azure.containerservice.GroupArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.GroupDiagnosticsArgs.builder
      builder.diagnostics(args(argsBuilder).build)

    /**
     * @param dnsConfig A `dnsConfig` block as documented below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def dnsConfig(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupDnsConfigArgs.Builder]):
        com.pulumi.azure.containerservice.GroupArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.GroupDnsConfigArgs.builder
      builder.dnsConfig(args(argsBuilder).build)

    /**
     * @param exposedPorts Zero or more `exposedPort` blocks as defined below. Changing this forces a new resource to be created.
     * 
     * &gt; **Note:** The `exposedPort` can only contain ports that are also exposed on one or more containers in the group.
     * @return builder
     */
    inline def exposedPorts(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupExposedPortArgs.Builder]*):
        com.pulumi.azure.containerservice.GroupArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupExposedPortArgs.builder
      builder.exposedPorts(args.map(_(argsBuilder).build)*)

    /**
     * @param identity An `identity` block as defined below.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.GroupArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.GroupIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param imageRegistryCredentials An `imageRegistryCredential` block as documented below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def imageRegistryCredentials(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupImageRegistryCredentialArgs.Builder]*):
        com.pulumi.azure.containerservice.GroupArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupImageRegistryCredentialArgs.builder
      builder.imageRegistryCredentials(args.map(_(argsBuilder).build)*)

    /**
     * @param initContainers The definition of an init container that is part of the group as documented in the `initContainer` block below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def initContainers(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupInitContainerArgs.Builder]*):
        com.pulumi.azure.containerservice.GroupArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupInitContainerArgs.builder
      builder.initContainers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder)
    /**
     * @param aciConnectorLinux A `aciConnectorLinux` block as defined below. For more details, please visit [Create and configure an AKS cluster to use virtual nodes](https://docs.microsoft.com/azure/aks/virtual-nodes-portal).
     * @return builder
     */
    inline def aciConnectorLinux(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterAciConnectorLinuxArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterAciConnectorLinuxArgs.builder
      builder.aciConnectorLinux(args(argsBuilder).build)

    /**
     * @param apiServerAccessProfile An `apiServerAccessProfile` block as defined below.
     * @return builder
     */
    inline def apiServerAccessProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterApiServerAccessProfileArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterApiServerAccessProfileArgs.builder
      builder.apiServerAccessProfile(args(argsBuilder).build)

    /**
     * @param autoScalerProfile A `autoScalerProfile` block as defined below.
     * @return builder
     */
    inline def autoScalerProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterAutoScalerProfileArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterAutoScalerProfileArgs.builder
      builder.autoScalerProfile(args(argsBuilder).build)

    /**
     * @param azureActiveDirectoryRoleBasedAccessControl A `azureActiveDirectoryRoleBasedAccessControl` block as defined below.
     * @return builder
     */
    inline def azureActiveDirectoryRoleBasedAccessControl(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterAzureActiveDirectoryRoleBasedAccessControlArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterAzureActiveDirectoryRoleBasedAccessControlArgs.builder
      builder.azureActiveDirectoryRoleBasedAccessControl(args(argsBuilder).build)

    /**
     * @param bootstrapProfile A `bootstrapProfile` block as defined below.
     * @return builder
     */
    inline def bootstrapProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterBootstrapProfileArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterBootstrapProfileArgs.builder
      builder.bootstrapProfile(args(argsBuilder).build)

    /**
     * @param confidentialComputing A `confidentialComputing` block as defined below. For more details please [the documentation](https://learn.microsoft.com/en-us/azure/confidential-computing/confidential-nodes-aks-overview)
     * @return builder
     */
    inline def confidentialComputing(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterConfidentialComputingArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterConfidentialComputingArgs.builder
      builder.confidentialComputing(args(argsBuilder).build)

    /**
     * @param defaultNodePool Specifies configuration for &#34;System&#34; mode node pool. A `defaultNodePool` block as defined below.
     * @return builder
     */
    inline def defaultNodePool(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolArgs.builder
      builder.defaultNodePool(args(argsBuilder).build)

    /**
     * @param httpProxyConfig A `httpProxyConfig` block as defined below.
     * @return builder
     */
    inline def httpProxyConfig(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterHttpProxyConfigArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterHttpProxyConfigArgs.builder
      builder.httpProxyConfig(args(argsBuilder).build)

    /**
     * @param identity An `identity` block as defined below. One of either `identity` or `servicePrincipal` must be specified.
     * 
     * &gt; **Note:** A migration scenario from `servicePrincipal` to `identity` is supported. When upgrading `servicePrincipal` to `identity`, your cluster&#39;s control plane and addon pods will switch to use managed identity, but the kubelets will keep using your configured `servicePrincipal` until you upgrade your Node Pool.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param ingressApplicationGateway A `ingressApplicationGateway` block as defined below.
     * 
     * &gt; **Note:** Since the Application Gateway is deployed inside a Virtual Network, users (and Service Principals) that are operating the Application Gateway must have the `Microsoft.Network/virtualNetworks/subnets/join/action` permission on the Virtual Network or Subnet. For more details, please visit [Virtual Network Permission](https://learn.microsoft.com/en-us/azure/application-gateway/configuration-infrastructure#virtual-network-permission).
     * @return builder
     */
    inline def ingressApplicationGateway(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterIngressApplicationGatewayArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterIngressApplicationGatewayArgs.builder
      builder.ingressApplicationGateway(args(argsBuilder).build)

    /**
     * @param keyManagementService A `keyManagementService` block as defined below. For more details, please visit [Key Management Service (KMS) etcd encryption to an AKS cluster](https://learn.microsoft.com/en-us/azure/aks/use-kms-etcd-encryption).
     * @return builder
     */
    inline def keyManagementService(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterKeyManagementServiceArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterKeyManagementServiceArgs.builder
      builder.keyManagementService(args(argsBuilder).build)

    /**
     * @param keyVaultSecretsProvider A `keyVaultSecretsProvider` block as defined below. For more details, please visit [Azure Keyvault Secrets Provider for AKS](https://docs.microsoft.com/azure/aks/csi-secrets-store-driver).
     * @return builder
     */
    inline def keyVaultSecretsProvider(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterKeyVaultSecretsProviderArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterKeyVaultSecretsProviderArgs.builder
      builder.keyVaultSecretsProvider(args(argsBuilder).build)

    /**
     * @param kubeletIdentity A `kubeletIdentity` block as defined below.
     * @return builder
     */
    inline def kubeletIdentity(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterKubeletIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterKubeletIdentityArgs.builder
      builder.kubeletIdentity(args(argsBuilder).build)

    /**
     * @param linuxProfile A `linuxProfile` block as defined below.
     * @return builder
     */
    inline def linuxProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterLinuxProfileArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterLinuxProfileArgs.builder
      builder.linuxProfile(args(argsBuilder).build)

    /**
     * @param maintenanceWindow A `maintenanceWindow` block as defined below.
     * @return builder
     */
    inline def maintenanceWindow(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowArgs.builder
      builder.maintenanceWindow(args(argsBuilder).build)

    /**
     * @param maintenanceWindowAutoUpgrade A `maintenanceWindowAutoUpgrade` block as defined below.
     * @return builder
     */
    inline def maintenanceWindowAutoUpgrade(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowAutoUpgradeArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowAutoUpgradeArgs.builder
      builder.maintenanceWindowAutoUpgrade(args(argsBuilder).build)

    /**
     * @param maintenanceWindowNodeOs A `maintenanceWindowNodeOs` block as defined below.
     * @return builder
     */
    inline def maintenanceWindowNodeOs(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowNodeOsArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowNodeOsArgs.builder
      builder.maintenanceWindowNodeOs(args(argsBuilder).build)

    /**
     * @param microsoftDefender A `microsoftDefender` block as defined below.
     * @return builder
     */
    inline def microsoftDefender(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterMicrosoftDefenderArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterMicrosoftDefenderArgs.builder
      builder.microsoftDefender(args(argsBuilder).build)

    /**
     * @param monitorMetrics Specifies a Prometheus add-on profile for the Kubernetes Cluster. A `monitorMetrics` block as defined below.
     * 
     * &gt; **Note:** If deploying Managed Prometheus, the `monitorMetrics` properties are required to configure the cluster for metrics collection. If no value is needed, set properties to `null`.
     * @return builder
     */
    inline def monitorMetrics(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterMonitorMetricsArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterMonitorMetricsArgs.builder
      builder.monitorMetrics(args(argsBuilder).build)

    /**
     * @param networkProfile A `networkProfile` block as defined below. Changing this forces a new resource to be created.
     * 
     * &gt; **Note:** If `networkProfile` is not defined, `kubenet` profile will be used by default.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNetworkProfileArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param nodeProvisioningProfile A `nodeProvisioningProfile` block as defined below.
     * @return builder
     */
    inline def nodeProvisioningProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNodeProvisioningProfileArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNodeProvisioningProfileArgs.builder
      builder.nodeProvisioningProfile(args(argsBuilder).build)

    /**
     * @param omsAgent A `omsAgent` block as defined below.
     * @return builder
     */
    inline def omsAgent(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterOmsAgentArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterOmsAgentArgs.builder
      builder.omsAgent(args(argsBuilder).build)

    /**
     * @param serviceMeshProfile A `serviceMeshProfile` block as defined below.
     * @return builder
     */
    inline def serviceMeshProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterServiceMeshProfileArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterServiceMeshProfileArgs.builder
      builder.serviceMeshProfile(args(argsBuilder).build)

    /**
     * @param servicePrincipal A `servicePrincipal` block as documented below. One of either `identity` or `servicePrincipal` must be specified.
     * 
     * &gt; **Note:** A migration scenario from `servicePrincipal` to `identity` is supported. When upgrading `servicePrincipal` to `identity`, your cluster&#39;s control plane and addon pods will switch to use managed identity, but the kubelets will keep using your configured `servicePrincipal` until you upgrade your Node Pool.
     * @return builder
     */
    inline def servicePrincipal(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterServicePrincipalArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterServicePrincipalArgs.builder
      builder.servicePrincipal(args(argsBuilder).build)

    /**
     * @param storageProfile A `storageProfile` block as defined below.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterStorageProfileArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterStorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

    /**
     * @param upgradeOverride A `upgradeOverride` block as defined below.
     * @return builder
     */
    inline def upgradeOverride(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterUpgradeOverrideArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterUpgradeOverrideArgs.builder
      builder.upgradeOverride(args(argsBuilder).build)

    /**
     * @param webAppRouting A `webAppRouting` block as defined below.
     * @return builder
     */
    inline def webAppRouting(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterWebAppRoutingArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterWebAppRoutingArgs.builder
      builder.webAppRouting(args(argsBuilder).build)

    /**
     * @param windowsProfile A `windowsProfile` block as defined below.
     * @return builder
     */
    inline def windowsProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterWindowsProfileArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterWindowsProfileArgs.builder
      builder.windowsProfile(args(argsBuilder).build)

    /**
     * @param workloadAutoscalerProfile A `workloadAutoscalerProfile` block defined below.
     * @return builder
     */
    inline def workloadAutoscalerProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterWorkloadAutoscalerProfileArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterWorkloadAutoscalerProfileArgs.builder
      builder.workloadAutoscalerProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.KubernetesClusterExtensionArgs.Builder)
    /**
     * @param plan A `plan` block as defined below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterExtensionPlanArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterExtensionPlanArgs.builder
      builder.plan(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.KubernetesClusterNodePoolArgs.Builder)
    /**
     * @param kubeletConfig A `kubeletConfig` block as defined below. Changing this requires specifying `temporaryNameForRotation`.
     * @return builder
     */
    inline def kubeletConfig(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolKubeletConfigArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterNodePoolArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolKubeletConfigArgs.builder
      builder.kubeletConfig(args(argsBuilder).build)

    /**
     * @param linuxOsConfig A `linuxOsConfig` block as defined below. Changing this requires specifying `temporaryNameForRotation`.
     * @return builder
     */
    inline def linuxOsConfig(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolLinuxOsConfigArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterNodePoolArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolLinuxOsConfigArgs.builder
      builder.linuxOsConfig(args(argsBuilder).build)

    /**
     * @param nodeNetworkProfile A `nodeNetworkProfile` block as documented below.
     * @return builder
     */
    inline def nodeNetworkProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolNodeNetworkProfileArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterNodePoolArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolNodeNetworkProfileArgs.builder
      builder.nodeNetworkProfile(args(argsBuilder).build)

    /**
     * @param upgradeSettings A `upgradeSettings` block as documented below.
     * @return builder
     */
    inline def upgradeSettings(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolUpgradeSettingsArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterNodePoolArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolUpgradeSettingsArgs.builder
      builder.upgradeSettings(args(argsBuilder).build)

    /**
     * @param windowsProfile A `windowsProfile` block as documented below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def windowsProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolWindowsProfileArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesClusterNodePoolArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolWindowsProfileArgs.builder
      builder.windowsProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.KubernetesFleetManagerArgs.Builder)
    /**
     * @return builder
     * @deprecated The service team has indicated this field is now deprecated and not to be used, as such we are marking it as such and no longer sending it to the API, please see url: https://learn.microsoft.com/en-us/azure/kubernetes-fleet/architectural-overview
     */
    @deprecated("The service team has indicated this field is now deprecated and not to be used, as such we are marking it as such and no longer sending it to the API, please see url: https://learn.microsoft.com/en-us/azure/kubernetes-fleet/architectural-overview") inline def hubProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesFleetManagerHubProfileArgs.Builder]):
        com.pulumi.azure.containerservice.KubernetesFleetManagerArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesFleetManagerHubProfileArgs.builder
      builder.hubProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.RegistryArgs.Builder)
    /**
     * @param encryption An `encryption` block as documented below.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryEncryptionArgs.Builder]):
        com.pulumi.azure.containerservice.RegistryArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryEncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param georeplications One or more `georeplications` blocks as documented below.
     * 
     * &gt; **Note:** The `georeplications` is only supported on new resources with the `Premium` SKU.
     * 
     * &gt; **Note:** The `georeplications` list cannot contain the location where the Container Registry exists.
     * 
     * &gt; **Note:** If more than one `georeplications` block is specified, they are expected to follow the alphabetic order on the `location` property.
     * @return builder
     */
    inline def georeplications(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryGeoreplicationArgs.Builder]*):
        com.pulumi.azure.containerservice.RegistryArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryGeoreplicationArgs.builder
      builder.georeplications(args.map(_(argsBuilder).build)*)

    /**
     * @param identity An `identity` block as defined below.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.RegistryArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkRuleSet A `networkRuleSet` block as documented below.
     * @return builder
     */
    inline def networkRuleSet(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryNetworkRuleSetArgs.Builder]):
        com.pulumi.azure.containerservice.RegistryArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryNetworkRuleSetArgs.builder
      builder.networkRuleSet(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.RegistryCredentialSetArgs.Builder)
    /**
     * @param authenticationCredentials A `authenticationCredentials` block as defined below.
     * @return builder
     */
    inline def authenticationCredentials(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryCredentialSetAuthenticationCredentialsArgs.Builder]):
        com.pulumi.azure.containerservice.RegistryCredentialSetArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryCredentialSetAuthenticationCredentialsArgs.builder
      builder.authenticationCredentials(args(argsBuilder).build)

    /**
     * @param identity An `identity` block as defined below.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryCredentialSetIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.RegistryCredentialSetArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryCredentialSetIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.RegistryTaskArgs.Builder)
    /**
     * @param agentSetting A `agentSetting` block as defined below.
     * 
     * &gt; **Note:** Only one of `agentPoolName` and `agentSetting` can be specified.
     * @return builder
     */
    inline def agentSetting(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskAgentSettingArgs.Builder]):
        com.pulumi.azure.containerservice.RegistryTaskArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskAgentSettingArgs.builder
      builder.agentSetting(args(argsBuilder).build)

    /**
     * @param baseImageTrigger A `baseImageTrigger` block as defined below.
     * @return builder
     */
    inline def baseImageTrigger(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskBaseImageTriggerArgs.Builder]):
        com.pulumi.azure.containerservice.RegistryTaskArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskBaseImageTriggerArgs.builder
      builder.baseImageTrigger(args(argsBuilder).build)

    /**
     * @param dockerStep A `dockerStep` block as defined below.
     * @return builder
     */
    inline def dockerStep(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskDockerStepArgs.Builder]):
        com.pulumi.azure.containerservice.RegistryTaskArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskDockerStepArgs.builder
      builder.dockerStep(args(argsBuilder).build)

    /**
     * @param encodedStep A `encodedStep` block as defined below.
     * @return builder
     */
    inline def encodedStep(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskEncodedStepArgs.Builder]):
        com.pulumi.azure.containerservice.RegistryTaskArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskEncodedStepArgs.builder
      builder.encodedStep(args(argsBuilder).build)

    /**
     * @param fileStep A `fileStep` block as defined below.
     * 
     * &gt; **Note:** For non-system task (when `isSystemTask` is set to `false`), one and only one of the `dockerStep`, `encodedStep` and `fileStep` should be specified.
     * @return builder
     */
    inline def fileStep(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskFileStepArgs.Builder]):
        com.pulumi.azure.containerservice.RegistryTaskArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskFileStepArgs.builder
      builder.fileStep(args(argsBuilder).build)

    /**
     * @param identity An `identity` block as defined below.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.RegistryTaskArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param platform A `platform` block as defined below.
     * 
     * &gt; **Note:** The `platform` is required for non-system task (when `isSystemTask` is set to `false`).
     * @return builder
     */
    inline def platform(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskPlatformArgs.Builder]):
        com.pulumi.azure.containerservice.RegistryTaskArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskPlatformArgs.builder
      builder.platform(args(argsBuilder).build)

    inline def registryCredential(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskRegistryCredentialArgs.Builder]):
        com.pulumi.azure.containerservice.RegistryTaskArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskRegistryCredentialArgs.builder
      builder.registryCredential(args(argsBuilder).build)

    /**
     * @param sourceTriggers One or more `sourceTrigger` blocks as defined below.
     * @return builder
     */
    inline def sourceTriggers(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskSourceTriggerArgs.Builder]*):
        com.pulumi.azure.containerservice.RegistryTaskArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskSourceTriggerArgs.builder
      builder.sourceTriggers(args.map(_(argsBuilder).build)*)

    /**
     * @param timerTriggers One or more `timerTrigger` blocks as defined below.
     * @return builder
     */
    inline def timerTriggers(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskTimerTriggerArgs.Builder]*):
        com.pulumi.azure.containerservice.RegistryTaskArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskTimerTriggerArgs.builder
      builder.timerTriggers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.TokenPasswordArgs.Builder)
    /**
     * @param password1 One `password` block as defined below.
     * @return builder
     */
    inline def password1(args: Endofunction[com.pulumi.azure.containerservice.inputs.TokenPasswordPassword1Args.Builder]):
        com.pulumi.azure.containerservice.TokenPasswordArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.TokenPasswordPassword1Args.builder
      builder.password1(args(argsBuilder).build)

    /**
     * @param password2 One `password` block as defined below.
     * @return builder
     */
    inline def password2(args: Endofunction[com.pulumi.azure.containerservice.inputs.TokenPasswordPassword2Args.Builder]):
        com.pulumi.azure.containerservice.TokenPasswordArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.TokenPasswordPassword2Args.builder
      builder.password2(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.AutomaticClusterServiceMeshArgs.Builder)
    /**
     * @param certificateAuthority A `certificateAuthority` block as defined below. This configuration allows you to bring your own root certificate and keys for Istio CA in the Istio-based service mesh add-on for Azure Kubernetes Service.
     * @return builder
     */
    inline def certificateAuthority(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterServiceMeshCertificateAuthorityArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.AutomaticClusterServiceMeshArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterServiceMeshCertificateAuthorityArgs.builder
      builder.certificateAuthority(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.AutomaticClusterState.Builder)
    /**
     * @param apiServerAccess An `apiServerAccess` block as defined below.
     * @return builder
     */
    inline def apiServerAccess(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterApiServerAccessArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.AutomaticClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterApiServerAccessArgs.builder
      builder.apiServerAccess(args(argsBuilder).build)

    /**
     * @param hostedSystem A `hostedSystem` block as defined below.
     * @return builder
     */
    inline def hostedSystem(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterHostedSystemArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.AutomaticClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterHostedSystemArgs.builder
      builder.hostedSystem(args(argsBuilder).build)

    /**
     * @param identity An `identity` block as defined below.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.AutomaticClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param kubeConfigs A `kubeConfig` block as defined below.
     * @return builder
     */
    inline def kubeConfigs(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterKubeConfigArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.AutomaticClusterState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterKubeConfigArgs.builder
      builder.kubeConfigs(args.map(_(argsBuilder).build)*)

    /**
     * @param privateCluster A `privateCluster` block as defined below.
     * @return builder
     */
    inline def privateCluster(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterPrivateClusterArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.AutomaticClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterPrivateClusterArgs.builder
      builder.privateCluster(args(argsBuilder).build)

    /**
     * @param serviceMesh A `serviceMesh` block as defined below.
     * @return builder
     */
    inline def serviceMesh(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterServiceMeshArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.AutomaticClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterServiceMeshArgs.builder
      builder.serviceMesh(args(argsBuilder).build)

    /**
     * @param webAppRoutingIngress A `webAppRoutingIngress` block as defined below.
     * @return builder
     */
    inline def webAppRoutingIngress(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterWebAppRoutingIngressArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.AutomaticClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterWebAppRoutingIngressArgs.builder
      builder.webAppRoutingIngress(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.AutomaticClusterWebAppRoutingIngressArgs.Builder)
    inline def webAppRoutingIdentities(args: Endofunction[com.pulumi.azure.containerservice.inputs.AutomaticClusterWebAppRoutingIngressWebAppRoutingIdentityArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.AutomaticClusterWebAppRoutingIngressArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.AutomaticClusterWebAppRoutingIngressWebAppRoutingIdentityArgs.builder
      builder.webAppRoutingIdentities(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.ConnectedRegistryState.Builder)
    /**
     * @param notifications One or more `notification` blocks as defined below.
     * @return builder
     */
    inline def notifications(args: Endofunction[com.pulumi.azure.containerservice.inputs.ConnectedRegistryNotificationArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.ConnectedRegistryState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.ConnectedRegistryNotificationArgs.builder
      builder.notifications(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.FleetUpdateRunManagedClusterUpdateArgs.Builder)
    /**
     * @param nodeImageSelection A `nodeImageSelection` block as defined below.
     * @return builder
     */
    inline def nodeImageSelection(args: Endofunction[com.pulumi.azure.containerservice.inputs.FleetUpdateRunManagedClusterUpdateNodeImageSelectionArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.FleetUpdateRunManagedClusterUpdateArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.FleetUpdateRunManagedClusterUpdateNodeImageSelectionArgs.builder
      builder.nodeImageSelection(args(argsBuilder).build)

    /**
     * @param upgrade A `upgrade` block as defined below.
     * @return builder
     */
    inline def upgrade(args: Endofunction[com.pulumi.azure.containerservice.inputs.FleetUpdateRunManagedClusterUpdateUpgradeArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.FleetUpdateRunManagedClusterUpdateArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.FleetUpdateRunManagedClusterUpdateUpgradeArgs.builder
      builder.upgrade(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.FleetUpdateRunStageArgs.Builder)
    /**
     * @param groups One or more `group` blocks as defined below.
     * @return builder
     */
    inline def groups(args: Endofunction[com.pulumi.azure.containerservice.inputs.FleetUpdateRunStageGroupArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.FleetUpdateRunStageArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.FleetUpdateRunStageGroupArgs.builder
      builder.groups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.FleetUpdateRunState.Builder)
    /**
     * @param managedClusterUpdate A `managedClusterUpdate` block as defined below.
     * @return builder
     */
    inline def managedClusterUpdate(args: Endofunction[com.pulumi.azure.containerservice.inputs.FleetUpdateRunManagedClusterUpdateArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.FleetUpdateRunState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.FleetUpdateRunManagedClusterUpdateArgs.builder
      builder.managedClusterUpdate(args(argsBuilder).build)

    /**
     * @param stages One or more `stage` blocks as defined below. Only one of `stage` or `fleetUpdateStrategyId` can be specified.
     * @return builder
     */
    inline def stages(args: Endofunction[com.pulumi.azure.containerservice.inputs.FleetUpdateRunStageArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.FleetUpdateRunState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.FleetUpdateRunStageArgs.builder
      builder.stages(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.FleetUpdateStrategyStageArgs.Builder)
    /**
     * @param groups One or more `group` blocks as defined below.
     * @return builder
     */
    inline def groups(args: Endofunction[com.pulumi.azure.containerservice.inputs.FleetUpdateStrategyStageGroupArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.FleetUpdateStrategyStageArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.FleetUpdateStrategyStageGroupArgs.builder
      builder.groups(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.FleetUpdateStrategyState.Builder)
    /**
     * @param stages One or more `stage` blocks as defined below.
     * @return builder
     */
    inline def stages(args: Endofunction[com.pulumi.azure.containerservice.inputs.FleetUpdateStrategyStageArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.FleetUpdateStrategyState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.FleetUpdateStrategyStageArgs.builder
      builder.stages(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.FluxConfigurationBlobStorageArgs.Builder)
    /**
     * @param managedIdentity A `managedIdentity` block as defined below.
     * @return builder
     */
    inline def managedIdentity(args: Endofunction[com.pulumi.azure.containerservice.inputs.FluxConfigurationBlobStorageManagedIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.FluxConfigurationBlobStorageArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.FluxConfigurationBlobStorageManagedIdentityArgs.builder
      builder.managedIdentity(args(argsBuilder).build)

    /**
     * @param servicePrincipal A `servicePrincipal` block as defined below.
     * @return builder
     */
    inline def servicePrincipal(args: Endofunction[com.pulumi.azure.containerservice.inputs.FluxConfigurationBlobStorageServicePrincipalArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.FluxConfigurationBlobStorageArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.FluxConfigurationBlobStorageServicePrincipalArgs.builder
      builder.servicePrincipal(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.FluxConfigurationKustomizationArgs.Builder)
    /**
     * @param postBuild A `postBuild` block as defined below.
     * @return builder
     */
    inline def postBuild(args: Endofunction[com.pulumi.azure.containerservice.inputs.FluxConfigurationKustomizationPostBuildArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.FluxConfigurationKustomizationArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.FluxConfigurationKustomizationPostBuildArgs.builder
      builder.postBuild(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.FluxConfigurationKustomizationPostBuildArgs.Builder)
    /**
     * @param substituteFroms A `substituteFrom` block as defined below.
     * @return builder
     */
    inline def substituteFroms(args: Endofunction[com.pulumi.azure.containerservice.inputs.FluxConfigurationKustomizationPostBuildSubstituteFromArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.FluxConfigurationKustomizationPostBuildArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.FluxConfigurationKustomizationPostBuildSubstituteFromArgs.builder
      builder.substituteFroms(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.FluxConfigurationState.Builder)
    /**
     * @param blobStorage An `blobStorage` block as defined below.
     * @return builder
     */
    inline def blobStorage(args: Endofunction[com.pulumi.azure.containerservice.inputs.FluxConfigurationBlobStorageArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.FluxConfigurationState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.FluxConfigurationBlobStorageArgs.builder
      builder.blobStorage(args(argsBuilder).build)

    /**
     * @param bucket A `bucket` block as defined below.
     * @return builder
     */
    inline def bucket(args: Endofunction[com.pulumi.azure.containerservice.inputs.FluxConfigurationBucketArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.FluxConfigurationState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.FluxConfigurationBucketArgs.builder
      builder.bucket(args(argsBuilder).build)

    /**
     * @param gitRepository A `gitRepository` block as defined below.
     * @return builder
     */
    inline def gitRepository(args: Endofunction[com.pulumi.azure.containerservice.inputs.FluxConfigurationGitRepositoryArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.FluxConfigurationState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.FluxConfigurationGitRepositoryArgs.builder
      builder.gitRepository(args(argsBuilder).build)

    /**
     * @param kustomizations A `kustomizations` block as defined below.
     * @return builder
     */
    inline def kustomizations(args: Endofunction[com.pulumi.azure.containerservice.inputs.FluxConfigurationKustomizationArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.FluxConfigurationState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.FluxConfigurationKustomizationArgs.builder
      builder.kustomizations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.GroupContainerArgs.Builder)
    /**
     * @param livenessProbe The definition of a readiness probe for this container as documented in the `livenessProbe` block below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def livenessProbe(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupContainerLivenessProbeArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.GroupContainerArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.GroupContainerLivenessProbeArgs.builder
      builder.livenessProbe(args(argsBuilder).build)

    /**
     * @param ports A set of public ports for the container. Changing this forces a new resource to be created. Set as documented in the `ports` block below.
     * @return builder
     */
    inline def ports(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupContainerPortArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.GroupContainerArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupContainerPortArgs.builder
      builder.ports(args.map(_(argsBuilder).build)*)

    /**
     * @param readinessProbe The definition of a readiness probe for this container as documented in the `readinessProbe` block below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def readinessProbe(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupContainerReadinessProbeArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.GroupContainerArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.GroupContainerReadinessProbeArgs.builder
      builder.readinessProbe(args(argsBuilder).build)

    /**
     * @param securities The definition of the security context for this container as documented in the `security` block below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def securities(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupContainerSecurityArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.GroupContainerArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupContainerSecurityArgs.builder
      builder.securities(args.map(_(argsBuilder).build)*)

    /**
     * @param volumes The definition of a volume mount for this container as documented in the `volume` block below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def volumes(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupContainerVolumeArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.GroupContainerArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupContainerVolumeArgs.builder
      builder.volumes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.GroupContainerLivenessProbeArgs.Builder)
    /**
     * @param httpGets The definition of the httpGet for this container as documented in the `httpGet` block below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def httpGets(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupContainerLivenessProbeHttpGetArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.GroupContainerLivenessProbeArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupContainerLivenessProbeHttpGetArgs.builder
      builder.httpGets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.GroupContainerReadinessProbeArgs.Builder)
    /**
     * @param httpGets The definition of the httpGet for this container as documented in the `httpGet` block below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def httpGets(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupContainerReadinessProbeHttpGetArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.GroupContainerReadinessProbeArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupContainerReadinessProbeHttpGetArgs.builder
      builder.httpGets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.GroupContainerVolumeArgs.Builder)
    /**
     * @param gitRepo A `gitRepo` block as defined below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def gitRepo(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupContainerVolumeGitRepoArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.GroupContainerVolumeArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.GroupContainerVolumeGitRepoArgs.builder
      builder.gitRepo(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.GroupDiagnosticsArgs.Builder)
    /**
     * @param logAnalytics A `logAnalytics` block as defined below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def logAnalytics(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupDiagnosticsLogAnalyticsArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.GroupDiagnosticsArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.GroupDiagnosticsLogAnalyticsArgs.builder
      builder.logAnalytics(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.GroupInitContainerArgs.Builder)
    /**
     * @param securities The definition of the security context for this container as documented in the `security` block below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def securities(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupInitContainerSecurityArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.GroupInitContainerArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupInitContainerSecurityArgs.builder
      builder.securities(args.map(_(argsBuilder).build)*)

    /**
     * @param volumes The definition of a volume mount for this container as documented in the `volume` block below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def volumes(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupInitContainerVolumeArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.GroupInitContainerArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupInitContainerVolumeArgs.builder
      builder.volumes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.GroupInitContainerVolumeArgs.Builder)
    /**
     * @param gitRepo A `gitRepo` block as defined below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def gitRepo(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupInitContainerVolumeGitRepoArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.GroupInitContainerVolumeArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.GroupInitContainerVolumeGitRepoArgs.builder
      builder.gitRepo(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.GroupState.Builder)
    /**
     * @param containers The definition of a container that is part of the group as documented in the `container` block below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def containers(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupContainerArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.GroupState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupContainerArgs.builder
      builder.containers(args.map(_(argsBuilder).build)*)

    /**
     * @param diagnostics A `diagnostics` block as documented below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def diagnostics(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupDiagnosticsArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.GroupState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.GroupDiagnosticsArgs.builder
      builder.diagnostics(args(argsBuilder).build)

    /**
     * @param dnsConfig A `dnsConfig` block as documented below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def dnsConfig(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupDnsConfigArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.GroupState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.GroupDnsConfigArgs.builder
      builder.dnsConfig(args(argsBuilder).build)

    /**
     * @param exposedPorts Zero or more `exposedPort` blocks as defined below. Changing this forces a new resource to be created.
     * 
     * &gt; **Note:** The `exposedPort` can only contain ports that are also exposed on one or more containers in the group.
     * @return builder
     */
    inline def exposedPorts(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupExposedPortArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.GroupState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupExposedPortArgs.builder
      builder.exposedPorts(args.map(_(argsBuilder).build)*)

    /**
     * @param identity An `identity` block as defined below.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.GroupState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.GroupIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param imageRegistryCredentials An `imageRegistryCredential` block as documented below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def imageRegistryCredentials(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupImageRegistryCredentialArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.GroupState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupImageRegistryCredentialArgs.builder
      builder.imageRegistryCredentials(args.map(_(argsBuilder).build)*)

    /**
     * @param initContainers The definition of an init container that is part of the group as documented in the `initContainer` block below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def initContainers(args: Endofunction[com.pulumi.azure.containerservice.inputs.GroupInitContainerArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.GroupState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.GroupInitContainerArgs.builder
      builder.initContainers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterAciConnectorLinuxArgs.Builder)
    /**
     * @param connectorIdentities A `connectorIdentity` block is exported. The exported attributes are defined below.
     * @return builder
     */
    inline def connectorIdentities(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterAciConnectorLinuxConnectorIdentityArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterAciConnectorLinuxArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterAciConnectorLinuxConnectorIdentityArgs.builder
      builder.connectorIdentities(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolArgs.Builder)
    /**
     * @param kubeletConfig A `kubeletConfig` block as defined below. `temporaryNameForRotation` must be specified when changing this block.
     * @return builder
     */
    inline def kubeletConfig(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolKubeletConfigArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolKubeletConfigArgs.builder
      builder.kubeletConfig(args(argsBuilder).build)

    /**
     * @param linuxOsConfig A `linuxOsConfig` block as defined below. `temporaryNameForRotation` must be specified when changing this block.
     * @return builder
     */
    inline def linuxOsConfig(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolLinuxOsConfigArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolLinuxOsConfigArgs.builder
      builder.linuxOsConfig(args(argsBuilder).build)

    /**
     * @param nodeNetworkProfile A `nodeNetworkProfile` block as documented below.
     * @return builder
     */
    inline def nodeNetworkProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolNodeNetworkProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolNodeNetworkProfileArgs.builder
      builder.nodeNetworkProfile(args(argsBuilder).build)

    /**
     * @param upgradeSettings A `upgradeSettings` block as documented below.
     * @return builder
     */
    inline def upgradeSettings(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolUpgradeSettingsArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolUpgradeSettingsArgs.builder
      builder.upgradeSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolLinuxOsConfigArgs.Builder)
    /**
     * @param sysctlConfig A `sysctlConfig` block as defined below.
     * @return builder
     */
    inline def sysctlConfig(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolLinuxOsConfigSysctlConfigArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolLinuxOsConfigArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolLinuxOsConfigSysctlConfigArgs.builder
      builder.sysctlConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolNodeNetworkProfileArgs.Builder)
    /**
     * @param allowedHostPorts One or more `allowedHostPorts` blocks as defined below.
     * @return builder
     */
    inline def allowedHostPorts(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolNodeNetworkProfileAllowedHostPortArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolNodeNetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolNodeNetworkProfileAllowedHostPortArgs.builder
      builder.allowedHostPorts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterExtensionState.Builder)
    /**
     * @param aksAssignedIdentities An `aksAssignedIdentity` block as defined below.
     * @return builder
     */
    inline def aksAssignedIdentities(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterExtensionAksAssignedIdentityArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterExtensionState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterExtensionAksAssignedIdentityArgs.builder
      builder.aksAssignedIdentities(args.map(_(argsBuilder).build)*)

    /**
     * @param plan A `plan` block as defined below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterExtensionPlanArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterExtensionState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterExtensionPlanArgs.builder
      builder.plan(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterIngressApplicationGatewayArgs.Builder)
    /**
     * @param ingressApplicationGatewayIdentities An `ingressApplicationGatewayIdentity` block is exported. The exported attributes are defined below.
     * @return builder
     */
    inline def ingressApplicationGatewayIdentities(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterIngressApplicationGatewayIngressApplicationGatewayIdentityArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterIngressApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterIngressApplicationGatewayIngressApplicationGatewayIdentityArgs.builder
      builder.ingressApplicationGatewayIdentities(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterKeyVaultSecretsProviderArgs.Builder)
    /**
     * @param secretIdentities An `secretIdentity` block is exported. The exported attributes are defined below.
     * @return builder
     */
    inline def secretIdentities(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterKeyVaultSecretsProviderSecretIdentityArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterKeyVaultSecretsProviderArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterKeyVaultSecretsProviderSecretIdentityArgs.builder
      builder.secretIdentities(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterLinuxProfileArgs.Builder)
    /**
     * @param sshKey An `sshKey` block as defined below.
     * @return builder
     */
    inline def sshKey(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterLinuxProfileSshKeyArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterLinuxProfileArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterLinuxProfileSshKeyArgs.builder
      builder.sshKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowArgs.Builder)
    /**
     * @param alloweds One or more `allowed` blocks as defined below.
     * @return builder
     */
    inline def alloweds(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowAllowedArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowAllowedArgs.builder
      builder.alloweds(args.map(_(argsBuilder).build)*)

    /**
     * @param notAlloweds One or more `notAllowed` block as defined below.
     * @return builder
     */
    inline def notAlloweds(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowNotAllowedArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowNotAllowedArgs.builder
      builder.notAlloweds(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowAutoUpgradeArgs.Builder)
    /**
     * @param notAlloweds One or more `notAllowed` block as defined below.
     * @return builder
     */
    inline def notAlloweds(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowAutoUpgradeNotAllowedArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowAutoUpgradeArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowAutoUpgradeNotAllowedArgs.builder
      builder.notAlloweds(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowNodeOsArgs.Builder)
    /**
     * @param notAlloweds One or more `notAllowed` block as defined below.
     * @return builder
     */
    inline def notAlloweds(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowNodeOsNotAllowedArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowNodeOsArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowNodeOsNotAllowedArgs.builder
      builder.notAlloweds(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterNetworkProfileArgs.Builder)
    /**
     * @param advancedNetworking An `advancedNetworking` block as defined below.
     * @return builder
     */
    inline def advancedNetworking(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNetworkProfileAdvancedNetworkingArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterNetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNetworkProfileAdvancedNetworkingArgs.builder
      builder.advancedNetworking(args(argsBuilder).build)

    /**
     * @param loadBalancerProfile A `loadBalancerProfile` block as defined below. This can only be specified when `loadBalancerSku` is set to `standard`. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def loadBalancerProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNetworkProfileLoadBalancerProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterNetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNetworkProfileLoadBalancerProfileArgs.builder
      builder.loadBalancerProfile(args(argsBuilder).build)

    /**
     * @param natGatewayProfile A `natGatewayProfile` block as defined below. This can only be specified when `loadBalancerSku` is set to `standard` and `outboundType` is set to `managedNATGateway` or `userAssignedNATGateway`. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def natGatewayProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNetworkProfileNatGatewayProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterNetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNetworkProfileNatGatewayProfileArgs.builder
      builder.natGatewayProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolLinuxOsConfigArgs.Builder)
    /**
     * @param sysctlConfig A `sysctlConfig` block as defined below.
     * @return builder
     */
    inline def sysctlConfig(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolLinuxOsConfigSysctlConfigArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolLinuxOsConfigArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolLinuxOsConfigSysctlConfigArgs.builder
      builder.sysctlConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolNodeNetworkProfileArgs.Builder)
    /**
     * @param allowedHostPorts One or more `allowedHostPorts` blocks as defined below.
     * @return builder
     */
    inline def allowedHostPorts(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolNodeNetworkProfileAllowedHostPortArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolNodeNetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolNodeNetworkProfileAllowedHostPortArgs.builder
      builder.allowedHostPorts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolState.Builder)
    /**
     * @param kubeletConfig A `kubeletConfig` block as defined below. Changing this requires specifying `temporaryNameForRotation`.
     * @return builder
     */
    inline def kubeletConfig(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolKubeletConfigArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolKubeletConfigArgs.builder
      builder.kubeletConfig(args(argsBuilder).build)

    /**
     * @param linuxOsConfig A `linuxOsConfig` block as defined below. Changing this requires specifying `temporaryNameForRotation`.
     * @return builder
     */
    inline def linuxOsConfig(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolLinuxOsConfigArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolLinuxOsConfigArgs.builder
      builder.linuxOsConfig(args(argsBuilder).build)

    /**
     * @param nodeNetworkProfile A `nodeNetworkProfile` block as documented below.
     * @return builder
     */
    inline def nodeNetworkProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolNodeNetworkProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolNodeNetworkProfileArgs.builder
      builder.nodeNetworkProfile(args(argsBuilder).build)

    /**
     * @param upgradeSettings A `upgradeSettings` block as documented below.
     * @return builder
     */
    inline def upgradeSettings(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolUpgradeSettingsArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolUpgradeSettingsArgs.builder
      builder.upgradeSettings(args(argsBuilder).build)

    /**
     * @param windowsProfile A `windowsProfile` block as documented below. Changing this forces a new resource to be created.
     * @return builder
     */
    inline def windowsProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolWindowsProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNodePoolWindowsProfileArgs.builder
      builder.windowsProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterOmsAgentArgs.Builder)
    /**
     * @param omsAgentIdentities An `omsAgentIdentity` block is exported. The exported attributes are defined below.
     * @return builder
     */
    inline def omsAgentIdentities(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterOmsAgentOmsAgentIdentityArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterOmsAgentArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterOmsAgentOmsAgentIdentityArgs.builder
      builder.omsAgentIdentities(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterServiceMeshProfileArgs.Builder)
    /**
     * @param certificateAuthority A `certificateAuthority` block as defined below. When this property is specified, `keyVaultSecretsProvider` is also required to be set. This configuration allows you to bring your own root certificate and keys for Istio CA in the Istio-based service mesh add-on for Azure Kubernetes Service.
     * @return builder
     */
    inline def certificateAuthority(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterServiceMeshProfileCertificateAuthorityArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterServiceMeshProfileArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterServiceMeshProfileCertificateAuthorityArgs.builder
      builder.certificateAuthority(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder)
    /**
     * @param aciConnectorLinux A `aciConnectorLinux` block as defined below. For more details, please visit [Create and configure an AKS cluster to use virtual nodes](https://docs.microsoft.com/azure/aks/virtual-nodes-portal).
     * @return builder
     */
    inline def aciConnectorLinux(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterAciConnectorLinuxArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterAciConnectorLinuxArgs.builder
      builder.aciConnectorLinux(args(argsBuilder).build)

    /**
     * @param apiServerAccessProfile An `apiServerAccessProfile` block as defined below.
     * @return builder
     */
    inline def apiServerAccessProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterApiServerAccessProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterApiServerAccessProfileArgs.builder
      builder.apiServerAccessProfile(args(argsBuilder).build)

    /**
     * @param autoScalerProfile A `autoScalerProfile` block as defined below.
     * @return builder
     */
    inline def autoScalerProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterAutoScalerProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterAutoScalerProfileArgs.builder
      builder.autoScalerProfile(args(argsBuilder).build)

    /**
     * @param azureActiveDirectoryRoleBasedAccessControl A `azureActiveDirectoryRoleBasedAccessControl` block as defined below.
     * @return builder
     */
    inline def azureActiveDirectoryRoleBasedAccessControl(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterAzureActiveDirectoryRoleBasedAccessControlArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterAzureActiveDirectoryRoleBasedAccessControlArgs.builder
      builder.azureActiveDirectoryRoleBasedAccessControl(args(argsBuilder).build)

    /**
     * @param bootstrapProfile A `bootstrapProfile` block as defined below.
     * @return builder
     */
    inline def bootstrapProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterBootstrapProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterBootstrapProfileArgs.builder
      builder.bootstrapProfile(args(argsBuilder).build)

    /**
     * @param confidentialComputing A `confidentialComputing` block as defined below. For more details please [the documentation](https://learn.microsoft.com/en-us/azure/confidential-computing/confidential-nodes-aks-overview)
     * @return builder
     */
    inline def confidentialComputing(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterConfidentialComputingArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterConfidentialComputingArgs.builder
      builder.confidentialComputing(args(argsBuilder).build)

    /**
     * @param defaultNodePool Specifies configuration for &#34;System&#34; mode node pool. A `defaultNodePool` block as defined below.
     * @return builder
     */
    inline def defaultNodePool(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterDefaultNodePoolArgs.builder
      builder.defaultNodePool(args(argsBuilder).build)

    /**
     * @param httpProxyConfig A `httpProxyConfig` block as defined below.
     * @return builder
     */
    inline def httpProxyConfig(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterHttpProxyConfigArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterHttpProxyConfigArgs.builder
      builder.httpProxyConfig(args(argsBuilder).build)

    /**
     * @param identity An `identity` block as defined below. One of either `identity` or `servicePrincipal` must be specified.
     * 
     * &gt; **Note:** A migration scenario from `servicePrincipal` to `identity` is supported. When upgrading `servicePrincipal` to `identity`, your cluster&#39;s control plane and addon pods will switch to use managed identity, but the kubelets will keep using your configured `servicePrincipal` until you upgrade your Node Pool.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param ingressApplicationGateway A `ingressApplicationGateway` block as defined below.
     * 
     * &gt; **Note:** Since the Application Gateway is deployed inside a Virtual Network, users (and Service Principals) that are operating the Application Gateway must have the `Microsoft.Network/virtualNetworks/subnets/join/action` permission on the Virtual Network or Subnet. For more details, please visit [Virtual Network Permission](https://learn.microsoft.com/en-us/azure/application-gateway/configuration-infrastructure#virtual-network-permission).
     * @return builder
     */
    inline def ingressApplicationGateway(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterIngressApplicationGatewayArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterIngressApplicationGatewayArgs.builder
      builder.ingressApplicationGateway(args(argsBuilder).build)

    /**
     * @param keyManagementService A `keyManagementService` block as defined below. For more details, please visit [Key Management Service (KMS) etcd encryption to an AKS cluster](https://learn.microsoft.com/en-us/azure/aks/use-kms-etcd-encryption).
     * @return builder
     */
    inline def keyManagementService(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterKeyManagementServiceArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterKeyManagementServiceArgs.builder
      builder.keyManagementService(args(argsBuilder).build)

    /**
     * @param keyVaultSecretsProvider A `keyVaultSecretsProvider` block as defined below. For more details, please visit [Azure Keyvault Secrets Provider for AKS](https://docs.microsoft.com/azure/aks/csi-secrets-store-driver).
     * @return builder
     */
    inline def keyVaultSecretsProvider(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterKeyVaultSecretsProviderArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterKeyVaultSecretsProviderArgs.builder
      builder.keyVaultSecretsProvider(args(argsBuilder).build)

    /**
     * @param kubeAdminConfigs A `kubeAdminConfig` block as defined below. This is only available when Role Based Access Control with Azure Active Directory is enabled and local accounts enabled.
     * @return builder
     */
    inline def kubeAdminConfigs(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterKubeAdminConfigArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterKubeAdminConfigArgs.builder
      builder.kubeAdminConfigs(args.map(_(argsBuilder).build)*)

    /**
     * @param kubeConfigs A `kubeConfig` block as defined below.
     * @return builder
     */
    inline def kubeConfigs(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterKubeConfigArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterKubeConfigArgs.builder
      builder.kubeConfigs(args.map(_(argsBuilder).build)*)

    /**
     * @param kubeletIdentity A `kubeletIdentity` block as defined below.
     * @return builder
     */
    inline def kubeletIdentity(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterKubeletIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterKubeletIdentityArgs.builder
      builder.kubeletIdentity(args(argsBuilder).build)

    /**
     * @param linuxProfile A `linuxProfile` block as defined below.
     * @return builder
     */
    inline def linuxProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterLinuxProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterLinuxProfileArgs.builder
      builder.linuxProfile(args(argsBuilder).build)

    /**
     * @param maintenanceWindow A `maintenanceWindow` block as defined below.
     * @return builder
     */
    inline def maintenanceWindow(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowArgs.builder
      builder.maintenanceWindow(args(argsBuilder).build)

    /**
     * @param maintenanceWindowAutoUpgrade A `maintenanceWindowAutoUpgrade` block as defined below.
     * @return builder
     */
    inline def maintenanceWindowAutoUpgrade(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowAutoUpgradeArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowAutoUpgradeArgs.builder
      builder.maintenanceWindowAutoUpgrade(args(argsBuilder).build)

    /**
     * @param maintenanceWindowNodeOs A `maintenanceWindowNodeOs` block as defined below.
     * @return builder
     */
    inline def maintenanceWindowNodeOs(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowNodeOsArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterMaintenanceWindowNodeOsArgs.builder
      builder.maintenanceWindowNodeOs(args(argsBuilder).build)

    /**
     * @param microsoftDefender A `microsoftDefender` block as defined below.
     * @return builder
     */
    inline def microsoftDefender(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterMicrosoftDefenderArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterMicrosoftDefenderArgs.builder
      builder.microsoftDefender(args(argsBuilder).build)

    /**
     * @param monitorMetrics Specifies a Prometheus add-on profile for the Kubernetes Cluster. A `monitorMetrics` block as defined below.
     * 
     * &gt; **Note:** If deploying Managed Prometheus, the `monitorMetrics` properties are required to configure the cluster for metrics collection. If no value is needed, set properties to `null`.
     * @return builder
     */
    inline def monitorMetrics(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterMonitorMetricsArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterMonitorMetricsArgs.builder
      builder.monitorMetrics(args(argsBuilder).build)

    /**
     * @param networkProfile A `networkProfile` block as defined below. Changing this forces a new resource to be created.
     * 
     * &gt; **Note:** If `networkProfile` is not defined, `kubenet` profile will be used by default.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNetworkProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param nodeProvisioningProfile A `nodeProvisioningProfile` block as defined below.
     * @return builder
     */
    inline def nodeProvisioningProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterNodeProvisioningProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterNodeProvisioningProfileArgs.builder
      builder.nodeProvisioningProfile(args(argsBuilder).build)

    /**
     * @param omsAgent A `omsAgent` block as defined below.
     * @return builder
     */
    inline def omsAgent(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterOmsAgentArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterOmsAgentArgs.builder
      builder.omsAgent(args(argsBuilder).build)

    /**
     * @param serviceMeshProfile A `serviceMeshProfile` block as defined below.
     * @return builder
     */
    inline def serviceMeshProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterServiceMeshProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterServiceMeshProfileArgs.builder
      builder.serviceMeshProfile(args(argsBuilder).build)

    /**
     * @param servicePrincipal A `servicePrincipal` block as documented below. One of either `identity` or `servicePrincipal` must be specified.
     * 
     * &gt; **Note:** A migration scenario from `servicePrincipal` to `identity` is supported. When upgrading `servicePrincipal` to `identity`, your cluster&#39;s control plane and addon pods will switch to use managed identity, but the kubelets will keep using your configured `servicePrincipal` until you upgrade your Node Pool.
     * @return builder
     */
    inline def servicePrincipal(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterServicePrincipalArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterServicePrincipalArgs.builder
      builder.servicePrincipal(args(argsBuilder).build)

    /**
     * @param storageProfile A `storageProfile` block as defined below.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterStorageProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterStorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

    /**
     * @param upgradeOverride A `upgradeOverride` block as defined below.
     * @return builder
     */
    inline def upgradeOverride(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterUpgradeOverrideArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterUpgradeOverrideArgs.builder
      builder.upgradeOverride(args(argsBuilder).build)

    /**
     * @param webAppRouting A `webAppRouting` block as defined below.
     * @return builder
     */
    inline def webAppRouting(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterWebAppRoutingArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterWebAppRoutingArgs.builder
      builder.webAppRouting(args(argsBuilder).build)

    /**
     * @param windowsProfile A `windowsProfile` block as defined below.
     * @return builder
     */
    inline def windowsProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterWindowsProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterWindowsProfileArgs.builder
      builder.windowsProfile(args(argsBuilder).build)

    /**
     * @param workloadAutoscalerProfile A `workloadAutoscalerProfile` block defined below.
     * @return builder
     */
    inline def workloadAutoscalerProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterWorkloadAutoscalerProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterWorkloadAutoscalerProfileArgs.builder
      builder.workloadAutoscalerProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterWebAppRoutingArgs.Builder)
    /**
     * @param webAppRoutingIdentities A `webAppRoutingIdentity` block is exported. The exported attributes are defined below.
     * @return builder
     */
    inline def webAppRoutingIdentities(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterWebAppRoutingWebAppRoutingIdentityArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterWebAppRoutingArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterWebAppRoutingWebAppRoutingIdentityArgs.builder
      builder.webAppRoutingIdentities(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesClusterWindowsProfileArgs.Builder)
    /**
     * @param gmsa A `gmsa` block as defined below.
     * @return builder
     */
    inline def gmsa(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesClusterWindowsProfileGmsaArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesClusterWindowsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesClusterWindowsProfileGmsaArgs.builder
      builder.gmsa(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.KubernetesFleetManagerState.Builder)
    /**
     * @return builder
     * @deprecated The service team has indicated this field is now deprecated and not to be used, as such we are marking it as such and no longer sending it to the API, please see url: https://learn.microsoft.com/en-us/azure/kubernetes-fleet/architectural-overview
     */
    @deprecated("The service team has indicated this field is now deprecated and not to be used, as such we are marking it as such and no longer sending it to the API, please see url: https://learn.microsoft.com/en-us/azure/kubernetes-fleet/architectural-overview") inline def hubProfile(args: Endofunction[com.pulumi.azure.containerservice.inputs.KubernetesFleetManagerHubProfileArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.KubernetesFleetManagerState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.KubernetesFleetManagerHubProfileArgs.builder
      builder.hubProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.RegistryCredentialSetState.Builder)
    /**
     * @param authenticationCredentials A `authenticationCredentials` block as defined below.
     * @return builder
     */
    inline def authenticationCredentials(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryCredentialSetAuthenticationCredentialsArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryCredentialSetState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryCredentialSetAuthenticationCredentialsArgs.builder
      builder.authenticationCredentials(args(argsBuilder).build)

    /**
     * @param identity An `identity` block as defined below.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryCredentialSetIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryCredentialSetState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryCredentialSetIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.RegistryNetworkRuleSetArgs.Builder)
    /**
     * @param ipRules One or more `ipRule` blocks as defined below.
     * 
     * &gt; **Note:** `networkRuleSet` is only supported with the `Premium` SKU at this time.
     * 
     * &gt; **Note:** Azure automatically configures Network Rules - to remove these, you&#39;ll need to specify an `networkRuleSet` block with `defaultAction` set to `Deny`.
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryNetworkRuleSetIpRuleArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.RegistryNetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryNetworkRuleSetIpRuleArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.RegistryState.Builder)
    /**
     * @param encryption An `encryption` block as documented below.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryEncryptionArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryEncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param georeplications One or more `georeplications` blocks as documented below.
     * 
     * &gt; **Note:** The `georeplications` is only supported on new resources with the `Premium` SKU.
     * 
     * &gt; **Note:** The `georeplications` list cannot contain the location where the Container Registry exists.
     * 
     * &gt; **Note:** If more than one `georeplications` block is specified, they are expected to follow the alphabetic order on the `location` property.
     * @return builder
     */
    inline def georeplications(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryGeoreplicationArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.RegistryState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryGeoreplicationArgs.builder
      builder.georeplications(args.map(_(argsBuilder).build)*)

    /**
     * @param identity An `identity` block as defined below.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkRuleSet A `networkRuleSet` block as documented below.
     * @return builder
     */
    inline def networkRuleSet(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryNetworkRuleSetArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryNetworkRuleSetArgs.builder
      builder.networkRuleSet(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.RegistryTaskRegistryCredentialArgs.Builder)
    /**
     * @param customs One or more `custom` blocks as defined above.
     * @return builder
     */
    inline def customs(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskRegistryCredentialCustomArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.RegistryTaskRegistryCredentialArgs.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskRegistryCredentialCustomArgs.builder
      builder.customs(args.map(_(argsBuilder).build)*)

    /**
     * @param source One `source` block as defined below.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskRegistryCredentialSourceArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryTaskRegistryCredentialArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskRegistryCredentialSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.RegistryTaskSourceTriggerArgs.Builder)
    /**
     * @param authentication A `authentication` block as defined above.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskSourceTriggerAuthenticationArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryTaskSourceTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskSourceTriggerAuthenticationArgs.builder
      builder.authentication(args(argsBuilder).build)

  extension (builder: com.pulumi.azure.containerservice.inputs.RegistryTaskState.Builder)
    /**
     * @param agentSetting A `agentSetting` block as defined below.
     * 
     * &gt; **Note:** Only one of `agentPoolName` and `agentSetting` can be specified.
     * @return builder
     */
    inline def agentSetting(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskAgentSettingArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryTaskState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskAgentSettingArgs.builder
      builder.agentSetting(args(argsBuilder).build)

    /**
     * @param baseImageTrigger A `baseImageTrigger` block as defined below.
     * @return builder
     */
    inline def baseImageTrigger(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskBaseImageTriggerArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryTaskState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskBaseImageTriggerArgs.builder
      builder.baseImageTrigger(args(argsBuilder).build)

    /**
     * @param dockerStep A `dockerStep` block as defined below.
     * @return builder
     */
    inline def dockerStep(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskDockerStepArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryTaskState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskDockerStepArgs.builder
      builder.dockerStep(args(argsBuilder).build)

    /**
     * @param encodedStep A `encodedStep` block as defined below.
     * @return builder
     */
    inline def encodedStep(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskEncodedStepArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryTaskState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskEncodedStepArgs.builder
      builder.encodedStep(args(argsBuilder).build)

    /**
     * @param fileStep A `fileStep` block as defined below.
     * 
     * &gt; **Note:** For non-system task (when `isSystemTask` is set to `false`), one and only one of the `dockerStep`, `encodedStep` and `fileStep` should be specified.
     * @return builder
     */
    inline def fileStep(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskFileStepArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryTaskState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskFileStepArgs.builder
      builder.fileStep(args(argsBuilder).build)

    /**
     * @param identity An `identity` block as defined below.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskIdentityArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryTaskState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param platform A `platform` block as defined below.
     * 
     * &gt; **Note:** The `platform` is required for non-system task (when `isSystemTask` is set to `false`).
     * @return builder
     */
    inline def platform(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskPlatformArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryTaskState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskPlatformArgs.builder
      builder.platform(args(argsBuilder).build)

    inline def registryCredential(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskRegistryCredentialArgs.Builder]):
        com.pulumi.azure.containerservice.inputs.RegistryTaskState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskRegistryCredentialArgs.builder
      builder.registryCredential(args(argsBuilder).build)

    /**
     * @param sourceTriggers One or more `sourceTrigger` blocks as defined below.
     * @return builder
     */
    inline def sourceTriggers(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskSourceTriggerArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.RegistryTaskState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskSourceTriggerArgs.builder
      builder.sourceTriggers(args.map(_(argsBuilder).build)*)

    /**
     * @param timerTriggers One or more `timerTrigger` blocks as defined below.
     * @return builder
     */
    inline def timerTriggers(args: Endofunction[com.pulumi.azure.containerservice.inputs.RegistryTaskTimerTriggerArgs.Builder]*):
        com.pulumi.azure.containerservice.inputs.RegistryTaskState.Builder =
      def argsBuilder = com.pulumi.azure.containerservice.inputs.RegistryTaskTimerTriggerArgs.builder
      builder.timerTriggers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azure.containerservice.inputs.TokenPasswordState.Builder)
    /**
     * @param password1 One `password` block as defined below.
     * @return builder
     */
    inline def password1(args: Endofunction[com.pulumi.azure.containerservice.inputs.TokenPasswordPassword1Args.Builder]):
        com.pulumi.azure.containerservice.inputs.TokenPasswordState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.TokenPasswordPassword1Args.builder
      builder.password1(args(argsBuilder).build)

    /**
     * @param password2 One `password` block as defined below.
     * @return builder
     */
    inline def password2(args: Endofunction[com.pulumi.azure.containerservice.inputs.TokenPasswordPassword2Args.Builder]):
        com.pulumi.azure.containerservice.inputs.TokenPasswordState.Builder =
      val argsBuilder = com.pulumi.azure.containerservice.inputs.TokenPasswordPassword2Args.builder
      builder.password2(args(argsBuilder).build)
