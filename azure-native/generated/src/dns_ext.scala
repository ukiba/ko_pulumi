package org.ukiba.ko_pulumi
package azurenative

object dns_ext:
  extension (builder: com.pulumi.azurenative.dns.RecordSetArgs.Builder)
    /**
     * @param aRecords The list of A records in the record set.
     * @return builder
     */
    inline def aRecords(args: Endofunction[com.pulumi.azurenative.dns.inputs.ARecordArgs.Builder]*):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.ARecordArgs.builder
      builder.aRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param aaaaRecords The list of AAAA records in the record set.
     * @return builder
     */
    inline def aaaaRecords(args: Endofunction[com.pulumi.azurenative.dns.inputs.AaaaRecordArgs.Builder]*):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.AaaaRecordArgs.builder
      builder.aaaaRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param caaRecords The list of CAA records in the record set.
     * @return builder
     */
    inline def caaRecords(args: Endofunction[com.pulumi.azurenative.dns.inputs.CaaRecordArgs.Builder]*):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.CaaRecordArgs.builder
      builder.caaRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param cnameRecord The CNAME record in the  record set.
     * @return builder
     */
    inline def cnameRecord(args: Endofunction[com.pulumi.azurenative.dns.inputs.CnameRecordArgs.Builder]):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dns.inputs.CnameRecordArgs.builder
      builder.cnameRecord(args(argsBuilder).build)

    /**
     * @param dsRecords The list of DS records in the record set.
     * @return builder
     */
    inline def dsRecords(args: Endofunction[com.pulumi.azurenative.dns.inputs.DsRecordArgs.Builder]*):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.DsRecordArgs.builder
      builder.dsRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param mxRecords The list of MX records in the record set.
     * @return builder
     */
    inline def mxRecords(args: Endofunction[com.pulumi.azurenative.dns.inputs.MxRecordArgs.Builder]*):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.MxRecordArgs.builder
      builder.mxRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param naptrRecords The list of NAPTR records in the record set.
     * @return builder
     */
    inline def naptrRecords(args: Endofunction[com.pulumi.azurenative.dns.inputs.NaptrRecordArgs.Builder]*):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.NaptrRecordArgs.builder
      builder.naptrRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param nsRecords The list of NS records in the record set.
     * @return builder
     */
    inline def nsRecords(args: Endofunction[com.pulumi.azurenative.dns.inputs.NsRecordArgs.Builder]*):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.NsRecordArgs.builder
      builder.nsRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param ptrRecords The list of PTR records in the record set.
     * @return builder
     */
    inline def ptrRecords(args: Endofunction[com.pulumi.azurenative.dns.inputs.PtrRecordArgs.Builder]*):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.PtrRecordArgs.builder
      builder.ptrRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param soaRecord The SOA record in the record set.
     * @return builder
     */
    inline def soaRecord(args: Endofunction[com.pulumi.azurenative.dns.inputs.SoaRecordArgs.Builder]):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dns.inputs.SoaRecordArgs.builder
      builder.soaRecord(args(argsBuilder).build)

    /**
     * @param srvRecords The list of SRV records in the record set.
     * @return builder
     */
    inline def srvRecords(args: Endofunction[com.pulumi.azurenative.dns.inputs.SrvRecordArgs.Builder]*):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.SrvRecordArgs.builder
      builder.srvRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param targetResource A reference to an azure resource from where the dns resource value is taken.
     * @return builder
     */
    inline def targetResource(args: Endofunction[com.pulumi.azurenative.dns.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dns.inputs.SubResourceArgs.builder
      builder.targetResource(args(argsBuilder).build)

    /**
     * @param tlsaRecords The list of TLSA records in the record set.
     * @return builder
     */
    inline def tlsaRecords(args: Endofunction[com.pulumi.azurenative.dns.inputs.TlsaRecordArgs.Builder]*):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.TlsaRecordArgs.builder
      builder.tlsaRecords(args.map(_(argsBuilder).build)*)

    /**
     * @param trafficManagementProfile A reference to an azure traffic manager profile resource from where the dns resource value is taken.
     * @return builder
     */
    inline def trafficManagementProfile(args: Endofunction[com.pulumi.azurenative.dns.inputs.SubResourceArgs.Builder]):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dns.inputs.SubResourceArgs.builder
      builder.trafficManagementProfile(args(argsBuilder).build)

    /**
     * @param txtRecords The list of TXT records in the record set.
     * @return builder
     */
    inline def txtRecords(args: Endofunction[com.pulumi.azurenative.dns.inputs.TxtRecordArgs.Builder]*):
        com.pulumi.azurenative.dns.RecordSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.TxtRecordArgs.builder
      builder.txtRecords(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dns.ZoneArgs.Builder)
    /**
     * @param registrationVirtualNetworks A list of references to virtual networks that register hostnames in this DNS zone. This is a only when ZoneType is Private.
     * @return builder
     */
    inline def registrationVirtualNetworks(args: Endofunction[com.pulumi.azurenative.dns.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.dns.ZoneArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.SubResourceArgs.builder
      builder.registrationVirtualNetworks(args.map(_(argsBuilder).build)*)

    /**
     * @param resolutionVirtualNetworks A list of references to virtual networks that resolve records in this DNS zone. This is a only when ZoneType is Private.
     * @return builder
     */
    inline def resolutionVirtualNetworks(args: Endofunction[com.pulumi.azurenative.dns.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.dns.ZoneArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.SubResourceArgs.builder
      builder.resolutionVirtualNetworks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dns.inputs.DsRecordArgs.Builder)
    /**
     * @param digest The digest entity.
     * @return builder
     */
    inline def digest(args: Endofunction[com.pulumi.azurenative.dns.inputs.DigestArgs.Builder]):
        com.pulumi.azurenative.dns.inputs.DsRecordArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dns.inputs.DigestArgs.builder
      builder.digest(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dns.inputs.GetDnsResourceReferenceByTarResourcesArgs.Builder)
    /**
     * @param targetResources A list of references to azure resources for which referencing dns records need to be queried.
     * @return builder
     */
    inline def targetResources(args: Endofunction[com.pulumi.azurenative.dns.inputs.SubResourceArgs.Builder]*):
        com.pulumi.azurenative.dns.inputs.GetDnsResourceReferenceByTarResourcesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.SubResourceArgs.builder
      builder.targetResources(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dns.inputs.GetDnsResourceReferenceByTarResourcesPlainArgs.Builder)
    /**
     * @param targetResources A list of references to azure resources for which referencing dns records need to be queried.
     * @return builder
     */
    inline def targetResources(args: Endofunction[com.pulumi.azurenative.dns.inputs.SubResource.Builder]*):
        com.pulumi.azurenative.dns.inputs.GetDnsResourceReferenceByTarResourcesPlainArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dns.inputs.SubResource.builder
      builder.targetResources(args.map(_(argsBuilder).build)*)
