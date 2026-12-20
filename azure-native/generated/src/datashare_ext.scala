package org.ukiba.ko_pulumi
package azurenative

object datashare_ext:
  extension (builder: com.pulumi.azurenative.datashare.AccountArgs.Builder)
    /**
     * @param identity Identity Info on the Account
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.datashare.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.datashare.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datashare.KustoTableDataSetArgs.Builder)
    /**
     * @param tableLevelSharingProperties Table level sharing properties for kusto database
     * @return builder
     */
    inline def tableLevelSharingProperties(args: Endofunction[com.pulumi.azurenative.datashare.inputs.TableLevelSharingPropertiesArgs.Builder]):
        com.pulumi.azurenative.datashare.KustoTableDataSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.TableLevelSharingPropertiesArgs.builder
      builder.tableLevelSharingProperties(args(argsBuilder).build)
