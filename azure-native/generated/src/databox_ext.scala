package org.ukiba.ko_pulumi
package azurenative

object databox_ext:
  extension (builder: com.pulumi.azurenative.databox.JobArgs.Builder)
    /**
     * @param deliveryInfo Delivery Info of Job.
     * @return builder
     */
    inline def deliveryInfo(args: Endofunction[com.pulumi.azurenative.databox.inputs.JobDeliveryInfoArgs.Builder]):
        com.pulumi.azurenative.databox.JobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.JobDeliveryInfoArgs.builder
      builder.deliveryInfo(args(argsBuilder).build)

    /**
     * @param identity Msi identity of the resource
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.databox.inputs.ResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.databox.JobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ResourceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku The sku type.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.databox.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.databox.JobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databox.inputs.ContactDetailsArgs.Builder)
    /**
     * @param notificationPreference Notification preference for a job stage.
     * @return builder
     */
    inline def notificationPreference(args: Endofunction[com.pulumi.azurenative.databox.inputs.NotificationPreferenceArgs.Builder]*):
        com.pulumi.azurenative.databox.inputs.ContactDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databox.inputs.NotificationPreferenceArgs.builder
      builder.notificationPreference(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.databox.inputs.DataBoxCustomerDiskJobDetailsArgs.Builder)
    /**
     * @param contactDetails Contact details for notification and shipping.
     * @return builder
     */
    inline def contactDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.ContactDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxCustomerDiskJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ContactDetailsArgs.builder
      builder.contactDetails(args(argsBuilder).build)

    /**
     * @param dataExportDetails Details of the data to be exported from azure.
     * @return builder
     */
    inline def dataExportDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.DataExportDetailsArgs.Builder]*):
        com.pulumi.azurenative.databox.inputs.DataBoxCustomerDiskJobDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databox.inputs.DataExportDetailsArgs.builder
      builder.dataExportDetails(args.map(_(argsBuilder).build)*)

    /**
     * @param dataImportDetails Details of the data to be imported into azure.
     * @return builder
     */
    inline def dataImportDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.DataImportDetailsArgs.Builder]*):
        com.pulumi.azurenative.databox.inputs.DataBoxCustomerDiskJobDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databox.inputs.DataImportDetailsArgs.builder
      builder.dataImportDetails(args.map(_(argsBuilder).build)*)

    /**
     * @param importDiskDetailsCollection Contains the map of disk serial number to the disk details for import jobs.
     * @return builder
     */
    inline def importDiskDetailsCollection(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.databox.inputs.ImportDiskDetailsArgs.Builder, com.pulumi.azurenative.databox.inputs.ImportDiskDetailsArgs]]):
        com.pulumi.azurenative.databox.inputs.DataBoxCustomerDiskJobDetailsArgs.Builder =
      builder.importDiskDetailsCollection(entries(MapEntries.empty(args => args(com.pulumi.azurenative.databox.inputs.ImportDiskDetailsArgs.builder).build)).asJava)

    /**
     * @param keyEncryptionKey Details about which key encryption type is being used.
     * @return builder
     */
    inline def keyEncryptionKey(args: Endofunction[com.pulumi.azurenative.databox.inputs.KeyEncryptionKeyArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxCustomerDiskJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.KeyEncryptionKeyArgs.builder
      builder.keyEncryptionKey(args(argsBuilder).build)

    /**
     * @param preferences Preferences for the order.
     * @return builder
     */
    inline def preferences(args: Endofunction[com.pulumi.azurenative.databox.inputs.PreferencesArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxCustomerDiskJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.PreferencesArgs.builder
      builder.preferences(args(argsBuilder).build)

    /**
     * @param returnToCustomerPackageDetails Return package shipping details.
     * @return builder
     */
    inline def returnToCustomerPackageDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.PackageCarrierDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxCustomerDiskJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.PackageCarrierDetailsArgs.builder
      builder.returnToCustomerPackageDetails(args(argsBuilder).build)

    /**
     * @param reverseShippingDetails Optional Reverse Shipping details for order.
     * @return builder
     */
    inline def reverseShippingDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.ReverseShippingDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxCustomerDiskJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ReverseShippingDetailsArgs.builder
      builder.reverseShippingDetails(args(argsBuilder).build)

    /**
     * @param shippingAddress Shipping address of the customer.
     * @return builder
     */
    inline def shippingAddress(args: Endofunction[com.pulumi.azurenative.databox.inputs.ShippingAddressArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxCustomerDiskJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ShippingAddressArgs.builder
      builder.shippingAddress(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databox.inputs.DataBoxDiskJobDetailsArgs.Builder)
    /**
     * @param contactDetails Contact details for notification and shipping.
     * @return builder
     */
    inline def contactDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.ContactDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxDiskJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ContactDetailsArgs.builder
      builder.contactDetails(args(argsBuilder).build)

    /**
     * @param dataExportDetails Details of the data to be exported from azure.
     * @return builder
     */
    inline def dataExportDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.DataExportDetailsArgs.Builder]*):
        com.pulumi.azurenative.databox.inputs.DataBoxDiskJobDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databox.inputs.DataExportDetailsArgs.builder
      builder.dataExportDetails(args.map(_(argsBuilder).build)*)

    /**
     * @param dataImportDetails Details of the data to be imported into azure.
     * @return builder
     */
    inline def dataImportDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.DataImportDetailsArgs.Builder]*):
        com.pulumi.azurenative.databox.inputs.DataBoxDiskJobDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databox.inputs.DataImportDetailsArgs.builder
      builder.dataImportDetails(args.map(_(argsBuilder).build)*)

    /**
     * @param keyEncryptionKey Details about which key encryption type is being used.
     * @return builder
     */
    inline def keyEncryptionKey(args: Endofunction[com.pulumi.azurenative.databox.inputs.KeyEncryptionKeyArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxDiskJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.KeyEncryptionKeyArgs.builder
      builder.keyEncryptionKey(args(argsBuilder).build)

    /**
     * @param preferences Preferences for the order.
     * @return builder
     */
    inline def preferences(args: Endofunction[com.pulumi.azurenative.databox.inputs.PreferencesArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxDiskJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.PreferencesArgs.builder
      builder.preferences(args(argsBuilder).build)

    /**
     * @param reverseShippingDetails Optional Reverse Shipping details for order.
     * @return builder
     */
    inline def reverseShippingDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.ReverseShippingDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxDiskJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ReverseShippingDetailsArgs.builder
      builder.reverseShippingDetails(args(argsBuilder).build)

    /**
     * @param shippingAddress Shipping address of the customer.
     * @return builder
     */
    inline def shippingAddress(args: Endofunction[com.pulumi.azurenative.databox.inputs.ShippingAddressArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxDiskJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ShippingAddressArgs.builder
      builder.shippingAddress(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databox.inputs.DataBoxHeavyJobDetailsArgs.Builder)
    /**
     * @param contactDetails Contact details for notification and shipping.
     * @return builder
     */
    inline def contactDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.ContactDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxHeavyJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ContactDetailsArgs.builder
      builder.contactDetails(args(argsBuilder).build)

    /**
     * @param dataExportDetails Details of the data to be exported from azure.
     * @return builder
     */
    inline def dataExportDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.DataExportDetailsArgs.Builder]*):
        com.pulumi.azurenative.databox.inputs.DataBoxHeavyJobDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databox.inputs.DataExportDetailsArgs.builder
      builder.dataExportDetails(args.map(_(argsBuilder).build)*)

    /**
     * @param dataImportDetails Details of the data to be imported into azure.
     * @return builder
     */
    inline def dataImportDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.DataImportDetailsArgs.Builder]*):
        com.pulumi.azurenative.databox.inputs.DataBoxHeavyJobDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databox.inputs.DataImportDetailsArgs.builder
      builder.dataImportDetails(args.map(_(argsBuilder).build)*)

    /**
     * @param keyEncryptionKey Details about which key encryption type is being used.
     * @return builder
     */
    inline def keyEncryptionKey(args: Endofunction[com.pulumi.azurenative.databox.inputs.KeyEncryptionKeyArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxHeavyJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.KeyEncryptionKeyArgs.builder
      builder.keyEncryptionKey(args(argsBuilder).build)

    /**
     * @param preferences Preferences for the order.
     * @return builder
     */
    inline def preferences(args: Endofunction[com.pulumi.azurenative.databox.inputs.PreferencesArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxHeavyJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.PreferencesArgs.builder
      builder.preferences(args(argsBuilder).build)

    /**
     * @param reverseShippingDetails Optional Reverse Shipping details for order.
     * @return builder
     */
    inline def reverseShippingDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.ReverseShippingDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxHeavyJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ReverseShippingDetailsArgs.builder
      builder.reverseShippingDetails(args(argsBuilder).build)

    /**
     * @param shippingAddress Shipping address of the customer.
     * @return builder
     */
    inline def shippingAddress(args: Endofunction[com.pulumi.azurenative.databox.inputs.ShippingAddressArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxHeavyJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ShippingAddressArgs.builder
      builder.shippingAddress(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databox.inputs.DataBoxJobDetailsArgs.Builder)
    /**
     * @param contactDetails Contact details for notification and shipping.
     * @return builder
     */
    inline def contactDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.ContactDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ContactDetailsArgs.builder
      builder.contactDetails(args(argsBuilder).build)

    /**
     * @param dataExportDetails Details of the data to be exported from azure.
     * @return builder
     */
    inline def dataExportDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.DataExportDetailsArgs.Builder]*):
        com.pulumi.azurenative.databox.inputs.DataBoxJobDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databox.inputs.DataExportDetailsArgs.builder
      builder.dataExportDetails(args.map(_(argsBuilder).build)*)

    /**
     * @param dataImportDetails Details of the data to be imported into azure.
     * @return builder
     */
    inline def dataImportDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.DataImportDetailsArgs.Builder]*):
        com.pulumi.azurenative.databox.inputs.DataBoxJobDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databox.inputs.DataImportDetailsArgs.builder
      builder.dataImportDetails(args.map(_(argsBuilder).build)*)

    /**
     * @param keyEncryptionKey Details about which key encryption type is being used.
     * @return builder
     */
    inline def keyEncryptionKey(args: Endofunction[com.pulumi.azurenative.databox.inputs.KeyEncryptionKeyArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.KeyEncryptionKeyArgs.builder
      builder.keyEncryptionKey(args(argsBuilder).build)

    /**
     * @param preferences Preferences for the order.
     * @return builder
     */
    inline def preferences(args: Endofunction[com.pulumi.azurenative.databox.inputs.PreferencesArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.PreferencesArgs.builder
      builder.preferences(args(argsBuilder).build)

    /**
     * @param reverseShippingDetails Optional Reverse Shipping details for order.
     * @return builder
     */
    inline def reverseShippingDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.ReverseShippingDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ReverseShippingDetailsArgs.builder
      builder.reverseShippingDetails(args(argsBuilder).build)

    /**
     * @param shippingAddress Shipping address of the customer.
     * @return builder
     */
    inline def shippingAddress(args: Endofunction[com.pulumi.azurenative.databox.inputs.ShippingAddressArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataBoxJobDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ShippingAddressArgs.builder
      builder.shippingAddress(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databox.inputs.DataExportDetailsArgs.Builder)
    /**
     * @param transferConfiguration Configuration for the data transfer.
     * @return builder
     */
    inline def transferConfiguration(args: Endofunction[com.pulumi.azurenative.databox.inputs.TransferConfigurationArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.DataExportDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.TransferConfigurationArgs.builder
      builder.transferConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databox.inputs.IdentityPropertiesArgs.Builder)
    /**
     * @param userAssigned User assigned identity properties.
     * @return builder
     */
    inline def userAssigned(args: Endofunction[com.pulumi.azurenative.databox.inputs.UserAssignedPropertiesArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.IdentityPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.UserAssignedPropertiesArgs.builder
      builder.userAssigned(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databox.inputs.KeyEncryptionKeyArgs.Builder)
    /**
     * @param identityProperties Managed identity properties used for key encryption.
     * @return builder
     */
    inline def identityProperties(args: Endofunction[com.pulumi.azurenative.databox.inputs.IdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.KeyEncryptionKeyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.IdentityPropertiesArgs.builder
      builder.identityProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databox.inputs.PreferencesArgs.Builder)
    /**
     * @param encryptionPreferences Preferences related to the Encryption.
     * @return builder
     */
    inline def encryptionPreferences(args: Endofunction[com.pulumi.azurenative.databox.inputs.EncryptionPreferencesArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.PreferencesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.EncryptionPreferencesArgs.builder
      builder.encryptionPreferences(args(argsBuilder).build)

    /**
     * @param reverseTransportPreferences Optional Preferences related to the reverse shipment logistics of the sku.
     * @return builder
     */
    inline def reverseTransportPreferences(args: Endofunction[com.pulumi.azurenative.databox.inputs.TransportPreferencesArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.PreferencesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.TransportPreferencesArgs.builder
      builder.reverseTransportPreferences(args(argsBuilder).build)

    /**
     * @param transportPreferences Preferences related to the shipment logistics of the sku.
     * @return builder
     */
    inline def transportPreferences(args: Endofunction[com.pulumi.azurenative.databox.inputs.TransportPreferencesArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.PreferencesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.TransportPreferencesArgs.builder
      builder.transportPreferences(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databox.inputs.ReverseShippingDetailsArgs.Builder)
    /**
     * @param contactDetails Contact Info.
     * @return builder
     */
    inline def contactDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.ContactInfoArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.ReverseShippingDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ContactInfoArgs.builder
      builder.contactDetails(args(argsBuilder).build)

    /**
     * @param shippingAddress Shipping address where customer wishes to receive the device.
     * @return builder
     */
    inline def shippingAddress(args: Endofunction[com.pulumi.azurenative.databox.inputs.ShippingAddressArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.ReverseShippingDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ShippingAddressArgs.builder
      builder.shippingAddress(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databox.inputs.TransferConfigurationArgs.Builder)
    /**
     * @param transferAllDetails Map of filter type and the details to transfer all data. This field is required only if the TransferConfigurationType is given as TransferAll
     * @return builder
     */
    inline def transferAllDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.TransferConfigurationTransferAllDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.TransferConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.TransferConfigurationTransferAllDetailsArgs.builder
      builder.transferAllDetails(args(argsBuilder).build)

    /**
     * @param transferFilterDetails Map of filter type and the details to filter. This field is required only if the TransferConfigurationType is given as TransferUsingFilter.
     * @return builder
     */
    inline def transferFilterDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.TransferConfigurationTransferFilterDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.TransferConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.TransferConfigurationTransferFilterDetailsArgs.builder
      builder.transferFilterDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databox.inputs.TransferConfigurationTransferAllDetailsArgs.Builder)
    /**
     * @param include Details to transfer all data.
     * @return builder
     */
    inline def include(args: Endofunction[com.pulumi.azurenative.databox.inputs.TransferAllDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.TransferConfigurationTransferAllDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.TransferAllDetailsArgs.builder
      builder.include(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databox.inputs.TransferConfigurationTransferFilterDetailsArgs.Builder)
    /**
     * @param include Details of the filtering the transfer of data.
     * @return builder
     */
    inline def include(args: Endofunction[com.pulumi.azurenative.databox.inputs.TransferFilterDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.TransferConfigurationTransferFilterDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.TransferFilterDetailsArgs.builder
      builder.include(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databox.inputs.TransferFilterDetailsArgs.Builder)
    /**
     * @param azureFileFilterDetails Filter details to transfer Azure files.
     * @return builder
     */
    inline def azureFileFilterDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.AzureFileFilterDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.TransferFilterDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.AzureFileFilterDetailsArgs.builder
      builder.azureFileFilterDetails(args(argsBuilder).build)

    /**
     * @param blobFilterDetails Filter details to transfer blobs.
     * @return builder
     */
    inline def blobFilterDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.BlobFilterDetailsArgs.Builder]):
        com.pulumi.azurenative.databox.inputs.TransferFilterDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.BlobFilterDetailsArgs.builder
      builder.blobFilterDetails(args(argsBuilder).build)

    /**
     * @param filterFileDetails Details of the filter files to be used for data transfer.
     * @return builder
     */
    inline def filterFileDetails(args: Endofunction[com.pulumi.azurenative.databox.inputs.FilterFileDetailsArgs.Builder]*):
        com.pulumi.azurenative.databox.inputs.TransferFilterDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databox.inputs.FilterFileDetailsArgs.builder
      builder.filterFileDetails(args.map(_(argsBuilder).build)*)
