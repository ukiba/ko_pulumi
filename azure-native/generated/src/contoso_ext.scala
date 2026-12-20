package org.ukiba.ko_pulumi
package azurenative

object contoso_ext:
  extension (builder: com.pulumi.azurenative.contoso.EmployeeArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.contoso.inputs.EmployeePropertiesArgs.Builder]):
        com.pulumi.azurenative.contoso.EmployeeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.contoso.inputs.EmployeePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)
