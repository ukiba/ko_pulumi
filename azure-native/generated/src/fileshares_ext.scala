package org.ukiba.ko_pulumi
package azurenative

object fileshares_ext:
  extension (builder: com.pulumi.azurenative.fileshares.FileShareArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.FileSharePropertiesArgs.Builder]):
        com.pulumi.azurenative.fileshares.FileShareArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.FileSharePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.fileshares.FileShareSnapshotArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.FileShareSnapshotPropertiesArgs.Builder]):
        com.pulumi.azurenative.fileshares.FileShareSnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.FileShareSnapshotPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.fileshares.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.fileshares.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.fileshares.inputs.FileSharePropertiesArgs.Builder)
    /**
     * @param nfsProtocolProperties Protocol settings specific NFS.
     * @return builder
     */
    inline def nfsProtocolProperties(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.NfsProtocolPropertiesArgs.Builder]):
        com.pulumi.azurenative.fileshares.inputs.FileSharePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.NfsProtocolPropertiesArgs.builder
      builder.nfsProtocolProperties(args(argsBuilder).build)

    /**
     * @param publicAccessProperties The set of properties for control public access.
     * @return builder
     */
    inline def publicAccessProperties(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.PublicAccessPropertiesArgs.Builder]):
        com.pulumi.azurenative.fileshares.inputs.FileSharePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.PublicAccessPropertiesArgs.builder
      builder.publicAccessProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.fileshares.inputs.GetFileShareProvisioningRecommendationArgs.Builder)
    /**
     * @param properties The properties of the file share provisioning recommendation input.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.FileShareProvisioningRecommendationInputArgs.Builder]):
        com.pulumi.azurenative.fileshares.inputs.GetFileShareProvisioningRecommendationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.FileShareProvisioningRecommendationInputArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.fileshares.inputs.GetFileShareProvisioningRecommendationPlainArgs.Builder)
    /**
     * @param properties The properties of the file share provisioning recommendation input.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.fileshares.inputs.FileShareProvisioningRecommendationInput.Builder]):
        com.pulumi.azurenative.fileshares.inputs.GetFileShareProvisioningRecommendationPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.fileshares.inputs.FileShareProvisioningRecommendationInput.builder
      builder.properties(args(argsBuilder).build)
