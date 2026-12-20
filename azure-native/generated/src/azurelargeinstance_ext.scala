package org.ukiba.ko_pulumi
package azurenative

object azurelargeinstance_ext:
  extension (builder: com.pulumi.azurenative.azurelargeinstance.AzureLargeInstanceArgs.Builder)
    /**
     * @param hardwareProfile Specifies the hardware settings for the Azure Large Instance.
     * @return builder
     */
    inline def hardwareProfile(args: Endofunction[com.pulumi.azurenative.azurelargeinstance.inputs.HardwareProfileArgs.Builder]):
        com.pulumi.azurenative.azurelargeinstance.AzureLargeInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurelargeinstance.inputs.HardwareProfileArgs.builder
      builder.hardwareProfile(args(argsBuilder).build)

    /**
     * @param networkProfile Specifies the network settings for the Azure Large Instance.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.azurelargeinstance.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.azurelargeinstance.AzureLargeInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurelargeinstance.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param osProfile Specifies the operating system settings for the Azure Large Instance.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.azurelargeinstance.inputs.OsProfileArgs.Builder]):
        com.pulumi.azurenative.azurelargeinstance.AzureLargeInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurelargeinstance.inputs.OsProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param storageProfile Specifies the storage settings for the Azure Large Instance disks.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.azurelargeinstance.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.azurelargeinstance.AzureLargeInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurelargeinstance.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurelargeinstance.AzureLargeStorageInstanceArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azurelargeinstance.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.azurelargeinstance.AzureLargeStorageInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurelargeinstance.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param storageProperties Specifies the storage properties for the AzureLargeStorage instance.
     * @return builder
     */
    inline def storageProperties(args: Endofunction[com.pulumi.azurenative.azurelargeinstance.inputs.StoragePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurelargeinstance.AzureLargeStorageInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurelargeinstance.inputs.StoragePropertiesArgs.builder
      builder.storageProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurelargeinstance.inputs.NetworkProfileArgs.Builder)
    /**
     * @param networkInterfaces Specifies the network interfaces for the Azure Large Instance.
     * @return builder
     */
    inline def networkInterfaces(args: Endofunction[com.pulumi.azurenative.azurelargeinstance.inputs.IpAddressArgs.Builder]*):
        com.pulumi.azurenative.azurelargeinstance.inputs.NetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurelargeinstance.inputs.IpAddressArgs.builder
      builder.networkInterfaces(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurelargeinstance.inputs.StorageProfileArgs.Builder)
    /**
     * @param osDisks Specifies information about the operating system disk used by Azure Large
     * Instance.
     * @return builder
     */
    inline def osDisks(args: Endofunction[com.pulumi.azurenative.azurelargeinstance.inputs.DiskArgs.Builder]*):
        com.pulumi.azurenative.azurelargeinstance.inputs.StorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurelargeinstance.inputs.DiskArgs.builder
      builder.osDisks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurelargeinstance.inputs.StoragePropertiesArgs.Builder)
    /**
     * @param storageBillingProperties the billing related information for the resource
     * @return builder
     */
    inline def storageBillingProperties(args: Endofunction[com.pulumi.azurenative.azurelargeinstance.inputs.StorageBillingPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurelargeinstance.inputs.StoragePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurelargeinstance.inputs.StorageBillingPropertiesArgs.builder
      builder.storageBillingProperties(args(argsBuilder).build)
