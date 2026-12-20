package org.ukiba.ko_pulumi
package azurenative

object storagepool_ext:
  extension (builder: com.pulumi.azurenative.storagepool.DiskPoolArgs.Builder)
    /**
     * @param disks List of Azure Managed Disks to attach to a Disk Pool.
     * @return builder
     */
    inline def disks(args: Endofunction[com.pulumi.azurenative.storagepool.inputs.DiskArgs.Builder]*):
        com.pulumi.azurenative.storagepool.DiskPoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storagepool.inputs.DiskArgs.builder
      builder.disks(args.map(_(argsBuilder).build)*)

    /**
     * @param sku Determines the SKU of the Disk Pool
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.storagepool.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.storagepool.DiskPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagepool.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagepool.IscsiTargetArgs.Builder)
    /**
     * @param luns List of LUNs to be exposed through iSCSI Target.
     * @return builder
     */
    inline def luns(args: Endofunction[com.pulumi.azurenative.storagepool.inputs.IscsiLunArgs.Builder]*):
        com.pulumi.azurenative.storagepool.IscsiTargetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storagepool.inputs.IscsiLunArgs.builder
      builder.luns(args.map(_(argsBuilder).build)*)

    /**
     * @param staticAcls Access Control List (ACL) for an iSCSI Target; defines LUN masking policy
     * @return builder
     */
    inline def staticAcls(args: Endofunction[com.pulumi.azurenative.storagepool.inputs.AclArgs.Builder]*):
        com.pulumi.azurenative.storagepool.IscsiTargetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storagepool.inputs.AclArgs.builder
      builder.staticAcls(args.map(_(argsBuilder).build)*)
