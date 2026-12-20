package org.ukiba.ko_pulumi
package azurenative

object importexport_ext:
  extension (builder: com.pulumi.azurenative.importexport.JobArgs.Builder)
    /**
     * @param properties Specifies the job properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.importexport.inputs.JobDetailsArgs.Builder]):
        com.pulumi.azurenative.importexport.JobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.importexport.inputs.JobDetailsArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.importexport.inputs.JobDetailsArgs.Builder)
    /**
     * @param deliveryPackage Contains information about the package being shipped by the customer to the Microsoft data center.
     * @return builder
     */
    inline def deliveryPackage(args: Endofunction[com.pulumi.azurenative.importexport.inputs.DeliveryPackageInformationArgs.Builder]):
        com.pulumi.azurenative.importexport.inputs.JobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.importexport.inputs.DeliveryPackageInformationArgs.builder
      builder.deliveryPackage(args(argsBuilder).build)

    /**
     * @param driveList List of up to ten drives that comprise the job. The drive list is a required element for an import job; it is not specified for export jobs.
     * @return builder
     */
    inline def driveList(args: Endofunction[com.pulumi.azurenative.importexport.inputs.DriveStatusArgs.Builder]*):
        com.pulumi.azurenative.importexport.inputs.JobDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.importexport.inputs.DriveStatusArgs.builder
      builder.driveList(args.map(_(argsBuilder).build)*)

    /**
     * @param encryptionKey Contains information about the encryption key.
     * @return builder
     */
    inline def encryptionKey(args: Endofunction[com.pulumi.azurenative.importexport.inputs.EncryptionKeyDetailsArgs.Builder]):
        com.pulumi.azurenative.importexport.inputs.JobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.importexport.inputs.EncryptionKeyDetailsArgs.builder
      builder.encryptionKey(args(argsBuilder).build)

    /**
     * @param export A property containing information about the blobs to be exported for an export job. This property is included for export jobs only.
     * @return builder
     */
    inline def `export`(args: Endofunction[com.pulumi.azurenative.importexport.inputs.ExportArgs.Builder]):
        com.pulumi.azurenative.importexport.inputs.JobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.importexport.inputs.ExportArgs.builder
      builder.`export`(args(argsBuilder).build)

    /**
     * @param returnAddress Specifies the return address information for the job.
     * @return builder
     */
    inline def returnAddress(args: Endofunction[com.pulumi.azurenative.importexport.inputs.ReturnAddressArgs.Builder]):
        com.pulumi.azurenative.importexport.inputs.JobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.importexport.inputs.ReturnAddressArgs.builder
      builder.returnAddress(args(argsBuilder).build)

    /**
     * @param returnPackage Contains information about the package being shipped from the Microsoft data center to the customer to return the drives. The format is the same as the deliveryPackage property above. This property is not included if the drives have not yet been returned.
     * @return builder
     */
    inline def returnPackage(args: Endofunction[com.pulumi.azurenative.importexport.inputs.PackageInformationArgs.Builder]):
        com.pulumi.azurenative.importexport.inputs.JobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.importexport.inputs.PackageInformationArgs.builder
      builder.returnPackage(args(argsBuilder).build)

    /**
     * @param returnShipping Specifies the return carrier and customer&#39;s account with the carrier.
     * @return builder
     */
    inline def returnShipping(args: Endofunction[com.pulumi.azurenative.importexport.inputs.ReturnShippingArgs.Builder]):
        com.pulumi.azurenative.importexport.inputs.JobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.importexport.inputs.ReturnShippingArgs.builder
      builder.returnShipping(args(argsBuilder).build)

    /**
     * @param shippingInformation Contains information about the Microsoft datacenter to which the drives should be shipped.
     * @return builder
     */
    inline def shippingInformation(args: Endofunction[com.pulumi.azurenative.importexport.inputs.ShippingInformationArgs.Builder]):
        com.pulumi.azurenative.importexport.inputs.JobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.importexport.inputs.ShippingInformationArgs.builder
      builder.shippingInformation(args(argsBuilder).build)
