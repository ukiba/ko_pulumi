package org.ukiba.ko_pulumi
package azurenative

object dnsresolver_ext:
  extension (builder: com.pulumi.azurenative.dnsresolver.DnsForwardingRulesetArgs.Builder)
    /**
     * @param dnsResolverOutboundEndpoints The reference to the DNS resolver outbound endpoints that are used to route DNS queries matching the forwarding rules in the ruleset to the target DNS servers.
     * @return builder
     */
    inline def dnsResolverOutboundEndpoints(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.dnsresolver.DnsForwardingRulesetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.SubResourceArgs.builder
      builder.dnsResolverOutboundEndpoints(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dnsresolver.DnsResolverArgs.Builder)
    /**
     * @param virtualNetwork The reference to the virtual network. This cannot be changed after creation.
     * @return builder
     */
    inline def virtualNetwork(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.dnsresolver.DnsResolverArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.SubResourceArgs.builder
      builder.virtualNetwork(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dnsresolver.DnsResolverPolicyVirtualNetworkLinkArgs.Builder)
    /**
     * @param virtualNetwork The reference to the virtual network. This cannot be changed after creation.
     * @return builder
     */
    inline def virtualNetwork(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.dnsresolver.DnsResolverPolicyVirtualNetworkLinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.SubResourceArgs.builder
      builder.virtualNetwork(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dnsresolver.DnsSecurityRuleArgs.Builder)
    /**
     * @param action The action to take on DNS requests that match the DNS security rule.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.DnsSecurityRuleActionArgs.Builder]):
        com.pulumi.azurenative.dnsresolver.DnsSecurityRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.DnsSecurityRuleActionArgs.builder
      builder.action(args(argsBuilder).build)

    /**
     * @param dnsResolverDomainLists DNS resolver policy domains lists that the DNS security rule applies to.
     * @return builder
     */
    inline def dnsResolverDomainLists(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.dnsresolver.DnsSecurityRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.SubResourceArgs.builder
      builder.dnsResolverDomainLists(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dnsresolver.ForwardingRuleArgs.Builder)
    /**
     * @param targetDnsServers DNS servers to forward the DNS query to.
     * @return builder
     */
    inline def targetDnsServers(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.TargetDnsServerArgs.Builder]*):
        com.pulumi.azurenative.dnsresolver.ForwardingRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.TargetDnsServerArgs.builder
      builder.targetDnsServers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dnsresolver.InboundEndpointArgs.Builder)
    /**
     * @param ipConfigurations IP configurations for the inbound endpoint.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.IpConfigurationArgs.Builder]*):
        com.pulumi.azurenative.dnsresolver.InboundEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.IpConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dnsresolver.OutboundEndpointArgs.Builder)
    /**
     * @param subnet The reference to the subnet used for the outbound endpoint.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.dnsresolver.OutboundEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.SubResourceArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dnsresolver.PrivateResolverVirtualNetworkLinkArgs.Builder)
    /**
     * @param virtualNetwork The reference to the virtual network. This cannot be changed after creation.
     * @return builder
     */
    inline def virtualNetwork(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.dnsresolver.PrivateResolverVirtualNetworkLinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.SubResourceArgs.builder
      builder.virtualNetwork(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dnsresolver.inputs.IpConfigurationArgs.Builder)
    /**
     * @param subnet The reference to the subnet bound to the IP configuration.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.dnsresolver.inputs.IpConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.SubResourceArgs.builder
      builder.subnet(args(argsBuilder).build)
