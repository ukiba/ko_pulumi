package org.ukiba.ko_pulumi
package azurenative

object vmwarecloudsimple_ext:
  extension (builder: com.pulumi.azurenative.vmwarecloudsimple.DedicatedCloudNodeArgs.Builder)
    /**
     * @param sku Dedicated Cloud Nodes SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.vmwarecloudsimple.DedicatedCloudNodeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.vmwarecloudsimple.VirtualMachineArgs.Builder)
    /**
     * @param customization Virtual machine properties
     * @return builder
     */
    inline def customization(args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.inputs.GuestOSCustomizationArgs.Builder]):
        com.pulumi.azurenative.vmwarecloudsimple.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.inputs.GuestOSCustomizationArgs.builder
      builder.customization(args(argsBuilder).build)

    /**
     * @param disks The list of Virtual Disks
     * @return builder
     */
    inline def disks(args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.inputs.VirtualDiskArgs.Builder]*):
        com.pulumi.azurenative.vmwarecloudsimple.VirtualMachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.inputs.VirtualDiskArgs.builder
      builder.disks(args.map(_(argsBuilder).build)*)

    /**
     * @param nics The list of Virtual NICs
     * @return builder
     */
    inline def nics(args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.inputs.VirtualNicArgs.Builder]*):
        com.pulumi.azurenative.vmwarecloudsimple.VirtualMachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.inputs.VirtualNicArgs.builder
      builder.nics(args.map(_(argsBuilder).build)*)

    /**
     * @param resourcePool Virtual Machines Resource Pool
     * @return builder
     */
    inline def resourcePool(args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.inputs.ResourcePoolArgs.Builder]):
        com.pulumi.azurenative.vmwarecloudsimple.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.inputs.ResourcePoolArgs.builder
      builder.resourcePool(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.vmwarecloudsimple.inputs.VirtualNicArgs.Builder)
    /**
     * @param customization guest OS customization for nic
     * @return builder
     */
    inline def customization(args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.inputs.GuestOSNICCustomizationArgs.Builder]):
        com.pulumi.azurenative.vmwarecloudsimple.inputs.VirtualNicArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.inputs.GuestOSNICCustomizationArgs.builder
      builder.customization(args(argsBuilder).build)

    /**
     * @param network Virtual Network
     * @return builder
     */
    inline def network(args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.inputs.VirtualNetworkArgs.Builder]):
        com.pulumi.azurenative.vmwarecloudsimple.inputs.VirtualNicArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.inputs.VirtualNetworkArgs.builder
      builder.network(args(argsBuilder).build)
