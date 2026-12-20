package org.ukiba.ko_pulumi
package azurenative

object servicefabric_ext:
  extension (builder: com.pulumi.azurenative.servicefabric.ManagedClusterApplicationArgs.Builder)
    /**
     * @param identity Describes the managed identities for an Azure resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.servicefabric.ManagedClusterApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ManagedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param managedIdentities List of user assigned identities for the application, each mapped to a friendly name.
     * @return builder
     */
    inline def managedIdentities(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ApplicationUserAssignedIdentityArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.ManagedClusterApplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ApplicationUserAssignedIdentityArgs.builder
      builder.managedIdentities(args.map(_(argsBuilder).build)*)

    /**
     * @param upgradePolicy Describes the policy for a monitored application upgrade.
     * @return builder
     */
    inline def upgradePolicy(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ApplicationUpgradePolicyArgs.Builder]):
        com.pulumi.azurenative.servicefabric.ManagedClusterApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ApplicationUpgradePolicyArgs.builder
      builder.upgradePolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicefabric.ManagedClusterArgs.Builder)
    /**
     * @param applicationTypeVersionsCleanupPolicy The policy used to clean up unused versions.
     * @return builder
     */
    inline def applicationTypeVersionsCleanupPolicy(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ApplicationTypeVersionsCleanupPolicyArgs.Builder]):
        com.pulumi.azurenative.servicefabric.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ApplicationTypeVersionsCleanupPolicyArgs.builder
      builder.applicationTypeVersionsCleanupPolicy(args(argsBuilder).build)

    /**
     * @param auxiliarySubnets Auxiliary subnets for the cluster.
     * @return builder
     */
    inline def auxiliarySubnets(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.SubnetArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.ManagedClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.SubnetArgs.builder
      builder.auxiliarySubnets(args.map(_(argsBuilder).build)*)

    /**
     * @param azureActiveDirectory The AAD authentication settings of the cluster.
     * @return builder
     */
    inline def azureActiveDirectory(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.AzureActiveDirectoryArgs.Builder]):
        com.pulumi.azurenative.servicefabric.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.AzureActiveDirectoryArgs.builder
      builder.azureActiveDirectory(args(argsBuilder).build)

    /**
     * @param clients Client certificates that are allowed to manage the cluster.
     * @return builder
     */
    inline def clients(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ClientCertificateArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.ManagedClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ClientCertificateArgs.builder
      builder.clients(args.map(_(argsBuilder).build)*)

    /**
     * @param fabricSettings The list of custom fabric settings to configure the cluster.
     * @return builder
     */
    inline def fabricSettings(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.SettingsSectionDescriptionArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.ManagedClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.SettingsSectionDescriptionArgs.builder
      builder.fabricSettings(args.map(_(argsBuilder).build)*)

    /**
     * @param ipTags The list of IP tags associated with the default public IP address of the cluster.
     * @return builder
     */
    inline def ipTags(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.IpTagArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.ManagedClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.IpTagArgs.builder
      builder.ipTags(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancingRules Load balancing rules that are applied to the public load balancer of the cluster.
     * @return builder
     */
    inline def loadBalancingRules(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.LoadBalancingRuleArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.ManagedClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.LoadBalancingRuleArgs.builder
      builder.loadBalancingRules(args.map(_(argsBuilder).build)*)

    /**
     * @param networkSecurityRules Custom Network Security Rules that are applied to the Virtual Network of the cluster.
     * @return builder
     */
    inline def networkSecurityRules(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.NetworkSecurityRuleArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.ManagedClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.NetworkSecurityRuleArgs.builder
      builder.networkSecurityRules(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceEndpoints Service endpoints for subnets in the cluster.
     * @return builder
     */
    inline def serviceEndpoints(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ServiceEndpointArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.ManagedClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ServiceEndpointArgs.builder
      builder.serviceEndpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param sku The sku of the managed cluster
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.servicefabric.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param upgradeDescription The policy to use when upgrading the cluster.
     * @return builder
     */
    inline def upgradeDescription(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ClusterUpgradePolicyArgs.Builder]):
        com.pulumi.azurenative.servicefabric.ManagedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ClusterUpgradePolicyArgs.builder
      builder.upgradeDescription(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicefabric.NodeTypeArgs.Builder)
    /**
     * @param additionalDataDisks Additional managed data disks.
     * @return builder
     */
    inline def additionalDataDisks(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.VmssDataDiskArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.NodeTypeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.VmssDataDiskArgs.builder
      builder.additionalDataDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param additionalNetworkInterfaceConfigurations Specifies the settings for any additional secondary network interfaces to attach to the node type.
     * @return builder
     */
    inline def additionalNetworkInterfaceConfigurations(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.AdditionalNetworkInterfaceConfigurationArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.NodeTypeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.AdditionalNetworkInterfaceConfigurationArgs.builder
      builder.additionalNetworkInterfaceConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param applicationPorts The range of ports from which cluster assigned port to Service Fabric applications.
     * @return builder
     */
    inline def applicationPorts(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.EndpointRangeDescriptionArgs.Builder]):
        com.pulumi.azurenative.servicefabric.NodeTypeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.EndpointRangeDescriptionArgs.builder
      builder.applicationPorts(args(argsBuilder).build)

    /**
     * @param ephemeralPorts The range of ephemeral ports that nodes in this node type should be configured with.
     * @return builder
     */
    inline def ephemeralPorts(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.EndpointRangeDescriptionArgs.Builder]):
        com.pulumi.azurenative.servicefabric.NodeTypeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.EndpointRangeDescriptionArgs.builder
      builder.ephemeralPorts(args(argsBuilder).build)

    /**
     * @param frontendConfigurations Indicates the node type uses its own frontend configurations instead of the default one for the cluster. This setting can only be specified for non-primary node types and can not be added or removed after the node type is created.
     * @return builder
     */
    inline def frontendConfigurations(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.FrontendConfigurationArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.NodeTypeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.FrontendConfigurationArgs.builder
      builder.frontendConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param natConfigurations Specifies the NAT configuration on default public Load Balancer for the node type. This is only supported for node types use the default public Load Balancer.
     * @return builder
     */
    inline def natConfigurations(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.NodeTypeNatConfigArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.NodeTypeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.NodeTypeNatConfigArgs.builder
      builder.natConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param networkSecurityRules The Network Security Rules for this node type. This setting can only be specified for node types that are configured with frontend configurations.
     * @return builder
     */
    inline def networkSecurityRules(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.NetworkSecurityRuleArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.NodeTypeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.NetworkSecurityRuleArgs.builder
      builder.networkSecurityRules(args.map(_(argsBuilder).build)*)

    /**
     * @param sku The node type sku.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.NodeTypeSkuArgs.Builder]):
        com.pulumi.azurenative.servicefabric.NodeTypeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.NodeTypeSkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param vmExtensions Set of extensions that should be installed onto the virtual machines.
     * @return builder
     */
    inline def vmExtensions(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.VMSSExtensionArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.NodeTypeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.VMSSExtensionArgs.builder
      builder.vmExtensions(args.map(_(argsBuilder).build)*)

    /**
     * @param vmImagePlan Specifies information about the marketplace image used to create the virtual machine. This element is only used for marketplace images. Before you can use a marketplace image from an API, you must enable the image for programmatic use. In the Azure portal, find the marketplace image that you want to use and then click Want to deploy programmatically, Get Started -&gt;. Enter any required information and then click Save.
     * @return builder
     */
    inline def vmImagePlan(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.VmImagePlanArgs.Builder]):
        com.pulumi.azurenative.servicefabric.NodeTypeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.VmImagePlanArgs.builder
      builder.vmImagePlan(args(argsBuilder).build)

    /**
     * @param vmManagedIdentity Identities to assign to the virtual machine scale set under the node type.
     * @return builder
     */
    inline def vmManagedIdentity(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.VmManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.servicefabric.NodeTypeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.VmManagedIdentityArgs.builder
      builder.vmManagedIdentity(args(argsBuilder).build)

    /**
     * @param vmSecrets The secrets to install in the virtual machines.
     * @return builder
     */
    inline def vmSecrets(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.VaultSecretGroupArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.NodeTypeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.VaultSecretGroupArgs.builder
      builder.vmSecrets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicefabric.inputs.AdditionalNetworkInterfaceConfigurationArgs.Builder)
    /**
     * @param dscpConfiguration Specifies the DSCP configuration to apply to the network interface.
     * @return builder
     */
    inline def dscpConfiguration(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.servicefabric.inputs.AdditionalNetworkInterfaceConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.SubResourceArgs.builder
      builder.dscpConfiguration(args(argsBuilder).build)

    /**
     * @param ipConfigurations Specifies the IP configurations of the network interface.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.IpConfigurationArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.inputs.AdditionalNetworkInterfaceConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.IpConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicefabric.inputs.ApplicationHealthPolicyArgs.Builder)
    /**
     * @param defaultServiceTypeHealthPolicy The health policy used by default to evaluate the health of a service type.
     * @return builder
     */
    inline def defaultServiceTypeHealthPolicy(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ServiceTypeHealthPolicyArgs.Builder]):
        com.pulumi.azurenative.servicefabric.inputs.ApplicationHealthPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ServiceTypeHealthPolicyArgs.builder
      builder.defaultServiceTypeHealthPolicy(args(argsBuilder).build)

    /**
     * @param serviceTypeHealthPolicyMap The map with service type health policy per service type name. The map is empty by default.
     * @return builder
     */
    inline def serviceTypeHealthPolicyMap(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.servicefabric.inputs.ServiceTypeHealthPolicyArgs.Builder, com.pulumi.azurenative.servicefabric.inputs.ServiceTypeHealthPolicyArgs]]):
        com.pulumi.azurenative.servicefabric.inputs.ApplicationHealthPolicyArgs.Builder =
      builder.serviceTypeHealthPolicyMap(entries(MapEntries.empty(args => args(com.pulumi.azurenative.servicefabric.inputs.ServiceTypeHealthPolicyArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.servicefabric.inputs.ApplicationUpgradePolicyArgs.Builder)
    /**
     * @param applicationHealthPolicy Defines a health policy used to evaluate the health of an application or one of its children entities.
     * @return builder
     */
    inline def applicationHealthPolicy(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ApplicationHealthPolicyArgs.Builder]):
        com.pulumi.azurenative.servicefabric.inputs.ApplicationUpgradePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ApplicationHealthPolicyArgs.builder
      builder.applicationHealthPolicy(args(argsBuilder).build)

    /**
     * @param rollingUpgradeMonitoringPolicy The policy used for monitoring the application upgrade
     * @return builder
     */
    inline def rollingUpgradeMonitoringPolicy(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.RollingUpgradeMonitoringPolicyArgs.Builder]):
        com.pulumi.azurenative.servicefabric.inputs.ApplicationUpgradePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.RollingUpgradeMonitoringPolicyArgs.builder
      builder.rollingUpgradeMonitoringPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicefabric.inputs.ClusterUpgradePolicyArgs.Builder)
    /**
     * @param deltaHealthPolicy The cluster delta health policy defines a health policy used to evaluate the health of the cluster during a cluster upgrade.
     * @return builder
     */
    inline def deltaHealthPolicy(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ClusterUpgradeDeltaHealthPolicyArgs.Builder]):
        com.pulumi.azurenative.servicefabric.inputs.ClusterUpgradePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ClusterUpgradeDeltaHealthPolicyArgs.builder
      builder.deltaHealthPolicy(args(argsBuilder).build)

    /**
     * @param healthPolicy The cluster health policy defines a health policy used to evaluate the health of the cluster during a cluster upgrade.
     * @return builder
     */
    inline def healthPolicy(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ClusterHealthPolicyArgs.Builder]):
        com.pulumi.azurenative.servicefabric.inputs.ClusterUpgradePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ClusterHealthPolicyArgs.builder
      builder.healthPolicy(args(argsBuilder).build)

    /**
     * @param monitoringPolicy The cluster monitoring policy describes the parameters for monitoring an upgrade in Monitored mode.
     * @return builder
     */
    inline def monitoringPolicy(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ClusterMonitoringPolicyArgs.Builder]):
        com.pulumi.azurenative.servicefabric.inputs.ClusterUpgradePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ClusterMonitoringPolicyArgs.builder
      builder.monitoringPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicefabric.inputs.IpConfigurationArgs.Builder)
    /**
     * @param applicationGatewayBackendAddressPools Specifies an array of references to backend address pools of application gateways. A node type can reference backend address pools of multiple application gateways. Multiple node types cannot use the same application gateway.
     * @return builder
     */
    inline def applicationGatewayBackendAddressPools(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.inputs.IpConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.SubResourceArgs.builder
      builder.applicationGatewayBackendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancerBackendAddressPools Specifies an array of references to backend address pools of load balancers. A node type can reference backend address pools of one public and one internal load balancer. Multiple node types cannot use the same basic sku load balancer.
     * @return builder
     */
    inline def loadBalancerBackendAddressPools(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.inputs.IpConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.SubResourceArgs.builder
      builder.loadBalancerBackendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancerInboundNatPools Specifies an array of references to inbound Nat pools of the load balancers. A node type can reference inbound nat pools of one public and one internal load balancer. Multiple node types cannot use the same basic sku load balancer.
     * @return builder
     */
    inline def loadBalancerInboundNatPools(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.inputs.IpConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.SubResourceArgs.builder
      builder.loadBalancerInboundNatPools(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIPAddressConfiguration The public IP address configuration of the network interface.
     * @return builder
     */
    inline def publicIPAddressConfiguration(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.IpConfigurationPublicIPAddressConfigurationArgs.Builder]):
        com.pulumi.azurenative.servicefabric.inputs.IpConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.IpConfigurationPublicIPAddressConfigurationArgs.builder
      builder.publicIPAddressConfiguration(args(argsBuilder).build)

    /**
     * @param subnet Specifies the subnet of the network interface.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.servicefabric.inputs.IpConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.SubResourceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicefabric.inputs.IpConfigurationPublicIPAddressConfigurationArgs.Builder)
    /**
     * @param ipTags Specifies the list of IP tags associated with the public IP address.
     * @return builder
     */
    inline def ipTags(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.IpTagArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.inputs.IpConfigurationPublicIPAddressConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.IpTagArgs.builder
      builder.ipTags(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicefabric.inputs.SettingsSectionDescriptionArgs.Builder)
    /**
     * @param parameters The collection of parameters in the section.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.SettingsParameterDescriptionArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.inputs.SettingsSectionDescriptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.SettingsParameterDescriptionArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicefabric.inputs.StatefulServicePropertiesArgs.Builder)
    /**
     * @param correlationScheme A list that describes the correlation of the service with other services.
     * @return builder
     */
    inline def correlationScheme(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ServiceCorrelationArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.inputs.StatefulServicePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ServiceCorrelationArgs.builder
      builder.correlationScheme(args.map(_(argsBuilder).build)*)

    /**
     * @param scalingPolicies Scaling policies for this service.
     * @return builder
     */
    inline def scalingPolicies(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ScalingPolicyArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.inputs.StatefulServicePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ScalingPolicyArgs.builder
      builder.scalingPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceLoadMetrics The service load metrics is given as an array of ServiceLoadMetric objects.
     * @return builder
     */
    inline def serviceLoadMetrics(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ServiceLoadMetricArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.inputs.StatefulServicePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ServiceLoadMetricArgs.builder
      builder.serviceLoadMetrics(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicefabric.inputs.StatelessServicePropertiesArgs.Builder)
    /**
     * @param correlationScheme A list that describes the correlation of the service with other services.
     * @return builder
     */
    inline def correlationScheme(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ServiceCorrelationArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.inputs.StatelessServicePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ServiceCorrelationArgs.builder
      builder.correlationScheme(args.map(_(argsBuilder).build)*)

    /**
     * @param scalingPolicies Scaling policies for this service.
     * @return builder
     */
    inline def scalingPolicies(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ScalingPolicyArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.inputs.StatelessServicePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ScalingPolicyArgs.builder
      builder.scalingPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceLoadMetrics The service load metrics is given as an array of ServiceLoadMetric objects.
     * @return builder
     */
    inline def serviceLoadMetrics(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ServiceLoadMetricArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.inputs.StatelessServicePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ServiceLoadMetricArgs.builder
      builder.serviceLoadMetrics(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicefabric.inputs.VaultSecretGroupArgs.Builder)
    /**
     * @param sourceVault The relative URL of the Key Vault containing all of the certificates in VaultCertificates.
     * @return builder
     */
    inline def sourceVault(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.servicefabric.inputs.VaultSecretGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.SubResourceArgs.builder
      builder.sourceVault(args(argsBuilder).build)

    /**
     * @param vaultCertificates The list of key vault references in SourceVault which contain certificates.
     * @return builder
     */
    inline def vaultCertificates(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.VaultCertificateArgs.Builder]*):
        com.pulumi.azurenative.servicefabric.inputs.VaultSecretGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabric.inputs.VaultCertificateArgs.builder
      builder.vaultCertificates(args.map(_(argsBuilder).build)*)
