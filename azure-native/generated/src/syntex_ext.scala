package org.ukiba.ko_pulumi
package azurenative

object syntex_ext:
  extension (builder: com.pulumi.azurenative.syntex.DocumentProcessorArgs.Builder)
    /**
     * @param properties Document processor properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.syntex.inputs.DocumentProcessorPropertiesArgs.Builder]):
        com.pulumi.azurenative.syntex.DocumentProcessorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.syntex.inputs.DocumentProcessorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)
