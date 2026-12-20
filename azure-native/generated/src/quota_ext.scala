package org.ukiba.ko_pulumi
package azurenative

object quota_ext:
  extension (builder: com.pulumi.azurenative.quota.GroupQuotaArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.quota.inputs.GroupQuotasEntityPropertiesArgs.Builder]):
        com.pulumi.azurenative.quota.GroupQuotaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.quota.inputs.GroupQuotasEntityPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)
