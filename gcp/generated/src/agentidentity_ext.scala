package org.ukiba.ko_pulumi
package gcp

object agentidentity_ext:
  extension (builder: com.pulumi.gcp.agentidentity.AuthProviderArgs.Builder)
    /**
     * @param authProviderTypeParams AuthProvider type specific parameters.
     * Required when creating an auth_provider.
     * Structure is documented below.
     * @return builder
     */
    inline def authProviderTypeParams(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsArgs.Builder]):
        com.pulumi.gcp.agentidentity.AuthProviderArgs.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsArgs.builder
      builder.authProviderTypeParams(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.agentidentity.AuthProviderIamBindingArgs.Builder)
    inline def condition(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderIamBindingConditionArgs.Builder]):
        com.pulumi.gcp.agentidentity.AuthProviderIamBindingArgs.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderIamBindingConditionArgs.builder
      builder.condition(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.agentidentity.AuthProviderIamMemberArgs.Builder)
    inline def condition(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderIamMemberConditionArgs.Builder]):
        com.pulumi.gcp.agentidentity.AuthProviderIamMemberArgs.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderIamMemberConditionArgs.builder
      builder.condition(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsArgs.Builder)
    /**
     * @param apiKey Message describing ApiKeyParams object.
     * Structure is documented below.
     * @return builder
     */
    inline def apiKey(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsApiKeyArgs.Builder]):
        com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsApiKeyArgs.builder
      builder.apiKey(args(argsBuilder).build)

    /**
     * @param connectorReferenceAuthProvider Parameters for Connector Reference authentication.
     * Structure is documented below.
     * @return builder
     */
    inline def connectorReferenceAuthProvider(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsConnectorReferenceAuthProviderArgs.Builder]):
        com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsConnectorReferenceAuthProviderArgs.builder
      builder.connectorReferenceAuthProvider(args(argsBuilder).build)

    /**
     * @param geAuthProviders (Output)
     * Message describing GeminiEnterpriseAuthProviderParams object.
     * Since GeminiEnterpriseAuthProviderParams currently takes no subfields, defining this empty block selects the geAuthProvider type.
     * @return builder
     */
    inline def geAuthProviders(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsGeAuthProviderArgs.Builder]*):
        com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsArgs.Builder =
      def argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsGeAuthProviderArgs.builder
      builder.geAuthProviders(args.map(_(argsBuilder).build)*)

    /**
     * @param threeLeggedOauth Message describing ThreeLeggedOAuth object.
     * Structure is documented below.
     * @return builder
     */
    inline def threeLeggedOauth(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsThreeLeggedOauthArgs.Builder]):
        com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsThreeLeggedOauthArgs.builder
      builder.threeLeggedOauth(args(argsBuilder).build)

    /**
     * @param twoLeggedOauth Message describing TwoLeggedOAuth object.
     * Structure is documented below.
     * @return builder
     */
    inline def twoLeggedOauth(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsTwoLeggedOauthArgs.Builder]):
        com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsTwoLeggedOauthArgs.builder
      builder.twoLeggedOauth(args(argsBuilder).build)

    /**
     * @param xaaAuthProvider Parameters for Cross-App Access authentication.
     * Structure is documented below.
     * @return builder
     */
    inline def xaaAuthProvider(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderArgs.Builder]):
        com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderArgs.builder
      builder.xaaAuthProvider(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderArgs.Builder)
    /**
     * @param clientAssertionJwtAuth Option 2: Authenticate using a standard `clientId` and a Client Assertion JWT.
     * Structure is documented below.
     * @return builder
     */
    inline def clientAssertionJwtAuth(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderClientAssertionJwtAuthArgs.Builder]):
        com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderArgs.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderClientAssertionJwtAuthArgs.builder
      builder.clientAssertionJwtAuth(args(argsBuilder).build)

    /**
     * @param clientSecretAuth Option 1: Authenticate using a standard `clientId` and `clientSecret`.
     * Structure is documented below.
     * @return builder
     */
    inline def clientSecretAuth(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderClientSecretAuthArgs.Builder]):
        com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderArgs.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderClientSecretAuthArgs.builder
      builder.clientSecretAuth(args(argsBuilder).build)

    /**
     * @param customIssuer Configuration for a custom or third-party authorization server issuer.
     * Structure is documented below.
     * @return builder
     */
    inline def customIssuer(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderCustomIssuerArgs.Builder]):
        com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderArgs.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderCustomIssuerArgs.builder
      builder.customIssuer(args(argsBuilder).build)

    /**
     * @param idTokenInput Configuration for when the input is an ID token.
     * Structure is documented below.
     * @return builder
     */
    inline def idTokenInput(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderIdTokenInputArgs.Builder]):
        com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderArgs.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsXaaAuthProviderIdTokenInputArgs.builder
      builder.idTokenInput(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.agentidentity.inputs.AuthProviderIamBindingState.Builder)
    inline def condition(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderIamBindingConditionArgs.Builder]):
        com.pulumi.gcp.agentidentity.inputs.AuthProviderIamBindingState.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderIamBindingConditionArgs.builder
      builder.condition(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.agentidentity.inputs.AuthProviderIamMemberState.Builder)
    inline def condition(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderIamMemberConditionArgs.Builder]):
        com.pulumi.gcp.agentidentity.inputs.AuthProviderIamMemberState.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderIamMemberConditionArgs.builder
      builder.condition(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.agentidentity.inputs.AuthProviderState.Builder)
    /**
     * @param authProviderTypeParams AuthProvider type specific parameters.
     * Required when creating an auth_provider.
     * Structure is documented below.
     * @return builder
     */
    inline def authProviderTypeParams(args: Endofunction[com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsArgs.Builder]):
        com.pulumi.gcp.agentidentity.inputs.AuthProviderState.Builder =
      val argsBuilder = com.pulumi.gcp.agentidentity.inputs.AuthProviderAuthProviderTypeParamsArgs.builder
      builder.authProviderTypeParams(args(argsBuilder).build)
