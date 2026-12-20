package org.ukiba.ko_pulumi
package azurenative

object standbypool_ext:
  extension (builder: com.pulumi.azurenative.standbypool.StandbyContainerGroupPoolArgs.Builder)
    /**
     * @param containerGroupProperties Specifies container group properties of standby container group pools.
     * @return builder
     */
    inline def containerGroupProperties(args: Endofunction[com.pulumi.azurenative.standbypool.inputs.ContainerGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.standbypool.StandbyContainerGroupPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.standbypool.inputs.ContainerGroupPropertiesArgs.builder
      builder.containerGroupProperties(args(argsBuilder).build)

    /**
     * @param elasticityProfile Specifies elasticity profile of standby container group pools.
     * @return builder
     */
    inline def elasticityProfile(args: Endofunction[com.pulumi.azurenative.standbypool.inputs.StandbyContainerGroupPoolElasticityProfileArgs.Builder]):
        com.pulumi.azurenative.standbypool.StandbyContainerGroupPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.standbypool.inputs.StandbyContainerGroupPoolElasticityProfileArgs.builder
      builder.elasticityProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.standbypool.StandbyVirtualMachinePoolArgs.Builder)
    /**
     * @param elasticityProfile Specifies the elasticity profile of the standby virtual machine pools.
     * @return builder
     */
    inline def elasticityProfile(args: Endofunction[com.pulumi.azurenative.standbypool.inputs.StandbyVirtualMachinePoolElasticityProfileArgs.Builder]):
        com.pulumi.azurenative.standbypool.StandbyVirtualMachinePoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.standbypool.inputs.StandbyVirtualMachinePoolElasticityProfileArgs.builder
      builder.elasticityProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.standbypool.inputs.ContainerGroupPropertiesArgs.Builder)
    /**
     * @param containerGroupProfile Specifies container group profile of standby container groups.
     * @return builder
     */
    inline def containerGroupProfile(args: Endofunction[com.pulumi.azurenative.standbypool.inputs.ContainerGroupProfileArgs.Builder]):
        com.pulumi.azurenative.standbypool.inputs.ContainerGroupPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.standbypool.inputs.ContainerGroupProfileArgs.builder
      builder.containerGroupProfile(args(argsBuilder).build)

    /**
     * @param subnetIds Specifies subnet Ids for container group.
     * @return builder
     */
    inline def subnetIds(args: Endofunction[com.pulumi.azurenative.standbypool.inputs.SubnetArgs.Builder]*):
        com.pulumi.azurenative.standbypool.inputs.ContainerGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.standbypool.inputs.SubnetArgs.builder
      builder.subnetIds(args.map(_(argsBuilder).build)*)
