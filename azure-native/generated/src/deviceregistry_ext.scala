package org.ukiba.ko_pulumi
package azurenative

object deviceregistry_ext:
  extension (builder: com.pulumi.azurenative.deviceregistry.AssetArgs.Builder)
    /**
     * @param datasets Array of datasets that are part of the asset. Each dataset describes the data points that make up the set.
     * @return builder
     */
    inline def datasets(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.DatasetArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.AssetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.DatasetArgs.builder
      builder.datasets(args.map(_(argsBuilder).build)*)

    /**
     * @param defaultTopic Object that describes the default topic information for the asset.
     * @return builder
     */
    inline def defaultTopic(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.TopicArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.AssetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.TopicArgs.builder
      builder.defaultTopic(args(argsBuilder).build)

    /**
     * @param events Array of events that are part of the asset. Each event can have per-event configuration.
     * @return builder
     */
    inline def events(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.EventArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.AssetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.EventArgs.builder
      builder.events(args.map(_(argsBuilder).build)*)

    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.AssetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.AssetEndpointProfileArgs.Builder)
    /**
     * @param authentication Defines the client authentication mechanism to the server.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.AuthenticationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.AssetEndpointProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.AuthenticationArgs.builder
      builder.authentication(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.AssetEndpointProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.DiscoveredAssetArgs.Builder)
    /**
     * @param datasets Array of datasets that are part of the asset. Each dataset spec describes the data points that make up the set.
     * @return builder
     */
    inline def datasets(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.DiscoveredDatasetArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.DiscoveredAssetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.DiscoveredDatasetArgs.builder
      builder.datasets(args.map(_(argsBuilder).build)*)

    /**
     * @param defaultTopic Object that describes the default topic information for the asset.
     * @return builder
     */
    inline def defaultTopic(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.TopicArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.DiscoveredAssetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.TopicArgs.builder
      builder.defaultTopic(args(argsBuilder).build)

    /**
     * @param events Array of events that are part of the asset. Each event can have per-event configuration.
     * @return builder
     */
    inline def events(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.DiscoveredEventArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.DiscoveredAssetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.DiscoveredEventArgs.builder
      builder.events(args.map(_(argsBuilder).build)*)

    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.DiscoveredAssetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.DiscoveredAssetEndpointProfileArgs.Builder)
    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.DiscoveredAssetEndpointProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.NamespaceArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.SystemAssignedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.SystemAssignedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param messaging Assigned and unassigned messaging endpoints.
     * @return builder
     */
    inline def messaging(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.MessagingArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.NamespaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.MessagingArgs.builder
      builder.messaging(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.NamespaceAssetArgs.Builder)
    /**
     * @param datasets Array of datasets that are part of the asset. Each dataset describes the data points that make up the set.
     * @return builder
     */
    inline def datasets(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.NamespaceDatasetArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.NamespaceAssetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.NamespaceDatasetArgs.builder
      builder.datasets(args.map(_(argsBuilder).build)*)

    /**
     * @param deviceRef Reference to the device that provides data for this asset. Must provide device name &amp; endpoint on the device to use.
     * @return builder
     */
    inline def deviceRef(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.DeviceRefArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.NamespaceAssetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.DeviceRefArgs.builder
      builder.deviceRef(args(argsBuilder).build)

    /**
     * @param events Array of events that are part of the asset. Each event can have per-event configuration.
     * @return builder
     */
    inline def events(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.NamespaceEventArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.NamespaceAssetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.NamespaceEventArgs.builder
      builder.events(args.map(_(argsBuilder).build)*)

    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.NamespaceAssetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param managementGroups Array of management groups that are part of the asset. Each management group can have a per-group configuration.
     * @return builder
     */
    inline def managementGroups(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.ManagementGroupArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.NamespaceAssetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.ManagementGroupArgs.builder
      builder.managementGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param streams Array of streams that are part of the asset. Each stream can have a per-stream configuration.
     * @return builder
     */
    inline def streams(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.NamespaceStreamArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.NamespaceAssetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.NamespaceStreamArgs.builder
      builder.streams(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.deviceregistry.NamespaceDeviceArgs.Builder)
    /**
     * @param endpoints Property bag containing the device&#39;s unassigned and assigned endpoints.
     * @return builder
     */
    inline def endpoints(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.MessagingEndpointsArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.NamespaceDeviceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.MessagingEndpointsArgs.builder
      builder.endpoints(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.NamespaceDeviceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredAssetArgs.Builder)
    /**
     * @param datasets Array of datasets that are part of the asset. Each dataset spec describes the data points that make up the set.
     * @return builder
     */
    inline def datasets(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredDatasetArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredAssetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredDatasetArgs.builder
      builder.datasets(args.map(_(argsBuilder).build)*)

    /**
     * @param deviceRef Reference to the device that provides data for this asset. Must provide device name &amp; endpoint on the device to use.
     * @return builder
     */
    inline def deviceRef(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.DeviceRefArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredAssetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.DeviceRefArgs.builder
      builder.deviceRef(args(argsBuilder).build)

    /**
     * @param events Array of events that are part of the asset. Each event can have per-event configuration.
     * @return builder
     */
    inline def events(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredEventArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredAssetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredEventArgs.builder
      builder.events(args.map(_(argsBuilder).build)*)

    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredAssetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param managementGroups Array of management groups that are part of the asset. Each management group can have a per-group configuration.
     * @return builder
     */
    inline def managementGroups(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredManagementGroupArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredAssetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredManagementGroupArgs.builder
      builder.managementGroups(args.map(_(argsBuilder).build)*)

    /**
     * @param streams Array of streams that are part of the asset. Each stream can have a per-stream configuration.
     * @return builder
     */
    inline def streams(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredStreamArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredAssetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredStreamArgs.builder
      builder.streams(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredDeviceArgs.Builder)
    /**
     * @param endpoints Endpoints for discovered devices.
     * @return builder
     */
    inline def endpoints(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.DiscoveredMessagingEndpointsArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredDeviceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.DiscoveredMessagingEndpointsArgs.builder
      builder.endpoints(args(argsBuilder).build)

    /**
     * @param extendedLocation The extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.NamespaceDiscoveredDeviceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.PolicyArgs.Builder)
    /**
     * @param properties The RP-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.PolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.PolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.PolicyPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.SchemaRegistryArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.SystemAssignedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.SchemaRegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.SystemAssignedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.AuthenticationArgs.Builder)
    /**
     * @param usernamePasswordCredentials Defines the username and password references when UsernamePassword user authentication mode is selected.
     * @return builder
     */
    inline def usernamePasswordCredentials(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.UsernamePasswordCredentialsArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.AuthenticationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.UsernamePasswordCredentialsArgs.builder
      builder.usernamePasswordCredentials(args(argsBuilder).build)

    /**
     * @param x509Credentials Defines the certificate reference when Certificate user authentication mode is selected.
     * @return builder
     */
    inline def x509Credentials(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.X509CredentialsArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.AuthenticationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.X509CredentialsArgs.builder
      builder.x509Credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.CertificateConfigurationArgs.Builder)
    /**
     * @param certificateAuthorityConfiguration The configuration to set up an ICA.
     * @return builder
     */
    inline def certificateAuthorityConfiguration(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.CertificateAuthorityConfigurationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.CertificateConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.CertificateAuthorityConfigurationArgs.builder
      builder.certificateAuthorityConfiguration(args(argsBuilder).build)

    /**
     * @param leafCertificateConfiguration The leaf certificate configuration.
     * @return builder
     */
    inline def leafCertificateConfiguration(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.LeafCertificateConfigurationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.CertificateConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.LeafCertificateConfigurationArgs.builder
      builder.leafCertificateConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.DatasetArgs.Builder)
    /**
     * @param dataPoints Array of data points that are part of the dataset. Each data point can have per-data point configuration.
     * @return builder
     */
    inline def dataPoints(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.DataPointArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.inputs.DatasetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.DataPointArgs.builder
      builder.dataPoints(args.map(_(argsBuilder).build)*)

    /**
     * @param topic Object that describes the topic information for the specific dataset.
     * @return builder
     */
    inline def topic(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.TopicArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.DatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.TopicArgs.builder
      builder.topic(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.DatasetBrokerStateStoreDestinationArgs.Builder)
    /**
     * @param configuration The MQTT broker state store destination configuration.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.BrokerStateStoreDestinationConfigurationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.DatasetBrokerStateStoreDestinationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.BrokerStateStoreDestinationConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.DatasetMqttDestinationArgs.Builder)
    /**
     * @param configuration The MQTT destination configuration.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.MqttDestinationConfigurationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.DatasetMqttDestinationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.MqttDestinationConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.DatasetStorageDestinationArgs.Builder)
    /**
     * @param configuration The storage destination configuration.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.StorageDestinationConfigurationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.DatasetStorageDestinationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.StorageDestinationConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.DiscoveredDatasetArgs.Builder)
    /**
     * @param dataPoints Array of data points that are part of the dataset. Each data point can have per-data point configuration.
     * @return builder
     */
    inline def dataPoints(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.DiscoveredDataPointArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.inputs.DiscoveredDatasetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.DiscoveredDataPointArgs.builder
      builder.dataPoints(args.map(_(argsBuilder).build)*)

    /**
     * @param topic Object that describes the topic information for the specific dataset.
     * @return builder
     */
    inline def topic(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.TopicArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.DiscoveredDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.TopicArgs.builder
      builder.topic(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.DiscoveredEventArgs.Builder)
    /**
     * @param topic Object that describes the topic information for the specific event.
     * @return builder
     */
    inline def topic(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.TopicArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.DiscoveredEventArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.TopicArgs.builder
      builder.topic(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.DiscoveredMessagingEndpointsArgs.Builder)
    /**
     * @param inbound Set of endpoints to connect to the device.
     * @return builder
     */
    inline def inbound(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.deviceregistry.inputs.DiscoveredInboundEndpointsArgs.Builder, com.pulumi.azurenative.deviceregistry.inputs.DiscoveredInboundEndpointsArgs]]):
        com.pulumi.azurenative.deviceregistry.inputs.DiscoveredMessagingEndpointsArgs.Builder =
      builder.inbound(entries(MapEntries.empty(args => args(com.pulumi.azurenative.deviceregistry.inputs.DiscoveredInboundEndpointsArgs.builder).build)).asJava)

    /**
     * @param outbound Set of endpoints a device can connect to.
     * @return builder
     */
    inline def outbound(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.DiscoveredOutboundEndpointsArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.DiscoveredMessagingEndpointsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.DiscoveredOutboundEndpointsArgs.builder
      builder.outbound(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.DiscoveredOutboundEndpointsArgs.Builder)
    /**
     * @param assigned Endpoints the device can connect to.
     * @return builder
     */
    inline def assigned(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.deviceregistry.inputs.DeviceMessagingEndpointArgs.Builder, com.pulumi.azurenative.deviceregistry.inputs.DeviceMessagingEndpointArgs]]):
        com.pulumi.azurenative.deviceregistry.inputs.DiscoveredOutboundEndpointsArgs.Builder =
      builder.assigned(entries(MapEntries.empty(args => args(com.pulumi.azurenative.deviceregistry.inputs.DeviceMessagingEndpointArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.EventArgs.Builder)
    /**
     * @param topic Object that describes the topic information for the specific event.
     * @return builder
     */
    inline def topic(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.TopicArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.EventArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.TopicArgs.builder
      builder.topic(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.EventMqttDestinationArgs.Builder)
    /**
     * @param configuration The MQTT destination configuration.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.MqttDestinationConfigurationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.EventMqttDestinationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.MqttDestinationConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.EventStorageDestinationArgs.Builder)
    /**
     * @param configuration The storage destination configuration.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.StorageDestinationConfigurationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.EventStorageDestinationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.StorageDestinationConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.HostAuthenticationArgs.Builder)
    /**
     * @param usernamePasswordCredentials Defines the username and password references when UsernamePassword user authentication mode is selected.
     * @return builder
     */
    inline def usernamePasswordCredentials(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.UsernamePasswordCredentialsArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.HostAuthenticationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.UsernamePasswordCredentialsArgs.builder
      builder.usernamePasswordCredentials(args(argsBuilder).build)

    /**
     * @param x509Credentials Defines the certificate reference when Certificate user authentication mode is selected.
     * @return builder
     */
    inline def x509Credentials(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.X509CredentialsArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.HostAuthenticationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.X509CredentialsArgs.builder
      builder.x509Credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.InboundEndpointsArgs.Builder)
    /**
     * @param authentication Defines the client authentication mechanism to the server.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.HostAuthenticationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.InboundEndpointsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.HostAuthenticationArgs.builder
      builder.authentication(args(argsBuilder).build)

    /**
     * @param trustSettings Defines server trust settings for the endpoint.
     * @return builder
     */
    inline def trustSettings(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.TrustSettingsArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.InboundEndpointsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.TrustSettingsArgs.builder
      builder.trustSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.ManagementGroupArgs.Builder)
    /**
     * @param actions Array of actions that are part of the management group. Each action can have an individual configuration.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.ManagementActionArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.inputs.ManagementGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.ManagementActionArgs.builder
      builder.actions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.MessagingArgs.Builder)
    /**
     * @param endpoints Dictionary of messaging endpoints.
     * @return builder
     */
    inline def endpoints(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.deviceregistry.inputs.MessagingEndpointArgs.Builder, com.pulumi.azurenative.deviceregistry.inputs.MessagingEndpointArgs]]):
        com.pulumi.azurenative.deviceregistry.inputs.MessagingArgs.Builder =
      builder.endpoints(entries(MapEntries.empty(args => args(com.pulumi.azurenative.deviceregistry.inputs.MessagingEndpointArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.MessagingEndpointsArgs.Builder)
    /**
     * @param inbound Set of endpoints to connect to the device.
     * @return builder
     */
    inline def inbound(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.deviceregistry.inputs.InboundEndpointsArgs.Builder, com.pulumi.azurenative.deviceregistry.inputs.InboundEndpointsArgs]]):
        com.pulumi.azurenative.deviceregistry.inputs.MessagingEndpointsArgs.Builder =
      builder.inbound(entries(MapEntries.empty(args => args(com.pulumi.azurenative.deviceregistry.inputs.InboundEndpointsArgs.builder).build)).asJava)

    /**
     * @param outbound Set of endpoints a device can connect to.
     * @return builder
     */
    inline def outbound(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.OutboundEndpointsArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.MessagingEndpointsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.OutboundEndpointsArgs.builder
      builder.outbound(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.NamespaceDatasetArgs.Builder)
    /**
     * @param dataPoints Array of data points that are part of the dataset. Each data point can have per-data point configuration.
     * @return builder
     */
    inline def dataPoints(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.NamespaceDatasetDataPointArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.inputs.NamespaceDatasetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.NamespaceDatasetDataPointArgs.builder
      builder.dataPoints(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredDatasetArgs.Builder)
    /**
     * @param dataPoints Array of data points that are part of the dataset. Each data point can have per-data point configuration.
     * @return builder
     */
    inline def dataPoints(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredDatasetDataPointArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredDatasetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredDatasetDataPointArgs.builder
      builder.dataPoints(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredEventArgs.Builder)
    /**
     * @param dataPoints Array of data points that are part of the event. Each data point can have a per-data point configuration.
     * @return builder
     */
    inline def dataPoints(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredEventDataPointArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredEventArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredEventDataPointArgs.builder
      builder.dataPoints(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredManagementGroupArgs.Builder)
    /**
     * @param actions Array of actions that are part of the management group. Each action can have an individual configuration.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredManagementActionArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredManagementGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.NamespaceDiscoveredManagementActionArgs.builder
      builder.actions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.NamespaceEventArgs.Builder)
    /**
     * @param dataPoints Array of data points that are part of the event. Each data point can have a per-data point configuration.
     * @return builder
     */
    inline def dataPoints(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.NamespaceEventDataPointArgs.Builder]*):
        com.pulumi.azurenative.deviceregistry.inputs.NamespaceEventArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.NamespaceEventDataPointArgs.builder
      builder.dataPoints(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.OutboundEndpointsArgs.Builder)
    /**
     * @param assigned Endpoints the device can connect to.
     * @return builder
     */
    inline def assigned(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.deviceregistry.inputs.DeviceMessagingEndpointArgs.Builder, com.pulumi.azurenative.deviceregistry.inputs.DeviceMessagingEndpointArgs]]):
        com.pulumi.azurenative.deviceregistry.inputs.OutboundEndpointsArgs.Builder =
      builder.assigned(entries(MapEntries.empty(args => args(com.pulumi.azurenative.deviceregistry.inputs.DeviceMessagingEndpointArgs.builder).build)).asJava)

    /**
     * @param unassigned Set of most recently removed endpoints.
     * @return builder
     */
    inline def unassigned(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.deviceregistry.inputs.DeviceMessagingEndpointArgs.Builder, com.pulumi.azurenative.deviceregistry.inputs.DeviceMessagingEndpointArgs]]):
        com.pulumi.azurenative.deviceregistry.inputs.OutboundEndpointsArgs.Builder =
      builder.unassigned(entries(MapEntries.empty(args => args(com.pulumi.azurenative.deviceregistry.inputs.DeviceMessagingEndpointArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.PolicyPropertiesArgs.Builder)
    /**
     * @param certificate The certificate configuration.
     * @return builder
     */
    inline def certificate(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.CertificateConfigurationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.PolicyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.CertificateConfigurationArgs.builder
      builder.certificate(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.StreamMqttDestinationArgs.Builder)
    /**
     * @param configuration The MQTT destination configuration.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.MqttDestinationConfigurationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.StreamMqttDestinationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.MqttDestinationConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.deviceregistry.inputs.StreamStorageDestinationArgs.Builder)
    /**
     * @param configuration The storage destination configuration.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.deviceregistry.inputs.StorageDestinationConfigurationArgs.Builder]):
        com.pulumi.azurenative.deviceregistry.inputs.StreamStorageDestinationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.deviceregistry.inputs.StorageDestinationConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)
