package org.ukiba.ko_pulumi
package azurenative

object compute_ext:
  extension (builder: com.pulumi.azurenative.compute.AvailabilitySetArgs.Builder)
    /**
     * @param proximityPlacementGroup Specifies information about the proximity placement group that the availability set should be assigned to. Minimum api-version: 2018-04-01.
     * @return builder
     */
    inline def proximityPlacementGroup(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.AvailabilitySetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.proximityPlacementGroup(args(argsBuilder).build)

    /**
     * @param scheduledEventsPolicy Specifies Redeploy, Reboot and ScheduledEventsAdditionalPublishingTargets Scheduled Event related configurations for the availability set.
     * @return builder
     */
    inline def scheduledEventsPolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.ScheduledEventsPolicyArgs.Builder]):
        com.pulumi.azurenative.compute.AvailabilitySetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ScheduledEventsPolicyArgs.builder
      builder.scheduledEventsPolicy(args(argsBuilder).build)

    /**
     * @param sku Sku of the availability set, only name is required to be set. See AvailabilitySetSkuTypes for possible set of values. Use &#39;Aligned&#39; for virtual machines with managed disks and &#39;Classic&#39; for virtual machines with unmanaged disks. Default value is &#39;Classic&#39;.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.compute.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.compute.AvailabilitySetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param virtualMachines A list of references to all virtual machines in the availability set.
     * @return builder
     */
    inline def virtualMachines(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.compute.AvailabilitySetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.virtualMachines(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.CapacityReservationArgs.Builder)
    /**
     * @param sku SKU of the resource for which capacity needs be reserved. The SKU name and capacity is required to be set.  For Block capacity reservations, sku.capacity can only accept values 1, 2, 4, 8, 16, 32, 64. Currently VM Skus with the capability called &#39;CapacityReservationSupported&#39; set to true are supported. When &#39;CapacityReservationSupported&#39; is true, the SKU capability also specifies the &#39;SupportedCapacityReservationTypes&#39;, which lists the types of capacity reservations (such as Targeted or Block) that the SKU supports. Refer to List Microsoft.Compute SKUs in a region (https://docs.microsoft.com/rest/api/compute/resourceskus/list) for supported values.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.compute.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.compute.CapacityReservationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.CapacityReservationGroupArgs.Builder)
    /**
     * @param sharingProfile Specifies the settings to enable sharing across subscriptions for the capacity reservation group resource. The capacity reservation group resource can generally be shared across subscriptions belonging to a single Azure AAD tenant or across AAD tenants if there is a trust relationship established between the tenants.  Block capacity reservation does not support sharing across subscriptions. **Note:** Minimum api-version: 2023-09-01. Please refer to https://aka.ms/computereservationsharing for more details.
     * @return builder
     */
    inline def sharingProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.ResourceSharingProfileArgs.Builder]):
        com.pulumi.azurenative.compute.CapacityReservationGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ResourceSharingProfileArgs.builder
      builder.sharingProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.DedicatedHostArgs.Builder)
    /**
     * @param sku SKU of the dedicated host for Hardware Generation and VM family. Only name is required to be set. List Microsoft.Compute SKUs for a list of possible values.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.compute.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.compute.DedicatedHostArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.DedicatedHostGroupArgs.Builder)
    /**
     * @param additionalCapabilities Enables or disables a capability on the dedicated host group. Minimum api-version: 2022-03-01.
     * @return builder
     */
    inline def additionalCapabilities(args: Endofunction[com.pulumi.azurenative.compute.inputs.DedicatedHostGroupPropertiesAdditionalCapabilitiesArgs.Builder]):
        com.pulumi.azurenative.compute.DedicatedHostGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DedicatedHostGroupPropertiesAdditionalCapabilitiesArgs.builder
      builder.additionalCapabilities(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.DiskAccessAPrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between DiskAccess and Virtual Network.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.compute.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.compute.DiskAccessAPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.DiskAccessArgs.Builder)
    /**
     * @param extendedLocation The extended location where the disk access will be created. Extended location cannot be changed.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.compute.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.compute.DiskAccessArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.DiskArgs.Builder)
    /**
     * @param creationData Disk source information. CreationData information cannot be changed after the disk has been created.
     * @return builder
     */
    inline def creationData(args: Endofunction[com.pulumi.azurenative.compute.inputs.CreationDataArgs.Builder]):
        com.pulumi.azurenative.compute.DiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.CreationDataArgs.builder
      builder.creationData(args(argsBuilder).build)

    /**
     * @param encryption Encryption property can be used to encrypt data at rest with customer managed keys or platform managed keys.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.compute.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.compute.DiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.EncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param encryptionSettingsCollection Encryption settings collection used for Azure Disk Encryption, can contain multiple encryption settings per disk or snapshot.
     * @return builder
     */
    inline def encryptionSettingsCollection(args: Endofunction[com.pulumi.azurenative.compute.inputs.EncryptionSettingsCollectionArgs.Builder]):
        com.pulumi.azurenative.compute.DiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.EncryptionSettingsCollectionArgs.builder
      builder.encryptionSettingsCollection(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location where the disk will be created. Extended location cannot be changed.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.compute.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.compute.DiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param purchasePlan Purchase plan information for the the image from which the OS disk was created. E.g. - {name: 2019-Datacenter, publisher: MicrosoftWindowsServer, product: WindowsServer}
     * @return builder
     */
    inline def purchasePlan(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiskPurchasePlanArgs.Builder]):
        com.pulumi.azurenative.compute.DiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiskPurchasePlanArgs.builder
      builder.purchasePlan(args(argsBuilder).build)

    /**
     * @param securityProfile Contains the security related information for the resource.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiskSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.compute.DiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiskSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param sku The disks sku name. Can be Standard_LRS, Premium_LRS, StandardSSD_LRS, UltraSSD_LRS, Premium_ZRS, StandardSSD_ZRS, or PremiumV2_LRS.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiskSkuArgs.Builder]):
        com.pulumi.azurenative.compute.DiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiskSkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param supportedCapabilities List of supported capabilities for the image from which the OS disk was created.
     * @return builder
     */
    inline def supportedCapabilities(args: Endofunction[com.pulumi.azurenative.compute.inputs.SupportedCapabilitiesArgs.Builder]):
        com.pulumi.azurenative.compute.DiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SupportedCapabilitiesArgs.builder
      builder.supportedCapabilities(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.DiskEncryptionSetArgs.Builder)
    /**
     * @param activeKey The key vault key which is currently used by this disk encryption set.
     * @return builder
     */
    inline def activeKey(args: Endofunction[com.pulumi.azurenative.compute.inputs.KeyForDiskEncryptionSetArgs.Builder]):
        com.pulumi.azurenative.compute.DiskEncryptionSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.KeyForDiskEncryptionSetArgs.builder
      builder.activeKey(args(argsBuilder).build)

    /**
     * @param identity The managed identity for the disk encryption set. It should be given permission on the key vault before it can be used to encrypt disks.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.compute.inputs.EncryptionSetIdentityArgs.Builder]):
        com.pulumi.azurenative.compute.DiskEncryptionSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.EncryptionSetIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.GalleryApplicationArgs.Builder)
    /**
     * @param customActions A list of custom actions that can be performed with all of the Gallery Application Versions within this Gallery Application.
     * @return builder
     */
    inline def customActions(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryApplicationCustomActionArgs.Builder]*):
        com.pulumi.azurenative.compute.GalleryApplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryApplicationCustomActionArgs.builder
      builder.customActions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.GalleryApplicationVersionArgs.Builder)
    /**
     * @param publishingProfile The publishing profile of a gallery image version.
     * @return builder
     */
    inline def publishingProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryApplicationVersionPublishingProfileArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryApplicationVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryApplicationVersionPublishingProfileArgs.builder
      builder.publishingProfile(args(argsBuilder).build)

    /**
     * @param safetyProfile The safety profile of the Gallery Application Version.
     * @return builder
     */
    inline def safetyProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryApplicationVersionSafetyProfileArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryApplicationVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryApplicationVersionSafetyProfileArgs.builder
      builder.safetyProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.GalleryArgs.Builder)
    /**
     * @param identity The identity of the gallery, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryIdentityArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sharingProfile Profile for gallery sharing to subscription or tenant
     * @return builder
     */
    inline def sharingProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.SharingProfileArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SharingProfileArgs.builder
      builder.sharingProfile(args(argsBuilder).build)

    /**
     * @param softDeletePolicy Contains information about the soft deletion policy of the gallery.
     * @return builder
     */
    inline def softDeletePolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.SoftDeletePolicyArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SoftDeletePolicyArgs.builder
      builder.softDeletePolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.GalleryImageArgs.Builder)
    /**
     * @param disallowed Describes the disallowed disk types.
     * @return builder
     */
    inline def disallowed(args: Endofunction[com.pulumi.azurenative.compute.inputs.DisallowedArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DisallowedArgs.builder
      builder.disallowed(args(argsBuilder).build)

    /**
     * @param features A list of gallery image features.
     * @return builder
     */
    inline def features(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryImageFeatureArgs.Builder]*):
        com.pulumi.azurenative.compute.GalleryImageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryImageFeatureArgs.builder
      builder.features(args.map(_(argsBuilder).build)*)

    /**
     * @param identifier This is the gallery image definition identifier.
     * @return builder
     */
    inline def identifier(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryImageIdentifierArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryImageIdentifierArgs.builder
      builder.identifier(args(argsBuilder).build)

    /**
     * @param purchasePlan Describes the gallery image definition purchase plan. This is used by marketplace images.
     * @return builder
     */
    inline def purchasePlan(args: Endofunction[com.pulumi.azurenative.compute.inputs.ImagePurchasePlanArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ImagePurchasePlanArgs.builder
      builder.purchasePlan(args(argsBuilder).build)

    /**
     * @param recommended The properties describe the recommended machine configuration for this Image Definition. These properties are updatable.
     * @return builder
     */
    inline def recommended(args: Endofunction[com.pulumi.azurenative.compute.inputs.RecommendedMachineConfigurationArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.RecommendedMachineConfigurationArgs.builder
      builder.recommended(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.GalleryImageVersionArgs.Builder)
    /**
     * @param publishingProfile The publishing profile of a gallery image Version.
     * @return builder
     */
    inline def publishingProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryImageVersionPublishingProfileArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryImageVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryImageVersionPublishingProfileArgs.builder
      builder.publishingProfile(args(argsBuilder).build)

    /**
     * @param safetyProfile This is the safety profile of the Gallery Image Version.
     * @return builder
     */
    inline def safetyProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryImageVersionSafetyProfileArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryImageVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryImageVersionSafetyProfileArgs.builder
      builder.safetyProfile(args(argsBuilder).build)

    /**
     * @param securityProfile The security profile of a gallery image version
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.ImageVersionSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryImageVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ImageVersionSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param storageProfile This is the storage profile of a Gallery Image Version.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryImageVersionStorageProfileArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryImageVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryImageVersionStorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.GalleryInVMAccessControlProfileArgs.Builder)
    /**
     * @param properties Describes the properties of a gallery inVMAccessControlProfile.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryInVMAccessControlProfilePropertiesArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryInVMAccessControlProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryInVMAccessControlProfilePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.GalleryInVMAccessControlProfileVersionArgs.Builder)
    /**
     * @param rules This is the Access Control Rules specification for an inVMAccessControlProfile version.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.compute.inputs.AccessControlRulesArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryInVMAccessControlProfileVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.AccessControlRulesArgs.builder
      builder.rules(args(argsBuilder).build)

    /**
     * @param targetLocations The target regions where the Resource Profile version is going to be replicated to. This property is updatable.
     * @return builder
     */
    inline def targetLocations(args: Endofunction[com.pulumi.azurenative.compute.inputs.TargetRegionArgs.Builder]*):
        com.pulumi.azurenative.compute.GalleryInVMAccessControlProfileVersionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.TargetRegionArgs.builder
      builder.targetLocations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.GalleryScriptArgs.Builder)
    /**
     * @param properties Describes the properties of a gallery Script Definition.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryScriptPropertiesArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryScriptArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryScriptPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.GalleryScriptVersionArgs.Builder)
    /**
     * @param properties Describes the properties of a gallery Script Version.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryScriptVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.compute.GalleryScriptVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryScriptVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.ImageArgs.Builder)
    /**
     * @param extendedLocation The extended location of the Image.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.compute.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.compute.ImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param sourceVirtualMachine The source virtual machine from which Image is created.
     * @return builder
     */
    inline def sourceVirtualMachine(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.ImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.sourceVirtualMachine(args(argsBuilder).build)

    /**
     * @param storageProfile Specifies the storage settings for the virtual machine disks.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.ImageStorageProfileArgs.Builder]):
        com.pulumi.azurenative.compute.ImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ImageStorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.ProximityPlacementGroupArgs.Builder)
    /**
     * @param colocationStatus Describes colocation status of the Proximity Placement Group.
     * @return builder
     */
    inline def colocationStatus(args: Endofunction[com.pulumi.azurenative.compute.inputs.InstanceViewStatusArgs.Builder]):
        com.pulumi.azurenative.compute.ProximityPlacementGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.InstanceViewStatusArgs.builder
      builder.colocationStatus(args(argsBuilder).build)

    /**
     * @param intent Specifies the user intent of the proximity placement group.
     * @return builder
     */
    inline def intent(args: Endofunction[com.pulumi.azurenative.compute.inputs.ProximityPlacementGroupPropertiesIntentArgs.Builder]):
        com.pulumi.azurenative.compute.ProximityPlacementGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ProximityPlacementGroupPropertiesIntentArgs.builder
      builder.intent(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.RestorePointArgs.Builder)
    /**
     * @param excludeDisks List of disk resource ids that the customer wishes to exclude from the restore point. If no disks are specified, all disks will be included.
     * @return builder
     */
    inline def excludeDisks(args: Endofunction[com.pulumi.azurenative.compute.inputs.ApiEntityReferenceArgs.Builder]*):
        com.pulumi.azurenative.compute.RestorePointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.ApiEntityReferenceArgs.builder
      builder.excludeDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceMetadata Gets the details of the VM captured at the time of the restore point creation.
     * @return builder
     */
    inline def sourceMetadata(args: Endofunction[com.pulumi.azurenative.compute.inputs.RestorePointSourceMetadataArgs.Builder]):
        com.pulumi.azurenative.compute.RestorePointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.RestorePointSourceMetadataArgs.builder
      builder.sourceMetadata(args(argsBuilder).build)

    /**
     * @param sourceRestorePoint Resource Id of the source restore point from which a copy needs to be created.
     * @return builder
     */
    inline def sourceRestorePoint(args: Endofunction[com.pulumi.azurenative.compute.inputs.ApiEntityReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.RestorePointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ApiEntityReferenceArgs.builder
      builder.sourceRestorePoint(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.RestorePointCollectionArgs.Builder)
    /**
     * @param source The properties of the source resource that this restore point collection is created from.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.compute.inputs.RestorePointCollectionSourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.compute.RestorePointCollectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.RestorePointCollectionSourcePropertiesArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.SnapshotArgs.Builder)
    /**
     * @param copyCompletionError Indicates the error details if the background copy of a resource created via the CopyStart operation fails.
     * @return builder
     */
    inline def copyCompletionError(args: Endofunction[com.pulumi.azurenative.compute.inputs.CopyCompletionErrorArgs.Builder]):
        com.pulumi.azurenative.compute.SnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.CopyCompletionErrorArgs.builder
      builder.copyCompletionError(args(argsBuilder).build)

    /**
     * @param creationData Disk source information. CreationData information cannot be changed after the disk has been created.
     * @return builder
     */
    inline def creationData(args: Endofunction[com.pulumi.azurenative.compute.inputs.CreationDataArgs.Builder]):
        com.pulumi.azurenative.compute.SnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.CreationDataArgs.builder
      builder.creationData(args(argsBuilder).build)

    /**
     * @param encryption Encryption property can be used to encrypt data at rest with customer managed keys or platform managed keys.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.compute.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.compute.SnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.EncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param encryptionSettingsCollection Encryption settings collection used be Azure Disk Encryption, can contain multiple encryption settings per disk or snapshot.
     * @return builder
     */
    inline def encryptionSettingsCollection(args: Endofunction[com.pulumi.azurenative.compute.inputs.EncryptionSettingsCollectionArgs.Builder]):
        com.pulumi.azurenative.compute.SnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.EncryptionSettingsCollectionArgs.builder
      builder.encryptionSettingsCollection(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location where the snapshot will be created. Extended location cannot be changed.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.compute.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.compute.SnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param purchasePlan Purchase plan information for the image from which the source disk for the snapshot was originally created.
     * @return builder
     */
    inline def purchasePlan(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiskPurchasePlanArgs.Builder]):
        com.pulumi.azurenative.compute.SnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiskPurchasePlanArgs.builder
      builder.purchasePlan(args(argsBuilder).build)

    /**
     * @param securityProfile Contains the security related information for the resource.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiskSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.compute.SnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiskSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param sku The snapshots sku name. Can be Standard_LRS, Premium_LRS, or Standard_ZRS. This is an optional parameter for incremental snapshot and the default behavior is the SKU will be set to the same sku as the previous snapshot
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.compute.inputs.SnapshotSkuArgs.Builder]):
        com.pulumi.azurenative.compute.SnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SnapshotSkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param supportedCapabilities List of supported capabilities for the image from which the source disk from the snapshot was originally created.
     * @return builder
     */
    inline def supportedCapabilities(args: Endofunction[com.pulumi.azurenative.compute.inputs.SupportedCapabilitiesArgs.Builder]):
        com.pulumi.azurenative.compute.SnapshotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SupportedCapabilitiesArgs.builder
      builder.supportedCapabilities(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.VirtualMachineArgs.Builder)
    /**
     * @param additionalCapabilities Specifies additional capabilities enabled or disabled on the virtual machine.
     * @return builder
     */
    inline def additionalCapabilities(args: Endofunction[com.pulumi.azurenative.compute.inputs.AdditionalCapabilitiesArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.AdditionalCapabilitiesArgs.builder
      builder.additionalCapabilities(args(argsBuilder).build)

    /**
     * @param applicationProfile Specifies the gallery applications that should be made available to the VM/VMSS.
     * @return builder
     */
    inline def applicationProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.ApplicationProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ApplicationProfileArgs.builder
      builder.applicationProfile(args(argsBuilder).build)

    /**
     * @param availabilitySet Specifies information about the availability set that the virtual machine should be assigned to. Virtual machines specified in the same availability set are allocated to different nodes to maximize availability. For more information about availability sets, see [Availability sets overview](https://docs.microsoft.com/azure/virtual-machines/availability-set-overview). For more information on Azure planned maintenance, see [Maintenance and updates for Virtual Machines in Azure](https://docs.microsoft.com/azure/virtual-machines/maintenance-and-updates). Currently, a VM can only be added to availability set at creation time. The availability set to which the VM is being added should be under the same resource group as the availability set resource. An existing VM cannot be added to an availability set. This property cannot exist along with a non-null properties.virtualMachineScaleSet reference.
     * @return builder
     */
    inline def availabilitySet(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.availabilitySet(args(argsBuilder).build)

    /**
     * @param billingProfile Specifies the billing related details of a Azure Spot virtual machine. Minimum api-version: 2019-03-01.
     * @return builder
     */
    inline def billingProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.BillingProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.BillingProfileArgs.builder
      builder.billingProfile(args(argsBuilder).build)

    /**
     * @param capacityReservation Specifies information about the capacity reservation that is used to allocate virtual machine. Minimum api-version: 2021-04-01.
     * @return builder
     */
    inline def capacityReservation(args: Endofunction[com.pulumi.azurenative.compute.inputs.CapacityReservationProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.CapacityReservationProfileArgs.builder
      builder.capacityReservation(args(argsBuilder).build)

    /**
     * @param diagnosticsProfile Specifies the boot diagnostic settings state. Minimum api-version: 2015-06-15.
     * @return builder
     */
    inline def diagnosticsProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiagnosticsProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiagnosticsProfileArgs.builder
      builder.diagnosticsProfile(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the Virtual Machine.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.compute.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param hardwareProfile Specifies the hardware settings for the virtual machine.
     * @return builder
     */
    inline def hardwareProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.HardwareProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.HardwareProfileArgs.builder
      builder.hardwareProfile(args(argsBuilder).build)

    /**
     * @param host Specifies information about the dedicated host that the virtual machine resides in. Minimum api-version: 2018-10-01.
     * @return builder
     */
    inline def host(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.host(args(argsBuilder).build)

    /**
     * @param hostGroup Specifies information about the dedicated host group that the virtual machine resides in. **Note:** User cannot specify both host and hostGroup properties. Minimum api-version: 2020-06-01.
     * @return builder
     */
    inline def hostGroup(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.hostGroup(args(argsBuilder).build)

    /**
     * @param identity The identity of the virtual machine, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineIdentityArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkProfile Specifies the network interfaces of the virtual machine.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param osProfile Specifies the operating system settings used while creating the virtual machine. Some of the settings cannot be changed once VM is provisioned.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.OSProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.OSProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param placement Placement section specifies the user-defined constraints for virtual machine hardware placement. This property cannot be changed once VM is provisioned. Minimum api-version: 2024-11-01.
     * @return builder
     */
    inline def placement(args: Endofunction[com.pulumi.azurenative.compute.inputs.PlacementArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.PlacementArgs.builder
      builder.placement(args(argsBuilder).build)

    /**
     * @param plan Specifies information about the marketplace image used to create the virtual machine. This element is only used for marketplace images. Before you can use a marketplace image from an API, you must enable the image for programmatic use.  In the Azure portal, find the marketplace image that you want to use and then click **Want to deploy programmatically, Get Started -&gt;**. Enter any required information and then click **Save**.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.compute.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param proximityPlacementGroup Specifies information about the proximity placement group that the virtual machine should be assigned to. Minimum api-version: 2018-04-01.
     * @return builder
     */
    inline def proximityPlacementGroup(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.proximityPlacementGroup(args(argsBuilder).build)

    /**
     * @param scheduledEventsPolicy Specifies Redeploy, Reboot and ScheduledEventsAdditionalPublishingTargets Scheduled Event related configurations for the virtual machine.
     * @return builder
     */
    inline def scheduledEventsPolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.ScheduledEventsPolicyArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ScheduledEventsPolicyArgs.builder
      builder.scheduledEventsPolicy(args(argsBuilder).build)

    /**
     * @param scheduledEventsProfile Specifies Scheduled Event related configurations.
     * @return builder
     */
    inline def scheduledEventsProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.ScheduledEventsProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ScheduledEventsProfileArgs.builder
      builder.scheduledEventsProfile(args(argsBuilder).build)

    /**
     * @param securityProfile Specifies the Security related profile settings for the virtual machine.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.SecurityProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param storageProfile Specifies the storage settings for the virtual machine disks.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

    /**
     * @param virtualMachineScaleSet Specifies information about the virtual machine scale set that the virtual machine should be assigned to. Virtual machines specified in the same virtual machine scale set are allocated to different nodes to maximize availability. Currently, a VM can only be added to virtual machine scale set at creation time. An existing VM cannot be added to a virtual machine scale set. This property cannot exist along with a non-null properties.availabilitySet reference. Minimum api\u2010version: 2019\u201003\u201001.
     * @return builder
     */
    inline def virtualMachineScaleSet(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.virtualMachineScaleSet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.VirtualMachineExtensionArgs.Builder)
    /**
     * @param instanceView The virtual machine extension instance view.
     * @return builder
     */
    inline def instanceView(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineExtensionInstanceViewArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineExtensionInstanceViewArgs.builder
      builder.instanceView(args(argsBuilder).build)

    /**
     * @param protectedSettingsFromKeyVault The extensions protected settings that are passed by reference, and consumed from key vault
     * @return builder
     */
    inline def protectedSettingsFromKeyVault(args: Endofunction[com.pulumi.azurenative.compute.inputs.KeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.KeyVaultSecretReferenceArgs.builder
      builder.protectedSettingsFromKeyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.VirtualMachineRunCommandByVirtualMachineArgs.Builder)
    /**
     * @param errorBlobManagedIdentity User-assigned managed identity that has access to errorBlobUri storage blob. Use an empty object in case of system-assigned identity. Make sure managed identity has been given access to blob&#39;s container with &#39;Storage Blob Data Contributor&#39; role assignment. In case of user-assigned identity, make sure you add it under VM&#39;s identity. For more info on managed identity and Run Command, refer https://aka.ms/ManagedIdentity and https://aka.ms/RunCommandManaged
     * @return builder
     */
    inline def errorBlobManagedIdentity(args: Endofunction[com.pulumi.azurenative.compute.inputs.RunCommandManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineRunCommandByVirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.RunCommandManagedIdentityArgs.builder
      builder.errorBlobManagedIdentity(args(argsBuilder).build)

    /**
     * @param outputBlobManagedIdentity User-assigned managed identity that has access to outputBlobUri storage blob. Use an empty object in case of system-assigned identity. Make sure managed identity has been given access to blob&#39;s container with &#39;Storage Blob Data Contributor&#39; role assignment. In case of user-assigned identity, make sure you add it under VM&#39;s identity. For more info on managed identity and Run Command, refer https://aka.ms/ManagedIdentity and https://aka.ms/RunCommandManaged
     * @return builder
     */
    inline def outputBlobManagedIdentity(args: Endofunction[com.pulumi.azurenative.compute.inputs.RunCommandManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineRunCommandByVirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.RunCommandManagedIdentityArgs.builder
      builder.outputBlobManagedIdentity(args(argsBuilder).build)

    /**
     * @param parameters The parameters used by the script.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.compute.inputs.RunCommandInputParameterArgs.Builder]*):
        com.pulumi.azurenative.compute.VirtualMachineRunCommandByVirtualMachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.RunCommandInputParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

    /**
     * @param protectedParameters The parameters used by the script.
     * @return builder
     */
    inline def protectedParameters(args: Endofunction[com.pulumi.azurenative.compute.inputs.RunCommandInputParameterArgs.Builder]*):
        com.pulumi.azurenative.compute.VirtualMachineRunCommandByVirtualMachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.RunCommandInputParameterArgs.builder
      builder.protectedParameters(args.map(_(argsBuilder).build)*)

    /**
     * @param source The source of the run command script.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineRunCommandScriptSourceArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineRunCommandByVirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineRunCommandScriptSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder)
    /**
     * @param additionalCapabilities Specifies additional capabilities enabled or disabled on the Virtual Machines in the Virtual Machine Scale Set. For instance: whether the Virtual Machines have the capability to support attaching managed data disks with UltraSSD_LRS storage account type.
     * @return builder
     */
    inline def additionalCapabilities(args: Endofunction[com.pulumi.azurenative.compute.inputs.AdditionalCapabilitiesArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.AdditionalCapabilitiesArgs.builder
      builder.additionalCapabilities(args(argsBuilder).build)

    /**
     * @param automaticRepairsPolicy Policy for automatic repairs.
     * @return builder
     */
    inline def automaticRepairsPolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.AutomaticRepairsPolicyArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.AutomaticRepairsPolicyArgs.builder
      builder.automaticRepairsPolicy(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location of the Virtual Machine Scale Set.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.compute.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param hostGroup Specifies information about the dedicated host group that the virtual machine scale set resides in. Minimum api-version: 2020-06-01.
     * @return builder
     */
    inline def hostGroup(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.hostGroup(args(argsBuilder).build)

    /**
     * @param identity The identity of the virtual machine scale set, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetIdentityArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param plan Specifies information about the marketplace image used to create the virtual machine. This element is only used for marketplace images. Before you can use a marketplace image from an API, you must enable the image for programmatic use.  In the Azure portal, find the marketplace image that you want to use and then click **Want to deploy programmatically, Get Started -&gt;**. Enter any required information and then click **Save**.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.compute.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param priorityMixPolicy Specifies the desired targets for mixing Spot and Regular priority VMs within the same VMSS Flex instance.
     * @return builder
     */
    inline def priorityMixPolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.PriorityMixPolicyArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.PriorityMixPolicyArgs.builder
      builder.priorityMixPolicy(args(argsBuilder).build)

    /**
     * @param proximityPlacementGroup Specifies information about the proximity placement group that the virtual machine scale set should be assigned to. Minimum api-version: 2018-04-01.
     * @return builder
     */
    inline def proximityPlacementGroup(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.proximityPlacementGroup(args(argsBuilder).build)

    /**
     * @param resiliencyPolicy Policy for Resiliency
     * @return builder
     */
    inline def resiliencyPolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.ResiliencyPolicyArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ResiliencyPolicyArgs.builder
      builder.resiliencyPolicy(args(argsBuilder).build)

    /**
     * @param scaleInPolicy Specifies the policies applied when scaling in Virtual Machines in the Virtual Machine Scale Set.
     * @return builder
     */
    inline def scaleInPolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.ScaleInPolicyArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ScaleInPolicyArgs.builder
      builder.scaleInPolicy(args(argsBuilder).build)

    /**
     * @param scheduledEventsPolicy The ScheduledEventsPolicy.
     * @return builder
     */
    inline def scheduledEventsPolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.ScheduledEventsPolicyArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ScheduledEventsPolicyArgs.builder
      builder.scheduledEventsPolicy(args(argsBuilder).build)

    /**
     * @param sku The virtual machine scale set sku.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.compute.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param skuProfile Specifies the sku profile for the virtual machine scale set.
     * @return builder
     */
    inline def skuProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.SkuProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SkuProfileArgs.builder
      builder.skuProfile(args(argsBuilder).build)

    /**
     * @param spotRestorePolicy Specifies the Spot Restore properties for the virtual machine scale set.
     * @return builder
     */
    inline def spotRestorePolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.SpotRestorePolicyArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SpotRestorePolicyArgs.builder
      builder.spotRestorePolicy(args(argsBuilder).build)

    /**
     * @param upgradePolicy The upgrade policy.
     * @return builder
     */
    inline def upgradePolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.UpgradePolicyArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.UpgradePolicyArgs.builder
      builder.upgradePolicy(args(argsBuilder).build)

    /**
     * @param virtualMachineProfile The virtual machine profile.
     * @return builder
     */
    inline def virtualMachineProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.builder
      builder.virtualMachineProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.VirtualMachineScaleSetExtensionArgs.Builder)
    /**
     * @param protectedSettingsFromKeyVault The extensions protected settings that are passed by reference, and consumed from key vault
     * @return builder
     */
    inline def protectedSettingsFromKeyVault(args: Endofunction[com.pulumi.azurenative.compute.inputs.KeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.KeyVaultSecretReferenceArgs.builder
      builder.protectedSettingsFromKeyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.VirtualMachineScaleSetVMArgs.Builder)
    /**
     * @param additionalCapabilities Specifies additional capabilities enabled or disabled on the virtual machine in the scale set. For instance: whether the virtual machine has the capability to support attaching managed data disks with UltraSSD_LRS storage account type.
     * @return builder
     */
    inline def additionalCapabilities(args: Endofunction[com.pulumi.azurenative.compute.inputs.AdditionalCapabilitiesArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.AdditionalCapabilitiesArgs.builder
      builder.additionalCapabilities(args(argsBuilder).build)

    /**
     * @param availabilitySet Specifies information about the availability set that the virtual machine should be assigned to. Virtual machines specified in the same availability set are allocated to different nodes to maximize availability. For more information about availability sets, see [Availability sets overview](https://docs.microsoft.com/azure/virtual-machines/availability-set-overview). For more information on Azure planned maintenance, see [Maintenance and updates for Virtual Machines in Azure](https://docs.microsoft.com/azure/virtual-machines/maintenance-and-updates). Currently, a VM can only be added to availability set at creation time. An existing VM cannot be added to an availability set.
     * @return builder
     */
    inline def availabilitySet(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.availabilitySet(args(argsBuilder).build)

    /**
     * @param diagnosticsProfile Specifies the boot diagnostic settings state. Minimum api-version: 2015-06-15.
     * @return builder
     */
    inline def diagnosticsProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiagnosticsProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiagnosticsProfileArgs.builder
      builder.diagnosticsProfile(args(argsBuilder).build)

    /**
     * @param hardwareProfile Specifies the hardware settings for the virtual machine.
     * @return builder
     */
    inline def hardwareProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.HardwareProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.HardwareProfileArgs.builder
      builder.hardwareProfile(args(argsBuilder).build)

    /**
     * @param identity The identity of the virtual machine, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineIdentityArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkProfile Specifies the network interfaces of the virtual machine.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param networkProfileConfiguration Specifies the network profile configuration of the virtual machine.
     * @return builder
     */
    inline def networkProfileConfiguration(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMNetworkProfileConfigurationArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMNetworkProfileConfigurationArgs.builder
      builder.networkProfileConfiguration(args(argsBuilder).build)

    /**
     * @param osProfile Specifies the operating system settings for the virtual machine.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.OSProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.OSProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param plan Specifies information about the marketplace image used to create the virtual machine. This element is only used for marketplace images. Before you can use a marketplace image from an API, you must enable the image for programmatic use.  In the Azure portal, find the marketplace image that you want to use and then click **Want to deploy programmatically, Get Started -&gt;**. Enter any required information and then click **Save**.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.compute.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param protectionPolicy Specifies the protection policy of the virtual machine.
     * @return builder
     */
    inline def protectionPolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProtectionPolicyArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProtectionPolicyArgs.builder
      builder.protectionPolicy(args(argsBuilder).build)

    /**
     * @param securityProfile Specifies the Security related profile settings for the virtual machine.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.SecurityProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param storageProfile Specifies the storage settings for the virtual machine disks.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.VirtualMachineScaleSetVMExtensionArgs.Builder)
    /**
     * @param instanceView The virtual machine extension instance view.
     * @return builder
     */
    inline def instanceView(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineExtensionInstanceViewArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineExtensionInstanceViewArgs.builder
      builder.instanceView(args(argsBuilder).build)

    /**
     * @param protectedSettingsFromKeyVault The extensions protected settings that are passed by reference, and consumed from key vault
     * @return builder
     */
    inline def protectedSettingsFromKeyVault(args: Endofunction[com.pulumi.azurenative.compute.inputs.KeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.KeyVaultSecretReferenceArgs.builder
      builder.protectedSettingsFromKeyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.VirtualMachineScaleSetVMRunCommandArgs.Builder)
    /**
     * @param errorBlobManagedIdentity User-assigned managed identity that has access to errorBlobUri storage blob. Use an empty object in case of system-assigned identity. Make sure managed identity has been given access to blob&#39;s container with &#39;Storage Blob Data Contributor&#39; role assignment. In case of user-assigned identity, make sure you add it under VM&#39;s identity. For more info on managed identity and Run Command, refer https://aka.ms/ManagedIdentity and https://aka.ms/RunCommandManaged
     * @return builder
     */
    inline def errorBlobManagedIdentity(args: Endofunction[com.pulumi.azurenative.compute.inputs.RunCommandManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMRunCommandArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.RunCommandManagedIdentityArgs.builder
      builder.errorBlobManagedIdentity(args(argsBuilder).build)

    /**
     * @param outputBlobManagedIdentity User-assigned managed identity that has access to outputBlobUri storage blob. Use an empty object in case of system-assigned identity. Make sure managed identity has been given access to blob&#39;s container with &#39;Storage Blob Data Contributor&#39; role assignment. In case of user-assigned identity, make sure you add it under VM&#39;s identity. For more info on managed identity and Run Command, refer https://aka.ms/ManagedIdentity and https://aka.ms/RunCommandManaged
     * @return builder
     */
    inline def outputBlobManagedIdentity(args: Endofunction[com.pulumi.azurenative.compute.inputs.RunCommandManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMRunCommandArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.RunCommandManagedIdentityArgs.builder
      builder.outputBlobManagedIdentity(args(argsBuilder).build)

    /**
     * @param parameters The parameters used by the script.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.compute.inputs.RunCommandInputParameterArgs.Builder]*):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMRunCommandArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.RunCommandInputParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

    /**
     * @param protectedParameters The parameters used by the script.
     * @return builder
     */
    inline def protectedParameters(args: Endofunction[com.pulumi.azurenative.compute.inputs.RunCommandInputParameterArgs.Builder]*):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMRunCommandArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.RunCommandInputParameterArgs.builder
      builder.protectedParameters(args.map(_(argsBuilder).build)*)

    /**
     * @param source The source of the run command script.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineRunCommandScriptSourceArgs.Builder]):
        com.pulumi.azurenative.compute.VirtualMachineScaleSetVMRunCommandArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineRunCommandScriptSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.AccessControlRulesArgs.Builder)
    /**
     * @param identities A list of identities.
     * @return builder
     */
    inline def identities(args: Endofunction[com.pulumi.azurenative.compute.inputs.AccessControlRulesIdentityArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.AccessControlRulesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.AccessControlRulesIdentityArgs.builder
      builder.identities(args.map(_(argsBuilder).build)*)

    /**
     * @param privileges A list of privileges.
     * @return builder
     */
    inline def privileges(args: Endofunction[com.pulumi.azurenative.compute.inputs.AccessControlRulesPrivilegeArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.AccessControlRulesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.AccessControlRulesPrivilegeArgs.builder
      builder.privileges(args.map(_(argsBuilder).build)*)

    /**
     * @param roleAssignments A list of role assignments.
     * @return builder
     */
    inline def roleAssignments(args: Endofunction[com.pulumi.azurenative.compute.inputs.AccessControlRulesRoleAssignmentArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.AccessControlRulesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.AccessControlRulesRoleAssignmentArgs.builder
      builder.roleAssignments(args.map(_(argsBuilder).build)*)

    /**
     * @param roles A list of roles.
     * @return builder
     */
    inline def roles(args: Endofunction[com.pulumi.azurenative.compute.inputs.AccessControlRulesRoleArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.AccessControlRulesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.AccessControlRulesRoleArgs.builder
      builder.roles(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.ApplicationProfileArgs.Builder)
    /**
     * @param galleryApplications Specifies the gallery applications that should be made available to the VM/VMSS
     * @return builder
     */
    inline def galleryApplications(args: Endofunction[com.pulumi.azurenative.compute.inputs.VMGalleryApplicationArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.ApplicationProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.VMGalleryApplicationArgs.builder
      builder.galleryApplications(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.CapacityReservationProfileArgs.Builder)
    /**
     * @param capacityReservationGroup Specifies the capacity reservation group resource id that should be used for allocating the virtual machine or scaleset vm instances provided enough capacity has been reserved. Please refer to https://aka.ms/CapacityReservation for more details.
     * @return builder
     */
    inline def capacityReservationGroup(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.CapacityReservationProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.capacityReservationGroup(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.CreationDataArgs.Builder)
    /**
     * @param galleryImageReference Required if creating from a Gallery Image. The id/sharedGalleryImageId/communityGalleryImageId of the ImageDiskReference will be the ARM id of the shared galley image version from which to create a disk.
     * @return builder
     */
    inline def galleryImageReference(args: Endofunction[com.pulumi.azurenative.compute.inputs.ImageDiskReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.CreationDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ImageDiskReferenceArgs.builder
      builder.galleryImageReference(args(argsBuilder).build)

    /**
     * @param imageReference Disk source information for PIR or user images.
     * @return builder
     */
    inline def imageReference(args: Endofunction[com.pulumi.azurenative.compute.inputs.ImageDiskReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.CreationDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ImageDiskReferenceArgs.builder
      builder.imageReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.DataDiskArgs.Builder)
    /**
     * @param image The source user image virtual hard disk. The virtual hard disk will be copied before being attached to the virtual machine. If SourceImage is provided, the destination virtual hard drive must not exist.
     * @return builder
     */
    inline def image(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualHardDiskArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.DataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualHardDiskArgs.builder
      builder.image(args(argsBuilder).build)

    /**
     * @param managedDisk The managed disk parameters.
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.compute.inputs.ManagedDiskParametersArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.DataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ManagedDiskParametersArgs.builder
      builder.managedDisk(args(argsBuilder).build)

    /**
     * @param sourceResource The source resource identifier. It can be a snapshot, or disk restore point from which to create a disk.
     * @return builder
     */
    inline def sourceResource(args: Endofunction[com.pulumi.azurenative.compute.inputs.ApiEntityReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.DataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ApiEntityReferenceArgs.builder
      builder.sourceResource(args(argsBuilder).build)

    /**
     * @param vhd The virtual hard disk.
     * @return builder
     */
    inline def vhd(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualHardDiskArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.DataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualHardDiskArgs.builder
      builder.vhd(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.DiagnosticsProfileArgs.Builder)
    /**
     * @param bootDiagnostics Boot Diagnostics is a debugging feature which allows you to view Console Output and Screenshot to diagnose VM status. **NOTE**: If storageUri is being specified then ensure that the storage account is in the same region and subscription as the VM. You can easily view the output of your console log. Azure also enables you to see a screenshot of the VM from the hypervisor.
     * @return builder
     */
    inline def bootDiagnostics(args: Endofunction[com.pulumi.azurenative.compute.inputs.BootDiagnosticsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.DiagnosticsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.BootDiagnosticsArgs.builder
      builder.bootDiagnostics(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.DiskEncryptionSettingsArgs.Builder)
    /**
     * @param diskEncryptionKey Specifies the location of the disk encryption key, which is a Key Vault Secret.
     * @return builder
     */
    inline def diskEncryptionKey(args: Endofunction[com.pulumi.azurenative.compute.inputs.KeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.DiskEncryptionSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.KeyVaultSecretReferenceArgs.builder
      builder.diskEncryptionKey(args(argsBuilder).build)

    /**
     * @param keyEncryptionKey Specifies the location of the key encryption key in Key Vault.
     * @return builder
     */
    inline def keyEncryptionKey(args: Endofunction[com.pulumi.azurenative.compute.inputs.KeyVaultKeyReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.DiskEncryptionSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.KeyVaultKeyReferenceArgs.builder
      builder.keyEncryptionKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.DiskRestorePointAttributesArgs.Builder)
    /**
     * @param encryption Encryption at rest settings for disk restore point. It is an optional property that can be specified in the input while creating a restore point.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.compute.inputs.RestorePointEncryptionArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.DiskRestorePointAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.RestorePointEncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param sourceDiskRestorePoint Resource Id of the source disk restore point.
     * @return builder
     */
    inline def sourceDiskRestorePoint(args: Endofunction[com.pulumi.azurenative.compute.inputs.ApiEntityReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.DiskRestorePointAttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ApiEntityReferenceArgs.builder
      builder.sourceDiskRestorePoint(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.EncryptionImagesArgs.Builder)
    /**
     * @param dataDiskImages A list of encryption specifications for data disk images.
     * @return builder
     */
    inline def dataDiskImages(args: Endofunction[com.pulumi.azurenative.compute.inputs.DataDiskImageEncryptionArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.EncryptionImagesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.DataDiskImageEncryptionArgs.builder
      builder.dataDiskImages(args.map(_(argsBuilder).build)*)

    /**
     * @param osDiskImage Contains encryption settings for an OS disk image.
     * @return builder
     */
    inline def osDiskImage(args: Endofunction[com.pulumi.azurenative.compute.inputs.OSDiskImageEncryptionArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.EncryptionImagesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.OSDiskImageEncryptionArgs.builder
      builder.osDiskImage(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.EncryptionSettingsCollectionArgs.Builder)
    /**
     * @param encryptionSettings A collection of encryption settings, one for each disk volume.
     * @return builder
     */
    inline def encryptionSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.EncryptionSettingsElementArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.EncryptionSettingsCollectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.EncryptionSettingsElementArgs.builder
      builder.encryptionSettings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.EncryptionSettingsElementArgs.Builder)
    /**
     * @param diskEncryptionKey Key Vault Secret Url and vault id of the disk encryption key
     * @return builder
     */
    inline def diskEncryptionKey(args: Endofunction[com.pulumi.azurenative.compute.inputs.KeyVaultAndSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.EncryptionSettingsElementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.KeyVaultAndSecretReferenceArgs.builder
      builder.diskEncryptionKey(args(argsBuilder).build)

    /**
     * @param keyEncryptionKey Key Vault Key Url and vault id of the key encryption key. KeyEncryptionKey is optional and when provided is used to unwrap the disk encryption key.
     * @return builder
     */
    inline def keyEncryptionKey(args: Endofunction[com.pulumi.azurenative.compute.inputs.KeyVaultAndKeyReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.EncryptionSettingsElementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.KeyVaultAndKeyReferenceArgs.builder
      builder.keyEncryptionKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.GalleryApplicationCustomActionArgs.Builder)
    /**
     * @param parameters The parameters that this custom action uses
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryApplicationCustomActionParameterArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.GalleryApplicationCustomActionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryApplicationCustomActionParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.GalleryApplicationVersionPublishingProfileArgs.Builder)
    /**
     * @param customActions A list of custom actions that can be performed with this Gallery Application Version.
     * @return builder
     */
    inline def customActions(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryApplicationCustomActionArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.GalleryApplicationVersionPublishingProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryApplicationCustomActionArgs.builder
      builder.customActions(args.map(_(argsBuilder).build)*)

    inline def manageActions(args: Endofunction[com.pulumi.azurenative.compute.inputs.UserArtifactManageArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.GalleryApplicationVersionPublishingProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.UserArtifactManageArgs.builder
      builder.manageActions(args(argsBuilder).build)

    /**
     * @param settings Additional settings for the VM app that contains the target package and config file name when it is deployed to target VM or VM scale set.
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.compute.inputs.UserArtifactSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.GalleryApplicationVersionPublishingProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.UserArtifactSettingsArgs.builder
      builder.settings(args(argsBuilder).build)

    /**
     * @param source The source image from which the Image Version is going to be created.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.compute.inputs.UserArtifactSourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.GalleryApplicationVersionPublishingProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.UserArtifactSourceArgs.builder
      builder.source(args(argsBuilder).build)

    /**
     * @param targetExtendedLocations The target extended locations where the Image Version is going to be replicated to. This property is updatable.
     * @return builder
     */
    inline def targetExtendedLocations(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryTargetExtendedLocationArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.GalleryApplicationVersionPublishingProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryTargetExtendedLocationArgs.builder
      builder.targetExtendedLocations(args.map(_(argsBuilder).build)*)

    /**
     * @param targetRegions The target regions where the Image Version is going to be replicated to. This property is updatable.
     * @return builder
     */
    inline def targetRegions(args: Endofunction[com.pulumi.azurenative.compute.inputs.TargetRegionArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.GalleryApplicationVersionPublishingProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.TargetRegionArgs.builder
      builder.targetRegions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.GalleryDataDiskImageArgs.Builder)
    /**
     * @param source The source for the disk image.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryDiskImageSourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.GalleryDataDiskImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryDiskImageSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.GalleryImageVersionPublishingProfileArgs.Builder)
    /**
     * @param targetExtendedLocations The target extended locations where the Image Version is going to be replicated to. This property is updatable.
     * @return builder
     */
    inline def targetExtendedLocations(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryTargetExtendedLocationArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.GalleryImageVersionPublishingProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryTargetExtendedLocationArgs.builder
      builder.targetExtendedLocations(args.map(_(argsBuilder).build)*)

    /**
     * @param targetRegions The target regions where the Image Version is going to be replicated to. This property is updatable.
     * @return builder
     */
    inline def targetRegions(args: Endofunction[com.pulumi.azurenative.compute.inputs.TargetRegionArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.GalleryImageVersionPublishingProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.TargetRegionArgs.builder
      builder.targetRegions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.GalleryImageVersionStorageProfileArgs.Builder)
    /**
     * @param dataDiskImages A list of data disk images.
     * @return builder
     */
    inline def dataDiskImages(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryDataDiskImageArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.GalleryImageVersionStorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryDataDiskImageArgs.builder
      builder.dataDiskImages(args.map(_(argsBuilder).build)*)

    /**
     * @param osDiskImage This is the OS disk image.
     * @return builder
     */
    inline def osDiskImage(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryOSDiskImageArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.GalleryImageVersionStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryOSDiskImageArgs.builder
      builder.osDiskImage(args(argsBuilder).build)

    /**
     * @param source The source of the gallery artifact version.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryArtifactVersionFullSourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.GalleryImageVersionStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryArtifactVersionFullSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.GalleryImageVersionUefiSettingsArgs.Builder)
    /**
     * @param additionalSignatures Additional UEFI key signatures that will be added to the image in addition to the signature templates
     * @return builder
     */
    inline def additionalSignatures(args: Endofunction[com.pulumi.azurenative.compute.inputs.UefiKeySignaturesArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.GalleryImageVersionUefiSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.UefiKeySignaturesArgs.builder
      builder.additionalSignatures(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.GalleryOSDiskImageArgs.Builder)
    /**
     * @param source The source for the disk image.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryDiskImageSourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.GalleryOSDiskImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryDiskImageSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.GalleryScriptVersionPropertiesArgs.Builder)
    /**
     * @param publishingProfile The publishing profile of a gallery image version.
     * @return builder
     */
    inline def publishingProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryScriptVersionPublishingProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.GalleryScriptVersionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryScriptVersionPublishingProfileArgs.builder
      builder.publishingProfile(args(argsBuilder).build)

    /**
     * @param safetyProfile The safety profile of the Gallery Script Version.
     * @return builder
     */
    inline def safetyProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryScriptVersionSafetyProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.GalleryScriptVersionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryScriptVersionSafetyProfileArgs.builder
      builder.safetyProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.GalleryScriptVersionPublishingProfileArgs.Builder)
    /**
     * @param source The source script from which the Script Version is going to be created.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.compute.inputs.ScriptSourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.GalleryScriptVersionPublishingProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ScriptSourceArgs.builder
      builder.source(args(argsBuilder).build)

    /**
     * @param targetExtendedLocations The target extended locations where the Image Version is going to be replicated to. This property is updatable.
     * @return builder
     */
    inline def targetExtendedLocations(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryTargetExtendedLocationArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.GalleryScriptVersionPublishingProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryTargetExtendedLocationArgs.builder
      builder.targetExtendedLocations(args.map(_(argsBuilder).build)*)

    /**
     * @param targetRegions The target regions where the Image Version is going to be replicated to. This property is updatable.
     * @return builder
     */
    inline def targetRegions(args: Endofunction[com.pulumi.azurenative.compute.inputs.TargetRegionArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.GalleryScriptVersionPublishingProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.TargetRegionArgs.builder
      builder.targetRegions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.GalleryTargetExtendedLocationArgs.Builder)
    /**
     * @param encryption Optional. Allows users to provide customer managed keys for encrypting the OS and data disks in the gallery artifact.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.compute.inputs.EncryptionImagesArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.GalleryTargetExtendedLocationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.EncryptionImagesArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param extendedLocation The name of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.GalleryTargetExtendedLocationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.HardwareProfileArgs.Builder)
    /**
     * @param vmSizeProperties Specifies the properties for customizing the size of the virtual machine. Minimum api-version: 2021-07-01. This feature is still in preview mode and is not supported for VirtualMachineScaleSet. Please follow the instructions in [VM Customization](https://aka.ms/vmcustomization) for more details.
     * @return builder
     */
    inline def vmSizeProperties(args: Endofunction[com.pulumi.azurenative.compute.inputs.VMSizePropertiesArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.HardwareProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VMSizePropertiesArgs.builder
      builder.vmSizeProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.ImageDataDiskArgs.Builder)
    /**
     * @param diskEncryptionSet Specifies the customer managed disk encryption set resource id for the managed image disk.
     * @return builder
     */
    inline def diskEncryptionSet(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiskEncryptionSetParametersArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ImageDataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiskEncryptionSetParametersArgs.builder
      builder.diskEncryptionSet(args(argsBuilder).build)

    /**
     * @param managedDisk The managedDisk.
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ImageDataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.managedDisk(args(argsBuilder).build)

    /**
     * @param snapshot The snapshot.
     * @return builder
     */
    inline def snapshot(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ImageDataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.snapshot(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.ImageOSDiskArgs.Builder)
    /**
     * @param diskEncryptionSet Specifies the customer managed disk encryption set resource id for the managed image disk.
     * @return builder
     */
    inline def diskEncryptionSet(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiskEncryptionSetParametersArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ImageOSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiskEncryptionSetParametersArgs.builder
      builder.diskEncryptionSet(args(argsBuilder).build)

    /**
     * @param managedDisk The managedDisk.
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ImageOSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.managedDisk(args(argsBuilder).build)

    /**
     * @param snapshot The snapshot.
     * @return builder
     */
    inline def snapshot(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ImageOSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.snapshot(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.ImageStorageProfileArgs.Builder)
    /**
     * @param dataDisks Specifies the parameters that are used to add a data disk to a virtual machine. &lt;br&gt;&lt;br&gt; For more information about disks, see [About disks and VHDs for Azure virtual machines](https://docs.microsoft.com/azure/virtual-machines/managed-disks-overview).
     * @return builder
     */
    inline def dataDisks(args: Endofunction[com.pulumi.azurenative.compute.inputs.ImageDataDiskArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.ImageStorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.ImageDataDiskArgs.builder
      builder.dataDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param osDisk Specifies information about the operating system disk used by the virtual machine. &lt;br&gt;&lt;br&gt; For more information about disks, see [About disks and VHDs for Azure virtual machines](https://docs.microsoft.com/azure/virtual-machines/managed-disks-overview).
     * @return builder
     */
    inline def osDisk(args: Endofunction[com.pulumi.azurenative.compute.inputs.ImageOSDiskArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ImageStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ImageOSDiskArgs.builder
      builder.osDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.ImageVersionSecurityProfileArgs.Builder)
    /**
     * @param uefiSettings Contains UEFI settings for the image version.
     * @return builder
     */
    inline def uefiSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryImageVersionUefiSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ImageVersionSecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryImageVersionUefiSettingsArgs.builder
      builder.uefiSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.KeyForDiskEncryptionSetArgs.Builder)
    /**
     * @param sourceVault Resource id of the KeyVault containing the key or secret. This property is optional and cannot be used if the KeyVault subscription is not the same as the Disk Encryption Set subscription.
     * @return builder
     */
    inline def sourceVault(args: Endofunction[com.pulumi.azurenative.compute.inputs.SourceVaultArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.KeyForDiskEncryptionSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SourceVaultArgs.builder
      builder.sourceVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.KeyVaultAndKeyReferenceArgs.Builder)
    /**
     * @param sourceVault Resource id of the KeyVault containing the key or secret
     * @return builder
     */
    inline def sourceVault(args: Endofunction[com.pulumi.azurenative.compute.inputs.SourceVaultArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.KeyVaultAndKeyReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SourceVaultArgs.builder
      builder.sourceVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.KeyVaultAndSecretReferenceArgs.Builder)
    /**
     * @param sourceVault Resource id of the KeyVault containing the key or secret
     * @return builder
     */
    inline def sourceVault(args: Endofunction[com.pulumi.azurenative.compute.inputs.SourceVaultArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.KeyVaultAndSecretReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SourceVaultArgs.builder
      builder.sourceVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.KeyVaultKeyReferenceArgs.Builder)
    /**
     * @param sourceVault The relative URL of the Key Vault containing the key.
     * @return builder
     */
    inline def sourceVault(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.KeyVaultKeyReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.sourceVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.KeyVaultSecretReferenceArgs.Builder)
    /**
     * @param sourceVault The relative URL of the Key Vault containing the secret.
     * @return builder
     */
    inline def sourceVault(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.KeyVaultSecretReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.sourceVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.LinuxConfigurationArgs.Builder)
    /**
     * @param patchSettings [Preview Feature] Specifies settings related to VM Guest Patching on Linux.
     * @return builder
     */
    inline def patchSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.LinuxPatchSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.LinuxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.LinuxPatchSettingsArgs.builder
      builder.patchSettings(args(argsBuilder).build)

    /**
     * @param ssh Specifies the ssh key configuration for a Linux OS.
     * @return builder
     */
    inline def ssh(args: Endofunction[com.pulumi.azurenative.compute.inputs.SshConfigurationArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.LinuxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SshConfigurationArgs.builder
      builder.ssh(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.LinuxPatchSettingsArgs.Builder)
    /**
     * @param automaticByPlatformSettings Specifies additional settings for patch mode AutomaticByPlatform in VM Guest Patching on Linux.
     * @return builder
     */
    inline def automaticByPlatformSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.LinuxVMGuestPatchAutomaticByPlatformSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.LinuxPatchSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.LinuxVMGuestPatchAutomaticByPlatformSettingsArgs.builder
      builder.automaticByPlatformSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.ManagedDiskParametersArgs.Builder)
    /**
     * @param diskEncryptionSet Specifies the customer managed disk encryption set resource id for the managed disk.
     * @return builder
     */
    inline def diskEncryptionSet(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiskEncryptionSetParametersArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ManagedDiskParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiskEncryptionSetParametersArgs.builder
      builder.diskEncryptionSet(args(argsBuilder).build)

    /**
     * @param securityProfile Specifies the security profile for the managed disk.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.VMDiskSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ManagedDiskParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VMDiskSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.NetworkProfileArgs.Builder)
    /**
     * @param networkInterfaceConfigurations Specifies the networking configurations that will be used to create the virtual machine networking resources.
     * @return builder
     */
    inline def networkInterfaceConfigurations(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceConfigurationArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.NetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceConfigurationArgs.builder
      builder.networkInterfaceConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param networkInterfaces Specifies the list of resource Ids for the network interfaces associated with the virtual machine.
     * @return builder
     */
    inline def networkInterfaces(args: Endofunction[com.pulumi.azurenative.compute.inputs.NetworkInterfaceReferenceArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.NetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.NetworkInterfaceReferenceArgs.builder
      builder.networkInterfaces(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.OSDiskArgs.Builder)
    /**
     * @param diffDiskSettings Specifies the ephemeral Disk Settings for the operating system disk used by the virtual machine.
     * @return builder
     */
    inline def diffDiskSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiffDiskSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.OSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiffDiskSettingsArgs.builder
      builder.diffDiskSettings(args(argsBuilder).build)

    /**
     * @param encryptionSettings Specifies the encryption settings for the OS Disk. Minimum api-version: 2015-06-15.
     * @return builder
     */
    inline def encryptionSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiskEncryptionSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.OSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiskEncryptionSettingsArgs.builder
      builder.encryptionSettings(args(argsBuilder).build)

    /**
     * @param image The source user image virtual hard disk. The virtual hard disk will be copied before being attached to the virtual machine. If SourceImage is provided, the destination virtual hard drive must not exist.
     * @return builder
     */
    inline def image(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualHardDiskArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.OSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualHardDiskArgs.builder
      builder.image(args(argsBuilder).build)

    /**
     * @param managedDisk The managed disk parameters.
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.compute.inputs.ManagedDiskParametersArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.OSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ManagedDiskParametersArgs.builder
      builder.managedDisk(args(argsBuilder).build)

    /**
     * @param vhd The virtual hard disk.
     * @return builder
     */
    inline def vhd(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualHardDiskArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.OSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualHardDiskArgs.builder
      builder.vhd(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.OSDiskImageEncryptionArgs.Builder)
    /**
     * @param securityProfile This property specifies the security profile of an OS disk image.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.OSDiskImageSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.OSDiskImageEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.OSDiskImageSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.OSProfileArgs.Builder)
    /**
     * @param linuxConfiguration Specifies the Linux operating system settings on the virtual machine. For a list of supported Linux distributions, see [Linux on Azure-Endorsed Distributions](https://docs.microsoft.com/azure/virtual-machines/linux/endorsed-distros).
     * @return builder
     */
    inline def linuxConfiguration(args: Endofunction[com.pulumi.azurenative.compute.inputs.LinuxConfigurationArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.OSProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.LinuxConfigurationArgs.builder
      builder.linuxConfiguration(args(argsBuilder).build)

    /**
     * @param secrets Specifies set of certificates that should be installed onto the virtual machine. To install certificates on a virtual machine it is recommended to use the [Azure Key Vault virtual machine extension for Linux](https://docs.microsoft.com/azure/virtual-machines/extensions/key-vault-linux) or the [Azure Key Vault virtual machine extension for Windows](https://docs.microsoft.com/azure/virtual-machines/extensions/key-vault-windows).
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.compute.inputs.VaultSecretGroupArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.OSProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.VaultSecretGroupArgs.builder
      builder.secrets(args.map(_(argsBuilder).build)*)

    /**
     * @param windowsConfiguration Specifies Windows operating system settings on the virtual machine.
     * @return builder
     */
    inline def windowsConfiguration(args: Endofunction[com.pulumi.azurenative.compute.inputs.WindowsConfigurationArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.OSProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.WindowsConfigurationArgs.builder
      builder.windowsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.PatchSettingsArgs.Builder)
    /**
     * @param automaticByPlatformSettings Specifies additional settings for patch mode AutomaticByPlatform in VM Guest Patching on Windows.
     * @return builder
     */
    inline def automaticByPlatformSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.WindowsVMGuestPatchAutomaticByPlatformSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.PatchSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.WindowsVMGuestPatchAutomaticByPlatformSettingsArgs.builder
      builder.automaticByPlatformSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.ProxyAgentSettingsArgs.Builder)
    /**
     * @param imds Specifies the IMDS endpoint settings while creating the virtual machine or virtual machine scale set. Minimum api-version: 2024-03-01.
     * @return builder
     */
    inline def imds(args: Endofunction[com.pulumi.azurenative.compute.inputs.HostEndpointSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ProxyAgentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.HostEndpointSettingsArgs.builder
      builder.imds(args(argsBuilder).build)

    /**
     * @param wireServer Specifies the Wire Server endpoint settings while creating the virtual machine or virtual machine scale set. Minimum api-version: 2024-03-01.
     * @return builder
     */
    inline def wireServer(args: Endofunction[com.pulumi.azurenative.compute.inputs.HostEndpointSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ProxyAgentSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.HostEndpointSettingsArgs.builder
      builder.wireServer(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.RecommendedMachineConfigurationArgs.Builder)
    /**
     * @param memory Describes the resource range.
     * @return builder
     */
    inline def memory(args: Endofunction[com.pulumi.azurenative.compute.inputs.ResourceRangeArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.RecommendedMachineConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ResourceRangeArgs.builder
      builder.memory(args(argsBuilder).build)

    /**
     * @param vCPUs Describes the resource range.
     * @return builder
     */
    inline def vCPUs(args: Endofunction[com.pulumi.azurenative.compute.inputs.ResourceRangeArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.RecommendedMachineConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ResourceRangeArgs.builder
      builder.vCPUs(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.ResiliencyPolicyArgs.Builder)
    /**
     * @param automaticZoneRebalancingPolicy The configuration parameters used while performing automatic AZ balancing.
     * @return builder
     */
    inline def automaticZoneRebalancingPolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.AutomaticZoneRebalancingPolicyArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ResiliencyPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.AutomaticZoneRebalancingPolicyArgs.builder
      builder.automaticZoneRebalancingPolicy(args(argsBuilder).build)

    /**
     * @param resilientVMCreationPolicy The configuration parameters used while performing resilient VM creation.
     * @return builder
     */
    inline def resilientVMCreationPolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.ResilientVMCreationPolicyArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ResiliencyPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ResilientVMCreationPolicyArgs.builder
      builder.resilientVMCreationPolicy(args(argsBuilder).build)

    /**
     * @param resilientVMDeletionPolicy The configuration parameters used while performing resilient VM deletion.
     * @return builder
     */
    inline def resilientVMDeletionPolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.ResilientVMDeletionPolicyArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ResiliencyPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ResilientVMDeletionPolicyArgs.builder
      builder.resilientVMDeletionPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.ResourceSharingProfileArgs.Builder)
    /**
     * @param subscriptionIds Specifies an array of subscription resource IDs that capacity reservation group is shared with. Block Capacity Reservations does not support sharing across subscriptions. **Note:** Minimum api-version: 2023-09-01. Please refer to https://aka.ms/computereservationsharing for more details.
     * @return builder
     */
    inline def subscriptionIds(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.ResourceSharingProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.subscriptionIds(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.RestorePointEncryptionArgs.Builder)
    /**
     * @param diskEncryptionSet Describes the parameter of customer managed disk encryption set resource id that can be specified for disk. **Note:** The disk encryption set resource id can only be specified for managed disk. Please refer https://aka.ms/mdssewithcmkoverview for more details.
     * @return builder
     */
    inline def diskEncryptionSet(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiskEncryptionSetParametersArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.RestorePointEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiskEncryptionSetParametersArgs.builder
      builder.diskEncryptionSet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.RestorePointSourceMetadataArgs.Builder)
    /**
     * @param storageProfile Gets the storage profile.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.RestorePointSourceVMStorageProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.RestorePointSourceMetadataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.RestorePointSourceVMStorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.RestorePointSourceVMDataDiskArgs.Builder)
    /**
     * @param diskRestorePoint Contains Disk Restore Point properties.
     * @return builder
     */
    inline def diskRestorePoint(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiskRestorePointAttributesArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.RestorePointSourceVMDataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiskRestorePointAttributesArgs.builder
      builder.diskRestorePoint(args(argsBuilder).build)

    /**
     * @param managedDisk Contains the managed disk details.
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.compute.inputs.ManagedDiskParametersArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.RestorePointSourceVMDataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ManagedDiskParametersArgs.builder
      builder.managedDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.RestorePointSourceVMOSDiskArgs.Builder)
    /**
     * @param diskRestorePoint Contains Disk Restore Point properties.
     * @return builder
     */
    inline def diskRestorePoint(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiskRestorePointAttributesArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.RestorePointSourceVMOSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiskRestorePointAttributesArgs.builder
      builder.diskRestorePoint(args(argsBuilder).build)

    /**
     * @param managedDisk Gets the managed disk details
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.compute.inputs.ManagedDiskParametersArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.RestorePointSourceVMOSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ManagedDiskParametersArgs.builder
      builder.managedDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.RestorePointSourceVMStorageProfileArgs.Builder)
    /**
     * @param dataDisks Gets the data disks of the VM captured at the time of the restore point creation.
     * @return builder
     */
    inline def dataDisks(args: Endofunction[com.pulumi.azurenative.compute.inputs.RestorePointSourceVMDataDiskArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.RestorePointSourceVMStorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.RestorePointSourceVMDataDiskArgs.builder
      builder.dataDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param osDisk Gets the OS disk of the VM captured at the time of the restore point creation.
     * @return builder
     */
    inline def osDisk(args: Endofunction[com.pulumi.azurenative.compute.inputs.RestorePointSourceVMOSDiskArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.RestorePointSourceVMStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.RestorePointSourceVMOSDiskArgs.builder
      builder.osDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.ScheduledEventsAdditionalPublishingTargetsArgs.Builder)
    /**
     * @param eventGridAndResourceGraph The configuration parameters used while creating eventGridAndResourceGraph Scheduled Event setting.
     * @return builder
     */
    inline def eventGridAndResourceGraph(args: Endofunction[com.pulumi.azurenative.compute.inputs.EventGridAndResourceGraphArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ScheduledEventsAdditionalPublishingTargetsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.EventGridAndResourceGraphArgs.builder
      builder.eventGridAndResourceGraph(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.ScheduledEventsPolicyArgs.Builder)
    /**
     * @param scheduledEventsAdditionalPublishingTargets The configuration parameters used while publishing scheduledEventsAdditionalPublishingTargets.
     * @return builder
     */
    inline def scheduledEventsAdditionalPublishingTargets(args: Endofunction[com.pulumi.azurenative.compute.inputs.ScheduledEventsAdditionalPublishingTargetsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ScheduledEventsPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ScheduledEventsAdditionalPublishingTargetsArgs.builder
      builder.scheduledEventsAdditionalPublishingTargets(args(argsBuilder).build)

    /**
     * @param userInitiatedReboot The configuration parameters used while creating userInitiatedReboot scheduled event setting creation.
     * @return builder
     */
    inline def userInitiatedReboot(args: Endofunction[com.pulumi.azurenative.compute.inputs.UserInitiatedRebootArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ScheduledEventsPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.UserInitiatedRebootArgs.builder
      builder.userInitiatedReboot(args(argsBuilder).build)

    /**
     * @param userInitiatedRedeploy The configuration parameters used while creating userInitiatedRedeploy scheduled event setting creation.
     * @return builder
     */
    inline def userInitiatedRedeploy(args: Endofunction[com.pulumi.azurenative.compute.inputs.UserInitiatedRedeployArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ScheduledEventsPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.UserInitiatedRedeployArgs.builder
      builder.userInitiatedRedeploy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.ScheduledEventsProfileArgs.Builder)
    /**
     * @param osImageNotificationProfile Specifies OS Image Scheduled Event related configurations.
     * @return builder
     */
    inline def osImageNotificationProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.OSImageNotificationProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ScheduledEventsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.OSImageNotificationProfileArgs.builder
      builder.osImageNotificationProfile(args(argsBuilder).build)

    /**
     * @param terminateNotificationProfile Specifies Terminate Scheduled Event related configurations.
     * @return builder
     */
    inline def terminateNotificationProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.TerminateNotificationProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.ScheduledEventsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.TerminateNotificationProfileArgs.builder
      builder.terminateNotificationProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.ScriptSourceArgs.Builder)
    /**
     * @param parameters Optional. Any input parameters that needs to passed to the script and are accessed within the script for its execution.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.compute.inputs.GalleryScriptParameterArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.ScriptSourceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.GalleryScriptParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.SecurityProfileArgs.Builder)
    /**
     * @param encryptionIdentity Specifies the Managed Identity used by ADE to get access token for keyvault operations.
     * @return builder
     */
    inline def encryptionIdentity(args: Endofunction[com.pulumi.azurenative.compute.inputs.EncryptionIdentityArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.SecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.EncryptionIdentityArgs.builder
      builder.encryptionIdentity(args(argsBuilder).build)

    /**
     * @param proxyAgentSettings Specifies ProxyAgent settings while creating the virtual machine. Minimum api-version: 2023-09-01.
     * @return builder
     */
    inline def proxyAgentSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.ProxyAgentSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.SecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ProxyAgentSettingsArgs.builder
      builder.proxyAgentSettings(args(argsBuilder).build)

    /**
     * @param uefiSettings Specifies the security settings like secure boot and vTPM used while creating the virtual machine. Minimum api-version: 2020-12-01.
     * @return builder
     */
    inline def uefiSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.UefiSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.SecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.UefiSettingsArgs.builder
      builder.uefiSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.SharingProfileArgs.Builder)
    /**
     * @param communityGalleryInfo Information of community gallery if current gallery is shared to community.
     * @return builder
     */
    inline def communityGalleryInfo(args: Endofunction[com.pulumi.azurenative.compute.inputs.CommunityGalleryInfoArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.SharingProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.CommunityGalleryInfoArgs.builder
      builder.communityGalleryInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.SkuProfileArgs.Builder)
    /**
     * @param vmSizes Specifies the VM sizes for the virtual machine scale set.
     * @return builder
     */
    inline def vmSizes(args: Endofunction[com.pulumi.azurenative.compute.inputs.SkuProfileVMSizeArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.SkuProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.SkuProfileVMSizeArgs.builder
      builder.vmSizes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.SshConfigurationArgs.Builder)
    /**
     * @param publicKeys The list of SSH public keys used to authenticate with linux based VMs.
     * @return builder
     */
    inline def publicKeys(args: Endofunction[com.pulumi.azurenative.compute.inputs.SshPublicKeyArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.SshConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.SshPublicKeyArgs.builder
      builder.publicKeys(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.StorageProfileArgs.Builder)
    /**
     * @param dataDisks Specifies the parameters that are used to add a data disk to a virtual machine. For more information about disks, see [About disks and VHDs for Azure virtual machines](https://docs.microsoft.com/azure/virtual-machines/managed-disks-overview).
     * @return builder
     */
    inline def dataDisks(args: Endofunction[com.pulumi.azurenative.compute.inputs.DataDiskArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.StorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.DataDiskArgs.builder
      builder.dataDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param imageReference Specifies information about the image to use. You can specify information about platform images, marketplace images, or virtual machine images. This element is required when you want to use a platform image, marketplace image, or virtual machine image, but is not used in other creation operations.
     * @return builder
     */
    inline def imageReference(args: Endofunction[com.pulumi.azurenative.compute.inputs.ImageReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.StorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ImageReferenceArgs.builder
      builder.imageReference(args(argsBuilder).build)

    /**
     * @param osDisk Specifies information about the operating system disk used by the virtual machine. For more information about disks, see [About disks and VHDs for Azure virtual machines](https://docs.microsoft.com/azure/virtual-machines/managed-disks-overview).
     * @return builder
     */
    inline def osDisk(args: Endofunction[com.pulumi.azurenative.compute.inputs.OSDiskArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.StorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.OSDiskArgs.builder
      builder.osDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.TargetRegionArgs.Builder)
    /**
     * @param additionalReplicaSets List of storage sku with replica count to create direct drive replicas.
     * @return builder
     */
    inline def additionalReplicaSets(args: Endofunction[com.pulumi.azurenative.compute.inputs.AdditionalReplicaSetArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.TargetRegionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.AdditionalReplicaSetArgs.builder
      builder.additionalReplicaSets(args.map(_(argsBuilder).build)*)

    /**
     * @param encryption Optional. Allows users to provide customer managed keys for encrypting the OS and data disks in the gallery artifact.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.compute.inputs.EncryptionImagesArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.TargetRegionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.EncryptionImagesArgs.builder
      builder.encryption(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.UefiKeySignaturesArgs.Builder)
    /**
     * @param db The database of UEFI keys for this image version.
     * @return builder
     */
    inline def db(args: Endofunction[com.pulumi.azurenative.compute.inputs.UefiKeyArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.UefiKeySignaturesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.UefiKeyArgs.builder
      builder.db(args.map(_(argsBuilder).build)*)

    /**
     * @param dbx The database of revoked UEFI keys for this image version.
     * @return builder
     */
    inline def dbx(args: Endofunction[com.pulumi.azurenative.compute.inputs.UefiKeyArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.UefiKeySignaturesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.UefiKeyArgs.builder
      builder.dbx(args.map(_(argsBuilder).build)*)

    /**
     * @param kek The Key Encryption Keys of this image version.
     * @return builder
     */
    inline def kek(args: Endofunction[com.pulumi.azurenative.compute.inputs.UefiKeyArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.UefiKeySignaturesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.UefiKeyArgs.builder
      builder.kek(args.map(_(argsBuilder).build)*)

    /**
     * @param pk The Platform Key of this image version.
     * @return builder
     */
    inline def pk(args: Endofunction[com.pulumi.azurenative.compute.inputs.UefiKeyArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.UefiKeySignaturesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.UefiKeyArgs.builder
      builder.pk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.UpgradePolicyArgs.Builder)
    /**
     * @param automaticOSUpgradePolicy Configuration parameters used for performing automatic OS Upgrade.
     * @return builder
     */
    inline def automaticOSUpgradePolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.AutomaticOSUpgradePolicyArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.UpgradePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.AutomaticOSUpgradePolicyArgs.builder
      builder.automaticOSUpgradePolicy(args(argsBuilder).build)

    /**
     * @param rollingUpgradePolicy The configuration parameters used while performing a rolling upgrade.
     * @return builder
     */
    inline def rollingUpgradePolicy(args: Endofunction[com.pulumi.azurenative.compute.inputs.RollingUpgradePolicyArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.UpgradePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.RollingUpgradePolicyArgs.builder
      builder.rollingUpgradePolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VMDiskSecurityProfileArgs.Builder)
    /**
     * @param diskEncryptionSet Specifies the customer managed disk encryption set resource id for the managed disk that is used for Customer Managed Key encrypted ConfidentialVM OS Disk and VMGuest blob.
     * @return builder
     */
    inline def diskEncryptionSet(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiskEncryptionSetParametersArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VMDiskSecurityProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiskEncryptionSetParametersArgs.builder
      builder.diskEncryptionSet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VaultSecretGroupArgs.Builder)
    /**
     * @param sourceVault The relative URL of the Key Vault containing all of the certificates in VaultCertificates.
     * @return builder
     */
    inline def sourceVault(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VaultSecretGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.sourceVault(args(argsBuilder).build)

    /**
     * @param vaultCertificates The list of key vault references in SourceVault which contain certificates.
     * @return builder
     */
    inline def vaultCertificates(args: Endofunction[com.pulumi.azurenative.compute.inputs.VaultCertificateArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VaultSecretGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.VaultCertificateArgs.builder
      builder.vaultCertificates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineExtensionInstanceViewArgs.Builder)
    /**
     * @param statuses The resource status information.
     * @return builder
     */
    inline def statuses(args: Endofunction[com.pulumi.azurenative.compute.inputs.InstanceViewStatusArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineExtensionInstanceViewArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.InstanceViewStatusArgs.builder
      builder.statuses(args.map(_(argsBuilder).build)*)

    /**
     * @param substatuses The resource status information.
     * @return builder
     */
    inline def substatuses(args: Endofunction[com.pulumi.azurenative.compute.inputs.InstanceViewStatusArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineExtensionInstanceViewArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.InstanceViewStatusArgs.builder
      builder.substatuses(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceConfigurationArgs.Builder)
    /**
     * @param dnsSettings The dns settings to be applied on the network interfaces.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceDnsSettingsConfigurationArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceDnsSettingsConfigurationArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    inline def dscpConfiguration(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.dscpConfiguration(args(argsBuilder).build)

    /**
     * @param ipConfigurations Specifies the IP configurations of the network interface.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceIPConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param networkSecurityGroup The network security group.
     * @return builder
     */
    inline def networkSecurityGroup(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.networkSecurityGroup(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceIPConfigurationArgs.Builder)
    /**
     * @param applicationGatewayBackendAddressPools Specifies an array of references to backend address pools of application gateways. A virtual machine can reference backend address pools of multiple application gateways. Multiple virtual machines cannot use the same application gateway.
     * @return builder
     */
    inline def applicationGatewayBackendAddressPools(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceIPConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.applicationGatewayBackendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param applicationSecurityGroups Specifies an array of references to application security group.
     * @return builder
     */
    inline def applicationSecurityGroups(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceIPConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.applicationSecurityGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancerBackendAddressPools Specifies an array of references to backend address pools of load balancers. A virtual machine can reference backend address pools of one public and one internal load balancer. [Multiple virtual machines cannot use the same basic sku load balancer].
     * @return builder
     */
    inline def loadBalancerBackendAddressPools(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceIPConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.loadBalancerBackendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIPAddressConfiguration The publicIPAddressConfiguration.
     * @return builder
     */
    inline def publicIPAddressConfiguration(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachinePublicIPAddressConfigurationArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachinePublicIPAddressConfigurationArgs.builder
      builder.publicIPAddressConfiguration(args(argsBuilder).build)

    /**
     * @param subnet Specifies the identifier of the subnet.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineNetworkInterfaceIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachinePublicIPAddressConfigurationArgs.Builder)
    /**
     * @param dnsSettings The dns settings to be applied on the publicIP addresses .
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachinePublicIPAddressDnsSettingsConfigurationArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachinePublicIPAddressConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachinePublicIPAddressDnsSettingsConfigurationArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param ipTags The list of IP tags associated with the public IP address.
     * @return builder
     */
    inline def ipTags(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineIpTagArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachinePublicIPAddressConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineIpTagArgs.builder
      builder.ipTags(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIPPrefix The PublicIPPrefix from which to allocate publicIP addresses.
     * @return builder
     */
    inline def publicIPPrefix(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachinePublicIPAddressConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.publicIPPrefix(args(argsBuilder).build)

    /**
     * @param sku Describes the public IP Sku. It can only be set with OrchestrationMode as Flexible.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.compute.inputs.PublicIPAddressSkuArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachinePublicIPAddressConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.PublicIPAddressSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineRunCommandScriptSourceArgs.Builder)
    /**
     * @param scriptUriManagedIdentity User-assigned managed identity that has access to scriptUri in case of Azure storage blob. Use an empty object in case of system-assigned identity. Make sure the Azure storage blob exists, and managed identity has been given access to blob&#39;s container with &#39;Storage Blob Data Reader&#39; role assignment. In case of user-assigned identity, make sure you add it under VM&#39;s identity. For more info on managed identity and Run Command, refer https://aka.ms/ManagedIdentity and https://aka.ms/RunCommandManaged.
     * @return builder
     */
    inline def scriptUriManagedIdentity(args: Endofunction[com.pulumi.azurenative.compute.inputs.RunCommandManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineRunCommandScriptSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.RunCommandManagedIdentityArgs.builder
      builder.scriptUriManagedIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetDataDiskArgs.Builder)
    /**
     * @param managedDisk The managed disk parameters.
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetManagedDiskParametersArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetDataDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetManagedDiskParametersArgs.builder
      builder.managedDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetExtensionArgs.Builder)
    /**
     * @param protectedSettingsFromKeyVault The extensions protected settings that are passed by reference, and consumed from key vault
     * @return builder
     */
    inline def protectedSettingsFromKeyVault(args: Endofunction[com.pulumi.azurenative.compute.inputs.KeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.KeyVaultSecretReferenceArgs.builder
      builder.protectedSettingsFromKeyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetExtensionProfileArgs.Builder)
    /**
     * @param extensions The virtual machine scale set child extension resources.
     * @return builder
     */
    inline def extensions(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetExtensionArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetExtensionProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetExtensionArgs.builder
      builder.extensions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetHardwareProfileArgs.Builder)
    /**
     * @param vmSizeProperties Specifies the properties for customizing the size of the virtual machine. Minimum api-version: 2021-11-01. Please follow the instructions in [VM Customization](https://aka.ms/vmcustomization) for more details.
     * @return builder
     */
    inline def vmSizeProperties(args: Endofunction[com.pulumi.azurenative.compute.inputs.VMSizePropertiesArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetHardwareProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VMSizePropertiesArgs.builder
      builder.vmSizeProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetIPConfigurationArgs.Builder)
    /**
     * @param applicationGatewayBackendAddressPools Specifies an array of references to backend address pools of application gateways. A scale set can reference backend address pools of multiple application gateways. Multiple scale sets cannot use the same application gateway.
     * @return builder
     */
    inline def applicationGatewayBackendAddressPools(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetIPConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.applicationGatewayBackendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param applicationSecurityGroups Specifies an array of references to application security group.
     * @return builder
     */
    inline def applicationSecurityGroups(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetIPConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.applicationSecurityGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancerBackendAddressPools Specifies an array of references to backend address pools of load balancers. A scale set can reference backend address pools of one public and one internal load balancer. Multiple scale sets cannot use the same basic sku load balancer.
     * @return builder
     */
    inline def loadBalancerBackendAddressPools(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetIPConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.loadBalancerBackendAddressPools(args.map(_(argsBuilder).build)*)

    /**
     * @param loadBalancerInboundNatPools Specifies an array of references to inbound Nat pools of the load balancers. A scale set can reference inbound nat pools of one public and one internal load balancer. Multiple scale sets cannot use the same basic sku load balancer.
     * @return builder
     */
    inline def loadBalancerInboundNatPools(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetIPConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.loadBalancerInboundNatPools(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIPAddressConfiguration The publicIPAddressConfiguration.
     * @return builder
     */
    inline def publicIPAddressConfiguration(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationArgs.builder
      builder.publicIPAddressConfiguration(args(argsBuilder).build)

    /**
     * @param subnet Specifies the identifier of the subnet.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.compute.inputs.ApiEntityReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetIPConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ApiEntityReferenceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetManagedDiskParametersArgs.Builder)
    /**
     * @param diskEncryptionSet Specifies the customer managed disk encryption set resource id for the managed disk.
     * @return builder
     */
    inline def diskEncryptionSet(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiskEncryptionSetParametersArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetManagedDiskParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiskEncryptionSetParametersArgs.builder
      builder.diskEncryptionSet(args(argsBuilder).build)

    /**
     * @param securityProfile Specifies the security profile for the managed disk.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.VMDiskSecurityProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetManagedDiskParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VMDiskSecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkConfigurationArgs.Builder)
    /**
     * @param dnsSettings The dns settings to be applied on the network interfaces.
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkConfigurationDnsSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkConfigurationDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param ipConfigurations Specifies the IP configurations of the network interface.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetIPConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param networkSecurityGroup The network security group.
     * @return builder
     */
    inline def networkSecurityGroup(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.networkSecurityGroup(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkProfileArgs.Builder)
    /**
     * @param healthProbe A reference to a load balancer probe used to determine the health of an instance in the virtual machine scale set. The reference will be in the form: &#39;/subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Network/loadBalancers/{loadBalancerName}/probes/{probeName}&#39;.
     * @return builder
     */
    inline def healthProbe(args: Endofunction[com.pulumi.azurenative.compute.inputs.ApiEntityReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ApiEntityReferenceArgs.builder
      builder.healthProbe(args(argsBuilder).build)

    /**
     * @param networkInterfaceConfigurations The list of network configurations.
     * @return builder
     */
    inline def networkInterfaceConfigurations(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkConfigurationArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkConfigurationArgs.builder
      builder.networkInterfaceConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetOSDiskArgs.Builder)
    /**
     * @param diffDiskSettings Specifies the ephemeral disk Settings for the operating system disk used by the virtual machine scale set.
     * @return builder
     */
    inline def diffDiskSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiffDiskSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetOSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiffDiskSettingsArgs.builder
      builder.diffDiskSettings(args(argsBuilder).build)

    /**
     * @param image Specifies information about the unmanaged user image to base the scale set on.
     * @return builder
     */
    inline def image(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualHardDiskArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetOSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualHardDiskArgs.builder
      builder.image(args(argsBuilder).build)

    /**
     * @param managedDisk The managed disk parameters.
     * @return builder
     */
    inline def managedDisk(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetManagedDiskParametersArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetOSDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetManagedDiskParametersArgs.builder
      builder.managedDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetOSProfileArgs.Builder)
    /**
     * @param linuxConfiguration Specifies the Linux operating system settings on the virtual machine. For a list of supported Linux distributions, see [Linux on Azure-Endorsed Distributions](https://docs.microsoft.com/azure/virtual-machines/linux/endorsed-distros).
     * @return builder
     */
    inline def linuxConfiguration(args: Endofunction[com.pulumi.azurenative.compute.inputs.LinuxConfigurationArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetOSProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.LinuxConfigurationArgs.builder
      builder.linuxConfiguration(args(argsBuilder).build)

    /**
     * @param secrets Specifies set of certificates that should be installed onto the virtual machines in the scale set. To install certificates on a virtual machine it is recommended to use the [Azure Key Vault virtual machine extension for Linux](https://docs.microsoft.com/azure/virtual-machines/extensions/key-vault-linux) or the [Azure Key Vault virtual machine extension for Windows](https://docs.microsoft.com/azure/virtual-machines/extensions/key-vault-windows).
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.compute.inputs.VaultSecretGroupArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetOSProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.VaultSecretGroupArgs.builder
      builder.secrets(args.map(_(argsBuilder).build)*)

    /**
     * @param windowsConfiguration Specifies Windows operating system settings on the virtual machine.
     * @return builder
     */
    inline def windowsConfiguration(args: Endofunction[com.pulumi.azurenative.compute.inputs.WindowsConfigurationArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetOSProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.WindowsConfigurationArgs.builder
      builder.windowsConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationArgs.Builder)
    /**
     * @param dnsSettings The dns settings to be applied on the publicIP addresses .
     * @return builder
     */
    inline def dnsSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationDnsSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationDnsSettingsArgs.builder
      builder.dnsSettings(args(argsBuilder).build)

    /**
     * @param ipTags The list of IP tags associated with the public IP address.
     * @return builder
     */
    inline def ipTags(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetIpTagArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetIpTagArgs.builder
      builder.ipTags(args.map(_(argsBuilder).build)*)

    /**
     * @param publicIPPrefix The PublicIPPrefix from which to allocate publicIP addresses.
     * @return builder
     */
    inline def publicIPPrefix(args: Endofunction[com.pulumi.azurenative.compute.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SubResourceArgs.builder
      builder.publicIPPrefix(args(argsBuilder).build)

    /**
     * @param sku Describes the public IP Sku. It can only be set with OrchestrationMode as Flexible.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.compute.inputs.PublicIPAddressSkuArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetPublicIPAddressConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.PublicIPAddressSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetStorageProfileArgs.Builder)
    /**
     * @param dataDisks Specifies the parameters that are used to add data disks to the virtual machines in the scale set. For more information about disks, see [About disks and VHDs for Azure virtual machines](https://docs.microsoft.com/azure/virtual-machines/managed-disks-overview).
     * @return builder
     */
    inline def dataDisks(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetDataDiskArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetStorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetDataDiskArgs.builder
      builder.dataDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param imageReference Specifies information about the image to use. You can specify information about platform images, marketplace images, or virtual machine images. This element is required when you want to use a platform image, marketplace image, or virtual machine image, but is not used in other creation operations.
     * @return builder
     */
    inline def imageReference(args: Endofunction[com.pulumi.azurenative.compute.inputs.ImageReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ImageReferenceArgs.builder
      builder.imageReference(args(argsBuilder).build)

    /**
     * @param osDisk Specifies information about the operating system disk used by the virtual machines in the scale set. For more information about disks, see [About disks and VHDs for Azure virtual machines](https://docs.microsoft.com/azure/virtual-machines/managed-disks-overview).
     * @return builder
     */
    inline def osDisk(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetOSDiskArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetStorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetOSDiskArgs.builder
      builder.osDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMNetworkProfileConfigurationArgs.Builder)
    /**
     * @param networkInterfaceConfigurations The list of network configurations.
     * @return builder
     */
    inline def networkInterfaceConfigurations(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkConfigurationArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMNetworkProfileConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkConfigurationArgs.builder
      builder.networkInterfaceConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder)
    /**
     * @param applicationProfile Specifies the gallery applications that should be made available to the VM/VMSS
     * @return builder
     */
    inline def applicationProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.ApplicationProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ApplicationProfileArgs.builder
      builder.applicationProfile(args(argsBuilder).build)

    /**
     * @param billingProfile Specifies the billing related details of a Azure Spot VMSS. Minimum api-version: 2019-03-01.
     * @return builder
     */
    inline def billingProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.BillingProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.BillingProfileArgs.builder
      builder.billingProfile(args(argsBuilder).build)

    /**
     * @param capacityReservation Specifies the capacity reservation related details of a scale set. Minimum api-version: 2021-04-01.
     * @return builder
     */
    inline def capacityReservation(args: Endofunction[com.pulumi.azurenative.compute.inputs.CapacityReservationProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.CapacityReservationProfileArgs.builder
      builder.capacityReservation(args(argsBuilder).build)

    /**
     * @param diagnosticsProfile Specifies the boot diagnostic settings state. Minimum api-version: 2015-06-15.
     * @return builder
     */
    inline def diagnosticsProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.DiagnosticsProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.DiagnosticsProfileArgs.builder
      builder.diagnosticsProfile(args(argsBuilder).build)

    /**
     * @param extensionProfile Specifies a collection of settings for extensions installed on virtual machines in the scale set.
     * @return builder
     */
    inline def extensionProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetExtensionProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetExtensionProfileArgs.builder
      builder.extensionProfile(args(argsBuilder).build)

    /**
     * @param hardwareProfile Specifies the hardware profile related details of a scale set. Minimum api-version: 2021-11-01.
     * @return builder
     */
    inline def hardwareProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetHardwareProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetHardwareProfileArgs.builder
      builder.hardwareProfile(args(argsBuilder).build)

    /**
     * @param networkProfile Specifies properties of the network interfaces of the virtual machines in the scale set.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetNetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param osProfile Specifies the operating system settings for the virtual machines in the scale set.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetOSProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetOSProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param scheduledEventsProfile Specifies Scheduled Event related configurations.
     * @return builder
     */
    inline def scheduledEventsProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.ScheduledEventsProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ScheduledEventsProfileArgs.builder
      builder.scheduledEventsProfile(args(argsBuilder).build)

    /**
     * @param securityPostureReference Specifies the security posture to be used in the scale set. Minimum api-version: 2023-03-01
     * @return builder
     */
    inline def securityPostureReference(args: Endofunction[com.pulumi.azurenative.compute.inputs.SecurityPostureReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SecurityPostureReferenceArgs.builder
      builder.securityPostureReference(args(argsBuilder).build)

    /**
     * @param securityProfile Specifies the Security related profile settings for the virtual machines in the scale set.
     * @return builder
     */
    inline def securityProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.SecurityProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.SecurityProfileArgs.builder
      builder.securityProfile(args(argsBuilder).build)

    /**
     * @param serviceArtifactReference Specifies the service artifact reference id used to set same image version for all virtual machines in the scale set when using &#39;latest&#39; image version. Minimum api-version: 2022-11-01
     * @return builder
     */
    inline def serviceArtifactReference(args: Endofunction[com.pulumi.azurenative.compute.inputs.ServiceArtifactReferenceArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.ServiceArtifactReferenceArgs.builder
      builder.serviceArtifactReference(args(argsBuilder).build)

    /**
     * @param storageProfile Specifies the storage settings for the virtual machine disks.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetStorageProfileArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetVMProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.VirtualMachineScaleSetStorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.compute.inputs.WinRMConfigurationArgs.Builder)
    /**
     * @param listeners The list of Windows Remote Management listeners
     * @return builder
     */
    inline def listeners(args: Endofunction[com.pulumi.azurenative.compute.inputs.WinRMListenerArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.WinRMConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.WinRMListenerArgs.builder
      builder.listeners(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.compute.inputs.WindowsConfigurationArgs.Builder)
    /**
     * @param additionalUnattendContent Specifies additional base-64 encoded XML formatted information that can be included in the Unattend.xml file, which is used by Windows Setup.
     * @return builder
     */
    inline def additionalUnattendContent(args: Endofunction[com.pulumi.azurenative.compute.inputs.AdditionalUnattendContentArgs.Builder]*):
        com.pulumi.azurenative.compute.inputs.WindowsConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.compute.inputs.AdditionalUnattendContentArgs.builder
      builder.additionalUnattendContent(args.map(_(argsBuilder).build)*)

    /**
     * @param patchSettings [Preview Feature] Specifies settings related to VM Guest Patching on Windows.
     * @return builder
     */
    inline def patchSettings(args: Endofunction[com.pulumi.azurenative.compute.inputs.PatchSettingsArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.WindowsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.PatchSettingsArgs.builder
      builder.patchSettings(args(argsBuilder).build)

    /**
     * @param winRM Specifies the Windows Remote Management listeners. This enables remote Windows PowerShell.
     * @return builder
     */
    inline def winRM(args: Endofunction[com.pulumi.azurenative.compute.inputs.WinRMConfigurationArgs.Builder]):
        com.pulumi.azurenative.compute.inputs.WindowsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.compute.inputs.WinRMConfigurationArgs.builder
      builder.winRM(args(argsBuilder).build)
