package org.ukiba.ko_pulumi
package azurenative

object attestation_ext:
  extension (builder: com.pulumi.azurenative.attestation.AttestationProviderArgs.Builder)
    /**
     * @param properties Properties of the attestation provider
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.attestation.inputs.AttestationServiceCreationSpecificParamsArgs.Builder]):
        com.pulumi.azurenative.attestation.AttestationProviderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.attestation.inputs.AttestationServiceCreationSpecificParamsArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.attestation.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.attestation.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.attestation.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.attestation.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.attestation.inputs.AttestationServiceCreationSpecificParamsArgs.Builder)
    /**
     * @param policySigningCertificates JSON Web Key Set defining a set of X.509 Certificates that will represent the parent certificate for the signing certificate used for policy operations
     * @return builder
     */
    inline def policySigningCertificates(args: Endofunction[com.pulumi.azurenative.attestation.inputs.JsonWebKeySetArgs.Builder]):
        com.pulumi.azurenative.attestation.inputs.AttestationServiceCreationSpecificParamsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.attestation.inputs.JsonWebKeySetArgs.builder
      builder.policySigningCertificates(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.attestation.inputs.JsonWebKeySetArgs.Builder)
    /**
     * @param keys The value of the &#34;keys&#34; parameter is an array of JWK values.  By
     * default, the order of the JWK values within the array does not imply
     * an order of preference among them, although applications of JWK Sets
     * can choose to assign a meaning to the order for their purposes, if
     * desired.
     * @return builder
     */
    inline def keys(args: Endofunction[com.pulumi.azurenative.attestation.inputs.JsonWebKeyArgs.Builder]*):
        com.pulumi.azurenative.attestation.inputs.JsonWebKeySetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.attestation.inputs.JsonWebKeyArgs.builder
      builder.keys(args.map(_(argsBuilder).build)*)
