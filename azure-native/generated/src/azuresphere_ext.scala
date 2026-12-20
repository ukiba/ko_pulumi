package org.ukiba.ko_pulumi
package azurenative

object azuresphere_ext:
  extension (builder: com.pulumi.azurenative.azuresphere.DeploymentArgs.Builder)
    /**
     * @param deployedImages Images deployed
     * @return builder
     */
    inline def deployedImages(args: Endofunction[com.pulumi.azurenative.azuresphere.inputs.ImageArgs.Builder]*):
        com.pulumi.azurenative.azuresphere.DeploymentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azuresphere.inputs.ImageArgs.builder
      builder.deployedImages(args.map(_(argsBuilder).build)*)
