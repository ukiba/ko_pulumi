package org.ukiba.ko_pulumi
package azurenative

object agricultureplatform_ext:
  extension (builder: com.pulumi.azurenative.agricultureplatform.AgriServiceArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.agricultureplatform.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.agricultureplatform.AgriServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.agricultureplatform.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.agricultureplatform.inputs.AgriServiceResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.agricultureplatform.AgriServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.agricultureplatform.inputs.AgriServiceResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku The SKU (Stock Keeping Unit) assigned to this resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.agricultureplatform.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.agricultureplatform.AgriServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.agricultureplatform.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.agricultureplatform.inputs.AgriServiceResourcePropertiesArgs.Builder)
    /**
     * @param dataConnectorCredentials Data connector credentials of AgriService instance.
     * @return builder
     */
    inline def dataConnectorCredentials(args: Endofunction[com.pulumi.azurenative.agricultureplatform.inputs.DataConnectorCredentialMapArgs.Builder]*):
        com.pulumi.azurenative.agricultureplatform.inputs.AgriServiceResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.agricultureplatform.inputs.DataConnectorCredentialMapArgs.builder
      builder.dataConnectorCredentials(args.map(_(argsBuilder).build)*)

    /**
     * @param installedSolutions AgriService installed solutions.
     * @return builder
     */
    inline def installedSolutions(args: Endofunction[com.pulumi.azurenative.agricultureplatform.inputs.InstalledSolutionMapArgs.Builder]*):
        com.pulumi.azurenative.agricultureplatform.inputs.AgriServiceResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.agricultureplatform.inputs.InstalledSolutionMapArgs.builder
      builder.installedSolutions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.agricultureplatform.inputs.DataConnectorCredentialMapArgs.Builder)
    /**
     * @param value The data connector credential value.
     * @return builder
     */
    inline def value(args: Endofunction[com.pulumi.azurenative.agricultureplatform.inputs.DataConnectorCredentialsArgs.Builder]):
        com.pulumi.azurenative.agricultureplatform.inputs.DataConnectorCredentialMapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.agricultureplatform.inputs.DataConnectorCredentialsArgs.builder
      builder.value(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.agricultureplatform.inputs.InstalledSolutionMapArgs.Builder)
    /**
     * @param value The installed solution value.
     * @return builder
     */
    inline def value(args: Endofunction[com.pulumi.azurenative.agricultureplatform.inputs.SolutionArgs.Builder]):
        com.pulumi.azurenative.agricultureplatform.inputs.InstalledSolutionMapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.agricultureplatform.inputs.SolutionArgs.builder
      builder.value(args(argsBuilder).build)
