package org.ukiba.ko_pulumi
package azurenative

object containerstorage_ext:
  extension (builder: com.pulumi.azurenative.containerstorage.PoolArgs.Builder)
    /**
     * @param assignments List of resources that should have access to the pool. Typically ARM references to AKS clusters or ACI Container Groups. For local and standard this must be a single reference. For ElasticSAN there can be many.
     * @return builder
     */
    inline def assignments(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.AssignmentArgs.Builder]*):
        com.pulumi.azurenative.containerstorage.PoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerstorage.inputs.AssignmentArgs.builder
      builder.assignments(args.map(_(argsBuilder).build)*)

    /**
     * @param poolType Type of the Pool: ephemeralDisk, azureDisk, or elasticsan.
     * @return builder
     */
    inline def poolType(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.PoolTypeArgs.Builder]):
        com.pulumi.azurenative.containerstorage.PoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.PoolTypeArgs.builder
      builder.poolType(args(argsBuilder).build)

    /**
     * @param resources Resources represent the resources the pool should have.
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.ResourcesArgs.Builder]):
        com.pulumi.azurenative.containerstorage.PoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.ResourcesArgs.builder
      builder.resources(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerstorage.inputs.AzureDiskArgs.Builder)
    /**
     * @param disks Only required if individual disk selection is desired. Path to disk, e.g. &lt;nodename&gt;:/dev/sda or WWN. Supports specifying multiple disks (same syntax as tags).
     * @return builder
     */
    inline def disks(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.DiskArgs.Builder]*):
        com.pulumi.azurenative.containerstorage.inputs.AzureDiskArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerstorage.inputs.DiskArgs.builder
      builder.disks(args.map(_(argsBuilder).build)*)

    /**
     * @param encryption Encryption specifies the encryption configuration for the Azure Disk pool
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.containerstorage.inputs.AzureDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.EncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerstorage.inputs.ElasticSanArgs.Builder)
    /**
     * @param encryption Encryption specifies the encryption configuration for the Azure Disk pool
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.containerstorage.inputs.ElasticSanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.EncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerstorage.inputs.EncryptionArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.containerstorage.inputs.EncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerstorage.inputs.EphemeralDiskArgs.Builder)
    /**
     * @param disks Only required if individual disk selection is desired. Path to disk, e.g. &lt;nodename&gt;:/dev/sda or WWN. Supports specifying multiple disks (same syntax as tags).
     * @return builder
     */
    inline def disks(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.DiskArgs.Builder]*):
        com.pulumi.azurenative.containerstorage.inputs.EphemeralDiskArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerstorage.inputs.DiskArgs.builder
      builder.disks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerstorage.inputs.PoolTypeArgs.Builder)
    /**
     * @param azureDisk Disk Pool Properties
     * @return builder
     */
    inline def azureDisk(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.AzureDiskArgs.Builder]):
        com.pulumi.azurenative.containerstorage.inputs.PoolTypeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.AzureDiskArgs.builder
      builder.azureDisk(args(argsBuilder).build)

    /**
     * @param elasticSan Elastic San Pool Properties
     * @return builder
     */
    inline def elasticSan(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.ElasticSanArgs.Builder]):
        com.pulumi.azurenative.containerstorage.inputs.PoolTypeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.ElasticSanArgs.builder
      builder.elasticSan(args(argsBuilder).build)

    /**
     * @param ephemeralDisk Ephemeral Pool Properties
     * @return builder
     */
    inline def ephemeralDisk(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.EphemeralDiskArgs.Builder]):
        com.pulumi.azurenative.containerstorage.inputs.PoolTypeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.EphemeralDiskArgs.builder
      builder.ephemeralDisk(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerstorage.inputs.ResourcesArgs.Builder)
    /**
     * @param requests Requests for capacity for the pool.
     * @return builder
     */
    inline def requests(args: Endofunction[com.pulumi.azurenative.containerstorage.inputs.RequestsArgs.Builder]):
        com.pulumi.azurenative.containerstorage.inputs.ResourcesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerstorage.inputs.RequestsArgs.builder
      builder.requests(args(argsBuilder).build)
