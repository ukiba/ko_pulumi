package org.ukiba.ko_pulumi
package azurenative

object networkcloud_ext:
  extension (builder: com.pulumi.azurenative.networkcloud.AccessBridgeArgs.Builder)
    /**
     * @param extendedLocation The extended location of the resource. This property is required when creating the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.AccessBridgeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param securityRules The list of security rules enforced by the access bridge.
     * @return builder
     */
    inline def securityRules(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AccessBridgeSecurityRuleArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.AccessBridgeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AccessBridgeSecurityRuleArgs.builder
      builder.securityRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.networkcloud.AgentPoolArgs.Builder)
    /**
     * @param administratorConfiguration The administrator credentials to be used for the nodes in this agent pool.
     * @return builder
     */
    inline def administratorConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AdministratorConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AdministratorConfigurationArgs.builder
      builder.administratorConfiguration(args(argsBuilder).build)

    /**
     * @param agentOptions The configurations that will be applied to each agent in this agent pool.
     * @return builder
     */
    inline def agentOptions(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AgentOptionsArgs.Builder]):
        com.pulumi.azurenative.networkcloud.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AgentOptionsArgs.builder
      builder.agentOptions(args(argsBuilder).build)

    /**
     * @param attachedNetworkConfiguration The configuration of networks being attached to the agent pool for use by the workloads that run on this Kubernetes cluster.
     * @return builder
     */
    inline def attachedNetworkConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AttachedNetworkConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AttachedNetworkConfigurationArgs.builder
      builder.attachedNetworkConfiguration(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the cluster associated with the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param labels The labels applied to the nodes in this agent pool.
     * @return builder
     */
    inline def labels(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.KubernetesLabelArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.AgentPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.KubernetesLabelArgs.builder
      builder.labels(args.map(_(argsBuilder).build)*)

    /**
     * @param taints The taints applied to the nodes in this agent pool.
     * @return builder
     */
    inline def taints(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.KubernetesLabelArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.AgentPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.KubernetesLabelArgs.builder
      builder.taints(args.map(_(argsBuilder).build)*)

    /**
     * @param upgradeSettings The configuration of the agent pool.
     * @return builder
     */
    inline def upgradeSettings(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AgentPoolUpgradeSettingsArgs.Builder]):
        com.pulumi.azurenative.networkcloud.AgentPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AgentPoolUpgradeSettingsArgs.builder
      builder.upgradeSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.BareMetalMachineArgs.Builder)
    /**
     * @param bmcCredentials The credentials of the baseboard management controller on this bare metal machine.
     * @return builder
     */
    inline def bmcCredentials(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AdministrativeCredentialsArgs.Builder]):
        com.pulumi.azurenative.networkcloud.BareMetalMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AdministrativeCredentialsArgs.builder
      builder.bmcCredentials(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the cluster associated with the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.BareMetalMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.BareMetalMachineKeySetArgs.Builder)
    /**
     * @param extendedLocation The extended location of the cluster associated with the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.BareMetalMachineKeySetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param userList The unique list of permitted users.
     * @return builder
     */
    inline def userList(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.KeySetUserArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.BareMetalMachineKeySetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.KeySetUserArgs.builder
      builder.userList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.networkcloud.BmcKeySetArgs.Builder)
    /**
     * @param extendedLocation The extended location of the cluster associated with the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.BmcKeySetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param userList The unique list of permitted users.
     * @return builder
     */
    inline def userList(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.KeySetUserArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.BmcKeySetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.KeySetUserArgs.builder
      builder.userList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.networkcloud.CloudServicesNetworkArgs.Builder)
    /**
     * @param additionalEgressEndpoints The list of egress endpoints. This allows for connection from a Hybrid AKS cluster to the specified endpoint.
     * @return builder
     */
    inline def additionalEgressEndpoints(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.EgressEndpointArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.CloudServicesNetworkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.EgressEndpointArgs.builder
      builder.additionalEgressEndpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param extendedLocation The extended location of the cluster associated with the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.CloudServicesNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.ClusterArgs.Builder)
    /**
     * @param aggregatorOrSingleRackDefinition The rack definition that is intended to reflect only a single rack in a single rack cluster, or an aggregator rack in a multi-rack cluster.
     * @return builder
     */
    inline def aggregatorOrSingleRackDefinition(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.RackDefinitionArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.RackDefinitionArgs.builder
      builder.aggregatorOrSingleRackDefinition(args(argsBuilder).build)

    /**
     * @param analyticsOutputSettings The settings for the log analytics workspace used for output of logs from this cluster.
     * @return builder
     */
    inline def analyticsOutputSettings(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AnalyticsOutputSettingsArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AnalyticsOutputSettingsArgs.builder
      builder.analyticsOutputSettings(args(argsBuilder).build)

    /**
     * @param clusterServicePrincipal The service principal to be used by the cluster during Arc Appliance installation.
     * @return builder
     */
    inline def clusterServicePrincipal(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ServicePrincipalInformationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ServicePrincipalInformationArgs.builder
      builder.clusterServicePrincipal(args(argsBuilder).build)

    /**
     * @param commandOutputSettings The settings for commands run in this cluster, such as bare metal machine run read only commands and data extracts.
     * @return builder
     */
    inline def commandOutputSettings(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.CommandOutputSettingsArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.CommandOutputSettingsArgs.builder
      builder.commandOutputSettings(args(argsBuilder).build)

    /**
     * @param computeDeploymentThreshold The validation threshold indicating the allowable failures of compute machines during environment validation and deployment.
     * @return builder
     */
    inline def computeDeploymentThreshold(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ValidationThresholdArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ValidationThresholdArgs.builder
      builder.computeDeploymentThreshold(args(argsBuilder).build)

    /**
     * @param computeRackDefinitions The list of rack definitions for the compute racks in a multi-rack
     * cluster, or an empty list in a single-rack cluster.
     * @return builder
     */
    inline def computeRackDefinitions(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.RackDefinitionArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.ClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.RackDefinitionArgs.builder
      builder.computeRackDefinitions(args.map(_(argsBuilder).build)*)

    /**
     * @param extendedLocation The extended location of the cluster manager associated with the cluster.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param identity The identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param managedResourceGroupConfiguration The configuration of the managed resource group associated with the resource.
     * @return builder
     */
    inline def managedResourceGroupConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ManagedResourceGroupConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ManagedResourceGroupConfigurationArgs.builder
      builder.managedResourceGroupConfiguration(args(argsBuilder).build)

    /**
     * @param runtimeProtectionConfiguration The settings for cluster runtime protection.
     * @return builder
     */
    inline def runtimeProtectionConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.RuntimeProtectionConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.RuntimeProtectionConfigurationArgs.builder
      builder.runtimeProtectionConfiguration(args(argsBuilder).build)

    /**
     * @param secretArchive The configuration for use of a key vault to store secrets for later retrieval by the operator.
     * @return builder
     */
    inline def secretArchive(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ClusterSecretArchiveArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ClusterSecretArchiveArgs.builder
      builder.secretArchive(args(argsBuilder).build)

    /**
     * @param secretArchiveSettings The settings for the secret archive used to hold credentials for the cluster.
     * @return builder
     */
    inline def secretArchiveSettings(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.SecretArchiveSettingsArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.SecretArchiveSettingsArgs.builder
      builder.secretArchiveSettings(args(argsBuilder).build)

    /**
     * @param updateStrategy The strategy for updating the cluster.
     * @return builder
     */
    inline def updateStrategy(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ClusterUpdateStrategyArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ClusterUpdateStrategyArgs.builder
      builder.updateStrategy(args(argsBuilder).build)

    /**
     * @param vulnerabilityScanningSettings The settings for how security vulnerability scanning is applied to the cluster.
     * @return builder
     */
    inline def vulnerabilityScanningSettings(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.VulnerabilityScanningSettingsArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.VulnerabilityScanningSettingsArgs.builder
      builder.vulnerabilityScanningSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.ClusterManagerArgs.Builder)
    /**
     * @param identity The identity of the cluster manager.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterManagerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param managedResourceGroupConfiguration The configuration of the managed resource group associated with the resource.
     * @return builder
     */
    inline def managedResourceGroupConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ManagedResourceGroupConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ClusterManagerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ManagedResourceGroupConfigurationArgs.builder
      builder.managedResourceGroupConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.ConsoleArgs.Builder)
    /**
     * @param extendedLocation The extended location of the cluster manager associated with the cluster this virtual machine is created on.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ConsoleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param sshPublicKey The SSH public key that will be provisioned for user access. The user is expected to have the corresponding SSH private key for logging in.
     * @return builder
     */
    inline def sshPublicKey(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.SshPublicKeyArgs.Builder]):
        com.pulumi.azurenative.networkcloud.ConsoleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.SshPublicKeyArgs.builder
      builder.sshPublicKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.KubernetesClusterArgs.Builder)
    /**
     * @param aadConfiguration The Azure Active Directory Integration properties.
     * @return builder
     */
    inline def aadConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AadConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AadConfigurationArgs.builder
      builder.aadConfiguration(args(argsBuilder).build)

    /**
     * @param administratorConfiguration The administrative credentials that will be applied to the control plane and agent pool nodes that do not specify their own values.
     * @return builder
     */
    inline def administratorConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AdministratorConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AdministratorConfigurationArgs.builder
      builder.administratorConfiguration(args(argsBuilder).build)

    /**
     * @param controlPlaneNodeConfiguration The defining characteristics of the control plane for this Kubernetes Cluster.
     * @return builder
     */
    inline def controlPlaneNodeConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ControlPlaneNodeConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ControlPlaneNodeConfigurationArgs.builder
      builder.controlPlaneNodeConfiguration(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the cluster associated with the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param initialAgentPoolConfigurations The agent pools that are created with this Kubernetes cluster for running critical system services and workloads. This data in this field is only used during creation, and the field will be empty following the creation of the Kubernetes Cluster. After creation, the management of agent pools is done using the agentPools sub-resource.
     * @return builder
     */
    inline def initialAgentPoolConfigurations(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.InitialAgentPoolConfigurationArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.KubernetesClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.InitialAgentPoolConfigurationArgs.builder
      builder.initialAgentPoolConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param managedResourceGroupConfiguration The configuration of the managed resource group associated with the resource.
     * @return builder
     */
    inline def managedResourceGroupConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ManagedResourceGroupConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ManagedResourceGroupConfigurationArgs.builder
      builder.managedResourceGroupConfiguration(args(argsBuilder).build)

    /**
     * @param networkConfiguration The configuration of the Kubernetes cluster networking, including the attachment of networks that span the cluster.
     * @return builder
     */
    inline def networkConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.NetworkConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.KubernetesClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.NetworkConfigurationArgs.builder
      builder.networkConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.KubernetesClusterFeatureArgs.Builder)
    /**
     * @param options The configured options for the feature.
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.StringKeyValuePairArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.KubernetesClusterFeatureArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.StringKeyValuePairArgs.builder
      builder.options(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.networkcloud.KubernetesVersionArgs.Builder)
    /**
     * @param extendedLocation The extended location of the resource. This property is required when creating the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.KubernetesVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.L2NetworkArgs.Builder)
    /**
     * @param extendedLocation The extended location of the cluster associated with the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.L2NetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.L3NetworkArgs.Builder)
    /**
     * @param extendedLocation The extended location of the cluster associated with the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.L3NetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.MetricsConfigurationArgs.Builder)
    /**
     * @param extendedLocation The extended location of the cluster associated with the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.MetricsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.RackArgs.Builder)
    /**
     * @param extendedLocation The extended location of the cluster associated with the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.RackArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.StorageApplianceArgs.Builder)
    /**
     * @param administratorCredentials The credentials of the administrative interface on this storage appliance.
     * @return builder
     */
    inline def administratorCredentials(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AdministrativeCredentialsArgs.Builder]):
        com.pulumi.azurenative.networkcloud.StorageApplianceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AdministrativeCredentialsArgs.builder
      builder.administratorCredentials(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the cluster associated with the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.StorageApplianceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.TrunkedNetworkArgs.Builder)
    /**
     * @param extendedLocation The extended location of the cluster associated with the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.TrunkedNetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.VirtualMachineArgs.Builder)
    /**
     * @param cloudServicesNetworkAttachment The cloud service network that provides platform-level services for the virtual machine.
     * @return builder
     */
    inline def cloudServicesNetworkAttachment(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.NetworkAttachmentArgs.Builder]):
        com.pulumi.azurenative.networkcloud.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.NetworkAttachmentArgs.builder
      builder.cloudServicesNetworkAttachment(args(argsBuilder).build)

    /**
     * @param consoleExtendedLocation The extended location to use for creation of a VM console resource.
     * @return builder
     */
    inline def consoleExtendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.consoleExtendedLocation(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the cluster associated with the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param networkAttachments The list of network attachments to the virtual machine.
     * @return builder
     */
    inline def networkAttachments(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.NetworkAttachmentArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.VirtualMachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.NetworkAttachmentArgs.builder
      builder.networkAttachments(args.map(_(argsBuilder).build)*)

    /**
     * @param placementHints The scheduling hints for the virtual machine.
     * @return builder
     */
    inline def placementHints(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.VirtualMachinePlacementHintArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.VirtualMachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.VirtualMachinePlacementHintArgs.builder
      builder.placementHints(args.map(_(argsBuilder).build)*)

    /**
     * @param sshPublicKeys The list of ssh public keys. Each key will be added to the virtual machine using the cloud-init ssh_authorized_keys mechanism for the adminUsername.
     * @return builder
     */
    inline def sshPublicKeys(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.SshPublicKeyArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.VirtualMachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.SshPublicKeyArgs.builder
      builder.sshPublicKeys(args.map(_(argsBuilder).build)*)

    /**
     * @param storageProfile The storage profile that specifies size and other parameters about the disks related to the virtual machine.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.networkcloud.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

    /**
     * @param vmImageRepositoryCredentials The credentials used to login to the image repository that has access to the specified image.
     * @return builder
     */
    inline def vmImageRepositoryCredentials(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ImageRepositoryCredentialsArgs.Builder]):
        com.pulumi.azurenative.networkcloud.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ImageRepositoryCredentialsArgs.builder
      builder.vmImageRepositoryCredentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.VolumeArgs.Builder)
    /**
     * @param extendedLocation The extended location of the cluster associated with the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.VolumeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.AdministratorConfigurationArgs.Builder)
    /**
     * @param sshPublicKeys The SSH configuration for the operating systems that run the nodes in the Kubernetes cluster. In some cases, specification of public keys may be required to produce a working environment.
     * @return builder
     */
    inline def sshPublicKeys(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.SshPublicKeyArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.inputs.AdministratorConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.SshPublicKeyArgs.builder
      builder.sshPublicKeys(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.AnalyticsOutputSettingsArgs.Builder)
    /**
     * @param associatedIdentity The selection of the managed identity to use with this analytics workspace. The identity type must be either system assigned or user assigned.
     * @return builder
     */
    inline def associatedIdentity(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.IdentitySelectorArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.AnalyticsOutputSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.IdentitySelectorArgs.builder
      builder.associatedIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.AttachedNetworkConfigurationArgs.Builder)
    /**
     * @param l2Networks The list of Layer 2 Networks and related configuration for attachment.
     * @return builder
     */
    inline def l2Networks(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.L2NetworkAttachmentConfigurationArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.inputs.AttachedNetworkConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.L2NetworkAttachmentConfigurationArgs.builder
      builder.l2Networks(args.map(_(argsBuilder).build)*)

    /**
     * @param l3Networks The list of Layer 3 Networks and related configuration for attachment.
     * @return builder
     */
    inline def l3Networks(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.L3NetworkAttachmentConfigurationArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.inputs.AttachedNetworkConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.L3NetworkAttachmentConfigurationArgs.builder
      builder.l3Networks(args.map(_(argsBuilder).build)*)

    /**
     * @param trunkedNetworks The list of Trunked Networks and related configuration for attachment.
     * @return builder
     */
    inline def trunkedNetworks(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.TrunkedNetworkAttachmentConfigurationArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.inputs.AttachedNetworkConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.TrunkedNetworkAttachmentConfigurationArgs.builder
      builder.trunkedNetworks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.BareMetalMachineConfigurationDataArgs.Builder)
    /**
     * @param bmcCredentials The credentials of the baseboard management controller on this bare metal machine. The password field is expected to be an Azure Key Vault key URL. Until the cluster is converted to utilize managed identity by setting the secret archive settings, the actual password value should be provided instead.
     * @return builder
     */
    inline def bmcCredentials(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AdministrativeCredentialsArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.BareMetalMachineConfigurationDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AdministrativeCredentialsArgs.builder
      builder.bmcCredentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.BgpServiceLoadBalancerConfigurationArgs.Builder)
    /**
     * @param bgpAdvertisements The association of IP address pools to the communities and peers, allowing for announcement of IPs.
     * @return builder
     */
    inline def bgpAdvertisements(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.BgpAdvertisementArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.inputs.BgpServiceLoadBalancerConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.BgpAdvertisementArgs.builder
      builder.bgpAdvertisements(args.map(_(argsBuilder).build)*)

    /**
     * @param bgpPeers The list of additional BgpPeer entities that the Kubernetes cluster will peer with. All peering must be explicitly defined.
     * @return builder
     */
    inline def bgpPeers(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.ServiceLoadBalancerBgpPeerArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.inputs.BgpServiceLoadBalancerConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.ServiceLoadBalancerBgpPeerArgs.builder
      builder.bgpPeers(args.map(_(argsBuilder).build)*)

    /**
     * @param ipAddressPools The list of pools of IP addresses that can be allocated to load balancer services.
     * @return builder
     */
    inline def ipAddressPools(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.IpAddressPoolArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.inputs.BgpServiceLoadBalancerConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.IpAddressPoolArgs.builder
      builder.ipAddressPools(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.CommandOutputSettingsArgs.Builder)
    /**
     * @param associatedIdentity The selection of the managed identity to use with this storage account container. The identity type must be either system assigned or user assigned.
     * @return builder
     */
    inline def associatedIdentity(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.IdentitySelectorArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.CommandOutputSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.IdentitySelectorArgs.builder
      builder.associatedIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.ControlPlaneNodeConfigurationArgs.Builder)
    /**
     * @param administratorConfiguration The administrator credentials to be used for the nodes in the control plane.
     * @return builder
     */
    inline def administratorConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AdministratorConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.ControlPlaneNodeConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AdministratorConfigurationArgs.builder
      builder.administratorConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.EgressEndpointArgs.Builder)
    /**
     * @param endpoints The list of endpoint dependencies.
     * @return builder
     */
    inline def endpoints(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.EndpointDependencyArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.inputs.EgressEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.EndpointDependencyArgs.builder
      builder.endpoints(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.InitialAgentPoolConfigurationArgs.Builder)
    /**
     * @param administratorConfiguration The administrator credentials to be used for the nodes in this agent pool.
     * @return builder
     */
    inline def administratorConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AdministratorConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.InitialAgentPoolConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AdministratorConfigurationArgs.builder
      builder.administratorConfiguration(args(argsBuilder).build)

    /**
     * @param agentOptions The configurations that will be applied to each agent in this agent pool.
     * @return builder
     */
    inline def agentOptions(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AgentOptionsArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.InitialAgentPoolConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AgentOptionsArgs.builder
      builder.agentOptions(args(argsBuilder).build)

    /**
     * @param attachedNetworkConfiguration The configuration of networks being attached to the agent pool for use by the workloads that run on this Kubernetes cluster.
     * @return builder
     */
    inline def attachedNetworkConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AttachedNetworkConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.InitialAgentPoolConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AttachedNetworkConfigurationArgs.builder
      builder.attachedNetworkConfiguration(args(argsBuilder).build)

    /**
     * @param labels The labels applied to the nodes in this agent pool.
     * @return builder
     */
    inline def labels(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.KubernetesLabelArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.inputs.InitialAgentPoolConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.KubernetesLabelArgs.builder
      builder.labels(args.map(_(argsBuilder).build)*)

    /**
     * @param taints The taints applied to the nodes in this agent pool.
     * @return builder
     */
    inline def taints(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.KubernetesLabelArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.inputs.InitialAgentPoolConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.KubernetesLabelArgs.builder
      builder.taints(args.map(_(argsBuilder).build)*)

    /**
     * @param upgradeSettings The configuration of the agent pool.
     * @return builder
     */
    inline def upgradeSettings(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AgentPoolUpgradeSettingsArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.InitialAgentPoolConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AgentPoolUpgradeSettingsArgs.builder
      builder.upgradeSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.KeySetUserArgs.Builder)
    /**
     * @param sshPublicKey The SSH public key that will be provisioned for user access. The user is expected to have the corresponding SSH private key for logging in.
     * @return builder
     */
    inline def sshPublicKey(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.SshPublicKeyArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.KeySetUserArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.SshPublicKeyArgs.builder
      builder.sshPublicKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.L2ServiceLoadBalancerConfigurationArgs.Builder)
    /**
     * @param ipAddressPools The list of pools of IP addresses that can be allocated to load balancer services.
     * @return builder
     */
    inline def ipAddressPools(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.IpAddressPoolArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.inputs.L2ServiceLoadBalancerConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.IpAddressPoolArgs.builder
      builder.ipAddressPools(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.NetworkConfigurationArgs.Builder)
    /**
     * @param attachedNetworkConfiguration The configuration of networks being attached to the cluster for use by the workloads that run on this Kubernetes cluster.
     * @return builder
     */
    inline def attachedNetworkConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AttachedNetworkConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.NetworkConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AttachedNetworkConfigurationArgs.builder
      builder.attachedNetworkConfiguration(args(argsBuilder).build)

    /**
     * @param bgpServiceLoadBalancerConfiguration The configuration of the BGP service load balancer for this Kubernetes cluster. A maximum of one service load balancer may be specified, either Layer 2 or BGP.
     * @return builder
     */
    inline def bgpServiceLoadBalancerConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.BgpServiceLoadBalancerConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.NetworkConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.BgpServiceLoadBalancerConfigurationArgs.builder
      builder.bgpServiceLoadBalancerConfiguration(args(argsBuilder).build)

    /**
     * @param l2ServiceLoadBalancerConfiguration The configuration of the Layer 2 service load balancer for this Kubernetes cluster. A maximum of one service load balancer may be specified, either Layer 2 or BGP.
     * @return builder
     */
    inline def l2ServiceLoadBalancerConfiguration(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.L2ServiceLoadBalancerConfigurationArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.NetworkConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.L2ServiceLoadBalancerConfigurationArgs.builder
      builder.l2ServiceLoadBalancerConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.RackDefinitionArgs.Builder)
    /**
     * @param bareMetalMachineConfigurationData The unordered list of bare metal machine configuration.
     * @return builder
     */
    inline def bareMetalMachineConfigurationData(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.BareMetalMachineConfigurationDataArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.inputs.RackDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.BareMetalMachineConfigurationDataArgs.builder
      builder.bareMetalMachineConfigurationData(args.map(_(argsBuilder).build)*)

    /**
     * @param storageApplianceConfigurationData The list of storage appliance configuration data for this rack.
     * @return builder
     */
    inline def storageApplianceConfigurationData(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.StorageApplianceConfigurationDataArgs.Builder]*):
        com.pulumi.azurenative.networkcloud.inputs.RackDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkcloud.inputs.StorageApplianceConfigurationDataArgs.builder
      builder.storageApplianceConfigurationData(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.SecretArchiveSettingsArgs.Builder)
    /**
     * @param associatedIdentity The selection of the managed identity to use with this vault URI. The identity type must be either system assigned or user assigned.
     * @return builder
     */
    inline def associatedIdentity(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.IdentitySelectorArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.SecretArchiveSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.IdentitySelectorArgs.builder
      builder.associatedIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.StorageApplianceConfigurationDataArgs.Builder)
    /**
     * @param adminCredentials The credentials of the administrative interface on this storage appliance. The password field is expected to be an Azure Key Vault key URL. Until the cluster is converted to utilize managed identity by setting the secret archive settings, the actual password value should be provided instead.
     * @return builder
     */
    inline def adminCredentials(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.AdministrativeCredentialsArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.StorageApplianceConfigurationDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.AdministrativeCredentialsArgs.builder
      builder.adminCredentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkcloud.inputs.StorageProfileArgs.Builder)
    /**
     * @param osDisk The disk to use with this virtual machine.
     * @return builder
     */
    inline def osDisk(args: Endofunction[com.pulumi.azurenative.networkcloud.inputs.OsDiskArgs.Builder]):
        com.pulumi.azurenative.networkcloud.inputs.StorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkcloud.inputs.OsDiskArgs.builder
      builder.osDisk(args(argsBuilder).build)
