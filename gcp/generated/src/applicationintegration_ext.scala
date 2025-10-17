package org.ukiba.ko_pulumi
package gcp

object applicationintegration_ext:
  extension (builder: com.pulumi.gcp.applicationintegration.AuthConfigArgs.Builder)
    /**
     * @param clientCertificate Raw client certificate
     * Structure is documented below.
     * @return builder
     */
    inline def clientCertificate(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigClientCertificateArgs.Builder]):
        com.pulumi.gcp.applicationintegration.AuthConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigClientCertificateArgs.builder
      builder.clientCertificate(args(argsBuilder).build)

    /**
     * @param decryptedCredential Raw auth credentials.
     * Structure is documented below.
     * @return builder
     */
    inline def decryptedCredential(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialArgs.Builder]):
        com.pulumi.gcp.applicationintegration.AuthConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialArgs.builder
      builder.decryptedCredential(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.ClientArgs.Builder)
    /**
     * @param cloudKmsConfig Cloud KMS config for AuthModule to encrypt/decrypt credentials.
     * Structure is documented below.
     * @return builder
     */
    inline def cloudKmsConfig(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.ClientCloudKmsConfigArgs.Builder]):
        com.pulumi.gcp.applicationintegration.ClientArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.ClientCloudKmsConfigArgs.builder
      builder.cloudKmsConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialArgs.Builder)
    /**
     * @param authToken Auth token credential.
     * Structure is documented below.
     * @return builder
     */
    inline def authToken(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialAuthTokenArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialAuthTokenArgs.builder
      builder.authToken(args(argsBuilder).build)

    /**
     * @param jwt JWT credential.
     * Structure is documented below.
     * @return builder
     */
    inline def jwt(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialJwtArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialJwtArgs.builder
      builder.jwt(args(argsBuilder).build)

    /**
     * @param oauth2AuthorizationCode OAuth2 authorization code credential.
     * Structure is documented below.
     * @return builder
     */
    inline def oauth2AuthorizationCode(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeArgs.builder
      builder.oauth2AuthorizationCode(args(argsBuilder).build)

    /**
     * @param oauth2ClientCredentials OAuth2 client credentials.
     * Structure is documented below.
     * @return builder
     */
    inline def oauth2ClientCredentials(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsArgs.builder
      builder.oauth2ClientCredentials(args(argsBuilder).build)

    /**
     * @param oidcToken Google OIDC ID Token.
     * Structure is documented below.
     * @return builder
     */
    inline def oidcToken(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOidcTokenArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOidcTokenArgs.builder
      builder.oidcToken(args(argsBuilder).build)

    /**
     * @param serviceAccountCredentials Service account credential.
     * Structure is documented below.
     * @return builder
     */
    inline def serviceAccountCredentials(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialServiceAccountCredentialsArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialServiceAccountCredentialsArgs.builder
      builder.serviceAccountCredentials(args(argsBuilder).build)

    /**
     * @param usernameAndPassword Username and password credential.
     * Structure is documented below.
     * @return builder
     */
    inline def usernameAndPassword(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialUsernameAndPasswordArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialUsernameAndPasswordArgs.builder
      builder.usernameAndPassword(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeArgs.Builder)
    /**
     * @param authParams The auth parameters sent along with the auth code request.
     * @return builder
     */
    inline def authParams(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsArgs.builder
      builder.authParams(args(argsBuilder).build)

    /**
     * @param tokenParams The token parameters sent along with the token request.
     * @return builder
     */
    inline def tokenParams(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsArgs.builder
      builder.tokenParams(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsArgs.Builder)
    /**
     * @param entries A list of parameter map entries.
     * Structure is documented below.
     * @return builder
     */
    inline def entries(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryArgs.Builder]*):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsArgs.Builder =
      def argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryArgs.builder
      builder.entries(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryArgs.Builder)
    /**
     * @param key Key of the map entry.
     * Structure is documented below.
     * @return builder
     */
    inline def key(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryKeyArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryKeyArgs.builder
      builder.key(args(argsBuilder).build)

    /**
     * @param value Value of the map entry.
     * Structure is documented below.
     * @return builder
     */
    inline def value(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryValueArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryValueArgs.builder
      builder.value(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryKeyArgs.Builder)
    /**
     * @param literalValue Passing a literal value
     * Structure is documented below.
     * @return builder
     */
    inline def literalValue(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryKeyLiteralValueArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryKeyArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryKeyLiteralValueArgs.builder
      builder.literalValue(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryValueArgs.Builder)
    /**
     * @param literalValue Passing a literal value
     * Structure is documented below.
     * @return builder
     */
    inline def literalValue(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryValueLiteralValueArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryValueArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeAuthParamsEntryValueLiteralValueArgs.builder
      builder.literalValue(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsArgs.Builder)
    /**
     * @param entries A list of parameter map entries.
     * Structure is documented below.
     * @return builder
     */
    inline def entries(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryArgs.Builder]*):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsArgs.Builder =
      def argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryArgs.builder
      builder.entries(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryArgs.Builder)
    /**
     * @param key Key of the map entry.
     * Structure is documented below.
     * @return builder
     */
    inline def key(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryKeyArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryKeyArgs.builder
      builder.key(args(argsBuilder).build)

    /**
     * @param value Value of the map entry.
     * Structure is documented below.
     * @return builder
     */
    inline def value(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryValueArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryValueArgs.builder
      builder.value(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryKeyArgs.Builder)
    /**
     * @param literalValue Passing a literal value
     * Structure is documented below.
     * @return builder
     */
    inline def literalValue(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryKeyLiteralValueArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryKeyArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryKeyLiteralValueArgs.builder
      builder.literalValue(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryValueArgs.Builder)
    /**
     * @param literalValue Passing a literal value
     * Structure is documented below.
     * @return builder
     */
    inline def literalValue(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryValueLiteralValueArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryValueArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2AuthorizationCodeTokenParamsEntryValueLiteralValueArgs.builder
      builder.literalValue(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsArgs.Builder)
    /**
     * @param tokenParams Token parameters for the auth request.
     * @return builder
     */
    inline def tokenParams(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsArgs.builder
      builder.tokenParams(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsArgs.Builder)
    /**
     * @param entries A list of parameter map entries.
     * Structure is documented below.
     * @return builder
     */
    inline def entries(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryArgs.Builder]*):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsArgs.Builder =
      def argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryArgs.builder
      builder.entries(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryArgs.Builder)
    /**
     * @param key Key of the map entry.
     * Structure is documented below.
     * @return builder
     */
    inline def key(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryKeyArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryKeyArgs.builder
      builder.key(args(argsBuilder).build)

    /**
     * @param value Value of the map entry.
     * Structure is documented below.
     * @return builder
     */
    inline def value(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryValueArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryValueArgs.builder
      builder.value(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryKeyArgs.Builder)
    /**
     * @param literalValue Passing a literal value
     * Structure is documented below.
     * @return builder
     */
    inline def literalValue(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryKeyLiteralValueArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryKeyArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryKeyLiteralValueArgs.builder
      builder.literalValue(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryValueArgs.Builder)
    /**
     * @param literalValue Passing a literal value
     * Structure is documented below.
     * @return builder
     */
    inline def literalValue(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryValueLiteralValueArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryValueArgs.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialOauth2ClientCredentialsTokenParamsEntryValueLiteralValueArgs.builder
      builder.literalValue(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.AuthConfigState.Builder)
    /**
     * @param clientCertificate Raw client certificate
     * Structure is documented below.
     * @return builder
     */
    inline def clientCertificate(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigClientCertificateArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigState.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigClientCertificateArgs.builder
      builder.clientCertificate(args(argsBuilder).build)

    /**
     * @param decryptedCredential Raw auth credentials.
     * Structure is documented below.
     * @return builder
     */
    inline def decryptedCredential(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.AuthConfigState.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.AuthConfigDecryptedCredentialArgs.builder
      builder.decryptedCredential(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.applicationintegration.inputs.ClientState.Builder)
    /**
     * @param cloudKmsConfig Cloud KMS config for AuthModule to encrypt/decrypt credentials.
     * Structure is documented below.
     * @return builder
     */
    inline def cloudKmsConfig(args: Endofunction[com.pulumi.gcp.applicationintegration.inputs.ClientCloudKmsConfigArgs.Builder]):
        com.pulumi.gcp.applicationintegration.inputs.ClientState.Builder =
      val argsBuilder = com.pulumi.gcp.applicationintegration.inputs.ClientCloudKmsConfigArgs.builder
      builder.cloudKmsConfig(args(argsBuilder).build)
