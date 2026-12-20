package org.ukiba.ko_pulumi
package azurenative

object hybridcontainerservice_ext:
  extension (builder: com.pulumi.azurenative.hybridcontainerservice.VirtualNetworkRetrieveArgs.Builder)
    /**
     * @param extendedLocation Extended location pointing to the underlying infrastructure
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.hybridcontainerservice.VirtualNetworkRetrieveArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties Properties of the virtual network resource
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesArgs.Builder]):
        com.pulumi.azurenative.hybridcontainerservice.VirtualNetworkRetrieveArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesArgs.Builder)
    inline def infraVnetProfile(args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesInfraVnetProfileArgs.Builder]):
        com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesInfraVnetProfileArgs.builder
      builder.infraVnetProfile(args(argsBuilder).build)

    /**
     * @param vipPool Range of IP Addresses for Kubernetes API Server and services if using HA Proxy load balancer
     * @return builder
     */
    inline def vipPool(args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesVipPoolArgs.Builder]*):
        com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesVipPoolArgs.builder
      builder.vipPool(args.map(_(argsBuilder).build)*)

    /**
     * @param vmipPool Range of IP Addresses for Kubernetes node VMs
     * @return builder
     */
    inline def vmipPool(args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesVmipPoolArgs.Builder]*):
        com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesVmipPoolArgs.builder
      builder.vmipPool(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesInfraVnetProfileArgs.Builder)
    /**
     * @param hci Infrastructure network profile for HCI platform
     * @return builder
     */
    inline def hci(args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesHciArgs.Builder]):
        com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesInfraVnetProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcontainerservice.inputs.VirtualNetworkPropertiesHciArgs.builder
      builder.hci(args(argsBuilder).build)
