package org.ukiba.ko_pulumi
package azurenative

object confidentialledger_ext:
  extension (builder: com.pulumi.azurenative.confidentialledger.LedgerArgs.Builder)
    /**
     * @param properties Properties of Confidential Ledger Resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.confidentialledger.inputs.LedgerPropertiesArgs.Builder]):
        com.pulumi.azurenative.confidentialledger.LedgerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confidentialledger.inputs.LedgerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.confidentialledger.ManagedCCFArgs.Builder)
    /**
     * @param properties Properties of Managed CCF Resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.confidentialledger.inputs.ManagedCCFPropertiesArgs.Builder]):
        com.pulumi.azurenative.confidentialledger.ManagedCCFArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confidentialledger.inputs.ManagedCCFPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.confidentialledger.inputs.LedgerPropertiesArgs.Builder)
    /**
     * @param aadBasedSecurityPrincipals Array of all AAD based Security Principals.
     * @return builder
     */
    inline def aadBasedSecurityPrincipals(args: Endofunction[com.pulumi.azurenative.confidentialledger.inputs.AADBasedSecurityPrincipalArgs.Builder]*):
        com.pulumi.azurenative.confidentialledger.inputs.LedgerPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.confidentialledger.inputs.AADBasedSecurityPrincipalArgs.builder
      builder.aadBasedSecurityPrincipals(args.map(_(argsBuilder).build)*)

    /**
     * @param certBasedSecurityPrincipals Array of all cert based Security Principals.
     * @return builder
     */
    inline def certBasedSecurityPrincipals(args: Endofunction[com.pulumi.azurenative.confidentialledger.inputs.CertBasedSecurityPrincipalArgs.Builder]*):
        com.pulumi.azurenative.confidentialledger.inputs.LedgerPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.confidentialledger.inputs.CertBasedSecurityPrincipalArgs.builder
      builder.certBasedSecurityPrincipals(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.confidentialledger.inputs.ManagedCCFPropertiesArgs.Builder)
    /**
     * @param deploymentType Deployment Type of Managed CCF
     * @return builder
     */
    inline def deploymentType(args: Endofunction[com.pulumi.azurenative.confidentialledger.inputs.DeploymentTypeArgs.Builder]):
        com.pulumi.azurenative.confidentialledger.inputs.ManagedCCFPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.confidentialledger.inputs.DeploymentTypeArgs.builder
      builder.deploymentType(args(argsBuilder).build)

    /**
     * @param memberIdentityCertificates List of member identity certificates for  Managed CCF
     * @return builder
     */
    inline def memberIdentityCertificates(args: Endofunction[com.pulumi.azurenative.confidentialledger.inputs.MemberIdentityCertificateArgs.Builder]*):
        com.pulumi.azurenative.confidentialledger.inputs.ManagedCCFPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.confidentialledger.inputs.MemberIdentityCertificateArgs.builder
      builder.memberIdentityCertificates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.confidentialledger.inputs.MemberIdentityCertificateArgs.Builder)
    inline def tags(args: Endofunction[com.pulumi.azurenative.confidentialledger.inputs.CertificateTagsArgs.Builder]*):
        com.pulumi.azurenative.confidentialledger.inputs.MemberIdentityCertificateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.confidentialledger.inputs.CertificateTagsArgs.builder
      builder.tags(args.map(_(argsBuilder).build)*)
