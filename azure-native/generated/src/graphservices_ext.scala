package org.ukiba.ko_pulumi
package azurenative

object graphservices_ext:
  extension (builder: com.pulumi.azurenative.graphservices.AccountArgs.Builder)
    /**
     * @param properties Property bag from billing account
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.graphservices.inputs.AccountResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.graphservices.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.graphservices.inputs.AccountResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)
