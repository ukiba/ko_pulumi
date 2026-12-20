package org.ukiba.ko_pulumi
package azurenative

object discovery_ext:
  extension (builder: com.pulumi.azurenative.discovery.BookshelfArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.discovery.inputs.BookshelfPropertiesArgs.Builder]):
        com.pulumi.azurenative.discovery.BookshelfArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.BookshelfPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.BookshelfPrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.discovery.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.discovery.BookshelfPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.ChatModelDeploymentArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.discovery.inputs.ChatModelDeploymentPropertiesArgs.Builder]):
        com.pulumi.azurenative.discovery.ChatModelDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.ChatModelDeploymentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.NodePoolArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.discovery.inputs.NodePoolPropertiesArgs.Builder]):
        com.pulumi.azurenative.discovery.NodePoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.NodePoolPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.ProjectArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.discovery.inputs.ProjectPropertiesArgs.Builder]):
        com.pulumi.azurenative.discovery.ProjectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.ProjectPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.StorageAssetArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.discovery.inputs.StorageAssetPropertiesArgs.Builder]):
        com.pulumi.azurenative.discovery.StorageAssetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.StorageAssetPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.StorageContainerArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.discovery.inputs.StorageContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.discovery.StorageContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.StorageContainerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.SupercomputerArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.discovery.inputs.SupercomputerPropertiesArgs.Builder]):
        com.pulumi.azurenative.discovery.SupercomputerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.SupercomputerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.ToolArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.discovery.inputs.ToolPropertiesArgs.Builder]):
        com.pulumi.azurenative.discovery.ToolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.ToolPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.WorkspaceArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.discovery.inputs.WorkspacePropertiesArgs.Builder]):
        com.pulumi.azurenative.discovery.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.WorkspacePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.WorkspacePrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.discovery.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.discovery.WorkspacePrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.inputs.BookshelfPropertiesArgs.Builder)
    /**
     * @param keyVaultProperties The key to use for encrypting data at rest when customer managed keys are enabled. Required if Customer Managed Keys is enabled.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.discovery.inputs.BookshelfKeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.discovery.inputs.BookshelfPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.BookshelfKeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.inputs.PrivateEndpointConnectionPropertiesArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.discovery.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.discovery.inputs.PrivateEndpointConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.inputs.ProjectPropertiesArgs.Builder)
    /**
     * @param settings Settings for the project.
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.discovery.inputs.ProjectSettingsArgs.Builder]):
        com.pulumi.azurenative.discovery.inputs.ProjectPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.ProjectSettingsArgs.builder
      builder.settings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.inputs.SupercomputerIdentitiesArgs.Builder)
    /**
     * @param clusterIdentity Cluster identity ID.
     * @return builder
     */
    inline def clusterIdentity(args: Endofunction[com.pulumi.azurenative.discovery.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.discovery.inputs.SupercomputerIdentitiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.IdentityArgs.builder
      builder.clusterIdentity(args(argsBuilder).build)

    /**
     * @param kubeletIdentity Kubelet identity ID used by the supercomputer.
     *       This identity is used by the supercomputer at node level to access Azure resources.
     *       This identity must have ManagedIdentityOperator role on the clusterIdentity.
     * @return builder
     */
    inline def kubeletIdentity(args: Endofunction[com.pulumi.azurenative.discovery.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.discovery.inputs.SupercomputerIdentitiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.IdentityArgs.builder
      builder.kubeletIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.inputs.SupercomputerPropertiesArgs.Builder)
    /**
     * @param identities Dictionary of identity properties.
     * @return builder
     */
    inline def identities(args: Endofunction[com.pulumi.azurenative.discovery.inputs.SupercomputerIdentitiesArgs.Builder]):
        com.pulumi.azurenative.discovery.inputs.SupercomputerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.SupercomputerIdentitiesArgs.builder
      builder.identities(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.discovery.inputs.WorkspacePropertiesArgs.Builder)
    /**
     * @param keyVaultProperties The key to use for encrypting data at rest when customer managed keys are enabled.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.discovery.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.discovery.inputs.WorkspacePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

    /**
     * @param workspaceIdentity Identity IDs used for leveraging Workspace resources.
     * @return builder
     */
    inline def workspaceIdentity(args: Endofunction[com.pulumi.azurenative.discovery.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.discovery.inputs.WorkspacePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.discovery.inputs.IdentityArgs.builder
      builder.workspaceIdentity(args(argsBuilder).build)
