package org.ukiba.ko_pulumi
package azurenative

object manufacturingplatform_ext:
  extension (builder: com.pulumi.azurenative.manufacturingplatform.ManufacturingDataServiceArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.manufacturingplatform.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.manufacturingplatform.ManufacturingDataServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.manufacturingplatform.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.manufacturingplatform.inputs.MdsResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.manufacturingplatform.ManufacturingDataServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.manufacturingplatform.inputs.MdsResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku The SKU (Stock Keeping Unit) assigned to this resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.manufacturingplatform.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.manufacturingplatform.ManufacturingDataServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.manufacturingplatform.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.manufacturingplatform.inputs.MdsResourcePropertiesArgs.Builder)
    /**
     * @param cmkProfile Profile of CMK Settings.
     * @return builder
     */
    inline def cmkProfile(args: Endofunction[com.pulumi.azurenative.manufacturingplatform.inputs.CmkProfileArgs.Builder]):
        com.pulumi.azurenative.manufacturingplatform.inputs.MdsResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.manufacturingplatform.inputs.CmkProfileArgs.builder
      builder.cmkProfile(args(argsBuilder).build)

    /**
     * @param denyAssignmentExclusions Deny Assignments exclusion list.
     * @return builder
     */
    inline def denyAssignmentExclusions(args: Endofunction[com.pulumi.azurenative.manufacturingplatform.inputs.DenyAssignmentExclusionArgs.Builder]*):
        com.pulumi.azurenative.manufacturingplatform.inputs.MdsResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.manufacturingplatform.inputs.DenyAssignmentExclusionArgs.builder
      builder.denyAssignmentExclusions(args.map(_(argsBuilder).build)*)

    /**
     * @param fabricProfile Profile of Fabric resources.
     * @return builder
     */
    inline def fabricProfile(args: Endofunction[com.pulumi.azurenative.manufacturingplatform.inputs.FabricProfileArgs.Builder]):
        com.pulumi.azurenative.manufacturingplatform.inputs.MdsResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.manufacturingplatform.inputs.FabricProfileArgs.builder
      builder.fabricProfile(args(argsBuilder).build)

    /**
     * @param openAIProfile Profile of OpenAI Resource.
     * @return builder
     */
    inline def openAIProfile(args: Endofunction[com.pulumi.azurenative.manufacturingplatform.inputs.OpenAIProfileArgs.Builder]):
        com.pulumi.azurenative.manufacturingplatform.inputs.MdsResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.manufacturingplatform.inputs.OpenAIProfileArgs.builder
      builder.openAIProfile(args(argsBuilder).build)

    /**
     * @param userManagedOpenAIProfile Profile of User Managed OpenAI Resource.
     * @return builder
     */
    inline def userManagedOpenAIProfile(args: Endofunction[com.pulumi.azurenative.manufacturingplatform.inputs.UserManagedOpenAIProfileArgs.Builder]):
        com.pulumi.azurenative.manufacturingplatform.inputs.MdsResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.manufacturingplatform.inputs.UserManagedOpenAIProfileArgs.builder
      builder.userManagedOpenAIProfile(args(argsBuilder).build)
