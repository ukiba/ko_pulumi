package org.ukiba.ko_pulumi
package azurenative

object loadtestservice_ext:
  extension (builder: com.pulumi.azurenative.loadtestservice.LoadTestArgs.Builder)
    /**
     * @param encryption CMK Encryption property.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.loadtestservice.inputs.EncryptionPropertiesArgs.Builder]):
        com.pulumi.azurenative.loadtestservice.LoadTestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.loadtestservice.inputs.EncryptionPropertiesArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.loadtestservice.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.loadtestservice.LoadTestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.loadtestservice.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.loadtestservice.inputs.EncryptionPropertiesArgs.Builder)
    /**
     * @param identity All identity configuration for Customer-managed key settings defining which identity should be used to auth to Key Vault.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.loadtestservice.inputs.EncryptionPropertiesIdentityArgs.Builder]):
        com.pulumi.azurenative.loadtestservice.inputs.EncryptionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.loadtestservice.inputs.EncryptionPropertiesIdentityArgs.builder
      builder.identity(args(argsBuilder).build)
