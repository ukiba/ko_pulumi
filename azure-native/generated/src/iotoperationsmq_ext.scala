package org.ukiba.ko_pulumi
package azurenative

object iotoperationsmq_ext:
  extension (builder: com.pulumi.azurenative.iotoperationsmq.BrokerArgs.Builder)
    /**
     * @param authImage The details of Authentication Docker Image.
     * @return builder
     */
    inline def authImage(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ContainerImageArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ContainerImageArgs.builder
      builder.authImage(args(argsBuilder).build)

    /**
     * @param brokerImage The details of Broker Docker Image.
     * @return builder
     */
    inline def brokerImage(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ContainerImageArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ContainerImageArgs.builder
      builder.brokerImage(args(argsBuilder).build)

    /**
     * @param brokerNodeTolerations The details of Node Tolerations for Broker Pods.
     * @return builder
     */
    inline def brokerNodeTolerations(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.NodeTolerationsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.NodeTolerationsArgs.builder
      builder.brokerNodeTolerations(args(argsBuilder).build)

    /**
     * @param cardinality The cardinality details of the broker.
     * @return builder
     */
    inline def cardinality(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.CardinalityArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.CardinalityArgs.builder
      builder.cardinality(args(argsBuilder).build)

    /**
     * @param diagnostics The diagnostic details of the broker deployment.
     * @return builder
     */
    inline def diagnostics(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.BrokerDiagnosticsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.BrokerDiagnosticsArgs.builder
      builder.diagnostics(args(argsBuilder).build)

    /**
     * @param diskBackedMessageBufferSettings The settings of the disk-backed message buffer.
     * @return builder
     */
    inline def diskBackedMessageBufferSettings(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.DiskBackedMessageBufferSettingsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.DiskBackedMessageBufferSettingsArgs.builder
      builder.diskBackedMessageBufferSettings(args(argsBuilder).build)

    /**
     * @param extendedLocation Extended Location
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param healthManagerImage The details of Health Manager Docker Image.
     * @return builder
     */
    inline def healthManagerImage(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ContainerImageArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ContainerImageArgs.builder
      builder.healthManagerImage(args(argsBuilder).build)

    /**
     * @param healthManagerNodeTolerations The details of Node Tolerations for Health Manager Pods.
     * @return builder
     */
    inline def healthManagerNodeTolerations(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.NodeTolerationsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.NodeTolerationsArgs.builder
      builder.healthManagerNodeTolerations(args(argsBuilder).build)

    /**
     * @param internalCerts Details of the internal CA cert that will be used to secure communication between pods.
     * @return builder
     */
    inline def internalCerts(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.CertManagerCertOptionsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.CertManagerCertOptionsArgs.builder
      builder.internalCerts(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.BrokerAuthenticationArgs.Builder)
    /**
     * @param authenticationMethods The list of authentication methods supported by the Authentication Resource. For each array element, NOTE - Enum only authenticator type supported.
     * @return builder
     */
    inline def authenticationMethods(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodsArgs.Builder]*):
        com.pulumi.azurenative.iotoperationsmq.BrokerAuthenticationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodsArgs.builder
      builder.authenticationMethods(args.map(_(argsBuilder).build)*)

    /**
     * @param extendedLocation Extended Location
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerAuthenticationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.BrokerAuthorizationArgs.Builder)
    /**
     * @param authorizationPolicies The list of authorization policies supported by the Authorization Resource.
     * @return builder
     */
    inline def authorizationPolicies(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.AuthorizationConfigArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerAuthorizationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.AuthorizationConfigArgs.builder
      builder.authorizationPolicies(args(argsBuilder).build)

    /**
     * @param extendedLocation Extended Location
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerAuthorizationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.BrokerListenerArgs.Builder)
    /**
     * @param extendedLocation Extended Location
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerListenerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param tls Defines configuration of a TLS server certificate. NOTE Enum - Only one TLS Cert method is supported
     * @return builder
     */
    inline def tls(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.TlsCertMethodArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.BrokerListenerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.TlsCertMethodArgs.builder
      builder.tls(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.DataLakeConnectorArgs.Builder)
    /**
     * @param extendedLocation Extended Location
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.DataLakeConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param image The details of DataLakeConnector Docker Image.
     * @return builder
     */
    inline def image(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ContainerImageArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.DataLakeConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ContainerImageArgs.builder
      builder.image(args(argsBuilder).build)

    /**
     * @param localBrokerConnection The details for connecting with Local Broker.
     * @return builder
     */
    inline def localBrokerConnection(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerConnectionSpecArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.DataLakeConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerConnectionSpecArgs.builder
      builder.localBrokerConnection(args(argsBuilder).build)

    /**
     * @param nodeTolerations The Node Tolerations for the DataLake Connector pods.
     * @return builder
     */
    inline def nodeTolerations(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.NodeTolerationsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.DataLakeConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.NodeTolerationsArgs.builder
      builder.nodeTolerations(args(argsBuilder).build)

    /**
     * @param target The protocol to use for connecting with Brokers. NOTE - Enum only storage is supported at at time.
     * @return builder
     */
    inline def target(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeTargetStorageArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.DataLakeConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeTargetStorageArgs.builder
      builder.target(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.DataLakeConnectorTopicMapArgs.Builder)
    /**
     * @param extendedLocation Extended Location
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.DataLakeConnectorTopicMapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param mapping TopicMap for DataLake connector.
     * @return builder
     */
    inline def mapping(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeConnectorMapArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.DataLakeConnectorTopicMapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeConnectorMapArgs.builder
      builder.mapping(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.DiagnosticServiceArgs.Builder)
    /**
     * @param extendedLocation Extended Location
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.DiagnosticServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param image The details of Diagnostic Service Docker Image.
     * @return builder
     */
    inline def image(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ContainerImageArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.DiagnosticServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ContainerImageArgs.builder
      builder.image(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.KafkaConnectorArgs.Builder)
    /**
     * @param extendedLocation Extended Location
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.KafkaConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param image The details of KafkaConnector Docker Image.
     * @return builder
     */
    inline def image(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ContainerImageArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.KafkaConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ContainerImageArgs.builder
      builder.image(args(argsBuilder).build)

    /**
     * @param kafkaConnection The details for connecting with Remote Kafka Broker.
     * @return builder
     */
    inline def kafkaConnection(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerConnectionSpecArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.KafkaConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerConnectionSpecArgs.builder
      builder.kafkaConnection(args(argsBuilder).build)

    /**
     * @param localBrokerConnection The details for connecting with Local Broker.
     * @return builder
     */
    inline def localBrokerConnection(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerConnectionSpecArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.KafkaConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerConnectionSpecArgs.builder
      builder.localBrokerConnection(args(argsBuilder).build)

    /**
     * @param nodeTolerations The Node Tolerations for the Bridge Connector pods.
     * @return builder
     */
    inline def nodeTolerations(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.NodeTolerationsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.KafkaConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.NodeTolerationsArgs.builder
      builder.nodeTolerations(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.KafkaConnectorTopicMapArgs.Builder)
    /**
     * @param batching The batching settings for kafka messages.
     * @return builder
     */
    inline def batching(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KafkaTopicMapBatchingArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.KafkaConnectorTopicMapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KafkaTopicMapBatchingArgs.builder
      builder.batching(args(argsBuilder).build)

    /**
     * @param extendedLocation Extended Location
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.KafkaConnectorTopicMapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param routes The route details for Kafka connector.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRoutesArgs.Builder]*):
        com.pulumi.azurenative.iotoperationsmq.KafkaConnectorTopicMapArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRoutesArgs.builder
      builder.routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.MqArgs.Builder)
    /**
     * @param extendedLocation Extended Location
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.MqArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.MqttBridgeConnectorArgs.Builder)
    /**
     * @param extendedLocation Extended Location
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.MqttBridgeConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param image The details of MqttBridge Docker Image.
     * @return builder
     */
    inline def image(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ContainerImageArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.MqttBridgeConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ContainerImageArgs.builder
      builder.image(args(argsBuilder).build)

    /**
     * @param localBrokerConnection The details for connecting with Local Broker.
     * @return builder
     */
    inline def localBrokerConnection(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerConnectionSpecArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.MqttBridgeConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerConnectionSpecArgs.builder
      builder.localBrokerConnection(args(argsBuilder).build)

    /**
     * @param nodeTolerations The Node Tolerations for the Bridge Connector pods.
     * @return builder
     */
    inline def nodeTolerations(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.NodeTolerationsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.MqttBridgeConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.NodeTolerationsArgs.builder
      builder.nodeTolerations(args(argsBuilder).build)

    /**
     * @param remoteBrokerConnection The details for connecting with Remote Broker.
     * @return builder
     */
    inline def remoteBrokerConnection(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerConnectionSpecArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.MqttBridgeConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerConnectionSpecArgs.builder
      builder.remoteBrokerConnection(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.MqttBridgeTopicMapArgs.Builder)
    /**
     * @param extendedLocation Extended Location
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.MqttBridgeTopicMapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ExtendedLocationPropertyArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param routes The route details for MqttBridge connector.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRoutesArgs.Builder]*):
        com.pulumi.azurenative.iotoperationsmq.MqttBridgeTopicMapArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRoutesArgs.builder
      builder.routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.AuthorizationBasicRuleArgs.Builder)
    /**
     * @param brokerResources This subfield defines the broker resources that the Basic Rule is applied on.
     * @return builder
     */
    inline def brokerResources(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ResourceInfoDefinitionArgs.Builder]*):
        com.pulumi.azurenative.iotoperationsmq.inputs.AuthorizationBasicRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ResourceInfoDefinitionArgs.builder
      builder.brokerResources(args.map(_(argsBuilder).build)*)

    /**
     * @param principals This subfield defines the identities that represent the clients.
     * @return builder
     */
    inline def principals(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.PrincipalDefinitionArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.AuthorizationBasicRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.PrincipalDefinitionArgs.builder
      builder.principals(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.AuthorizationConfigArgs.Builder)
    /**
     * @param rules Authorization Rules to be used. If no rule is set, but Authorization Resource is used that would mean DenyAll.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.AuthorizationBasicRuleArgs.Builder]*):
        com.pulumi.azurenative.iotoperationsmq.inputs.AuthorizationConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.AuthorizationBasicRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.AutomaticCertMethodArgs.Builder)
    /**
     * @param issuerRef cert-manager issuerRef.
     * @return builder
     */
    inline def issuerRef(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.CertManagerIssuerRefArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.AutomaticCertMethodArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.CertManagerIssuerRefArgs.builder
      builder.issuerRef(args(argsBuilder).build)

    /**
     * @param privateKey Cert Manager private key.
     * @return builder
     */
    inline def privateKey(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.CertManagerPrivateKeyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.AutomaticCertMethodArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.CertManagerPrivateKeyArgs.builder
      builder.privateKey(args(argsBuilder).build)

    /**
     * @param san Additional SANs to include in the certificate.
     * @return builder
     */
    inline def san(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.SanForCertArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.AutomaticCertMethodArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.SanForCertArgs.builder
      builder.san(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.BackendChainArgs.Builder)
    /**
     * @param temporaryResourceLimits Defines the limits for resources of the backend instances of the MQTT broker.
     * @return builder
     */
    inline def temporaryResourceLimits(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.TemporaryResourceLimitsConfigArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.BackendChainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.TemporaryResourceLimitsConfigArgs.builder
      builder.temporaryResourceLimits(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorCustomAuthArgs.Builder)
    /**
     * @param x509 X509 Custom Auth type details.
     * @return builder
     */
    inline def x509(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorCustomAuthX509Args.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorCustomAuthArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorCustomAuthX509Args.builder
      builder.x509(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorCustomAuthX509Args.Builder)
    /**
     * @param keyVault Keyvault X509 secret properties.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultCertificatePropertiesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorCustomAuthX509Args.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultCertificatePropertiesArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodCustomArgs.Builder)
    /**
     * @param auth Custom Broker Authentication Method.
     * @return builder
     */
    inline def auth(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorCustomAuthArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodCustomArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorCustomAuthArgs.builder
      builder.auth(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodUsernamePasswordArgs.Builder)
    /**
     * @param keyVault Keyvault username password secret properties.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretPropertiesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodUsernamePasswordArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretPropertiesArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodX509Args.Builder)
    /**
     * @param attributes K8S Secret name to mount for username and password.
     * @return builder
     */
    inline def attributes(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodX509AttributesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodX509Args.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodX509AttributesArgs.builder
      builder.attributes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodX509AttributesArgs.Builder)
    /**
     * @param keyVault Keyvault x509 attributes secret properties.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretPropertiesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodX509AttributesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretPropertiesArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodsArgs.Builder)
    /**
     * @param custom Custom Authentication Method.
     * @return builder
     */
    inline def custom(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodCustomArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodCustomArgs.builder
      builder.custom(args(argsBuilder).build)

    /**
     * @param sat Service Account Token Method.
     * @return builder
     */
    inline def sat(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodSatArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodSatArgs.builder
      builder.sat(args(argsBuilder).build)

    /**
     * @param svid Service Account Token Method.
     * @return builder
     */
    inline def svid(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodSvidArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodSvidArgs.builder
      builder.svid(args(argsBuilder).build)

    /**
     * @param usernamePassword UsernamePassword Method.
     * @return builder
     */
    inline def usernamePassword(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodUsernamePasswordArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodUsernamePasswordArgs.builder
      builder.usernamePassword(args(argsBuilder).build)

    /**
     * @param x509 X509 Method.
     * @return builder
     */
    inline def x509(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodX509Args.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.BrokerAuthenticatorMethodX509Args.builder
      builder.x509(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.CardinalityArgs.Builder)
    /**
     * @param backendChain The backend broker desired properties
     * @return builder
     */
    inline def backendChain(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.BackendChainArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.CardinalityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.BackendChainArgs.builder
      builder.backendChain(args(argsBuilder).build)

    /**
     * @param frontend The frontend broker desired properties
     * @return builder
     */
    inline def frontend(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.FrontendArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.CardinalityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.FrontendArgs.builder
      builder.frontend(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.CertManagerCertOptionsArgs.Builder)
    /**
     * @param privateKey Cert Manager private key.
     * @return builder
     */
    inline def privateKey(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.CertManagerPrivateKeyArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.CertManagerCertOptionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.CertManagerPrivateKeyArgs.builder
      builder.privateKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeConnectorMapArgs.Builder)
    /**
     * @param table Delta table properties to use.
     * @return builder
     */
    inline def table(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.DeltaTableArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeConnectorMapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.DeltaTableArgs.builder
      builder.table(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeFabricStorageArgs.Builder)
    /**
     * @param authentication DataLake fabric storage authentication details.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeFabricStorageAuthenticationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeFabricStorageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeFabricStorageAuthenticationArgs.builder
      builder.authentication(args(argsBuilder).build)

    /**
     * @param guids Fabric one lake Guids.
     * @return builder
     */
    inline def guids(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.FabricGuidsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeFabricStorageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.FabricGuidsArgs.builder
      builder.guids(args(argsBuilder).build)

    /**
     * @param names Fabric one lake Names.
     * @return builder
     */
    inline def names(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.FabricNamesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeFabricStorageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.FabricNamesArgs.builder
      builder.names(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeFabricStorageAuthenticationArgs.Builder)
    /**
     * @param systemAssignedManagedIdentity Configuration for managed identity authentication.
     * @return builder
     */
    inline def systemAssignedManagedIdentity(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ManagedIdentityAuthenticationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeFabricStorageAuthenticationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ManagedIdentityAuthenticationArgs.builder
      builder.systemAssignedManagedIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeServiceStorageArgs.Builder)
    /**
     * @param authentication DataLake service storage authentication details. NOTE - Enum only one method is supported.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeServiceStorageAuthenticationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeServiceStorageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeServiceStorageAuthenticationArgs.builder
      builder.authentication(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeServiceStorageAuthenticationArgs.Builder)
    /**
     * @param systemAssignedManagedIdentity Configuration for managed identity authentication.
     * @return builder
     */
    inline def systemAssignedManagedIdentity(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ManagedIdentityAuthenticationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeServiceStorageAuthenticationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ManagedIdentityAuthenticationArgs.builder
      builder.systemAssignedManagedIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeTargetStorageArgs.Builder)
    /**
     * @param datalakeStorage DataLake service storage details.
     * @return builder
     */
    inline def datalakeStorage(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeServiceStorageArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeTargetStorageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeServiceStorageArgs.builder
      builder.datalakeStorage(args(argsBuilder).build)

    /**
     * @param fabricOneLake Fabric one lake storage details.
     * @return builder
     */
    inline def fabricOneLake(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeFabricStorageArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeTargetStorageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeFabricStorageArgs.builder
      builder.fabricOneLake(args(argsBuilder).build)

    /**
     * @param localStorage Local storage details.
     * @return builder
     */
    inline def localStorage(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeLocalStorageArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeTargetStorageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.DataLakeLocalStorageArgs.builder
      builder.localStorage(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.DeltaTableArgs.Builder)
    /**
     * @param schema Schema list supported.
     * @return builder
     */
    inline def schema(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.DeltaTableSchemaArgs.Builder]*):
        com.pulumi.azurenative.iotoperationsmq.inputs.DeltaTableArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.DeltaTableSchemaArgs.builder
      builder.schema(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.DiskBackedMessageBufferSettingsArgs.Builder)
    /**
     * @param ephemeralVolumeClaimSpec Use the specified persistent volume claim template to mount a &#34;generic ephemeral volume&#34; for the message buffer. See &lt;https://kubernetes.io/docs/concepts/storage/ephemeral-volumes/#generic-ephemeral-volumes&gt; for details.
     * @return builder
     */
    inline def ephemeralVolumeClaimSpec(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.DiskBackedMessageBufferSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecArgs.builder
      builder.ephemeralVolumeClaimSpec(args(argsBuilder).build)

    /**
     * @param persistentVolumeClaimSpec Use the specified persistent volume claim template to mount a persistent volume for the message buffer.
     * @return builder
     */
    inline def persistentVolumeClaimSpec(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.DiskBackedMessageBufferSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecArgs.builder
      builder.persistentVolumeClaimSpec(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.FrontendArgs.Builder)
    /**
     * @param temporaryResourceLimits Defines the limits for resources of the frontend instances of the MQTT broker.
     * @return builder
     */
    inline def temporaryResourceLimits(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.TemporaryResourceLimitsConfigArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.FrontendArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.TemporaryResourceLimitsConfigArgs.builder
      builder.temporaryResourceLimits(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerAuthenticationPropertiesArgs.Builder)
    /**
     * @param authType The type of authentication to use for Kafka remote broker.
     * @return builder
     */
    inline def authType(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerAuthenticationTypesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerAuthenticationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerAuthenticationTypesArgs.builder
      builder.authType(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerAuthenticationTypesArgs.Builder)
    /**
     * @param sasl Sasl remote broker authentication method.
     * @return builder
     */
    inline def sasl(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.SaslRemoteBrokerBasicAuthenticationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerAuthenticationTypesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.SaslRemoteBrokerBasicAuthenticationArgs.builder
      builder.sasl(args(argsBuilder).build)

    /**
     * @param systemAssignedManagedIdentity Managed identity remote broker authentication method.
     * @return builder
     */
    inline def systemAssignedManagedIdentity(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ManagedIdentityAuthenticationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerAuthenticationTypesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ManagedIdentityAuthenticationArgs.builder
      builder.systemAssignedManagedIdentity(args(argsBuilder).build)

    /**
     * @param x509 X509 remote broker authentication method.
     * @return builder
     */
    inline def x509(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KafkaX509AuthenticationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerAuthenticationTypesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KafkaX509AuthenticationArgs.builder
      builder.x509(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerConnectionSpecArgs.Builder)
    /**
     * @param authentication The remote broker authentication methods.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerAuthenticationPropertiesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerConnectionSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerAuthenticationPropertiesArgs.builder
      builder.authentication(args(argsBuilder).build)

    /**
     * @param tls TLS details for Remote broker Connection.
     * @return builder
     */
    inline def tls(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerConnectionTlsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerConnectionSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRemoteBrokerConnectionTlsArgs.builder
      builder.tls(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRoutesArgs.Builder)
    /**
     * @param kafkaToMqtt Kafka to Mqtt route.
     * @return builder
     */
    inline def kafkaToMqtt(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KafkaToMqttRoutesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRoutesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KafkaToMqttRoutesArgs.builder
      builder.kafkaToMqtt(args(argsBuilder).build)

    /**
     * @param mqttToKafka Mqtt to Kafka route.
     * @return builder
     */
    inline def mqttToKafka(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.MqttToKafkaRoutesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KafkaRoutesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.MqttToKafkaRoutesArgs.builder
      builder.mqttToKafka(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.KafkaTokenKeyVaultPropertiesArgs.Builder)
    /**
     * @param vault KeyVault properties.
     * @return builder
     */
    inline def vault(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KafkaTokenKeyVaultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultConnectionPropertiesArgs.builder
      builder.vault(args(argsBuilder).build)

    /**
     * @param vaultSecret KeyVault secret details.
     * @return builder
     */
    inline def vaultSecret(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretObjectArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KafkaTokenKeyVaultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretObjectArgs.builder
      builder.vaultSecret(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.KafkaX509AuthenticationArgs.Builder)
    /**
     * @param keyVault Keyvault X509 secret properties.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultCertificatePropertiesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KafkaX509AuthenticationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultCertificatePropertiesArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultCertificatePropertiesArgs.Builder)
    /**
     * @param vault KeyVault properties.
     * @return builder
     */
    inline def vault(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultCertificatePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultConnectionPropertiesArgs.builder
      builder.vault(args(argsBuilder).build)

    /**
     * @param vaultCaChainSecret KeyVault CA chain secret details.
     * @return builder
     */
    inline def vaultCaChainSecret(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretObjectArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultCertificatePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretObjectArgs.builder
      builder.vaultCaChainSecret(args(argsBuilder).build)

    /**
     * @param vaultCert KeyVault Cert secret details.
     * @return builder
     */
    inline def vaultCert(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretObjectArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultCertificatePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretObjectArgs.builder
      builder.vaultCert(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultConnectionPropertiesArgs.Builder)
    /**
     * @param credentials KeyVault credentials.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultCredentialsPropertiesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultCredentialsPropertiesArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretPropertiesArgs.Builder)
    /**
     * @param vault KeyVault properties.
     * @return builder
     */
    inline def vault(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultConnectionPropertiesArgs.builder
      builder.vault(args(argsBuilder).build)

    /**
     * @param vaultSecret KeyVault secret details.
     * @return builder
     */
    inline def vaultSecret(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretObjectArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultSecretObjectArgs.builder
      builder.vaultSecret(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerAuthenticationMethodsArgs.Builder)
    /**
     * @param kubernetes Kubernetes local broker authentication method.
     * @return builder
     */
    inline def kubernetes(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerKubernetesAuthenticationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerAuthenticationMethodsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerKubernetesAuthenticationArgs.builder
      builder.kubernetes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerConnectionSpecArgs.Builder)
    /**
     * @param authentication The authentication methods for LocalBroker connection. NOTE - Enum only one method at a time is supported.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerAuthenticationMethodsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerConnectionSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerAuthenticationMethodsArgs.builder
      builder.authentication(args(argsBuilder).build)

    /**
     * @param tls TLS details for Local broker Connection.
     * @return builder
     */
    inline def tls(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerConnectionTlsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerConnectionSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.LocalBrokerConnectionTlsArgs.builder
      builder.tls(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerAuthenticationMethodsArgs.Builder)
    /**
     * @param systemAssignedManagedIdentity Managed identity remote broker authentication method.
     * @return builder
     */
    inline def systemAssignedManagedIdentity(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ManagedIdentityAuthenticationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerAuthenticationMethodsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ManagedIdentityAuthenticationArgs.builder
      builder.systemAssignedManagedIdentity(args(argsBuilder).build)

    /**
     * @param x509 X509 remote broker authentication method.
     * @return builder
     */
    inline def x509(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerX509AuthenticationArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerAuthenticationMethodsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerX509AuthenticationArgs.builder
      builder.x509(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerConnectionSpecArgs.Builder)
    /**
     * @param authentication The remote broker authentication methods. NOTE - Enum only one method is allowed to be passed.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerAuthenticationMethodsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerConnectionSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerAuthenticationMethodsArgs.builder
      builder.authentication(args(argsBuilder).build)

    /**
     * @param tls TLS details for Remote broker Connection.
     * @return builder
     */
    inline def tls(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerConnectionTlsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerConnectionSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerConnectionTlsArgs.builder
      builder.tls(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerX509AuthenticationArgs.Builder)
    /**
     * @param keyVault Keyvault X509 secret properties.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultCertificatePropertiesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRemoteBrokerX509AuthenticationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultCertificatePropertiesArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRoutesArgs.Builder)
    /**
     * @param sharedSubscription Shared subscription topic details.
     * @return builder
     */
    inline def sharedSubscription(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRouteSharedSubscriptionArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRoutesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.MqttBridgeRouteSharedSubscriptionArgs.builder
      builder.sharedSubscription(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.MqttToKafkaRoutesArgs.Builder)
    /**
     * @param sharedSubscription The properties for shared subscription.
     * @return builder
     */
    inline def sharedSubscription(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KafkaSharedSubscriptionPropertiesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.MqttToKafkaRoutesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KafkaSharedSubscriptionPropertiesArgs.builder
      builder.sharedSubscription(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.SaslRemoteBrokerBasicAuthenticationArgs.Builder)
    /**
     * @param token Sasl token for remote broker authentication.
     * @return builder
     */
    inline def token(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.SaslRemoteBrokerBasicAuthenticationTokenArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.SaslRemoteBrokerBasicAuthenticationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.SaslRemoteBrokerBasicAuthenticationTokenArgs.builder
      builder.token(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.SaslRemoteBrokerBasicAuthenticationTokenArgs.Builder)
    /**
     * @param keyVault Keyvault token keyvault secret properties.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KafkaTokenKeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.SaslRemoteBrokerBasicAuthenticationTokenArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KafkaTokenKeyVaultPropertiesArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.TlsCertMethodArgs.Builder)
    /**
     * @param automatic Option 1 - Automatic TLS server certificate management with cert-manager.
     * @return builder
     */
    inline def automatic(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.AutomaticCertMethodArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.TlsCertMethodArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.AutomaticCertMethodArgs.builder
      builder.automatic(args(argsBuilder).build)

    /**
     * @param keyVault Option 3 - TLS server certificate retrieved from Key Vault..
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultCertificatePropertiesArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.TlsCertMethodArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.KeyVaultCertificatePropertiesArgs.builder
      builder.keyVault(args(argsBuilder).build)

    /**
     * @param manual Option 2 - Manual TLS server certificate management through a defined secret.
     * @return builder
     */
    inline def manual(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.ManualCertMethodArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.TlsCertMethodArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.ManualCertMethodArgs.builder
      builder.manual(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecArgs.Builder)
    /**
     * @param dataSource This field can be used to specify either: * An existing VolumeSnapshot object (snapshot.storage.k8s.io/VolumeSnapshot) * An existing PVC (PersistentVolumeClaim) If the provisioner or an external controller can support the specified data source, it will create a new volume based on the contents of the specified data source. If the AnyVolumeDataSource feature gate is enabled, this field will always have the same contents as the DataSourceRef field.
     * @return builder
     */
    inline def dataSource(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimDataSourceArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimDataSourceArgs.builder
      builder.dataSource(args(argsBuilder).build)

    /**
     * @param dataSourceRef Specifies the object from which to populate the volume with data, if a non-empty volume is desired. This may be any local object from a non-empty API group (non core object) or a PersistentVolumeClaim object. When this field is specified, volume binding will only succeed if the type of the specified object matches some installed volume populator or dynamic provisioner. This field will replace the functionality of the DataSource field and as such if both fields are non-empty, they must have the same value. For backwards compatibility, both fields (DataSource and DataSourceRef) will be set to the same value automatically if one of them is empty and the other is non-empty. There are two important differences between DataSource and DataSourceRef: * While DataSource only allows two specific types of objects, DataSourceRef allows any non-core object, as well as PersistentVolumeClaim objects. * While DataSource ignores disallowed values (dropping them), DataSourceRef preserves all values, and generates an error if a disallowed value is specified. (Alpha) Using this field requires the AnyVolumeDataSource feature gate to be enabled.
     * @return builder
     */
    inline def dataSourceRef(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimDataSourceRefArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimDataSourceRefArgs.builder
      builder.dataSourceRef(args(argsBuilder).build)

    /**
     * @param resources Resources represents the minimum resources the volume should have. If RecoverVolumeExpansionFailure feature is enabled users are allowed to specify resource requirements that are lower than previous value but must still be higher than capacity recorded in the status field of the claim. More info: https://kubernetes.io/docs/concepts/storage/persistent-volumes#resources
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimResourceRequirementsArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimResourceRequirementsArgs.builder
      builder.resources(args(argsBuilder).build)

    /**
     * @param selector A label query over volumes to consider for binding.
     * @return builder
     */
    inline def selector(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecSelectorArgs.Builder]):
        com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecSelectorArgs.builder
      builder.selector(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecSelectorArgs.Builder)
    /**
     * @param matchExpressions MatchExpressions is a list of label selector requirements. The requirements are ANDed.
     * @return builder
     */
    inline def matchExpressions(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecSelectorMatchExpressionsArgs.Builder]*):
        com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecSelectorArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.VolumeClaimSpecSelectorMatchExpressionsArgs.builder
      builder.matchExpressions(args.map(_(argsBuilder).build)*)
