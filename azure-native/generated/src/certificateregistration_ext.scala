package org.ukiba.ko_pulumi
package azurenative

object certificateregistration_ext:
  extension (builder: com.pulumi.azurenative.certificateregistration.AppServiceCertificateOrderArgs.Builder)
    /**
     * @param certificates State of the Key Vault secret.
     * @return builder
     */
    inline def certificates(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.certificateregistration.inputs.AppServiceCertificateArgs.Builder, com.pulumi.azurenative.certificateregistration.inputs.AppServiceCertificateArgs]]):
        com.pulumi.azurenative.certificateregistration.AppServiceCertificateOrderArgs.Builder =
      builder.certificates(entries(MapEntries.empty(args => args(com.pulumi.azurenative.certificateregistration.inputs.AppServiceCertificateArgs.builder).build)).asJava)
