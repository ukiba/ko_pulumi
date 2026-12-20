package org.ukiba.ko_pulumi
package azurenative

object secretsynccontroller_ext:
  extension (builder: com.pulumi.azurenative.secretsynccontroller.AzureKeyVaultSecretProviderClassArgs.Builder)
    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.secretsynccontroller.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.secretsynccontroller.AzureKeyVaultSecretProviderClassArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.secretsynccontroller.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.secretsynccontroller.SecretSyncArgs.Builder)
    /**
     * @param extendedLocation The complex type of the extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.secretsynccontroller.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.secretsynccontroller.SecretSyncArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.secretsynccontroller.inputs.AzureResourceManagerCommonTypesExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param objectSecretMapping An array of SecretObjectData that maps secret data from the external secret provider to the Kubernetes secret. Each entry specifies the source secret in the external provider and the corresponding key in the Kubernetes secret.
     * @return builder
     */
    inline def objectSecretMapping(args: Endofunction[com.pulumi.azurenative.secretsynccontroller.inputs.KubernetesSecretObjectMappingArgs.Builder]*):
        com.pulumi.azurenative.secretsynccontroller.SecretSyncArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.secretsynccontroller.inputs.KubernetesSecretObjectMappingArgs.builder
      builder.objectSecretMapping(args.map(_(argsBuilder).build)*)
