package org.ukiba.ko_pulumi
package azurenative

object search_ext:
  extension (builder: com.pulumi.azurenative.search.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties Describes the properties of an existing private endpoint connection to the Azure AI Search service.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.search.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.search.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.search.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.search.ServiceArgs.Builder)
    /**
     * @param authOptions Defines the options for how the data plane API of a search service authenticates requests. This cannot be set if &#39;disableLocalAuth&#39; is set to true.
     * @return builder
     */
    inline def authOptions(args: Endofunction[com.pulumi.azurenative.search.inputs.DataPlaneAuthOptionsArgs.Builder]):
        com.pulumi.azurenative.search.ServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.search.inputs.DataPlaneAuthOptionsArgs.builder
      builder.authOptions(args(argsBuilder).build)

    /**
     * @param encryptionWithCmk Specifies any policy regarding encryption of resources (such as indexes) using customer manager keys within a search service.
     * @return builder
     */
    inline def encryptionWithCmk(args: Endofunction[com.pulumi.azurenative.search.inputs.EncryptionWithCmkArgs.Builder]):
        com.pulumi.azurenative.search.ServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.search.inputs.EncryptionWithCmkArgs.builder
      builder.encryptionWithCmk(args(argsBuilder).build)

    /**
     * @param identity The identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.search.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.search.ServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.search.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkRuleSet Network specific rules that determine how the Azure AI Search service may be reached.
     * @return builder
     */
    inline def networkRuleSet(args: Endofunction[com.pulumi.azurenative.search.inputs.NetworkRuleSetArgs.Builder]):
        com.pulumi.azurenative.search.ServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.search.inputs.NetworkRuleSetArgs.builder
      builder.networkRuleSet(args(argsBuilder).build)

    /**
     * @param sku The SKU of the search service, which determines price tier and capacity limits. This property is required when creating a new search service.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.search.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.search.ServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.search.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.search.SharedPrivateLinkResourceArgs.Builder)
    /**
     * @param properties Describes the properties of a shared private link resource managed by the Azure AI Search service.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.search.inputs.SharedPrivateLinkResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.search.SharedPrivateLinkResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.search.inputs.SharedPrivateLinkResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.search.inputs.DataPlaneAuthOptionsArgs.Builder)
    /**
     * @param aadOrApiKey Indicates that either the API key or an access token from a Microsoft Entra ID tenant can be used for authentication.
     * @return builder
     */
    inline def aadOrApiKey(args: Endofunction[com.pulumi.azurenative.search.inputs.DataPlaneAadOrApiKeyAuthOptionArgs.Builder]):
        com.pulumi.azurenative.search.inputs.DataPlaneAuthOptionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.search.inputs.DataPlaneAadOrApiKeyAuthOptionArgs.builder
      builder.aadOrApiKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.search.inputs.NetworkRuleSetArgs.Builder)
    /**
     * @param ipRules A list of IP restriction rules that defines the inbound network(s) with allowing access to the search service endpoint. At the meantime, all other public IP networks are blocked by the firewall. These restriction rules are applied only when the &#39;publicNetworkAccess&#39; of the search service is &#39;enabled&#39;; otherwise, traffic over public interface is not allowed even with any public IP rules, and private endpoint connections would be the exclusive access method.
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.search.inputs.IpRuleArgs.Builder]*):
        com.pulumi.azurenative.search.inputs.NetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.search.inputs.IpRuleArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.search.inputs.PrivateEndpointConnectionPropertiesArgs.Builder)
    /**
     * @param privateEndpoint The private endpoint resource from Microsoft.Network provider.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.search.inputs.PrivateEndpointConnectionPropertiesPrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.search.inputs.PrivateEndpointConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.search.inputs.PrivateEndpointConnectionPropertiesPrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Describes the current state of an existing Azure Private Link service connection to the private endpoint.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.search.inputs.PrivateEndpointConnectionPropertiesPrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.search.inputs.PrivateEndpointConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.search.inputs.PrivateEndpointConnectionPropertiesPrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)
