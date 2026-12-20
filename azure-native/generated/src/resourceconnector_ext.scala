package org.ukiba.ko_pulumi
package azurenative

object resourceconnector_ext:
  extension (builder: com.pulumi.azurenative.resourceconnector.ApplianceArgs.Builder)
    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.resourceconnector.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.resourceconnector.ApplianceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resourceconnector.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param infrastructureConfig Contains infrastructure information about the Appliance
     * @return builder
     */
    inline def infrastructureConfig(args: Endofunction[com.pulumi.azurenative.resourceconnector.inputs.AppliancePropertiesInfrastructureConfigArgs.Builder]):
        com.pulumi.azurenative.resourceconnector.ApplianceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resourceconnector.inputs.AppliancePropertiesInfrastructureConfigArgs.builder
      builder.infrastructureConfig(args(argsBuilder).build)
