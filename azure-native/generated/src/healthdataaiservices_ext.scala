package org.ukiba.ko_pulumi
package azurenative

object healthdataaiservices_ext:
  extension (builder: com.pulumi.azurenative.healthdataaiservices.DeidServiceArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.healthdataaiservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.healthdataaiservices.DeidServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthdataaiservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.healthdataaiservices.inputs.DeidServicePropertiesArgs.Builder]):
        com.pulumi.azurenative.healthdataaiservices.DeidServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthdataaiservices.inputs.DeidServicePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.healthdataaiservices.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.healthdataaiservices.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.healthdataaiservices.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthdataaiservices.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.healthdataaiservices.inputs.PrivateEndpointConnectionPropertiesArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.healthdataaiservices.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.healthdataaiservices.inputs.PrivateEndpointConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.healthdataaiservices.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)
