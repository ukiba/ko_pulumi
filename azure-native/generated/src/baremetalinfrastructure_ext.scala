package org.ukiba.ko_pulumi
package azurenative

object baremetalinfrastructure_ext:
  extension (builder: com.pulumi.azurenative.baremetalinfrastructure.AzureBareMetalInstanceArgs.Builder)
    /**
     * @param hardwareProfile Specifies the hardware settings for the Azure Bare Metal Instance.
     * @return builder
     */
    inline def hardwareProfile(args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.inputs.HardwareProfileArgs.Builder]):
        com.pulumi.azurenative.baremetalinfrastructure.AzureBareMetalInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.inputs.HardwareProfileArgs.builder
      builder.hardwareProfile(args(argsBuilder).build)

    /**
     * @param networkProfile Specifies the network settings for the Azure Bare Metal Instance.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.baremetalinfrastructure.AzureBareMetalInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param osProfile Specifies the operating system settings for the Azure Bare Metal Instance.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.inputs.OSProfileArgs.Builder]):
        com.pulumi.azurenative.baremetalinfrastructure.AzureBareMetalInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.inputs.OSProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param storageProfile Specifies the storage settings for the Azure Bare Metal Instance disks.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.baremetalinfrastructure.AzureBareMetalInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.baremetalinfrastructure.AzureBareMetalStorageInstanceArgs.Builder)
    /**
     * @param identity The identity of Azure Bare Metal Storage Instance, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.inputs.AzureBareMetalStorageInstanceIdentityArgs.Builder]):
        com.pulumi.azurenative.baremetalinfrastructure.AzureBareMetalStorageInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.inputs.AzureBareMetalStorageInstanceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param storageProperties Specifies the storage properties for the AzureBareMetalStorage instance.
     * @return builder
     */
    inline def storageProperties(args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.inputs.StoragePropertiesArgs.Builder]):
        com.pulumi.azurenative.baremetalinfrastructure.AzureBareMetalStorageInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.inputs.StoragePropertiesArgs.builder
      builder.storageProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.baremetalinfrastructure.inputs.NetworkProfileArgs.Builder)
    /**
     * @param networkInterfaces Specifies the network interfaces for the Azure Bare Metal Instance.
     * @return builder
     */
    inline def networkInterfaces(args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.inputs.NetworkInterfaceArgs.Builder]*):
        com.pulumi.azurenative.baremetalinfrastructure.inputs.NetworkProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.inputs.NetworkInterfaceArgs.builder
      builder.networkInterfaces(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.baremetalinfrastructure.inputs.StorageProfileArgs.Builder)
    /**
     * @param osDisks Specifies information about the operating system disk used by bare metal instance.
     * @return builder
     */
    inline def osDisks(args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.inputs.DiskArgs.Builder]*):
        com.pulumi.azurenative.baremetalinfrastructure.inputs.StorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.inputs.DiskArgs.builder
      builder.osDisks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.baremetalinfrastructure.inputs.StoragePropertiesArgs.Builder)
    /**
     * @param storageBillingProperties the billing related information for the resource
     * @return builder
     */
    inline def storageBillingProperties(args: Endofunction[com.pulumi.azurenative.baremetalinfrastructure.inputs.StorageBillingPropertiesArgs.Builder]):
        com.pulumi.azurenative.baremetalinfrastructure.inputs.StoragePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.baremetalinfrastructure.inputs.StorageBillingPropertiesArgs.builder
      builder.storageBillingProperties(args(argsBuilder).build)
