package org.ukiba.ko_pulumi
package azurenative

object virtualmachineimages_ext:
  extension (builder: com.pulumi.azurenative.virtualmachineimages.VirtualMachineImageTemplateArgs.Builder)
    /**
     * @param autoRun Indicates whether or not to automatically run the image template build on template creation or update.
     * @return builder
     */
    inline def autoRun(args: Endofunction[com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplateAutoRunArgs.Builder]):
        com.pulumi.azurenative.virtualmachineimages.VirtualMachineImageTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplateAutoRunArgs.builder
      builder.autoRun(args(argsBuilder).build)

    /**
     * @param errorHandling Error handling options upon a build failure
     * @return builder
     */
    inline def errorHandling(args: Endofunction[com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplatePropertiesErrorHandlingArgs.Builder]):
        com.pulumi.azurenative.virtualmachineimages.VirtualMachineImageTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplatePropertiesErrorHandlingArgs.builder
      builder.errorHandling(args(argsBuilder).build)

    /**
     * @param identity The identity of the image template, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplateIdentityArgs.Builder]):
        com.pulumi.azurenative.virtualmachineimages.VirtualMachineImageTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplateIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param optimize Specifies optimization to be performed on image.
     * @return builder
     */
    inline def optimize(args: Endofunction[com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplatePropertiesOptimizeArgs.Builder]):
        com.pulumi.azurenative.virtualmachineimages.VirtualMachineImageTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplatePropertiesOptimizeArgs.builder
      builder.optimize(args(argsBuilder).build)

    /**
     * @param validate Configuration options and list of validations to be performed on the resulting image.
     * @return builder
     */
    inline def validate(args: Endofunction[com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplatePropertiesValidateArgs.Builder]):
        com.pulumi.azurenative.virtualmachineimages.VirtualMachineImageTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplatePropertiesValidateArgs.builder
      builder.validate(args(argsBuilder).build)

    /**
     * @param vmProfile Describes how virtual machine is set up to build images
     * @return builder
     */
    inline def vmProfile(args: Endofunction[com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplateVmProfileArgs.Builder]):
        com.pulumi.azurenative.virtualmachineimages.VirtualMachineImageTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplateVmProfileArgs.builder
      builder.vmProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplatePlatformImageSourceArgs.Builder)
    /**
     * @param planInfo Optional configuration of purchase plan for platform image.
     * @return builder
     */
    inline def planInfo(args: Endofunction[com.pulumi.azurenative.virtualmachineimages.inputs.PlatformImagePurchasePlanArgs.Builder]):
        com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplatePlatformImageSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.virtualmachineimages.inputs.PlatformImagePurchasePlanArgs.builder
      builder.planInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplatePropertiesOptimizeArgs.Builder)
    /**
     * @param vmBoot Optimization is applied on the image for a faster VM boot.
     * @return builder
     */
    inline def vmBoot(args: Endofunction[com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplatePropertiesVmBootArgs.Builder]):
        com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplatePropertiesOptimizeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplatePropertiesVmBootArgs.builder
      builder.vmBoot(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplateSharedImageDistributorArgs.Builder)
    /**
     * @param targetRegions The target regions where the distributed Image Version is going to be replicated to. This object supersedes replicationRegions and can be specified only if replicationRegions is not specified.
     * @return builder
     */
    inline def targetRegions(args: Endofunction[com.pulumi.azurenative.virtualmachineimages.inputs.TargetRegionArgs.Builder]*):
        com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplateSharedImageDistributorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.virtualmachineimages.inputs.TargetRegionArgs.builder
      builder.targetRegions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplateVmProfileArgs.Builder)
    /**
     * @param vnetConfig Optional configuration of the virtual network to use to deploy the build VM and validation VM in. Omit if no specific virtual network needs to be used.
     * @return builder
     */
    inline def vnetConfig(args: Endofunction[com.pulumi.azurenative.virtualmachineimages.inputs.VirtualNetworkConfigArgs.Builder]):
        com.pulumi.azurenative.virtualmachineimages.inputs.ImageTemplateVmProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.virtualmachineimages.inputs.VirtualNetworkConfigArgs.builder
      builder.vnetConfig(args(argsBuilder).build)
