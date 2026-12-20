package org.ukiba.ko_pulumi
package azurenative

object avs_ext:
  extension (builder: com.pulumi.azurenative.avs.ClusterArgs.Builder)
    /**
     * @param sku The SKU (Stock Keeping Unit) assigned to this resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.avs.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.avs.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.avs.DatastoreArgs.Builder)
    /**
     * @param diskPoolVolume An iSCSI volume
     * @return builder
     */
    inline def diskPoolVolume(args: Endofunction[com.pulumi.azurenative.avs.inputs.DiskPoolVolumeArgs.Builder]):
        com.pulumi.azurenative.avs.DatastoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.DiskPoolVolumeArgs.builder
      builder.diskPoolVolume(args(argsBuilder).build)

    /**
     * @param elasticSanVolume An Elastic SAN volume
     * @return builder
     */
    inline def elasticSanVolume(args: Endofunction[com.pulumi.azurenative.avs.inputs.ElasticSanVolumeArgs.Builder]):
        com.pulumi.azurenative.avs.DatastoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.ElasticSanVolumeArgs.builder
      builder.elasticSanVolume(args(argsBuilder).build)

    /**
     * @param netAppVolume An Azure NetApp Files volume
     * @return builder
     */
    inline def netAppVolume(args: Endofunction[com.pulumi.azurenative.avs.inputs.NetAppVolumeArgs.Builder]):
        com.pulumi.azurenative.avs.DatastoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.NetAppVolumeArgs.builder
      builder.netAppVolume(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.avs.LicenseArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.avs.inputs.VmwareFirewallLicensePropertiesArgs.Builder]):
        com.pulumi.azurenative.avs.LicenseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.VmwareFirewallLicensePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.avs.PrivateCloudArgs.Builder)
    /**
     * @param availability Properties describing how the cloud is distributed across availability zones
     * @return builder
     */
    inline def availability(args: Endofunction[com.pulumi.azurenative.avs.inputs.AvailabilityPropertiesArgs.Builder]):
        com.pulumi.azurenative.avs.PrivateCloudArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.AvailabilityPropertiesArgs.builder
      builder.availability(args(argsBuilder).build)

    /**
     * @param encryption Customer managed key encryption, can be enabled or disabled
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.avs.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.avs.PrivateCloudArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.EncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.avs.inputs.SystemAssignedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.avs.PrivateCloudArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.SystemAssignedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param identitySources vCenter Single Sign On Identity Sources
     * @return builder
     */
    inline def identitySources(args: Endofunction[com.pulumi.azurenative.avs.inputs.IdentitySourceArgs.Builder]*):
        com.pulumi.azurenative.avs.PrivateCloudArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.avs.inputs.IdentitySourceArgs.builder
      builder.identitySources(args.map(_(argsBuilder).build)*)

    /**
     * @param managementCluster The default cluster used for management
     * @return builder
     */
    inline def managementCluster(args: Endofunction[com.pulumi.azurenative.avs.inputs.ManagementClusterArgs.Builder]):
        com.pulumi.azurenative.avs.PrivateCloudArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.ManagementClusterArgs.builder
      builder.managementCluster(args(argsBuilder).build)

    /**
     * @param sku The SKU (Stock Keeping Unit) assigned to this resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.avs.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.avs.PrivateCloudArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.avs.WorkloadNetworkSegmentArgs.Builder)
    /**
     * @param subnet Subnet which to connect segment to.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.avs.inputs.WorkloadNetworkSegmentSubnetArgs.Builder]):
        com.pulumi.azurenative.avs.WorkloadNetworkSegmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.WorkloadNetworkSegmentSubnetArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.avs.inputs.EncryptionArgs.Builder)
    /**
     * @param keyVaultProperties The key vault where the encryption key is stored
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.avs.inputs.EncryptionKeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.avs.inputs.EncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.EncryptionKeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.avs.inputs.VmwareFirewallLicensePropertiesArgs.Builder)
    /**
     * @param labels Additional labels passed through for license reporting.
     * @return builder
     */
    inline def labels(args: Endofunction[com.pulumi.azurenative.avs.inputs.LabelArgs.Builder]*):
        com.pulumi.azurenative.avs.inputs.VmwareFirewallLicensePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.avs.inputs.LabelArgs.builder
      builder.labels(args.map(_(argsBuilder).build)*)
