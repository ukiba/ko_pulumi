package org.ukiba.ko_pulumi
package azurenative

object widget_ext:
  extension (builder: com.pulumi.azurenative.widget.EmployeeArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.widget.inputs.EmployeePropertiesArgs.Builder]):
        com.pulumi.azurenative.widget.EmployeeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.widget.inputs.EmployeePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)
