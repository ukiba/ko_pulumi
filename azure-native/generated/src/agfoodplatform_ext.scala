package org.ukiba.ko_pulumi
package azurenative

object agfoodplatform_ext:
  extension (builder: com.pulumi.azurenative.agfoodplatform.DataConnectorArgs.Builder)
    /**
     * @param properties DataConnector Properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.DataConnectorPropertiesArgs.Builder]):
        com.pulumi.azurenative.agfoodplatform.DataConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.DataConnectorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.agfoodplatform.DataManagerForAgricultureResourceArgs.Builder)
    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.agfoodplatform.DataManagerForAgricultureResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sensorIntegration Sensor integration request model.
     * @return builder
     */
    inline def sensorIntegration(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.SensorIntegrationArgs.Builder]):
        com.pulumi.azurenative.agfoodplatform.DataManagerForAgricultureResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.SensorIntegrationArgs.builder
      builder.sensorIntegration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.agfoodplatform.ExtensionArgs.Builder)
    /**
     * @param additionalApiProperties Additional Api Properties.
     * @return builder
     */
    inline def additionalApiProperties(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.agfoodplatform.inputs.ApiPropertiesArgs.Builder, com.pulumi.azurenative.agfoodplatform.inputs.ApiPropertiesArgs]]):
        com.pulumi.azurenative.agfoodplatform.ExtensionArgs.Builder =
      builder.additionalApiProperties(entries(MapEntries.empty(args => args(com.pulumi.azurenative.agfoodplatform.inputs.ApiPropertiesArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.agfoodplatform.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.agfoodplatform.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.agfoodplatform.SolutionArgs.Builder)
    /**
     * @param properties Solution resource properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.SolutionPropertiesArgs.Builder]):
        com.pulumi.azurenative.agfoodplatform.SolutionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.SolutionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.agfoodplatform.inputs.ApiKeyAuthCredentialsArgs.Builder)
    /**
     * @param apiKey Properties of the key vault.
     * @return builder
     */
    inline def apiKey(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.agfoodplatform.inputs.ApiKeyAuthCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.KeyVaultPropertiesArgs.builder
      builder.apiKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.agfoodplatform.inputs.OAuthClientCredentialsArgs.Builder)
    /**
     * @param clientSecret Properties of the key vault.
     * @return builder
     */
    inline def clientSecret(args: Endofunction[com.pulumi.azurenative.agfoodplatform.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.agfoodplatform.inputs.OAuthClientCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.agfoodplatform.inputs.KeyVaultPropertiesArgs.builder
      builder.clientSecret(args(argsBuilder).build)
