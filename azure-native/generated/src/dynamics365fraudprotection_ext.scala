package org.ukiba.ko_pulumi
package azurenative

object dynamics365fraudprotection_ext:
  extension (builder: com.pulumi.azurenative.dynamics365fraudprotection.InstanceDetailsArgs.Builder)
    /**
     * @param administration A collection of DFP instance administrators
     * @return builder
     */
    inline def administration(args: Endofunction[com.pulumi.azurenative.dynamics365fraudprotection.inputs.DFPInstanceAdministratorsArgs.Builder]):
        com.pulumi.azurenative.dynamics365fraudprotection.InstanceDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dynamics365fraudprotection.inputs.DFPInstanceAdministratorsArgs.builder
      builder.administration(args(argsBuilder).build)
