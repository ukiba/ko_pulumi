package org.ukiba.ko_pulumi
package azurenative

object edgeorder_ext:
  extension (builder: com.pulumi.azurenative.edgeorder.AddressArgs.Builder)
    /**
     * @param contactDetails Contact details for the address.
     * @return builder
     */
    inline def contactDetails(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ContactDetailsArgs.Builder]):
        com.pulumi.azurenative.edgeorder.AddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ContactDetailsArgs.builder
      builder.contactDetails(args(argsBuilder).build)

    /**
     * @param shippingAddress Shipping details for the address.
     * @return builder
     */
    inline def shippingAddress(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ShippingAddressArgs.Builder]):
        com.pulumi.azurenative.edgeorder.AddressArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ShippingAddressArgs.builder
      builder.shippingAddress(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edgeorder.OrderItemArgs.Builder)
    /**
     * @param addressDetails Represents shipping and return address for order item.
     * @return builder
     */
    inline def addressDetails(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.AddressDetailsArgs.Builder]):
        com.pulumi.azurenative.edgeorder.OrderItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.AddressDetailsArgs.builder
      builder.addressDetails(args(argsBuilder).build)

    /**
     * @param identity Msi identity of the resource
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.edgeorder.OrderItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ResourceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param orderItemDetails Represents order item details.
     * @return builder
     */
    inline def orderItemDetails(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.OrderItemDetailsArgs.Builder]):
        com.pulumi.azurenative.edgeorder.OrderItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.OrderItemDetailsArgs.builder
      builder.orderItemDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.AdditionalConfigurationArgs.Builder)
    /**
     * @param hierarchyInformation Hierarchy of the product which uniquely identifies the configuration.
     * @return builder
     */
    inline def hierarchyInformation(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.HierarchyInformationArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.AdditionalConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.HierarchyInformationArgs.builder
      builder.hierarchyInformation(args(argsBuilder).build)

    /**
     * @param provisioningDetails List Provisioning Details for Devices in Additional Config.
     * @return builder
     */
    inline def provisioningDetails(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ProvisioningDetailsArgs.Builder]*):
        com.pulumi.azurenative.edgeorder.inputs.AdditionalConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ProvisioningDetailsArgs.builder
      builder.provisioningDetails(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.AddressDetailsArgs.Builder)
    /**
     * @param forwardAddress Customer address and contact details.
     * @return builder
     */
    inline def forwardAddress(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.AddressPropertiesArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.AddressDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.AddressPropertiesArgs.builder
      builder.forwardAddress(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.AddressPropertiesArgs.Builder)
    /**
     * @param contactDetails Contact details for the address.
     * @return builder
     */
    inline def contactDetails(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ContactDetailsArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.AddressPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ContactDetailsArgs.builder
      builder.contactDetails(args(argsBuilder).build)

    /**
     * @param shippingAddress Shipping details for the address.
     * @return builder
     */
    inline def shippingAddress(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ShippingAddressArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.AddressPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ShippingAddressArgs.builder
      builder.shippingAddress(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.ChildConfigurationFilter.Builder)
    /**
     * @param hierarchyInformations The list of child configuration hierarchy customer wants to filter for the given configuration.
     * @return builder
     */
    inline def hierarchyInformations(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.HierarchyInformation.Builder]*):
        com.pulumi.azurenative.edgeorder.inputs.ChildConfigurationFilter.Builder =
      def argsBuilder = com.pulumi.azurenative.edgeorder.inputs.HierarchyInformation.builder
      builder.hierarchyInformations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.ChildConfigurationFilterArgs.Builder)
    /**
     * @param hierarchyInformations The list of child configuration hierarchy customer wants to filter for the given configuration.
     * @return builder
     */
    inline def hierarchyInformations(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.HierarchyInformationArgs.Builder]*):
        com.pulumi.azurenative.edgeorder.inputs.ChildConfigurationFilterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.edgeorder.inputs.HierarchyInformationArgs.builder
      builder.hierarchyInformations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.ConfigurationFilter.Builder)
    /**
     * @param childConfigurationFilter Filter to fetch specific child configurations that exist in the configuration. This must be passed to either fetch a list of specific child configurations, or all child configurations of specific types of child configurations.
     * @return builder
     */
    inline def childConfigurationFilter(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ChildConfigurationFilter.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.ConfigurationFilter.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ChildConfigurationFilter.builder
      builder.childConfigurationFilter(args(argsBuilder).build)

    /**
     * @param filterableProperty Filters specific to product.
     * @return builder
     */
    inline def filterableProperty(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.FilterableProperty.Builder]*):
        com.pulumi.azurenative.edgeorder.inputs.ConfigurationFilter.Builder =
      def argsBuilder = com.pulumi.azurenative.edgeorder.inputs.FilterableProperty.builder
      builder.filterableProperty(args.map(_(argsBuilder).build)*)

    /**
     * @param hierarchyInformation Product hierarchy information.
     * @return builder
     */
    inline def hierarchyInformation(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.HierarchyInformation.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.ConfigurationFilter.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.HierarchyInformation.builder
      builder.hierarchyInformation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.ConfigurationFilterArgs.Builder)
    /**
     * @param childConfigurationFilter Filter to fetch specific child configurations that exist in the configuration. This must be passed to either fetch a list of specific child configurations, or all child configurations of specific types of child configurations.
     * @return builder
     */
    inline def childConfigurationFilter(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ChildConfigurationFilterArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.ConfigurationFilterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ChildConfigurationFilterArgs.builder
      builder.childConfigurationFilter(args(argsBuilder).build)

    /**
     * @param filterableProperty Filters specific to product.
     * @return builder
     */
    inline def filterableProperty(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.FilterablePropertyArgs.Builder]*):
        com.pulumi.azurenative.edgeorder.inputs.ConfigurationFilterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.edgeorder.inputs.FilterablePropertyArgs.builder
      builder.filterableProperty(args.map(_(argsBuilder).build)*)

    /**
     * @param hierarchyInformation Product hierarchy information.
     * @return builder
     */
    inline def hierarchyInformation(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.HierarchyInformationArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.ConfigurationFilterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.HierarchyInformationArgs.builder
      builder.hierarchyInformation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionDetails.Builder)
    /**
     * @param registeredFeatures List of registered feature flags for subscription.
     * @return builder
     */
    inline def registeredFeatures(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionRegisteredFeatures.Builder]*):
        com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionDetails.Builder =
      def argsBuilder = com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionRegisteredFeatures.builder
      builder.registeredFeatures(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionDetailsArgs.Builder)
    /**
     * @param registeredFeatures List of registered feature flags for subscription.
     * @return builder
     */
    inline def registeredFeatures(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionRegisteredFeaturesArgs.Builder]*):
        com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionRegisteredFeaturesArgs.builder
      builder.registeredFeatures(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationProductFamiliesArgs.Builder)
    /**
     * @param customerSubscriptionDetails Customer subscription properties. Clients can display available products to unregistered customers by explicitly passing subscription details.
     * @return builder
     */
    inline def customerSubscriptionDetails(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionDetailsArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationProductFamiliesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionDetailsArgs.builder
      builder.customerSubscriptionDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationProductFamiliesPlainArgs.Builder)
    /**
     * @param customerSubscriptionDetails Customer subscription properties. Clients can display available products to unregistered customers by explicitly passing subscription details.
     * @return builder
     */
    inline def customerSubscriptionDetails(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionDetails.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationProductFamiliesPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionDetails.builder
      builder.customerSubscriptionDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationsArgs.Builder)
    /**
     * @param configurationFilter Holds details about product hierarchy information and filterable property.
     * @return builder
     */
    inline def configurationFilter(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ConfigurationFilterArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ConfigurationFilterArgs.builder
      builder.configurationFilter(args(argsBuilder).build)

    /**
     * @param customerSubscriptionDetails Customer subscription properties. Clients can display available products to unregistered customers by explicitly passing subscription details.
     * @return builder
     */
    inline def customerSubscriptionDetails(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionDetailsArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionDetailsArgs.builder
      builder.customerSubscriptionDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationsPlainArgs.Builder)
    /**
     * @param configurationFilter Holds details about product hierarchy information and filterable property.
     * @return builder
     */
    inline def configurationFilter(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ConfigurationFilter.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationsPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ConfigurationFilter.builder
      builder.configurationFilter(args(argsBuilder).build)

    /**
     * @param customerSubscriptionDetails Customer subscription properties. Clients can display available products to unregistered customers by explicitly passing subscription details.
     * @return builder
     */
    inline def customerSubscriptionDetails(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionDetails.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.ListProductsAndConfigurationsPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.CustomerSubscriptionDetails.builder
      builder.customerSubscriptionDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.OrderItemDetailsArgs.Builder)
    /**
     * @param preferences Customer notification Preferences.
     * @return builder
     */
    inline def preferences(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.PreferencesArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.OrderItemDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.PreferencesArgs.builder
      builder.preferences(args(argsBuilder).build)

    /**
     * @param productDetails Represents product details.
     * @return builder
     */
    inline def productDetails(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ProductDetailsArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.OrderItemDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ProductDetailsArgs.builder
      builder.productDetails(args(argsBuilder).build)

    /**
     * @param siteDetails Site Related Details.
     * @return builder
     */
    inline def siteDetails(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.SiteDetailsArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.OrderItemDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.SiteDetailsArgs.builder
      builder.siteDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.PreferencesArgs.Builder)
    /**
     * @param encryptionPreferences Preferences related to the Encryption.
     * @return builder
     */
    inline def encryptionPreferences(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.EncryptionPreferencesArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.PreferencesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.EncryptionPreferencesArgs.builder
      builder.encryptionPreferences(args(argsBuilder).build)

    /**
     * @param managementResourcePreferences Preferences related to the Management resource.
     * @return builder
     */
    inline def managementResourcePreferences(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ManagementResourcePreferencesArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.PreferencesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ManagementResourcePreferencesArgs.builder
      builder.managementResourcePreferences(args(argsBuilder).build)

    /**
     * @param notificationPreferences Notification preferences.
     * @return builder
     */
    inline def notificationPreferences(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.NotificationPreferenceArgs.Builder]*):
        com.pulumi.azurenative.edgeorder.inputs.PreferencesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.edgeorder.inputs.NotificationPreferenceArgs.builder
      builder.notificationPreferences(args.map(_(argsBuilder).build)*)

    /**
     * @param termCommitmentPreferences Preferences related to the Term commitment.
     * @return builder
     */
    inline def termCommitmentPreferences(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.TermCommitmentPreferencesArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.PreferencesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.TermCommitmentPreferencesArgs.builder
      builder.termCommitmentPreferences(args(argsBuilder).build)

    /**
     * @param transportPreferences Preferences related to the shipment logistics of the order.
     * @return builder
     */
    inline def transportPreferences(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.TransportPreferencesArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.PreferencesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.TransportPreferencesArgs.builder
      builder.transportPreferences(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.edgeorder.inputs.ProductDetailsArgs.Builder)
    /**
     * @param hierarchyInformation Hierarchy of the product which uniquely identifies the product.
     * @return builder
     */
    inline def hierarchyInformation(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.HierarchyInformationArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.ProductDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.HierarchyInformationArgs.builder
      builder.hierarchyInformation(args(argsBuilder).build)

    /**
     * @param optInAdditionalConfigurations List of additional configurations customer wants in the order item apart from the ones included in the base configuration.
     * @return builder
     */
    inline def optInAdditionalConfigurations(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.AdditionalConfigurationArgs.Builder]*):
        com.pulumi.azurenative.edgeorder.inputs.ProductDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.edgeorder.inputs.AdditionalConfigurationArgs.builder
      builder.optInAdditionalConfigurations(args.map(_(argsBuilder).build)*)

    /**
     * @param parentProvisioningDetails Device Provisioning Details for Parent.
     * @return builder
     */
    inline def parentProvisioningDetails(args: Endofunction[com.pulumi.azurenative.edgeorder.inputs.ProvisioningDetailsArgs.Builder]):
        com.pulumi.azurenative.edgeorder.inputs.ProductDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.edgeorder.inputs.ProvisioningDetailsArgs.builder
      builder.parentProvisioningDetails(args(argsBuilder).build)
