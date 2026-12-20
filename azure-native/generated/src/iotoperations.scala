package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object iotoperations:
  /**
   * AkriConnector resource.
   * 
   * Uses Azure REST API version 2025-07-01-preview.
   * 
   * Other available API versions: 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AkriConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperations.AkriConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.iotoperations.AkriConnectorArgs.builder
    com.pulumi.azurenative.iotoperations.AkriConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * AkriConnectorTemplate resource.
   * 
   * Uses Azure REST API version 2025-07-01-preview.
   * 
   * Other available API versions: 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AkriConnectorTemplate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperations.AkriConnectorTemplateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.iotoperations.AkriConnectorTemplateArgs.builder
    com.pulumi.azurenative.iotoperations.AkriConnectorTemplate(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * AkriService resource.
   * 
   * Uses Azure REST API version 2026-03-01.
   * 
   * Other available API versions: 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AkriService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperations.AkriServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.iotoperations.AkriServiceArgs.builder
    com.pulumi.azurenative.iotoperations.AkriService(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Instance broker resource
   * 
   * Uses Azure REST API version 2024-11-01. In version 2.x of the Azure Native provider, it used API version 2024-07-01-preview.
   * 
   * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Broker(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperations.BrokerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.iotoperations.BrokerArgs.builder
    com.pulumi.azurenative.iotoperations.Broker(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Instance broker authentication resource
   * 
   * Uses Azure REST API version 2024-11-01. In version 2.x of the Azure Native provider, it used API version 2024-07-01-preview.
   * 
   * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BrokerAuthentication(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperations.BrokerAuthenticationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.iotoperations.BrokerAuthenticationArgs.builder
    com.pulumi.azurenative.iotoperations.BrokerAuthentication(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Instance broker authorizations resource
   * 
   * Uses Azure REST API version 2024-11-01. In version 2.x of the Azure Native provider, it used API version 2024-07-01-preview.
   * 
   * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BrokerAuthorization(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperations.BrokerAuthorizationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.iotoperations.BrokerAuthorizationArgs.builder
    com.pulumi.azurenative.iotoperations.BrokerAuthorization(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Instance broker resource
   * 
   * Uses Azure REST API version 2024-11-01. In version 2.x of the Azure Native provider, it used API version 2024-07-01-preview.
   * 
   * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BrokerListener(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperations.BrokerListenerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.iotoperations.BrokerListenerArgs.builder
    com.pulumi.azurenative.iotoperations.BrokerListener(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Instance dataflowProfile dataflow resource
   * 
   * Uses Azure REST API version 2024-11-01.
   * 
   * Other available API versions: 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Dataflow(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperations.DataflowArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.iotoperations.DataflowArgs.builder
    com.pulumi.azurenative.iotoperations.Dataflow(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Instance dataflowEndpoint resource
   * 
   * Uses Azure REST API version 2024-11-01.
   * 
   * Other available API versions: 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DataflowEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperations.DataflowEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.iotoperations.DataflowEndpointArgs.builder
    com.pulumi.azurenative.iotoperations.DataflowEndpoint(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Instance dataflowEndpoint resource.
   * 
   * Uses Azure REST API version 2025-07-01-preview.
   * 
   * Other available API versions: 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DataflowGraph(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperations.DataflowGraphArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.iotoperations.DataflowGraphArgs.builder
    com.pulumi.azurenative.iotoperations.DataflowGraph(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Instance dataflowProfile resource
   * 
   * Uses Azure REST API version 2024-11-01.
   * 
   * Other available API versions: 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DataflowProfile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperations.DataflowProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.iotoperations.DataflowProfileArgs.builder
    com.pulumi.azurenative.iotoperations.DataflowProfile(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Instance resource is a logical container for a set of child resources.
   * 
   * Uses Azure REST API version 2024-11-01. In version 2.x of the Azure Native provider, it used API version 2024-07-01-preview.
   * 
   * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:iotoperations:Instance llptmlifnqqwairx /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.IoTOperations/instances/{instanceName}
   * ```
   */
  inline def Instance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperations.InstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.iotoperations.InstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.iotoperations.Instance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object IotoperationsFunctions:
    /**
     * Get a AkriConnectorResource
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAkriConnector(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetAkriConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperations.outputs.GetAkriConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetAkriConnectorArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getAkriConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AkriConnectorResource
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAkriConnectorPlain(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetAkriConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperations.outputs.GetAkriConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetAkriConnectorPlainArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getAkriConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a AkriConnectorTemplateResource
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAkriConnectorTemplate(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetAkriConnectorTemplateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperations.outputs.GetAkriConnectorTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetAkriConnectorTemplateArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getAkriConnectorTemplate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AkriConnectorTemplateResource
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAkriConnectorTemplatePlain(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetAkriConnectorTemplatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperations.outputs.GetAkriConnectorTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetAkriConnectorTemplatePlainArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getAkriConnectorTemplatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a AkriServiceResource
     * 
     * Uses Azure REST API version 2026-03-01.
     * 
     * Other available API versions: 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAkriService(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetAkriServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperations.outputs.GetAkriServiceResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetAkriServiceArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getAkriService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AkriServiceResource
     * 
     * Uses Azure REST API version 2026-03-01.
     * 
     * Other available API versions: 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAkriServicePlain(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetAkriServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperations.outputs.GetAkriServiceResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetAkriServicePlainArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getAkriServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a BrokerResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBroker(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetBrokerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperations.outputs.GetBrokerResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetBrokerArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getBroker(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a BrokerResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBrokerPlain(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetBrokerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperations.outputs.GetBrokerResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetBrokerPlainArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getBrokerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a BrokerAuthenticationResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBrokerAuthentication(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetBrokerAuthenticationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperations.outputs.GetBrokerAuthenticationResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetBrokerAuthenticationArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getBrokerAuthentication(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a BrokerAuthenticationResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBrokerAuthenticationPlain(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetBrokerAuthenticationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperations.outputs.GetBrokerAuthenticationResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetBrokerAuthenticationPlainArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getBrokerAuthenticationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a BrokerAuthorizationResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBrokerAuthorization(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetBrokerAuthorizationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperations.outputs.GetBrokerAuthorizationResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetBrokerAuthorizationArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getBrokerAuthorization(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a BrokerAuthorizationResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBrokerAuthorizationPlain(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetBrokerAuthorizationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperations.outputs.GetBrokerAuthorizationResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetBrokerAuthorizationPlainArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getBrokerAuthorizationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a BrokerListenerResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBrokerListener(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetBrokerListenerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperations.outputs.GetBrokerListenerResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetBrokerListenerArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getBrokerListener(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a BrokerListenerResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBrokerListenerPlain(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetBrokerListenerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperations.outputs.GetBrokerListenerResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetBrokerListenerPlainArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getBrokerListenerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataflowResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataflow(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetDataflowArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperations.outputs.GetDataflowResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetDataflowArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getDataflow(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataflowResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataflowPlain(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetDataflowPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperations.outputs.GetDataflowResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetDataflowPlainArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getDataflowPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataflowEndpointResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataflowEndpoint(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetDataflowEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperations.outputs.GetDataflowEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetDataflowEndpointArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getDataflowEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataflowEndpointResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataflowEndpointPlain(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetDataflowEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperations.outputs.GetDataflowEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetDataflowEndpointPlainArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getDataflowEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataflowGraphResource
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataflowGraph(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetDataflowGraphArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperations.outputs.GetDataflowGraphResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetDataflowGraphArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getDataflowGraph(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataflowGraphResource
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataflowGraphPlain(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetDataflowGraphPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperations.outputs.GetDataflowGraphResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetDataflowGraphPlainArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getDataflowGraphPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataflowProfileResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataflowProfile(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetDataflowProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperations.outputs.GetDataflowProfileResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetDataflowProfileArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getDataflowProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataflowProfileResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataflowProfilePlain(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetDataflowProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperations.outputs.GetDataflowProfileResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetDataflowProfilePlainArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getDataflowProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a InstanceResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInstance(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperations.outputs.GetInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetInstanceArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a InstanceResource
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2024-07-01-preview, 2024-08-15-preview, 2024-09-15-preview, 2025-04-01, 2025-07-01-preview, 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInstancePlain(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperations.outputs.GetInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetInstancePlainArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a RegistryEndpointResource
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRegistryEndpoint(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetRegistryEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.iotoperations.outputs.GetRegistryEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetRegistryEndpointArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getRegistryEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a RegistryEndpointResource
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRegistryEndpointPlain(args: Endofunction[com.pulumi.azurenative.iotoperations.inputs.GetRegistryEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.iotoperations.outputs.GetRegistryEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.iotoperations.inputs.GetRegistryEndpointPlainArgs.builder
      com.pulumi.azurenative.iotoperations.IotoperationsFunctions.getRegistryEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * RegistryEndpoint resource
   * 
   * Uses Azure REST API version 2025-07-01-preview.
   * 
   * Other available API versions: 2025-10-01, 2026-03-01, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native iotoperations [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RegistryEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.iotoperations.RegistryEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.iotoperations.RegistryEndpointArgs.builder
    com.pulumi.azurenative.iotoperations.RegistryEndpoint(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
