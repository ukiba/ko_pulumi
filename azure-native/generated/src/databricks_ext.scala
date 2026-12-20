package org.ukiba.ko_pulumi
package azurenative

object databricks_ext:
  extension (builder: com.pulumi.azurenative.databricks.AccessConnectorArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.databricks.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.databricks.AccessConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databricks.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties The private endpoint connection properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.databricks.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.databricks.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databricks.VNetPeeringArgs.Builder)
    /**
     * @param databricksAddressSpace The reference to the databricks virtual network address space.
     * @return builder
     */
    inline def databricksAddressSpace(args: Endofunction[com.pulumi.azurenative.databricks.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.databricks.VNetPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.AddressSpaceArgs.builder
      builder.databricksAddressSpace(args(argsBuilder).build)

    /**
     * @param databricksVirtualNetwork The remote virtual network should be in the same region. See here to learn more (https://docs.microsoft.com/en-us/azure/databricks/administration-guide/cloud-configurations/azure/vnet-peering).
     * @return builder
     */
    inline def databricksVirtualNetwork(args: Endofunction[com.pulumi.azurenative.databricks.inputs.VirtualNetworkPeeringPropertiesFormatDatabricksVirtualNetworkArgs.Builder]):
        com.pulumi.azurenative.databricks.VNetPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.VirtualNetworkPeeringPropertiesFormatDatabricksVirtualNetworkArgs.builder
      builder.databricksVirtualNetwork(args(argsBuilder).build)

    /**
     * @param remoteAddressSpace The reference to the remote virtual network address space.
     * @return builder
     */
    inline def remoteAddressSpace(args: Endofunction[com.pulumi.azurenative.databricks.inputs.AddressSpaceArgs.Builder]):
        com.pulumi.azurenative.databricks.VNetPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.AddressSpaceArgs.builder
      builder.remoteAddressSpace(args(argsBuilder).build)

    /**
     * @param remoteVirtualNetwork The remote virtual network should be in the same region. See here to learn more (https://docs.microsoft.com/en-us/azure/databricks/administration-guide/cloud-configurations/azure/vnet-peering).
     * @return builder
     */
    inline def remoteVirtualNetwork(args: Endofunction[com.pulumi.azurenative.databricks.inputs.VirtualNetworkPeeringPropertiesFormatRemoteVirtualNetworkArgs.Builder]):
        com.pulumi.azurenative.databricks.VNetPeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.VirtualNetworkPeeringPropertiesFormatRemoteVirtualNetworkArgs.builder
      builder.remoteVirtualNetwork(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databricks.WorkspaceArgs.Builder)
    /**
     * @param accessConnector Access Connector Resource that is going to be associated with Databricks Workspace. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def accessConnector(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspacePropertiesAccessConnectorArgs.Builder]):
        com.pulumi.azurenative.databricks.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspacePropertiesAccessConnectorArgs.builder
      builder.accessConnector(args(argsBuilder).build)

    /**
     * @param authorizations The workspace provider authorizations.
     * @return builder
     */
    inline def authorizations(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceProviderAuthorizationArgs.Builder]*):
        com.pulumi.azurenative.databricks.WorkspaceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceProviderAuthorizationArgs.builder
      builder.authorizations(args.map(_(argsBuilder).build)*)

    /**
     * @param defaultCatalog Properties for Default Catalog configuration during workspace creation. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def defaultCatalog(args: Endofunction[com.pulumi.azurenative.databricks.inputs.DefaultCatalogPropertiesArgs.Builder]):
        com.pulumi.azurenative.databricks.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.DefaultCatalogPropertiesArgs.builder
      builder.defaultCatalog(args(argsBuilder).build)

    /**
     * @param encryption Encryption properties for databricks workspace. Supported in both Serverless and Hybrid ComputeMode workspace.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspacePropertiesEncryptionArgs.Builder]):
        com.pulumi.azurenative.databricks.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspacePropertiesEncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param enhancedSecurityCompliance Contains settings related to the Enhanced Security and Compliance Add-On. Supported in both Serverless and Hybrid ComputeMode workspace.
     * @return builder
     */
    inline def enhancedSecurityCompliance(args: Endofunction[com.pulumi.azurenative.databricks.inputs.EnhancedSecurityComplianceDefinitionArgs.Builder]):
        com.pulumi.azurenative.databricks.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.EnhancedSecurityComplianceDefinitionArgs.builder
      builder.enhancedSecurityCompliance(args(argsBuilder).build)

    /**
     * @param parameters The workspace&#39;s custom parameters.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder]):
        com.pulumi.azurenative.databricks.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

    /**
     * @param sku The SKU of the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.databricks.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.databricks.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databricks.inputs.EncryptionEntitiesDefinitionArgs.Builder)
    /**
     * @param managedDisk Encryption properties for the databricks managed disks. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.databricks.inputs.ManagedDiskEncryptionArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.EncryptionEntitiesDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.ManagedDiskEncryptionArgs.builder
      builder.managedDisk(args(argsBuilder).build)

    /**
     * @param managedServices Encryption properties for the databricks managed services. Supported in both Serverless and Hybrid ComputeMode.
     * @return builder
     */
    inline def managedServices(args: Endofunction[com.pulumi.azurenative.databricks.inputs.EncryptionV2Args.Builder]):
        com.pulumi.azurenative.databricks.inputs.EncryptionEntitiesDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.EncryptionV2Args.builder
      builder.managedServices(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databricks.inputs.EncryptionV2Args.Builder)
    /**
     * @param keyVaultProperties Key Vault input properties for encryption.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.databricks.inputs.EncryptionV2KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.EncryptionV2Args.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.EncryptionV2KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databricks.inputs.EnhancedSecurityComplianceDefinitionArgs.Builder)
    /**
     * @param automaticClusterUpdate Status of automated cluster updates feature.
     * @return builder
     */
    inline def automaticClusterUpdate(args: Endofunction[com.pulumi.azurenative.databricks.inputs.AutomaticClusterUpdateDefinitionArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.EnhancedSecurityComplianceDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.AutomaticClusterUpdateDefinitionArgs.builder
      builder.automaticClusterUpdate(args(argsBuilder).build)

    /**
     * @param complianceSecurityProfile Status of Compliance Security Profile feature.
     * @return builder
     */
    inline def complianceSecurityProfile(args: Endofunction[com.pulumi.azurenative.databricks.inputs.ComplianceSecurityProfileDefinitionArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.EnhancedSecurityComplianceDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.ComplianceSecurityProfileDefinitionArgs.builder
      builder.complianceSecurityProfile(args(argsBuilder).build)

    /**
     * @param enhancedSecurityMonitoring Status of Enhanced Security Monitoring feature.
     * @return builder
     */
    inline def enhancedSecurityMonitoring(args: Endofunction[com.pulumi.azurenative.databricks.inputs.EnhancedSecurityMonitoringDefinitionArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.EnhancedSecurityComplianceDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.EnhancedSecurityMonitoringDefinitionArgs.builder
      builder.enhancedSecurityMonitoring(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databricks.inputs.ManagedDiskEncryptionArgs.Builder)
    /**
     * @param keyVaultProperties Key Vault input properties for encryption.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.databricks.inputs.ManagedDiskEncryptionKeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.ManagedDiskEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.ManagedDiskEncryptionKeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databricks.inputs.PrivateEndpointConnectionPropertiesArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState Private endpoint connection state
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.databricks.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.PrivateEndpointConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder)
    /**
     * @param amlWorkspaceId The ID of a Azure Machine Learning workspace to link with Databricks workspace. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def amlWorkspaceId(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.builder
      builder.amlWorkspaceId(args(argsBuilder).build)

    /**
     * @param customPrivateSubnetName The name of the Private Subnet within the Virtual Network. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def customPrivateSubnetName(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.builder
      builder.customPrivateSubnetName(args(argsBuilder).build)

    /**
     * @param customPublicSubnetName The name of a Public Subnet within the Virtual Network. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def customPublicSubnetName(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.builder
      builder.customPublicSubnetName(args(argsBuilder).build)

    /**
     * @param customVirtualNetworkId The ID of a Virtual Network where this Databricks Cluster should be created. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def customVirtualNetworkId(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.builder
      builder.customVirtualNetworkId(args(argsBuilder).build)

    /**
     * @param enableNoPublicIp Boolean indicating whether the public IP should be disabled. Default value is true. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def enableNoPublicIp(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceNoPublicIPBooleanParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceNoPublicIPBooleanParameterArgs.builder
      builder.enableNoPublicIp(args(argsBuilder).build)

    /**
     * @param encryption Contains the encryption details for Customer-Managed Key (CMK) enabled workspace.Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceEncryptionParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceEncryptionParameterArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param loadBalancerBackendPoolName Name of the outbound Load Balancer Backend Pool for Secure Cluster Connectivity (No Public IP). Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def loadBalancerBackendPoolName(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.builder
      builder.loadBalancerBackendPoolName(args(argsBuilder).build)

    /**
     * @param loadBalancerId Resource URI of Outbound Load balancer for Secure Cluster Connectivity (No Public IP) workspace. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def loadBalancerId(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.builder
      builder.loadBalancerId(args(argsBuilder).build)

    /**
     * @param natGatewayName Name of the NAT gateway for Secure Cluster Connectivity (No Public IP) workspace subnets. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def natGatewayName(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.builder
      builder.natGatewayName(args(argsBuilder).build)

    /**
     * @param prepareEncryption Prepare the workspace for encryption. Enables the Managed Identity for managed storage account. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def prepareEncryption(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceCustomBooleanParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceCustomBooleanParameterArgs.builder
      builder.prepareEncryption(args(argsBuilder).build)

    /**
     * @param publicIpName Name of the Public IP for No Public IP workspace with managed vNet. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def publicIpName(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.builder
      builder.publicIpName(args(argsBuilder).build)

    /**
     * @param requireInfrastructureEncryption A boolean indicating whether or not the DBFS root file system will be enabled with secondary layer of encryption with platform managed keys for data at rest. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def requireInfrastructureEncryption(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceCustomBooleanParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceCustomBooleanParameterArgs.builder
      builder.requireInfrastructureEncryption(args(argsBuilder).build)

    /**
     * @param storageAccountName Default DBFS storage account name. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def storageAccountName(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.builder
      builder.storageAccountName(args(argsBuilder).build)

    /**
     * @param storageAccountSkuName Storage account SKU name, ex: Standard_GRS, Standard_LRS. Refer https://aka.ms/storageskus for valid inputs. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def storageAccountSkuName(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.builder
      builder.storageAccountSkuName(args(argsBuilder).build)

    /**
     * @param vnetAddressPrefix Address prefix for Managed virtual network. Default value for this input is 10.139. Not allowed in Serverless ComputeMode workspace.
     * @return builder
     */
    inline def vnetAddressPrefix(args: Endofunction[com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceCustomParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.WorkspaceCustomStringParameterArgs.builder
      builder.vnetAddressPrefix(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databricks.inputs.WorkspaceEncryptionParameterArgs.Builder)
    /**
     * @param value The value which should be used for this field.
     * @return builder
     */
    inline def value(args: Endofunction[com.pulumi.azurenative.databricks.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspaceEncryptionParameterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.EncryptionArgs.builder
      builder.value(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databricks.inputs.WorkspacePropertiesEncryptionArgs.Builder)
    /**
     * @param entities Encryption entities definition for the workspace.
     * @return builder
     */
    inline def entities(args: Endofunction[com.pulumi.azurenative.databricks.inputs.EncryptionEntitiesDefinitionArgs.Builder]):
        com.pulumi.azurenative.databricks.inputs.WorkspacePropertiesEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databricks.inputs.EncryptionEntitiesDefinitionArgs.builder
      builder.entities(args(argsBuilder).build)
