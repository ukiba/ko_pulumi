package org.ukiba.ko_pulumi
package azurenative

object iotfirmwaredefense_ext:
  extension (builder: com.pulumi.azurenative.iotfirmwaredefense.FirmwareArgs.Builder)
    /**
     * @param statusMessages A list of errors or other messages generated during firmware analysis
     * @return builder
     */
    inline def statusMessages(args: Endofunction[com.pulumi.azurenative.iotfirmwaredefense.inputs.StatusMessageArgs.Builder]*):
        com.pulumi.azurenative.iotfirmwaredefense.FirmwareArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iotfirmwaredefense.inputs.StatusMessageArgs.builder
      builder.statusMessages(args.map(_(argsBuilder).build)*)
