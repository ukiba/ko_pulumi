package org.ukiba.ko_pulumi
package azurenative

object privatedns_ext:
  extension (builder: com.pulumi.azurenative.privatedns.PrivateRecordSetArgs.Builder)
    /**
     * @param aRecords The list of A records in the record set.
     * @return builder
     */
    inline def aRecords(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.ARecordArgs.Builder]*):
        com.pulumi.azurenative.privatedns.PrivateRecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.privatedns.inputs.ARecordArgs.builder
      builder.aRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param aaaaRecords The list of AAAA records in the record set.
     * @return builder
     */
    inline def aaaaRecords(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.AaaaRecordArgs.Builder]*):
        com.pulumi.azurenative.privatedns.PrivateRecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.privatedns.inputs.AaaaRecordArgs.builder
      builder.aaaaRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param cnameRecord The CNAME record in the record set.
     * @return builder
     */
    inline def cnameRecord(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.CnameRecordArgs.Builder]):
        com.pulumi.azurenative.privatedns.PrivateRecordSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.privatedns.inputs.CnameRecordArgs.builder
      builder.cnameRecord(args(argsBuilder).build)

    /**
     * @param mxRecords The list of MX records in the record set.
     * @return builder
     */
    inline def mxRecords(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.MxRecordArgs.Builder]*):
        com.pulumi.azurenative.privatedns.PrivateRecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.privatedns.inputs.MxRecordArgs.builder
      builder.mxRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param ptrRecords The list of PTR records in the record set.
     * @return builder
     */
    inline def ptrRecords(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.PtrRecordArgs.Builder]*):
        com.pulumi.azurenative.privatedns.PrivateRecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.privatedns.inputs.PtrRecordArgs.builder
      builder.ptrRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param soaRecord The SOA record in the record set.
     * @return builder
     */
    inline def soaRecord(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.SoaRecordArgs.Builder]):
        com.pulumi.azurenative.privatedns.PrivateRecordSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.privatedns.inputs.SoaRecordArgs.builder
      builder.soaRecord(args(argsBuilder).build)

    /**
     * @param srvRecords The list of SRV records in the record set.
     * @return builder
     */
    inline def srvRecords(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.SrvRecordArgs.Builder]*):
        com.pulumi.azurenative.privatedns.PrivateRecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.privatedns.inputs.SrvRecordArgs.builder
      builder.srvRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param txtRecords The list of TXT records in the record set.
     * @return builder
     */
    inline def txtRecords(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.TxtRecordArgs.Builder]*):
        com.pulumi.azurenative.privatedns.PrivateRecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.privatedns.inputs.TxtRecordArgs.builder
      builder.txtRecords(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.privatedns.VirtualNetworkLinkArgs.Builder)
    /**
     * @param virtualNetwork The reference of the virtual network.
     * @return builder
     */
    inline def virtualNetwork(args: Endofunction[com.pulumi.azurenative.privatedns.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.privatedns.VirtualNetworkLinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.privatedns.inputs.SubResourceArgs.builder
      builder.virtualNetwork(args(argsBuilder).build)
