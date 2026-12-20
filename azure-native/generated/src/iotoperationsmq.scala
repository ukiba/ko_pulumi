package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object iotoperationsmq:
  /**
   * MQ broker resource
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def Broker(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsmq.BrokerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsmq.BrokerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsmq.Broker(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * MQ broker/authentication resource
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def BrokerAuthentication(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsmq.BrokerAuthenticationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsmq.BrokerAuthenticationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsmq.BrokerAuthentication(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * MQ broker/authorization resource
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def BrokerAuthorization(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsmq.BrokerAuthorizationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsmq.BrokerAuthorizationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsmq.BrokerAuthorization(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * MQ broker/listener resource
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def BrokerListener(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsmq.BrokerListenerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsmq.BrokerListenerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsmq.BrokerListener(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * MQ dataLakeConnector resource
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def DataLakeConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsmq.DataLakeConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsmq.DataLakeConnectorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsmq.DataLakeConnector(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * MQ dataLakeConnector/topicMap resource
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def DataLakeConnectorTopicMap(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsmq.DataLakeConnectorTopicMapArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsmq.DataLakeConnectorTopicMapArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsmq.DataLakeConnectorTopicMap(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * MQ diagnostic services resource
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def DiagnosticService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsmq.DiagnosticServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsmq.DiagnosticServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsmq.DiagnosticService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object IotoperationsmqFunctions:
    /**
     * Get a BrokerResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getBroker(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsmq.outputs.GetBrokerResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getBroker(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a BrokerResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getBrokerPlain(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsmq.outputs.GetBrokerResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerPlainArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getBrokerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a BrokerAuthenticationResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getBrokerAuthentication(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerAuthenticationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsmq.outputs.GetBrokerAuthenticationResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerAuthenticationArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getBrokerAuthentication(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a BrokerAuthenticationResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getBrokerAuthenticationPlain(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerAuthenticationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsmq.outputs.GetBrokerAuthenticationResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerAuthenticationPlainArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getBrokerAuthenticationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a BrokerAuthorizationResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getBrokerAuthorization(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerAuthorizationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsmq.outputs.GetBrokerAuthorizationResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerAuthorizationArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getBrokerAuthorization(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a BrokerAuthorizationResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getBrokerAuthorizationPlain(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerAuthorizationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsmq.outputs.GetBrokerAuthorizationResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerAuthorizationPlainArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getBrokerAuthorizationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a BrokerListenerResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getBrokerListener(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerListenerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsmq.outputs.GetBrokerListenerResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerListenerArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getBrokerListener(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a BrokerListenerResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getBrokerListenerPlain(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerListenerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsmq.outputs.GetBrokerListenerResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetBrokerListenerPlainArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getBrokerListenerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataLakeConnectorResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getDataLakeConnector(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetDataLakeConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsmq.outputs.GetDataLakeConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetDataLakeConnectorArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getDataLakeConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataLakeConnectorResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getDataLakeConnectorPlain(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetDataLakeConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsmq.outputs.GetDataLakeConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetDataLakeConnectorPlainArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getDataLakeConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataLakeTopicMapResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getDataLakeConnectorTopicMap(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetDataLakeConnectorTopicMapArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsmq.outputs.GetDataLakeConnectorTopicMapResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetDataLakeConnectorTopicMapArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getDataLakeConnectorTopicMap(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataLakeTopicMapResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getDataLakeConnectorTopicMapPlain(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetDataLakeConnectorTopicMapPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsmq.outputs.GetDataLakeConnectorTopicMapResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetDataLakeConnectorTopicMapPlainArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getDataLakeConnectorTopicMapPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DiagnosticServiceResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getDiagnosticService(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetDiagnosticServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsmq.outputs.GetDiagnosticServiceResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetDiagnosticServiceArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getDiagnosticService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DiagnosticServiceResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getDiagnosticServicePlain(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetDiagnosticServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsmq.outputs.GetDiagnosticServiceResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetDiagnosticServicePlainArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getDiagnosticServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a KafkaConnectorResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getKafkaConnector(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetKafkaConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsmq.outputs.GetKafkaConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetKafkaConnectorArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getKafkaConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a KafkaConnectorResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getKafkaConnectorPlain(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetKafkaConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsmq.outputs.GetKafkaConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetKafkaConnectorPlainArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getKafkaConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a KafkaTopicMapResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getKafkaConnectorTopicMap(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetKafkaConnectorTopicMapArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsmq.outputs.GetKafkaConnectorTopicMapResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetKafkaConnectorTopicMapArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getKafkaConnectorTopicMap(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a KafkaTopicMapResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getKafkaConnectorTopicMapPlain(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetKafkaConnectorTopicMapPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsmq.outputs.GetKafkaConnectorTopicMapResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetKafkaConnectorTopicMapPlainArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getKafkaConnectorTopicMapPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a MqResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getMq(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetMqArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsmq.outputs.GetMqResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetMqArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getMq(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a MqResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getMqPlain(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetMqPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsmq.outputs.GetMqResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetMqPlainArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getMqPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a MqttBridgeConnectorResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getMqttBridgeConnector(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetMqttBridgeConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsmq.outputs.GetMqttBridgeConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetMqttBridgeConnectorArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getMqttBridgeConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a MqttBridgeConnectorResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getMqttBridgeConnectorPlain(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetMqttBridgeConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsmq.outputs.GetMqttBridgeConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetMqttBridgeConnectorPlainArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getMqttBridgeConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a MqttBridgeTopicMapResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getMqttBridgeTopicMap(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetMqttBridgeTopicMapArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperationsmq.outputs.GetMqttBridgeTopicMapResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetMqttBridgeTopicMapArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getMqttBridgeTopicMap(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a MqttBridgeTopicMapResource
     * 
     * Uses Azure REST API version 2023-10-04-preview.
     */
    inline def getMqttBridgeTopicMapPlain(args: Endofunction[com.pulumi.azurenative.iotoperationsmq.inputs.GetMqttBridgeTopicMapPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperationsmq.outputs.GetMqttBridgeTopicMapResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperationsmq.inputs.GetMqttBridgeTopicMapPlainArgs.builder
      com.pulumi.azurenative.iotoperationsmq.IotoperationsmqFunctions.getMqttBridgeTopicMapPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * MQ kafkaConnector resource
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def KafkaConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsmq.KafkaConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsmq.KafkaConnectorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsmq.KafkaConnector(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * MQ kafkaConnector/topicMap resource
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def KafkaConnectorTopicMap(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsmq.KafkaConnectorTopicMapArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsmq.KafkaConnectorTopicMapArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsmq.KafkaConnectorTopicMap(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * MQ resource
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def Mq(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsmq.MqArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsmq.MqArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsmq.Mq(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * MQ mqttBridgeConnector resource
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def MqttBridgeConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsmq.MqttBridgeConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsmq.MqttBridgeConnectorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsmq.MqttBridgeConnector(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * MQ mqttBridgeTopicMap resource
   * 
   * Uses Azure REST API version 2023-10-04-preview. In version 2.x of the Azure Native provider, it used API version 2023-10-04-preview.
   */
  inline def MqttBridgeTopicMap(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperationsmq.MqttBridgeTopicMapArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperationsmq.MqttBridgeTopicMapArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperationsmq.MqttBridgeTopicMap(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
