package org.ukiba.ko_pulumi
package azurenative

object openenergyplatform_ext:
  extension (builder: com.pulumi.azurenative.openenergyplatform.EnergyServiceArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.openenergyplatform.inputs.EnergyServicePropertiesArgs.Builder]):
        com.pulumi.azurenative.openenergyplatform.EnergyServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.openenergyplatform.inputs.EnergyServicePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.openenergyplatform.inputs.EnergyServicePropertiesArgs.Builder)
    inline def dataPartitionNames(args: Endofunction[com.pulumi.azurenative.openenergyplatform.inputs.DataPartitionNamesArgs.Builder]*):
        com.pulumi.azurenative.openenergyplatform.inputs.EnergyServicePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.openenergyplatform.inputs.DataPartitionNamesArgs.builder
      builder.dataPartitionNames(args.map(_(argsBuilder).build)*)
