package org.ukiba.ko_pulumi
package azurenative

object keyvault_ext:
  extension (builder: com.pulumi.azurenative.keyvault.AccessPolicyArgs.Builder)
    /**
     * @param policy The definition of the access policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.AccessPolicyEntryArgs.Builder]):
        com.pulumi.azurenative.keyvault.AccessPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.AccessPolicyEntryArgs.builder
      builder.policy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.keyvault.KeyArgs.Builder)
    /**
     * @param properties The properties of the key to be created.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.KeyPropertiesArgs.Builder]):
        com.pulumi.azurenative.keyvault.KeyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.KeyPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.keyvault.MHSMPrivateEndpointConnectionArgs.Builder)
    /**
     * @param identity Managed service identity
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.keyvault.MHSMPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState Approval state of the private link connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.MHSMPrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.keyvault.MHSMPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.MHSMPrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

    /**
     * @param sku SKU details
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.ManagedHsmSkuArgs.Builder]):
        com.pulumi.azurenative.keyvault.MHSMPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.ManagedHsmSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.keyvault.ManagedHsmArgs.Builder)
    /**
     * @param identity Managed service identity
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.keyvault.ManagedHsmArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Properties of the managed HSM
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.ManagedHsmPropertiesArgs.Builder]):
        com.pulumi.azurenative.keyvault.ManagedHsmArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.ManagedHsmPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku SKU details
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.ManagedHsmSkuArgs.Builder]):
        com.pulumi.azurenative.keyvault.ManagedHsmArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.ManagedHsmSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.keyvault.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState Approval state of the private link connection.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.keyvault.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.keyvault.SecretArgs.Builder)
    /**
     * @param properties Properties of the secret
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.SecretPropertiesArgs.Builder]):
        com.pulumi.azurenative.keyvault.SecretArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.SecretPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.keyvault.VaultArgs.Builder)
    /**
     * @param properties Properties of the vault
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.VaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.keyvault.VaultArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.VaultPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.keyvault.inputs.AccessPolicyEntryArgs.Builder)
    /**
     * @param permissions Permissions the identity has for keys, secrets and certificates.
     * @return builder
     */
    inline def permissions(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.PermissionsArgs.Builder]):
        com.pulumi.azurenative.keyvault.inputs.AccessPolicyEntryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.PermissionsArgs.builder
      builder.permissions(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.keyvault.inputs.KeyPropertiesArgs.Builder)
    /**
     * @param attributes The attributes of the key.
     * @return builder
     */
    inline def attributes(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.KeyAttributesArgs.Builder]):
        com.pulumi.azurenative.keyvault.inputs.KeyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.KeyAttributesArgs.builder
      builder.attributes(args(argsBuilder).build)

    /**
     * @param releasePolicy Key release policy in response. It will be used for both output and input. Omitted if empty
     * @return builder
     */
    inline def releasePolicy(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.KeyReleasePolicyArgs.Builder]):
        com.pulumi.azurenative.keyvault.inputs.KeyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.KeyReleasePolicyArgs.builder
      builder.releasePolicy(args(argsBuilder).build)

    /**
     * @param rotationPolicy Key rotation policy in response. It will be used for both output and input. Omitted if empty
     * @return builder
     */
    inline def rotationPolicy(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.RotationPolicyArgs.Builder]):
        com.pulumi.azurenative.keyvault.inputs.KeyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.RotationPolicyArgs.builder
      builder.rotationPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.keyvault.inputs.LifetimeActionArgs.Builder)
    /**
     * @param action The action of key rotation policy lifetimeAction.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.ActionArgs.Builder]):
        com.pulumi.azurenative.keyvault.inputs.LifetimeActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.ActionArgs.builder
      builder.action(args(argsBuilder).build)

    /**
     * @param trigger The trigger of key rotation policy lifetimeAction.
     * @return builder
     */
    inline def trigger(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.TriggerArgs.Builder]):
        com.pulumi.azurenative.keyvault.inputs.LifetimeActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.TriggerArgs.builder
      builder.trigger(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.keyvault.inputs.MHSMNetworkRuleSetArgs.Builder)
    /**
     * @param ipRules The list of IP address rules.
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.MHSMIPRuleArgs.Builder]*):
        com.pulumi.azurenative.keyvault.inputs.MHSMNetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.keyvault.inputs.MHSMIPRuleArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

    /**
     * @param serviceTags The list of service tags.
     * @return builder
     */
    inline def serviceTags(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.MHSMServiceTagRuleArgs.Builder]*):
        com.pulumi.azurenative.keyvault.inputs.MHSMNetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.keyvault.inputs.MHSMServiceTagRuleArgs.builder
      builder.serviceTags(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetworkRules The list of virtual network rules.
     * @return builder
     */
    inline def virtualNetworkRules(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.MHSMVirtualNetworkRuleArgs.Builder]*):
        com.pulumi.azurenative.keyvault.inputs.MHSMNetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.keyvault.inputs.MHSMVirtualNetworkRuleArgs.builder
      builder.virtualNetworkRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.keyvault.inputs.ManagedHsmPropertiesArgs.Builder)
    /**
     * @param networkAcls Rules governing the accessibility of the key vault from specific network locations.
     * @return builder
     */
    inline def networkAcls(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.MHSMNetworkRuleSetArgs.Builder]):
        com.pulumi.azurenative.keyvault.inputs.ManagedHsmPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.MHSMNetworkRuleSetArgs.builder
      builder.networkAcls(args(argsBuilder).build)

    /**
     * @param regions List of all regions associated with the managed hsm pool.
     * @return builder
     */
    inline def regions(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.MHSMGeoReplicatedRegionArgs.Builder]*):
        com.pulumi.azurenative.keyvault.inputs.ManagedHsmPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.keyvault.inputs.MHSMGeoReplicatedRegionArgs.builder
      builder.regions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.keyvault.inputs.NetworkRuleSetArgs.Builder)
    /**
     * @param ipRules The list of IP address rules.
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.IPRuleArgs.Builder]*):
        com.pulumi.azurenative.keyvault.inputs.NetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.keyvault.inputs.IPRuleArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetworkRules The list of virtual network rules.
     * @return builder
     */
    inline def virtualNetworkRules(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.VirtualNetworkRuleArgs.Builder]*):
        com.pulumi.azurenative.keyvault.inputs.NetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.keyvault.inputs.VirtualNetworkRuleArgs.builder
      builder.virtualNetworkRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.keyvault.inputs.RotationPolicyArgs.Builder)
    /**
     * @param attributes The attributes of key rotation policy.
     * @return builder
     */
    inline def attributes(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.KeyRotationPolicyAttributesArgs.Builder]):
        com.pulumi.azurenative.keyvault.inputs.RotationPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.KeyRotationPolicyAttributesArgs.builder
      builder.attributes(args(argsBuilder).build)

    /**
     * @param lifetimeActions The lifetimeActions for key rotation action.
     * @return builder
     */
    inline def lifetimeActions(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.LifetimeActionArgs.Builder]*):
        com.pulumi.azurenative.keyvault.inputs.RotationPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.keyvault.inputs.LifetimeActionArgs.builder
      builder.lifetimeActions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.keyvault.inputs.SecretPropertiesArgs.Builder)
    /**
     * @param attributes The attributes of the secret.
     * @return builder
     */
    inline def attributes(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.SecretAttributesArgs.Builder]):
        com.pulumi.azurenative.keyvault.inputs.SecretPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.SecretAttributesArgs.builder
      builder.attributes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.keyvault.inputs.VaultPropertiesArgs.Builder)
    /**
     * @param accessPolicies An array of 0 to 1024 identities that have access to the key vault. All identities in the array must use the same tenant ID as the key vault&#39;s tenant ID. When `createMode` is set to `recover`, access policies are not required. Otherwise, access policies are required.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def accessPolicies(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.AccessPolicyEntryArgs.Builder]*):
        com.pulumi.azurenative.keyvault.inputs.VaultPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.keyvault.inputs.AccessPolicyEntryArgs.builder
      builder.accessPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param networkAcls Rules governing the accessibility of the key vault from specific network locations.
     * @return builder
     */
    inline def networkAcls(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.NetworkRuleSetArgs.Builder]):
        com.pulumi.azurenative.keyvault.inputs.VaultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.NetworkRuleSetArgs.builder
      builder.networkAcls(args(argsBuilder).build)

    /**
     * @param sku SKU details
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.keyvault.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.keyvault.inputs.VaultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.keyvault.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)
