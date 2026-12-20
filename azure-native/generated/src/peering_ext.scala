package org.ukiba.ko_pulumi
package azurenative

object peering_ext:
  extension (builder: com.pulumi.azurenative.peering.PeerAsnArgs.Builder)
    /**
     * @param peerContactDetail The contact details of the peer.
     * @return builder
     */
    inline def peerContactDetail(args: Endofunction[com.pulumi.azurenative.peering.inputs.ContactDetailArgs.Builder]*):
        com.pulumi.azurenative.peering.PeerAsnArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.peering.inputs.ContactDetailArgs.builder
      builder.peerContactDetail(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.peering.PeeringArgs.Builder)
    /**
     * @param direct The properties that define a direct peering.
     * @return builder
     */
    inline def direct(args: Endofunction[com.pulumi.azurenative.peering.inputs.PeeringPropertiesDirectArgs.Builder]):
        com.pulumi.azurenative.peering.PeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.PeeringPropertiesDirectArgs.builder
      builder.direct(args(argsBuilder).build)

    /**
     * @param exchange The properties that define an exchange peering.
     * @return builder
     */
    inline def exchange(args: Endofunction[com.pulumi.azurenative.peering.inputs.PeeringPropertiesExchangeArgs.Builder]):
        com.pulumi.azurenative.peering.PeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.PeeringPropertiesExchangeArgs.builder
      builder.exchange(args(argsBuilder).build)

    /**
     * @param sku The SKU that defines the tier and kind of the peering.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.peering.inputs.PeeringSkuArgs.Builder]):
        com.pulumi.azurenative.peering.PeeringArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.PeeringSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.peering.PeeringServiceArgs.Builder)
    /**
     * @param sku The SKU that defines the type of the peering service.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.peering.inputs.PeeringServiceSkuArgs.Builder]):
        com.pulumi.azurenative.peering.PeeringServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.PeeringServiceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.peering.inputs.DirectConnectionArgs.Builder)
    /**
     * @param bgpSession The BGP session associated with the connection.
     * @return builder
     */
    inline def bgpSession(args: Endofunction[com.pulumi.azurenative.peering.inputs.BgpSessionArgs.Builder]):
        com.pulumi.azurenative.peering.inputs.DirectConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.BgpSessionArgs.builder
      builder.bgpSession(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.peering.inputs.ExchangeConnectionArgs.Builder)
    /**
     * @param bgpSession The BGP session associated with the connection.
     * @return builder
     */
    inline def bgpSession(args: Endofunction[com.pulumi.azurenative.peering.inputs.BgpSessionArgs.Builder]):
        com.pulumi.azurenative.peering.inputs.ExchangeConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.BgpSessionArgs.builder
      builder.bgpSession(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.peering.inputs.PeeringPropertiesDirectArgs.Builder)
    /**
     * @param connections The set of connections that constitute a direct peering.
     * @return builder
     */
    inline def connections(args: Endofunction[com.pulumi.azurenative.peering.inputs.DirectConnectionArgs.Builder]*):
        com.pulumi.azurenative.peering.inputs.PeeringPropertiesDirectArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.peering.inputs.DirectConnectionArgs.builder
      builder.connections(args.map(_(argsBuilder).build)*)

    /**
     * @param peerAsn The reference of the peer ASN.
     * @return builder
     */
    inline def peerAsn(args: Endofunction[com.pulumi.azurenative.peering.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.peering.inputs.PeeringPropertiesDirectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.SubResourceArgs.builder
      builder.peerAsn(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.peering.inputs.PeeringPropertiesExchangeArgs.Builder)
    /**
     * @param connections The set of connections that constitute an exchange peering.
     * @return builder
     */
    inline def connections(args: Endofunction[com.pulumi.azurenative.peering.inputs.ExchangeConnectionArgs.Builder]*):
        com.pulumi.azurenative.peering.inputs.PeeringPropertiesExchangeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.peering.inputs.ExchangeConnectionArgs.builder
      builder.connections(args.map(_(argsBuilder).build)*)

    /**
     * @param peerAsn The reference of the peer ASN.
     * @return builder
     */
    inline def peerAsn(args: Endofunction[com.pulumi.azurenative.peering.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.peering.inputs.PeeringPropertiesExchangeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.peering.inputs.SubResourceArgs.builder
      builder.peerAsn(args(argsBuilder).build)
