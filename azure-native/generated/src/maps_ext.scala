package org.ukiba.ko_pulumi
package azurenative

object maps_ext:
  extension (builder: com.pulumi.azurenative.maps.AccountArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.maps.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.maps.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maps.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The map account properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.maps.inputs.MapsAccountPropertiesArgs.Builder]):
        com.pulumi.azurenative.maps.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maps.inputs.MapsAccountPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku The SKU of this account.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.maps.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.maps.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maps.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.maps.CreatorArgs.Builder)
    /**
     * @param properties The Creator resource properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.maps.inputs.CreatorPropertiesArgs.Builder]):
        com.pulumi.azurenative.maps.CreatorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maps.inputs.CreatorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.maps.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.maps.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.maps.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maps.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.maps.inputs.CorsRulesArgs.Builder)
    /**
     * @param corsRules The list of CORS rules. You can include up to five CorsRule elements in the request.
     * @return builder
     */
    inline def corsRules(args: Endofunction[com.pulumi.azurenative.maps.inputs.CorsRuleArgs.Builder]*):
        com.pulumi.azurenative.maps.inputs.CorsRulesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.maps.inputs.CorsRuleArgs.builder
      builder.corsRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.maps.inputs.EncryptionArgs.Builder)
    /**
     * @param customerManagedKeyEncryption All Customer-managed key encryption properties for the resource.
     * @return builder
     */
    inline def customerManagedKeyEncryption(args: Endofunction[com.pulumi.azurenative.maps.inputs.EncryptionCustomerManagedKeyEncryptionArgs.Builder]):
        com.pulumi.azurenative.maps.inputs.EncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maps.inputs.EncryptionCustomerManagedKeyEncryptionArgs.builder
      builder.customerManagedKeyEncryption(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.maps.inputs.EncryptionCustomerManagedKeyEncryptionArgs.Builder)
    /**
     * @param keyEncryptionKeyIdentity All identity configuration for Customer-managed key settings defining which identity should be used to auth to Key Vault.
     * @return builder
     */
    inline def keyEncryptionKeyIdentity(args: Endofunction[com.pulumi.azurenative.maps.inputs.EncryptionKeyEncryptionKeyIdentityArgs.Builder]):
        com.pulumi.azurenative.maps.inputs.EncryptionCustomerManagedKeyEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maps.inputs.EncryptionKeyEncryptionKeyIdentityArgs.builder
      builder.keyEncryptionKeyIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.maps.inputs.MapsAccountPropertiesArgs.Builder)
    /**
     * @param cors Specifies CORS rules for the Blob service. You can include up to five CorsRule elements in the request. If no CorsRule elements are included in the request body, all CORS rules will be deleted, and CORS will be disabled for the Blob service.
     * @return builder
     */
    inline def cors(args: Endofunction[com.pulumi.azurenative.maps.inputs.CorsRulesArgs.Builder]):
        com.pulumi.azurenative.maps.inputs.MapsAccountPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maps.inputs.CorsRulesArgs.builder
      builder.cors(args(argsBuilder).build)

    /**
     * @param encryption All encryption configuration for a resource.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.maps.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.maps.inputs.MapsAccountPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.maps.inputs.EncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param linkedResources The array of associated resources to the Maps account. Linked resource in the array cannot individually update, you must update all linked resources in the array together. These resources may be used on operations on the Azure Maps REST API. Access is controlled by the Maps Account Managed Identity(s) permissions to those resource(s).
     * @return builder
     */
    inline def linkedResources(args: Endofunction[com.pulumi.azurenative.maps.inputs.LinkedResourceArgs.Builder]*):
        com.pulumi.azurenative.maps.inputs.MapsAccountPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.maps.inputs.LinkedResourceArgs.builder
      builder.linkedResources(args.map(_(argsBuilder).build)*)

    /**
     * @param locations List of additional data processing regions for the Maps Account, which may result in requests being processed in another geography. Some features or results may be restricted to specific regions. By default, Maps REST APIs process requests according to the account location or the [geographic scope](https://learn.microsoft.com/azure/azure-maps/geographic-scope).
     * @return builder
     */
    inline def locations(args: Endofunction[com.pulumi.azurenative.maps.inputs.MapsAccountPropertiesLocationsArgs.Builder]*):
        com.pulumi.azurenative.maps.inputs.MapsAccountPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.maps.inputs.MapsAccountPropertiesLocationsArgs.builder
      builder.locations(args.map(_(argsBuilder).build)*)
