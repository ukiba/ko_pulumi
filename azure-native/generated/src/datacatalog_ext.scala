package org.ukiba.ko_pulumi
package azurenative

object datacatalog_ext:
  extension (builder: com.pulumi.azurenative.datacatalog.ADCCatalogArgs.Builder)
    /**
     * @param admins Azure data catalog admin list.
     * @return builder
     */
    inline def admins(args: Endofunction[com.pulumi.azurenative.datacatalog.inputs.PrincipalsArgs.Builder]*):
        com.pulumi.azurenative.datacatalog.ADCCatalogArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datacatalog.inputs.PrincipalsArgs.builder
      builder.admins(args.map(_(argsBuilder).build)*)

    /**
     * @param users Azure data catalog user list.
     * @return builder
     */
    inline def users(args: Endofunction[com.pulumi.azurenative.datacatalog.inputs.PrincipalsArgs.Builder]*):
        com.pulumi.azurenative.datacatalog.ADCCatalogArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datacatalog.inputs.PrincipalsArgs.builder
      builder.users(args.map(_(argsBuilder).build)*)
