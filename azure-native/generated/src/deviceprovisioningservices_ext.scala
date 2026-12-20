package org.ukiba.ko_pulumi
package azurenative

object deviceprovisioningservices_ext:
  extension (builder: com.pulumi.azurenative.deviceprovisioningservices.DpsCertificateArgs.Builder)
    /**
     * @param properties properties of a certificate
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.CertificatePropertiesArgs.Builder]):
        com.pulumi.azurenative.deviceprovisioningservices.DpsCertificateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.CertificatePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceprovisioningservices.IotDpsResourceArgs.Builder)
    /**
     * @param identity The managed identities for a provisioning service.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.deviceprovisioningservices.IotDpsResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Service specific properties for a provisioning service
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.IotDpsPropertiesDescriptionArgs.Builder]):
        com.pulumi.azurenative.deviceprovisioningservices.IotDpsResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.IotDpsPropertiesDescriptionArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Sku info for a provisioning Service.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.IotDpsSkuInfoArgs.Builder]):
        com.pulumi.azurenative.deviceprovisioningservices.IotDpsResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.IotDpsSkuInfoArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceprovisioningservices.IotDpsResourcePrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties The properties of a private endpoint connection
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.deviceprovisioningservices.IotDpsResourcePrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceprovisioningservices.inputs.IotDpsPropertiesDescriptionArgs.Builder)
    /**
     * @param authorizationPolicies List of authorization keys for a provisioning service.
     * @return builder
     */
    inline def authorizationPolicies(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.SharedAccessSignatureAuthorizationRuleAccessRightsDescriptionArgs.Builder]*):
        com.pulumi.azurenative.deviceprovisioningservices.inputs.IotDpsPropertiesDescriptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.SharedAccessSignatureAuthorizationRuleAccessRightsDescriptionArgs.builder
      builder.authorizationPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param iotHubs List of IoT hubs associated with this provisioning service.
     * @return builder
     */
    inline def iotHubs(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.IotHubDefinitionDescriptionArgs.Builder]*):
        com.pulumi.azurenative.deviceprovisioningservices.inputs.IotDpsPropertiesDescriptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.IotHubDefinitionDescriptionArgs.builder
      builder.iotHubs(args.map(_(argsBuilder).build)*)

    /**
     * @param ipFilterRules The IP filter rules.
     * @return builder
     */
    inline def ipFilterRules(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.IpFilterRuleArgs.Builder]*):
        com.pulumi.azurenative.deviceprovisioningservices.inputs.IotDpsPropertiesDescriptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.IpFilterRuleArgs.builder
      builder.ipFilterRules(args.map(_(argsBuilder).build)*)

    /**
     * @param privateEndpointConnections Private endpoint connections created on this IotHub
     * @return builder
     */
    inline def privateEndpointConnections(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.PrivateEndpointConnectionArgs.Builder]*):
        com.pulumi.azurenative.deviceprovisioningservices.inputs.IotDpsPropertiesDescriptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.PrivateEndpointConnectionArgs.builder
      builder.privateEndpointConnections(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.deviceprovisioningservices.inputs.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties The properties of a private endpoint connection
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.deviceprovisioningservices.inputs.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceprovisioningservices.inputs.PrivateEndpointConnectionPropertiesArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState The current state of a private endpoint connection
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.deviceprovisioningservices.inputs.PrivateEndpointConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)
